<%-- 
    Document   : successDatVe
    Created on : Mar 22, 2024, 1:38:11 PM
    Author     : nguyenbao
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Success</title>
        <script type="text/javascript">
        function returnToLoginPage() {
            window.location.href = "homeUser.jsp";
            }
        </script>
    </head>
    <body>
        <script type="text/javascript">
            alert("Đặt vé thành công.");
            returnToLoginPage();
        </script>
    </body>
</html>
