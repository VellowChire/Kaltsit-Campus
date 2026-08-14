package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.C16043d;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.n0 */
/* JADX INFO: compiled from: OpenAppDialogStateChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16103n0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16100m0 f60237a;

    public C16103n0(C16100m0 c16100m0) {
        this.f60237a = c16100m0;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        super.safeRun();
        if (C16043d.m71787a()) {
            LogUtil.dev("OpenAppDialogStateChecker", "dialog state 3");
            this.f60237a.f60232f = Boolean.FALSE;
        } else {
            LogUtil.dev("OpenAppDialogStateChecker", "dialog state 5");
            this.f60237a.f60232f = Boolean.TRUE;
        }
        C16100m0 c16100m0 = this.f60237a;
        C16100m0.m71932a(c16100m0, c16100m0.f60232f.booleanValue());
    }
}
