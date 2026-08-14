package com.p1265qm.advlib.trdparty.identifier.p1268pb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import com.p1265qm.advlib.trdparty.identifier.utils.C17356b;
import com.p1265qm.advlib.trdparty.identifier.utils.C17368n;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.NativeUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class InnoMain {
    public static final String INNO_KEY_ACCOUNT = "account";
    public static final String INNO_KEY_CID = "cid";
    public static final String INNO_KEY_CONTROLLER = "controller";
    public static final String INNO_KEY_OAID = "oaid";
    public static final String INNO_KEY_PRODUCT = "product";

    /* JADX INFO: renamed from: ct */
    public static long f64454ct = System.currentTimeMillis();
    public static IsnewCallback isnewcallback;
    private static Js2native js2native;
    public static SubChannelPaste staticSubChannelPaste;
    public static SubChannelReturn statisSsubChannelReturn;
    public static SubChannelPaste subChannelPaste;
    public static SubChannelReturn subChannelReturn;

    public interface CallBack {
        void getOpenid(String str, int i, String str2);
    }

    public interface IsnewCallback {
        void getisnew(int i);
    }

    public interface SubChannelPaste {
        String getPaste(String str);
    }

    public interface SubChannelReturn {
        void getResult(String str);
    }

    public static void changeValueMap(Map<String, Object> map) {
        C17346c.m75759a(map);
    }

    public static String checkInfo(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String strM75835a = C17351b.m75835a(context);
            if (C17371a.m76059b(strM75835a)) {
                return strM75835a;
            }
            if (C17346c.f64364b) {
                C17351b.m75840a(C17346c.m75779m(), "checkinfo");
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return "";
    }

    public static void cleanJSReturn() {
        subChannelReturn = null;
    }

    @Deprecated
    public static String getDeviceAc() {
        return "";
    }

    public static String getInnoAid(Context context) {
        return C17346c.m75750a(context);
    }

    public static List<PackageInfo> getInnoApps(Context context) {
        return C17346c.m75761b(context);
    }

    public static String getInnoImei(Context context) {
        return C17346c.m75766c(context);
    }

    public static String getInnoImsi(Context context) {
        return C17346c.m75767d(context);
    }

    public static String getInnoMac(Context context) {
        return C17346c.m75769e(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InnoValue getInnoValue(Context context) {
        String str;
        String strM75917v;
        String strM75771f = "";
        if (context == null) {
            strM75917v = "";
        } else {
            try {
                if (C17346c.m75777k() == null) {
                    C17346c.f64363a = context;
                }
                String strM75835a = C17351b.m75835a(context);
                try {
                    if (C17371a.m76059b(strM75835a)) {
                        return new InnoValue(strM75835a, "");
                    }
                    strM75917v = AppInfomation.m75917v(context);
                    if (!C17371a.m76059b(strM75917v)) {
                        strM75917v = AppInfomation.m75911s(context);
                        if (!C17371a.m76059b(strM75917v)) {
                        }
                    }
                } catch (Throwable th) {
                    str = strM75835a;
                    th = th;
                    C17373a.m76069a(th);
                    strM75917v = str;
                }
            } catch (Throwable th2) {
                th = th2;
                str = "";
            }
        }
        try {
            strM75771f = C17346c.m75771f(context);
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
        }
        return new InnoValue(strM75917v, strM75771f);
    }

    public static int getIsnew(IsnewCallback isnewCallback) {
        isnewcallback = isnewCallback;
        return C17351b.f64404m;
    }

    public static Js2native getJs2native() {
        try {
            if (js2native == null) {
                js2native = new Js2native();
            }
            return js2native;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    @Deprecated
    public static String getLocalid(Context context) {
        if (context == null) {
            return "-2";
        }
        try {
            if (C17346c.m75777k() == null) {
                C17346c.f64363a = context;
            }
            return AppInfomation.m75917v(context);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    @Deprecated
    public static String getOaid(Context context) {
        return "";
    }

    public static Option getOption() {
        return C17346c.m75782p();
    }

    public static Map<String, Object> getValueMap() {
        return C17346c.m75786t();
    }

    public static String getVersion() {
        return BaseDevice.mycv;
    }

    @Deprecated
    public static String getluid(Context context) {
        if (context == null) {
            return "-2";
        }
        try {
            String strM76038a = C17369o.m76038a(context, "ACluid", "");
            if (!TextUtils.isEmpty(strM76038a) && strM76038a.length() >= 10) {
                return strM76038a;
            }
            String strM75928a = NativeUtils.m75928a(context);
            C17369o.m76044c(context, "ACluid", strM75928a);
            return strM75928a;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    public static void initParams(Map<String, Object> map) {
        C17346c.m75764b(map);
    }

    @Deprecated
    public static String loadInfo(Context context) {
        if (context == null) {
            return "-2";
        }
        try {
            if (C17346c.m75777k() == null) {
                C17346c.f64363a = context;
            }
            String strCheckInfo = checkInfo(context);
            if (C17371a.m76059b(strCheckInfo)) {
                return strCheckInfo;
            }
            String strM75917v = AppInfomation.m75917v(context);
            return C17371a.m76059b(strM75917v) ? strM75917v : AppInfomation.m75911s(context);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    @Deprecated
    public static String loadTuid(Context context) {
        if (context == null) {
            return "-2";
        }
        try {
            if (C17346c.m75777k() == null) {
                C17346c.f64363a = context;
            }
            String strM75855d = C17351b.m75855d();
            if (!C17371a.m76059b(strM75855d)) {
                strM75855d = AppInfomation.m75917v(context);
            }
            if (!C17371a.m76059b(strM75855d)) {
                strM75855d = AppInfomation.m75911s(context);
            }
            return !C17371a.m76059b(strM75855d) ? "error" : C17368n.m76035c(strM75855d);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    public static void reportJSSubChannelInfo() {
        C17346c.m75763b((String) null);
    }

    public static void setExperimentOn(boolean z) {
        C17346c.m75760a(z);
    }

    public static void setJSPasteBoardCallback(SubChannelPaste subChannelPaste2) {
        subChannelPaste = subChannelPaste2;
        staticSubChannelPaste = subChannelPaste2;
    }

    public static void setJSReturnCallback(SubChannelReturn subChannelReturn2) {
        subChannelReturn = subChannelReturn2;
        statisSsubChannelReturn = subChannelReturn2;
    }

    public static void setValueMap(String str, Object obj) {
        C17346c.m75758a(str, obj);
    }

    @Deprecated
    public static void start() {
        C17346c.m75789w();
    }

    public static void startInno(Context context, String str, CallBack callBack) {
        startInno(context, str, null, callBack);
    }

    @JavascriptInterface
    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public static void startJsSdk(WebView webView) {
        try {
            if (js2native == null) {
                js2native = new Js2native();
            }
            webView.getSettings().setAllowFileAccessFromFileURLs(false);
            webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
            webView.getSettings().setSavePassword(false);
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.getSettings().setJavaScriptEnabled(false);
            webView.addJavascriptInterface(js2native, "js2native");
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    @Deprecated
    public static void stop() {
        C17346c.m75790x();
    }

    @Deprecated
    public static void upTouch() {
        C17346c.m75791y();
    }

    @Deprecated
    public static String getRid(String str) {
        try {
            return "A" + C17356b.m75945a().m75956b(str);
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    public static void reportJSSubChannelInfo(String str) {
        C17346c.m75763b(str);
    }

    public static void startInno(Context context, String str, Option option) {
        C17346c.m75753a(context, str, option, null, null);
    }

    public static void startInno(Context context, String str, Option option, CallBack callBack) {
        C17346c.m75753a(context, str, option, callBack, null);
    }

    public static void startInno(Context context, String str, Option option, CallBack callBack, InnoCustomController innoCustomController) {
        C17346c.m75753a(context, str, option, callBack, innoCustomController);
    }

    public static void startInno(Context context, String str, String str2, String str3, String str4, Option option, CallBack callBack) {
        C17346c.m75754a(context, str, str2, str3, str4, option, callBack, null);
    }
}
