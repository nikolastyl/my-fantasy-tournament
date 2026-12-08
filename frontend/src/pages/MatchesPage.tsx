import {
    Card,
    CardContent,
    Stack,
    Typography,
  } from "@mui/material";
  
  import { useEffect, useState }
    from "react";
  
  import { getMatches }
    from "../services/matchService";
  
  import type { Match }
    from "../types/Match";

   import { useNavigate }
  from "react-router-dom"; 
  
  function MatchesPage() {
  
    const [matches,
      setMatches] =
      useState<Match[]>([]);
  
    useEffect(() => {
  
      loadMatches();
  
    }, []);
  
    const loadMatches = async () => {
  
      const data =
        await getMatches();
  
      setMatches(data);
    };

    const navigate = useNavigate();
  
    return (
      <Stack spacing={2}>
  
        <Typography
          variant="h5"
          fontWeight={700}
        >
          Matches
        </Typography>
  
        {matches.map(match => (
  
            <Card
            key={match.id}
            onClick={() =>
                navigate(`/matches/${match.id}`)
            }
            sx={{
                cursor: "pointer"
            }}
            >
            <CardContent>
  
              <Typography>
                Match #{match.id}
              </Typography>
  
              <Typography>
                {match.homeScore}
                {" - "}
                {match.awayScore}
              </Typography>
  
              <Typography>
                {match.status}
              </Typography>
  
            </CardContent>
          </Card>
  
        ))}
  
      </Stack>
    );
  }
  
  export default MatchesPage;
  