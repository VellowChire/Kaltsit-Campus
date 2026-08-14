package com.byazt.p634rp;

import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p350em.InterfaceC7653vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rp.ju */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9811ju {
    String getActiveSimOperatorStr();

    String getAndroidId();

    String getAsyncWifiMac();

    String getBoot();

    String getBuildSerial();

    String getCarrierName();

    String getCompilingTime();

    String getDeviceModel();

    String getDeviceName();

    int getDeviceType(boolean z);

    int getDisplayDpi();

    String getEmuiInfo();

    String getImei(Boolean bool);

    String getImsi(Boolean bool);

    Map<String, String> getIpInfoMap(boolean z);

    String getLanguage();

    String getLocalLanguage();

    InterfaceC7653vf getLocation(boolean z);

    String getMacAddress(Boolean bool);

    String getMcc();

    String getMcc2();

    String getMnc();

    String getMnc2();

    String getNetworkSignalType(int i);

    String[] getNewIpAddrs(boolean z);

    int getOs();

    String getOsVersion();

    int getRealNetworkType(long j);

    String getRom();

    String getRomInfo();

    String getSSID(Boolean bool);

    float getScreenBright();

    int getScreenHeight();

    int getScreenWidth();

    String getSimOperator();

    String getSimOperatorCode();

    String getTimeZone();

    int getTimeZoneInt();

    long getUnlockTime();

    String getUserAgent();

    String getVendor();

    String getWebViewUA(boolean z);

    String getWifiMac(Boolean bool);

    boolean isScreenOn();

    void registerNetworkMonitor(InterfaceC7652t interfaceC7652t);

    void removeNetworkMonitor(InterfaceC7652t interfaceC7652t);
}
