package com.smartdigimkt.p1396r1;

import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18707r0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68690a;

    public C18707r0(BaseScreenATView baseScreenATView) {
        this.f68690a = baseScreenATView;
    }

    /* JADX INFO: renamed from: a */
    public final void m77570a(boolean z) {
        BaseScreenATView baseScreenATView = this.f68690a;
        baseScreenATView.f69124t0 = z;
        if (z) {
            baseScreenATView.mo77722a(SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA);
        }
    }
}
