package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.s */
/* JADX INFO: loaded from: classes4.dex */
public class C12418s {

    /* JADX INFO: renamed from: a */
    public final Context f52721a;

    /* JADX INFO: renamed from: b */
    public C12374a0 f52722b = new C12374a0();

    /* JADX INFO: renamed from: com.hihonor.push.sdk.s$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Callable f52723a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ HonorPushCallback f52724b;

        public a(Callable callable, HonorPushCallback honorPushCallback) {
            this.f52723a = callable;
            this.f52724b = honorPushCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object objCall = this.f52723a.call();
                C12418s c12418s = C12418s.this;
                HonorPushCallback honorPushCallback = this.f52724b;
                c12418s.getClass();
                C12378b1.m56043a(new RunnableC12420t(c12418s, honorPushCallback, objCall));
            } catch (ApiException e) {
                C12418s.m56068a(C12418s.this, this.f52724b, e.getErrorCode(), e.getMessage());
            } catch (Exception unused) {
                C12418s c12418s2 = C12418s.this;
                HonorPushCallback honorPushCallback2 = this.f52724b;
                HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_INTERNAL_ERROR;
                C12418s.m56068a(c12418s2, honorPushCallback2, honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
            }
        }
    }

    public C12418s(Context context) {
        this.f52721a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m56068a(C12418s c12418s, HonorPushCallback honorPushCallback, int i, String str) {
        c12418s.getClass();
        C12378b1.m56043a(new RunnableC12422u(c12418s, honorPushCallback, i, str));
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m56069a(Callable<T> callable, HonorPushCallback<T> honorPushCallback) {
        a aVar = new a(callable, honorPushCallback);
        C12378b1 c12378b1 = C12378b1.f52651d;
        if (c12378b1.f52653b == null) {
            synchronized (c12378b1.f52654c) {
                try {
                    if (c12378b1.f52653b == null) {
                        c12378b1.f52653b = c12378b1.m56045b();
                    }
                } finally {
                }
            }
        }
        c12378b1.f52653b.execute(aVar);
    }
}
