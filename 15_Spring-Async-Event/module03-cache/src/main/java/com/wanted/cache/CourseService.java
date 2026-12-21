package com.wanted.cache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/* comment.
 *   보드의 Read Model "수강 가능 강좌 목록" : 수강생이 신청할 강좌를 고를 때 보는 정보 -> 자주 읽고, 가끔 바뀐다.
 *   [DB 조회] 로그와 SQL 로그가 찍히면 캐시 미스(DB 조회), 찍히지 않으면 캐시 적중이다.
 *   조회 메서드는 slowQuery() 로 1초씩 기다린다. 컨트롤러의 [응답 시간] 로그로 캐시 적용 전과 후의 시간을 비교한다.
 *  */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    /* comment.
     *   @Cacheable("캐시 이름")
     *   - 캐시에 값이 있으면 메서드를 실행하지 않고 캐시의 값을 돌려준다.
     *   - 없으면 메서드를 실행하고 결과를 캐시에 저장한다.
     *   - 파라미터가 없으면 키는 SimpleKey.EMPTY 하나뿐이다.
     *  */
    // TODO 2. 결과를 "availableCourses" 캐시에 저장한다.
    @Transactional(readOnly = true)
    public List<CourseDTO> findAvailableCourses() {
        log.info("[DB 조회] 수강 가능 강좌 목록");
        slowQuery();
        return courseRepository.findAvailableCourses().stream().map(CourseDTO::from).toList();
    }

    /* key : 파라미터로 캐시 키를 정한다. 강좌마다 따로 저장된다. ("course" 캐시의 1, 2, 3 ...) */
    // TODO 3. 결과를 "course" 캐시에 courseId 를 키로 저장한다.
    @Transactional(readOnly = true)
    public CourseDTO findCourse(Long courseId) {
        log.info("[DB 조회] 강좌 - courseId={}", courseId);
        slowQuery();
        return CourseDTO.from(courseRepository.findById(courseId).orElseThrow());
    }

    /* comment.
     *   강좌 수정하기 -> 강좌 수정됨 : 캐시에 남은 옛날 값을 처리해야 한다.
     *   - @CachePut   : 메서드를 항상 실행하고, 그 결과로 캐시를 덮어쓴다. (이 강좌의 상세 캐시를 새 값으로)
     *   - @CacheEvict : 캐시를 지운다. allEntries = true 면 그 캐시의 모든 키를 지운다. (목록 캐시는 다음 조회 때 다시 채운다.)
     *   - @Caching    : 여러 캐시 어노테이션을 한 메서드에 함께 붙일 때 사용한다.
     *  */
    @Transactional
    // TODO 4. "course" 캐시의 이 강좌는 새 값으로 덮어쓰고, "availableCourses" 캐시는 모두 지운다.
    public CourseDTO changePrice(Long courseId, int price) {
        Course course = courseRepository.findById(courseId).orElseThrow();
        course.changePrice(price);
        log.info("[강좌] 강좌 수정됨 - courseId={}, price={}", courseId, price);
        return CourseDTO.from(course);
    }

    /* /courses/compare 에서 캐시 미스부터 측정하려고 목록 캐시를 비운다. */
    @CacheEvict(value = "availableCourses", allEntries = true)
    public void clearAvailableCourses() {
    }

    /* comment.
     *   실습 DB 는 데이터가 몇 건 없어서 몇 ms 만에 조회가 끝난다.
     *   실무의 무거운 쿼리(여러 테이블 조인, 집계, 외부 API 호출)를 흉내 내려고 1초 기다린다.
     *  */
    private void slowQuery() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
