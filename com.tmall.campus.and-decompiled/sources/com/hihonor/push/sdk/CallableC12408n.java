package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.n */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12408n implements Callable<Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12418s f52706a;

    public CallableC12408n(C12418s c12418s) {
        this.f52706a = c12418s;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        C12418s c12418s = this.f52706a;
        C12374a0 c12374a0 = c12418s.f52722b;
        Context context = c12418s.f52721a;
        c12374a0.getClass();
        try {
            C12385d1 c12385d1 = new C12385d1(UpMsgType.UNREGISTER_PUSH_TOKEN, null);
            c12385d1.f52677e = C12376b.m56026a();
            C12376b.m56030a(C12432z.f52754c.m56073a(c12385d1));
            C12383d.f52657b.m56050a(context, null);
            return null;
        } catch (Exception e) {
            throw C12376b.m56029a(e);
        }
    }
}
