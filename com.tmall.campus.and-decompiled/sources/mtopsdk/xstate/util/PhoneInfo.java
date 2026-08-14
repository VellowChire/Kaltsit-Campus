package mtopsdk.xstate.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.net.NetworkInterface;
import java.util.Random;
import mtopsdk.common.util.ConfigStoreManager;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public class PhoneInfo {
    private static final String FOLD = "Fold";
    private static final String IMEI = "mtopsdk_imei";
    private static final String IMSI = "mtopsdk_imsi";
    private static final String MACADDRESS = "mtopsdk_mac_address";
    private static final String PAD = "Pad";
    private static final String PHONE = "Phone";
    private static final String TAG = "mtopsdk.PhoneInfo";
    private static String sDeviceType;
    private static ConfigStoreManager storeManager = ConfigStoreManager.getInstance();

    private static String generateImei() {
        StringBuilder sb = new StringBuilder();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            sb.append(String.valueOf(jCurrentTimeMillis).substring(r3.length() - 5));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.MODEL.replaceAll(TextNode.PADDING_TEXT, ""));
            while (sb2.length() < 6) {
                sb2.append('0');
            }
            sb.append(sb2.substring(0, 6));
            Random random = new Random(jCurrentTimeMillis);
            long jNextLong = 0;
            while (jNextLong < 4096) {
                jNextLong = random.nextLong();
            }
            sb.append(Long.toHexString(jNextLong).substring(0, 4));
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[generateImei] error --->" + th.toString());
        }
        return sb.toString();
    }

    @TargetApi(8)
    public static String getImei(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            StringBuilder sb2 = new StringBuilder(storeManager.getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, IMEI));
            try {
                if (StringUtils.isNotBlank(sb2.toString())) {
                    return new String(Base64.decode(sb2.toString(), 0));
                }
                StringBuilder sb3 = new StringBuilder(((TelephonyManager) context.getSystemService("phone")).getDeviceId());
                try {
                    sb = StringUtils.isBlank(sb3.toString()) ? new StringBuilder(generateImei()) : sb3;
                    StringBuilder sb4 = new StringBuilder(sb.toString().replaceAll(TextNode.PADDING_TEXT, "").trim());
                    while (sb4.length() < 15) {
                        sb4.insert(0, "0");
                    }
                    storeManager.saveConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, IMEI, Base64.encodeToString(sb4.toString().getBytes(), 0));
                    return sb4.toString().trim();
                } catch (Throwable th) {
                    th = th;
                    sb = sb3;
                }
            } catch (Throwable th2) {
                th = th2;
                sb = sb2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        TBSdkLog.m86610e(TAG, "[getImei] error ---" + th.toString());
        return sb.toString();
    }

    @TargetApi(8)
    public static String getImsi(Context context) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        try {
            sb2 = new StringBuilder(storeManager.getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, IMSI));
            try {
            } catch (Throwable th) {
                th = th;
                sb3 = sb2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (StringUtils.isNotBlank(sb2.toString())) {
            return new String(Base64.decode(sb2.toString(), 0));
        }
        StringBuilder sb4 = new StringBuilder(((TelephonyManager) context.getSystemService("phone")).getSubscriberId());
        try {
            sb3 = StringUtils.isBlank(sb4.toString()) ? new StringBuilder(generateImei()) : sb4;
            sb = new StringBuilder(sb3.toString().replaceAll(TextNode.PADDING_TEXT, "").trim());
            while (sb.length() < 15) {
                sb.insert(0, "0");
            }
            storeManager.saveConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, IMSI, Base64.encodeToString(sb.toString().getBytes(), 0));
        } catch (Throwable th3) {
            th = th3;
            sb3 = sb4;
            TBSdkLog.m86610e(TAG, "[getImsi]error ---" + th.toString());
            sb = sb3;
        }
        return sb.toString();
        TBSdkLog.m86610e(TAG, "[getImsi]error ---" + th.toString());
        sb = sb3;
        return sb.toString();
    }

    public static String getPhoneBaseInfo(Context context) {
        try {
            String str = Build.VERSION.RELEASE;
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            StringBuilder sb = new StringBuilder(32);
            sb.append("MTOPSDK/");
            sb.append(HttpHeaderConstant.M_SDKVER_VALUE);
            sb.append(" (");
            sb.append(MUSConfig.ANDROID);
            sb.append(";");
            sb.append(str);
            sb.append(";");
            sb.append(str2);
            sb.append(";");
            sb.append(str3);
            sb.append(")");
            try {
                if (SwitchConfig.getInstance().uaAddDeviceType()) {
                    if (TextUtils.isEmpty(sDeviceType)) {
                        if (TBDeviceUtils.isFoldDevice(context)) {
                            sDeviceType = FOLD;
                        } else if (TBDeviceUtils.isTablet(context)) {
                            sDeviceType = PAD;
                        } else {
                            sDeviceType = PHONE;
                        }
                    }
                    sb.append(TextNode.PADDING_TEXT);
                    sb.append("DeviceType");
                    sb.append("(");
                    sb.append(sDeviceType);
                    sb.append(")");
                }
            } catch (Throwable unused) {
            }
            return sb.toString();
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[getPhoneBaseInfo] error ---" + th.toString());
            return "";
        }
    }

    public static String getOriginalImei(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return deviceId != null ? deviceId.trim() : deviceId;
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[getOriginalImei]error ---" + th.toString());
            return null;
        }
    }

    public static String getOriginalImsi(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
            return subscriberId != null ? subscriberId.trim() : subscriberId;
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[getOriginalImsi]error ---" + th.toString());
            return null;
        }
    }

    public static String getSerialNum() {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[getSerialNum]error ---" + th.toString());
            return null;
        }
    }

    @TargetApi(3)
    public static String getAndroidId(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[getAndroidId]error ---" + th.toString());
            return null;
        }
    }

    @TargetApi(8)
    public static String getLocalMacAddress(Context context) {
        String configItem;
        String string = "";
        if (context == null) {
            return "";
        }
        try {
            configItem = storeManager.getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, MACADDRESS);
            try {
            } catch (Throwable th) {
                th = th;
                string = configItem;
                TBSdkLog.m86610e(TAG, "[getLocalMacAddress]error ---" + th.toString());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (StringUtils.isNotBlank(configItem)) {
            return new String(Base64.decode(configItem, 0));
        }
        if (context.checkCallingOrSelfPermission(C12995g.f54643d) == 0) {
            byte[] hardwareAddress = NetworkInterface.getByName("wlan0").getHardwareAddress();
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < hardwareAddress.length) {
                Object[] objArr = new Object[2];
                objArr[0] = Byte.valueOf(hardwareAddress[i]);
                objArr[1] = i < hardwareAddress.length - 1 ? SymbolExpUtil.SYMBOL_COLON : "";
                sb.append(String.format("%02X%s", objArr));
                i++;
            }
            string = sb.toString();
        } else {
            string = configItem;
        }
        if (StringUtils.isNotBlank(string)) {
            storeManager.saveConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, ConfigStoreManager.PHONE_INFO_STORE_PREFIX, MACADDRESS, Base64.encodeToString(string.getBytes(), 0));
        }
        return string;
        TBSdkLog.m86610e(TAG, "[getLocalMacAddress]error ---" + th.toString());
        return string;
    }
}
