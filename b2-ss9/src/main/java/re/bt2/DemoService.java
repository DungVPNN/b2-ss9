
package re.bt2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void applyDiscount(String userId, String code) {
        if ("VIP".equals(code)) {
            // Thành công -> INFO
            logger.info("Áp dụng thành công cho user: {}", userId);
        } else if ("EXPIRED".equals(code)) {
            // Người dùng nhập sai mã / mã hết hạn -> WARN
            logger.warn("Mã giảm giá đã hết hạn: {}", code);
        } else {
            // Lỗi logic / database (ví dụ: mất kết nối DB) -> ERROR
            logger.error("Lỗi mất kết nối DB khi check mã: {}", code);
        }
    }
}
