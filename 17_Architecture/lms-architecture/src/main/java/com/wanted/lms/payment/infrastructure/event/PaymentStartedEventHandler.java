package com.wanted.lms.payment.infrastructure.event;

import com.wanted.lms.payment.application.usecase.PaymentCommandUseCase;
import com.wanted.lms.payment.domain.event.PaymentStartedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/* comment.
 *   [Adapter (들어오는 쪽)] [보드] 결제 시작됨 -> 결제 시스템. 결제 컨텍스트 안의 이벤트를 UseCase 호출로 바꾼다.
 *   결제하기 요청은 결제 시작됨까지만 하고 바로 답한다. (202) 2초 걸리는 결제 시스템은 여기서, 다른 스레드에서 부른다.
 *  */
@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentStartedEventHandler {

    private final PaymentCommandUseCase paymentCommandUseCase;

    // TODO 11. 결제 시작됨이 커밋된 뒤(AFTER_COMMIT)에, 요청 스레드가 아닌 다른 스레드(@Async)에서 돌게 한다. (어노테이션 두 개)
    //         커밋 전에 돌면 아직 DB 에 없는 결제를 찾는다. 같은 스레드에서 돌면 결제하기 응답이 2초 늦어진다.
    public void handle(PaymentStartedEvent event) {
        log.info("[결제] 결제 시작됨을 받았다 -> 결제 시스템 호출 (enrollmentId={})", event.enrollmentId());
        paymentCommandUseCase.finish(event.enrollmentId());
    }
}
