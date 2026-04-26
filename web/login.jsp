<h2>Login</h2>
<form action="LoginServlet" method="post">
Usuario: <input type="text" name="usuario"><br>
Clave: <input type="password" name="clave"><br>
<button type="submit">Ingresar</button>
</form>
<% if(request.getParameter("error") != null){ %>
<p style="color:red;">Usuario o clave incorrectos</p>
<% } %>
