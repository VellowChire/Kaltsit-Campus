package p007cj.mobile.p015wm;

import android.content.Context;
import android.os.Build;
import java.util.Locale;
import p007cj.mobile.p015wm.common.bean.ActionReqBean;
import p007cj.mobile.p015wm.common.bean.AppConfigReqBean;
import p007cj.mobile.p015wm.common.bean.ScreenSize;
import p007cj.mobile.p015wm.common.utils.ConstantInfo;
import p007cj.mobile.p015wm.common.utils.DebugLog;
import p007cj.mobile.p015wm.common.utils.DeviceUtils;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;
import p007cj.mobile.p015wm.common.utils.PrivateInfoHelper;
import p007cj.mobile.p015wm.common.utils.ReportUtils;
import p007cj.mobile.p015wm.common.utils.Utils;
import p007cj.mobile.p015wm.okhttp.utils.AesUtil;

/* JADX INFO: compiled from: RequestBeanHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class dexk {
    public static final String dexa = "dexk";

    public static AppConfigReqBean dexa(Context context, String str, String str2) {
        String strMd5Decode = AesUtil.md5Decode(str2 + str);
        AppConfigReqBean appConfigReqBean = new AppConfigReqBean();
        appConfigReqBean.setSign(strMd5Decode);
        appConfigReqBean.setApptoken(str);
        AppConfigReqBean.DataBean dataBean = new AppConfigReqBean.DataBean();
        AppConfigReqBean.DataBean.App app = new AppConfigReqBean.DataBean.App();
        app.setAppName(Utils.getAppName(context.getApplicationContext()) + "");
        app.setPkgName(context.getApplicationContext().getPackageName() + "");
        app.setAppVersion(Utils.getVersionName(context) + "");
        dataBean.setApp(app);
        try {
            AppConfigReqBean.DataBean.Device device = new AppConfigReqBean.DataBean.Device();
            device.setTimezone(Utils.getTimeZone());
            device.setOsType(1);
            device.setDeviceType(DeviceUtils.getDeviceType(context.getApplicationContext()));
            device.setOsVersion(String.valueOf(Build.VERSION.RELEASE));
            device.setLanguage(Locale.getDefault().getLanguage());
            device.setResolution(DeviceUtils.getDeviceResolution(context.getApplicationContext(), true));
            device.setMac(PrivateInfoHelper.getMac(context));
            device.setVendor(Build.BRAND);
            device.setModel(Build.MODEL);
            device.setDpi(String.valueOf(DeviceUtils.getDeviceDensity(context.getApplicationContext())));
            device.setXdpi(String.valueOf(context.getApplicationContext().getResources().getDisplayMetrics().xdpi));
            device.setYdpi(String.valueOf(context.getApplicationContext().getResources().getDisplayMetrics().ydpi));
            device.setAndroidId(PrivateInfoHelper.getAndroidId(context));
            try {
                if (Build.VERSION.SDK_INT <= 28) {
                    device.setImei(PrivateInfoHelper.getIMEI(context));
                    device.setMeid(PrivateInfoHelper.getMEID(context));
                }
            } catch (Throwable th) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!JNFJ!gbjm!") + th);
            }
            try {
                device.setOaid(PrivateInfoHelper.getOaid(context));
            } catch (Throwable th2) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!PBJE!gbjm!") + th2);
            }
            try {
                device.setFingerprint(ConstantInfo.deviceFingerprint);
                device.setBoot_mark(ConstantInfo.bootMark);
                device.setUpdate_mark(ConstantInfo.updateMark);
                device.setCtzid(ConstantInfo.wmId);
            } catch (Throwable th3) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!DoBeje!gbjm!") + th3);
            }
            try {
                device.setPpi((int) DeviceUtils.getDeviceDensity(context));
            } catch (Throwable th4) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!Qqj!gbjm!") + th4);
            }
            try {
                device.setUa(Utils.getUserAgent(context));
            } catch (Throwable th5) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!VB!gbjm!") + th5);
            }
            ScreenSize screenSize = new ScreenSize();
            try {
                screenSize.setHeight(DeviceUtils.getWindowHeight(context));
                screenSize.setWidth(DeviceUtils.getWindowWidth(context));
            } catch (Throwable th6) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!tdsffo!tj{f!gbjm!") + th6);
            }
            device.setScreenSize(screenSize);
            device.setOrientation(DeviceUtils.getDeviceOrientation(context.getApplicationContext()));
            try {
                float deviceDensity = DeviceUtils.getDeviceDensity(context.getApplicationContext());
                device.setDensity(String.valueOf(deviceDensity));
                device.setPxratio(deviceDensity);
            } catch (Throwable th7) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!Qysbujp!gbjm!") + th7);
            }
            dataBean.setDevice(device);
            AppConfigReqBean.DataBean.Networks networks = new AppConfigReqBean.DataBean.Networks();
            networks.setConnectionType(PrivateInfoHelper.getConnectType(context));
            networks.setMcc(PrivateInfoHelper.getMCC(context));
            networks.setMnc(PrivateInfoHelper.getMNC(context));
            if (Build.VERSION.SDK_INT <= 28) {
                networks.setImsi(PrivateInfoHelper.getIMSI(context));
            }
            networks.setOperator(PrivateInfoHelper.getOperator(context));
            networks.setOperatorType(PrivateInfoHelper.getOperatorType(context));
            dataBean.setNetwork(networks);
            try {
                AppConfigReqBean.DataBean.Gps gps = new AppConfigReqBean.DataBean.Gps();
                gps.setLatitude(PrivateInfoHelper.getLatitude(context));
                gps.setLongitude(PrivateInfoHelper.getLongitude(context));
                dataBean.setGps(gps);
            } catch (Throwable th8) {
                DebugLog.m1823W(dexa, dexc.dexa("ifbeCfbo!HQT!gbjm!") + th8);
            }
        } catch (Throwable th9) {
            DebugLog.m1823W(dexa, dexc.dexa("hfuBqqDpogjhSfrCfbo!gbjm!") + th9);
            ReportUtils.exReport(context, ErrorInfo.Code.WM_999981, dexc.dexa("鰸粃楅葇楲鵦"), dexc.dexa("滕蕩ꆎ辯鰸粃狦痈矅漻楲鵦)hfuBqqDpogjhSfrCfbo*;") + th9);
        }
        appConfigReqBean.setData(dataBean);
        return appConfigReqBean;
    }

    public static void dexa(Context context, ActionReqBean actionReqBean) {
        if (Build.VERSION.SDK_INT <= 28) {
            actionReqBean.setImei(PrivateInfoHelper.getIMEI(context));
        }
        actionReqBean.setOaid(PrivateInfoHelper.getOaid(context));
        actionReqBean.setApp_version(Utils.getVersionName(context));
        actionReqBean.setBrand(Build.BRAND);
        actionReqBean.setModel(Build.MODEL);
        actionReqBean.setOs_version(String.valueOf(Build.VERSION.RELEASE));
    }
}
