<!DOCTYPE html>
<html>
<head>
<title>Student Result Form</title>

<script>
function validate() {

    let roll = document.forms["form"]["roll"].value;
    let name = document.forms["form"]["name"].value;

    if (roll === "" || name === "") {
        alert("Roll No and Name are required");
        return false;
    }

    let marks = document.getElementsByClassName("marks");

    for (let i = 0; i < marks.length; i++) {
        let val = marks[i].value;

        if (val === "" || val < 0 || val > 100) {
            alert("Marks must be between 0 and 100");
            return false;
        }
    }

    return true;
}
</script>

</head>

<body>
<h2>Student Result Form</h2>

<form name="form" action="<%= request.getContextPath() %>/processResult" method="post" onsubmit="return validate()">

    Roll No: <input type="text" name="roll"><br><br>
    Name: <input type="text" name="name"><br><br>

    Sub1: <input type="number" name="sub1" class="marks"><br><br>
    Sub2: <input type="number" name="sub2" class="marks"><br><br>
    Sub3: <input type="number" name="sub3" class="marks"><br><br>
    Sub4: <input type="number" name="sub4" class="marks"><br><br>
    Sub5: <input type="number" name="sub5" class="marks"><br><br>

    <input type="submit" value="Calculate">

</form>

</body>
</html>