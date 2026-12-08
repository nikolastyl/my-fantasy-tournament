import {
    Card,
    CardContent,
    Stack,
    Typography,
  } from "@mui/material";
  
  import { useEffect, useState } from "react";
  
  import { getStandings }
    from "../services/fantasyTeamService";

  import type { FantasyStanding }
    from "../types/FantasyStanding";

  import StandingCard
    from "../components/StandingCard";
  
  function StandingsPage() {
  
    const [standings, setStandings] =
      useState<FantasyStanding[]>([]);
  
    useEffect(() => {
  
      loadStandings();
  
    }, []);
  
    const loadStandings =
      async () => {

        try {

          const data =
            await getStandings();

          setStandings(data);

        } finally {

          setLoading(false);
        }
      };

    const [loading, setLoading] =
      useState(true);
    
    if (loading) {
      return (
        <Typography>
          Loading standings...
        </Typography>
      );
    }
  
    return (
      <Stack spacing={2}>
  
        <Typography
          variant="h5"
          fontWeight={700}
        >
          🏆 League Standings
        </Typography>
  
        {standings.map(team => (

        <StandingCard
            key={team.fantasyTeamId}
            standing={team}
        />

        ))}
  
      </Stack>
    );
  }
  
  export default StandingsPage;