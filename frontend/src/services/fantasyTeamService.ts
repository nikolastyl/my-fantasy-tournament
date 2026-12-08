import axiosClient from "../api/axiosClient";
import type { FantasyStanding } from "../types/FantasyStanding";

export const getStandings = async (): Promise<FantasyStanding[]> => {

  const response =
    await axiosClient.get<FantasyStanding[]>(
      "/fantasy-teams/standings"
    );

  return response.data;
};