package com.smartdigimkt.p1414u0;

import java.io.IOException;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.smartdigimkt.u0.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C19000z extends IOException {
    public C19000z(Throwable th) {
        super("Unexpected " + th.getClass().getSimpleName() + ResponseProtocolType.COMMENT + th.getMessage(), th);
    }
}
