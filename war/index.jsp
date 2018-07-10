<%@ page language="java" contentType="text/html; charset=US-ASCII"
	pageEncoding="US-ASCII"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>JAPC_RDA_BML welcome page</title>

<style type="text/css">
table
{
width:100%;
valign: middle;
}
td.withimage
{
width:200px;
}
p.overview
{
text-align:justify;
color:#555555;
text-indent: 50px;
}

ul.a {
list-style-type:circle;
color:#555555;
list-style-position:inside;
text-indent: 50px;
}

div.ex
{
margin-top:50px;
margin-bottom:50px;
margin-right:200px;
margin-left:200px;
}

</style>

</head>
<body>
<div class="ex">
<table>
<tr>
<td>
<h1>JAPC_RDA_BLM v1.0.0</h1>
</td>
<td class ="withimage">
<img src="images/rade.png" width="200px"></img>
</td>
</tr>
</table>

<h2>Welcome to JAPC_RDA_BLM Service page</h2>

<br />
<p class="overview">
JAPC_RDA_BLM is a LabVIEW to JAPC bridge, a Java server application for RADE (Rapid Application Development Environment).
It provides access to accelerator devices, through JAPC persistence layer. JAPC_RDA_BLM allows to LabView application user:</p>
<ul class="a">
<li>getting and setting data on CERN devices through JAPC protocol</li>
<li>making subscriptions and watching parameters</li>
</ul>

<h4>Visit <a href="http://j2eeps.cern.ch/wikis/display/EN/RADE">RADE information portal</a> for more information about RADE.</h4>
<p>Please  <a href="mailto:Icecontrols.support@cern.ch">contact us</a> for any questions.</p>

<h3>Thank you for using RADE!</h3>
</div>
</body>
</html>