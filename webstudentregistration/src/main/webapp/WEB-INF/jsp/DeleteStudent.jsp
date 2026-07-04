<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student deleted</title>
    <link rel="stylesheet" href="styles.css" />
</head>
<body>

    <form action="deleteForm" method="post">
        <div class="container">
            <label for="Delete_Id">Student Id: </label>
            <input type="number" name="deleteId" id="delete_id" placeholder="Enter student id for delete" required>
        </div>
        <div>
            <input type="submit" value="Submit">
        </div>
    </form>


</body>
</html>