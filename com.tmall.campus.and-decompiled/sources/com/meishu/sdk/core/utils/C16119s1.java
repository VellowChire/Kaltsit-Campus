package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.s1 */
/* JADX INFO: compiled from: VideoLoadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16119s1 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15949h f60294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60296c;

    public C16119s1(VideoLoadManager videoLoadManager, InterfaceC15949h interfaceC15949h, int i, String str) {
        this.f60294a = interfaceC15949h;
        this.f60295b = i;
        this.f60296c = str;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        this.f60294a.onFail(this.f60295b, this.f60296c);
    }
}
