<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="couponNumber" value="${requestScope.couponNumber}"/>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>쿠폰번호</title>
	</head>
	<body>
		<div>
			<h1>쿠폰번호는 <c:out value="${couponNumber}"/>입니다.</h1>
		</div>
	</body>
</html>