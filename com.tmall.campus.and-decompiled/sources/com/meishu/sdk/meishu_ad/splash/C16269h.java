package com.meishu.sdk.meishu_ad.splash;

import android.content.Context;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.webview.C16155b;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.core.webview.jsbridge.bean.ClickTempParam;
import com.meishu.sdk.core.webview.jsbridge.bean.GetDeviceInfoResBean;
import com.meishu.sdk.core.webview.listener.C16171b;
import com.meishu.sdk.meishu_ad.C16200g0;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.splash.C16273l;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.splash.C16516g;
import java.sql.Timestamp;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.h */
/* JADX INFO: compiled from: SplashTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16269h extends C16171b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f60832a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60833b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MeishuSplashRootView f60834c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16264c f60835d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16273l.b f60836e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16273l f60837f;

    public C16269h(C16273l c16273l, Context context, C16265d c16265d, MeishuSplashRootView meishuSplashRootView, C16264c c16264c, C16273l.b bVar) {
        this.f60837f = c16273l;
        this.f60832a = context;
        this.f60833b = c16265d;
        this.f60834c = meishuSplashRootView;
        this.f60835d = c16264c;
        this.f60836e = bVar;
    }

    @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public boolean clickAppDownloadInfo(String str) {
        if (this.f60836e == null) {
            return false;
        }
        try {
            return !((C16516g) ((C16200g0) r2).f60524a).f61478e;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public String getDeviceInfo() {
        int iM71931b;
        Context context = this.f60832a;
        int iM72135b = context == null ? 12 : (int) (C16266e.m72135b(context) / context.getResources().getDisplayMetrics().density);
        int iM72134a = this.f60833b.getSkipBtnLocation() == 2 ? C16266e.m72134a(this.f60834c) + 5 + iM72135b : iM72135b;
        Context context2 = this.f60832a;
        GetDeviceInfoResBean.AdConfig adConfigMakeAdConfig = GetDeviceInfoResBean.makeAdConfig(iM72134a, iM72135b, context2 != null ? (int) (C16266e.m72133a(context2) / context2.getResources().getDisplayMetrics().density) : 12);
        try {
            iM71931b = (int) C16099m.m71931b(this.f60832a, C16135y0.m72030m(r1));
        } catch (Exception unused) {
            iM71931b = 0;
        }
        AdType adType = AdType.SPLASH;
        adType.value();
        C16084h.m71895a();
        int iM71894a = C16084h.m71894a(this.f60835d.f60813b.getAct_type(), adType.value());
        return C16126v.f60327a.toJson(GetDeviceInfoResBean.make(iM71931b, C16084h.m71898d(iM71894a), C16084h.m71899e(iM71894a), adConfigMakeAdConfig));
    }

    @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void onWebClicked(ClickTempParam clickTempParam) {
        try {
            TouchPositionListener.TouchPosition touchPosition = this.f60835d.getTouchData().getTouchPosition();
            if (touchPosition == null) {
                touchPosition = new TouchPositionListener.TouchPosition();
                this.f60835d.getTouchData().setTouchPosition(touchPosition);
            }
            touchPosition.setDownTime(new Timestamp(clickTempParam.getMsec()));
            touchPosition.setDownX((int) C16099m.m71929a(this.f60832a, clickTempParam.getDown_x()));
            touchPosition.setDownY((int) C16099m.m71929a(this.f60832a, clickTempParam.getDown_y()));
            touchPosition.setUpTime(new Timestamp(clickTempParam.getUp_msec()));
            touchPosition.setUpX((int) C16099m.m71929a(this.f60832a, clickTempParam.getUp_x()));
            touchPosition.setUpY((int) C16099m.m71929a(this.f60832a, clickTempParam.getUp_y()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        C16273l.b bVar = this.f60836e;
        if (bVar != null) {
            int act_type = clickTempParam.getAct_type();
            C16200g0 c16200g0 = (C16200g0) bVar;
            try {
                if (((C16516g) c16200g0.f60524a).f61478e) {
                    if (c16200g0.f60525b.getInteractionListener() != null && c16200g0.f60525b.f60813b.getCbc() == 0) {
                        c16200g0.f60525b.getInteractionListener().onAdClicked();
                    }
                    InterfaceC16262a interfaceC16262a = c16200g0.f60524a;
                    if (interfaceC16262a != null) {
                        ((C16516g) interfaceC16262a).f61481h = true;
                    }
                    c16200g0.f60525b.f60813b.setClkActType(act_type);
                    C16078f.m71862a((InterfaceC16465c) c16200g0.f60525b, true);
                    C16276v c16276v = c16200g0.f60526c;
                    MeishuSplashRootView meishuSplashRootView = c16276v.f60883q;
                    C16276v.m72147a(c16276v, meishuSplashRootView != null ? (SplashSkipView) meishuSplashRootView.findViewById(C15841R.id.ms_skipView) : null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void onWebReady(boolean z) {
        C16155b c16155b;
        LogUtil.dev("l", "onWebReady:" + z);
        C16183s c16183s = this.f60837f.f60844b;
        if (c16183s != null && (c16155b = c16183s.f60455d) != null && c16155b.f60402f == 3) {
            LogUtil.dev("l", "onWebReady timeOut return");
            this.f60837f.m72140a();
        } else {
            if (!z) {
                this.f60837f.m72140a();
                return;
            }
            C16273l c16273l = this.f60837f;
            C16264c c16264c = this.f60835d;
            c16273l.getClass();
            SdkHandler.runOnMainThread(new C16270i(c16273l, c16264c));
        }
    }
}
