import {
    Card,
    CardContent,
    Chip,
    Stack,
    Typography,
  } from "@mui/material";
  
  import type {
    FantasyStanding,
  } from "../types/FantasyStanding";
  
  interface StandingCardProps {
    standing: FantasyStanding;
  }
  
  function StandingCard(
    { standing }: StandingCardProps
  ) {
  
    const getMedal = () => {
  
      if (standing.rank === 1)
        return "🥇";
  
      if (standing.rank === 2)
        return "🥈";
  
      if (standing.rank === 3)
        return "🥉";
  
      return `#${standing.rank}`;
    };
  
    return (
      <Card>
  
        <CardContent>
  
          <Stack
            direction="row"
            justifyContent="space-between"
            alignItems="center"
          >
  
            <div>
  
              <Typography
                variant="h6"
                fontWeight={700}
              >
                {getMedal()}
                {" "}
                {standing.teamName}
              </Typography>
  
              <Typography
                color="text.secondary"
              >
                Fantasy Team
              </Typography>
  
            </div>
  
            <Chip
              label={`${standing.totalPoints} pts`}
              color="secondary"
            />
  
          </Stack>
  
        </CardContent>
  
      </Card>
    );
  }
  
  export default StandingCard;