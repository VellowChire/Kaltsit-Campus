package com.meishu.sdk.core.utils;

import android.content.Context;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.x0 */
/* JADX INFO: compiled from: RequestUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16133x0 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f60340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AdType f60341b;

    public C16133x0(Context context, AdType adType) {
        this.f60340a = context;
        this.f60341b = adType;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16135y0.m72004a(this.f60340a, this.f60341b);
    }
}
