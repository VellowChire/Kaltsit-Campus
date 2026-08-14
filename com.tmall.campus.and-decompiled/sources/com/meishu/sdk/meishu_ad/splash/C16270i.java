package com.meishu.sdk.meishu_ad.splash;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.view.ViewContainer;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.i */
/* JADX INFO: compiled from: SplashTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16270i extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60838a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16273l f60839b;

    public C16270i(C16273l c16273l, C16264c c16264c) {
        this.f60839b = c16273l;
        this.f60838a = c16264c;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            C16273l c16273l = this.f60839b;
            MeishuSplashRootView meishuSplashRootView = c16273l.f60845c;
            c16273l.f60843a = meishuSplashRootView != null ? (ViewContainer) meishuSplashRootView.findViewById(C15841R.id.ms_webview_container) : null;
            C16273l c16273l2 = this.f60839b;
            ViewContainer viewContainer = c16273l2.f60843a;
            if (viewContainer == null) {
                c16273l2.m72140a();
                return;
            }
            if (Boolean.FALSE.equals(viewContainer.f61013b)) {
                LogUtil.dev("l", "View has been removed");
                this.f60839b.m72140a();
                return;
            }
            C16273l c16273l3 = this.f60839b;
            c16273l3.f60843a.addView(c16273l3.f60844b.f60452a, new ViewGroup.LayoutParams(-1, -1));
            this.f60839b.f60843a.setVisibility(0);
            C16264c c16264c = this.f60838a;
            Map<Integer, Integer> map = C16084h.f60197a;
            if (c16264c != null) {
                try {
                    if (c16264c.mo72070a() != null) {
                        BaseAdSlot baseAdSlot = c16264c.mo72070a() instanceof BaseAdSlot ? (BaseAdSlot) c16264c.mo72070a() : null;
                        if (baseAdSlot != null) {
                            baseAdSlot.getAppendInfo().getClickExtInfo().setWebTempId(baseAdSlot.getWebTempId(), true);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C16273l c16273l4 = this.f60839b;
            ViewContainer viewContainer2 = c16273l4.f60843a;
            if (viewContainer2 != null) {
                viewContainer2.setWindowEventListener(new C16272k(c16273l4));
            }
            C16273l c16273l5 = this.f60839b;
            C16273l.m72139a(c16273l5, c16273l5.f60845c);
            C16273l c16273l6 = this.f60839b;
            Context context = c16273l6.f60843a.getContext();
            if (context instanceof Activity) {
                c16273l6.f60846d = (Activity) context;
                C16271j c16271j = new C16271j(c16273l6);
                c16273l6.f60847e = c16271j;
                C16043d.m71785a(c16271j);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
