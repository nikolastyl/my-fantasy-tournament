import {
  Button,
  Card,
  CardContent,
  Stack,
  TextField,
  Typography,
} from "@mui/material";

import {
  useState,
} from "react";

import {
  useNavigate,
} from "react-router-dom";

import {
  login,
} from "../services/authService";

import {
  saveUser,
} from "../services/sessionService";

function LoginPage() {

  const navigate =
    useNavigate();

  const [email,
    setEmail] =
    useState("");

  const [password,
    setPassword] =
    useState("");

  const handleLogin =
    async () => {

      try {

        const user =
          await login({
            email,
            password,
          });

        saveUser(user);

        navigate(
          "/dashboard"
        );

      } catch {

        alert(
          "Λάθος στοιχεία ρε γαβ γαβ 🐩🐩"
        );
      }
    };

  return (
    <Stack
      justifyContent="center"
      sx={{
        minHeight: "100vh",
        padding: 2,
        maxWidth: "600px",
        margin: "0 auto",
      }}
    >

      <Card
        sx={{
          maxWidth: 420,
          width: "100%",
          margin: "0 auto",
        }}>

        <CardContent>

          <Stack spacing={2}>

            <Typography
              variant="h5"
              fontWeight={700}
            >
              ⚽ Fantasy Tournament
            </Typography>

            <TextField
              label="Email"
              value={email}
              onChange={e =>
                setEmail(
                  e.target.value
                )
              }
              fullWidth
            />

            <TextField
              label="Password"
              type="password"
              value={password}
              onChange={e =>
                setPassword(
                  e.target.value
                )
              }
              fullWidth
            />

            <Button
              variant="contained"
              onClick={
                handleLogin
              }
            >
              Login
            </Button>

          </Stack>

        </CardContent>

      </Card>

    </Stack>
  );
}

export default LoginPage;