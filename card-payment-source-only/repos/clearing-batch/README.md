# clearing-batch（架空）

夜に、その日の承認済みの取引を売上として確定するバッチ。練習用の作り物で、ビルドや実行はできません。

- `src/main/resources/batch.yml`：開始時刻など
- `src/main/java/clearing/ClearingJob.java`：売上確定の本体
- `src/main/java/clearing/LimitCheck.java`：確定の前のチェック
- `src/main/java/clearing/ErrorCodes.java`：エラーコード

Copyright (c) 2026 Tsuyoshi Hemmi. All Rights Reserved.
