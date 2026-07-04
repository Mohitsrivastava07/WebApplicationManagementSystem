<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student registration</title>
    <link rel="stylesheet" href="styles.css" />
</head>
<body>

       <form action="fetchStdForm" method="get">
           <h1> Fetch All Students </h1>
           <label for="Fetch_Student_By_Id"> Student Id: </label>
           <input type="number" name="fetchId" id="fetch_student" placeholder="Enter student id to fetch data" required>
           <input type="submit" value="Fetch">
       </form>

</body>
</html>