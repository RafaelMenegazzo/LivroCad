<%-- 
    Document   : newjsp
    Created on : 17 de dez. de 2025, 15:28:17
    Author     : rafael
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.rafa.livro.model.Distribuidora"%>
<%@page import="com.rafa.livro.DAO.*"%>


<%

DistribuidoraDAO dd = DistribuidoraDAO.getInstance();

List<Distribuidora> ld = dd.listar();

%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro 2.0</title>
    </head>
    <body>
        <fieldset>
            <form action="${pageContext.request.contextPath}/livro" method="post">
                <input type="text" id="name" value="name" placeholder="Nome do Livro">
                <input type="text" id="gen" value="gen"placeholder="Gênero do livro">
                <select name="dSelect">
                    <%
                    for(Distribuidora d : ld){
                        
       
                    
                    %>
                    <option value="<%= d.getIdDistribuidora() %>">
                    <%= d.getNomeDist() %>
                    </option>
                    <%
                        }
                    %>
                </select>
                
                <input type="submit" value="Cadastrar">
                
            </form>
            
            
        </fieldset>
    </body>
</html>
