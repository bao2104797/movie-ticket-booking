<%-- 
    Document   : accountUser
    Created on : Mar 19, 2024, 12:43:25 PM
    Author     : nguyenbao
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Interstellar</title>
        <!-- Bootstrap -->
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css"
              integrity="sha384-xOolHFLEh07PJGoPkLv1IbcEPTNtaed2xpHsD9ESMhqIYd0nLMwNLD69Npy4HI+N" crossorigin="anonymous" />
        <!-- Wow JS -->
        <link rel="stylesheet" href="css/animate.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/animate.css/4.1.1/animate.min.css" />
        <!-- Icons -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"
              integrity="sha512-DTOQO9RWCH3ppGqcWaEA1BIZOC6xxalwEsw9c2QQeAIftl+Vegovlnee1c9QX4TctnWMn13TZye+giMm8e2LwA=="
              crossorigin="anonymous" referrerpolicy="no-referrer" />
        <!-- Slick -->
        <link rel="stylesheet" type="text/css" href="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.css" />
        <link rel="stylesheet" type="text/css" href="https://kenwheeler.github.io/slick/slick/slick-theme.css">
        <!-- Private -->
        <link rel="stylesheet" href="./css/base.css">
        <link rel="stylesheet" href="./css/style-account.css">
    </head>
    <body>
        <%
            String name = (String)session.getAttribute("tennguoidung");
            if ( name == null || session.getAttribute("tennguoidung") == null) {
                // Nếu không có session -> chuyển hướng về trang đăng nhập
                response.sendRedirect("./index.jsp");
            }
        %>
        <!-- Header -->
        <header class="header">
            <div class="header-one">
                <div class="container-header">
                    <div class="inner-header-one">
                        <div class="inner-logo">
                            <a href="./homeUser.jsp">
                                <div class="logo">
                                    <i class="fa-solid fa-film"></i>
                                </div>
                                <div>
                                    <span>Interstellar</span>
                                </div>
                            </a>
                        </div>
                        <div class="inner-book">
                            <form action="controlListFilm" method="post">
                                <button class="btn-book">
                                    <div>
                                        <i class="fa-solid fa-ticket"></i>
                                    </div>
                                    <div>
                                        <span>BOOK TICKETS</span>
                                    </div>
                                </button>
                            </form>
                        </div>
                        <div class="inner-search">
                            <form action="controlSearch" method="post">
                                <div class="search-pace">
                                    <div class="inp-search">
                                        <input type="text" placeholder="Find movies here" name="ten_phim">
                                    </div>
                                    <button class="icon-search">
                                        <i class="fa-solid fa-magnifying-glass"></i>
                                    </button>

                                </div>
                            </form>
                        </div>
                        <div class="inner-account">
                            <form action="controlAccount" method="post">
                                <button class="btn-account">
                                    <i class="fa-regular fa-circle-user"></i>
                                </button>
                            </form>
                            <form action="controlOutUser" method="get">
                                <button class="btn-logout">
                                    <i class="fa-solid fa-right-from-bracket"></i>
                                </button>
                            </form>
                        </div> 
                    </div>
                </div>
            </div>
            <div class="header-two">
                <div class="container-header">
                    <div class="inner-header-two">
                        <div class="box-left">
                            <div class="hello-user animate__animated animate__wobble">
                                <span>Hello, <%=name%></span>
                            </div>
                        </div>
                        <div class="box-right">
                            <div class="links">
                                <a href="#">Promotion</a>
                            </div>
                            <div class="links">
                                <a href="#">Event rental</a>
                            </div>
                            <div class="links">
                                <a href="#">Other services</a>
                            </div>
                            <div class="links">
                                <a href="#">Introduce</a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </header>
        <!-- End Header -->

        <!-- Section-One -->
        <div class="section-one">
            <div class="container">
                <div class="row">
                    <div class="col-xl-4">
                        <div class="tools animate__animated animate__backInLeft">
                            <div class="user">
                                <div class="user-icon">
                                    <i class="fa-regular fa-circle-user"></i>
                                </div>
                                <div class="user-name">
                                    <h3><%=name%></h3>
                                </div>
                            </div>
                            <div class="info-user">
                                <a href="./accountUser.jsp">Customer information</a>
                            </div>
                            <div class="history-user">
                                <a href="./history.jsp">Purchase history</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-xl-8">
                        <div class="content animate__animated animate__backInRight">
                            <div class="title">
                                <h1>CUSTOMER INFORMATION</h1>
                            </div>
                            <div class="infomation">
                                <form action="controlSaveInfo" method="post">
                                    <div class="inner-title">
                                        <h2>INFORMATION</h2>
                                    </div>
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Full name</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="text" name="ho_va_ten" value="${iduser.getHoVaten()}">
                                        </div>
                                    </div>
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Phone number</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="text" name="so_dien_thoai" value="${iduser.getSoDienthoai()}">
                                        </div>
                                    </div>
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Email</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="text" name="email" value="${iduser.getEmail()}">
                                        </div>
                                    </div>
                                    <div class="change-info">
                                        <button class="btn-change-info">SAVE INFORMATION</button>
                                    </div>
                                </form>
                            </div>
                            <div class="chpwd">
                                <div class="inner-title">
                                    <h2>CHANGE PASSWORD</h2>
                                </div>
                                <form action="controlSavePwd" method="post">
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Enter old password</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="password" name="pwd_old">
                                        </div>
                                    </div>
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Enter your new password</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="password" name="pwd_new1">
                                        </div>
                                    </div>
                                    <div class="inner-item">
                                        <div class="item-title">
                                            <p>Enter a new password</p>
                                        </div>
                                        <div class="item-inp">
                                            <input type="password" name="pwd_new2">
                                        </div>
                                    </div>
                                    <div class="change-password">
                                        <button class="btn-change-password">CHANGE PASSWORD</button>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>

                </div>
            </div>
        </div>
        <!-- End Section-One -->

        <!-- Footer -->
        <footer class="footer">
            <div class="container">
                <div class="row">
                    <div class="col-xl-4">
                        <div class="ft-main">
                            <div class="ft-logo">
                                <a href="#">
                                    <div class="logo">
                                        <i class="fa-solid fa-film"></i>
                                    </div>
                                    <div>
                                        <span>Interstellar</span>
                                    </div>
                                </a>
                            </div>
                            <div class="ft-socials">
                                <a href="#">
                                    <i class="fa-brands fa-facebook"></i>
                                </a>
                                <a href="#">
                                    <i class="fa-brands fa-instagram"></i>
                                </a>
                                <a href="#">
                                    <i class="fa-brands fa-youtube"></i>
                                </a>
                                <a href="#">
                                    <i class="fa-brands fa-tiktok"></i>
                                </a>
                            </div>
                            <div class="inner-book">
                                <a href="#">
                                    <div>
                                        <i class="fa-solid fa-ticket"></i>
                                    </div>
                                    <div>
                                        <span>BOOK TICKETS</span>
                                    </div>
                                </a>
                            </div>
                        </div>
                    </div>
                    <div class="col-xl-2">
                        <div class="list-links">
                            <table>
                                <thead>
                                    <tr>
                                        <th>ACCOUNT</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>Log in</td>
                                    </tr>
                                    <tr>
                                        <td>Register</td>
                                    </tr>
                                    <tr>
                                        <td>Membership</td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <div class="col-xl-2">
                        <div class="list-links">
                            <table>
                                <thead>
                                    <tr>
                                        <th>EVENT RENTAL</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>Rent a theater</td>
                                    </tr>
                                    <tr>
                                        <td>Other types of rentals</td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <div class="col-xl-2">
                        <div class="list-links">
                            <table>
                                <thead>
                                    <tr>
                                        <th>WATCH A MOVIE</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>Movie is showing</td>
                                    </tr>
                                    <tr>
                                        <td>Movie coming soon</td>
                                    </tr>
                                    <tr>
                                        <td>Special screening</td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <div class="col-xl-2">
                        <div class="list-links">
                            <table>
                                <thead>
                                    <tr>
                                        <th>CINESTAR</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>Introduce</td>
                                    </tr>
                                    <tr>
                                        <td>Contact</td>
                                    </tr>
                                    <tr>
                                        <td>Recruitment</td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </footer>
        <!-- End Footer -->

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
        <!-- Slick -->
        <script type="text/javascript" src="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.min.js"></script>
    </body>
</html>
