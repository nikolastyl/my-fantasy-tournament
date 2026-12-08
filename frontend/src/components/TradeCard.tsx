import {
    Card,
    CardContent,
    Chip,
    Stack,
    Typography,
  } from "@mui/material";
  
  import type { Trade }
    from "../types/Trade";
  
  interface TradeCardProps {
    trade: Trade;
  }
  
  function TradeCard(
    { trade }: TradeCardProps
  ) {
  
    const getColor = () => {
  
      switch (trade.status) {
  
        case "ACCEPTED":
          return "success";
  
        case "REJECTED":
          return "error";
  
        default:
          return "warning";
      }
    };
  
    return (
      <Card>
  
        <CardContent>
  
          <Stack
            direction="row"
            justifyContent="space-between"
            alignItems="center"
          >
  
            <Typography
              variant="h6"
            >
              Trade #{trade.id}
            </Typography>
  
            <Chip
              label={trade.status}
              color={getColor()}
            />
  
          </Stack>
  
          <Typography>
            Team {trade.proposingTeamId}
            {" ↔ "}
            Team {trade.receivingTeamId}
          </Typography>
  
          <Typography>
            Player {trade.offeredPlayerId}
            {" ↔ "}
            Player {trade.requestedPlayerId}
          </Typography>
  
        </CardContent>
  
      </Card>
    );
  }
  
  export default TradeCard;