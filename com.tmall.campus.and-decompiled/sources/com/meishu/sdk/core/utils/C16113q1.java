package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.q1 */
/* JADX INFO: compiled from: VideoLoadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16113q1 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f60256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60258c;

    public C16113q1(VideoLoadManager videoLoadManager, List list, int i, String str) {
        this.f60256a = list;
        this.f60257b = i;
        this.f60258c = str;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        for (InterfaceC15949h interfaceC15949h : this.f60256a) {
            if (interfaceC15949h != null) {
                interfaceC15949h.onFail(this.f60257b, this.f60258c);
            }
        }
    }
}
