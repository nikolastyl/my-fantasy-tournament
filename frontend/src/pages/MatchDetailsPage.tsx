import {
    Card,
    CardContent,
    Stack,
    Typography,
  } from "@mui/material";
  
  import {
    useEffect,
    useState,
  } from "react";
  
  import {
    useParams,
  } from "react-router-dom";
  
  import {
    getMatch,
    getMatchEvents,
  } from "../services/matchService";
  
  import type { Match }
    from "../types/Match";
  
  import type { MatchEvent }
    from "../types/MatchEvent";
  
  function MatchDetailsPage() {
  
    const { id } =
      useParams();
  
    const [match,
      setMatch] =
      useState<Match | null>(
        null
      );
  
    const [events,
      setEvents] =
      useState<MatchEvent[]>(
        []
      );
  
    useEffect(() => {
  
      if (!id) {
        return;
      }
  
      loadData();
  
    }, [id]);
  
    const loadData =
      async () => {
  
        if (!id) {
          return;
        }
  
        try {
  
          const matchData =
            await getMatch(id);
  
          console.log(
            "MATCH DATA",
            matchData
          );
  
          const eventsData =
            await getMatchEvents(id);
  
          console.log(
            "EVENTS DATA",
            eventsData
          );
  
          setMatch(
            matchData
          );
  
          setEvents(
            eventsData
          );
  
        } catch (error) {
  
          console.error(
            error
          );
        }
      };
  
    return (
      <Stack spacing={2}>
  
        <Typography
          variant="h5"
          fontWeight={700}
        >
          Match Details
        </Typography>
  
        {match && (
  
          <Card>
            <CardContent>
  
              <Typography
                variant="h6"
              >
                Match #{match.id}
              </Typography>
  
              <Typography
                variant="h4"
                fontWeight={700}
              >
                {match.homeScore}
                {" - "}
                {match.awayScore}
              </Typography>
  
              <Typography>
                Status: {match.status}
              </Typography>
  
            </CardContent>
          </Card>
  
        )}
  
        <Typography
          variant="h6"
        >
          Events
        </Typography>
  
        {events.map(event => (
  
          <Card
            key={event.id}
          >
            <CardContent>
  
              <Typography
                fontWeight={600}
              >
                {event.eventType}
              </Typography>
  
              <Typography>
                Player #{event.playerId}
              </Typography>
  
            </CardContent>
          </Card>
  
        ))}
  
      </Stack>
    );
  }
  
  export default MatchDetailsPage;