package clearing;

import java.util.List;

/** 夜の売上確定（架空）。batch.yml の clearing.start に始まる。 */
public class ClearingJob {

    private final SaleReader reader;
    private final LimitCheck limitCheck = new LimitCheck();
    private final SalesWriter writer;

    public ClearingJob(SaleReader reader, SalesWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public void run(String batchId) {
        // 開始の時点で承認済み（APPROVED）の売上を、まとめて読む
        List<Sale> sales = reader.readApproved();

        LimitCheck.Outcome outcome = limitCheck.check(sales);
        if (!outcome.rejected.isEmpty()) {
            // 上限額を超えた pinless の売上があった
            throw new ClearingException(ErrorCodes.E5210,
                    "上限額を超えた売上があります（batchId=" + batchId + "）");
        }

        for (Sale sale : outcome.valid) {
            // 読んだあとに状態が変わっていたら（確定の途中で取り消された、など）、止める
            if (!"APPROVED".equals(reader.currentStatus(sale.getId()))) {
                throw new ClearingException(ErrorCodes.E5103,
                        "売上確定に失敗しました（batchId=" + batchId + "）");
            }
            writer.write(sale);
        }
    }
}
