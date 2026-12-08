export interface Match {
  id: number;

  roundId: number;

  homeTeamId: number;
  homeTeamName: string;

  awayTeamId: number;
  awayTeamName: string;

  homeScore: number;
  awayScore: number;

  status: string;
}