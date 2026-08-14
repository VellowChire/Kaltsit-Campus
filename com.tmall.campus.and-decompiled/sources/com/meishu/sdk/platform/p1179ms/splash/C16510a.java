package com.meishu.sdk.platform.p1179ms.splash;

import android.view.View;
import com.google.gson.Gson;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;
import java.util.HashMap;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.a */
/* JADX INFO: compiled from: MeishuAdNativeWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16510a extends AbstractC16477g<C16265d, SplashAdLoader, InterfaceC15938d> {

    /* JADX INFO: renamed from: b */
    public C16276v f61435b;

    /* JADX INFO: renamed from: c */
    public InterfaceC16262a f61436c;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.a$a */
    /* JADX INFO: compiled from: MeishuAdNativeWrapper.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                C16510a.this.f61435b = new C16276v(((SplashAdLoader) C16510a.this.adLoader).getContext());
                View view = null;
                ((InterfaceC15938d) C16510a.this.getLoaderListener()).onAdLoaded(null);
                boolean zBooleanValue = ((Boolean) C16510a.this.localParams.get(SplashAdLoader.KEY_AUTO_SHOW)).booleanValue();
                C16510a c16510a = C16510a.this;
                c16510a.f61436c = new C16516g(c16510a, (InterfaceC15938d) c16510a.getLoaderListener(), zBooleanValue, C16510a.this.f61435b);
                if (zBooleanValue && ((SplashAdLoader) C16510a.this.getAdLoader()).getAdContainer() == null) {
                    ((C16516g) C16510a.this.f61436c).onAdRenderFail("未指定广告容器", -1);
                    return;
                }
                Object obj = C16510a.this.localParams.get(SplashAdLoader.KEY_SKIP_BUTTON);
                if (obj != null && (obj instanceof View)) {
                    view = (View) obj;
                    view.setVisibility(4);
                }
                C16510a c16510a2 = C16510a.this;
                c16510a2.f61435b.m72175a((C16265d) c16510a2.f61198a, c16510a2.f61436c, c16510a2, view, zBooleanValue);
            } catch (Throwable th) {
                InterfaceC16262a interfaceC16262a = C16510a.this.f61436c;
                if (interfaceC16262a != null) {
                    ((C16516g) interfaceC16262a).onAdRenderFail("加载异常", -1);
                }
                th.printStackTrace();
            }
        }
    }

    public C16510a(SplashAdLoader splashAdLoader, C16265d c16265d) {
        super(splashAdLoader, c16265d);
    }

    @Override // com.meishu.sdk.platform.p1179ms.AbstractC16477g, com.meishu.sdk.platform.BasePlatformLoader, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        this.f61435b = null;
        InterfaceC16262a interfaceC16262a = this.f61436c;
        if (interfaceC16262a != null) {
            C16516g c16516g = (C16516g) interfaceC16262a;
            try {
                Gson gson = new Gson();
                HashMap map = new HashMap();
                map.put("stepNum", -1);
                map.put("msg", "destroy invoke");
                Integer numM72301a = c16516g.m72301a();
                if (numM72301a != null) {
                    map.put("creativeType", numM72301a);
                }
                C16110p1.m71950a(c16516g.f61474a, gson.toJson(map));
            } catch (Exception e) {
                e.printStackTrace();
            }
            c16516g.f61476c = null;
            c16516g.f61482i = null;
            c16516g.f61475b = null;
            this.f61436c = null;
        }
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        SdkHandler.runOnMainThread(new a());
    }
}
