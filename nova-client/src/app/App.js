import { useEffect, useState } from "react";
import { Redirect, Switch, Route, withRouter, useHistory} from "react-router-dom";

import { PageLoading } from "../shared/components";
import AppService from "../routes/AppService";
import NotFound from "../pages/NotFound";
import Navigation from "./Navigation";
import LoginService from "../service/LoginService";

import LoginSignin from "../pages/login/LoginSignIn";
import {Row, Col} from "antd";

import MainStart from "../pages/home/MainStart";

function App(props) {
  const [availableRoutes, setAvailableRoutes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [userProfile, setUserProfile] = useState({ userProfile: null });
  const [availableMenus, setAvailableMenus] = useState([]);

  const history = useHistory();

  const getUserProfile = async () => {
    const response = await LoginService.getUserProfile();
    if (!response.userProfile) return;
    setUserProfile(response.userProfile);
    setLoading(false)
  }

  const logout = async () => {
    LoginService.logout(props.history);
    setUserProfile({ userProfile: null })
    await getUserProfile();
    window.location.reload();
  };

  useEffect(() => {
    getUserProfile();
    history.listen(() => {
      getUserProfile();
    });    
  }, [history]);

  useEffect(() => {
    const routes = AppService.getAvailableRoutes(userProfile);
    const menus = AppService.getAvailableMenus(userProfile);
    setAvailableRoutes(routes);
    setAvailableMenus(menus);
    setLoading(false);
  }, [userProfile]);

  return (
  <>
    <Navigation {...props} logout={logout} userProfile={userProfile} availableMenus={availableMenus}>
      <PageLoading loading={loading}>
        <Row>
          <Col md={{ span: 22, offset: 1 }}>
          <Switch>
            <Route exact path="/sign" render={(props) => {
                if (userProfile.userProfile)
                return <Redirect to={{ pathname: "/" }} />;
                return <LoginSignin {...props} getUserProfile={getUserProfile}/>;
              }} />
            <Route exact path="/" render={(props) => {
                  if (!userProfile.userProfile)
                  return <Redirect to={{ pathname: "/sign" }} />;
                  return <MainStart {...props} getUserProfile={getUserProfile} userProfile={userProfile} logout={logout}/>;                
                }} /> 
            {availableRoutes.map(({ path, Component }, index) => {
              return (<Route key={index} exact path={path} render={(props) => {
              return <Component {...props} logout={logout} userProfile={userProfile} getUserProfile={getUserProfile} />;
                    }}
              />);})}
            <Route component={NotFound} />
          </Switch>
          </Col>
        </Row>
      </PageLoading>
    </Navigation> 
  </>
  );
}
export default withRouter(App);
