<%@ page contentType="text/html; charset=utf-8" %>
<html>
<head><title>방명록 글쓰기</title></head>
<body>
    <h3>새 메시지 남기기</h3>
    <form action="writeMessage.jsp" method="post">
        이름: <input type="text" name="guestName"><br>
        암호: <input type="password" name="password"><br>
        메시지:<br>
        <textarea name="message" cols="30" rows="5"></textarea><br>
        <input type="submit" value="메시지 저장">
    </form>
    <br>
    <a href="list.jsp">[목록으로 돌아가기]</a>
</body>
</html>