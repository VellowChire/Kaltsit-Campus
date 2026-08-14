package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import anet.channel.util.HMacUtil;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.login4android.session.SessionManager;
import com.ubixnow.ooooo.oOO000o;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.spdy.SpdyProtocol;

/* JADX INFO: loaded from: classes6.dex */
public class UtilityImpl {
    private static final int LEN_INDEX = 2;
    private static final int LEN_IP = 12;
    private static final int LEN_IP_TRUE = 6;
    private static final int LEN_TIMESTAMP = 14;
    private static final long MIN = 1609430400001L;
    public static final String NET_TYPE_2G = "2g";
    public static final String NET_TYPE_3G = "3g";
    public static final String NET_TYPE_4G = "4g";
    public static final String NET_TYPE_UNKNOWN = "unknown";
    public static final String NET_TYPE_WIFI = "wifi";
    private static final char PADDING = '0';
    private static final String PADDING_DIGITS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String REG_ID_PREFIX = "reg0";
    private static final String SSL_TIKET_KEY = "accs_ssl_ticket_key";
    private static final String SSL_TIKET_KEY2 = "accs_ssl_key2_";
    private static final String TAG = "UtilityImpl";
    private static String aaid;
    public static File file;
    static Boolean isDual;
    static Boolean isHarmonyOs;
    private static String macAddress;
    private static final byte[] mLock = new byte[0];
    private static final Random PADDING_RANDOM = new Random();

