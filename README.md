트래픽이 많은 서비스에서 게시글/공지 **조회수를 DB에 직접 업데이트 DB 부하가 발생할 수 있습니다.  
이를 해결하기 위해 Redis 캐싱 → 주기적 Flush → RDB 반영 구조를 구현한 샘플 프로젝트입니다.

- 조회수 증가 시 RDB가 아닌 redis 조회수 증가
- 일정 주기마다 Redis → RDB 로 flush  
  (본 샘플에서는 DB 대신 `println` 으로 반영 로그 출력)
  
- 간단한 REST API 제공  
  - `POST /views/{id}` : 조회수 증가  
  - `GET /views/{id}` : 현재 캐시된 조회수 조회
