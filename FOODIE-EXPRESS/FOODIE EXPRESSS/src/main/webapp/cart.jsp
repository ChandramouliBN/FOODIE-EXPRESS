<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>


    <%@page import="com.tap.model.Cart" %>
    <%@page import="com.tap.model.User" %>
        <%@page import="java.util.*" %>
            <%@page import="com.tap.model.CartItems" %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Your Basket | Foodie Express</title>
                    <link rel="stylesheet" href="cart_style.css">
                    <link rel="stylesheet" href="navbar.css">
                </head>

                <body>
                    <nav class="navbar">
                        <a href="rest" class="nav-logo">
                            <span class="gradient-text">Foodie</span> Express
                        </a>
                        <ul class="nav-links">
                            <li><a href="rest">Home</a></li>
                            <!--  <li><a href="rest">Restaurants</a></li> -->
                            <li><a href="profile">Profile</a></li>
                        </ul>
                        <div class="nav-actions">
                            <a href="cart.jsp" class="cart-icon active">
                                🛒
                            </a>
                            <a href="login.html" class="profile-link">Login</a>
                        </div>
                    </nav>

                    <div class="blob-c">
                        <div class="shape-blob one"></div>
                        <div class="shape-blob two"></div>
                        <div class="shape-blob three"></div>
                        <div class="shape-blob four"></div>
                    </div>

                    <div class="main-content">
                        <header class="page-header">
                            <span class="badge">Your Selection</span>
                            <h1>Review Your <span class="gradient-text">Basket</span></h1>
                            <p class="description-lead">Almost there! Review your items and proceed to a secure
                                checkout.</p>
                        </header>

                        <div class="cart-container">
                            <% Cart cart=(Cart) session.getAttribute("cart"); 
                            Integer restaurantId =(Integer)  session.getAttribute("oldRestaurantId"); 
                            if(cart !=null &&!cart.getItems().isEmpty()){ %>
                                <div class="cart-items">
                                    <!-- Cart Items -->
                                    <% int subtotal=0; for(CartItems item : cart.getItems().values()){ subtotal
                                        +=item.getTotalPrice(); %>
                                        <div class="cart-card">
                                            <div class="cart-item-image">
                                                <img src="<%= item.getImageurl() %>" alt="<%= item.getName() %>">
                                            </div>
                                            <div class="cart-item-details">
                                                <div class="item-info">
                                                    <h3 class="item-name">
                                                        <%= item.getName() %>
                                                    </h3>
                                                    <p class="item-meta">Quantity: <%= item.getQuantity() %>
                                                    </p>
                                                </div>
                                                <div class="item-controls">
                                                    <div class="quantity-selector">
                                                    
                                                    
                                                    
                                                    
                                                    	
                                                    	 <form action="cart">
                                                    	
                                                    	
                                                    	<input type="hidden" name="itemId" value=<%= item.getItemId() %>>
                                                    	<input type="hidden" name="action" value="update">
                                                    	<input type="hidden" name= "restaurantId" value=<%=restaurantId %>>
                                                    	<input type="hidden" name="quantity" value=<%
                                                    	
                                                    	if(item.getQuantity()>0){%>
                                                    	<%= item.getQuantity()- 1%>
                                                    	<%
                                                    	}
                                                    	%>>
                                                 
                                                    	<button class="qty-btn minus">-</button>
                                                    	</form>
                                                    	
                                                    	
                                                    
                                                    
                                                        
                                                        
                                                        
                                                        
                                                        
                                                        
                                                        <span class="qty-val">
                                                            <%= item.getQuantity() %>
                                                        </span>
                                                        
                                                        
                                                       
                                                        <form action="cart">
                                                        <input type="hidden" name="itemId" value=<%= item.getItemId() %>>
                                                    	<input type="hidden" name="action" value="update">
                                                    	<input type="hidden" name= "restaurantId" value=<%= restaurantId %>>
                                                    	<input type="hidden" name="quantity" value=<%= item.getQuantity()+ 1%>>
                                                    	<button class="qty-btn minus">+</button>
                                                    	</form>
                                                        
                                                        
                                                        
                                                    </div>
                                                    <div class="item-price">
                                                        <span class="price-val">₹<%= item.getTotalPrice() %></span>
                                                    </div>
                                                    <form action="cart">
                                                        <input type="hidden" name="itemId" value=<%= item.getItemId() %>>
                                                    	<input type="hidden" name="action" value="delete">
                                                    	<input type="hidden" name= "restaurantId" value=<%= restaurantId %>>
                                                    	<input type="hidden" name="quantity" value=<%= item.getQuantity()+ 1%>>
                                                    	<button class="remove-btn">
                                                        <span class="icon">🗑️</span>
                                                    </button>
                                                    	</form>
                                                </div>
                                            </div>
                                        </div>
                                        <% } %>

                                            <div class="add-more-container">
                                                <a href="menuServlet?restaurantId=<%=session.getAttribute("oldRestaurantId")%>" class="add-more-link">
                                                    <button class="checkout-btn">ADD MORE</button>
                                                </a>
                                            </div>
                                </div>

                                <aside class="cart-summary">
                                    <div class="summary-card">
                                        <h2 class="summary-title">Order Summary</h2>
                                        <div class="summary-details">
                                            <div class="summary-row">
                                                <span>Subtotal</span>
                                                <% subtotal=0; for(CartItems item : cart.getItems().values()){ subtotal
                                                    +=item.getTotalPrice(); } double tax=subtotal * 0.05; double
                                                    total=subtotal + tax; %>
                                                    <span>₹<%= subtotal %></span>
                                            </div>
                                            <div class="summary-row">
                                                <span>Delivery Fee</span>
                                                <span class="free">FREE</span>
                                            </div>
                                            <div class="summary-row">
                                                <span>Taxes & Charges (5%)</span>
                                                <span>₹<%= String.format("%.2f", tax) %></span>
                                            </div>
                                            <div class="summary-divider"></div>
                                            <div class="summary-row total">
                                                <span>Total</span>
                                                <span class="total-val">₹<%= String.format("%.2f", total) %></span>
                                            </div>
                                        </div>
                                        <% User user = (User)session.getAttribute("user"); %>
                                        <a href="checkout.jsp"><button class="checkout-btn">Proceed to Checkout</button></a>
                                        <p class="secure-text">🔒 Secure Checkout Guaranteed</p>
                                    </div>
                                </aside>
                                <% } else { %>
                                    <div class="empty-cart-message">
                                        <div class="empty-icon">🛒</div>
                                        <h2 >Your basket is feeling lonely...</h2>
                                        <p>Add some delicious dishes to get started and satisfy your cravings!</p><br><br><br>
                                        <a href="rest" class="checkout-btn">Browse Restaurants</a>
                                    </div>
                                    <% } %>

                                       
                        </div>
                    </div>
                </body>

                </html>