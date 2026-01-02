<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
 <%@page import="com.tap.model.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Checkout</title>

    <!-- Existing CSS -->
    <link rel="stylesheet" href="cart_style.css">
</head>
<body>
<% User user=(User)session.getAttribute("user"); 
	if(user == null){
		response.sendRedirect("login.html");
	}
%>
<!-- Animated background -->
<div class="blob-c">
    <div class="shape-blob one"></div>
    <div class="shape-blob two"></div>
    <div class="shape-blob three"></div>
    <div class="shape-blob four"></div>
</div>

<main class="main-content">

    <!-- Page header -->
    <div class="page-header">
        <span class="badge">Secure Checkout</span>
        <h1 class="gradient-text">Checkout</h1>
        <p class="description-lead">
            Complete your order details below
        </p>
    </div>

    <!-- Layout -->
   
    
    <div class="cart-container">
   

        <!-- Checkout form -->
        <div class="summary-card">
            <h3 class="summary-title">Delivery Details</h3>

            <form action="checkoutServlet" method="post">

                <div class="summary-details">

                    <!-- Name -->
                    <label for="name">Full Name</label>
                    <input type="text"
                           id="name"
                           name="name"
                           placeholder="Enter your full name"
                           required>

                    <!-- Phone -->
                    <label for="phone">Phone Number</label>
                    <input type="tel"
                           id="phone"
                           name="phone"
                           placeholder="Enter your phone number"
                           required>

                    <!-- Email (Optional) -->
                    <label for="email">Email (Optional)</label>
                    <input type="email"
                           id="email"
                           name="email"
                           placeholder="Enter your email">

                    <!-- Address -->
                    <label for="address">Delivery Address</label>
                    <textarea id="address"
                              name="address"
                              rows="4"
                              required></textarea>

                    <!-- Payment -->
                    <label for="paymentMethod">Payment Method</label>
                    <select id="paymentMethod"
                            name="paymentMethod"
                            required>
                        <option value="Credit Card">Credit Card</option>
                        <option value="Debit Card">Debit Card</option>
                        <option value="Cash on Delivery">Cash on Delivery</option>
                    </select>

                </div>

                <button type="submit" class="checkout-btn">
                    Place Order
                </button>

                <p class="secure-text">
                    🔒 Your payment is secure
                </p>

            </form>
        </div>

        <!-- Order summary -->
        <!-- <div class="summary-card">
            <h3 class="summary-title">Order Summary</h3>

            <div class="summary-details">
                <div class="summary-row">
                    <span>Subtotal</span>
                    <span>₹0</span>
                </div>

                <div class="summary-row">
                    <span>Delivery</span>
                    <span class="free">FREE</span>
                </div>

                <div class="summary-divider"></div>

                <div class="summary-row total">
                    <span>Total</span>
                    <span>₹0</span>
                </div>
            </div>
        </div> -->

    </div>
     </div>

</main>

</body>
</html>
