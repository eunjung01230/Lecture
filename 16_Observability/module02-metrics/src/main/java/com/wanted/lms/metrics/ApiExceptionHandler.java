package com.wanted.lms.metrics;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.HandlerMethod;

import java.util.NoSuchElementException;

/* comment.
 *   [module02] RestControllerAdvice : 예외를 알맞은 상태 코드로 바꾸고, 오류를 도메인별로 센다. -> lms.api.errors{domain, status, exception}
 *   정원이 가득 찬 것은 정상적인 거절(409)이다. 500 으로 응답하면 서버 오류율에 섞여서 진짜 장애를 가린다.
 *   서버 오류율 = 5xx 오류 수 ÷ 전체 요청 수(lms.api)
 *  */
@RestControllerAdvice
@RequiredArgsConstructor
public class ApiExceptionHandler {

    private final MeterRegistry meterRegistry;

    @ExceptionHandler
    public ProblemDetail handle(RuntimeException e, HandlerMethod handler) {
        // TODO 8. 예외를 알맞은 상태 코드로 바꾼다. (아래 줄을 switch 로 바꾼다.)
        //         정원 초과 IllegalStateException -> 409, 없는 강좌·수강·결제 NoSuchElementException -> 404, 나머지 -> 500
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        String domain = StringUtils.unqualify(handler.getBeanType().getPackageName());
        // TODO 9. 오류를 도메인별로 센다. (Counter lms.api.errors, 태그 domain, status, exception)
        return ProblemDetail.forStatusAndDetail(status, e.getMessage());
    }
}
