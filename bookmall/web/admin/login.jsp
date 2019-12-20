<%--
  Created by IntelliJ IDEA.
  User: kingry lee
  Date: 2019/12/20
  Time: 9:31
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body class="body_login">
<div class="login_t">
    <div class="login_logo"><a href="" target="_blank" ></a></div>
    <div class="login_title">欢迎登陆</div>
    <div class="login_txt"><img src="../user/img/login_03.jpg" width="285" height="26" /></div>
</div>
<div class="login_c">
    <div class="login_c_left"><img src="../user/img/login_f.jpg" width="369" height="314" /></div>
    <div class="login_c_right">
        <dl>
            <dt>账&nbsp;&nbsp;&nbsp;号：</dt>
            <dd><input name="names" type="text"  class="username"/></dd>
        </dl>
        <dl>
            <dt>密&nbsp;&nbsp;&nbsp;码：</dt>
            <dd><input name="names" type="password"  class="password"/></dd>
        </dl>
        <dl>
            <dt>验证码：</dt>
            <dd>
                <input name="names" type="text"  class="yzm_txt"/>
                <div class="yzm"><img src="images/login_07.jpg" width="82" height="30" /></div>
                <div class="yzm_ot"><a href="">看不清换一张</a></div>
            </dd>
        </dl>
        <div class="login_butt">
            <input name="dl" type="button" class="bts"  value="登陆"/>
            <input name="qx" type="button" class="bts"  value="取消"/>
        </div>
        <div class="login_zc">
            <a href="" target="_blank" class="login_zc1">忘记登陆密码</a>
            <a href="" target="_blank" class="login_zc2">免费注册</a>
        </div>
    </div>
</div>
<div class="footer_m mar38">
    <div class="footer_nav">
        <a href="" target="_blank">关于我们</a>|
        <a href="" target="_blank">联系我们</a>|
        <a href="" target="_blank">人才招聘</a>|
        <a href="" target="_blank">广告服务</a>|
        <a href="" target="_blank">友情链接</a>|
        <a href="" target="_blank">销售联盟</a>|
        <a href="" target="_blank">公司简介</a>
    </div>
    <div class="footer_copyright">
        网络文化经营许可证鄂网文[2015]0278-060号  Copyright © 2015-2018  版权所有
    </div>
</div>
</body>
</html>
