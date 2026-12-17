package com.wanted.module01restapi.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;

// 예약 관련 데이터를 담는 DTO 클래스
// @Schema : Swagger 문서의 'Schemas' 영역에 이 DTO 가 어떤 모양인지 설명한다.
// example 값은 Swagger UI 의 'Try it out' 요청 바디 기본값으로도 채워진다.
@Schema(description = "예매 정보")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ReservationDTO {

    // READ_ONLY : 서버가 채우는 값이라 요청 바디 예시에서는 빠지고, 응답에만 보인다.
    @Schema(description = "예매 번호 (서버에서 자동 부여)", example = "5", accessMode = Schema.AccessMode.READ_ONLY)
    private int no;

    @Schema(description = "좌석 번호 (열-번호)", example = "C-3")
    private String seat;

    @Schema(description = "예매자 이름", example = "홍길동")
    private String name;

    @Schema(description = "비회원 예매 확인용 비밀번호", example = "1234")
    private String pwd;                 // 비회원 예매 확인용 PWD

    @Schema(description = "예매 시각 (서버에서 자동 기록)", example = "2026-12-14T20:00:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime reservedAt;   // 예매 시각
}
