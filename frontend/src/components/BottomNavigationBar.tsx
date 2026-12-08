import {
    BottomNavigation,
    BottomNavigationAction,
    Paper,
  } from "@mui/material";
  
  import {
    Home,
    EmojiEvents,
    SportsSoccer,
    SwapHoriz,
    Person,
  } from "@mui/icons-material";
  
  import { useLocation, useNavigate } from "react-router-dom";
  
  function BottomNavigationBar() {
    const navigate = useNavigate();
  
    const location = useLocation();
  
    return (
      <Paper
        sx={{
          position: "fixed",
          bottom: 0,
          left: 0,
          right: 0,
        }}
        elevation={3}
      >
        <BottomNavigation
          value={location.pathname}
          onChange={(_, value) => navigate(value)}
        >
          <BottomNavigationAction
            label="Home"
            value="/dashboard"
            icon={<Home />}
          />
  
          <BottomNavigationAction
            label="Standings"
            value="/standings"
            icon={<EmojiEvents />}
          />
  
          <BottomNavigationAction
            label="Matches"
            value="/matches"
            icon={<SportsSoccer />}
          />
  
          <BottomNavigationAction
            label="Trades"
            value="/trades"
            icon={<SwapHoriz />}
          />
  
          <BottomNavigationAction
            label="Profile"
            value="/profile"
            icon={<Person />}
          />
        </BottomNavigation>
      </Paper>
    );
  }
  
  export default BottomNavigationBar;