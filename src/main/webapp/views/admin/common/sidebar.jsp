<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="col-md-3 col-lg-2 d-md-flex bg-light sidebar collapse">
    <div class="position-sticky pt-3">
        <ul class="nav flex-column">
            <li class="nav-item">
                <a class="nav-link ${param.active == 'dashboard' ? 'active' : ''}" href="<c:url value='/admin' />">
                    <i class="bi bi-speedometer2"></i>
                    Dashboard
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link ${param.active == 'categories' ? 'active' : ''}" href="<c:url value='/admin/categories' />">
                    <i class="bi bi-collection"></i>
                    Quản lý Danh mục
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link ${param.active == 'users' ? 'active' : ''}" href="<c:url value='/admin/users' />">
                    <i class="bi bi-people"></i>
                    Quản lý Người dùng
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link ${param.active == 'videos' ? 'active' : ''}" href="<c:url value='/admin/videos' />">
                    <i class="bi bi-play-btn"></i>
                    Quản lý Video
                </a>
            </li>
        </ul>
    </div>
</div>