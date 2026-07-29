package guestbook.service;

import java.sql.Connection;
import java.sql.SQLException;

import guestbook.dao.MessageDao;
import guestbook.model.Message;
import jdbc.JdbcUtil;
import jdbc.connection.ConnectionProvider;

public class DeleteMessageService {
    private static DeleteMessageService instance = new DeleteMessageService();

    public static DeleteMessageService getInstance() {
        return instance;
    }

    private DeleteMessageService() {
    }

    public void deleteMessage(int messageId, String password) {
        Connection conn = null;
        try {
            conn = ConnectionProvider.getConnection();
            conn.setAutoCommit(false); // 안전한 삭제를 위해 트랜잭션 시작

            MessageDao messageDao = MessageDao.getInstance();
            Message message = messageDao.select(conn, messageId);
            
            // 1. 글이 존재하는지 확인
            if (message == null) {
                throw new MessageNotFoundException("메시지 없음");
            }
            // 2. 비밀번호가 맞는지 확인
            if (!message.matchPassword(password)) {
                throw new InvalidPasswordException("bad password");
            }
            
            // 3. 확인이 다 끝나면 삭제 진행
            messageDao.delete(conn, messageId);
            
            conn.commit(); // 문제없이 삭제되면 완전 승인
            
        } catch (SQLException ex) {
            JdbcUtil.rollback(conn); // DB 에러 시 되돌리기
            throw new ServiceException("삭제 실패:" + ex.getMessage(), ex);
        } catch (InvalidPasswordException | MessageNotFoundException ex) {
            JdbcUtil.rollback(conn); // 비번 틀림/글 없음 에러 시 되돌리기
            throw ex;
        } finally {
            JdbcUtil.close(conn);
        }
    }
}