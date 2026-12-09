import {
  Avatar,
  Card,
  CardContent,
  Chip,
  Stack,
  Typography,
} from "@mui/material";

import {
  useNavigate,
} from "react-router-dom";

import type {
  PlayerMarket,
} from "../types/PlayerMarket";

interface PlayerMarketCardProps {
  player: PlayerMarket;
}

/*
 * Displays a single player
 * inside the Trade Center.
 *
 * Clicking the card opens
 * the Player Details page.
 */
function PlayerMarketCard(
  { player }: PlayerMarketCardProps
) {

  const navigate =
    useNavigate();

  const handleClick = () => {

    navigate(
      `/trades/player/${player.playerId}`
    );
  };

  const fullName =
    `${player.firstName} ${player.lastName}`;

  const initials =
    `${player.firstName[0] ?? ""}${player.lastName[0] ?? ""}`
      .toUpperCase();

  return (
    <Card
      onClick={handleClick}
      sx={{
        cursor: "pointer",
      }}
    >

      <CardContent>

        <Stack
          direction="row"
          spacing={2}
          alignItems="center"
        >

          <Avatar
            src={
              player.photo ??
              undefined
            }
            alt={fullName}
            sx={{
              width: 72,
              height: 72,
              flexShrink: 0,
            }}
          >
            {initials}
          </Avatar>

          <Stack
            spacing={1}
            flex={1}
          >

            <Typography
              variant="h6"
              fontWeight={700}
            >
              {fullName}
            </Typography>

            <Typography
              color="text.secondary"
            >
              Age: {player.age}
            </Typography>

            {player.freeAgent ? (

              <Chip
                label="FREE AGENT"
                color="success"
                sx={{
                  width: "fit-content",
                }}
              />

            ) : (

              <Chip
                label={
                  player.fantasyTeamName
                }
                color="secondary"
                sx={{
                  width: "fit-content",
                }}
              />

            )}

          </Stack>

        </Stack>

      </CardContent>

    </Card>
  );
}

export default PlayerMarketCard;