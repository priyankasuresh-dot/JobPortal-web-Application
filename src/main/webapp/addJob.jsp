<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Job</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/style.css">

</head>
<body>

<div class="container">

    <h2>Add New Job</h2>

    <form action="saveJob" method="post">

        <input type="text"
               name="title"
               placeholder="Enter Job Title"><br><br>

        <input type="text"
               name="description"
               placeholder="Enter Description"><br><br>

        <input type="text"
               name="location"
               placeholder="Enter Location"><br><br>

        <input type="submit" value="Add Job">

    </form>

</div>

</body>
</html>