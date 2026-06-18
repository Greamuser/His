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
				<span>药房管理 &gt;</span>
				<span>药房发药</span>
			</nav>
			<div class="view-main">
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">患者信息：</span>
				</div>
				<table class="view-main-table">
					<thead>
						<tr class="view-main-table-header-tr">
							<th class="view-main-table-header-th">编号</th>
							<th class="view-main-table-header-th">患者病例号</th>
							<th class="view-main-table-header-th">患者姓名</th>
							<th class="view-main-table-header-th">性别</th>
							<th class="view-main-table-header-th">身份证号</th>
							<th class="view-main-table-header-th">付款方式</th>
							<th class="view-main-table-header-th">操作</th>
						</tr>
					</thead>
					<tbody>
					<c:forEach items="${requestScope.registerList}" var="register" varStatus="status">
						<tr class="view-main-table-body-tr">
							<td class="view-main-table-body-td">${ status.count }</td>
							<td class="view-main-table-body-td">${ register.case_number }</td>
							<td class="view-main-table-body-td">${ register.real_name }</td>
							<td class="view-main-table-body-td">${ register.gender }</td>
							<td class="view-main-table-body-td">${ register.card_number }</td>
							<td class="view-main-table-body-td">${ register.regist_method }</td>
							<td class="view-main-table-body-td">
							<button onclick="showDrugs('${register.id}')">显示药品</button>
							</td>
						</tr>					
					</c:forEach>					
					</tbody>
				</table>
				
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">药品信息：</span>
				</div>
				<table class="view-main-table">
					<thead>
						<tr class="view-main-table-header-tr">
							<th class="view-main-table-header-th">编号</th>
							<th class="view-main-table-header-th">药品编码</th>
							<th class="view-main-table-header-th">药品名称</th>
							<th class="view-main-table-header-th">药品规格</th>
							<th class="view-main-table-header-th">包装单位</th>
							<th class="view-main-table-header-th">生产厂家</th>
							<th class="view-main-table-header-th">单价</th>
							<th class="view-main-table-header-th">药品数量</th>
							<th class="view-main-table-header-th">状态</th>
							<th class="view-main-table-header-th">操作</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${requestScope.drugList}" var="prescriptionDrug" varStatus="status">
						<tr class="view-main-table-body-tr">
							<td class="view-main-table-body-td">${status.count}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_code}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_name}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_format}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_unit}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.manufacturer}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_price}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_number}</td>
							<td class="view-main-table-body-td">${prescriptionDrug.drug_state}</td>
							<td class="view-main-table-body-td">
								<button 
								${ prescriptionDrug.drug_state == '已发药'?'disabled':''}
								onclick="giveMedicine('${prescriptionDrug.id}','${param.registerId}')">发药
								</button>
							</td>
						</tr>
						</c:forEach>
						
					</tbody>
				</table>
			</div>
		</section>
	</body>
</html>
<script type="text/javascript">
function showDrugs(registerId){
	location.href = "${ctx}/drugstore/GiveMedicineServlet?action=showDrug&registerId="+registerId;
}
function giveMedicine(prescriptionDrugId,registerId){
	location.href = "${ctx}/drugstore/GiveMedicineServlet?action=giveDrug&prescriptionDrugId="+prescriptionDrugId+"&registerId="+registerId;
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