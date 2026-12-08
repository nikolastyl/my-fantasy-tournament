export interface Trade {
    id: number;
    proposingTeamId: number;
    receivingTeamId: number;
    offeredPlayerId: number;
    requestedPlayerId: number;
    status: string;
    proposedAt: string;
    respondedAt: string | null;
  }