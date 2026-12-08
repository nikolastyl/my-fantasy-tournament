import axiosClient from "../api/axiosClient";

import type { Match } from "../types/Match";
import type { MatchEvent } from "../types/MatchEvent";

export const getMatches =
  async (): Promise<Match[]> => {

    const response =
      await axiosClient.get<Match[]>(
        "/matches"
      );

    return response.data;
  };

export const getMatch = async (
  id: string
): Promise<Match> => {

  const response =
    await axiosClient.get<Match>(
      `/matches/${id}`
    );

  return response.data;
};

export const getMatchEvents =
  async (
    id: string
  ): Promise<MatchEvent[]> => {

    const response =
      await axiosClient.get<MatchEvent[]>(
        `/matches/${id}/events`
      );

    return response.data;
  };