package com.hihonor.push.sdk;

import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.common.data.UpMsgType;

/* JADX INFO: renamed from: com.hihonor.push.sdk.a0 */
/* JADX INFO: loaded from: classes4.dex */
public class C12374a0 {
    /* JADX INFO: renamed from: a */
    public Void m56019a(boolean z) throws ApiException {
        try {
            C12394g1 c12394g1 = new C12394g1(z ? UpMsgType.TURN_ON_PUSH : UpMsgType.TURN_OFF_PUSH, null);
            c12394g1.f52677e = C12376b.m56026a();
            C12376b.m56030a(C12432z.f52754c.m56073a(c12394g1));
            return null;
        } catch (Exception e) {
            throw C12376b.m56029a(e);
        }
    }
}
