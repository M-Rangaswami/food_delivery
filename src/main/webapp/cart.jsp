<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.fooddelivery.model.Cart"%>
<%@ page import="com.fooddelivery.model.CartItem"%>
<%@ page import="java.math.BigDecimal"%>

<%
Cart cart = (Cart) session.getAttribute("cart");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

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

.header {
	background: #fc8019;
	color: white;
	text-align: center;
	padding: 20px;
	font-size: 32px;
	font-weight: bold;
}

.container {
	width: 90%;
	max-width: 1100px;
	margin: 30px auto;
}

.cart-box {
	background: #fff;
	border-radius: 10px;
	overflow: hidden;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .15);
}

.cart-header, .cart-item {
	display: grid;
	grid-template-columns: 2fr 1fr 1fr 1fr 1fr;
	align-items: center;
	padding: 18px;
}

.cart-header {
	background: #fc8019;
	color: white;
	font-weight: bold;
	font-size: 18px;
}

.cart-item {
	border-bottom: 1px solid #ddd;
}

.cart-item:last-child {
	border-bottom: none;
}

.item-name {
	font-size: 20px;
	font-weight: bold;
}

.qty-container {
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 12px;
}

.qty {
	font-size: 18px;
	font-weight: bold;
	min-width: 20px;
	text-align: center;
}

.qty-btn {
	width: 38px;
	height: 38px;
	border: none;
	border-radius: 50%;
	background: #fc8019;
	color: white;
	font-size: 22px;
	cursor: pointer;
}

.qty-btn:hover {
	background: #e46d08;
}

.remove-btn {
	background: #e53935;
	color: white;
	border: none;
	padding: 10px 18px;
	border-radius: 5px;
	cursor: pointer;
}

.remove-btn:hover {
	background: #c62828;
}

.total-box {
	margin-top: 25px;
	background: white;
	padding: 25px;
	border-radius: 10px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, .15);
	text-align: right;
}

.total-box h2 {
	color: #fc8019;
	margin-bottom: 15px;
}

.checkout-btn {
	background: #28a745;
	color: white;
	border: none;
	padding: 14px 28px;
	font-size: 18px;
	border-radius: 6px;
	cursor: pointer;
}

.checkout-btn:hover {
	background: #218838;
}

.empty {
	margin-top: 80px;
	text-align: center;
	font-size: 28px;
	color: gray;
}
.button-container{
    display:flex;
    justify-content:flex-end;
    gap:15px;
    margin-top:20px;
}

.add-more-btn{
    display:inline-block;
    background:#fc8019;
    color:white;
    text-decoration:none;
    padding:12px 24px;
    border-radius:6px;
    font-size:17px;
    font-weight:bold;
    transition:0.3s;
}

.add-more-btn:hover{
    background:#e46d08;
}

.checkout-btn{
    display:inline-block;
    background:#28a745;
    color:white;
    text-decoration:none;
    padding:12px 24px;
    border-radius:6px;
    font-size:17px;
    font-weight:bold;
    transition:0.3s;
}

.checkout-btn:hover{
    ba
</style>

</head>
<body>
	<div class="header">My Cart</div>

	<div class="container">
		<%
		Integer restaurantID=(Integer)session.getAttribute("restaurantID");
		if (restaurantID == null) {
		    out.println("<h3 style='color:red;'>Restaurant ID is NULL</h3>");
		}
		if (cart != null && !cart.getItems().isEmpty()) {

			BigDecimal grandTotal = BigDecimal.ZERO;
		%>

		<div class="cart-box">

			<div class="cart-header">
				<div>Item</div>
				<div>Price</div>
				<div>Total</div>
				<div>Quantity</div>
				<div>Action</div>
			</div>
			<%
			for (CartItem item : cart.getItems().values()) {
				grandTotal = grandTotal.add(item.getTotalPrice());
			%>
			<div class="cart-item">
				<div class="item-name"><%=item.getItemName()%></div>
				<div>
					₹<%=item.getPrice()%></div>

				<div>
					₹<%=item.getTotalPrice()%></div>

				<div class="qty-container">

					<form action="cartServlet" method="post">
						<input type="hidden" name="action" value="update"> <input
							type="hidden" name="restaurantID"
							value="<%=session.getAttribute("restaurantID")%>"> <input
							type="hidden" name="menuID" value="<%=item.getMenuID()%>">
						<input type="hidden" name="quantity" value="<%=item.getQty() - 1%>">

						<button class="qty-btn">-</button>

					</form>

					<span class="qty"><%=item.getQty()%></span>

					<form action="cartServlet" method="post">

						<input type="hidden" name="action" value="update"> <input
							type="hidden" name="restaurantID"
							value="<%=session.getAttribute("restaurantID")%>"> <input
							type="hidden" name="menuID" value="<%=item.getMenuID()%>">
						<input type="hidden" name="quantity" value="<%=item.getQty() + 1%>">

						<button class="qty-btn">+</button>
					</form>
				</div>

				<div>
					<form action="cartServlet" method="post">
						<input type="hidden" name="action" value="remove">
						 <input
							type="hidden" name="restaurantID"
							value="<%=session.getAttribute("restaurantID")%>"> 
							<input
							type="hidden" name="menuID" value="<%=item.getMenuID()%>">

						<button class="remove-btn">Remove</button>
					</form>
				</div>
			</div>
			<%
			}
			%>
		</div>

		<div class="total-box">
			<h2>
				Grand Total : ₹<%=grandTotal%></h2>
			<form action="CheckoutServlet" method="post">
				<a class="add-more-btn"
   					href="menu?restaurantID=<%=restaurantID%>">
    					Add More Items</a>
				<a class="checkout-btn" href="checkout.jsp">Proceed to Checkout</a>

			</form>

		</div>

		<%
}
else{
%>

		<div class="empty">Your Cart is Empty</div>

		<%
}
%>

	</div>

</body>
</html>