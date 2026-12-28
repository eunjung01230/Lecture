package com.wanted.lms.enrollment.infrastructure.persistence;

import com.wanted.lms.enrollment.domain.model.Enrollment;
import com.wanted.lms.enrollment.domain.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/* comment.
 *   [Adapter] 도메인의 Port(EnrollmentRepository)를 JPA 로 구현한다.
 *   도메인 모델(Enrollment)과 저장 모델(EnrollmentJpaEntity)을 서로 바꾸는 곳은 여기 하나뿐이다.
 *  */
@Repository
@RequiredArgsConstructor
class EnrollmentRepositoryAdapter implements EnrollmentRepository {

    private final SpringDataEnrollmentRepository repository;

    @Override
    public Enrollment save(Enrollment enrollment) {
        // TODO 2. 도메인 모델 -> 저장 모델로 바꿔 저장하고, 저장 결과를 다시 도메인 모델로 돌려준다.
        //         새 수강(id 가 없다)은 엔티티를 만들고, 있던 수강은 읽어서 상태만 옮긴다. (읽을 때 변환 toDomain 은 아래에 있다.)
        return enrollment;
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return repository.findByStudentIdOrderByIdDesc(studentId).stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Enrollment> findById(Long enrollmentId) {
        return repository.findById(enrollmentId).map(this::toDomain);
    }

    /* 저장 모델 -> 도메인 모델. 위쪽 계층(application)에는 JPA 엔티티가 새어 나가지 않는다. */
    private Enrollment toDomain(EnrollmentJpaEntity entity) {
        return Enrollment.restore(entity.getId(), entity.getCourseId(), entity.getStudentId(), entity.getStatus(), entity.getAppliedAt());
    }
}
