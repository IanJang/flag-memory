// 게임이 새 주소(https://flag-memory.web.app/)로 옮겨 갔어요.
// 열려 있는 예전 화면을 넘겨받아(그러면 예전 화면이 스스로 새로고침 → 이동 안내 페이지로 감),
// 예전 오프라인 저장을 지우고 스스로 꺼져요.
self.addEventListener("install", () => self.skipWaiting());
self.addEventListener("activate", e => {
  e.waitUntil(self.clients.claim()
    .then(() => caches.keys()).then(ks => Promise.all(ks.map(k => caches.delete(k))))
    .then(() => self.registration.unregister()));
});
