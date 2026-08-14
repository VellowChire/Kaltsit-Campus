package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.C6800yp;
import com.beizi.p235ad.p236v2.activity.BeiZiNewRewardVideoActivity;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.dj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6147dj extends AbstractC6354l3 {

    /* JADX INFO: renamed from: S */
    public static C6147dj f23605S;

    /* JADX INFO: renamed from: P */
    private InterfaceC6174ej f23606P;

    /* JADX INFO: renamed from: Q */
    private boolean f23607Q;

    /* JADX INFO: renamed from: R */
    private String f23608R;

    /* JADX INFO: renamed from: com.beizi.fusion.dj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6800yp.e {
        public a() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19106a() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19107a(String str) {
            AbstractC6440nh.m23342a("BeiZisAd", "onVideoLoaded: 加载成功");
            C6147dj.this.f23608R = str;
            if (C6147dj.this.f23606P != null) {
                C6147dj.this.f23607Q = true;
                C6147dj.this.f23606P.mo21077a();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23610a;

        public b(int i) {
            this.f23610a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6147dj.this.f23606P.onAdFailedToLoad(this.f23610a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6147dj.this.m20731N();
        }
    }

    public C6147dj(Context context) {
        super(context, EnumC6691wh.REWARDEDVIDEO);
        this.f23607Q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m20731N() {
        String strM24239H;
        boolean zM24306p0;
        String strM24290f0;
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn != null) {
                zM24306p0 = c6557rn.m24306p0();
                strM24239H = this.f24922c.m24239H();
                strM24290f0 = this.f24922c.m24290f0();
            } else {
                strM24239H = null;
                zM24306p0 = false;
                strM24290f0 = null;
            }
            if (zM24306p0) {
                if (TextUtils.isEmpty(strM24290f0)) {
                    InterfaceC6174ej interfaceC6174ej = this.f23606P;
                    if (interfaceC6174ej != null) {
                        interfaceC6174ej.onAdFailedToLoad(3);
                        return;
                    }
                    return;
                }
                if (this.f23606P != null) {
                    Log.e("BeiZisAd", "enter BeiZi ad load");
                    this.f24926g = true;
                    this.f23606P.onAdLoaded();
                }
                C6800yp.m26184c().m26187a(this.f24920a, strM24290f0, false, new a());
                return;
            }
            if (TextUtils.isEmpty(strM24239H)) {
                InterfaceC6174ej interfaceC6174ej2 = this.f23606P;
                if (interfaceC6174ej2 != null) {
                    interfaceC6174ej2.onAdFailedToLoad(3);
                    return;
                }
                return;
            }
            if (this.f23606P != null) {
                this.f24926g = true;
                Log.e("BeiZisAd", "enter BeiZi ad load");
                this.f23606P.onAdLoaded();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: M */
    public String m20736M() {
        return this.f23608R;
    }

    /* JADX INFO: renamed from: O */
    public boolean m20737O() {
        return this.f23607Q;
    }

    /* JADX INFO: renamed from: P */
    public void m20738P() {
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.onAdClicked();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m20739Q() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn != null) {
            c6557rn.m24268a(false);
        }
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.onAdClosed();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m20740R() {
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.mo21080b();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m20741S() {
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.mo21081d();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m20742T() {
        if (this.f24939t) {
            this.f24940u = true;
            C6649v3.m24935b().m24939a(this.f24937r);
        }
        if (this.f23606P != null) {
            Log.e("BeiZisAd", "enter BeiZi ad show");
            this.f23606P.onAdShown();
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: d */
    public void mo19533d() {
        super.mo19533d();
        f23605S = null;
    }

    /* JADX INFO: renamed from: g */
    public void m20746g(String str) {
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.mo21078a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20744a(InterfaceC6174ej interfaceC6174ej) {
        this.f23606P = interfaceC6174ej;
    }

    /* JADX INFO: renamed from: a */
    public void m20743a(Context context) {
        AbstractC6440nh.m23344c("BeiZisAd", "showRewardVideo");
        f23605S = this;
        context.startActivity(new Intent(context, (Class<?>) BeiZiNewRewardVideoActivity.class));
    }

    /* JADX INFO: renamed from: a */
    public void m20745a(String str, int i) {
        InterfaceC6174ej interfaceC6174ej = this.f23606P;
        if (interfaceC6174ej != null) {
            interfaceC6174ej.mo21079a((Map) null);
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i) {
        if (this.f23606P == null || this.f24929j || this.f24926g) {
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
        if (c6557rn == null) {
            InterfaceC6174ej interfaceC6174ej = this.f23606P;
            if (interfaceC6174ej != null) {
                interfaceC6174ej.onAdFailedToLoad(3);
                return;
            }
            return;
        }
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new c());
        }
    }
}
