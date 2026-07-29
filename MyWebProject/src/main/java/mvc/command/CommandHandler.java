package mvc.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface CommandHandler {
    // 모든 핸들러는 이 process 메서드를 구현해야 합니다.
    public String process(HttpServletRequest request, HttpServletResponse response) 
            throws Exception;
}