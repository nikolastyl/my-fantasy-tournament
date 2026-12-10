/*
 * Player statistics returned
 * by the statistics API.
 */
export interface PlayerStatistics {

    playerId: number;
  
    matchId: number;
  
    goals: number;
  
    assists: number;
  
    saves: number;
  
    yellowCards: number;
  
    redCards: number;
  
    ownGoals: number;
  
    fantasyPoints: number;
  }