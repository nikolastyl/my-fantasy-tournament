import {
    AppBar,
    Toolbar,
    Typography,
  } from "@mui/material";
  
  function AppHeader() {
  
    return (
      <AppBar
        position="sticky"
        color="primary"
        elevation={0}
      >
        <Toolbar>
  
          <Typography
            variant="h6"
          >
            ⚽ Fantasy Tournament
          </Typography>
  
        </Toolbar>
      </AppBar>
    );
  }
  
  export default AppHeader;
  