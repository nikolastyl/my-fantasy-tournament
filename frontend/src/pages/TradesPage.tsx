import {
  Stack,
  TextField,
  Typography,
} from "@mui/material";

import {
  useEffect,
  useMemo,
  useState,
} from "react";

import PlayerMarketCard
  from "../components/PlayerMarketCard";

import {
  getPlayerMarket,
} from "../services/playerMarketService";

import type {
  PlayerMarket,
} from "../types/PlayerMarket";

/*
 * Trade Center screen.
 *
 * Displays all players and
 * their current fantasy ownership.
 */
function TradesPage() {

  const [players,
    setPlayers] =
    useState<PlayerMarket[]>([]);

  const [loading,
    setLoading] =
    useState(true);

  const [search,
    setSearch] =
    useState("");

  useEffect(() => {

    loadPlayers();

  }, []);

  const loadPlayers =
    async () => {

      try {

        const data =
          await getPlayerMarket();

        setPlayers(data);

      } finally {

        setLoading(false);
      }
    };

  /*
   * Filters players by
   * first name or last name.
   */
  const filteredPlayers =
    useMemo(() => {

      return players.filter(
        player => {

          const fullName =
            `${player.firstName} ${player.lastName}`
              .toLowerCase();

          return fullName.includes(
            search.toLowerCase()
          );
        }
      );

    }, [players, search]);

  if (loading) {

    return (
      <Typography>
        Loading players...
      </Typography>
    );
  }

  return (
    <Stack spacing={2}>

      <Typography
        variant="h5"
        fontWeight={700}
      >
        🔄 Trade Center
      </Typography>

      <TextField
        label="Search Player"
        value={search}
        onChange={event =>
          setSearch(
            event.target.value
          )
        }
        fullWidth
      />

      {filteredPlayers.length === 0 && (

        <Typography
          color="text.secondary"
        >
          No players found.
        </Typography>

      )}

      {filteredPlayers.map(
        player => (

          <PlayerMarketCard
            key={player.playerId}
            player={player}
          />

        )
      )}

    </Stack>
  );
}

export default TradesPage;