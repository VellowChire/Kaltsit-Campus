package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.core.p976e.p978b.C13598a;
import com.kwad.components.offline.api.core.api.IFlowUuid;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13793f implements IFlowUuid {
    @Override // com.kwad.components.offline.api.core.api.IFlowUuid
    public final String encryptLongToBase64(long j) {
        try {
            return C13598a.m63123B(j);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    @Override // com.kwad.components.offline.api.core.api.IFlowUuid
    public final long decryptLongFromBase64(String str) {
        try {
            return C13598a.m63124am(str);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 0L;
        }
    }
}
