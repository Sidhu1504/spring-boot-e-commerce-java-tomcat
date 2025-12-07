<!doctype html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>User Login</title>

    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.7.0/css/all.css">

    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background-color: #f8f9fa;
        }
        .login-container {
            max-width: 400px;
            width: 100%;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            border-radius: 8px;
            background: white;
        }
    </style>
</head>
<body>

<div class="login-container p-4">
    <div class="jumbotron border p-4">

        <h2 class="text-center">User Login</h2>

        <!-- ✅ CORRECT FORM -->
        <form action="/userloginvalidate" method="post">

            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" class="form-control" required>
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary btn-block">Login</button>

            <br>

            <span>Don't have an account?
                <a href="/register">Register here</a>
            </span>

            <!-- ✅ CORRECT ERROR MESSAGE RENDERING -->
            <h5 class="text-center text-danger mt-3" th:text="${msg}"></h5>

        </form>

    </div>
</div>

</body>
</html>

