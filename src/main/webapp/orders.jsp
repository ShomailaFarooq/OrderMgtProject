<%@ page language="java" import="java.util.List,com.demo.beans.Product,com.demo.dao.ProductDao,com.demo.dao.ProductDaoImpl" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%> 
 <%@page import="java.util.ArrayList"%>

<%@page import="com.demo.dao.ProductDaoImpl" %>
<%@page import="com.demo.beans.Product" %>
<html>
<head>

<title>Orders</title>
<script src="./js/cartscript.js"></script>
</head>
<body>

<%
ProductDao daoObj = new ProductDaoImpl();
ArrayList<Product> tempList =daoObj.getProductList() ;
pageContext.setAttribute("plis",tempList);

%>
<h1>Product List</h1>
<br>
<form action="#">
<div class="cart">
<table border=1>
<tr class="class-row" bgcolor="00FF7F">
			<th><b>Product Id</b></th>
			<th><b>Category</b></th>
			<th><b>Price</b></th>	
			<th><b>Quantity</b></th>
			<!-- <th><b>Total Price</b></th> -->
			<th><b>Action</b></th>
		</tr>

<c:forEach items="${plis}" var="product">
		<tr>
			<td>${product.pid}</td>
			<td class="category">${product.category }</td>
			<td class="price">${product.pprice }</td>		
			<td><input class="product-quantity" type="number"></td>
			<%-- <c:set var ="tp" value="${param.qty*product.pprice}"/> --%>
			<%-- <td><input type = "text" name = "tprice" value ="${tp}"></td> --%>
			<!-- <td><div id="ship"></div></td> -->
	        <td><input type="checkbox" name="checkedProducts" value=${product.pid }></td>
	   </tr>
</c:forEach>
</table>
<br><br>
Shipping Cost
<div id="ship"></div>
<br><br>
Total Cost
<div id="display"></div>
</div>
<!-- <button type="submit" name="btn" onclick="/CalculateShippingCost">Add Products</button>
<input type="submit" value="Calculate Shipping Cost"> -->
</form>

</body>
</html>