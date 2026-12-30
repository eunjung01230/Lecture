/** @type {import('next').NextConfig} */
const nextConfig = {

  // standalone은 spring에서 gradle처럼
  // next.js app을 build 하는 라이브러리 이다. 
  output: "standalone",
  // 로컬 개발용: /api 요청을 내 PC의 Spring으로 전달
  // AWS에서는 ALB가 /api 요청을 먼저 Spring으로 보내므로 사용되지 않음
  async rewrites() {
    return [{ source: "/api/:path*", destination: "http://localhost:8080/api/:path*" }];
  },
};

export default nextConfig;
