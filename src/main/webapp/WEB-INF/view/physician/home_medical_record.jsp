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
				<span>病例首页</span>
			</nav>
			<div class="view-main">
				
				<!-- 患者病例 -->
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">患者病例：( 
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
				<!-- 患者病例信息输入表单 -->
				<div style="background-color: #F3F3F3;">
					<form id="medicalRecordForm" action="${ctx}/physician/HomeMedicalRecordServlet?action=toSave" method="post">
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								主诉：
							</span>
							<textarea id="readme" name="readme" style="width: 100%;">${ sessionScope.medicalRecord.readme }</textarea>
						</span>						
					</div>
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								现病史：
							</span>
							<textarea id="present" name="present"  style="width: 100%;">${ sessionScope.medicalRecord.present }</textarea>
						</span>
					</div>
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								现病治疗情况：
							</span>
							<textarea id="present_treat" name="present_treat" style="width: 100%;">${ sessionScope.medicalRecord.present_treat }</textarea>
						</span>
					</div>
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								既往史：
							</span>
							<textarea id="history" name="history" style="width: 100%;">${ sessionScope.medicalRecord.history }</textarea>
						</span>
					</div>
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								过敏史：
							</span>
							<textarea id="allergy" name="allergy" style="width: 100%;">${ sessionScope.medicalRecord.allergy }</textarea>
						</span>
					</div>
					<div style="line-height: 45px;padding-top: 20px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								体格检查：
							</span>
							<textarea id="physique" name="physique" style="width: 100%;">${ sessionScope.medicalRecord.physique }</textarea>
						</span>
					</div>
					</form>
				</div>
				<!-- 患者疾病 -->
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">患者疾病：</span>					
				</div>
				<div>
					<button 
					${ sessionScope.register.real_name == null?'disabled':''}
					onclick="javascript:location.href='${ctx}/physician/HomeMedicalRecordServlet?action=toAddDisease&medicalRecordId=${ sessionScope.medicalRecordId }'">增加诊断</button>
				</div>				
				<!-- 疾病显示table -->
				<div style="background-color: #F3F3F3;">
					<div style="line-height: 45px;">
						<span style="width: 100%;display: flex;align-items: center;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								诊断：
							</span>
							<table class="view-main-table">
								<thead>
									<tr class="view-main-table-header-tr">
										<th class="view-main-table-header-th">编号</th>
										<th class="view-main-table-header-th">疾病编码</th>
										<th class="view-main-table-header-th">疾病名称</th>
										<th class="view-main-table-header-th">国际ICD编码</th>
										<th class="view-main-table-header-th">疾病类型</th>
										<th class="view-main-table-header-th"></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach items="${requestScope.diseaseList}" var="disease" varStatus="status">
									<tr class="view-main-table-body-tr">
										<td class="view-main-table-body-td">
											${status.count}
										</td>
										<td class="view-main-table-body-td">${ disease.disease_code }</td>
										<td class="view-main-table-body-td">${ disease.disease_name }</td>
										<td class="view-main-table-body-td">${ disease.diseaseICD }</td>
										<td class="view-main-table-body-td">${ disease.disease_category }</td>
										<td class="view-main-table-body-td">
											<button onclick="delDisease('${disease.id}','${disease.disease_name}','${ sessionScope.medicalRecordId }')">删除</button>
										</td>
									</tr>
									</c:forEach>
									
								</tbody>
							</table>
						</span>
					</div>
				</div>
				<!-- 保存和清空两个按钮 -->
				<div class="view-main-header">
					<button
					 ${ sessionScope.register.real_name == null?'disabled':''} 
					 class="view-main-header-button view-main-header-button-1" onclick="toSaveMedicalRecordForm()">保存</button>
					<span class="view-main-header-button view-main-header-button-2">清空</span>
				</div>
			</div>
		</section>
	</body>
</html>
<script type="text/javascript">
function toSaveMedicalRecordForm(){
	$("#medicalRecordForm").submit();
}
function delDisease(diseaseId,diseaseName,medicalRecordId){
	if(confirm("是否删除疾病："+diseaseName)){
		location.href = "${ctx}/physician/HomeMedicalRecordServlet?action=toDel&diseaseId="+diseaseId+"&medicalRecordId="+medicalRecordId;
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
.view-main-header-button-1{
	float: left;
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