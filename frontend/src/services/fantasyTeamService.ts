import axiosClient from "../api/axiosClient";

import type {
  FantasyStanding,
} from "../types/FantasyStanding";

import type {
  FantasyTeamPlayer,
} from "../types/FantasyTeamPlayer";

import type {
  AddFreeAgentRequest,
} from "../types/AddFreeAgentRequest";

/*
 * Loads fantasy league standings.
 */
export const getStandings =
  async (): Promise<FantasyStanding[]> => {

    const response =
      await axiosClient.get<
        FantasyStanding[]
      >(
        "/fantasy-teams/standings"
      );

    return response.data;
  };

/*
 * Loads all active players
 * belonging to a fantasy team.
 */
export const getFantasyTeamPlayers =
  async (
    fantasyTeamId: number
  ): Promise<FantasyTeamPlayer[]> => {

    const response =
      await axiosClient.get<
        FantasyTeamPlayer[]
      >(
        `/fantasy-teams/${fantasyTeamId}/players`
      );

    return response.data;
  };

/*
 * Acquires a free agent and
 * drops an existing roster player.
 */
export const addFreeAgent =
  async (

    fantasyTeamId: number,

    request: AddFreeAgentRequest

  ): Promise<void> => {

    await axiosClient.post(

      `/fantasy-teams/${fantasyTeamId}/add-free-agent`,

      request
    );
  };