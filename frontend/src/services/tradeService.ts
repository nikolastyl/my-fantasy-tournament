import axiosClient from "../api/axiosClient";

import type { Trade }
  from "../types/Trade";

export const getTrades =
  async (): Promise<Trade[]> => {

    const response =
      await axiosClient.get<Trade[]>(
        "/trades"
      );

    return response.data;
  };