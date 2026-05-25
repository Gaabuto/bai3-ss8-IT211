package spring_boot.session08bai3.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import spring_boot.session08bai3.annotation.RequireOtp;

@Aspect
@Component
public class OtpAspect {
    @Before("@annotation(requireOtp)")
    public void validateOtp(RequireOtp requireOtp) {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attr.getRequest();
        String otp = request.getHeader("X-OTP");
        if (!"123456".equals(otp)) {
            throw new RuntimeException(
                    "Mã OTP không chính xác");
        }
    }
}
