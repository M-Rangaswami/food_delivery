<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
    <%@ page import="com.fooddelivery.model.Cart"%>
    <%@ page import="com.fooddelivery.model.CartItem"%>
<%@ page import="java.math.BigDecimal"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout Page</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#f5f5f5;
    padding:30px;
}

.container{
    display:flex;
    justify-content:space-between;
    gap:30px;
}

.left{
    width:65%;
    background:#fff;
    padding:30px;
    border-radius:10px;
    box-shadow:0 0 10px rgba(0,0,0,0.1);
}

.right{
    width:35%;
    background:#fff;
    padding:25px;
    border-radius:10px;
    box-shadow:0 0 10px rgba(0,0,0,0.1);
    height:fit-content;
}

h2{
    color:#fc8019;
    margin-bottom:20px;
}

label{
    font-weight:bold;
    display:block;
    margin-top:15px;
}

input[type=text],
input[type=tel],
textarea{
    width:100%;
    padding:12px;
    margin-top:8px;
    border:1px solid #ccc;
    border-radius:5px;
    font-size:15px;
}

textarea{
    resize:none;
}

.payment{
    margin-top:20px;
}

.payment label{
    font-weight:normal;
    margin:12px 0;
}

.cart-item,
.bill,
.total{
    display:flex;
    justify-content:space-between;
    margin:15px 0;
}

.total{
    font-size:20px;
    font-weight:bold;
}

hr{
    margin:15px 0;
}

button{
    width:100%;
    padding:15px;
    background:#fc8019;
    color:white;
    border:none;
    border-radius:5px;
    font-size:18px;
    cursor:pointer;
}

button:hover{
    background:#e66b00;
}
</style>

</head>
<body>

<div class="container">

    <!-- Left Side -->
    <div class="left">

        <h2>Delivery Details</h2>

        <label>Full Name</label>
        <input type="text" placeholder="Enter your name">

        <label>Phone Number</label>
        <input type="tel" placeholder="Enter phone number">

        <label>Delivery Address</label>
        <textarea rows="5" placeholder="Enter complete address"></textarea>

        <div class="payment">

            <h2>Payment Method</h2>

            <label><input type="radio" name="payment"> UPI</label>

            <label><input type="radio" name="payment"> Credit / Debit Card</label>

            <label><input type="radio" name="payment"> Cash on Delivery</label>

            <label><input type="radio" name="payment"> Net Banking</label>

        </div>

    </div>

    <!-- Right Side -->
    <div class="right">

        <h2>Order Summary</h2>
		<%
		Cart cart=(Cart)session.getAttribute("cart");
		double itemTotal=0;
		double dc=30;
		double pf=10;
		double gst=42;
		if (cart == null) {
		    out.println("Cart is NULL");
		} else {
		    out.println("Cart Size: " + cart.getItems().size());
		}
		if(cart!=null && !cart.getItems().isEmpty()){
			
			for(CartItem item:cart.getItems().values())
			{
				itemTotal +=+item.getTotalPrice().doubleValue();
			}
		}
		
		double grandTotal = itemTotal + dc + pf + gst;
		
		
		%>
		<%
				if(cart!=null && !cart.getItems().isEmpty()){
			
			for(CartItem item:cart.getItems().values())
			{
				%>	
				
				<div class="cart-item">
            <span><%=item.getItemName() %></span>
            <span>Quantity <%=item.getQty() %></span>
            <span>₹<%=item.getTotalPrice() %></span>
        </div>
				
				
				
				<% 
				
			}
		}
		
		%>
        

       

        <hr>

        <div class="bill">
            <span>Item Total</span>
            <span>₹<%=itemTotal %></span>
        </div>

        <div class="bill">
            <span>Delivery Charges</span>
            <span>₹<%=dc %></span>
        </div>
        <div class="bill">
            <span>platform Fee</span>
            <span>₹<%=pf %></span>
        </div>

        <div class="bill">
            <span>GST</span>
            <span>₹<%=gst %></span>
        </div>

        <div class="bill">
            <span>Delivery Time</span>
            <span>30 Minutes</span>
        </div>

        <hr>

        <div class="total">
            <span>Total</span>
            <span>₹<%=grandTotal %></span>
        </div>

        <br>

        <button>Place Order</button>

    </div>

</div>

</body>
</html>