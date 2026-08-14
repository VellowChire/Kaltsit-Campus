package com.byazt.p428i;

import android.net.Uri;
import android.os.Handler;
import com.byazt.p356et.C7704y;
import com.byazt.p384gb.C7955i;
import com.byazt.p425hx.C8187vf;
import com.byazt.p501lh.C8793a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.net.InetAddress;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.i.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 73, 15})
public class C8205t {

    /* JADX INFO: renamed from: a */
    public final Handler f35840a;

    /* JADX INFO: renamed from: t */
    public final Handler f35841t;

    /* JADX INFO: renamed from: vf */
    public final C7704y<String, a> f35842vf;

    /* JADX INFO: renamed from: com.byazt.i.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 73, 228})
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f35851a;

        /* JADX INFO: renamed from: vf */
        public List<InetAddress> f35852vf;

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.byazt.i.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo37250vf(String str, List<InetAddress> list);
    }

    /* JADX INFO: renamed from: com.byazt.i.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 73, 300})
    public static class t {

        /* JADX INFO: renamed from: vf */
        public static final C8205t f35853vf = new C8205t();
    }

    private C8205t() {
        this.f35842vf = new C7704y<>(4, 16, false);
        this.f35840a = new Handler(C8793a.m40906vf());
        this.f35841t = new Handler(C7955i.m35419vf());
    }

    /* JADX INFO: renamed from: vf */
    public static C8205t m37245vf() {
        return t.f35853vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m37248vf(final String str, final vf vfVar, final long j) {
        this.f35840a.post(new Runnable() { // from class: com.byazt.i.t.1
            @Override // java.lang.Runnable
            public void run() {
                C8205t.this.m37244a(str, vfVar, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37244a(final String str, final vf vfVar, long j) {
        final a aVar;
        List<InetAddress> listMo37252vf;
        InterfaceC8207w interfaceC8207wM42220cp;
        try {
            String host = Uri.parse(str).getHost();
            synchronized (this.f35842vf) {
                aVar = this.f35842vf.get(host);
            }
            if (aVar != null) {
                if (System.currentTimeMillis() - aVar.f35851a < C8187vf.m37100t().m37116vf("dns_expire_min", 10) * 60000) {
                    if (vfVar != null) {
                        vfVar.mo37250vf(str, aVar.f35852vf);
                        return;
                    }
                    return;
                }
            }
            Runnable runnable = new Runnable() { // from class: com.byazt.i.t.2
                @Override // java.lang.Runnable
                public void run() {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        String str2 = str;
                        a aVar2 = aVar;
                        vfVar2.mo37250vf(str2, aVar2 == null ? null : aVar2.f35852vf);
                    }
                }
            };
            this.f35841t.postDelayed(runnable, j);
            if (C8187vf.m37100t().m37116vf("use_host_dns", 1) != 1 || (interfaceC8207wM42220cp = C9018t.m42220cp()) == null) {
                listMo37252vf = null;
            } else {
                try {
                    listMo37252vf = interfaceC8207wM42220cp.mo37252vf(host);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    listMo37252vf = null;
                }
            }
            if (listMo37252vf == null || listMo37252vf.isEmpty()) {
                try {
                    listMo37252vf = C9018t.m42249p().mo37252vf(host);
                } catch (Throwable th2) {
                    C8826qa.m41139vf(th2);
                }
            }
            if (listMo37252vf != null && !listMo37252vf.isEmpty()) {
                m37247vf(host, listMo37252vf);
            } else if (aVar != null) {
                listMo37252vf = aVar.f35852vf;
            }
            this.f35841t.removeCallbacks(runnable);
            if (vfVar != null) {
                vfVar.mo37250vf(str, listMo37252vf);
            }
        } catch (Throwable th3) {
            C8826qa.m41139vf(th3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m37247vf(String str, List<InetAddress> list) {
        synchronized (this.f35842vf) {
            try {
                a aVar = this.f35842vf.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f35842vf.put(str, aVar);
                }
                aVar.f35852vf = list;
                aVar.f35851a = System.currentTimeMillis();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
