/*
 * Request used when acquiring
 * a free agent and dropping
 * an existing roster player.
 */
export interface AddFreeAgentRequest {

    freeAgentId: number;
  
    playerToDropId: number;
  }