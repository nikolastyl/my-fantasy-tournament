import {
    Avatar,
    Card,
    CardContent,
    Stack,
    Typography,
  } from "@mui/material";
  
  import {
    useEffect,
    useState,
  } from "react";
  
  import {
    useNavigate,
  } from "react-router-dom";
  
  import DashboardCard
    from "../components/DashboardCard";
  
  import {
    getDashboardData,
  } from "../services/dashboardService";
  
  import type {
    DashboardData,
  } from "../types/DashboardData";

  import {
    getUser
  } from "../services/sessionService";
  
  function DashboardPage() {
  
    const navigate =
      useNavigate();
  
    const [dashboard,
      setDashboard] =
      useState<DashboardData | null>(
        null
      );
  
    useEffect(() => {
  
      loadDashboard();
  
    }, []);
  
    const loadDashboard =
      async () => {
  
        try {
  
          const data =
            await getDashboardData();
  
          setDashboard(data);
  
        } catch (error) {
  
          console.error(error);
        }
      };

      const user = getUser();
  
    return (
      <Stack spacing={3}>
  
        <Stack
          direction="row"
          spacing={2}
          alignItems="center"
        >
          <Avatar
            sx={{
              bgcolor: "primary.main",
              width: 56,
              height: 56,
            }}
          >
            N
          </Avatar>
  
          <div>
            <Typography
              variant="h6"
              fontWeight={700}
            >
              Hello {user?.role} 👋
            </Typography>
  
            <Typography
              color="text.secondary"
            >
              Fantasy Manager
            </Typography>
          </div>
        </Stack>
  
        <Card>
          <CardContent>
  
            <Typography
              variant="h6"
              fontWeight={700}
            >
              {dashboard?.teamName ??
                "Loading..."}
            </Typography>
  
            <Typography
              color="text.secondary"
            >
              Current Fantasy Team
            </Typography>
  
          </CardContent>
        </Card>
  
        <DashboardCard
          title="League Rank"
          value={
            dashboard
              ? `#${dashboard.rank}`
              : "-"
          }
        />
  
        <DashboardCard
          title="Fantasy Points"
          value={
            dashboard
              ? String(
                  dashboard.totalPoints
                )
              : "-"
          }
        />
  
        <Card>
          <CardContent>
  
            <Typography
              variant="h6"
              fontWeight={700}
              gutterBottom
            >
              Quick Actions
            </Typography>
  
            <Stack spacing={2}>
  
              <Typography
                sx={{
                  cursor: "pointer",
                }}
                onClick={() =>
                  navigate(
                    "/standings"
                  )
                }
              >
                🏆 View Standings
              </Typography>
  
              <Typography
                sx={{
                  cursor: "pointer",
                }}
                onClick={() =>
                  navigate(
                    "/matches"
                  )
                }
              >
                ⚽ View Matches
              </Typography>
  
              <Typography
                sx={{
                  cursor: "pointer",
                }}
                onClick={() =>
                  navigate(
                    "/trades"
                  )
                }
              >
                🔄 Manage Trades
              </Typography>
  
            </Stack>
  
          </CardContent>
        </Card>
  
        <Card>
          <CardContent>
  
            <Typography
              variant="h6"
              fontWeight={700}
              gutterBottom
            >
              Recent Activity
            </Typography>
  
            <Stack spacing={1}>
  
              <Typography>
                ⚽ Goal recorded
              </Typography>
  
              <Typography>
                ✅ Match finalized
              </Typography>
  
              <Typography>
                🔄 Trade processed
              </Typography>
  
            </Stack>
  
          </CardContent>
        </Card>
  
      </Stack>
    );
  }
  
  export default DashboardPage;