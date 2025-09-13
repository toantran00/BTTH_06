<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>
        <c:choose>
            <c:when test="${not empty category}">Chỉnh sửa Danh mục</c:when>
            <c:otherwise>Thêm mới Danh mục</c:otherwise>
        </c:choose>
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css">
</head>
<body>
    <div class="container-fluid">
        <div class="row">
            <%@ include file="../../admin/common/sidebar.jsp" %>
            
            <main class="col-md-9 ms-sm-auto col-lg-10 px-md-4">
                <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
                    <h1 class="h2">
                        <c:choose>
                            <c:when test="${not empty category}">Chỉnh sửa Danh mục</c:when>
                            <c:otherwise>Thêm mới Danh mục</c:otherwise>
                        </c:choose>
                    </h1>
                    <div class="btn-toolbar mb-2 mb-md-0">
                        <a href="<c:url value='/admin/categories' />" class="btn btn-sm btn-outline-secondary">
                            <i class="bi bi-arrow-left"></i> Quay lại
                        </a>
                    </div>
                </div>

                <div class="card">
                    <div class="card-body">
                        <form method="POST" action="<c:url value='/admin/categories' />">
                            <c:if test="${not empty category}">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="id" value="${category.cate_id}">
                            </c:if>
                            <c:if test="${empty category}">
                                <input type="hidden" name="action" value="create">
                            </c:if>
                            
                            <div class="mb-3">
                                <label for="name" class="form-label">Tên danh mục</label>
                                <input type="text" class="form-control" id="name" name="name" 
                                       value="${category.cate_name}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="icons" class="form-label">Biểu tượng (Bootstrap Icons)</label>
                                <input type="text" class="form-control" id="icons" name="icons" 
                                       value="${category.icons}" 
                                       placeholder="bi bi-collection" required>
                                <div class="form-text">Sử dụng tên class từ Bootstrap Icons, ví dụ: bi bi-collection</div>
                            </div>
                            
                            <button type="submit" class="btn btn-primary">
                                <c:choose>
                                    <c:when test="${not empty category}">Cập nhật</c:when>
                                    <c:otherwise>Thêm mới</c:otherwise>
                                </c:choose>
                            </button>
                            <a href="<c:url value='/admin/categories' />" class="btn btn-secondary">Hủy</a>
                        </form>
                    </div>
                </div>
            </main>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>