<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Quản lý Danh mục</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css">
</head>
<body>
	<div class="container-fluid">
		<div class="row">
			<%@ include file="../../admin/common/sidebar.jsp"%>

			<main class="col-md-9 ms-sm-auto col-lg-10 px-md-4">
				<div
					class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
					<h1 class="h2">Quản lý Danh mục</h1>
					<div class="btn-toolbar mb-2 mb-md-0">
						<a href="<c:url value='/admin/categories?action=new' />"
							class="btn btn-sm btn-outline-primary"> <i
							class="bi bi-plus-circle"></i> Thêm mới
						</a>
					</div>
				</div>

				<c:if test="${not empty param.success}">
					<div class="alert alert-success alert-dismissible fade show"
						role="alert">
						<c:choose>
							<c:when test="${param.success == 'created'}">Danh mục đã được thêm thành công!</c:when>
							<c:when test="${param.success == 'updated'}">Danh mục đã được cập nhật thành công!</c:when>
							<c:when test="${param.success == 'deleted'}">Danh mục đã được xóa thành công!</c:when>
						</c:choose>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>

				<c:if test="${not empty param.error}">
					<div class="alert alert-danger alert-dismissible fade show"
						role="alert">
						<c:choose>
							<c:when test="${param.error == 'not_found'}">Không tìm thấy danh mục!</c:when>
						</c:choose>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>

				<div class="card mb-4">
					<div class="card-header">
						<form class="row g-2" method="GET"
							action="<c:url value='/admin/categories' />">
							<input type="hidden" name="action" value="search">
							<div class="col-md-8">
								<input type="text" class="form-control" name="keyword"
									placeholder="Tìm kiếm danh mục..." value="${keyword}">
							</div>
							<div class="col-md-2">
								<button type="submit" class="btn btn-primary w-100">
									<i class="bi bi-search"></i> Tìm kiếm
								</button>
							</div>
							<div class="col-md-2">
								<a href="<c:url value='/admin/categories' />"
									class="btn btn-secondary w-100"><i
									class="bi bi-arrow-clockwise"></i> Làm mới</a>
							</div>
						</form>
					</div>
					<div class="card-body">
						<div class="table-responsive">
							<table class="table table-striped table-hover">
								<thead>
									<tr>
										<th>ID</th>
										<th>Tên danh mục</th>
										<th>Biểu tượng</th>
										<th>Người tạo</th>
										<th>Thao tác</th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="category" items="${categories}">
										<tr>
											<td>${category.cate_id}</td>
											<td>${category.cate_name}</td>
											<td><i class="${category.icons}"></i> ${category.icons}</td>
											<td>${category.user.username}</td>
											<td><a
												href="<c:url value='/admin/categories?action=edit&id=${category.cate_id}' />"
												class="btn btn-sm btn-warning"> <i class="bi bi-pencil"></i>
													Sửa
											</a> <a
												href="<c:url value='/admin/categories?action=delete&id=${category.cate_id}' />"
												class="btn btn-sm btn-danger"
												onclick="return confirm('Bạn có chắc chắn muốn xóa danh mục này?')">
													<i class="bi bi-trash"></i> Xóa
											</a></td>
										</tr>
									</c:forEach>
									<c:if test="${empty categories}">
										<tr>
											<td colspan="5" class="text-center">Không có danh mục
												nào</td>
										</tr>
									</c:if>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</main>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>