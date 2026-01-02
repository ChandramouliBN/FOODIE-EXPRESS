<%@page import="com.tap.model.Restaurant" %>
    <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
        <%@ page import="java.util.List" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Explore Restaurants | Foodie Express</title>
                <link rel="stylesheet" href="restaurant_style.css">
                <link rel="stylesheet" href="navbar.css">
            </head>

            <body>
                <nav class="navbar">
                    <a href="rest" class="nav-logo">
                        <span class="gradient-text">Foodie</span> Express
                    </a>
                    <ul class="nav-links">
                        <li><a href="rest">Home</a></li>
                        <li><a href="rest">Restaurants</a></li>
                        <li><a href="profile">Profile</a></li>
                    </ul>
                    <div class="nav-actions">
                        <a href="cart" class="cart-icon">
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
                        <span class="badge">Trusted by Thousands</span>
                        <h1>Our <span class="gradient-text">Top Restaurants</span></h1>
                        <p class="description-lead">Explore the best culinary experiences around you, delivered with
                            speed and care.</p>
                    </header>

                    <div class="restaurant-grid">
                        <% List<Restaurant> R = (List<Restaurant>)request.getAttribute("allRestaurant");
                                if(R != null) {
                                for(Restaurant r : R){
                                %>
                                <div class="restaurant-card">

                                    <a href="menuServlet?restaurantId=<%=r.getRestaurantId()%>"
                                        style="text-decoration: none">

                                        <div class="card-image-wrap">
                                            <img src="<%= r.getImageurl() %>" alt="<%= r.getName() %>"
                                                class="restaurant-img">
                                            <div class="card-overlay">
                                                <span class="rating-pill">★ <%= r.getRating() %></span>
                                                <span class="tag">TOP</span>
                                            </div>
                                        </div>
                                        <div class="card-body">
                                            <h3 class="name">
                                                <%= r.getName() %>
                                            </h3>
                                            <div class="meta">
                                                <div class="meta-item">🕒 <%= r.getDeliveryTime() %>m</div>
                                                <div class="meta-item">📍 <%= r.getAddress().length()> 15 ?
                                                        r.getAddress().substring(0, 15) + "..." : r.getAddress() %>
                                                </div>
                                            </div>
                                            <p class="summary">
                                                <%= r.getCuisineType() %>
                                            </p>

                                        </div>
                                    </a>
                                </div>
                                <% } } else { %>
                                    <div style="grid-column: 1/-1; text-align: center; padding: 100px;">
                                        <h2 style="color: var(--text-secondary);">No restaurants found. Stay tuned!</h2>
                                    </div>
                                    <% } %>
                    </div>
                </div>
            </body>

            </html>