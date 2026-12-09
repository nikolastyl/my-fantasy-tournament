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
  import ProtectedRoute from "./ProtectedRoute";
  import PlayerDetailsPage from "../pages/PlayerDetailsPage";

  function AppRoutes() {
    return (
      <BrowserRouter>
        <Routes>
  
          <Route path="/" element={<LoginPage />} />
  
          <Route element={<MainLayout />}>
          <Route
            path="/dashboard"
            element={
              <ProtectedRoute>
                <DashboardPage />
              </ProtectedRoute>
            }
          />
  
          <Route
          path="/standings"
          element={
            <ProtectedRoute>
              <StandingsPage />
            </ProtectedRoute>
          }
        />
  
            <Route
              path="/matches"
              element={
                <ProtectedRoute>
                <MatchesPage />
                </ProtectedRoute>}
            />
  
            <Route
              path="/trades"
              element={
                <ProtectedRoute><TradesPage />
                </ProtectedRoute>}
            />
  
            <Route
              path="/profile"
              element={
                <ProtectedRoute>
                  <ProfilePage />
                </ProtectedRoute>}
            />
          </Route>

          <Route
          path="/matches/:id"
            element={
              <ProtectedRoute><MatchDetailsPage />
              </ProtectedRoute>}
            />

          <Route
          path="/trades/player/:id"
          element={
            <ProtectedRoute>
              <PlayerDetailsPage />
            </ProtectedRoute>
          }
        />
        </Routes>

        
      </BrowserRouter>
    );
  }
  
  export default AppRoutes;