package com.anythink.core.common.p145l.p146a;

import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.p145l.p156g.C4846b;
import com.anythink.core.common.p145l.p156g.C4847c;

/* JADX INFO: renamed from: com.anythink.core.common.l.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4822a {
    /* JADX INFO: renamed from: a */
    private static IATBaseAdAdapter m11449a(IATBaseAdAdapter iATBaseAdAdapter) {
        return new C4823b(iATBaseAdAdapter);
    }

    /* JADX INFO: renamed from: a */
    private static ATCustomLoadListener m11448a(IATBaseAdAdapter iATBaseAdAdapter, ATCustomLoadListener aTCustomLoadListener) {
        if (iATBaseAdAdapter == null || aTCustomLoadListener == null) {
            return null;
        }
        C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
        return (serverExtraInfo == null || !serverExtraInfo.m11504k()) ? aTCustomLoadListener : new C4847c(aTCustomLoadListener, serverExtraInfo);
    }

    /* JADX INFO: renamed from: a */
    private static ATBiddingListener m11447a(IATBaseAdAdapter iATBaseAdAdapter, ATBiddingListener aTBiddingListener) {
        if (iATBaseAdAdapter == null || aTBiddingListener == null) {
            return null;
        }
        C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
        return (serverExtraInfo == null || !serverExtraInfo.m11504k()) ? aTBiddingListener : new C4846b(aTBiddingListener, serverExtraInfo);
    }
}
