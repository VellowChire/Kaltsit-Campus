package com.alibaba.analytics.core.device;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.utils.Base64_2;
import com.alibaba.analytics.utils.PhoneInfoUtils2;
import com.alibaba.analytics.utils.StringUtils;
import com.byazt.p549nr.BaseConstants;
import com.p1580ut.device.UTDevice;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class Device {
    public static DeviceInfo mDeviceInfo;

    public static void saveDeviceMetadataToNewPPC(Context context, String str, String str2) {
        PersistentConfiguration newDevicePersistentConfig;
        String strEncodeBase64String;
        if (context == null || StringUtils.isEmpty(str) || StringUtils.isEmpty(str2) || (newDevicePersistentConfig = HardConfig.getNewDevicePersistentConfig(context)) == null) {
            return;
        }
        String strEncodeBase64String2 = null;
        try {
            strEncodeBase64String = Base64_2.encodeBase64String(str.getBytes("UTF-8"));
            try {
                strEncodeBase64String2 = Base64_2.encodeBase64String(str2.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            strEncodeBase64String = null;
        }
        if (StringUtils.isEmpty(strEncodeBase64String) || StringUtils.isEmpty(strEncodeBase64String2)) {
            return;
        }
        newDevicePersistentConfig.putString("EI", strEncodeBase64String);
        newDevicePersistentConfig.putString("SI", strEncodeBase64String2);
        newDevicePersistentConfig.commit();
    }

    public static void _checkIMEISI(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("Alvin3", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("UTCommon", 0);
        if (sharedPreferences2 == null || sharedPreferences == null) {
            return;
        }
        String string = sharedPreferences.getString("EI", null);
        String string2 = sharedPreferences.getString("SI", null);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return;
        }
        String string3 = sharedPreferences2.getString("EI", null);
        String string4 = sharedPreferences2.getString("SI", null);
        if (!string.equals(string3)) {
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.putString("EI", string);
            editorEdit.commit();
        }
        if (string2.equals(string4)) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
        editorEdit2.putString("SI", string2);
        editorEdit2.commit();
    }

    public static DeviceInfo getDeviceMetadataFromPPC(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        if (context != null) {
            _checkIMEISI(context);
            PersistentConfiguration newDevicePersistentConfig = HardConfig.getNewDevicePersistentConfig(context);
            String str5 = null;
            if (newDevicePersistentConfig != null) {
                String string = newDevicePersistentConfig.getString("EI");
                String string2 = newDevicePersistentConfig.getString("SI");
                if (!StringUtils.isEmpty(string) && !StringUtils.isEmpty(string2) && !StringUtils.isEmpty(string)) {
                    try {
                        str2 = new String(Base64_2.decode(string.getBytes("UTF-8")), "UTF-8");
                        try {
                            str3 = new String(Base64_2.decode(string2.getBytes("UTF-8")), "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            e = e;
                            str3 = null;
                        } catch (IOException e2) {
                            e = e2;
                            str3 = null;
                        }
                    } catch (UnsupportedEncodingException e3) {
                        e = e3;
                        str2 = null;
                        str3 = null;
                    } catch (IOException e4) {
                        e = e4;
                        str2 = null;
                        str3 = null;
                    }
                    try {
                        str4 = new String(Base64_2.decode(string.getBytes("UTF-8")), "UTF-8");
                    } catch (UnsupportedEncodingException e5) {
                        e = e5;
                        e.printStackTrace();
                        str4 = null;
                    } catch (IOException e6) {
                        e = e6;
                        e.printStackTrace();
                        str4 = null;
                    }
                    if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(str3) && !StringUtils.isEmpty(str4)) {
                        DeviceInfo deviceInfo = new DeviceInfo();
                        deviceInfo.setDeviceId(str4);
                        deviceInfo.setImei(str2);
                        deviceInfo.setImsi(str3);
                        return deviceInfo;
                    }
                }
            }
            PersistentConfiguration devicePersistentConfig = HardConfig.getDevicePersistentConfig(context);
            if (devicePersistentConfig != null) {
                String string3 = devicePersistentConfig.getString("EI");
                String string4 = devicePersistentConfig.getString("SI");
                String string5 = devicePersistentConfig.getString("DID");
                if (!StringUtils.isEmpty(string3) && !StringUtils.isEmpty(string4)) {
                    try {
                        str = new String(Base64_2.decode(string3.getBytes("UTF-8")), "UTF-8");
                    } catch (UnsupportedEncodingException e7) {
                        e = e7;
                        str = null;
                    } catch (IOException e8) {
                        e = e8;
                        str = null;
                    }
                    try {
                        str5 = new String(Base64_2.decode(string4.getBytes("UTF-8")), "UTF-8");
                    } catch (UnsupportedEncodingException e9) {
                        e = e9;
                        e.printStackTrace();
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                    DeviceInfo deviceInfo2 = new DeviceInfo();
                    deviceInfo2.setDeviceId(string5);
                    deviceInfo2.setImei(string3);
                    deviceInfo2.setImsi(string4);
                    saveDeviceMetadataToNewPPC(context, str, str5);
                    return deviceInfo2;
                }
            }
        }
        DeviceInfo deviceInfo3 = new DeviceInfo();
        String imei = PhoneInfoUtils2.getImei(context);
        String imsi = PhoneInfoUtils2.getImsi(context);
        deviceInfo3.setImei(imei);
        deviceInfo3.setImsi(imsi);
        deviceInfo3.setDeviceId(imei);
        saveDeviceMetadataToNewPPC(context, imei, imsi);
        return deviceInfo3;
    }

    public static DeviceInfo _initDeviceMetadata(Context context) {
        if (context == null) {
            return null;
        }
        DeviceInfo deviceMetadataFromPPC = getDeviceMetadataFromPPC(context);
        deviceMetadataFromPPC.setUtdid(UTDevice.getUtdid(context));
        if (StringUtils.isEmpty(deviceMetadataFromPPC.getImei())) {
            deviceMetadataFromPPC.setImei(PhoneInfoUtils2.getImei(context));
        }
        if (StringUtils.isEmpty(deviceMetadataFromPPC.getImsi())) {
            deviceMetadataFromPPC.setImsi(PhoneInfoUtils2.getImsi(context));
        }
        return deviceMetadataFromPPC;
    }

    public static synchronized DeviceInfo getDevice(Context context) {
        TimeZone timeZone;
        DeviceInfo deviceInfo = mDeviceInfo;
        if (deviceInfo != null) {
            return deviceInfo;
        }
        if (context == null) {
            return null;
        }
        DeviceInfo deviceInfo_initDeviceMetadata = _initDeviceMetadata(context);
        if (deviceInfo_initDeviceMetadata != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return null;
                }
                deviceInfo_initDeviceMetadata.setDeviceModel(Build.MODEL);
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    String str = packageInfo.versionName;
                    deviceInfo_initDeviceMetadata.setVersionCode("" + packageInfo.versionCode);
                    deviceInfo_initDeviceMetadata.setAppVersion(str);
                } catch (Exception unused) {
                    deviceInfo_initDeviceMetadata.setVersionCode("Unknown");
                    deviceInfo_initDeviceMetadata.setAppVersion("Unknown");
                }
                deviceInfo_initDeviceMetadata.setBrand(Build.BRAND);
                deviceInfo_initDeviceMetadata.setOsName(MUSConfig.ANDROID);
                if (isYunOSSystem()) {
                    deviceInfo_initDeviceMetadata.setOsName("aliyunos");
                }
                deviceInfo_initDeviceMetadata.setOsVersion(Build.VERSION.RELEASE);
                Configuration configuration = new Configuration();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                Locale locale = configuration.locale;
                if (locale != null) {
                    deviceInfo_initDeviceMetadata.setCountry(locale.getCountry());
                    deviceInfo_initDeviceMetadata.setLanguage(configuration.locale.toString());
                    Calendar calendar = Calendar.getInstance(configuration.locale);
                    if (calendar != null && (timeZone = calendar.getTimeZone()) != null) {
                        deviceInfo_initDeviceMetadata.setTimezone("" + (timeZone.getRawOffset() / BaseConstants.Time.HOUR));
                    } else {
                        deviceInfo_initDeviceMetadata.setTimezone("8");
                    }
                } else {
                    deviceInfo_initDeviceMetadata.setCountry("Unknown");
                    deviceInfo_initDeviceMetadata.setLanguage("Unknown");
                    deviceInfo_initDeviceMetadata.setTimezone("8");
                }
                try {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getMetrics(displayMetrics);
                    int i = displayMetrics.widthPixels;
                    int i2 = displayMetrics.heightPixels;
                    deviceInfo_initDeviceMetadata.setScreenWidth(i);
                    deviceInfo_initDeviceMetadata.setScreenHeight(i2);
                    if (i > i2) {
                        int i3 = i ^ i2;
                        i2 ^= i3;
                        i = i3 ^ i2;
                    }
                    deviceInfo_initDeviceMetadata.setResolution(i2 + AtomString.ATOM__star_ + i);
                } catch (Exception unused2) {
                    deviceInfo_initDeviceMetadata.setResolution("Unknown");
                }
                deviceInfo_initDeviceMetadata.setAccess(NetworkUtil.getAccess(context));
                deviceInfo_initDeviceMetadata.setAccessSubType(NetworkUtil.getAccess(context));
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (StringUtils.isEmpty(networkOperatorName)) {
                    networkOperatorName = "";
                }
                deviceInfo_initDeviceMetadata.setCarrier(networkOperatorName);
            } catch (Exception unused3) {
                return null;
            }
        }
        mDeviceInfo = deviceInfo_initDeviceMetadata;
        return deviceInfo_initDeviceMetadata;
    }

    public static boolean isYunOSSystem() {
        String property = System.getProperty("java.vm.name");
        return (property != null && property.toLowerCase().contains("lemur")) || System.getProperty("ro.yunos.version") != null;
    }
}
