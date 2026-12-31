# auth-api（架空）

カード決済の承認を返す API。練習用の作り物で、ビルドや実行はできません。

- `src/main/resources/application.yml`：設定値（タッチ決済の上限額など）
- `src/main/java/auth/ContactlessCheck.java`：タッチ決済で暗証番号を省いてよいかの判定
- `src/main/java/auth/AuthorizationService.java`：承認
- `src/main/java/auth/CancelService.java`：承認の取消

Copyright (c) 2026 Tsuyoshi Hemmi. All Rights Reserved.
