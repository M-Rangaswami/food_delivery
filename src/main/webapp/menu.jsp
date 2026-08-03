<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	
	
	<%@ page import="com.fooddelivery.model.Menu,java.util.List"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant Menu</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	background: #f5f5f5;
}

h1 {
	text-align: center;
	padding: 25px;
	color: #333;
}

.container {
	width: 90%;
	margin: auto;
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
	gap: 25px;
	padding-bottom: 40px;
}

.card {
	background: #fff;
	border-radius: 12px;
	overflow: hidden;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.15);
	transition: .3s;
}

.card:hover {
	transform: translateY(-5px);
}

.card img {
	width: 100%;
	height: 180px;
	object-fit: cover;
}

.content {
	text-align: center;
	padding: 15px;
}

.content h3 {
	color: #222;
	margin-bottom: 10px;
}

.content p {
	color: #666;
	font-size: 15px;
	margin-bottom: 10px;
}

.price {
	color: #ff6600;
	font-size: 20px;
	font-weight: bold;
	margin-bottom: 15px;
}

button {
	background: #ff6600;
	color: white;
	border: none;
	padding: 10px 25px;
	border-radius: 6px;
	cursor: pointer;
	font-size: 15px;
}

button:hover {
	background: #e65c00;
}
</style>

</head>
<body>

	<h1>Restaurant Menu</h1>

	<div class="container">
	<%
		List<Menu> menulist=(List<Menu>)request.getAttribute("menuList");
	
		for(Menu m:menulist){
	
	%>

		<div class="card">
			<img src="<%= request.getContextPath() + m.getImagePath()%>" alt="noimage"> 
			<div class="content">
				<h3><%=m.getItemName() %></h3>
				<p><%=m.getDescription() %></p>
				<div class="price">₹<%=m.getPrice() %></div>
				
				<form action="cartServlet" method="post">
					<input type=hidden name=menuID value=<%=m.getMenuID() %>>
					<input type=hidden name=restaurantID value=<%=m.getRestaurantID() %>>
					<input type=hidden name=qty value=1>
					<input type=hidden name=action value=add>
					
					<button>Add to Cart</button>
				</form>
				
			</div>
		</div>
	<%
		}
	
	%>
		

	</div>

</body>
</html>