package filter;

import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;

/**
 * Servlet Filter implementation class NullParameterFilter
 */
@WebFilter("/NullParameterFilter")
public class NullParameterFilter extends HttpFilter implements Filter {
       
    /**
     * @see HttpFilter#HttpFilter()
     */
    public NullParameterFilter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
		// 1단계에서 만든 Wrapper를 불러와서 현재 요청(request)을 감쌉니다.
		NullParameterRequestWrapper requestWrapper = new NullParameterRequestWrapper((HttpServletRequest)request);
		
		// "name"과 "id"라는 파라미터가 비어있으면 ""로 채워 넣으라고 명령합니다.
		requestWrapper.checkNull(new String[] {"name", "id"});
		
		// 원본 request 대신, 우리가 포장한 requestWrapper를 다음으로 넘깁니다.
		chain.doFilter(requestWrapper, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

}