    public static String getProxyHost(Context context) {
        String string = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getString(Constants.KEY_PROXY_HOST, null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String proxyIp = getProxyIp();
        if (TextUtils.isEmpty(proxyIp)) {
            return null;
        }
        return proxyIp;
    }

    public static int getProxyPort(Context context) {
        int i = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 4).getInt(Constants.KEY_PROXY_PORT, -1);
        if (i > 0) {
            return i;
        }
        if (getProxyHost(context) == null) {
            return -1;
        }
        try {
            return getProxyPort();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static boolean appVersionChanged(Context context) {
        String str;
        int i;
        synchronized (mLock) {
            try {
                PackageInfo packageInfo = GlobalClientInfo.getInstance(context).getPackageInfo();
                int i2 = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getInt(Constants.KEY_APP_VERSION_CODE, -1);
                String string = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getString(Constants.KEY_APP_VERSION_NAME, "");
                if (packageInfo != null) {
                    i = packageInfo.versionCode;
                    str = packageInfo.versionName;
                } else {
                    str = null;
                    i = 0;
                }
                if (i2 == i && string.equals(str)) {
                    return false;
                }
                saveAppVersion(context);
                ALog.m78457i(TAG, "appVersionChanged", "oldV", Integer.valueOf(i2), "nowV", Integer.valueOf(i), "oldN", string, "nowN", str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void saveAppVersion(Context context) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putInt(Constants.KEY_APP_VERSION_CODE, GlobalClientInfo.getInstance(context).getPackageInfo().versionCode);
            editorEdit.putString(Constants.KEY_APP_VERSION_NAME, GlobalClientInfo.getInstance(context).getPackageInfo().versionName);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveAppVersion", th, new Object[0]);
        }
    }

    public static void focusDisableService(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, true);
                editorEdit.apply();
                disableService(context);
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "focusDisableService", th, new Object[0]);
        }
    }

    public static void focusEnableService(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putBoolean(Constants.KEY_FOUCE_DISABLE, false);
                editorEdit.apply();
                enableService(context);
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "focusEnableService", th, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean getFocusDisableStatus(Context context) throws Throwable {
        Context context2;
        boolean z;
        if (context == null) {
            return false;
        }
        try {
        } catch (Exception e) {
            e = e;
            context2 = null;
        }
        try {
            synchronized (mLock) {
                try {
                    z = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).getBoolean(Constants.KEY_FOUCE_DISABLE, false);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    context2 = null;
                    try {
                        throw th;
                    } catch (Exception e2) {
                        e = e2;
                        ALog.m78455e(TAG, "getFocusDisableStatus", e, new Object[0]);
                        z = context2;
                        return z;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            context2 = context;
        }
    }

    public static boolean getServiceEnabled(Context context) {
        return getServiceEnabled(context, new ComponentName(context, AdapterUtilityImpl.channelService));
    }

    public static boolean getServiceEnabled(Context context, ComponentName componentName) {
        if (context != null && componentName != null) {
            try {
                if (context.getPackageManager().getServiceInfo(componentName, 128).enabled) {
                    return true;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                ALog.m78456e(TAG, getStackMsg(th), new Object[0]);
            }
        }
        return false;
    }

    public static boolean getAgooServiceEnabled(Context context) {
        ComponentName componentName = new ComponentName(context, AdapterGlobalClientInfo.getAgooCustomServiceName(context.getPackageName()));
        PackageManager packageManager = context.getPackageManager();
        if (!componentName.getPackageName().equals("!")) {
            return packageManager.getServiceInfo(componentName, 128).enabled;
        }
        ALog.m78456e(TAG, "getAgooServiceEnabled,exception,comptName.getPackageName()=" + componentName.getPackageName(), new Object[0]);
        return false;
    }

    public static void enableService(Context context) {
        enableService(context, new ComponentName(context, AdapterUtilityImpl.channelService));
    }

    public static void enableService(Context context, ComponentName componentName) {
        if (context == null || componentName == null) {
            return;
        }
        ALog.m78454d(TAG, "enableService", "comptName", componentName);
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable th) {
            ALog.m78459w(TAG, "enableService", th, new Object[0]);
        }
    }

    public static void disableService(Context context) {
        ComponentName componentName = new ComponentName(context, AdapterUtilityImpl.channelService);
        PackageManager packageManager = context.getPackageManager();
        try {
            ALog.m78454d(TAG, "disableService,comptName=" + componentName.toString(), new Object[0]);
            if (packageManager.getServiceInfo(componentName, 128).enabled) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                killService(context);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void killService(Context context) {
        try {
            int iMyUid = Process.myUid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : GlobalClientInfo.getInstance(context).getActivityManager().getRunningAppProcesses()) {
                if (runningAppProcessInfo.uid == iMyUid) {
                    if (!TextUtils.isEmpty(AdapterGlobalClientInfo.mChannelProcessName) && AdapterGlobalClientInfo.mChannelProcessName.equals(runningAppProcessInfo.processName)) {
                        ALog.m78456e(TAG, "killService", com.taobao.aranger.constant.Constants.PARAM_PROCESS_NAME, runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    } else if (runningAppProcessInfo.processName.endsWith(SessionManager.CHANNEL_PROCESS)) {
                        ALog.m78456e(TAG, "killService", com.taobao.aranger.constant.Constants.PARAM_PROCESS_NAME, runningAppProcessInfo.processName);
                        Process.killProcess(runningAppProcessInfo.pid);
                        return;
                    }
                }
            }
            ALog.m78456e(TAG, "kill nothing", new Object[0]);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "killService", th, new Object[0]);
        }
    }

    public static String getNetworkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return NET_TYPE_WIFI;
        }
        String subtypeName = activeNetworkInfo.getSubtypeName();
        return !TextUtils.isEmpty(subtypeName) ? subtypeName.replaceAll(TextNode.PADDING_TEXT, "") : "";
    }

    public static String getNetworkTypeExt(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            ALog.m78455e(TAG, "getNetworkTypeExt", e, new Object[0]);
            return null;
        }
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        if (activeNetworkInfo.getType() == 1) {
            return NET_TYPE_WIFI;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return NET_TYPE_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return NET_TYPE_3G;
            case 13:
                return NET_TYPE_4G;
            default:
                String subtypeName = activeNetworkInfo.getSubtypeName();
                if (TextUtils.isEmpty(subtypeName)) {
                    return "unknown";
                }
                if (!subtypeName.equalsIgnoreCase("td-scdma") && !subtypeName.equalsIgnoreCase("td_scdma")) {
                    if (!subtypeName.equalsIgnoreCase("tds_hsdpa")) {
                        return "unknown";
                    }
                }
                return NET_TYPE_3G;
        }
        ALog.m78455e(TAG, "getNetworkTypeExt", e, new Object[0]);
        return null;
    }

    public static String formatDay(long j) {
        try {
            return new SimpleDateFormat(oOO000o.OooO00o, Locale.US).format(Long.valueOf(j));
        } catch (Throwable th) {
            ALog.m78455e(TAG, "formatDay", th, new Object[0]);
            return "";
        }
    }

    public static boolean isForeground(Context context) {
        return isForegroundByProcess(context);
    }

    public static boolean isForegroundByProcess(Context context) {
        try {
        } catch (Exception e) {
            ALog.m78455e(TAG, "isForegroundByProcess error ", e, new Object[0]);
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : GlobalClientInfo.getInstance(context).getActivityManager().getRunningAppProcesses()) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.startsWith(context.getPackageName())) {
                ALog.m78454d(TAG, "isForegroundByProcess isRunningForeGround", new Object[0]);
                return true;
            }
            ALog.m78454d(TAG, "isForegroundByProcess isRunningBackGround", new Object[0]);
            return false;
        }
        ALog.m78454d(TAG, "isForegroundByProcess isRunningBackGround", new Object[0]);
        return false;
    }

