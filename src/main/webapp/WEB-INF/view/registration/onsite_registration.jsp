<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/include/taglib.jsp" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="utf-8">
		<title>东软HIS</title>
	</head>
	<body>
		<!--_header 作为公共模版分离出去-->
		<header class="header">
			<div class="navbar navbar-fixed-top">
				<div class="container-fluid"> 
					<a class="logo navbar-logo" href="${ ctx }/onsit_registration.jsp">东软云医院HIS</a>	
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
		<!--/_header 作为公共模版分离出去-->
		
		<!--_menu 作为公共模版分离出去-->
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
		<!--_menu 作为公共模版分离出去-->
		
		<section class="section-main">
			<nav class="breakcrumb">
				<span>挂号收费 &gt; </span>
				<span>窗口挂号</span>
			</nav>
			<div class="view-main">
				<form action="${ctx}/registration/OnsiteRegistrationServlet?action=save" id="registration_form" method="post">
				<!-- 挂号和清空两个按钮 -->
				<div class="view-main-header">
					<span class="view-main-header-button view-main-header-button-1" onclick="registration_form_submit()">挂号</span>
					<span class="view-main-header-button view-main-header-button-2" onclick="clear_submit()">清空</span>
				</div>
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">基本信息：</span>
				</div>
				<div style="background-color: #F3F3F3;">
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								病历号:
							</span>
							<span style="display: inline-block;width: 60%;"> 
								<input type="text" style="width: 100%;background-color:#F3F3F3;" readOnly  
								id="case_number" name="case_number" value="${ requestScope.caseNumber }"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								姓名：<span style="color:red">*</span>
							</span>
							<span style="width: 60%;display: inline-block;">
								<input type="text" style="width: 100%;" id="real_name" name="real_name"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								性别：
							</span>
							<span style="width: 60%;display: inline-block;">
								<select style="width: 30%;" id="gender" name="gender">
									<option>男</option>
									<option>女</option>
								</select>
							</span>
						</span>
					</div>
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								年龄:
							</span>
							<span style="display: inline-block;width: 40%;"> 
								<input type="text" style="width: 100%;background-color:#F3F3F3;" readonly id="age" name="age"/>
							</span>
							<span style="display: inline-block;width: 20%;"> 
								<select style="width: 100%;background-color:#F3F3F3;" id="age_type" name="age_type">
									<option>年</option>	
									<option>月</option>	
									<option>日</option>	
								</select>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								出生日期:
							</span>
							<span style="display: inline-block;width: 60%;"> 
								<input type="text" style="width: 100%;background-color:#F3F3F3;"  readonly id="birthday" name="birthday"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								身份证:<span style="color:red">*</span>
							</span>
							<span style="display: inline-block;width: 60%;"> 
								<input type="text" style="width: 100%;" id="card_number" name="card_number"
								placeholder="130701199310302288" onblur="executeBirthday()"/>
							</span>
						</span>
					</div>
					<div style="line-height: 45px;">
						<span style="width: 90%;display: inline-block;">
							<span style="width: 10%;text-align: left;display: inline-block;">
								家庭住址：
							</span>
							<span style="width: 85%;display: inline-block;">
								<input type="text" style="width: 100%;" id="home_address" name="home_address"/>
							</span>
						</span>
					</div>
				</div>
				<div style="line-height: 50px;">
					<span style="font-weight: 700;">挂号信息：</span>
				</div>
				<div style="background-color: #F3F3F3;">
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								结算类别：
							</span>
							<span style="width: 40%;display: inline-block;">
								<!-- 结算类别表 -->
								<select style="width: 100%;" id="settle_id" name="settle_id">
									<option value="1">自费</option>
									<option value="2">医保</option>
								</select>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								看诊日期:
							</span>
							<span style="display: inline-block;width: 60%;"> 
								<input type="text" id="visit_date" name="visit_date" style="width: 100%;background-color:#F3F3F3;" readonly/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								午别:
							</span>
							<span style="width: 40%;display: inline-block;"> 
								<select style="width: 100%;background-color:#F3F3F3;" id="register_noon" name="register_noon">
									<option value="上午">上午</option>	
									<option value="下午">下午</option>	
								</select>
							</span>
						</span>
					</div>
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								挂号科室:<span style="color:red">*</span>
							</span>
							<span style="width:40%;display: inline-block;"> 
								<select style="width: 100%;" name="deptment_id" id="deptment_id" onchange="ajaxEmployee()">
									<c:forEach items="${ requestScope.deptList }" var="dept">
										<option value="${ dept.id }">${ dept.dept_name }</option>
									</c:forEach>
								</select>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;display: inline-block;text-align: left;">
								号别:<span style="color:red">*</span>
							</span>
							<span  style="width:40%;display: inline-block;"> 
								<select style="width: 100%;" name="regist_level_id" id="regist_level_id" onchange="ajaxEmployee()">
									<c:forEach items="${ requestScope.registLevelList}" var="level">
										<option value="${ level.id }">${ level.regist_name }</option>	
									</c:forEach>
								</select>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								看诊医生：<span style="color:red">*</span>
							</span>
							<span style="width: 40%;display: inline-block;">
								<select style="width: 100%;" id="register_employee" name="register_employee" onchange="getRegistUsedNumber()">
								</select>
							</span>
						</span>
					</div>
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								初始号额：
							</span>
							<span style="width: 60%;display: inline-block;">
								<input type="text" style="width: 100%;background-color: #F3F3F3;" id="total_number" name="total_number" readonly value="20"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								已用号额：
							</span>
							<span style="width: 60%;display: inline-block;">
								<input type="text" style="width: 100%;background-color: #F3F3F3;" readonly id="used_number" name="used_number" value="0"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								病历本：
							</span>
							<span style="width: 40%;display: inline-block;">
								<select style="width: 100%;" id="is_book" name="is_book" onchange="changeRegistMoney()">
									<option value="否">否</option>
									<option value="是">是</option>									
								</select>
							</span>
						</span>
					</div>
					<div style="line-height: 45px;">
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								应收金额：
							</span>
							<span style="width: 60%;display: inline-block;">
								<input type="text" style="width: 100%;background-color: #F3F3F3;" id="regist_money" name="regist_money" readonly value="50"/>
							</span>
						</span>
						<span style="width: 30%;display: inline-block;">
							<span style="width: 30%;text-align: left;display: inline-block;">
								收费方式：
							</span>
							<span style="width: 40%;display: inline-block;">
								<select style="width: 100%;" id="regist_method" name="regist_method">
									<option value="现金">现金</option>
									<option value="微信">微信</option>
									<option value="医保卡">医保卡</option>
									<option value="农合卡">农合卡</option>
								</select>
							</span>
						</span>
					</div>
					
				</div>
				</form>
			</div>			
		</section>
	</body>
