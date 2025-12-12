<%-- 
    Document   : thanhtoan
    Created on : Apr 29, 2024, 8:59:26 AM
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
        <link rel="stylesheet" href="./css/style-thanhtoan.css" />
    </head>
    <body>
        <div class="section-main">
            <div class="container">
                <div class="main animate__animated animate__backInRight">
                    <div class="row">
                        <div class="col-12">
                            <div class="inner-main">
                                <div class="inner-title">
                                    <h1 class="animate__animated animate__fadeInLeft animate__delay-1s">PAY</h1>
                                </div>
                                <div class="inner-content">
                                    <div class="elements">
                                        <div style="color: red;" class="element-title">Price: ${sessionScope.giaTien}</div>
                                        <div class="element-title">Card number</div>
                                        <div class="elements-input">
                                            <input type="text" required>
                                        </div>
                                        <div class="element-title">PIN</div>
                                        <div class="elements-input">
                                            <input type="password" required>
                                        </div>
                                        <div class="element-title">Account name</div>
                                        <div class="elements-input">
                                            <input type="text" required>
                                        </div>
                                    </div>
                                    <div class="btn-pay">
                                        <form action="controlPayCancel" method="post">
                                            <button type="submit" class="animate__animated animate__backInUp animate__delay-1s">Cancel</button>
                                        </form>
                                        <form action="controlPayAccept" method="post">
                                            <button type="submit" class="animate__animated animate__backInUp animate__delay-1s">Accept</button>
                                        </form>

                                    </div>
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
