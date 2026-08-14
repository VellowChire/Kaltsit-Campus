package com.meishu.sdk.core.download;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.f */
/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15967f extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15963b f59859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15965d f59860b;

    public C15967f(C15965d c15965d, C15963b c15963b) {
        this.f59860b = c15965d;
        this.f59859a = c15963b;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        Iterator<InterfaceC15969h> it = this.f59860b.f59849e.values().iterator();
        while (it.hasNext()) {
            it.next().mo71702a(this.f59859a);
        }
    }
}
