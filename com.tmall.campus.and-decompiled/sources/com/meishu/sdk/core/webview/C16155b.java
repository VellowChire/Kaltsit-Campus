package com.meishu.sdk.core.webview;

import com.meishu.sdk.core.safe.C16038n;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.SdkHandler;
import java.util.Timer;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.b */
/* JADX INFO: compiled from: DisplayTimeOutMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16155b {

    /* JADX INFO: renamed from: b */
    public b f60398b;

    /* JADX INFO: renamed from: c */
    public b f60399c;

    /* JADX INFO: renamed from: f */
    public volatile int f60402f;

    /* JADX INFO: renamed from: a */
    public final Object f60397a = new Object();

    /* JADX INFO: renamed from: d */
    public boolean f60400d = false;

    /* JADX INFO: renamed from: e */
    public volatile Boolean f60401e = null;

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.b$a */
    /* JADX INFO: compiled from: DisplayTimeOutMonitor.java */
    public class a extends C16038n {

        /* JADX INFO: renamed from: com.meishu.sdk.core.webview.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DisplayTimeOutMonitor.java */
        public class C26188a extends RunnableC16036l {
            public C26188a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                C16155b.m72041a(C16155b.this, false, 3);
            }
        }

        public a() {
        }

        @Override // com.meishu.sdk.core.safe.C16038n
        /* JADX INFO: renamed from: a */
        public void mo71784a() {
            cancel();
            SdkHandler.getInstance().runOnUiThread(new C26188a());
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.b$b */
    /* JADX INFO: compiled from: DisplayTimeOutMonitor.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo72043a(boolean z, int i);
    }

    public C16155b(b bVar) {
        this.f60398b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m72042a(b bVar) {
        this.f60399c = bVar;
        if (this.f60401e != null) {
            if (bVar != null) {
                bVar.mo72043a(this.f60401e.booleanValue(), this.f60402f);
                this.f60399c = null;
                return;
            }
            return;
        }
        if (this.f60400d) {
            return;
        }
        this.f60400d = true;
        try {
            new Timer().schedule(new a(), C16115r0.m71975b() > 0 ? C16115r0.m71975b() : 1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72041a(C16155b c16155b, boolean z, int i) {
        synchronized (c16155b.f60397a) {
            try {
                if (c16155b.f60401e == null) {
                    c16155b.f60401e = Boolean.valueOf(z);
                    c16155b.f60402f = i;
                }
                b bVar = c16155b.f60398b;
                if (bVar != null) {
                    bVar.mo72043a(z, i);
                    c16155b.f60398b = null;
                }
                b bVar2 = c16155b.f60399c;
                if (bVar2 != null) {
                    bVar2.mo72043a(z, i);
                    c16155b.f60399c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
