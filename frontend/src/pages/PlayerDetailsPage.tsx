import {
  Avatar,
  Button,
  Card,
  CardContent,
  Chip,
  Dialog,
  DialogActions,
  DialogContent,
  DialogTitle,
  FormControlLabel,
  Radio,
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

import {
  getPlayerStatistics,
} from "../services/playerStatisticsService";

import {
  getFantasyTeamPlayers,
  addFreeAgent,
} from "../services/fantasyTeamService";

import type {
  PlayerMarket,
} from "../types/PlayerMarket";

import type {
  PlayerStatistics,
} from "../types/PlayerStatistics";

import type {
  FantasyTeamPlayer,
} from "../types/FantasyTeamPlayer";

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

  const [statistics,
    setStatistics] =
    useState<PlayerStatistics[]>(
      []
    );

  const [loading,
    setLoading] =
    useState(true);

  /*
   * Dialog state used by
   * the free agent workflow.
   */
  const [open,
    setOpen] =
    useState(false);

  /*
   * Active roster used by the
   * drop-player dialog.
   */
  const [roster,
    setRoster] =
    useState<FantasyTeamPlayer[]>(
      []
    );

  /*
   * Selected roster player
   * that will be dropped.
   */
  const [selectedPlayerId,
    setSelectedPlayerId] =
    useState<number | null>(
      null
    );

  useEffect(() => {

    if (!id) {
      return;
    }

    loadPlayer();

  }, [id]);

  /*
   * Loads player details and
   * player statistics.
   */
  const loadPlayer =
    async () => {

      try {

        if (!id) {
          return;
        }

        const playerData =
          await getPlayer(id);

        setPlayer(
          playerData
        );

        const stats =
          await getPlayerStatistics(
            id
          );

        setStatistics(
          stats
        );

      } finally {

        setLoading(false);
      }
    };

  /*
   * Opens the free agent dialog
   * and loads roster candidates.
   */
  const openAddFreeAgentDialog =
    async () => {

      /*
       * Temporary fantasy team id.
       *
       * Will later come from
       * authenticated manager.
       */
      const players =
        await getFantasyTeamPlayers(
          1
        );

      setRoster(
        players
      );

      setOpen(true);
    };

  /*
  * Executes the free agent
  * acquisition workflow.
  */
  const handleAddFreeAgent =
  async () => {

    if (
      selectedPlayerId === null
    ) {
      return;
    }

    if (!player) {
      return;
    }

    try {

      await addFreeAgent(
        1,
        {
          freeAgentId:
            player.playerId,

          playerToDropId:
            selectedPlayerId,
        }
      );

      setOpen(false);

      alert(
        "Player added successfully."
      );

      window.location.reload();

    } catch (error) {

      console.error(error);

      alert(
        "Transaction failed."
      );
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
            >
              {player.firstName[0]}
              {player.lastName[0]}
            </Avatar>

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
                  player.fantasyTeamName ??
                  "Unknown Team"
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
            Statistics
          </Typography>

          {statistics.length === 0 ? (

            <Typography
              color="text.secondary"
            >
              No statistics available.
            </Typography>

          ) : (

            statistics.map(stat => (

              <Stack
                key={stat.matchId}
                spacing={1}
                sx={{
                  mb: 2,
                }}
              >

                <Typography>
                  Match #{stat.matchId}
                </Typography>

                <Typography>
                  Goals: {stat.goals}
                </Typography>

                <Typography>
                  Assists: {stat.assists}
                </Typography>

                <Typography>
                  Saves: {stat.saves}
                </Typography>

                <Typography>
                  Fantasy Points:{" "}
                  {stat.fantasyPoints}
                </Typography>

              </Stack>

            ))

          )}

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
              onClick={
                openAddFreeAgentDialog
              }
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

      <Dialog
        open={open}
        onClose={() =>
          setOpen(false)
        }
        fullWidth
      >

        <DialogTitle>
          Select Player To Drop
        </DialogTitle>

        <DialogContent>

          <Stack spacing={2}>

            {roster.map(
              rosterPlayer => (

                <Card
                  key={
                    rosterPlayer.playerId
                  }
                >

                  <CardContent>

                    <FormControlLabel
                      control={
                        <Radio
                          checked={
                            selectedPlayerId ===
                            rosterPlayer.playerId
                          }
                          onChange={() =>
                            setSelectedPlayerId(
                              rosterPlayer.playerId
                            )
                          }
                        />
                      }
                      label={
                        `${rosterPlayer.firstName} ${rosterPlayer.lastName}`
                      }
                    />

                    <Typography>
                      Age: {rosterPlayer.age}
                    </Typography>

                  </CardContent>

                </Card>

              )
            )}

          </Stack>

        </DialogContent>

        <DialogActions>

          <Button
            variant="contained"
            disabled={
              selectedPlayerId === null
            }
            onClick={
              handleAddFreeAgent
            }
          >
            Confirm
          </Button>

          <Button
            onClick={() =>
              setOpen(false)
            }
          >
            Cancel
          </Button>

        </DialogActions>

      </Dialog>

    </Stack>
  );
}

export default PlayerDetailsPage;