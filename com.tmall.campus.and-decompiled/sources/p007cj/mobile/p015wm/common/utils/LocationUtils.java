package p007cj.mobile.p015wm.common.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class LocationUtils {
    public static final String TAG = dexc.dexa("MpdbujpoVujmt");
    public static double longitude = 0.0d;
    public static double latitude = 0.0d;
    public static float accuracy = 0.0f;

    private float getAccuracyWithNetwork(Context context) {
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO"))) {
                Location lastKnownLocation = ((LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"))).getLastKnownLocation(dexc.dexa("ofuxpsl"));
                if (lastKnownLocation != null) {
                    latitude = lastKnownLocation.getLatitude();
                    longitude = lastKnownLocation.getLongitude();
                    accuracy = lastKnownLocation.getAccuracy();
                }
            } else {
                DebugLog.m1823W(TAG, dexc.dexa("毛徎楲鵦�瞄ꚑ轻楲\""));
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuBddvsbdzXjuiOfuxpsl!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.毛徎賿滧ꈈ꜇楲鵦)hfuBddvsbdzXjuiOfuxpsl*-"), th);
        }
        return accuracy;
    }

    private double getLatWithNetwork(Context context) {
        Location lastKnownLocation;
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO")) && (lastKnownLocation = ((LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"))).getLastKnownLocation(dexc.dexa("ofuxpsl"))) != null) {
                latitude = lastKnownLocation.getLatitude();
                longitude = lastKnownLocation.getLongitude();
                accuracy = lastKnownLocation.getAccuracy();
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuMbuXjuiOfuxpsl!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.毛徎賿滧ꈈ꜇楲鵦)hfuMbuXjuiOfuxpsl*-"), th);
        }
        return latitude;
    }

    private double getLngWithNetwork(Context context) {
        Location lastKnownLocation;
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO")) && (lastKnownLocation = ((LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"))).getLastKnownLocation(dexc.dexa("ofuxpsl"))) != null) {
                latitude = lastKnownLocation.getLatitude();
                longitude = lastKnownLocation.getLongitude();
                accuracy = lastKnownLocation.getAccuracy();
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuMohXjuiOfuxpsl!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.軭滧ꈈ꜇楲鵦)hfuMohXjuiOfuxpsl*-"), th);
        }
        return latitude;
    }

    private void reportErrorInfo(Context context, String str, Throwable th) {
        ReportUtils.exReport(context, ErrorInfo.Code.WM_900024, dexc.dexa("鯿楈���炰ꈈ꜇楲鵦"), str + (th != null ? th.toString() : ""));
    }

    public float getAccuracy(Context context) {
        float f = accuracy;
        if (f > 0.0f) {
            return f;
        }
        long elapsedRealTime = Utils.getElapsedRealTime();
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO"))) {
                LocationManager locationManager = (LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"));
                if (!locationManager.isProviderEnabled(dexc.dexa("hqt"))) {
                    return getAccuracyWithNetwork(context);
                }
                Location lastKnownLocation = locationManager.getLastKnownLocation(dexc.dexa("hqt"));
                if (lastKnownLocation == null) {
                    return getAccuracyWithNetwork(context);
                }
                latitude = lastKnownLocation.getLatitude();
                longitude = lastKnownLocation.getLongitude();
                accuracy = lastKnownLocation.getAccuracy();
            } else {
                DebugLog.m1823W(TAG, dexc.dexa("毛徎楲鵦�瞄ꚑ轻楲\""));
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuBddvsbdz!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.毛徎賿滧ꈈ꜇楲鵦)hfuBddvsbdz*-"), th);
        }
        long elapsedRealTime2 = Utils.getElapsedRealTime() - elapsedRealTime;
        if (elapsedRealTime2 > 10) {
            DebugLog.m1823W(TAG, dexc.dexa("ꈈ꜇毛徎賿滧遘瘷�") + elapsedRealTime2 + dexc.dexa("!nt"));
        }
        return accuracy;
    }

    public double getLatitude(Context context) {
        double d = latitude;
        if (d > 0.0d) {
            return d;
        }
        long elapsedRealTime = Utils.getElapsedRealTime();
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO"))) {
                LocationManager locationManager = (LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"));
                if (!locationManager.isProviderEnabled(dexc.dexa("hqt"))) {
                    return getLngWithNetwork(context);
                }
                Location lastKnownLocation = locationManager.getLastKnownLocation(dexc.dexa("hqt"));
                if (lastKnownLocation == null) {
                    return getLngWithNetwork(context);
                }
                latitude = lastKnownLocation.getLatitude();
                longitude = lastKnownLocation.getLongitude();
                accuracy = lastKnownLocation.getAccuracy();
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuMbujuvef!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.軭滧ꈈ꜇楲鵦)hfuMbujuvef*-"), th);
        }
        long elapsedRealTime2 = Utils.getElapsedRealTime() - elapsedRealTime;
        if (elapsedRealTime2 > 10) {
            DebugLog.m1823W(TAG, dexc.dexa("ꈈ꜇毛徎軭滧遘瘷�") + elapsedRealTime2 + dexc.dexa("!nt"));
        }
        return latitude;
    }

    public double getLongitude(Context context) {
        double d = longitude;
        if (d > 0.0d) {
            return d;
        }
        long elapsedRealTime = Utils.getElapsedRealTime();
        try {
            if (PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`GJOF`MPDBUJPO")) && PermissionUtils.checkPermission(context, dexc.dexa("boespje/qfsnjttjpo/BDDFTT`DPBSTF`MPDBUJPO"))) {
                LocationManager locationManager = (LocationManager) context.getSystemService(dexc.dexa("mpdbujpo"));
                if (!locationManager.isProviderEnabled(dexc.dexa("hqt"))) {
                    return getLatWithNetwork(context);
                }
                Location lastKnownLocation = locationManager.getLastKnownLocation(dexc.dexa("hqt"));
                if (lastKnownLocation == null) {
                    return getLatWithNetwork(context);
                }
                latitude = lastKnownLocation.getLatitude();
                longitude = lastKnownLocation.getLongitude();
                accuracy = lastKnownLocation.getAccuracy();
            }
        } catch (Throwable th) {
            DebugLog.m1823W(TAG, dexc.dexa("hfuMpohjuvef!fssps;") + th);
            reportErrorInfo(context, dexc.dexa("東葇徎辯.輐滧ꈈ꜇楲鵦)hfuMpohjuvef*-"), th);
        }
        long elapsedRealTime2 = Utils.getElapsedRealTime() - elapsedRealTime;
        if (elapsedRealTime2 > 10) {
            DebugLog.m1823W(TAG, dexc.dexa("ꈈ꜇毛徎輐滧遘瘷�") + elapsedRealTime2 + dexc.dexa("!nt"));
        }
        return longitude;
    }
}
