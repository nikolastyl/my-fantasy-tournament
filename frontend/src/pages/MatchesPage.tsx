import {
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

import {
  getMatches,
} from "../services/matchService";

import type {
  Match,
} from "../types/Match";

function MatchesPage() {

  const navigate =
    useNavigate();

  const [matches,
    setMatches] =
    useState<Match[]>([]);

  const [loading,
    setLoading] =
    useState(true);

  useEffect(() => {

    loadMatches();

  }, []);

  const loadMatches =
    async () => {

      try {

        const data =
          await getMatches();

        setMatches(data);

      } finally {

        setLoading(false);
      }
    };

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

      {matches.length === 0 && (

        <Typography
          color="text.secondary"
        >
          ⚽ No matches available.
        </Typography>

      )}

      {matches.map(match => (

        <Card
          key={match.id}
          onClick={() =>
            navigate(
              `/matches/${match.id}`
            )
          }
          sx={{
            cursor: "pointer",
          }}
        >

          <CardContent>

            <Typography
              textAlign="center"
              color="text.secondary"
            >
              ⚽ Match
            </Typography>

            <Typography
              textAlign="center"
              fontWeight={700}
            >
              {match.homeTeamName ??
                `Team ${match.homeTeamId}`}
            </Typography>

            <Typography
              variant="h4"
              textAlign="center"
              fontWeight={700}
              sx={{
                my: 1,
              }}
            >
              {match.homeScore}
              {" - "}
              {match.awayScore}
            </Typography>

            <Typography
              textAlign="center"
              fontWeight={700}
            >
              {match.awayTeamName ??
                `Team ${match.awayTeamId}`}
            </Typography>

            <Typography
              textAlign="center"
              color="primary"
              sx={{
                mt: 2,
              }}
            >
              {match.status}
            </Typography>

          </CardContent>

        </Card>

      ))}

    </Stack>
  );
}

export default MatchesPage;