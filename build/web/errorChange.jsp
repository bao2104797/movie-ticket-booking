<%-- 
    Document   : errorChange
    Created on : Mar 20, 2024, 7:57:31 AM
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
            window.location.href = "accountUser.jsp";
            }
        </script>
    </head>
    <body>
        <script type="text/javascript">
            alert("Đổi mật khẩu không thành công. Vui lòng thử lại.");
            returnToLoginPage();
        </script>
    </body>
</html>
