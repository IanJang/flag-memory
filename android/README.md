# Flag Memory — 안드로이드 앱

웹 게임을 앱 안에 넣고 WebView로 보여 주는 안드로이드 프로젝트예요.

- 게임 파일: `app/src/main/assets/` (`sync.py`가 웹 버전에서 복사해 넣어요)
- 앱 안에서는 `https://appassets.androidplatform.net/assets/index.html` 주소로 열려서
  그룹 랭킹(Firebase)과 사용 통계가 웹과 똑같이 동작해요.
- 광고 ID를 쓰지 않고, 상태바·아래 버튼 영역은 숨겨요(가장자리를 쓸면 잠깐 보임).
- 뒤로 가기: 열린 창 닫기 → 게임 중이면 메뉴 열기 → 처음 화면에서는 앱 닫기

## 빌드 (GitHub Actions)
`android/` 아래가 바뀌면 **Actions → Android build**가 자동으로 돌아요.
- `flag-memory-debug-apk`: 폰·패드에 바로 설치해 보는 테스트용 APK
- `flag-memory-release-aab`: Play에 올리는 서명된 AAB (저장소 비밀값에 서명 키가 있을 때만)

서명 키 비밀값: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`

Play에 새로 올릴 때마다 `app/build.gradle.kts`의 `versionCode`를 1씩 올려야 해요.
