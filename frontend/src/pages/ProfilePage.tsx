import {
  Avatar,
  Button,
  Card,
  CardContent,
  Stack,
  Typography,
} from "@mui/material";

import {
  useNavigate,
} from "react-router-dom";

import {
  getUser,
  logout,
} from "../services/sessionService";

function ProfilePage() {

  const navigate =
    useNavigate();

  const user =
    getUser();

  const handleLogout =
    () => {

      logout();

      navigate("/");
    };

  return (
    <Stack spacing={3}>

      <Stack
        alignItems="center"
        spacing={2}
      >

        <Avatar
          sx={{
            width: 80,
            height: 80,
            bgcolor: "primary.main",
            fontSize: 32,
          }}
        >
          {user?.email
            ?.charAt(0)
            .toUpperCase()}
        </Avatar>

        <Typography
          variant="h5"
          fontWeight={700}
        >
          Profile
        </Typography>

      </Stack>

      <Card>
        <CardContent>

          <Stack spacing={2}>

            <Typography>
              <strong>Email:</strong>
              {" "}
              {user?.email}
            </Typography>

            <Typography>
              <strong>Role:</strong>
              {" "}
              {user?.role}
            </Typography>

            <Typography>
              <strong>User ID:</strong>
              {" "}
              {user?.userId}
            </Typography>

          </Stack>

        </CardContent>
      </Card>

      <Button
        color="error"
        variant="contained"
        onClick={handleLogout}
      >
        Logout
      </Button>

    </Stack>
  );
}

export default ProfilePage;