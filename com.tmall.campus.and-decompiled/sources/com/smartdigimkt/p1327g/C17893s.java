package com.smartdigimkt.p1327g;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.smartdigimkt.g.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17893s extends AbstractRunnableC17894t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17900z f66164a;

    public C17893s(C17900z c17900z) {
        this.f66164a = c17900z;
    }

    @Override // com.smartdigimkt.p1327g.AbstractRunnableC17894t, java.lang.Runnable
    public final void run() {
        String string;
        Thread.currentThread().setName("sdm_download_apk");
        try {
            C17900z c17900z = this.f66164a;
            if (c17900z.f66197i == 3) {
                return;
            }
            C17900z.m76867a(c17900z);
        } catch (Throwable th) {
            try {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            } catch (Throwable unused) {
                string = null;
            }
            this.f66164a.m76869a(3, "DownloadLoader#start() >>> download failed: msg = " + th.getMessage() + ", stackTrace = " + string);
        }
    }
}
