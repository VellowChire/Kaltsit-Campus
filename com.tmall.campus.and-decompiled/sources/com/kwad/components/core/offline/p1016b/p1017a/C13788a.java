package com.kwad.components.core.offline.p1016b.p1017a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.anythink.core.basead.p104a.C4468e;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.innerEc.C13636e;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.followuser.C13641d;
import com.kwad.components.core.innerEc.live.video.reconnect.C13729c;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.p1037t.C13972o;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.C13870f;
import com.kwad.components.core.page.PayResultActivityProxy;
import com.kwad.components.core.page.WebPageActivityProxy;
import com.kwad.components.core.page.widget.p1029a.C13889d;
import com.kwad.components.core.page.widget.p1030b.DialogFragmentC13896a;
import com.kwad.components.offline.api.core.adInnerEc.Callback;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect;
import com.kwad.components.offline.api.core.adInnerEc.pay.IHostPayResultListener;
import com.kwad.components.offline.api.core.downloader.ResourceDownloader;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15575ba;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15618f;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.wrapper.C15668m;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13788a implements IAdInnerEcHostProvider {
    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean bridgeEnable(String str, String str2) {
        return true;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void convert(String str) {
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final Intent createIntentWithAnyUri(Context context, Uri uri, boolean z, boolean z2) {
        return null;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final int getCloudIdTag() {
        return 0;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final int getDeviceIdTag() {
        return 0;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final int getIntConfig(String str) {
        return 0;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final int getOperatorType() {
        return 0;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isAgreePrivacy() {
        return true;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isDebugMode() {
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isOpenTeenageMode() {
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isTestMode() {
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void onDestroy() {
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final Application getApp() {
        Context context = ServiceProvider.getContext();
        C14994c.m68256w("AdInnerEcHostProviderImpl", "getApp: " + context);
        if (context != null) {
            return (Application) context.getApplicationContext();
        }
        return null;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getKPN() {
        return "KUAISHOU_OPEN_AD";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getKPF() {
        return "ANDROID_PHONE_H5";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getIcaver() {
        return "caver";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getAppVersion() {
        return C15626n.m71399cZ(ServiceProvider.getContext());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getClientKey() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getDeviceId() {
        return C15580bf.getDeviceId();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getOAID() {
        return C15580bf.getOaid();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getAndroidId() {
        return C15580bf.m71104dP(ServiceProvider.getContext());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getMac() {
        return C15580bf.m71105dQ(ServiceProvider.getContext());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getEGid() {
        return C15554ai.getEGid();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void handleCaughtException(Throwable th) {
        ServiceProvider.reportSdkCaughtException(th);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final Activity getActivityFromContext(Context context) {
        C14994c.m68247d("AdInnerEcHostProviderImpl", "getActivityFromContext call context: " + context);
        Activity activityM64011aD = m64011aD(context);
        if (activityM64011aD != null) {
            C14994c.m68247d("AdInnerEcHostProviderImpl", "getActivityFromContext call find:" + activityM64011aD);
            return activityM64011aD;
        }
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        C14994c.m68247d("AdInnerEcHostProviderImpl", "getActivityFromContext call get current: " + currentActivity);
        return currentActivity;
    }

    @Nullable
    /* JADX INFO: renamed from: aD */
    private static Activity m64011aD(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final Activity getCurrentactivity() {
        C14962b.m68046LW();
        return C14962b.getCurrentActivity();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void showToast(String str) {
        C15550ae.m70829c(ServiceProvider.getContext(), str, 0);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getIMEI() {
        return C15580bf.m71103dO(ServiceProvider.getContext());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean handleWebUrlJump(Activity activity, String str, Map<String, Object> map) {
        C14994c.m68256w("AdInnerEcHostProviderImpl", "handleWebUrlJump: " + str);
        return m64012h(activity, str);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean getBooleanConfig(String str, boolean z) {
        return C14969e.m68218f(str, z);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getStringConfig(String str, String str2) {
        return C14969e.m68203R(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getMccc() {
        return C15562aq.m70996h(ServiceProvider.getContext(), C15579be.useNetworkStateDisable());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getPassportServiceSecurity() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getPassportPassToken() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isLogined() {
        return C13636e.m63439rf().m63445rg();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean useNetworkStateDisable() {
        return C15579be.useNetworkStateDisable();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void asyncExecute(Runnable runnable) {
        C15621i.execute(runnable);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void startMerchantPay(Activity activity, boolean z, String str, String str2, final IHostPayResultListener iHostPayResultListener) {
        C14994c.m68247d("AdInnerEcHostProviderImpl", "startMerchantPay call resultCode outOrderNo: " + str2);
        C13753a.m63904a(C13606a.f58673QI, C13804q.m64030n(str2, str));
        C13637f.m63452a(activity, str, str2, new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: com.kwad.components.core.offline.b.a.a.1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                C14994c.m68247d("AdInnerEcHostProviderImpl", "startMerchantPay onReceiveResult resultCode: " + i);
                C13804q c13804qM64029a = C13804q.m64029a(bundle);
                C14994c.m68247d("AdInnerEcHostProviderImpl", "startMerchantPay onReceiveResult payResultData: " + c13804qM64029a);
                if (1 == i) {
                    IHostPayResultListener iHostPayResultListener2 = iHostPayResultListener;
                    if (iHostPayResultListener2 != null) {
                        iHostPayResultListener2.onPaySuccess();
                    }
                    C13753a.m63914b(C13606a.f58673QI, c13804qM64029a);
                    return;
                }
                if (3 == i) {
                    IHostPayResultListener iHostPayResultListener3 = iHostPayResultListener;
                    if (iHostPayResultListener3 != null) {
                        iHostPayResultListener3.onPayCancel();
                    }
                    C13753a.m63915c(C13606a.f58673QI, c13804qM64029a);
                    return;
                }
                if (i == 0) {
                    IHostPayResultListener iHostPayResultListener4 = iHostPayResultListener;
                    if (iHostPayResultListener4 != null) {
                        iHostPayResultListener4.onPayUnknown();
                    }
                    C13753a.m63902a(C13606a.f58674QJ, c13804qM64029a);
                    return;
                }
                IHostPayResultListener iHostPayResultListener5 = iHostPayResultListener;
                if (iHostPayResultListener5 != null) {
                    iHostPayResultListener5.onPayFailure(String.valueOf(i));
                }
                C13753a.m63902a(C13606a.f58674QJ, c13804qM64029a);
            }
        });
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getODeviceId() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getRDeviceId() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isAppOnForeground() {
        C14962b.m68046LW();
        return C14962b.isAppOnForeground();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getLaneId() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getUserId() {
        return getKwaiUserId();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getKwaiServiceId() {
        String sid = C13636e.m63439rf().getSid();
        C14994c.m68256w("AdInnerEcHostProviderImpl", "getKwaiServiceId: " + sid);
        return sid;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getKwaiUserId() {
        long userId = C13636e.m63439rf().getUserId();
        C14994c.m68256w("AdInnerEcHostProviderImpl", "getKwaiUserId: " + userId);
        return String.valueOf(userId);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getKwaiServiceToken() {
        String serviceToken = C13636e.m63439rf().getServiceToken();
        C14994c.m68256w("AdInnerEcHostProviderImpl", "getKwaiServiceToken: " + serviceToken);
        return serviceToken;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getSocNameV2() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getThermalStatus() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getBoardPlatform() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getAppChannel() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getMerchantVersion() {
        if (C14969e.m68168KT()) {
            return "1.1.0";
        }
        return "1.0.0";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getDeviceName() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getAppOriginChannel() {
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void reportException(Throwable th) {
        String message;
        if (th == null) {
            message = "";
        } else {
            message = th.getMessage();
        }
        C14994c.m68249e("AdInnerEcHostProviderImpl", "reportException: " + message);
        C14994c.printStackTraceOnly(th);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void onCreateCookieMap(Map<String, String> map) {
        if (map != null) {
            try {
                if (C13568a.f58461pe.booleanValue()) {
                    C14513d.m67002f(DevelopMangerComponents.class);
                }
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void setPageTitle(WebView webView, String str) {
        try {
            C13870f.m64310a(webView, C13572b.m62987c(new JSONObject(str)));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void putComponentProxy(Class<?> cls, Class<?> cls2) {
        C15534c.putComponentProxy(cls, cls2);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getNetworkType() {
        return C15562aq.m70992dA(ServiceProvider.getContext());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final void followUser(String str, Callback callback) {
        C13641d.m63473a(str, callback);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean getLocationPermission(String str) {
        return C13972o.m64727aP(getApp());
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isPrtEnv() {
        if (!C13568a.f58461pe.booleanValue()) {
            return false;
        }
        try {
            C14513d.m67002f(DevelopMangerComponents.class);
            return false;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final ResourceDownloader createResourceDownloader() {
        return new C13807t();
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final boolean isInMainProcess(Context context) {
        return C15575ba.isInMainProcess(context);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final String getLongConnectionTestHost() {
        C14513d.m67002f(DevelopMangerComponents.class);
        C14994c.m68247d("AdInnerEcHostProviderImpl", "getLongConnectionTestHost: ");
        return "";
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider
    public final IPlayerReconnect getPlayerReconnect(String str) {
        return new C13729c(str);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m64012h(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C14994c.m68247d("AdInnerEcHostProviderImpl", "url is empty");
            return false;
        }
        if (URLUtil.isNetworkUrl(str)) {
            m64010a(C15668m.getActivityFromContext(context), str);
            return true;
        }
        if (str.startsWith("kwaimerchant://openhalfweb")) {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter("url");
            if (TextUtils.isEmpty(queryParameter)) {
                C14994c.m68247d("AdInnerEcHostProviderImpl", "h5Url is empty pre");
                return false;
            }
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            for (String str2 : uri.getQueryParameterNames()) {
                if (!str2.equals("url")) {
                    builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            String string = builderBuildUpon.build().toString();
            if (TextUtils.isEmpty(string)) {
                C14994c.m68247d("AdInnerEcHostProviderImpl", "h5Url is empty fin");
                return false;
            }
            Activity activityFromContext = C15668m.getActivityFromContext(context);
            final C13889d c13889d = new C13889d();
            DialogFragmentC13896a dialogFragmentC13896aM64467be = DialogFragmentC13896a.m64467be(string);
            dialogFragmentC13896aM64467be.setExternalExitListener(new ExternalExitListener() { // from class: com.kwad.components.core.offline.b.a.a.2
                @Override // com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener
                public final boolean exitWebView() {
                    c13889d.dismiss();
                    return true;
                }
            });
            C13753a.m63903a(C13606a.f58673QI);
            c13889d.m64438a(string, activityFromContext, dialogFragmentC13896aM64467be);
            return true;
        }
        if (str.startsWith(C4468e.f10428e)) {
            return C15618f.m71337c(null, context, str, "");
        }
        if (!str.startsWith("ksnebula://") && !str.startsWith("kwai://")) {
            return C15005b.m68358I(context, str) == 1;
        }
        if (C15566au.m71039dG(context)) {
            return m64013i(context, str.replace("ksnebula://", "kwai://"));
        }
        if (C15566au.m71040dH(context)) {
            return m64013i(context, str.replace("kwai://", "ksnebula://"));
        }
        C15618f.m71337c(null, context, C14969e.m68165KQ(), "com.smile.gifmaker");
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m64010a(Activity activity, String str) {
        C14994c.m68247d("AdInnerEcHostProviderImpl", "openKwaiWebPage call: activity: , url: " + str);
        if (str.contains("kwaishop-c-pay-result")) {
            PayResultActivityProxy.launch(activity, new AdWebViewActivityProxy.C13832a.a().m64180aZ(str).m64182bv(2).m64184ua());
        } else {
            WebPageActivityProxy.launch(activity, new AdWebViewActivityProxy.C13832a.a().m64180aZ(str).m64182bv(2).m64184ua());
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m64013i(Context context, String str) {
        return C15005b.m68358I(context, str) == 1;
    }
}
