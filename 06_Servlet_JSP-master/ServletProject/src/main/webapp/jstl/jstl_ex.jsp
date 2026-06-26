<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core"   %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"  %>
<%@ taglib prefix="fn"  uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <title>JSTL 예제</title>
</head>
<body>
    <%-- 예제 코드 작성 --%>
    <c:set var="username" value="KB_User" scope="request" />
    <p>사용자 이름: ${username}</p>

    <c:set var="message" value="<b>Hello</b> JSTL!" />
    <p>이스케이프 안 함: <c:out value="${message}" escapeXml="false" /></p>
    <p>이스케이프 함: <c:out value="${message}" /></p>
    <c:set var="undefinedVar" />
    <p>기본값: <c:out value="${undefinedVar}" default="값이 없습니다" /></p>
</body>
</html>