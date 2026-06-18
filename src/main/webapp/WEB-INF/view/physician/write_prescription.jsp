<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/include/taglib.jsp"%>
<%@ page import="java.util.*"%>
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
				<span>开设处方</span>
			</nav>
			<div class="view-main">
				<!-- 患者处方 -->
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">患者处方：( 
					<%
						Object register = session.getAttribute("register");
						if(register == null){
							out.print("<span style='color:red'>请选择患者</span>");
						}else{
							Map<String,String> map = (Map<String,String>)register;
							out.print(map.get("real_name"));
						}
					
					%>
					)</span>
				</div>
				<!-- 
				<div style="line-height: 45px;">
					<span style="font-weight: 700;">处方金额：124.22元</span>
				</div>
				 -->
				<button 
				${ sessionScope.register.real_name == null?'disabled':''}
				onclick="javascript:location.href='${ctx}/physician/WritePrescriptionServlet?action=toAddDrug'">增加药品</button>
				<form action="${ctx}/physician/WritePrescriptionServlet?action=toSave" method="post">
				<table class="view-main-table">
					<thead>
						<tr class="view-main-table-header-tr">
							<th class="view-main-table-header-th"></th>
							<th class="view-main-table-header-th">药品名称</th>
							<th class="view-main-table-header-th">药品规格</th>
							<th class="view-main-table-header-th">单价</th>
							<th class="view-main-table-header-th">用法用量</th>
							<th class="view-main-table-header-th">数量</th>
							<th class="view-main-table-header-th">					
							</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${requestScope.prescriptionList}" var="prescription" varStatus="status">
						<tr class="view-main-table-body-tr">
							<td class="view-main-table-body-td">
								<input type="hidden" name="id" value="${prescription.id}">
							</td>
							<td class="view-main-table-body-td">${ prescription.drug_name }</td>
							<td class="view-main-table-body-td">${ prescription.drug_format }</td>
							<td class="view-main-table-body-td">${ prescription.drug_price }</td>
							<td class="view-main-table-body-td">
								<input type="text" name="drug_usage" style="width: 90%;" value="${ prescription.drug_usage }"/>
							</td>
							<td class="view-main-table-body-td">
								<input type="number" name="drug_number"  min="0" max="100" style="width: 50px" value="${ prescription.drug_number}"/>
							</td>
							<td class="view-main-table-body-td">
								<span class="view-main-header-button view-main-header-button-1" onclick="delDrug('${prescription.id}','${prescription.drug_name}')">删除</span>
							</td>
						</tr>
						</c:forEach>						
					</tbody>
				</table>
				<!-- 开立处方和重置处方两个按钮 -->
				<div class="view-main-header">
					<input type="submit" 
					${ sessionScope.register.real_name == null?'disabled':''}
					class="view-main-header-button view-main-header-button-1" value="开立处方"/>
					<span class="view-main-header-button view-main-header-button-2">重置处方</span>
				</div>
				</form>
			</div>
		</section>
	</body>
</html>
<script type="text/javascript">
function delDrug(prescriptionId,drugName){
	if(confirm("是否删除药品："+drugName)){
		location.href = "${ctx}/physician/WritePrescriptionServlet?action=toDel&prescriptionId="+prescriptionId;
		return false;
	}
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