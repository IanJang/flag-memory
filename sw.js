// 게임이 새 주소(https://flag-memory.web.app/)로 옮겨 갔어요.
// 예전 오프라인 저장을 지우고 스스로 꺼져요. 그다음부터 예전 주소는 이동 안내 페이지를 바로 받아요.
self.addEventListener("install", () => self.skipWaiting());
self.addEventListener("activate", e => {
  e.waitUntil(caches.keys().then(ks => Promise.all(ks.map(k => caches.delete(k))))
    .then(() => self.registration.unregister()));
});
