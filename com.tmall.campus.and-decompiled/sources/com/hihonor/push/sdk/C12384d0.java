package com.hihonor.push.sdk;

import android.os.Looper;
import android.util.Log;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.C12432z;
import com.hihonor.push.sdk.InterfaceC12377b0;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.hihonor.push.sdk.d0 */
/* JADX INFO: loaded from: classes4.dex */
public class C12384d0 implements InterfaceC12377b0 {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f52658a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b */
    public volatile IPushInvoke f52659b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12377b0.a f52660c;

    /* JADX INFO: renamed from: d */
    public ServiceConnectionC12390f0 f52661d;

    public C12384d0(InterfaceC12377b0.a aVar) {
        this.f52660c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m56053a() {
        return this.f52658a.get() == 3 || this.f52658a.get() == 4;
    }

    /* JADX INFO: renamed from: a */
    public final void m56052a(int i) {
        Log.i("PushConnectionClient", "notifyFailed result: " + i);
        InterfaceC12377b0.a aVar = this.f52660c;
        if (aVar != null) {
            C12432z.a aVar2 = (C12432z.a) aVar;
            if (Looper.myLooper() == C12432z.this.f52755a.getLooper()) {
                aVar2.m56076a(HonorPushErrorEnum.fromCode(i));
            } else {
                C12432z.this.f52755a.post(new RunnableC12430y(aVar2, i));
            }
        }
    }
}
