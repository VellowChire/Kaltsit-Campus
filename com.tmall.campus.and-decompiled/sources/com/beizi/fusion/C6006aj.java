package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.C6800yp;
import com.beizi.p235ad.p236v2.activity.BeiZiNewInterstitialActivity;

/* JADX INFO: renamed from: com.beizi.fusion.aj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6006aj extends AbstractC6354l3 {

    /* JADX INFO: renamed from: Q */
    public static C6006aj f22784Q;

    /* JADX INFO: renamed from: P */
    private AbstractC6480p1 f22785P;

    /* JADX INFO: renamed from: com.beizi.fusion.aj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f22787a;

        public b(int i) {
            this.f22787a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6006aj.this.f22785P.mo20405a(this.f22787a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.aj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6006aj.this.m19522M();
        }
    }

    public C6006aj(Context context) {
        super(context, EnumC6691wh.INTERSTITIAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m19522M() {
        String strM24236E;
        boolean zM24306p0;
        String strM24290f0;
        try {
            C6557rn c6557rn = this.f24922c;
            if (c6557rn != null) {
                zM24306p0 = c6557rn.m24306p0();
                strM24236E = this.f24922c.m24236E();
                strM24290f0 = this.f24922c.m24290f0();
            } else {
                strM24236E = null;
                zM24306p0 = false;
                strM24290f0 = null;
            }
            if (zM24306p0) {
                if (!TextUtils.isEmpty(strM24290f0)) {
                    C6800yp.m26184c().m26187a(this.f24920a, strM24290f0, false, new a());
                    return;
                }
                AbstractC6480p1 abstractC6480p1 = this.f22785P;
                if (abstractC6480p1 != null) {
                    abstractC6480p1.mo20405a(3);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(strM24236E)) {
                AbstractC6480p1 abstractC6480p12 = this.f22785P;
                if (abstractC6480p12 != null) {
                    abstractC6480p12.mo20405a(3);
                    return;
                }
                return;
            }
            if (this.f22785P != null) {
                this.f24926g = true;
                Log.e("BeiZisAd", "enter BeiZi ad load");
                this.f22785P.mo20408c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m19526N() {
        AbstractC6480p1 abstractC6480p1 = this.f22785P;
        if (abstractC6480p1 != null) {
            abstractC6480p1.mo20404a();
        }
    }

    /* JADX INFO: renamed from: O */
    public void m19527O() {
        C6557rn c6557rn = this.f24922c;
        if (c6557rn != null) {
            c6557rn.m24268a(false);
        }
        AbstractC6480p1 abstractC6480p1 = this.f22785P;
        if (abstractC6480p1 != null) {
            abstractC6480p1.mo20407b();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m19528P() {
        if (this.f24939t) {
            this.f24940u = true;
            C6649v3.m24935b().m24939a(this.f24937r);
        }
        if (this.f22785P != null) {
            Log.e("BeiZisAd", "enter BeiZi ad show");
            this.f22785P.mo20409d();
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: d */
    public void mo19533d() {
        super.mo19533d();
        f22784Q = null;
    }

    /* JADX INFO: renamed from: g */
    public void m19534g(String str) {
        AbstractC6480p1 abstractC6480p1 = this.f22785P;
        if (abstractC6480p1 != null) {
            abstractC6480p1.mo20406a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19531a(AbstractC6480p1 abstractC6480p1) {
        this.f22785P = abstractC6480p1;
    }

    /* JADX INFO: renamed from: a */
    public void m19530a(Context context) {
        AbstractC6440nh.m23344c("BeiZisAd", "showInterstitial");
        f22784Q = this;
        context.startActivity(new Intent(context, (Class<?>) BeiZiNewInterstitialActivity.class));
    }

    /* JADX INFO: renamed from: com.beizi.fusion.aj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements C6800yp.e {
        public a() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19107a(String str) {
            AbstractC6440nh.m23342a("BeiZisAd", "onVideoLoaded: 加载成功");
            if (C6006aj.this.f22785P != null) {
                C6006aj.this.f24926g = true;
                Log.e("BeiZisAd", "enter BeiZi ad load");
                C6006aj.this.f22785P.mo20408c();
            }
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19106a() {
            if (C6006aj.this.f22785P != null) {
                C6006aj.this.f22785P.mo20405a(6);
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i) {
        if (this.f22785P == null || this.f24929j || this.f24926g) {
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
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new c());
        }
    }
}
