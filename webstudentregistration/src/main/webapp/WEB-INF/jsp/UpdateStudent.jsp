<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student updated</title>
    <link rel="stylesheet" href="styles.css" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

<form method="post" action="updateForm">
    <div class="container">
        <div class="mb-3">

            <label for="Student_Id">Student Id: </label>
            <input type="number" name="studentId" id="student_id" placeholder="Enter student id for update" required>

            <label for="Student_Name"> Student Name: </label>
            <input type="text" name="studentName" id="student_name" placeholder="Enter student name" required>

            <label for="Admission_Number"> Admission Number: </label>
            <input type="number" name="admissionNumber" id="admission_number" placeholder="ADM0123" required>

            <label for="Class_Name"> Class: </label>
            <input type="text" name="className" id="class_name" placeholder="" required>

            <label for="roll_number"> Roll Number: </label>
            <input type="number" name="rollNumber" id="roll_number" placeholder="" required>

            <label for="Section"> Section: </label>
            <input type="text" name="section" id="section" placeholder="" required>

            <label>Gender:</label><br>
            <input type="radio" id="male" name="gender" value="Male">
            <label for="male">Male</label>
            <input type="radio" id="female" name="gender" value="Female">
            <label for="female">Female</label>
            <input type="radio" id="other" name="gender" value="Other">
            <label for="other">Other</label>

            <label for="Date_Of_Birth"> Date Of Birth: </label>
            <input type="dob" name="dateOfBirth" id="date_of_birth" placeholder="" required>

            <label for="Father_Name"> Father's Name: </label>
            <input type="text" name="fatherName" id="father_name" placeholder="" required>

            <label for="Mother_Name"> Mother's Name: </label>
            <input type="text" name="motherName" id="mother_name" placeholder="" required>

            <label for="Mobile_Number"> Mobile Number: </label>
            <input type="tel" name="mobileNumber" id="mobile_number" placeholder="" required>

            <label for="Address"> Address: </label>
            <input type="text" name="address" id="address" placeholder="" required>

            <label>Status:</label><br>
            <input type="radio" id="active" name="status" value="Active">
            <label for="active">Active</label>
            <input type="radio" id="inactive" name="status" value="Inactive">
            <label for="female">Inactive</label>

            <label for="photo">Student Photo:</label>
            <input type="file" id="photo" name="photo" accept=".jpg,.jpeg,image/jpeg">

        </div>
        <input type="submit" value="Submit">
    </div>
</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>