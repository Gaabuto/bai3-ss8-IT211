package spring_boot.session08bai3.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import spring_boot.session08bai3.annotation.RequireManagerApproval;

@Aspect
@Component
public class ManagerApprovalAspect {
    @Before("@annotation(requireManagerApproval)")
    public void checkManager(RequireManagerApproval requireManagerApproval) {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attr.getRequest();
        String role = request.getHeader("X-Role");
        if (!"MANAGER".equals(role)) {
            throw new RuntimeException(
                    "Từ chối quyền truy cập");
        }
    }
}
