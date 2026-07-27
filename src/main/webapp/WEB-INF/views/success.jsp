<%@ page import="java.util.List" %>
<%@ page import="com.example.FlightBookingApplication.Entity.Flight" %>

<html>
<head>
    <title>Flight Results</title>
</head>
<body>

<%
List<Flight> listofFlight =
        (List<Flight>) request.getAttribute("listOfSearchedFlights");
%>

<%
for (Flight flight : listofFlight) {
%>

<h1>The Flight Number: <%= flight.getFlightNo() %></h1>
<h1>Source: <%= flight.getSource() %></h1>
<h1>Destination: <%= flight.getDestination() %></h1>

<%
}
%>

</body>
</html>