<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>积分兑换商品信息管理-后台管理系统</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/admin/css/css.css" />
<script type="text/javascript" src="${pageContext.request.contextPath}/admin/js/jquery.min.js"></script>
<!-- <script type="text/javascript" src="js/page.js" ></script> -->
</head>

<body>
	<div id="pageAll">
		<div class="pageTop">
			<div class="page">
				<img src="${pageContext.request.contextPath}/admin/img/coin02.png" /><span><a href="#">首页</a>&nbsp;-&nbsp;-</span>&nbsp;积分兑换商品信息查删改
			</div>
		</div>

		<div class="page">
			<!-- user页面样式 -->
			<div class="connoisseur">
				<!-- user 表格 显示 -->
				<div class="conShow">
					<table border="1" cellspacing="0" cellpadding="0">
						<tr>
							<td width="66px" class="tdColor tdC">序号</td>
							<td width="666px" class="tdColor">换购商品所需积分</td>
							<td width="435px" class="tdColor">兑换商品上架供应商</td>
							<td width="400px" class="tdColor">兑换商品名</td>
							<td width="630px" class="tdColor">兑换商品类型</td>
							<td width="130px" class="tdColor">操作</td>
						</tr>
						<c:forEach var="exchange" items="${sessionScope.exchanges}">
							<tr>
								<td style="width:265px;">${exchange.id}</td>
								<td>${exchange.integral}</td>
								<td>${exchange.admin}</td>
								<td>${exchange.goodsName}</td>
								<td>${exchange.goodsType}</td>
								<%--&PR=${exchange.productNum}&NA=${exchange.name}&PR=${exchange.price}&DI=${exchange.discountPrice}&IM=${exchange.img}&${exchange.discount}&${exchange.status}&${exchange.type}&${exchange.fitGrade}&${exchange.author}&${exchange.publishHouse}&${exchange.publishDate}&${exchange.integral}&${exchange.uploadTime}--%>
								<td><a href="exchangeUpdate.jsp?ID=${exchange.id}">
										<img class="operation" src="img/update.png">
									</a>
									<%--<a href="${pageContext.request.contextPath}/book?method=deleteexchange&?id=${exchange.id}&admin=admin}">--%>
									<img class="operation delban" src="img/delete.png" onclick="dj(${exchange.id})">
										<%--suppress CheckValidXmlInScriptTagBody --%>
								</td>
							</tr>

						</c:forEach>
					</table>

					<div class="paging">
                        <table>
                            <tr>
								<c:if test="${sessionScope.currentPage6 > 1}">
									<a href="${pageContext.request.contextPath }/exchange?method=findByPage&pageIndex6=${sessionScope.currentPage6-1}">上一页</a>
								</c:if>
								<c:if test="${sessionScope.currentPage6 <= 1}">
								<a style="background-color:gray;">上一页</a>
								</c:if>

								<c:forEach begin="1" end="${sessionScope.exchangePage}" varStatus="v">
									<a href="${pageContext.request.contextPath }/exchange?method=findByPage&pageIndex6=${v.count}">${v.count} &nbsp;</a>
								</c:forEach>

								<c:if test="${sessionScope.currentPage6 < sessionScope.exchangePage }">
									<a href="${pageContext.request.contextPath }/exchange?method=findByPage&pageIndex6=${sessionScope.currentPage6+1}">下一页</a>
								</c:if>
								<c:if test="${sessionScope.currentPage6 >= sessionScope.exchangePage}">
								<a style="background-color:gray;">下一页</a>
								</c:if>
                            </tr>
                        </table>
                    </div>
				</div>
				<!-- user 表格 显示 end-->
			</div>
			<!-- user页面样式end -->
		</div>

	</div>


	<!-- 删除弹出框 -->
	<div class="banDel">
		<div class="delete">
			<div class="close">
				<a><img src="img/shanchu.png" /></a>
			</div>
			<p class="delP1">你确定要删除此条记录吗？</p>
			<p class="delP2">
				<a href="" id="aSub" class="ok yes">确定</a><a class="ok no">取消</a>
			</p>
		</div>
	</div>
<%--suppress CheckValidXmlInScriptTagBody --%>
	<script>
        function dj(id) {
            document.querySelector("#aSub").href = "${pageContext.request.contextPath}/exchange?method=delete&id="+id;
        }
	</script>
	<!-- 删除弹出框  end-->
</body>

<script type="text/javascript">
// 广告弹出框
$(".delban").click(function(){
  $(".banDel").show();
});
$(".close").click(function(){
  $(".banDel").hide();
});
$(".no").click(function(){
  $(".banDel").hide();
});
// 广告弹出框 end
</script>
</html>