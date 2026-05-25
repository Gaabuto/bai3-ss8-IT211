package spring_boot.session08bai3.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot.session08bai3.model.dto.PaymentDto;
import spring_boot.session08bai3.model.dto.RefundDto;
import spring_boot.session08bai3.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/domestic")
    public String domestic(
            @Valid
            @RequestBody
            PaymentDto dto
    ) {
        paymentService.processDomesticPayment(
                dto.getAmount(),
                dto.getCurrency());
        return "Thanh toán nội địa thành công";
    }

    @PostMapping("/international")
    public String international(
            @Valid
            @RequestBody
            PaymentDto dto
    ) {
        paymentService.processInternationalPayment(
                        dto.getAmount(),
                        dto.getCurrency());

        return "Thanh toán quốc tế thành công";
    }

    @PostMapping("/refund")
    public String refund(
            @Valid
            @RequestBody
            RefundDto dto
    ) {
        paymentService.processRefund(
                dto.getTransactionCode(),
                dto.getAmount());
        return "Hoàn tiền thành công";
    }
}
