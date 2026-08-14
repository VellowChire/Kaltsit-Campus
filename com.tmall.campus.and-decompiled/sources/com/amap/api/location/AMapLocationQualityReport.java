package com.amap.api.location;

import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.utils.C5628b;

/* JADX INFO: loaded from: classes2.dex */
public class AMapLocationQualityReport implements Cloneable {
    public static final int GPS_STATUS_MODE_SAVING = 3;
    public static final int GPS_STATUS_NOGPSPERMISSION = 4;
    public static final int GPS_STATUS_NOGPSPROVIDER = 1;
    public static final int GPS_STATUS_OFF = 2;
    public static final int GPS_STATUS_OK = 0;

    /* JADX INFO: renamed from: b */
    private boolean f9141b = false;

    /* JADX INFO: renamed from: c */
    private int f9142c = 2;

    /* JADX INFO: renamed from: d */
    private int f9143d = 0;

    /* JADX INFO: renamed from: e */
    private String f9144e = "UNKNOWN";

    /* JADX INFO: renamed from: f */
    private long f9145f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f9146g = false;

    /* JADX INFO: renamed from: a */
    AMapLocationClientOption.AMapLocationMode f9140a = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    public void setWifiAble(boolean z) {
        this.f9141b = z;
    }

    public void setGpsStatus(int i) {
        this.f9142c = i;
    }

    public void setGPSSatellites(int i) {
        this.f9143d = i;
    }

    public boolean isWifiAble() {
        return this.f9141b;
    }

    public int getGPSStatus() {
        return this.f9142c;
    }

    public int getGPSSatellites() {
        return this.f9143d;
    }

    public String getNetworkType() {
        return this.f9144e;
    }

    public void setNetworkType(String str) {
        this.f9144e = str;
    }

    public long getNetUseTime() {
        return this.f9145f;
    }

    public void setNetUseTime(long j) {
        this.f9145f = j;
    }

    public void setInstallHighDangerMockApp(boolean z) {
        this.f9146g = z;
    }

    public boolean isInstalledHighDangerMockApp() {
        return this.f9146g;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AMapLocationQualityReport m86940clone() {
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        try {
            aMapLocationQualityReport.setGpsStatus(this.f9142c);
            aMapLocationQualityReport.setGPSSatellites(this.f9143d);
            aMapLocationQualityReport.setWifiAble(this.f9141b);
            aMapLocationQualityReport.setNetUseTime(this.f9145f);
            aMapLocationQualityReport.setNetworkType(this.f9144e);
            aMapLocationQualityReport.setLocationMode(this.f9140a);
            aMapLocationQualityReport.setInstallHighDangerMockApp(this.f9146g);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapLocationQualityReport", "clone");
        }
        return aMapLocationQualityReport;
    }

    public void setLocationMode(AMapLocationClientOption.AMapLocationMode aMapLocationMode) {
        this.f9140a = aMapLocationMode;
    }

    public String getAdviseMessage() {
        StringBuffer stringBuffer = new StringBuffer();
        AMapLocationClientOption.AMapLocationMode aMapLocationMode = this.f9140a;
        if (aMapLocationMode != AMapLocationClientOption.AMapLocationMode.Battery_Saving) {
            int i = this.f9142c;
            if (i != 0) {
                if (i == 1) {
                    stringBuffer.append("您的设备没有GPS模块或者GPS模块异常，无法进行GPS定位\n");
                } else if (i == 2) {
                    stringBuffer.append("您的设备关闭了GPS定位功能，开启GPS定位功能有助于提高定位的精确度\n");
                } else if (i == 3) {
                    stringBuffer.append("您的设备当前设置的定位模式不包含GPS定位，选择包含GPS模式的定位模式有助于提高定位的精确度\n");
                } else if (i == 4) {
                    stringBuffer.append("您的设置禁用了GPS定位权限，开启GPS定位权限有助于提高定位的精确度\n");
                }
            } else if (aMapLocationMode == AMapLocationClientOption.AMapLocationMode.Device_Sensors && this.f9143d < 4) {
                stringBuffer.append("当前GPS信号弱，位置更新可能会延迟\n");
            }
        }
        if (this.f9140a != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            if ("DISCONNECTED".equals(this.f9144e)) {
                stringBuffer.append("您的设备未连接到网络，无法进行网络定位\n");
            } else if ("2G".equals(this.f9144e)) {
                stringBuffer.append("您的设备网络状态不太好，网络定位可能会有延迟\n");
            }
            if (!this.f9141b) {
                stringBuffer.append("您的设备WIFI开关已关闭，打开WIFI开关有助于提高定位的成功率\n");
            }
        }
        return stringBuffer.toString();
    }
}
