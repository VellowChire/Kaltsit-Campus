package com.ubix.ssp.p1504ad.p1509e.p1510n.p1513i;

import android.content.Intent;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.n.i.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23193a extends ThreadPoolExecutor {
    public C23193a(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, blockingQueue);
    }

    /* JADX INFO: renamed from: a */
    public int m79333a(RunnableC23194b runnableC23194b) {
        int iM79340d = runnableC23194b.m79340d();
        C23329t.m80216b("----------executeTask status " + iM79340d);
        if (iM79340d == 45 || iM79340d == 47 || iM79340d == 42) {
            runnableC23194b.m79336a(42);
            if (runnableC23194b.m79341e()) {
                Intent intent = new Intent();
                intent.setAction("ACTION_WAIT");
                intent.putExtra("service_intent_unique_id", runnableC23194b.m79338b().m79304e());
                intent.putExtra("service_intent_notify_id", runnableC23194b.m79338b().m79303d());
                runnableC23194b.m79337a(intent);
            }
            execute(runnableC23194b);
            return runnableC23194b.m79338b().m79304e();
        }
        if (iM79340d == 46) {
            Intent intent2 = new Intent();
            intent2.setAction("ACTION_COMPLETE");
            intent2.putExtra("service_intent_unique_id", runnableC23194b.m79338b().m79304e());
            intent2.putExtra("service_intent_notify_id", runnableC23194b.m79338b().m79303d());
            runnableC23194b.m79337a(intent2);
            return 0;
        }
        if (iM79340d != 44) {
            return runnableC23194b.m79338b().m79304e();
        }
        C23329t.m80216b("----------executeTask getNotifyId " + runnableC23194b.m79338b().m79303d());
        return runnableC23194b.m79338b().m79303d();
    }
}
