<%@ page import="java.util.List, java.util.Map" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Reservations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light p-5">
    <div class="container bg-white p-4 rounded shadow">
        <h2 class="text-center mb-4">Reservation List</h2>
        <a href="index.html" class="btn btn-secondary mb-3">Back to Dashboard</a>
        <table class="table table-hover table-bordered">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Guest Name</th>
                    <th>Room No</th>
                    <th>Contact</th>
                    <th>Date</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Map<String, String>> list = (List<Map<String, String>>) request.getAttribute("reservations");
                    if(list != null) {
                        for(Map<String, String> r : list) {
                %>
                <tr>
                    <td><%= r.get("id") %></td>
                    <td><%= r.get("name") %></td>
                    <td><%= r.get("room") %></td>
                    <td><%= r.get("contact") %></td>
                    <td><%= r.get("date") %></td>
                </tr>
                <% 
                        }
                    }
                %>
            </tbody>
        </table>
    </div>
</body>
</html>
