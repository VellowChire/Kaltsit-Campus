package com.smartdigimkt.p1327g;

import com.smartdigimkt.p1321f.C17834p;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.smartdigimkt.g.i */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17883i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17892r f66107b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC17888n f66108c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17889o f66109d;

    public RunnableC17883i(C17889o c17889o, String str, C17892r c17892r, C17834p c17834p) {
        this.f66109d = c17889o;
        this.f66106a = str;
        this.f66107b = c17892r;
        this.f66108c = c17834p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f66106a).openConnection();
            httpURLConnection.setRequestMethod("HEAD");
            int contentLength = httpURLConnection.getContentLength();
            this.f66107b.f66145h = contentLength;
            String headerField = httpURLConnection.getHeaderField("Accept-Ranges");
            if (headerField == null || !headerField.equals("bytes")) {
                this.f66107b.f66163z = false;
            } else {
                this.f66107b.f66163z = true;
            }
            this.f66109d.m76853a(this.f66106a, contentLength, this.f66107b.m76858b());
        } catch (Throwable th) {
            th.getMessage();
        }
        this.f66108c.onCallback(this.f66107b);
    }
}
