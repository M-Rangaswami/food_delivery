<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List,com.fooddelivery.model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<title>Restaurant foods</title>
</head>

<body style="margin: 0; font-family: Arial; background: #f5f5f5;">

	<!-- Navigation -->


	<div
		style="background: #fc8019; padding: 20px; color: white; display: flex; justify-content: space-between; align-items: center;">

		<div style="font-size: 32px; font-weight: bold;">FoodHub</div>

		<div>
			<a href="#"
				style="color: white; text-decoration: none; margin: 20px; font-size: 18px;">Home</a>
			<a href="login.html"
				style="color: white; text-decoration: none; margin: 20px; font-size: 18px;">Login</a>
			
			<a href="register.html"
				style="color: white; text-decoration: none; margin: 20px; font-size: 18px;">Sign Up</a>
			<a href="cart.jsp"
				style="color: white; text-decoration: none; margin: 20px; font-size: 18px;">Cart</a>
			<a href="#"
				style="color: white; text-decoration: none; margin: 20px; font-size: 18px;">Profile</a>
		</div>

	</div>

	<!-- Heading -->

	<div style="padding: 30px; text-align: center; background: white;">

		<h1 >Discover Best Restaurant And Discover It!</h1>

		<input type="text" placeholder="Search Restaurants or Food"
			style="width: 500px; padding: 15px; font-size: 18px; border: 1px solid gray; border-radius: 8px;">

	</div>

	<!-- Restaurant Cards -->

	<div
		style="display: flex; flex-wrap: wrap; justify-content: center; padding: 30px; gap: 25px;">
		<%
		List<Restaurant> allRestaurants = (List<Restaurant>) request.getAttribute("allRestaurants");
		if (allRestaurants != null) {
			for (Restaurant r : allRestaurants) {
		%>
		<div
			style="width: 280px; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0px 3px 10px gray;">

			<img src="<%=request.getContextPath() + r.getImagePath()%>"
				alt="Restaurant" style="width: 100%; height: 180px;">

			<div style="padding: 15px;">

				<h2 style="margin: 0;"><%=r.getName()%></h2>

				<p style="color: green; font-weight: bold;">
					⭐
					<%=r.getRating()%>
					<br>
					<%=r.getDeliveryTime()%>
					mins
				</p>

				<p style="color: gray;">
					<%=r.getCuisineType()%>
				</p>
				<p style="color: gray;">
					<%=r.getAddress()%>
				</p>
				<a href="menu?RestaurantID=<%=r.getRestaurantID() %>" 
					style="display: block; text-align: center; background: #fc8019; color: white; text-decoration: none; padding: 12px; margin-top: 15px; border-radius: 8px; font-weight: bold; font-size: 16px;">
					🍽 View Menu </a>


			</div>
		</div>
		<%
		}
		}
		%>



		<!-- Card 1 -->



	</div>




	<!-- Footer -->

	<div
		style="background: #222; color: white; text-align: center; padding: 20px; margin-top: 30px;">

		<h3>© 2026 Food Delivery App</h3>

		<p>Fast Delivery | Best Restaurants | Fresh Food</p>

	</div>

</body>
</html>