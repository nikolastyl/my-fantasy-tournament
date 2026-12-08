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
      try{const data =
        await getMatches();
  
      setMatches(data);}
      finally{ 
        setLoading(false);
      }
  
      
    };

    const navigate = useNavigate();

    const [loading, setLoading] = useState(true);

    if (loading) {
      return (
        <Typography>
          Loading matches...
        </Typography>
      );
    }
  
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
  
            <Typography
              textAlign="center"
              fontWeight={700}>
              {match.homeTeamName ??
                `Team ${match.homeTeamId}`}
            </Typography>

            <Typography
              variant="h4"
              textAlign="center"
              fontWeight={700}>
              {match.homeScore}
              {" - "}
              {match.awayScore}
            </Typography>

            <Typography
              textAlign="center"
              fontWeight={700}>
              {match.awayTeamName ??
                `Team ${match.awayTeamId}`}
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
  