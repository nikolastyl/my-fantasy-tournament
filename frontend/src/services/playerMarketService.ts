import axiosClient
  from "../api/axiosClient";

import type {
  PlayerMarket,
} from "../types/PlayerMarket";

/*
 * Loads all players available
 * in the Trade Center.
 */
export const getPlayerMarket =
  async (): Promise<PlayerMarket[]> => {

    const response =
      await axiosClient.get<
        PlayerMarket[]
      >(
        "/players/market"
      );

    return response.data;
  };

/*
 * Loads a single player
 * for the Player Details page.
 */
export const getPlayer =
  async (
    playerId: string
  ): Promise<PlayerMarket> => {

    const response =
      await axiosClient.get<
        PlayerMarket
      >(
        `/players/market/${playerId}`
      );

    return response.data;
  };
