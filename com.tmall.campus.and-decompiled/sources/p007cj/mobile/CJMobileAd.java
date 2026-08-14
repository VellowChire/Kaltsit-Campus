package p007cj.mobile;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.DisplayMetrics;
import android.widget.Toast;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.listener.CJAppAdListener;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.p010ad.FWSDK;
import p007cj.mobile.p010ad.JTSDK;
import p007cj.mobile.p010ad.WangMSDK;
import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.mobile.utils.SPUtils;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class CJMobileAd {
    public static String appKey = null;
    public static List<PackageInfo> appList = null;
    public static Context context = null;
    public static String errorMsg = null;
    public static CJInitListener initListener = null;
    public static int oaidCode = 1025;
    public static int percent = 10;
    public static String successStr = null;
    public static int time = 240;
    public static Runnable runInitError = new Runnable() { // from class: cj.mobile.CJMobileAd.3
        @Override // java.lang.Runnable
        public void run() {
            if (CJMobileAd.initListener != null) {
                CJMobileAd.initListener.initFailed(CJMobileAd.errorMsg);
            }
        }
    };
    public static Runnable runInitSuccess = new Runnable() { // from class: cj.mobile.CJMobileAd.4
        @Override // java.lang.Runnable
        public void run() {
            Common.initState = 2;
            if (CJMobileAd.initListener != null) {
                CJMobileAd.initListener.initSuccess();
            }
        }
    };
    public static Runnable runInitSort = new Runnable() { // from class: cj.mobile.CJMobileAd.5
        @Override // java.lang.Runnable
        public void run() {
            CJMobileAd.resolveData(CJMobileAd.context, CJMobileAd.appKey, CJMobileAd.successStr);
        }
    };

    public static List<PackageInfo> getAppList() {
        List<PackageInfo> list = appList;
        if (list != null) {
            return list;
        }
        if (!Common.isCanUseAppList) {
            return null;
        }
        try {
            if (appList == null) {
                appList = context.getPackageManager().getInstalledPackages(0);
            }
        } catch (Exception unused) {
        }
        return appList;
    }

    public static void getBaseInfo(final Context context2) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.CJMobileAd.2
            @Override // java.lang.Runnable
            public void run() {
                Common.getTOKEN();
                PhoneUtils.getDeviceId(context2);
                PhoneUtils.getAndroidId(context2);
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                Common.width = displayMetrics.widthPixels;
                Common.height = displayMetrics.heightPixels;
            }
        });
    }

    public static String getCJDeviceId(Context context2) {
        return PhoneUtils.getDeviceId(context2);
    }

    public static int getSdkCode() {
        return Common.versionCode;
    }

    public static String getSdkVersion() {
        return Common.versionName;
    }

    public static void init(final Context context2, final String str, CJInitListener cJInitListener) {
        if (Common.initState == 0) {
            Common.initState = 1;
        }
        Common.ThreadFallsStart();
        Context applicationContext = context2.getApplicationContext();
        context = applicationContext;
        getBaseInfo(applicationContext);
        appKey = str;
        initListener = cJInitListener;
        Utils.hasSimCard(context2);
        Utils.printAdCode(context2);
        if (Common.isOpenShake) {
            Common.shakeAngle = 35;
            Common.shakeVelocity = 15;
            Common.shakeTime = 3000;
        } else {
            Common.shakeAngle = -1;
            Common.shakeVelocity = -1;
            Common.shakeTime = -1;
        }
        LogUtils.logV("id", getCJDeviceId(context));
        if (str != null && !str.equals("")) {
            Common.appKey = str;
        }
        Common.isInit = true;
        if (str.trim().equals("345a20d3863f8911")) {
            Toast.makeText(context2, "请注意正在使用测试的id进行广告调用，请在发版时换成正式id", 0).show();
        }
        String str2 = successStr;
        if (str2 != null && !str2.equals("")) {
            successStr = SPUtils.getString(context2, "init" + str);
            Common.handlerCommon.post(runInitSort);
            return;
        }
        LogUtils.logI("sdk", getSdkVersion());
        LogUtils.logI("init", str);
        if (!SPUtils.getString(context2, "init" + str).equals("")) {
            successStr = SPUtils.getString(context2, "init" + str);
            Common.handlerCommon.post(runInitSort);
        }
        HashMap map = new HashMap();
        map.put("appKey", str);
        HttpUtils.httpTaskInit(context2);
        HttpUtils.httpPost(context2, HttpCommon.Http_init, map, new HttpCallback() { // from class: cj.mobile.CJMobileAd.1
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
                LogUtils.logI("init-error", "code:" + iOException.hashCode() + "-msg:" + iOException.getMessage());
                if (CJMobileAd.successStr == null || CJMobileAd.successStr.equals("")) {
                    if (!SPUtils.getString(context2, "init" + str).equals("")) {
                        String unused = CJMobileAd.successStr = SPUtils.getString(context2, "init" + str);
                        Common.handlerCommon.post(CJMobileAd.runInitSort);
                        return;
                    }
                    String unused2 = CJMobileAd.errorMsg = "初始化失败：code：" + iOException.hashCode() + "--message:" + iOException.getMessage();
                    Common.handlerCommon.post(CJMobileAd.runInitError);
                }
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str3) {
                SPUtils.putString(context2, "init" + str, str3);
                if (CJMobileAd.successStr == null || CJMobileAd.successStr.equals("")) {
                    String unused = CJMobileAd.successStr = str3;
                    Common.handlerCommon.post(CJMobileAd.runInitSort);
                }
            }
        });
    }

    public static void initItem(Context context2, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("plat");
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.optString("value");
        if (strOptString2 == null || strOptString2.equals("")) {
            return;
        }
        if (strOptString.indexOf("-") > 0) {
            strOptString = strOptString.substring(0, strOptString.indexOf("-"));
        }
        strOptString.hashCode();
        switch (strOptString) {
            case "fw":
                if (strOptString3 != null && !strOptString3.equals("")) {
                    try {
                        PtgSDKConfig ptgSDKConfig = PtgAdSdk.config;
                        new FWSDK().init(context2, strOptString2, strOptString3);
                        Common.isLoadFW = true;
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            case "jt":
                if (strOptString3 != null && !strOptString3.equals("")) {
                    try {
                        new JTSDK().init(context2, strOptString2, strOptString3);
                        Common.isLoadJT = true;
                    } catch (Exception unused2) {
                        return;
                    }
                    break;
                }
                break;
            case "wm":
                if (strOptString3 != null && !strOptString3.equals("")) {
                    try {
                        boolean z = WMAdSdk.dexq;
                        new WangMSDK().init(context2, strOptString2, strOptString3);
                        Common.isLoadWM = true;
                    } catch (Exception unused3) {
                        return;
                    }
                    break;
                }
                break;
        }
    }

    public static void isCanGetOaid(boolean z) {
        Common.isCanGetOaid = z;
    }

    public static void isCanUseAppList(boolean z) {
        Common.isCanUseAppList = z;
        Utils.setCanUseAppList(z);
    }

    public static void offPersonal(boolean z) {
        Utils.offPersonal(z);
    }

    public static void privacyCompliance(Application application, boolean z) {
        Utils.privacyCompliance(application, z);
    }

    public static void resolveData(Context context2, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.optInt("code") != 1) {
                errorMsg = jSONObject.optString("message");
                Common.handlerCommon.post(runInitError);
                return;
            }
            successStr = str2;
            if (jSONObject.optInt("ls") != 0) {
                Common.isLogService = false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                initItem(context2, jSONArrayOptJSONArray.optJSONObject(i));
            }
            Common.handlerCommon.post(runInitSuccess);
        } catch (Exception unused) {
            errorMsg = "数据解析失败：" + str2;
            Common.handlerCommon.post(runInitError);
        }
    }

    public static void setAndroidId(Context context2, String str) {
        PhoneUtils.setAndroidId(context2, str);
    }

    public static void setAppAdListener(CJAppAdListener cJAppAdListener) {
        Common.appClickListener = cJAppAdListener;
    }

    public static void setAppList(List<PackageInfo> list) {
        appList = list;
    }

    public static void setAppUserId(String str) {
        Common.userId = str;
    }

    public static void setImei(Context context2, String str) {
        if (str == null || str.equals("")) {
            return;
        }
        Common.imei = str;
        PhoneUtils.setImei(context2, str);
    }

    public static void setIsOpenShake(boolean z) {
        LogUtils.logI("setIsOpenShake", "" + z);
        Common.isOpenShake = z;
    }

    public static void setOAIDCode(int i) {
        oaidCode = i;
    }

    public static void setOaid(Context context2, String str) {
        if (str == null || str.equals("")) {
            return;
        }
        Common.oaid = str;
        PhoneUtils.setOaid(context2, str);
    }
}
