package com.wanted.lms.payment;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/* [module01] /actuator/health 에 결제 시스템 상태를 더한다. (빈 이름 paymentGatewayHealthIndicator -> 항목 이름 paymentGateway) */
// TODO 5. HealthIndicator 를 구현한다. (TODO 1 의 Actuator 가 있어야 한다.)
//         결제 시스템이 거절 모드(paymentGateway.isFailMode())면 DOWN + message "결제 시스템이 결제를 거절하고 있다.", 아니면 UP
@Component
@RequiredArgsConstructor
public class PaymentGatewayHealthIndicator {

    private final PaymentGateway paymentGateway;
}
