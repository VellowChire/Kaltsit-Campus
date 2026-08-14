package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.bj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6091bj extends AbstractC6354l3 {

    /* JADX INFO: renamed from: P */
    private InterfaceC6441ni f23256P;

    /* JADX INFO: renamed from: Q */
    private String f23257Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC6497pi f23258R;

    /* JADX INFO: renamed from: com.beizi.fusion.bj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6552ri {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6552ri f23259a;

        public a(InterfaceC6552ri interfaceC6552ri) {
            this.f23259a = interfaceC6552ri;
        }

        @Override // com.beizi.fusion.InterfaceC6552ri
        public void onAdShown() {
            if (C6091bj.this.f24939t) {
                C6091bj.this.f24940u = true;
                C6649v3.m24935b().m24939a(C6091bj.this.f24937r);
            }
            InterfaceC6552ri interfaceC6552ri = this.f23259a;
            if (interfaceC6552ri != null) {
                interfaceC6552ri.onAdShown();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23261a;

        public b(int i) {
            this.f23261a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6091bj.this.f23256P != null) {
                C6091bj.this.f23256P.onAdFailed(this.f23261a);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6091bj.this.f23256P != null) {
                C6091bj.this.f23256P.onAdFailed(3);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.bj$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6091bj.this.f23256P != null) {
                C6091bj.this.f23256P.mo21436a(C6091bj.this.f23258R);
            }
        }
    }

    public C6091bj(Context context, String str, int i) {
        super(context, str, EnumC6691wh.NATIVE);
    }

    /* JADX INFO: renamed from: g */
    public void m20224g(String str) {
        this.f23257Q = str;
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: s */
    public String mo20225s() {
        return this.f23257Q;
    }

    /* JADX INFO: renamed from: a */
    public void m20223a(InterfaceC6441ni interfaceC6441ni) {
        this.f23256P = interfaceC6441ni;
    }

    /* JADX INFO: renamed from: a */
    public void m20222a(View view, InterfaceC6552ri interfaceC6552ri) {
        InterfaceC6497pi interfaceC6497pi = this.f23258R;
        if (interfaceC6497pi == null || view == null || interfaceC6552ri == null) {
            return;
        }
        interfaceC6497pi.mo20593a(view, new a(interfaceC6552ri));
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i) {
        if (this.f23256P == null || this.f24929j || this.f24926g) {
            return;
        }
        this.f24929j = true;
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new b(i));
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19532a(C6557rn c6557rn) {
        InterfaceC6497pi interfaceC6497piM24247P = c6557rn.m24247P();
        this.f23258R = interfaceC6497piM24247P;
        if (interfaceC6497piM24247P == null) {
            Handler handler = this.f24914J;
            if (handler != null) {
                handler.post(new c());
                return;
            }
            return;
        }
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        m20224g(this.f23258R.mo20601c());
        ((C6132d4) this.f23258R).m20609e(this.f24939t);
        ((C6132d4) this.f23258R).m20608e(this.f24931l);
        Handler handler2 = this.f24914J;
        if (handler2 != null) {
            handler2.post(new d());
        }
    }
}
