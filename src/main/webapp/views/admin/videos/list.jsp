<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Quản lý Video</title>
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
					<h1 class="h2">Quản lý Video</h1>
					<div class="btn-toolbar mb-2 mb-md-0">
						<a href="<c:url value='/admin/videos?action=new' />"
							class="btn btn-sm btn-outline-primary"> <i
							class="bi bi-plus-circle"></i> Thêm mới
						</a>
					</div>
				</div>

				<c:if test="${not empty param.success}">
					<div class="alert alert-success alert-dismissible fade show"
						role="alert">
						<c:choose>
							<c:when test="${param.success == 'created'}">Video đã được thêm thành công!</c:when>
							<c:when test="${param.success == 'updated'}">Video đã được cập nhật thành công!</c:when>
							<c:when test="${param.success == 'deleted'}">Video đã được xóa thành công!</c:when>
						</c:choose>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>

				<c:if test="${not empty param.error}">
					<div class="alert alert-danger alert-dismissible fade show"
						role="alert">
						<c:choose>
							<c:when test="${param.error == 'not_found'}">Không tìm thấy video!</c:when>
						</c:choose>
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:if>

				<div class="card mb-4">
					<div class="card-header">
						<form class="row g-2" method="GET"
							action="<c:url value='/admin/videos' />">
							<input type="hidden" name="action" value="search">
							<div class="col-md-8">
								<input type="text" class="form-control" name="keyword"
									placeholder="Tìm kiếm video..." value="${keyword}">
							</div>
							<div class="col-md-2">
								<button type="submit" class="btn btn-primary w-100">
									<i class="bi bi-search"></i> Tìm kiếm
								</button>
							</div>
							<div class="col-md-2">
								<a href="<c:url value='/admin/videos' />"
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
										<th>Tiêu đề</th>
										<th>Mô tả</th>
										<th>URL</th>
										<th>Lượt xem</th>
										<th>Trạng thái</th>
										<th>Danh mục</th>
										<th>Thao tác</th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="video" items="${videos}">
										<tr>
											<td>${video.id}</td>
											<td>${video.title}</td>
											<td>${video.description}</td>
											<td><a href="${video.url}" target="_blank">Xem video</a></td>
											<td>${video.views}</td>
											<td><c:choose>
													<c:when test="${video.active}">
														<span class="badge bg-success">Kích hoạt</span>
													</c:when>
													<c:otherwise>
														<span class="badge bg-secondary">Ẩn</span>
													</c:otherwise>
												</c:choose></td>
											<td>${video.category.cate_name}</td>
											<td><a
												href="<c:url value='/admin/videos?action=edit&id=${video.id}' />"
												class="btn btn-sm btn-warning"> <i class="bi bi-pencil"></i>
													Sửa
											</a> <a
												href="<c:url value='/admin/videos?action=delete&id=${video.id}' />"
												class="btn btn-sm btn-danger"
												onclick="return confirm('Bạn có chắc chắn muốn xóa video này?')">
													<i class="bi bi-trash"></i> Xóa
											</a></td>
										</tr>
									</c:forEach>
									<c:if test="${empty videos}">
										<tr>
											<td colspan="8" class="text-center">Không có video nào</td>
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