import { getStandings }
  from "./fantasyTeamService";

import type { DashboardData }
  from "../types/DashboardData";

export const getDashboardData =
  async (): Promise<DashboardData> => {

    const standings =
      await getStandings();

    const currentTeam =
      standings[0];

    return {
      teamName:
        currentTeam.teamName,

      rank:
        currentTeam.rank,

      totalPoints:
        currentTeam.totalPoints
    };
};