package com.wanted.async.section02.flow;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/* comment.
 *   보드의 Hot Spot : "결제 시스템 응답이 늦거나 실패하면 수강은 어떻게 되나요?"
 *   -> 수강생을 3초 동안 기다리게 하지 않는다.
 *      결제 시작됨까지만 저장하고 바로 응답(202 Accepted)한 뒤, 결제 시스템은 다른 스레드에서 호출한다.
 *      결과는 GET /payments/{paymentId} 로 확인한다. (polling)
 *
 *   - 결제 시작됨 -> 결제 시스템 호출은 결제 컨텍스트 안의 일이므로 이벤트를 쓰지 않는다.
 *   - start() 의 트랜잭션이 커밋된 뒤에 결제 시스템을 호출한다.
 *     (커밋 전에 다른 스레드가 결제를 조회하면 아직 저장되지 않은 결제라 찾을 수 없다.)
 *
 *   [생각해 볼 것] 결제 시스템 응답을 기다리는 중에 서버가 꺼지면?
 *   - 메모리에서 기다리던 작업은 사라지고 결제는 REQUESTED 로 남는다.
 *   - 일정 시간 이상 REQUESTED 로 남은 결제를 스케줄러가 결제 시스템에 다시 확인해서 보완한다. -> section03
 *  */
@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final PaymentGateway paymentGateway;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Payment pay(@RequestParam Long enrollmentId, @RequestParam int amount) {
        Payment payment = paymentService.start(enrollmentId, amount);           // 1. 결제 시작됨 (커밋까지 끝남)

        // TODO 3. 결제 시스템을 호출하고(paymentGateway.approve), 응답이 오면 결과를 반영한다.(paymentService.finish)

        return payment;                                                          // 4. 기다리지 않고 바로 응답
    }

    @GetMapping("/{paymentId}")
    public Payment payment(@PathVariable Long paymentId) {
        return paymentService.findPayment(paymentId);
    }
}
