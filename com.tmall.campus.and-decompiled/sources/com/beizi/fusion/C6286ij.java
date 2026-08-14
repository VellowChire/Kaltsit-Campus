package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.C6557rn;
import com.beizi.p235ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.p235ad.internal.splash.SplashUnifiedActionData;
import com.beizi.p235ad.internal.splash.SplashUnifiedAdResponse;

/* JADX INFO: renamed from: com.beizi.fusion.ij */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6286ij extends AbstractC6354l3 {

    /* JADX INFO: renamed from: P */
    private InterfaceC6319jo f24618P;

    /* JADX INFO: renamed from: Q */
    private View f24619Q;

    /* JADX INFO: renamed from: com.beizi.fusion.ij$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f24620a;

        public a(View view) {
            this.f24620a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f24620a != null && C6286ij.this.f24618P != null && C6286ij.this.f24922c != null) {
                    C6286ij.this.f24922c.m24289f(this.f24620a, C6286ij.this.f24931l);
                    if (C6286ij.this.f24939t) {
                        C6286ij.this.f24940u = true;
                        C6649v3.m24935b().m24939a(C6286ij.this.f24937r);
                    }
                    if (AbstractC6586so.m24533c(this.f24620a)) {
                        Log.e("BeiZisAd", "enter BeiZi ad show");
                        C6286ij.this.f24618P.onAdShown();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ij$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24622a;

        public b(int i) {
            this.f24622a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6286ij.this.f24618P.onAdFailed(this.f24622a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ij$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SplashUnifiedAdResponse f24624a;

        public c(SplashUnifiedAdResponse splashUnifiedAdResponse) {
            this.f24624a = splashUnifiedAdResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6286ij.this.f24618P != null) {
                Log.e("BeiZisAd", "enter BeiZi ad load");
                C6286ij.this.f24618P.mo22452a(this.f24624a);
            }
        }
    }

    public C6286ij(Context context, String str) {
        super(context, str, EnumC6691wh.SPLASHUNIFIED);
    }

    /* JADX INFO: renamed from: a */
    public void m22144a(InterfaceC6319jo interfaceC6319jo) {
        this.f24618P = interfaceC6319jo;
    }

    /* JADX INFO: renamed from: a */
    public void m22142a(View view) {
        if (view == null) {
            return;
        }
        try {
            this.f24619Q = view;
            view.post(new a(view));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22143a(SplashUnifiedActionData splashUnifiedActionData) {
        Context context;
        try {
            if (this.f24618P != null && splashUnifiedActionData != null && this.f24619Q != null) {
                int clickType = splashUnifiedActionData.getClickType();
                if (clickType == 10) {
                    if (this.f24922c != null && this.f24923d && (context = this.f24619Q.getContext()) != null) {
                        Intent intent = new Intent(context, (Class<?>) DownloadAppInfoActivity.class);
                        String strM24296j = this.f24922c.m24296j();
                        String strM24303o = this.f24922c.m24303o();
                        String strM24302n = this.f24922c.m24302n();
                        if (TextUtils.isEmpty(strM24303o)) {
                            strM24303o = strM24302n;
                        }
                        String strM24305p = this.f24922c.m24305p();
                        String strM24309r = this.f24922c.m24309r();
                        intent.putExtra("title_content_key", strM24296j);
                        intent.putExtra("privacy_content_key", strM24305p);
                        intent.putExtra("permission_content_key", strM24303o);
                        intent.putExtra("intro_content_key", strM24309r);
                        intent.addFlags(268435456);
                        context.startActivity(intent);
                        return;
                    }
                    return;
                }
                if (clickType == 20) {
                    this.f24618P.onAdClosed();
                    return;
                }
                C6557rn c6557rn = this.f24922c;
                if (c6557rn == null) {
                    return;
                }
                c6557rn.m24278c(true);
                C6245h5 c6245h5 = new C6245h5();
                if (!TextUtils.isEmpty(splashUnifiedActionData.getDownX())) {
                    c6245h5.m21776g(splashUnifiedActionData.getDownX());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getDownY())) {
                    c6245h5.m21778h(splashUnifiedActionData.getDownY());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getDownRawX())) {
                    c6245h5.m21772e(splashUnifiedActionData.getDownRawX());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getDownRawY())) {
                    c6245h5.m21774f(splashUnifiedActionData.getDownRawY());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getUpX())) {
                    c6245h5.m21768c(splashUnifiedActionData.getUpX());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getUpY())) {
                    c6245h5.m21770d(splashUnifiedActionData.getUpY());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getUpRawX())) {
                    c6245h5.m21764a(splashUnifiedActionData.getUpRawX());
                }
                if (!TextUtils.isEmpty(splashUnifiedActionData.getUpRawY())) {
                    c6245h5.m21766b(splashUnifiedActionData.getUpRawY());
                }
                this.f24922c.m24261a(this.f24619Q, c6245h5, String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis() + 10), this.f24928i, this.f24931l, clickType);
                this.f24928i = true;
                this.f24618P.onAdClick();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6354l3
    /* JADX INFO: renamed from: a */
    public void mo19529a(int i) {
        if (this.f24618P == null || this.f24929j || this.f24926g) {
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
        if (TextUtils.isEmpty(c6557rn.m24283d0())) {
            mo19529a(3);
            return;
        }
        m22671e(c6557rn.m24253V());
        m22659a(c6557rn.m24276c());
        m22666b(c6557rn.m24297j0());
        SplashUnifiedAdResponse splashUnifiedAdResponse = new SplashUnifiedAdResponse();
        splashUnifiedAdResponse.setImageUrl(c6557rn.m24283d0());
        C6557rn.e eVarM24240I = c6557rn.m24240I();
        if (eVarM24240I != null) {
            splashUnifiedAdResponse.setIconUrl(eVarM24240I.m24324a());
        }
        C6557rn.e eVarM24292h = c6557rn.m24292h();
        if (eVarM24292h != null) {
            splashUnifiedAdResponse.setTextUrl(eVarM24292h.m24324a());
        }
        splashUnifiedAdResponse.setPrice(c6557rn.m24253V());
        if (c6557rn.m24297j0()) {
            splashUnifiedAdResponse.setElements("应用名称：" + c6557rn.m24296j() + " | 开发者：" + c6557rn.m24298k() + " | 应用版本：" + c6557rn.m24307q() + " | 权限详情 | 隐私协议 | 功能介绍");
        }
        splashUnifiedAdResponse.setDownloadApp(c6557rn.m24297j0());
        Handler handler = this.f24914J;
        if (handler != null) {
            handler.post(new c(splashUnifiedAdResponse));
        }
    }
}
