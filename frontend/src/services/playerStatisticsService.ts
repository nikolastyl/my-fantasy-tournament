import axiosClient
  from "../api/axiosClient";

import type {
  PlayerStatistics,
} from "../types/PlayerStatistics";

/*
 * Loads all statistics
 * for a player.
 */
export const getPlayerStatistics =
  async (
    playerId: string
  ): Promise<PlayerStatistics[]> => {

    const response =
      await axiosClient.get<
        PlayerStatistics[]
      >(
        `/players/${playerId}/statistics`
      );

    return response.data;
  };