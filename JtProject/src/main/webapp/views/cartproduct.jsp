<!doctype html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>

    <link rel="stylesheet"
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
</head>

<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="/">Perishable Shop</a>

        <div class="collapse navbar-collapse justify-content-end">
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link" href="/">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/logout">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<br>

<div class="container">

    <h2 class="text-center mb-4">🛒 Your Shopping Cart</h2>

    <table class="table table-bordered text-center">
        <thead class="thead-dark">
        <tr>
            <th>Image</th>
            <th>Product Name</th>
            <th>Price</th>
            <th>Remove</th>
        </tr>
        </thead>

        <tbody>

        <!-- ✅ LOOP THROUGH CART PRODUCTS -->
        <tr th:each="item : ${cart.products}">

            <td>
                <img th:src="${item.image}"
                     width="80"
                     height="80"
                     alt="Product">
            </td>

            <td th:text="${item.name}"></td>

            <td>₹ <span th:text="${item.price}"></span></td>

            <td>
                <a th:href="@{'/cart/delete/' + ${item.product_id}}"
                   class="btn btn-danger btn-sm">
                    Remove
                </a>
            </td>

        </tr>

        </tbody>
    </table>

    <div class="text-center">
        <a href="/" class="btn btn-success">Continue Shopping</a>
    </div>

</div>

</body>
</html>

