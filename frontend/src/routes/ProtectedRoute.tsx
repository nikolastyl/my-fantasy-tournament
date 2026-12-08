import {
    Navigate,
  } from "react-router-dom";
  
  import {
    getUser,
  } from "../services/sessionService";
  
  interface ProtectedRouteProps {
    children: React.ReactNode;
  }
  
  function ProtectedRoute(
    { children }: ProtectedRouteProps
  ) {
  
    const user =
      getUser();
  
    if (!user) {
  
      return (
        <Navigate
          to="/"
          replace
        />
      );
    }
  
    return children;
  }
  
  export default ProtectedRoute;