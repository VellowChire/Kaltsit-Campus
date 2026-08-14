package com.meishu.sdk.meishu_ad.splash;

import android.app.Activity;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.service.InterfaceC16044e;
import com.meishu.sdk.core.webview.C16155b;
import com.meishu.sdk.core.webview.C16181q;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.meishu_ad.view.ViewContainer;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.l */
/* JADX INFO: compiled from: SplashTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16273l {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f60842f = 0;

    /* JADX INFO: renamed from: a */
    public ViewContainer f60843a;

    /* JADX INFO: renamed from: b */
    public C16183s f60844b;

    /* JADX INFO: renamed from: c */
    public MeishuSplashRootView f60845c;

    /* JADX INFO: renamed from: d */
    public Activity f60846d;

    /* JADX INFO: renamed from: e */
    public InterfaceC16044e f60847e;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.l$a */
    /* JADX INFO: compiled from: SplashTempUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo72142a(boolean z);
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.l$b */
    /* JADX INFO: compiled from: SplashTempUtil.java */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static void m72139a(C16273l c16273l, MeishuSplashRootView meishuSplashRootView) {
        c16273l.getClass();
        C15950i c15950i = new C15950i(meishuSplashRootView);
        c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
        c15950i.m71670b(C15841R.id.ms_download_layer_textview).m71672d(8);
        c15950i.m71670b(C15841R.id.ms_shakeRoot).m71672d(8);
    }

    /* JADX INFO: renamed from: a */
    public void m72141a(final a aVar) {
        C16155b c16155b;
        try {
            C16183s c16183s = this.f60844b;
            if (c16183s != null && (c16155b = c16183s.f60455d) != null) {
                c16155b.m72042a(new C16155b.b() { // from class: com.meishu.sdk.meishu_ad.splash.l$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.webview.C16155b.b
                    /* JADX INFO: renamed from: a */
                    public final void mo72043a(boolean z, int i) {
                        this.f$0.m72138a(aVar, z, i);
                    }
                });
                return;
            }
            if (aVar != null) {
                aVar.mo72142a(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (aVar != null) {
                aVar.mo72142a(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72138a(a aVar, boolean z, int i) {
        if (!z) {
            m72140a();
        }
        if (aVar != null) {
            aVar.mo72142a(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72140a() {
        try {
            InterfaceC16044e interfaceC16044e = this.f60847e;
            if (interfaceC16044e != null) {
                C16043d.m71788b(interfaceC16044e);
                this.f60847e = null;
                this.f60846d = null;
            }
            C16183s c16183s = this.f60844b;
            if (c16183s != null) {
                C16181q.m72065a(c16183s.f60452a);
                this.f60844b = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
