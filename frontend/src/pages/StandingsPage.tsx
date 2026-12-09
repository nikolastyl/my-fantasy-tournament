import { Stack, Typography } from "@mui/material";
import { useEffect, useState } from "react";
import { getStandings } from "../services/fantasyTeamService";
import type { FantasyStanding } from "../types/FantasyStanding";
import StandingCard from "../components/StandingCard";

function StandingsPage() {
  const [standings, setStandings] = useState<FantasyStanding[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const loadStandings = async () => {
      try {
        const data = await getStandings();
        setStandings(data);
      } finally {
        setLoading(false);
      }
    };

    loadStandings();
  }, []);

  if (loading) {
    return <Typography>Loading standings...</Typography>;
  }

  return (
    <Stack spacing={2}>
      <Typography variant="h5" fontWeight={700}>
        🏆 League Standings
      </Typography>

      {standings.length === 0 ? (
        <Typography color="text.secondary">
          🏆 No standings available.
        </Typography>
      ) : (
        standings.map((standing, index) => (
          <StandingCard
            key={standing.id ?? index}
            standing={standing}
          />
        ))
      )}
    </Stack>
  );
}

export default StandingsPage;