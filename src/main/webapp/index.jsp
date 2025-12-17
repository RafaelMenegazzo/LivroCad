<%-- 
    Document   : index
    Created on : 17 de dez. de 2025, 15:29:48
    Author     : rafael
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.rafa.livro.model.Livro"%>
<%@page import="com.rafa.livro.DAO.*"%>

<%

LivroDAO ldao = LivroDAO.getInstance();    
List<Livro> livros = ldao.listar();


%>

<!DOCTYPE html>
<html>
    <head>
        <title>Estante de livros 2.0</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    </head>
    <body>
        <a href="cadastro.jsp">Cadastrar livro</a>
        <br>
        
        <table border='1'>
            <tr>
            <th>Nome</th>
            <th>gênero </th>
            <th>Distribuidora</th>
            </tr>
            <tr>
                <%
                for(Livro l : livros){
                    
                %>
                <td><%= l.getNome()%></td>
                <td><%= l.getGenero()%></td>
                <td><%= l.getDist().getNomeDist() %></td>
                <%
                    }
                %>
            </tr>
            
            
        </table>
        
    </body>
</html>
