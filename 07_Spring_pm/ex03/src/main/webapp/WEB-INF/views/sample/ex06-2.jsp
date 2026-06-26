<%--
  Created by IntelliJ IDEA.
  User: student
  Date: 26. 6. 17.
  Time: 오후 2:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <h3>@RequestParam으로 전달받은 경우: EL작성시 param.속성명 으로 작성</h3>

    <h2>${param.name}</h2>
    <h2>${param.age}</h2>

    <h3>@ModelAttribute로 전달받은 경우: DTO클래스명(소문자시작).필드명</h3>
    <h2>SAMPLE DTO ${sampleDTO.name}</h2>
    <h2>SAMPLE DTO ${sampleDTO.age}</h2>
</body>
</html>
