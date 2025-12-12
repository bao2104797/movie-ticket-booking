<%-- 
    Document   : errorReg
    Created on : Mar 19, 2024, 3:23:30 PM
    Author     : nguyenbao
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Error</title>
        <script type="text/javascript">
        function returnToLoginPage() {
            window.location.href = "index.jsp";
            }
        </script>
    </head>
    <body>
        <script type="text/javascript">
            alert("Đăng nhập không thành công. Vui lòng thử lại.");
            returnToLoginPage();
        </script>
    </body>
</html>