</html>
<style>
.view-main-header{
	background-color: #F5FAFE;
	border: solid 1px #EEE;
	padding: 5px;
	margin-top: 20px;
	zoom:1;
}
.view-main-header-button{
	line-height: 21px;
	color:#FFFFFF;
	background-color: #5A98DE;
	border-color: #5A98DE;
	display: inline-block;
	box-sizing: border-box;
	cursor: pointer;
	text-align: center;
	font-weight: 400;
	white-space: nowrap;
	vertical-align: middle;
	border: solid 1px #DDD;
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
</style>
<script type="text/javascript">
$(document).ready(function(){
	initDateTime();
})
//得到当前时间，填入看诊日期
function initDateTime(){
	let nowDate = new Date();
	let nowDateString = nowDate.getFullYear()+"-"+(nowDate.getMonth()+1)+"-"+nowDate.getDate();
	$("#visit_date").val(nowDateString);
	//获取当前的小时
	let nowHours = nowDate.getHours();
	if(nowHours <= 12){
		$("#register_noon").val("上午");
	}else{
		$("#register_noon").val("下午");
	}
}
//解析身份证：例如130701199310302288，52030219891209794X
function executeBirthday(){
	let card_number = $("#card_number").val();
	let card_valid = isValidCardNumber(card_number);
	if(!card_valid){
		alert("身份证格式错误，请重新填写");
	}else{
		let birthday = getBirthDate(card_number);
		$("#birthday").val(birthday);
		let age = getAge(card_number);
		$("#age").val(age);
	}
	
}
//校验身份证号
function isValidCardNumber(id) {
  if (!id || id.length !== 18) {
    return false;
  }
  //将身份证号码的前17位数字分别乘以不同的系数
  const weight = [7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2];
  const checkCode = ['1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'];
  let sum = 0;
 
  for (let i = 0; i < 17; i++) {
    const num = Number(id[i]);
    if (isNaN(num)) {
      return false;
    }
    sum += num * weight[i];
  }
 
  const last = id[17].toUpperCase();
  const index = last === 'X' ? 10 : Number(last);
  //将总和除以11，求得余数,根据余数在0到10之间的值，查找对应的校验码
  return checkCode[sum % 11] === last || index === checkCode[sum % 11];
}

//使用字符串截取出生日期
function getBirthDate(idCard) {
  let birthday = idCard.substr(6, 8);
  let year = birthday.substr(0, 4);
  let month = birthday.substr(4, 2);
  let day = birthday.substr(6, 2);
  return year + '-' + month + '-' + day;
}
//计算年龄
function getAge(idCard) {
  let today = new Date();
  let birthDate = new Date(getBirthDate(idCard));
  let age = today.getFullYear() - birthDate.getFullYear();
  //let m = today.getMonth() - birthDate.getMonth();
  //if (m < 0 || (m === 0 && today.getDate() < birthDate.getDate())) {
  //    age--;
  //}
  return age;
}
//选择科室后查询该科室的出诊挂号医生
function ajaxEmployee() {
	let deptment_id = $("#deptment_id").val();
	let regist_level_id = $("#regist_level_id").val();
    $.post(
    	"${ctx}/registration/OnsiteRegistrationAJAX?action=getEmployee",
    	{ 
    		deptment_id: deptment_id,
    		regist_level_id:regist_level_id,
    	},
    	function(result01){
    		$("#register_employee").empty();
		   	let rest = JSON.parse(result01);
			for(let i=0;i<rest.length;i++){
				$("#register_employee").append($("<option value='"+rest[i].id+"'>"+rest[i].realname+"</option>"));
			}
			if(rest.length > 0){
				$("#register_employee").val(rest[0].id);
			}
		   	getRegistUsedNumber();
    	}
    );
	$.post(
		"${ctx}/registration/OnsiteRegistrationAJAX?action=getTotalNumber",
		{
			regist_level_id:regist_level_id,
		},
		function(result02){
		   	let rest = JSON.parse(result02);
		   	$("#total_number").val(rest.regist_quota);
		   	$("#regist_money").val(parseInt(rest.regist_fee));
		}
	);
}
//得到已用号额
function getRegistUsedNumber(){
	let employee_id = $("#register_employee").val();
	$.post(
 	   	"${ctx}/registration/OnsiteRegistrationAJAX?action=getRegistUsedNumber",
 	   	{
 	   		employee_id:employee_id
 	   	},
 	   	function(rsult02){
 	   		$("#used_number").val(rsult02);
 	   	}
	);
	//病历本设置为默认值（否）
	$("#is_book").val("否");
}
//病历本改变挂号金额
function changeRegistMoney(){
	let is_book = $("#is_book").val();
	if(is_book == '否'){
		$("#regist_money").val(parseFloat($("#regist_money").val())-1);
	}else{
		$("#regist_money").val(parseFloat($("#regist_money").val())+1)
	}
}

//挂号表单提交
function registration_form_submit(){
	if($("#real_name").val()=='' || $("#card_number").val()=='' || $("#register_employee").val()=='' || $("#register_employee").val()==null ){
		alert("必填项需要填写！");
	}else{
		$("#registration_form").submit();
	}	
}
//清空
function clear_submit(){
	location.href = "${ctx}/registration/OnsiteRegistrationServlet?action=toDo";
}
</script>