<%@page import="entity.Emp" %>
<%@page import="dao.EmpDao" %>



<%
    int id = Integer.parseInt(request.getParameter("id"));    
    Emp e = EmpDao.getById(id);

%>




<form action="edit.jsp" method="post">
    
    <input type="hidden" name ="id" value="<%=e.getId()%>" />
    <label for="">Name</label>
    <input type="text" name="name" value="<%=e.getName()%>" > <br>
    <label for="">Subject</label>
    <input type="text" name="custom1" value="<%=e.getCustom1()%>" > <br>
    <label for="">Mark</label>
    <input type="number" name="custom2" value="<%=e.getCustom2()%>" > <br>
    <label for="">Department</label>
    <input type="text" name="custom3" value="<%=e.getCustom3()%>"> <br>
     
   
    
    
    <input type="submit" value="Save">



</form>