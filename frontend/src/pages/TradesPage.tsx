import {
  Stack,
  Typography,
} from "@mui/material";

import {
  useEffect,
  useState,
} from "react";

import TradeCard
  from "../components/TradeCard";

import {
  getTrades,
} from "../services/tradeService";

import type {
  Trade,
} from "../types/Trade";

function TradesPage() {

  const [trades,
    setTrades] =
    useState<Trade[]>([]);

  useEffect(() => {

    loadTrades();

  }, []);

  const loadTrades =
    async () => {

      try{const data =
        await getTrades();

      setTrades(data);}
       finally {

      setLoading(false);
    }
      
    };

  const [loading, setLoading] = useState(true);

  if (loading) {
    return (
      <Typography>
        Loading trades...
      </Typography>
    );
  }
  return (
    <Stack spacing={2}>

      <Typography
        variant="h5"
        fontWeight={700}
      >
        🔄 Trade Center
      </Typography>

      {trades.map(trade => (

        <TradeCard
          key={trade.id}
          trade={trade}
        />

      ))}

    </Stack>
  );
}

export default TradesPage;