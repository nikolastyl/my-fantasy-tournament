import {
  Avatar,
  Button,
  Card,
  CardContent,
  Chip,
  Stack,
  Typography,
} from "@mui/material";

import {
  useEffect,
  useState,
} from "react";

import {
  useParams,
} from "react-router-dom";

import {
  getPlayer,
} from "../services/playerMarketService";

import type {
  PlayerMarket,
} from "../types/PlayerMarket";

/*
 * Displays detailed player
 * information used by the
 * Trade Center workflow.
 */
function PlayerDetailsPage() {

  const { id } =
    useParams();

  const [player,
    setPlayer] =
    useState<PlayerMarket | null>(
      null
    );

  const [loading,
    setLoading] =
    useState(true);

  useEffect(() => {

    if (!id) {
      return;
    }

    loadPlayer();

  }, [id]);

  const loadPlayer =
    async () => {

      try {

        if (!id) {
          return;
        }

        const data =
          await getPlayer(id);

        setPlayer(data);

      } finally {

        setLoading(false);
      }
    };

  if (loading) {

    return (
      <Typography>
        Loading player...
      </Typography>
    );
  }

  if (!player) {

    return (
      <Typography>
        Player not found.
      </Typography>
    );
  }

  const fullName =
    `${player.firstName} ${player.lastName}`;

  return (
    <Stack spacing={3}>

      <Typography
        variant="h5"
        fontWeight={700}
      >
        Player Details
      </Typography>

      <Card>

        <CardContent>

          <Stack
            spacing={3}
            alignItems="center"
          >

            <Avatar
              src={
                player.photo ??
                undefined
              }
              alt={fullName}
              sx={{
                width: 140,
                height: 140,
              }}
            />

            <Typography
              variant="h5"
              fontWeight={700}
            >
              {fullName}
            </Typography>

            <Typography>
              Age: {player.age}
            </Typography>

            {player.freeAgent ? (

              <Chip
                label="FREE AGENT"
                color="success"
              />

            ) : (

              <Chip
                label={
                  player.fantasyTeamName
                }
                color="secondary"
              />

            )}

          </Stack>

        </CardContent>

      </Card>

      <Card>

        <CardContent>

          <Typography
            variant="h6"
            gutterBottom
          >
            Available Actions
          </Typography>

          {player.freeAgent ? (

            <Button
              fullWidth
              variant="contained"
              color="success"
            >
              Add Free Agent
            </Button>

          ) : (

            <Button
              fullWidth
              variant="contained"
            >
              Propose Trade
            </Button>

          )}

        </CardContent>

      </Card>

    </Stack>
  );
}

export default PlayerDetailsPage;