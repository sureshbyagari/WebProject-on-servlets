<jsp:useBean id="emp" class="mypack.Employee" scope="session"/>
<table border>
   <tr>
     <th>Employee number</th>
     <td><jsp:getProperty name="emp" property="eno"/></td>
   </tr>
   <tr>
      <th>Employee name</th>
     <td><jsp:getProperty name="emp" property="ename"/></td>
   </tr>
   <tr>
     <th>Employee salary</th>
     <td><jsp:getProperty name="emp" property="salary"/></td>
   </tr>
</table>