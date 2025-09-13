<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title><c:choose>
		<c:when test="${not empty video}">Chỉnh sửa Video</c:when>
		<c:otherwise>Thêm mới Video</c:otherwise>
	</c:choose></title>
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
					<h1 class="h2">
						<c:choose>
							<c:when test="${not empty video}">Chỉnh sửa Video</c:when>
							<c:otherwise>Thêm mới Video</c:otherwise>
						</c:choose>
					</h1>
					<div class="btn-toolbar mb-2 mb-md-0">
						<a href="<c:url value='/admin/videos' />"
							class="btn btn-sm btn-outline-secondary"> <i
							class="bi bi-arrow-left"></i> Quay lại
						</a>
					</div>
				</div>

				<div class="card">
					<div class="card-body">
						<form method="POST" action="<c:url value='/admin/videos' />">
							<c:if test="${not empty video}">
								<input type="hidden" name="action" value="update">
								<input type="hidden" name="id" value="${video.id}">
							</c:if>
							<c:if test="${empty video}">
								<input type="hidden" name="action" value="create">
							</c:if>

							<div class="mb-3">
								<label for="title" class="form-label">Tiêu đề</label> <input
									type="text" class="form-control" id="title" name="title"
									value="${video.title}" required>
							</div>

							<div class="mb-3">
								<label for="description" class="form-label">Mô tả</label>
								<textarea class="form-control" id="description"
									name="description" rows="3">${video.description}</textarea>
							</div>

							<div class="mb-3">
								<label for="url" class="form-label">URL Video</label> <input
									type="url" class="form-control" id="url" name="url"
									value="${video.url}" required>
							</div>

							<div class="row">
								<div class="col-md-6 mb-3">
									<label for="category" class="form-label">Danh mục</label> <select
										class="form-select" id="category" name="category" required>
										<option value="">-- Chọn danh mục --</option>
										<c:forEach var="category" items="${categories}">
											<option value="${category.cate_id}"
												${video.category.cate_id == category.cate_id ? 'selected' : ''}>
												${category.cate_name}</option>
										</c:forEach>
									</select>
								</div>

								<div class="col-md-6 mb-3">
									<label for="active" class="form-label">Trạng thái</label> <select
										class="form-select" id="active" name="active" required>
										<option value="true" ${video.active ? 'selected' : ''}>Kích
											hoạt</option>
										<option value="false" ${not video.active ? 'selected' : ''}>Ẩn</option>
									</select>
								</div>
							</div>

							<button type="submit" class="btn btn-primary">
								<c:choose>
									<c:when test="${not empty video}">Cập nhật</c:when>
									<c:otherwise>Thêm mới</c:otherwise>
								</c:choose>
							</button>
							<a href="<c:url value='/admin/videos' />"
								class="btn btn-secondary">Hủy</a>
						</form>
					</div>
				</div>
			</main>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>