package com.meishu.sdk.core.webview;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16068b1;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.webview.jsbridge.C16164a;
import com.meishu.sdk.core.webview.jsbridge.C16165b;
import com.meishu.sdk.core.webview.jsbridge.bean.CheckAppInstallParam;
import com.meishu.sdk.core.webview.jsbridge.bean.ClickAppDownloadInfoParam;
import com.meishu.sdk.core.webview.jsbridge.bean.ClickTempParam;
import com.meishu.sdk.core.webview.jsbridge.bean.EventUrlReportParam;
import com.meishu.sdk.core.webview.jsbridge.bean.GetH5AdInfoResBean;
import com.meishu.sdk.core.webview.jsbridge.bean.H5NotifyErrorParam;
import com.meishu.sdk.core.webview.jsbridge.bean.InvokeDeepLinkParam;
import com.meishu.sdk.core.webview.jsbridge.bean.OpenWebViewPageParam;
import com.meishu.sdk.core.webview.jsbridge.bean.SetShakeOrTurnStateParam;
import com.meishu.sdk.core.webview.jsbridge.bean.SetSoundsOpenParam;
import com.meishu.sdk.core.webview.jsbridge.bean.SetVideoPlayStateParam;
import com.meishu.sdk.core.webview.jsbridge.bean.UUIDParam;
import com.meishu.sdk.core.webview.jsbridge.util.C16167a;
import com.meishu.sdk.core.webview.listener.InterfaceC16172c;
import com.meishu.sdk.core.webview.listener.InterfaceC16173d;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.a */
/* JADX INFO: compiled from: ADMateJSBridge.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16154a {

    /* JADX INFO: renamed from: a */
    public BaseAdSlot f60384a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16465c f60385b;

    /* JADX INFO: renamed from: c */
    public final C16160g f60386c;

    /* JADX INFO: renamed from: d */
    public boolean f60387d;

    /* JADX INFO: renamed from: e */
    public final AbstractC16168k f60388e;

    /* JADX INFO: renamed from: f */
    public InterfaceC16172c f60389f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16173d f60390g;

    /* JADX INFO: renamed from: h */
    public SoftReference<WebView> f60391h;

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.a$a */
    /* JADX INFO: compiled from: ADMateJSBridge.java */
    public class a extends AbstractC16168k {
        public a() {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.a$b */
    /* JADX INFO: compiled from: ADMateJSBridge.java */
    public class b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InvokeDeepLinkParam f60393a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f60394b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f60395c;

        public b(InvokeDeepLinkParam invokeDeepLinkParam, int i, String str) {
            this.f60393a = invokeDeepLinkParam;
            this.f60394b = i;
            this.f60395c = str;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            SoftReference<WebView> softReference;
            C16154a c16154a = C16154a.this;
            c16154a.getClass();
            try {
                softReference = c16154a.f60391h;
            } catch (Exception unused) {
            }
            WebView webView = softReference != null ? softReference.get() : null;
            C16167a.m72054a(webView, this.f60393a.getCallbackFunc(), "{\"code\":" + this.f60394b + ",\"msg\":\"" + this.f60395c + "\"}");
        }
    }

    public C16154a(InterfaceC16465c interfaceC16465c, WebView webView, C16160g c16160g, boolean z) {
        this.f60385b = interfaceC16465c;
        this.f60386c = c16160g;
        this.f60387d = z;
        AdSlot adSlotMo72070a = interfaceC16465c != null ? interfaceC16465c.mo72070a() : null;
        if (adSlotMo72070a instanceof BaseAdSlot) {
            BaseAdSlot baseAdSlot = (BaseAdSlot) adSlotMo72070a;
            this.f60384a = baseAdSlot;
            baseAdSlot.getReq_id();
        }
        this.f60391h = new SoftReference<>(webView);
        this.f60388e = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72036a(InvokeDeepLinkParam invokeDeepLinkParam, int i, String str) {
        if (TextUtils.isEmpty(invokeDeepLinkParam.getCallbackFunc())) {
            return;
        }
        SdkHandler.runOnMainThread(new b(invokeDeepLinkParam, i, str));
    }

    @JavascriptInterface
    public String checkAppInstall(String str) {
        CheckAppInstallParam checkAppInstallParam = (CheckAppInstallParam) m72037a(str, CheckAppInstallParam.class);
        if (checkAppInstallParam != null) {
            checkAppInstallParam.getUuid();
            if (m72039a()) {
                return "{\"install_status\":" + (!TextUtils.isEmpty(checkAppInstallParam.getDeep_link()) ? C16078f.m71869a(checkAppInstallParam.getDeep_link()) : false) + C3781i.f5608d;
            }
        }
        LogUtil.dev("ADMateJSBridge", "checkAppInstall, The request is invalid");
        return "";
    }

    @JavascriptInterface
    public void clickAppDownloadInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ClickAppDownloadInfoParam clickAppDownloadInfoParam = (ClickAppDownloadInfoParam) m72037a(str, ClickAppDownloadInfoParam.class);
        if (clickAppDownloadInfoParam != null) {
            clickAppDownloadInfoParam.getUuid();
            if (m72039a()) {
                try {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        if (interfaceC16173d.clickAppDownloadInfo(clickAppDownloadInfoParam.getType())) {
                            return;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                DownloadView.openByType(this.f60385b, clickAppDownloadInfoParam.getType());
                return;
            }
        }
        LogUtil.dev("ADMateJSBridge", "clickAppDownloadInfo, The request is invalid");
    }

    @JavascriptInterface
    public void clickTemp(String str) {
        m72038a(str, true);
    }

    @JavascriptInterface
    public void closePage(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                try {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        interfaceC16173d.onClosePage();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "closePage, The request is invalid");
    }

    @JavascriptInterface
    public void dismissAd(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                try {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        interfaceC16173d.dismissAd();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "dismissAd, The request is invalid");
    }

    @JavascriptInterface
    public void eventUrlReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EventUrlReportParam eventUrlReportParam = (EventUrlReportParam) m72037a(str, EventUrlReportParam.class);
        if (eventUrlReportParam != null) {
            eventUrlReportParam.getUuid();
            if (m72039a()) {
                try {
                    C16110p1.m71948a(this.f60384a.getEventUrl(), eventUrlReportParam.getEvent_id(), eventUrlReportParam.getError_code(), eventUrlReportParam.getError_mesg());
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "eventUrlReport, The request is invalid");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getActivityState(String str) {
        if (!TextUtils.isEmpty(str)) {
            UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
            if (uUIDParam != null) {
                uUIDParam.getUuid();
                if (m72039a()) {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        String str2 = "{\"state\":" + interfaceC16173d.getActivityState() + C3781i.f5608d;
                        LogUtil.dev("ADMateJSBridge", "getActivityState callback." + str2);
                        return str2;
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "getActivityState, The request is invalid");
                }
            }
        }
        return "";
    }

    @JavascriptInterface
    public String getAdInfo(String str) {
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                String json = C16126v.f60327a.toJson(GetH5AdInfoResBean.make(this.f60384a, C16135y0.m72008b(AdSdk.getContext()), this.f60387d));
                LogUtil.dev("ADMateJSBridge", "getAdInfo, callback:" + json);
                return json;
            }
        }
        LogUtil.dev("ADMateJSBridge", "getAdInfo, The request is invalid");
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getDeviceInfo(String str) {
        if (!TextUtils.isEmpty(str)) {
            UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
            if (uUIDParam != null) {
                uUIDParam.getUuid();
                if (m72039a()) {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        String deviceInfo = interfaceC16173d.getDeviceInfo();
                        LogUtil.dev("ADMateJSBridge", "getDeviceInfo callback." + deviceInfo);
                        return deviceInfo;
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "getDeviceInfo, The request is invalid");
                }
            }
        }
        return "";
    }

    @JavascriptInterface
    public String getJSApiVersion(String str) {
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                return "{\"version\":2051300}";
            }
        }
        LogUtil.dev("ADMateJSBridge", "getJSApiVersion, The request is invalid");
        return "";
    }

    @JavascriptInterface
    public void h5NotifyError(String str) {
        try {
            H5NotifyErrorParam h5NotifyErrorParam = (H5NotifyErrorParam) m72037a(str, H5NotifyErrorParam.class);
            if (h5NotifyErrorParam != null) {
                h5NotifyErrorParam.getUuid();
                if (m72039a()) {
                    try {
                        C16068b1.m71836a(this.f60384a, 15, h5NotifyErrorParam.getCode(), h5NotifyErrorParam.getMessage());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        this.f60388e.m72055a(false);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
            }
            LogUtil.dev("ADMateJSBridge", "h5NotifyError, The request is invalid");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @JavascriptInterface
    public void h5Readied(String str) {
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                try {
                    this.f60388e.m72055a(true);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "h5Readied, The request is invalid");
    }

    @JavascriptInterface
    public void invokeDeepLink(String str) {
        final InvokeDeepLinkParam invokeDeepLinkParam = (InvokeDeepLinkParam) m72037a(str, InvokeDeepLinkParam.class);
        if (invokeDeepLinkParam != null) {
            invokeDeepLinkParam.getUuid();
            if (m72039a()) {
                new C16164a(this.f60385b).m72052a(invokeDeepLinkParam, new C16164a.a() { // from class: com.meishu.sdk.core.webview.a$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.webview.jsbridge.C16164a.a
                    /* JADX INFO: renamed from: a */
                    public final void mo72040a(int i, String str2) {
                        this.f$0.m72036a(invokeDeepLinkParam, i, str2);
                    }
                });
                return;
            }
        }
        LogUtil.dev("ADMateJSBridge", "invokeDeepLink, The request is invalid");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String isAppBackground(String str) {
        if (!TextUtils.isEmpty(str)) {
            UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
            if (uUIDParam != null) {
                uUIDParam.getUuid();
                if (m72039a()) {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        return "{\"is_background\":" + (interfaceC16173d.isAppBackground() ? 1 : 0) + C3781i.f5608d;
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "isAppBackground, The request is invalid");
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String isSoundsOpen(String str) {
        if (!TextUtils.isEmpty(str)) {
            UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
            if (uUIDParam != null) {
                uUIDParam.getUuid();
                if (m72039a()) {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        boolean zIsSoundsOpen = interfaceC16173d.isSoundsOpen();
                        LogUtil.dev("ADMateJSBridge", "isSoundsOpen isOpen:" + (zIsSoundsOpen ? 1 : 0));
                        return "{\"isOpen\":" + (zIsSoundsOpen ? 1 : 0) + C3781i.f5608d;
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "isSoundsOpen, The request is invalid");
                }
            }
        }
        return "";
    }

    @JavascriptInterface
    public void notifyRewarded(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UUIDParam uUIDParam = (UUIDParam) m72037a(str, UUIDParam.class);
        if (uUIDParam != null) {
            uUIDParam.getUuid();
            if (m72039a()) {
                try {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        interfaceC16173d.notifyRewarded();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "notifyRewarded, The request is invalid");
    }

    @JavascriptInterface
    @Deprecated
    public void onQuickRewardClick(String str) {
        m72038a(str, false);
    }

    @JavascriptInterface
    public String openWebViewPage(String str) {
        String strM72053a;
        OpenWebViewPageParam openWebViewPageParam = (OpenWebViewPageParam) m72037a(str, OpenWebViewPageParam.class);
        String string = "";
        if (openWebViewPageParam != null) {
            openWebViewPageParam.getUuid();
            if (m72039a()) {
                InterfaceC16465c interfaceC16465c = this.f60385b;
                C16165b c16165b = new C16165b(interfaceC16465c);
                try {
                    if (c16165b.f60424a == null) {
                        strM72053a = C16165b.m72053a(false, "初始化错误");
                    } else if (TextUtils.isEmpty(openWebViewPageParam.getUrl())) {
                        strM72053a = C16165b.m72053a(false, "url 为空");
                    } else {
                        c16165b.f60424a.setdUrl(new String[]{openWebViewPageParam.getUrl()});
                        C16078f.m71874b(interfaceC16465c, AdSdk.getContext(), c16165b.f60424a, openWebViewPageParam.getOpen_type() == 1);
                        strM72053a = C16165b.m72053a(true, "");
                    }
                    return strM72053a;
                } catch (Exception e) {
                    e.printStackTrace();
                    StringBuilder sb = new StringBuilder();
                    sb.append("未知错误:");
                    try {
                        string = e.toString();
                    } catch (Exception unused) {
                    }
                    sb.append(string);
                    return C16165b.m72053a(false, sb.toString());
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "openWebViewPage, The request is invalid");
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String setShakeOrTurnState(String str) {
        if (!TextUtils.isEmpty(str)) {
            SetShakeOrTurnStateParam setShakeOrTurnStateParam = (SetShakeOrTurnStateParam) m72037a(str, SetShakeOrTurnStateParam.class);
            if (setShakeOrTurnStateParam != null) {
                setShakeOrTurnStateParam.getUuid();
                if (m72039a()) {
                    try {
                        InterfaceC16173d interfaceC16173d = this.f60390g;
                        if (interfaceC16173d != null) {
                            return "{\"isOpen\":" + (interfaceC16173d.setShakeOrTurnState(setShakeOrTurnStateParam.getIsOpen()) ? 1 : 0) + C3781i.f5608d;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "setShakeOrTurnState, The request is invalid");
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String setSoundsOpen(String str) {
        if (!TextUtils.isEmpty(str)) {
            SetSoundsOpenParam setSoundsOpenParam = (SetSoundsOpenParam) m72037a(str, SetSoundsOpenParam.class);
            if (setSoundsOpenParam != null) {
                setSoundsOpenParam.getUuid();
                if (m72039a()) {
                    try {
                        InterfaceC16173d interfaceC16173d = this.f60390g;
                        if (interfaceC16173d != null) {
                            interfaceC16173d.setSoundsOpen(setSoundsOpenParam.getIsOpen());
                            return "{\"isOpen\":" + (setSoundsOpenParam.getIsOpen() ? 1 : 0) + C3781i.f5608d;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "setSoundsOpen, The request is invalid");
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String setVideoPlayState(String str) {
        if (!TextUtils.isEmpty(str)) {
            SetVideoPlayStateParam setVideoPlayStateParam = (SetVideoPlayStateParam) m72037a(str, SetVideoPlayStateParam.class);
            if (setVideoPlayStateParam != null) {
                setVideoPlayStateParam.getUuid();
                if (m72039a()) {
                    try {
                        InterfaceC16173d interfaceC16173d = this.f60390g;
                        if (interfaceC16173d != null) {
                            interfaceC16173d.setVideoPlayState(setVideoPlayStateParam.getIsPlay());
                            return "{\"isPlay\":" + (setVideoPlayStateParam.getIsPlay() ? 1 : 0) + C3781i.f5608d;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    LogUtil.dev("ADMateJSBridge", "setVideoPlayState, The request is invalid");
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public void m72038a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ClickTempParam clickTempParam = (ClickTempParam) m72037a(str, ClickTempParam.class);
        if (clickTempParam != null) {
            clickTempParam.getUuid();
            if (m72039a()) {
                if (z && clickTempParam.getAct_type() <= 0) {
                    LogUtil.dev("ADMateJSBridge", "clickTemp, The act_type is invalid");
                    return;
                }
                try {
                    InterfaceC16173d interfaceC16173d = this.f60390g;
                    if (interfaceC16173d != null) {
                        interfaceC16173d.onWebClicked(clickTempParam);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        LogUtil.dev("ADMateJSBridge", "clickTemp, The request is invalid");
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m72037a(String str, Class<T> cls) {
        try {
            return (T) C16126v.f60327a.fromJson(str, (Class) cls);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72039a() {
        try {
            return C16179o.m72063a(this.f60386c.f60417d);
        } catch (Exception unused) {
            return false;
        }
    }
}
