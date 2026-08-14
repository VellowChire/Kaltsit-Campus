package com.meishu.sdk.core.download;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.c */
/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15964c extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15963b f59842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15965d f59843b;

    public C15964c(C15965d c15965d, C15963b c15963b) {
        this.f59843b = c15965d;
        this.f59842a = c15963b;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        Iterator<InterfaceC15969h> it = this.f59843b.f59849e.values().iterator();
        while (it.hasNext()) {
            it.next().mo71702a(this.f59842a);
        }
    }
}
