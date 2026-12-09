/*
 * Player market view used by
 * the Trade Center screen.
 */
export interface PlayerMarket {

    playerId: number;
  
    firstName: string;
  
    lastName: string;
  
    age: number;
  
    photo: string | null;
  
    freeAgent: boolean;
  
    fantasyTeamId: number | null;
  
    fantasyTeamName: string | null;
  }