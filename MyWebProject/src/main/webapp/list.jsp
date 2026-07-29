<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="guestbook.model.Message" %>
<%@ page import="guestbook.service.MessageListView" %>
<%@ page import="guestbook.service.GetMessageListService" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // 1. 페이지 번호 처리
    String pagenumberStr = request.getParameter("page");
    int pageNumber = 1;
    if (pagenumberStr != null) {
        pageNumber = Integer.parseInt(pagenumberStr);
    }
    
    // 2. 서비스 호출 및 DB 데이터 가져오기
    GetMessageListService messageListService = GetMessageListService.getInstance();
    MessageListView viewData = messageListService.getMessageList(pageNumber);
    
    // 3. JSP 화면에서 쓸 수 있게 request 영역에 'viewData'라는 이름으로 저장
    request.setAttribute("viewData", viewData);
%>
<html>
<head><title>방명록 메시지 목록</title></head>
<body>

<a href="write.jsp">[새 글 쓰러 가기]</a>

<hr>

<c:if test="${viewData.isEmpty()}">
    등록된 메시지가 없습니다.
</c:if>

<c:if test="${!viewData.isEmpty()}">
    <table border="1">
        <c:forEach var="message" items="${viewData.messageList}">
            <tr>
                <td>
                    메시지 번호: ${message.id} <br>
                    손님 이름: ${message.guestName} <br>
                    메시지: ${message.message} <br>
                    <a href="confirmDeletion.jsp?messageId=${message.id}">[삭제하기]</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    
    <c:forEach var="pageNum" begin="1" end="${viewData.pageTotalCount}">
        <a href="list.jsp?page=${pageNum}">[${pageNum}]</a>
    </c:forEach>
</c:if>

</body>
</html>