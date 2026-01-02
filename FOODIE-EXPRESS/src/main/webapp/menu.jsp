<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@page import="com.tap.model.Menu" %>
        <%@ page import="java.util.List" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Curated Menu | Foodie Express</title>
                <link rel="stylesheet" href="menu_style.css">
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
                        <span class="badge">Chef's Recommendations</span>
                        <h1>Savor the <span class="gradient-text">Original Flavors</span></h1>
                        <p class="description-lead">Handcrafted dishes made with organic ingredients and soul-satisfying
                            spices.</p>
                    </header>

                    <div class="restaurant-grid">
                        <!-- Item 1 -->
                        <% List <Menu> list=(List<Menu>)request.getAttribute("menuList");
                                for(Menu m : list){
                                %>
                                <div class="restaurant-card">
                                    <div class="card-image-wrap">
                                        <img src="<%= m.getImageurl() %>" alt="Pizza" class="restaurant-img">
                                    </div>
                                    <div class="card-body">
                                        <div class="item-header">
                                            <h3 class="name">
                                                <%= m.getItemName() %>
                                            </h3>
                                            <%-- <span class="rating-badge">★ <%= m.get %></span> --%>
                                        </div>
                                        <p class="meta">Fast Food • Italian</p>
                                        <p class="summary">
                                            <%=m.getDescription()%>
                                        </p>
                                        <div class="price-row">
                                            <span class="price-val">₹<%=m.getPrice() %></span>
                                        </div>
                                        <form action="cart">
                                            <input type="hidden" name="itemId" value="<%=m.getMenuId()%>">
                                            <input type="hidden" name="restaurantId" value="<%=m.getRestaurantID()%>">
                                            <input type="hidden" name="quantity" value="1">
                                            <input type="hidden" name="action" value="add">
                                            <input type="submit" class="explore-btn" value="Add to basket">

                                        </form>
                                    </div>
                                </div>
                                <% } %>


                    </div>

                    <div style="text-align: center; margin-top: 60px;">
                        <a href="cart" class="explore-btn"
                            style="display: inline-block; width: auto; padding: 18px 50px;">Go
                            to Basket</a>
                    </div>
                </div>
            </body>

            </html>