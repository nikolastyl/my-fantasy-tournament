import { Outlet } from "react-router-dom";

import AppHeader
  from "../components/AppHeader";

import BottomNavigationBar
  from "../components/BottomNavigationBar";

function MainLayout() {
  return (
    <>
      <AppHeader />

      <main
        style={{
          maxWidth: "600px",
          margin: "0 auto",
          padding: "16px",
          paddingBottom: "90px",
        }}
      >
        <Outlet />
      </main>

      <BottomNavigationBar />
    </>
  );
}

export default MainLayout;