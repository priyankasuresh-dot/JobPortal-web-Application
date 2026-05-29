<%@ page import="java.util.*, model.Job" %>

<!DOCTYPE html>
<html>

<head>

    <title>Available Jobs</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=20">

</head>

<body>

    <h2>Available Jobs</h2>

    <!-- SUCCESS MESSAGE -->
    <h3 class="success-msg">
        ${successMsg}
    </h3>

    <!-- JOBS CONTAINER -->
    <div class="jobs-container">

<%
List<Job> jobs =
        (List<Job>) request.getAttribute("jobs");

if(jobs != null && !jobs.isEmpty()){

    for(Job j : jobs){
%>

        <!-- JOB CARD -->
        <div class="card">

            <h3><%= j.getTitle() %></h3>

            <p>
                <%= j.getDescription() %>
            </p>

            <p>
                <%= j.getLocation() %>
            </p>

            <!-- APPLY FORM -->
            <form action="applyJob" method="post">

                <input type="hidden"
                       name="jobId"
                       value="<%= j.getId() %>">

                <input type="submit"
                       value="Apply"
                       class="apply-btn">

            </form>

        </div>

<%
    }
}
else{
%>

        <h3>No Jobs Available</h3>

<%
}
%>

    </div>

</body>
</html>