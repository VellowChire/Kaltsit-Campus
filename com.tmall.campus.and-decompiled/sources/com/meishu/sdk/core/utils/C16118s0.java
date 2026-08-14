package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16079f0;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.s0 */
/* JADX INFO: compiled from: PackConfigUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16118s0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f60292a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.s0$a */
    /* JADX INFO: compiled from: PackConfigUtil.java */
    public class a implements C16079f0.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CountDownLatch f60293a;

        public a(C16118s0 c16118s0, CountDownLatch countDownLatch) {
            this.f60293a = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public void m71981a(boolean z) {
            try {
                this.f60293a.countDown();
            } catch (Throwable unused) {
            }
        }
    }

    public C16118s0(List list) {
        this.f60292a = list;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        int i = 0;
        while (i < this.f60292a.size()) {
            String str = (String) this.f60292a.get(i);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C16079f0.m71883a(str, i == 0, new a(this, countDownLatch));
            try {
                if (countDownLatch.getCount() > 0) {
                    countDownLatch.await(10L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
            i++;
        }
    }
}
