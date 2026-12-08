import { createTheme } from "@mui/material/styles";

const theme = createTheme({

  palette: {

    primary: {
      main: "#4F8A7A",
    },

    secondary: {
      main: "#C9982C",
    },

    background: {
      default: "#F5F7F5",
    },
  },

  shape: {
    borderRadius: 16,
  },

  typography: {

    fontFamily:
      "Inter, system-ui, sans-serif",

    h5: {
      fontWeight: 700,
    },

    h6: {
      fontWeight: 600,
    },
  },
});

export default theme;