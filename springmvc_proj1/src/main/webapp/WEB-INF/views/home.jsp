<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!doctype html>
<html lang="en">
  <head>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">



    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">

<!-- for static file serving/including
<link href="<c:url value="/resources/css/style.css"/>" rel="stylesheet">
<script src="<c:url value="/resources/js/script.js"/>">
 -->
 
    <title>Hello, world!</title>
  </head>
  <body>
  
 
  
    <div class="container" >
     <img style="width:600px;" src="<c:url value="/resources/image/space.jpg"/>">
    <div class="card mx-auto mt-5 bg-primary m " style="width:50%;text-align:center;padding-top:20px">
    <h1>MY SEARCH</h1>
    <div class="card-body">
    
    <form action="search" style="display:flex;justify-content:center;flex-direction:column;align-item:center">
    <div class="form-group">
    
    <input type="text" name="userinput" class="form-control" id="userinput" aria-describedby="emailHelp" placeholder="Enter here">
   
  </div>
  <div>
  
  <button type="submit" class="btn btn-success" >Submit</button>
    </div>
    
    </form>
    
    </div>
    </div>
    </div>
    <!-- Optional JavaScript -->
    <!-- jQuery first, then Popper.js, then Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>
  </body>
</html>