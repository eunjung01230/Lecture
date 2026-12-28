package com.wanted.lms.payment.application.service;

import com.wanted.lms.global.domain.DomainEvent;
import com.wanted.lms.global.domain.DomainRuleViolationException;
import com.wanted.lms.payment.application.command.PayCommand;
import com.wanted.lms.payment.application.port.EnrollmentPort;
import com.wanted.lms.payment.application.port.PayableEnrollment;
import com.wanted.lms.payment.application.port.PaymentGatewayPort;
import com.wanted.lms.payment.application.port.PaymentGatewayPort.PaymentResult;
import com.wanted.lms.payment.application.usecase.PaymentCommandUseCase;
import com.wanted.lms.payment.domain.model.Payment;
import com.wanted.lms.payment.domain.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.List;
import java.util.NoSuchElementException;

/* comment.
 *   [Application Service] 결제 컨텍스트의 흐름을 조립한다. 이 서비스가 아는 것은 모두 Port(인터페이스)다.
 *     EnrollmentPort     : 다른 컨텍스트(수강 관리)에게 묻는다.
 *     PaymentGatewayPort : 외부 시스템(결제 시스템)을 부른다.
 *     PaymentRepository  : 결제를 저장한다.
 *   수강 관리의 클래스, JPA, 결제 시스템의 HTTP 는 하나도 모른다. (ArchitectureTest 가 확인한다.)
 *
 *   이벤트 발행 순서 : 도메인이 기록 -> 서비스가 저장 -> 서비스가 발행 -> 커밋된 뒤 듣는 쪽이 반응 (@TransactionalEventListener)
 *  */
@Service
@Transactional
@RequiredArgsConstructor
public class PaymentCommandService implements PaymentCommandUseCase {

    private final EnrollmentPort enrollmentPort;
    private final PaymentGatewayPort paymentGatewayPort;
    private final PaymentRepository paymentRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final Clock clock;

    @Override
    public Long pay(PayCommand command) {
        // TODO 10. 결제하기 : 수강 관리에게 묻고(EnrollmentPort) 결제를 시작한다.
        //         ① 결제할 수 없는 수강이면 DomainRuleViolationException ② Payment.start (금액은 수강 관리가 준 값)
        //         ③ 저장하고 ④ 기록된 이벤트(결제 시작됨)를 발행한다. ⑤ 결제 id 를 돌려준다.
        return null;
    }

    /* 결제 시작됨이 커밋된 뒤 다른 스레드에서 불린다. (PaymentStartedEventHandler)
       [수업용 단순화] 결제 시스템을 기다리는 2초 동안 트랜잭션(DB 연결)을 쥐고 있다. 결제가 몰리면 연결 풀이 바닥난다.
                       실서비스는 결제 시스템 호출을 트랜잭션 밖으로 빼고, 결과 저장만 트랜잭션으로 묶는다. */
    @Override
    public void finish(Long enrollmentId) {
        Payment payment = paymentRepository.findByEnrollmentId(enrollmentId)
                .orElseThrow(() -> new NoSuchElementException("결제가 없습니다. enrollmentId=" + enrollmentId));
        // TODO 12. 결제 시스템(PaymentGatewayPort)을 부르고, 결과대로 complete 또는 fail 을 부른다.
        //         저장한 뒤 기록된 이벤트(결제 완료됨 / 결제 실패됨)를 발행한다.
    }

    /* Spring 의 이벤트 발행기로 넘긴다. 듣는 쪽(@TransactionalEventListener)은 이 트랜잭션이 커밋된 뒤에 받는다. */
    private void publish(List<DomainEvent> events) {
        events.forEach(eventPublisher::publishEvent);
    }
}
