package com.wanted.module01restapi.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Map;

// 해당 클래스는 공통 응답 템플릿이다.
// 여러 명의 개발자가 API를 개발할 때
// 하나의 표준 응답 클래스를 통해서 응답할 수 있게 한다.
@Schema(description = "공통 응답 템플릿")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ResponseMessage {

    @Schema(description = "HTTP 상태 코드", example = "200")
    private int httpStatusCode;

    @Schema(description = "응답 메시지", example = "예매 조회 성공!")
    private String message;

    // 실패 응답(404, 409)에서는 null 로 내려간다.
    @Schema(description = "응답 데이터 (key : reservations / reservation). 실패 시 null", nullable = true)
    private Map<String, Object> data;

}
