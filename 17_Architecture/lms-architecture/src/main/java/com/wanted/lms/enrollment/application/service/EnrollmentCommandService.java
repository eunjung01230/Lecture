package com.wanted.lms.enrollment.application.service;

import com.wanted.lms.enrollment.application.command.ApplyEnrollmentCommand;
import com.wanted.lms.enrollment.application.port.CoursePort;
import com.wanted.lms.enrollment.application.usecase.EnrollmentCommandUseCase;
import com.wanted.lms.enrollment.domain.model.Enrollment;
import com.wanted.lms.enrollment.domain.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.NoSuchElementException;

/* comment.
 *   [Application Service] UseCase 하나의 흐름을 조립한다. 규칙은 도메인이 판단하고, 서비스는 순서만 정한다.
 *   강좌는 CoursePort 로만, 저장소는 EnrollmentRepository 로만 만난다. 둘 다 인터페이스(Port)다.
 *   트랜잭션 경계도 여기다. "자리 잡기" 와 "수강 저장" 은 함께 성공하거나 함께 실패한다.
 *  */
@Service
@Transactional
@RequiredArgsConstructor
public class EnrollmentCommandService implements EnrollmentCommandUseCase {

    private final CoursePort coursePort;
    private final EnrollmentRepository enrollmentRepository;
    private final Clock clock;

    @Override
    public Long apply(ApplyEnrollmentCommand command) {
        // TODO 3. 수강 신청하기 흐름을 조립한다.
        //         ① 정원 확인 : coursePort 로 자리를 잡는다. (정원이 찼으면 여기서 예외가 난다.)
        //         ② Enrollment.apply (시각은 clock.instant()) ③ 저장하고 id 를 돌려준다.
        return null;
    }

    /* [2일차] 결제 완료됨 -> 수강 승인하기. 수강 관리는 결제가 어떻게 이뤄졌는지 모른다. "승인하라" 는 자기 커맨드만 안다. */
    @Override
    public void approve(Long enrollmentId) {
        Enrollment enrollment = getEnrollment(enrollmentId);
        enrollment.approve();
        enrollmentRepository.save(enrollment);
    }

    /* [2일차] 결제 실패됨 -> 수강 거부하기 */
    @Override
    public void reject(Long enrollmentId) {
        // TODO 14. 수강을 거부하고, 신청할 때 잡아 둔 자리를 돌려준다. (위 approve 를 참고한다.)
        //         ① 수강을 읽어 reject() ② 저장 ③ coursePort 로 자리를 돌려준다.
    }

    private Enrollment getEnrollment(Long enrollmentId) {
        return enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new NoSuchElementException("수강이 없습니다. enrollmentId=" + enrollmentId));
    }
}
