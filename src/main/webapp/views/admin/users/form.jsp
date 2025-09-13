<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Chỉnh sửa Người dùng</title>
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
					<h1 class="h2">Chỉnh sửa Người dùng</h1>
					<div class="btn-toolbar mb-2 mb-md-0">
						<a href="<c:url value='/admin/users' />"
							class="btn btn-sm btn-outline-secondary"> <i
							class="bi bi-arrow-left"></i> Quay lại
						</a>
					</div>
				</div>

				<div class="card">
					<div class="card-body">
						<form method="POST" action="<c:url value='/admin/users' />">
							<input type="hidden" name="action" value="update"> <input
								type="hidden" name="id" value="${user.id}">

							<div class="row">
								<div class="col-md-6 mb-3">
									<label for="username" class="form-label">Tên đăng nhập</label>
									<input type="text" class="form-control" id="username"
										name="username" value="${user.username}" required>
								</div>

								<div class="col-md-6 mb-3">
									<label for="email" class="form-label">Email</label> <input
										type="email" class="form-control" id="email" name="email"
										value="${user.email}" required>
								</div>
							</div>

							<div class="row">
								<div class="col-md-6 mb-3">
									<label for="fullname" class="form-label">Họ tên</label> <input
										type="text" class="form-control" id="fullname" name="fullname"
										value="${user.fullname}" required>
								</div>

								<div class="col-md-6 mb-3">
									<label for="phone" class="form-label">Số điện thoại</label> <input
										type="text" class="form-control" id="phone" name="phone"
										value="${user.phone}">
								</div>
							</div>

							<div class="mb-3">
								<label for="roleid" class="form-label">Vai trò</label> <select
									class="form-select" id="roleid" name="roleid" required>
									<option value="1" ${user.roleid == 1 ? 'selected' : ''}>Người
										dùng</option>
									<option value="2" ${user.roleid == 2 ? 'selected' : ''}>Quản
										lý</option>
									<option value="3" ${user.roleid == 3 ? 'selected' : ''}>Quản
										trị viên</option>
								</select>
							</div>

							<button type="submit" class="btn btn-primary">Cập nhật</button>
							<a href="<c:url value='/admin/users' />"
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