<%-- 
    Document   : regUser
    Created on : Mar 4, 2024, 5:53:29 PM
    Author     : nguyenbao
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Interstellar</title>
        <!-- Bootstrap -->
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css"
              integrity="sha384-xOolHFLEh07PJGoPkLv1IbcEPTNtaed2xpHsD9ESMhqIYd0nLMwNLD69Npy4HI+N" crossorigin="anonymous" />
        <!-- Wow JS -->
        <link rel="stylesheet" href="css/animate.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css" />
        <!-- Private -->
        <link rel="stylesheet" href="./css/base.css" />
        <link rel="stylesheet" href="./css/style-index.css" />
    </head>
    <body>
        <div class="section-main">
            <div class="container">
                <div class="main animate__animated animate__backInRight">
                    <div class="row">
                        <div class="col-12">
                            <div class="inner-main">
                                <div class="inner-title">
                                    <h1 class="animate__animated animate__fadeInLeft animate__delay-1s">REGISTER</h1>
                                </div>
                                <div class="inner-content">
                                    <form action="controlRegUser" method="post">
                                        <div class="elements">
                                            <div class="element-title">Full Name</div>
                                            <div class="elements-input">
                                                <input type="text" name="ten_nguoi_dung" required>
                                            </div>
                                            <div class="element-title">Account</div>
                                            <div class="elements-input">
                                                <input type="text" name="tai_khoan" required>
                                            </div>
                                            <div class="element-title">Password</div>
                                            <div class="elements-input">
                                                <input type="password" name="mat_khau" required>
                                            </div>
                                        </div>
                                        <div class="suggest">
                                            <a href="./index.jsp">Do you have an account yet?</a>
                                        </div>
                                        <div class="btn-login">
                                            <button type="submit" class="animate__animated animate__backInUp animate__delay-1s">Register</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <!-- Bootstrap -->
        <script src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.slim.min.js"
                integrity="sha384-DfXdz2htPH0lsSSs5nCTpuj/zy4C+OGpamoFVy38MVBnE+IbbVYUew+OrCXaRkfj"
        crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"
                integrity="sha384-Fy6S3B9q64WdZWQUiU+q4/2Lc9npb8tCaSX9FK7E8HnRr0Jz8D6OP9dO5Vg3Q9ct"
        crossorigin="anonymous"></script>
        <!-- Wow JS -->
        <script src="js/wow.min.js"></script>
        <script>
            new WOW().init();
        </script>
    </body>
</html>
