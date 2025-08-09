<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<style type="text/css">

form{
	position: relative;
	margin: 50px 0px;
	left: 500px;
	width: 500px;
	background-color: silver;
	padding: 40px;
	border-radius: 20px;
}
</style>
</head>
<body>
	<form action="index.jsp">
  <!-- Name -->
  <div class="mb-3">
    <label for="name" class="form-label">Name</label>
    <input type="text" class="form-control" id="name" placeholder="Enter your name">
  </div>

  <!-- Email -->
  <div class="mb-3">
    <label for="email" class="form-label">Email address</label>
    <input type="email" class="form-control" id="email" aria-describedby="emailHelp" placeholder="Enter your email">
    <div id="emailHelp" class="form-text">We'll never share your email with anyone else.</div>
  </div>

  <!-- Contact -->
  <div class="mb-3">
    <label for="contact" class="form-label">Contact Number</label>
    <input type="tel" class="form-control" id="contact" placeholder="Enter your contact number">
  </div>

  <!-- Password -->
  <div class="mb-3">
    <label for="password" class="form-label">Password</label>
    <input type="password" class="form-control" id="password" placeholder="Enter password">
  </div>

  <!-- Re-enter Password -->
  <div class="mb-3">
    <label for="confirmPassword" class="form-label">Re-enter Password</label>
    <input type="password" class="form-control" id="confirmPassword" placeholder="Re-enter password">
  </div>

  <!-- Role -->
  <div class="mb-3">
    <label class="form-label">Role</label>
    <div>
      <input type="radio" class="form-check-input" name="role" id="applicant" value="applicant">
      <label class="form-check-label" for="applicant">Applicant</label>
    </div>
    <div>
      <input type="radio" class="form-check-input" name="role" id="recruiter" value="recruiter">
      <label class="form-check-label" for="recruiter">Recruiter</label>
    </div>
  </div>

  <!-- Organization (visible only for recruiter) -->
  <div class="mb-3" id="orgField" style="display: none;">
    <label for="organization" class="form-label">Organization</label>
    <input type="text" class="form-control" id="organization" placeholder="Enter organization name">
  </div>

  <!-- Submit -->
  <button type="submit" class="btn btn-primary">Submit</button>
</form>

<script>
  // Show organization field only if recruiter is selected
  document.querySelectorAll('input[name="role"]').forEach((elem) => {
    elem.addEventListener("change", function () {
      const orgField = document.getElementById("orgField");
      if (this.value === "recruiter") {
        orgField.style.display = "block";
      } else {
        orgField.style.display = "none";
      }
    });
  });
</script>
	
</body>
</html>