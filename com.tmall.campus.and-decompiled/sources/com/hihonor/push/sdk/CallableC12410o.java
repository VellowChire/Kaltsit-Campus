package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.entity.BooleanResult;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.hihonor.push.sdk.o */
/* JADX INFO: loaded from: classes4.dex */
public class CallableC12410o implements Callable<Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12418s f52708a;

    public CallableC12410o(C12418s c12418s) {
        this.f52708a = c12418s;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        this.f52708a.f52722b.getClass();
        try {
            C12381c1 c12381c1 = new C12381c1(UpMsgType.QUERY_PUSH_STATUS, null);
            c12381c1.f52677e = C12376b.m56026a();
            return Boolean.valueOf(((BooleanResult) C12376b.m56030a(C12432z.f52754c.m56073a(c12381c1))).getStatus());
        } catch (Exception e) {
            throw C12376b.m56029a(e);
        }
    }
}