    private static boolean isSecurityOff(String str) {
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        return configByTag != null && configByTag.getSecurity() == 2;
    }

    public static String getAppsign(Context context, String str, String str2, String str3, String str4, int i) {
        String str5;
        String str6;
        if (TextUtils.isEmpty(str)) {
            ALog.m78456e(TAG, "getAppsign appkey null", new Object[0]);
            return null;
        }
        try {
            if (isSecurityOff(str4)) {
                if (!TextUtils.isEmpty(str2)) {
                    byte[] bytes = str2.getBytes();
                    if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                        str6 = "2&" + str + "&" + OrangeAdapter.getRegId(context) + "&" + i;
                    } else {
                        str6 = str + str3;
                    }
                    return HMacUtil.hmacSha1Hex(bytes, str6.getBytes());
                }
                ALog.m78456e(TAG, "getAppsign secret null", new Object[0]);
                return null;
            }
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null) {
                ALog.m78454d(TAG, "getAppsign SecurityGuardManager not null!", new Object[0]);
                ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.appKey = str;
                Map<String, String> map = securityGuardParamContext.paramMap;
                if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                    str5 = "2&" + OrangeAdapter.getRegId(context) + "&" + str + "&" + i;
                } else {
                    str5 = str3 + str;
                }
                map.put("INPUT", str5);
                securityGuardParamContext.requestType = 3;
                AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str4);
                return secureSignatureComp.signRequest(securityGuardParamContext, configByTag != null ? configByTag.getAuthCode() : null);
            }
            ALog.m78454d(TAG, "getAppsign SecurityGuardManager is null", new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getAppsign", th, new Object[0]);
            return null;
        }
    }

    public static String getCreateRegIdAppSign(Context context, String str, String str2, String str3, String str4, int i) {
        if (TextUtils.isEmpty(str)) {
            ALog.m78456e(TAG, "getCreateRegIdAppSign appkey null", new Object[0]);
            return null;
        }
        try {
            if (isSecurityOff(str4)) {
                if (!TextUtils.isEmpty(str2)) {
                    return HMacUtil.hmacSha1Hex(str2.getBytes(), ("1&" + str + "&" + str3 + "&" + i).getBytes());
                }
                ALog.m78456e(TAG, "getCreateRegIdAppSign secret null", new Object[0]);
                return null;
            }
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null) {
                ALog.m78454d(TAG, "getCreateRegIdAppSign SecurityGuardManager not null!", new Object[0]);
                ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.appKey = str;
                securityGuardParamContext.paramMap.put("INPUT", "1&" + str3 + "&" + str + "&" + i);
                securityGuardParamContext.requestType = 3;
                AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str4);
                return secureSignatureComp.signRequest(securityGuardParamContext, configByTag != null ? configByTag.getAuthCode() : null);
            }
            ALog.m78454d(TAG, "getCreateRegIdAppSign SecurityGuardManager is null", new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getCreateRegIdAppSign", th, new Object[0]);
            return null;
        }
    }

    public static byte[] staticBinarySafeDecryptNoB64(Context context, String str, String str2, byte[] bArr) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        byte[] bArrStaticBinarySafeDecryptNoB64 = null;
        if (isSecurityOff(str)) {
            return null;
        }
        if (context == null || bArr == null) {
            ALog.m78456e(TAG, "staticBinarySafeDecryptNoB64 input null!", new Object[0]);
            return null;
        }
        try {
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            String authCode = configByTag != null ? configByTag.getAuthCode() : null;
            ALog.m78457i(TAG, "staticBinarySafeDecryptNoB64", "appkey", str2, "authcode", authCode);
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                bArrStaticBinarySafeDecryptNoB64 = staticDataEncryptComp.staticBinarySafeDecryptNoB64(16, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr, authCode);
            }
            if (bArrStaticBinarySafeDecryptNoB64 == null) {
                ALog.m78456e(TAG, "staticBinarySafeDecryptNoB64 null", new Object[0]);
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "staticBinarySafeDecryptNoB64", th, new Object[0]);
        }
        return bArrStaticBinarySafeDecryptNoB64;
    }

    public static int SecurityGuardPutSslTicket2(Context context, String str, String str2, String str3, byte[] bArr) {
        SecurityGuardManager securityGuardManager;
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || context == null || bArr == null) {
            return -1;
        }
        try {
            if (isSecurityOff(str) || (securityGuardManager = SecurityGuardManager.getInstance(context)) == null || (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) == null) {
                return -1;
            }
            return dynamicDataStoreComp.putByteArray(SSL_TIKET_KEY2 + str3, bArr);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "SecurityGuardPutSslTicket2", th, new Object[0]);
            return -1;
        }
    }

    public static byte[] SecurityGuardGetSslTicket2(Context context, String str, String str2, String str3) {
        SecurityGuardManager securityGuardManager;
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str2)) {
            ALog.m78457i(TAG, "get sslticket input null", new Object[0]);
            return null;
        }
        try {
            if (isSecurityOff(str) || (securityGuardManager = SecurityGuardManager.getInstance(context)) == null || (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) == null) {
                return null;
            }
            return dynamicDataStoreComp.getByteArray(SSL_TIKET_KEY2 + str3);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "SecurityGuardGetSslTicket2", th, new Object[0]);
            return null;
        }
    }

    public static boolean isNetworkConnected(Context context) {
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = GlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    return activeNetworkInfo.isConnected();
                }
            } catch (Exception e) {
                ALog.m78455e(TAG, "isNetworkConnected", e, new Object[0]);
            }
        }
        return false;
    }

    public static String getDeviceId(Context context) {
        return AdapterUtilityImpl.getDeviceId(context);
    }

    public static boolean debug(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 2) != 0) {
                ALog.isUseTlog = false;
                anet.channel.util.ALog.setUseTlog(false);
                return true;
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "enable debug err", th, new Object[0]);
        }
        return false;
    }

    public static boolean isServiceRunning(Context context) {
        Iterator<ActivityManager.RunningServiceInfo> it = GlobalClientInfo.getInstance(context).getActivityManager().getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (it.next().service.getClassName().equals(AdapterUtilityImpl.channelService)) {
                return true;
            }
        }
        return false;
    }

    public static boolean packageExist(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            ALog.m78456e(TAG, "package not exist", "pkg", str);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean utdidChanged(String str, Context context) {
        String str2;
        boolean z;
        try {
        } catch (Throwable th) {
            th = th;
            str2 = null;
        }
        try {
            synchronized (mLock) {
                try {
                    String deviceId = getDeviceId(context);
                    z = !APreferencesManager.getSharedPreferences(context, str, 0).getString("utdid", deviceId).equals(deviceId);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    str2 = null;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        ALog.m78455e(TAG, "utdidChanged", th, new Object[0]);
                        z = str2;
                        return z;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            str2 = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean notificationStateChanged(String str, Context context) {
        String str2;
        boolean z;
        try {
        } catch (Throwable th) {
            th = th;
            str2 = null;
        }
        try {
            synchronized (mLock) {
                try {
                    String strIsNotificationEnabled = isNotificationEnabled(context);
                    z = !APreferencesManager.getSharedPreferences(context, str, 0).getString("notification_state", strIsNotificationEnabled).equals(strIsNotificationEnabled);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    str2 = null;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        ALog.m78455e(TAG, "notificationStateChanged", th, new Object[0]);
                        z = str2;
                        return z;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            str2 = str;
        }
    }

    public static void saveUtdid(String str, Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, str, 0).edit();
                editorEdit.putString("utdid", getDeviceId(context));
                editorEdit.apply();
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveUtdid", th, new Object[0]);
        }
    }

    public static String getUtdid(String str, Context context) {
        String string;
        try {
            synchronized (mLock) {
                string = APreferencesManager.getSharedPreferences(context, str, 0).getString("utdid", getDeviceId(context));
            }
            return string;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getUtdid", th, new Object[0]);
            return "";
        }
    }

    public static void setServiceTime(Context context, String str, long j) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_CHANNEL_FILE_NAME, 0).edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
            ALog.m78454d(TAG, "setServiceTime:" + j, new Object[0]);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "setServiceTime:", th, new Object[0]);
        }
    }

    public static void saveNotificationState(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, str, 4).edit();
            editorEdit.putString("notification_state", str2);
            editorEdit.apply();
        } catch (Exception e) {
            ALog.m78455e(TAG, "saveNotificationState fail", e, new Object[0]);
        }
    }

    public static long getServiceAliveTime(Context context) {
        long j = 0;
        try {
            SharedPreferences sharedPreferences = APreferencesManager.getSharedPreferences(context, Constants.SP_CHANNEL_FILE_NAME, 0);
            long j2 = sharedPreferences.getLong(Constants.SP_KEY_SERVICE_START, 0L);
            long j3 = j2 > 0 ? sharedPreferences.getLong(Constants.SP_KEY_SERVICE_END, 0L) - j2 : 0L;
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(Constants.SP_KEY_SERVICE_START, 0L);
                editorEdit.putLong(Constants.SP_KEY_SERVICE_END, 0L);
                editorEdit.apply();
                return j3;
            } catch (Throwable th) {
                th = th;
                j = j3;
                ALog.m78455e(TAG, "getServiceAliveTime:", th, new Object[0]);
                return j;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getAppVersion(Context context) {
        try {
            return GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getMainProcessName(Context context) {
        return context.getPackageName();
    }

    public static String getChannelProcessName(Context context) {
        return context.getPackageName() + SessionManager.CHANNEL_PROCESS;
    }

    public static boolean isMainProcess(Context context) {
        return AdapterUtilityImpl.isMainProcess(context);
    }

    public static boolean isChannelProcess(Context context) {
        return AdapterUtilityImpl.isChannelProcess(context);
    }

    public static boolean isMainProcessAlive(Context context) {
        return AdapterUtilityImpl.isProcessAlive(context, context.getPackageName());
    }

    public static boolean isChannelProcessAlive(Context context) {
        return AdapterUtilityImpl.isProcessAlive(context, getChannelProcessName(context));
    }

    public static int getByteLen(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return str.getBytes(SymbolExpUtil.CHARSET_UTF8).length;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getStackMsg(Throwable th) {
        return AdapterUtilityImpl.getStackMsg(th);
    }

    public static void storeCookie(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            GlobalClientInfo.mCookieSec = str;
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.putString(Constants.SP_KEY_COOKIE_SEC, str);
            editorEdit.apply();
        } catch (Exception e) {
            ALog.m78455e(TAG, "storeCookie fail", e, new Object[0]);
        }
    }

    public static String restoreCookie(Context context) {
        try {
            return APreferencesManager.getSharedPreferences(context, Constants.SP_COOKIE_FILE_NAME, 4).getString(Constants.SP_KEY_COOKIE_SEC, null);
        } catch (Exception e) {
            ALog.m78455e(TAG, "reStoreCookie fail", e, new Object[0]);
            return null;
        }
    }

    public static void clearCookie(Context context) {
        try {
            GlobalClientInfo.mCookieSec = null;
            SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_COOKIE_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "clearCookie fail", th, new Object[0]);
        }
    }

    public static long getUsableSpace() {
        return AdapterUtilityImpl.getUsableSpace();
    }

    public static String getProxyIp() {
        return System.getProperty("http.proxyHost");
    }

    public static int getProxyPort() {
        try {
            return Integer.parseInt(System.getProperty("http.proxyPort"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static String getProxy() {
        String str = getProxyIp() + SymbolExpUtil.SYMBOL_COLON + getProxyPort();
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m78454d(TAG, "getProxy:" + str, new Object[0]);
        }
        return str;
    }

    public static String isNotificationEnabled(Context context) {
        return AdapterUtilityImpl.isNotificationEnabled(context);
    }

    public static String int2String(int i) {
        try {
            return String.valueOf(i);
        } catch (Exception e) {
            ALog.m78455e(TAG, "int2String", e, new Object[0]);
            return null;
        }
    }

    public static int String2Int(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e) {
            ALog.m78455e(TAG, "String2Int", e, new Object[0]);
            return 0;
        }
    }

    public static String[] getAppkey(Context context) {
        String[] appkey;
        synchronized (mLock) {
            appkey = ACCSManager.getAppkey(context);
        }
        return appkey;
    }

    public static String getAaid(Context context) {
        return "";
    }

    public static void saveAppKey(Context context, String str) {
        try {
            synchronized (mLock) {
                try {
                    SharedPreferences sharedPreferences = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0);
                    String string = sharedPreferences.getString("appkey", "");
                    if (!TextUtils.isEmpty(str) && !string.equals(str) && !string.contains(str)) {
                        if (!TextUtils.isEmpty(string)) {
                            str = string + "|" + str;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString("appkey", str);
                        editorEdit.apply();
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void clearSharePreferences(Context context) {
        try {
            synchronized (mLock) {
                try {
                    SharedPreferences sharedPreferences = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0);
                    String string = sharedPreferences.getString("appkey", null);
                    String string2 = sharedPreferences.getString("app_sercet", null);
                    String string3 = sharedPreferences.getString(Constants.KEY_PROXY_HOST, null);
                    int i = sharedPreferences.getInt(Constants.KEY_PROXY_PORT, -1);
                    int i2 = sharedPreferences.getInt("version", -1);
                    int i3 = sharedPreferences.getInt(Constants.SP_KEY_DEBUG_MODE, 0);
                    SharedPreferences.Editor editorEdit = APreferencesManager.getSharedPreferences(context, Constants.SP_FILE_NAME, 0).edit();
                    editorEdit.clear();
                    if (!TextUtils.isEmpty(string)) {
                        editorEdit.putString("appkey", string);
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        editorEdit.putString("app_sercet", string2);
                    }
                    if (!TextUtils.isEmpty(string3)) {
                        editorEdit.putString(Constants.KEY_PROXY_HOST, string3);
                    }
                    if (i > 0) {
                        editorEdit.putInt(Constants.KEY_PROXY_PORT, i);
                    }
                    if (i2 > 0) {
                        editorEdit.putInt("version", i2);
                    }
                    if (i3 == 2 || i3 == 1) {
                        editorEdit.putInt(Constants.SP_KEY_DEBUG_MODE, i3);
                    }
                    editorEdit.apply();
                } finally {
                }
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "clearSharePreferences", th, new Object[0]);
        }
    }

    public static String getEmuiVersion() {
        Class<?>[] clsArr = {String.class};
        Object[] objArr = {C3657a.f4932a};
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", clsArr).invoke(cls, objArr);
            ALog.m78454d(TAG, "getEmuiVersion", "result", str);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception e) {
            ALog.m78455e(TAG, "getEmuiVersion", e, new Object[0]);
            return "";
        }
    }

    public static final Map<String, String> getHeader(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String strList2String = list2String(entry.getValue());
                    if (!TextUtils.isEmpty(strList2String)) {
                        if (!key.startsWith(SymbolExpUtil.SYMBOL_COLON)) {
                            key = key.toLowerCase(Locale.US);
                        }
                        map2.put(key, strList2String);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return map2;
    }

    public static final String list2String(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            stringBuffer.append(list.get(i));
            if (i < size - 1) {
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return stringBuffer.toString();
    }

    public static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public static boolean isSameDay(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j2));
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static boolean isDualApp(Context context) {
        Boolean bool = isDual;
        if (bool == null) {
            try {
                try {
                    if (file == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(context.getFilesDir().getAbsolutePath());
                        String str = File.separator;
                        sb.append(str);
                        sb.append("..");
                        sb.append(str);
                        sb.append("..");
                        file = new File(sb.toString());
                    }
                    Boolean boolValueOf = Boolean.valueOf(file.canRead());
                    isDual = boolValueOf;
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    ALog.m78456e(TAG, "isDualApp: " + isDual, new Object[0]);
                    return zBooleanValue;
                } catch (Throwable th) {
                    ALog.m78456e(TAG, "isDualApp: " + isDual, new Object[0]);
                    throw th;
                }
            } catch (Throwable unused) {
                Boolean bool2 = Boolean.FALSE;
                isDual = bool2;
                boolean zBooleanValue2 = bool2.booleanValue();
                ALog.m78456e(TAG, "isDualApp: " + isDual, new Object[0]);
                return zBooleanValue2;
            }
        }
        return bool.booleanValue();
    }

    public static boolean isTestMode() {
        return ALog.isPrintLog(ALog.Level.I);
    }

    public static boolean isHarmonyOs() {
        if (isHarmonyOs == null) {
            try {
                Class.forName("ohos.utils.system.SystemCapability");
                isHarmonyOs = Boolean.TRUE;
            } catch (Exception unused) {
                isHarmonyOs = Boolean.FALSE;
            }
        }
        return isHarmonyOs.booleanValue();
    }

    public static synchronized String createRegId() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(REG_ID_PREFIX);
        Random random = PADDING_RANDOM;
        sb.append(leftPadding(Base62Utils.encode(((long) random.nextInt(Integer.MAX_VALUE)) + MIN), true, 14));
        sb.append(leftPadding(leftPadding(Base62Utils.encode(ipToLong(random.nextInt(256) + "." + random.nextInt(256) + "." + random.nextInt(256) + "." + random.nextInt(256))), false, 6), true, 12));
        sb.append(leftPadding(Base62Utils.encode((long) random.nextInt(3844)), false, 2));
        return sb.toString();
    }

    private static String leftPadding(String str, boolean z, int i) {
        int length = TextUtils.isEmpty(str) ? 0 : str.length();
        if (length >= i) {
            return str;
        }
        int i2 = i - length;
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(z ? PADDING_DIGITS.charAt(PADDING_RANDOM.nextInt(62)) : PADDING);
        }
        sb.append(str);
        return sb.toString();
    }

    private static long ipToLong(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 4) {
            return 0L;
        }
        return ((Long.parseLong(strArrSplit[0]) & 255) << 24) | ((Long.parseLong(strArrSplit[1]) & 255) << 16) | ((Long.parseLong(strArrSplit[2]) & 255) << 8) | (255 & Long.parseLong(strArrSplit[3]));
    }
}
