package com.meishu.sdk.core.download;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.e */
/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15966e extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15963b f59857a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15965d f59858b;

    public C15966e(C15965d c15965d, C15963b c15963b) {
        this.f59858b = c15965d;
        this.f59857a = c15963b;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        Iterator<InterfaceC15969h> it = this.f59858b.f59849e.values().iterator();
        while (it.hasNext()) {
            it.next().mo71705b(this.f59857a);
        }
    }
}
