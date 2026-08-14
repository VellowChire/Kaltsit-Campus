package com.smartdigimkt.p1434x2;

import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.smartdigimkt.x2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19196a extends Throwable {
    public C19196a(Exception exc) {
        super(exc);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        if (getCause() == null) {
            return super.toString();
        }
        return C19196a.class.getName() + ResponseProtocolType.COMMENT + getCause();
    }
}
