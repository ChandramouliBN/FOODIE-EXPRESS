<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Successful</title>

    <!-- Base theme -->
    <link rel="stylesheet" href="cart.css">

    <!-- Page specific animation -->
    <link rel="stylesheet" href="ordersuccess.css">
</head>
<body>

<!-- Animated background blobs -->
<div class="blob-c">
    <div class="shape-blob one"></div>
    <div class="shape-blob two"></div>
    <div class="shape-blob three"></div>
    <div class="shape-blob four"></div>
</div>

<main class="main-content">

    <div class="cart-container" style="grid-template-columns: 1fr;">

        <div class="summary-card success-card">

            <!-- Animated icon -->
            <div class="success-icon">
                ✓
            </div>

            <h2 class="gradient-text success-title">
                Order Placed Successfully!
            </h2>

            <p class="description-lead">
                Thank you for your order. Your food is being prepared and will be delivered soon.
            </p>

            <a href="rest" class="checkout-btn">
                Back to Restaurants
            </a>

            <p class="secure-text">
                🍽️ Fresh food • 🚀 Fast delivery • ❤️ Made with care
            </p>

        </div>

    </div>

</main>

</body>
</html>
