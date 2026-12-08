import {
    Card,
    CardContent,
    Typography,
  } from "@mui/material";
  
  interface DashboardCardProps {
    title: string;
    value: string;
  }
  
  function DashboardCard(
    { title, value }: DashboardCardProps
  ) {
    return (
      <Card>
        <CardContent>
          <Typography
            variant="body2"
            color="text.secondary"
          >
            {title}
          </Typography>
  
          <Typography
            variant="h5"
            fontWeight={700}
          >
            {value}
          </Typography>
        </CardContent>
      </Card>
    );
  }
  
  export default DashboardCard;
  