<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>会员注册-有点</title>
<link rel="stylesheet" type="text/css" href="css/css.css" />
<script type="text/javascript" src="js/jquery.min.js"></script>
</head>
<body>
	<div id="pageAll">
		<div class="pageTop">
			<div class="page">
				<img src="img/coin02.png" /><span><a href="#">首页</a>&nbsp;-&nbsp;<a
					href="#">公共管理</a>&nbsp;-</span>&nbsp;会员注册
			</div>
		</div>
		<div class="page ">
			<!-- 会员注册页面样式 -->
			<div class="banneradd bor">
				<div class="baTopNo">
					<span>会员注册</span>
				</div>
				<div class="baBody">
					<form action="${pageContext.request.contextPath}/user?method=add" method="post" id="form">
					<div class="bbD">
						手机号：<input type="text" class="input3" name="phone" />
					</div>
					<div class="bbD">
						密码：<input type="password" class="input3" name="password" />
					</div>
					<div class="bbD">
						邮箱：<input type="text" class="input3" name="email" />
					</div>
					<div class="bbD">
						家庭电话：<input type="text" class="input3" name="familyPhone" />
					</div>
					<div class="bbD">
						qq：<input type="text" class="input3" name="qq" />
					</div>
					<div class="bbD">
						积分：<input type="text" class="input3" name="integral" />
					</div>
					</form>
					<div class="bbD">
						<p class="bbDP">
							<a href="javascript:void(0)" class="btn_ok btn_yes" onclick="tj()">提交</a>
							<a class="btn_ok btn_no" href="userQuery.jsp">取消</a>
						</p>
					</div>
				</div>
			</div>

			<!-- 会员注册页面样式end -->
		</div>
	</div>
<script>
	function tj() {
	    alert("添加成功");
		document.getElementById("form").submit();
    }
</script>
</body>
</html>