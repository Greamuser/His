<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/include/taglib.jsp"%>
<html>
	<head>
		<meta charset="utf-8">
		<title></title>
	</head>
	<body>
		<!-- header 作为公共模板头部 -->
		<header class="header">
			<div class="navbar navbar-fixed-top">
				<div class="container-fluid">
					<a href="${ctx}/registration/OnsiteRegistrationServlet?action=toDo" class="logo navbar-logo">东软云医院HIS</a>
					<span class="logo navbar-slogan">v1.0</span>
					<nav id="navbar-userbar" class="nav navbar-nav">
						<ul class="cl">
							<li>超级管理员</li>
							<li class="dropDown dropDown_hover" id="dropDown_A"> 
								<span class="dropDown_A" >${ realname }</span>
								<ul class="dropDown-menu" id="dropDown_menu">
									<li><a href="#">个人信息</a></li>
									<li><a href="#">切换账户</a></li>
									<li><a href="${ ctx }/LogoutServlet">退出</a></li>
								</ul>
							</li>							
						</ul>
					</nav>
				</div>
			</div>
		</header>
		<!-- aside 作为公共模板菜单 -->
		<aside class="aside">
			<div class="menu_dropdown">
				<dl>
					<dt id="aside_dt_1">挂号收费</dt>
					<dd id="aside_dd_1">
						<ul>
							<li><a href="${ctx}/registration/OnsiteRegistrationServlet?action=toDo">窗口挂号</a></li>
							<li><a href="${ctx}/registration/RegistrationRecordServlet?action=toDo">窗口退号</a></li>
						</ul>
					</dd>
				</dl>
				<dl>
					<dt id="aside_dt_2">门诊医生</dt>
					<dd id="aside_dd_2">
						<ul>
							<li><a href="${ctx}/physician/PhysicianPatientServlet?action=toDo">患者查看</a></li>
							<li><a href="${ctx}/physician/HomeMedicalRecordServlet?action=toDo">病例首页</a></li>
							<li><a href="${ctx}/physician/WritePrescriptionServlet?action=toDo">开设处方</a></li>
						</ul>
					</dd>
				</dl>
				<dl>
					<dt id="aside_dt_3">药房管理</dt>
					<dd id="aside_dd_3">
						<ul>
							<li><a href="${ctx}/drugstore/GiveMedicineServlet?action=toDo">药房发药</a></li>
						</ul>
					</dd>
				</dl>
			</div>
		</aside>
		<!-- main 作为公共模板页面主体 -->
		<section class="section-main">
			<nav class="breakcrumb">
				<span>门诊医生 &gt;</span>
				<span>开设处方 &gt;</span>
				<span>增加药品</span>
			</nav>
			<div class="view-main">
				<div class="view-main-header">
					<form action="${ctx}/physician/WritePrescriptionServlet?action=searchDrug" method="post">
					
					<div style="line-height: 45px;">
						<span style="width: 25%;display: inline-block;">
							<span style="width: 90%;display: inline-block;">
								<input  type="text" name="drug_code" placeholder="输入药品编码" style="width: 90%;"/>
							</span>
						</span>
						<span style="width: 25%;display: inline-block;">
							<span style="width: 90%;display: inline-block;">
								<input  type="text" name="drug_name" placeholder="输入药品名称" style="width: 90%;"/>
							</span>
						</span>
						<input type="submit" class="view-main-header-button view-main-header-button-2" value="搜索"/>
						
					</div>
					</form>
				</div>
				<div style="line-height: 45px;">
					<span style="font-weight: 700;">基本信息：</span>
				</div>
				<table class="view-main-table">
					<thead>
						<tr class="view-main-table-header-tr">
							<th class="view-main-table-header-th"></th>
							<th class="view-main-table-header-th">编号</th>
							<th class="view-main-table-header-th">药品编码</th>
							<th class="view-main-table-header-th">药品名称</th>
							<th class="view-main-table-header-th">药品规格</th>
							<th class="view-main-table-header-th">包装单位</th>
							<th class="view-main-table-header-th">生产厂家</th>
							<th class="view-main-table-header-th">单价</th>
						</tr>
					</thead>
					<tbody>
						<form id="drugForm" action="${ctx}/physician/WritePrescriptionServlet?action=addDrug" method="post">
						<c:forEach items="${requestScope.drugList}" var="drug" varStatus="status">
						<tr class="view-main-table-body-tr">
							<td class="view-main-table-body-td">
								<input name="drugIds"  type="checkbox" value="${ drug.id }"/>
							</td>
							<td class="view-main-table-body-td">${status.count}</td>
							<td class="view-main-table-body-td">${drug.drug_code}</td>
							<td class="view-main-table-body-td">${drug.drug_name}</td>
							<td class="view-main-table-body-td">${drug.drug_format}</td>
							<td class="view-main-table-body-td">${drug.drug_unit}</td>
							<td class="view-main-table-body-td">${drug.manufacturer}</td>
							<td class="view-main-table-body-td">${drug.drug_price}</td>
						</tr>
						</c:forEach>
						</form>
					</tbody>
				</table>
				<!-- 添加和清空两个按钮 -->
				<div class="view-main-header">
					<span class="view-main-header-button view-main-header-button-1" onclick="toWritePrescription()">添加</span>
					<span class="view-main-header-button view-main-header-button-2">清空</span>
				</div>
			</div>
		</section>
	</body>
</html>
<script type="text/javascript">
function toWritePrescription(){
	$("#drugForm").submit();
}
</script>
<style>
.view-main-header{
	background-color:#F5FAFE;
	border: solid 1px #EEE;
	padding: 5px;
	margin-top: 20px;
	zoom: 1;
}
.view-main-header-button{
	line-height: 21px;
	color: #FFFFFF;
	background-color: #5A98DE;
	display: inline-block;
	box-sizing: border-box;
	cursor: pointer;
	text-align: center;
	font-weight: 400;
	white-space: nowrap;
	vertical-align: middle;
	width: auto;
	padding: 4px 12px;
	font-size: 14px;
	height: 31px;
	border-radius: 4px;
}
.view-main-header-button-2{
	margin-left: 10px;
}
.view-main-table{
	border-bottom: 0;
	border: 1px solid #DDD;
	border-collapse: separate;
	border-left: 0;
	width: 100%;
	empty-cells: show;
	background-color: transparent;
	border-spacing: 0;
	display: table;
	box-sizing: border-box;
	text-indent: inherit;
}
.view-main-table-header-tr{
	text-align: center;
	display: table-row;
	vertical-align: inherit;
	border-color: inherit;
}
.view-main-table-header-th{
	background-color: #F5FAFE;
	border-left: 1px solid #DDD;
	border-bottom: 1px solid #DDD;
	padding: 8px;
	line-height: 20px;
	word-break: break-all;
	font-weight: 700;
	font-size: 12px;
	font-family: "Hiragino Sans GB";
	margin: 0;
}
.view-main-table-body-tr{
	text-align: center;
	word-break: break-word;
	display: table-row;
	vertical-align: inherit;
	border-color: inherit;
	border-collapse: separate;
	border-spacing: 0;
}
.view-main-table-body-td{
	text-align: center;
	border-left: 1px solid #DDD;
	border-bottom: 1px solid #DDD;
	padding: 8px;
	line-height: 20px;
	word-break: break-all;
	font-size: 12px;
	font-family: "Hiragino Sans GB";
	margin: 0;
}
</style>