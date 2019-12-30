<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>首页左侧导航-后台管理系统</title>
    <link rel="stylesheet" type="text/css" href="../css/public.css"/>
    <script type="text/javascript" src="../js/jquery.min.js"></script>
    <script type="text/javascript" src="../js/public.js"></script>
    <head></head>

<body id="bg">
<!-- 左边节点 -->
<div class="container">

    <div class="leftsidebar_box">
        <a href="../main.jsp" target="main">
            <div class="line">
                <img src="../img/coin01.png"/>&nbsp;&nbsp;首页
            </div>
        </a>
        <!-- <dl class="system_log">
        <dt><img class="icon1" src="../img/coin01.png" /><img class="icon2"src="../img/coin02.png" />
            首页<img class="icon3" src="../img/coin19.png" /><img class="icon4" src="../img/coin20.png" /></dt>
    </dl> -->
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin03.png"/>
                <img class="icon2" src="../img/coin04.png"/> 商品基本信息管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22"
                     src="../img/coin222.png"/>
                <a class="cks" href="../bookAdd.jsp" target="main">添加书籍</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a class="cks" href="../bookQuery.jsp" target="main">查询书籍</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin05.png"/>
                <img class="icon2" src="../img/coin06.png"/> 商品评论管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a class="cks" href="../remarkAdd.jsp" target="main">评论增删管理</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a class="cks" href="../remarkQuery.jsp" target="main">评论查询管理</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin03.png"/>
                <img class="icon2" src="../img/coin04.png"/> 促销商品管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22"
                     src="../img/coin222.png"/>
                <a class="cks" href="../bookPromotionAdd.jsp" target="main">添加促销书籍</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a class="cks" href="../bookPromotionQuery.jsp" target="main">查询促销书籍</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin10.png"/>
                <img class="icon2" src="../img/coin09.png"/> 商品订单状态查询管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../ordersQuery.jsp" target="main" class="cks">订单状态管理</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../ordersSaleQuery.jsp" target="main" class="cks">商品销售额</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>

        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin11.png"/>
                <img class="icon2" src="../img/coin12.png"/> 积分兑换商品信息管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../exchangeAdd.jsp" target="main" class="cks">积分兑换商品增</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../exchangeQuery.jsp" target="main" class="cks">积分兑换商品查删改</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin11.png"/>
                <img class="icon2" src="../img/coin12.png"/> 积分兑换记录信息管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../recordQuery.jsp" target="main" class="cks">积分兑换记录查删</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coin07.png"/>
                <img class="icon2" src="../img/coin08.png"/> 会员管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../userQuery.jsp" target="main" class="cks">会员管理</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>
        <dl class="system_log">
            <dt>
                <img class="icon1" src="../img/coinL1.png"/>
                <img class="icon2" src="../img/coinL2.png"/> 系统管理
                <img class="icon3" src="../img/coin19.png"/>
                <img class="icon4" src="../img/coin20.png"/>
            </dt>
            <dd>
                <img class="coin11" src="../img/coin111.png"/>
                <img class="coin22" src="../img/coin222.png"/>
                <a href="../changepwd.jsp" target="main" class="cks">修改密码</a>
                <img class="icon5" src="../img/coin21.png"/>
            </dd>
        </dl>

    </div>

</div>
</body>
</html>
