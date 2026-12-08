import {
    BrowserRouter,
    Routes,
    Route,
  } from "react-router-dom";
  
  import MainLayout from "../layouts/MainLayout";
  
  import LoginPage from "../pages/LoginPage";
  import DashboardPage from "../pages/DashboardPage";
  import StandingsPage from "../pages/StandingsPage";
  import MatchesPage from "../pages/MatchesPage";
  import TradesPage from "../pages/TradesPage";
  import ProfilePage from "../pages/ProfilePage";
  import MatchDetailsPage from "../pages/MatchDetailsPage";
  
  function AppRoutes() {
    return (
      <BrowserRouter>
        <Routes>
  
          <Route path="/" element={<LoginPage />} />
  
          <Route element={<MainLayout />}>
            <Route
              path="/dashboard"
              element={<DashboardPage />}
            />
  
            <Route
              path="/standings"
              element={<StandingsPage />}
            />
  
            <Route
              path="/matches"
              element={<MatchesPage />}
            />
  
            <Route
              path="/trades"
              element={<TradesPage />}
            />
  
            <Route
              path="/profile"
              element={<ProfilePage />}
            />
          </Route>

          <Route
          path="/matches/:id"
            element={<MatchDetailsPage />}
            />
        </Routes>
      </BrowserRouter>
    );
  }
  
  export default AppRoutes;