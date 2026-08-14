package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.hihonor.push.sdk.l */
/* JADX INFO: loaded from: classes4.dex */
public class C12404l {

    /* JADX INFO: renamed from: e */
    public static final C12404l f52696e = new C12404l();

    /* JADX INFO: renamed from: a */
    public WeakReference<Context> f52697a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f52698b = false;

    /* JADX INFO: renamed from: c */
    public volatile boolean f52699c = false;

    /* JADX INFO: renamed from: d */
    public C12418s f52700d;

    /* JADX INFO: renamed from: com.hihonor.push.sdk.l$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f52701a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ HonorPushCallback f52702b;

        public a(Runnable runnable, HonorPushCallback honorPushCallback) {
            this.f52701a = runnable;
            this.f52702b = honorPushCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C12404l.this.f52698b) {
                this.f52701a.run();
                return;
            }
            HonorPushCallback honorPushCallback = this.f52702b;
            if (honorPushCallback != null) {
                HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_NOT_INITIALIZED;
                honorPushCallback.onFailure(honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m56065a(Context context) {
        return HonorPushErrorEnum.SUCCESS.statusCode == C12376b.m56038b(context);
    }

    /* JADX INFO: renamed from: a */
    public Context m56063a() {
        return this.f52697a.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m56064a(Runnable runnable, HonorPushCallback<?> honorPushCallback) {
        C12378b1.m56043a(new a(runnable, honorPushCallback));
    }
}
