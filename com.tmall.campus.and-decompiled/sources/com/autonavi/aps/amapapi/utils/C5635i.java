package com.autonavi.aps.amapapi.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.alipay.sdk.p048m.p087u.C3775c;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C3948fj;
import com.amap.api.col.p0933l.C3949fk;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.C5602b;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.security.C5617a;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.i */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5635i {

    /* JADX INFO: renamed from: a */
    static WifiManager f20897a;

    /* JADX INFO: renamed from: b */
    private static int f20898b;

    /* JADX INFO: renamed from: c */
    private static String[] f20899c;

    /* JADX INFO: renamed from: d */
    private static String f20900d;

    /* JADX INFO: renamed from: a */
    public static float m17736a(float f) {
        return (float) (((long) (((double) f) * 100.0d)) / 100.0d);
    }

    /* JADX INFO: renamed from: b */
    public static double m17760b(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0d;
    }

    /* JADX INFO: renamed from: c */
    public static double m17769c(double d) {
        return ((long) (d * 100.0d)) / 100.0d;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17752a(C5607a c5607a) {
        if (c5607a == null || "8".equals(c5607a.m17343d()) || "5".equals(c5607a.m17343d()) || "6".equals(c5607a.m17343d())) {
            return false;
        }
        return m17767b(c5607a);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17751a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            return m17767b(aMapLocation);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m17767b(AMapLocation aMapLocation) {
        double longitude = aMapLocation.getLongitude();
        double latitude = aMapLocation.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m17759a(TelephonyManager telephonyManager) {
        String[] strArr;
        String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
        String[] strArr2 = {"0", "0"};
        if (!TextUtils.isEmpty(networkOperator) && TextUtils.isDigitsOnly(networkOperator) && networkOperator.length() > 4) {
            strArr2[0] = networkOperator.substring(0, 3);
            char[] charArray = networkOperator.substring(3).toCharArray();
            int i = 0;
            while (i < charArray.length && Character.isDigit(charArray[i])) {
                i++;
            }
            strArr2[1] = networkOperator.substring(3, i + 3);
        }
        try {
        } catch (Throwable th) {
            C5628b.m17647a(th, "Utils", "getMccMnc");
        }
        if (Integer.parseInt(strArr2[0]) == 0) {
            strArr2[0] = "0";
        }
        if ("0".equals(strArr2[0]) || "0".equals(strArr2[1])) {
            return ("0".equals(strArr2[0]) && "0".equals(strArr2[1]) && (strArr = f20899c) != null) ? strArr : strArr2;
        }
        f20899c = strArr2;
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static long m17741a() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public static long m17762b() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17748a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (m17771c() < 17) {
                return m17778d(context, "android.provider.Settings$System");
            }
            return m17778d(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m17778d(Context context, String str) throws Throwable {
        return ((Integer) C5631e.m17687a(str, "getInt", new Object[]{context.getContentResolver(), ((String) C5631e.m17686a(str, "AIRPLANE_MODE_ON")).toString()}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static float m17739a(double[] dArr) {
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    /* JADX INFO: renamed from: a */
    public static float m17737a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        return m17739a(new double[]{aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation2.getLatitude(), aMapLocation2.getLongitude()});
    }

    /* JADX INFO: renamed from: a */
    public static float m17738a(DPoint dPoint, DPoint dPoint2) {
        return m17739a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), dPoint2.getLatitude(), dPoint2.getLongitude()});
    }

    /* JADX INFO: renamed from: a */
    public static Object m17742a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Utils", "getServ");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m17771c() {
        int i = f20898b;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return C5631e.m17689b("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return 0;
            }
        } catch (Throwable unused2) {
            return Integer.parseInt(C5631e.m17686a("android.os.Build$VERSION", "SDK").toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17758a(byte[] bArr) {
        return C3957fs.m4542b(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m17764b(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(C5628b.f20865j)) {
            return C5628b.f20865j;
        }
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(C3945fg.m4290c(context), 64);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(C5628b.f20866k)) {
                C5628b.f20866k = null;
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "Utils", "getAppName");
        }
        StringBuilder sb = new StringBuilder();
        if (packageInfo != null) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            CharSequence charSequenceLoadLabel = applicationInfo != null ? applicationInfo.loadLabel(context.getPackageManager()) : null;
            if (charSequenceLoadLabel != null) {
                sb.append(charSequenceLoadLabel.toString());
            }
            if (!TextUtils.isEmpty(packageInfo.versionName)) {
                sb.append(packageInfo.versionName);
            }
        }
        String strM4290c = C3945fg.m4290c(context);
        if (!TextUtils.isEmpty(strM4290c)) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(strM4290c);
        }
        if (!TextUtils.isEmpty(C5628b.f20866k)) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(C5628b.f20866k);
        }
        String string = sb.toString();
        C5628b.f20865j = string;
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static NetworkInfo m17772c(Context context) {
        try {
            return C3948fj.m4423o(context);
        } catch (Throwable th) {
            C5628b.m17647a(th, "Utils", "getNetWorkInfo");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m17776d() {
        return new Random().nextInt(65536) - 32768;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17755a(JSONObject jSONObject, String str) {
        return C3957fs.m4535a(jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17753a(String str) {
        return (TextUtils.isEmpty(str) || C3775c.f5562a.equals(str) || "02:00:00:00:00:00".equals(str) || str.contains(" :")) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static String m17780e() {
        try {
            return C3949fk.m4446b("S128DF1572465B890OE3F7A13167KLEI".getBytes("UTF-8")).substring(20);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m17740a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17777d(Context context) {
        try {
            NetworkInfo networkInfoM17772c = m17772c(context);
            if (networkInfoM17772c != null) {
                if (networkInfoM17772c.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m17745a(Context context, TelephonyManager telephonyManager) {
        int networkType = 0;
        if (telephonyManager != null) {
            try {
                if (context.getApplicationInfo().targetSdkVersion < 29 && Build.VERSION.SDK_INT < 30) {
                    networkType = telephonyManager.getNetworkType();
                }
            } catch (Throwable unused) {
            }
        }
        switch (networkType) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHRPD";
            case 15:
                return "HSPAP";
            default:
                return "UNKWN";
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17757a(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17756a(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & 255);
        bArr[1] = (byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m17744a(long j, String str) {
        SimpleDateFormat simpleDateFormat;
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        SimpleDateFormat simpleDateFormat2 = null;
        try {
            simpleDateFormat = new SimpleDateFormat(str, Locale.CHINA);
            try {
                simpleDateFormat.applyPattern(str);
            } catch (Throwable th) {
                th = th;
                simpleDateFormat2 = simpleDateFormat;
                C5628b.m17647a(th, "Utils", "formatUTC");
                simpleDateFormat = simpleDateFormat2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (j <= 0) {
            j = m17741a();
        }
        return simpleDateFormat == null ? "NULL" : simpleDateFormat.format(Long.valueOf(j));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m17768b(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static double m17735a(double d) {
        return m17760b(d);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: a */
    public static java.lang.String m17743a(int r1) {
        /*
            r0 = 33
            if (r1 == r0) goto L43
            java.lang.String r0 = "其他错误"
            switch(r1) {
                case 0: goto L40;
                case 1: goto L3d;
                case 2: goto L3a;
                case 3: goto L37;
                case 4: goto L34;
                case 5: goto L31;
                case 6: goto L2e;
                case 7: goto L2b;
                case 8: goto L45;
                case 9: goto L28;
                case 10: goto L25;
                case 11: goto L22;
                case 12: goto L1f;
                case 13: goto L1c;
                case 14: goto L19;
                case 15: goto L16;
                default: goto L9;
            }
        L9:
            switch(r1) {
                case 18: goto L13;
                case 19: goto L10;
                case 20: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L45
        Ld:
            java.lang.String r0 = "模糊定位失败，具体可查看错误信息/详细信息描述"
            goto L45
        L10:
            java.lang.String r0 = "定位失败，没有检查到SIM卡，并且关闭了WIFI开关，请打开WIFI开关或者插入SIM卡"
            goto L45
        L13:
            java.lang.String r0 = "定位失败，飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关"
            goto L45
        L16:
            java.lang.String r0 = "当前返回位置为模拟软件返回，请关闭模拟软件，或者在option中设置允许模拟"
            goto L45
        L19:
            java.lang.String r0 = "GPS 定位失败，由于设备当前 GPS 状态差,建议持设备到相对开阔的露天场所再次尝试"
            goto L45
        L1c:
            java.lang.String r0 = "网络定位失败，请检查设备是否插入sim卡，是否开启移动网络或开启了wifi模块"
            goto L45
        L1f:
            java.lang.String r0 = "缺少定位权限"
            goto L45
        L22:
            java.lang.String r0 = "错误的基站信息，请检查是否插入SIM卡"
            goto L45
        L25:
            java.lang.String r0 = "定位服务启动失败"
            goto L45
        L28:
            java.lang.String r0 = "初始化异常"
            goto L45
        L2b:
            java.lang.String r0 = "KEY错误"
            goto L45
        L2e:
            java.lang.String r0 = "定位结果错误"
            goto L45
        L31:
            java.lang.String r0 = "解析数据异常"
            goto L45
        L34:
            java.lang.String r0 = "网络连接异常"
            goto L45
        L37:
            java.lang.String r0 = "请求参数获取出现异常"
            goto L45
        L3a:
            java.lang.String r0 = "WIFI信息不足"
            goto L45
        L3d:
            java.lang.String r0 = "重要参数为空"
            goto L45
        L40:
            java.lang.String r0 = "success"
            goto L45
        L43:
            java.lang.String r0 = "补偿定位失败，未命中缓存"
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.utils.C5635i.m17743a(int):java.lang.String");
    }

    /* JADX INFO: renamed from: b */
    public static int m17761b(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            i |= (bArr[i2] & 255) << ((1 - i2) * 8);
        }
        return i;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17781e(Context context) {
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            Application application = (Application) context;
            for (String str : C5602b.f20487F) {
                if (C5631e.m17688b(application.getBaseContext(), "checkSelfPermission", str) != 0) {
                    return false;
                }
            }
        } else {
            for (String str2 : C5602b.f20487F) {
                if (context.checkCallingOrSelfPermission(str2) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m17783f(Context context) {
        if (context.getApplicationInfo().targetSdkVersion < 29 || Build.VERSION.SDK_INT < 29) {
            return true;
        }
        try {
            return C5631e.m17688b(((Application) context).getBaseContext(), "checkSelfPermission", C5602b.f20488G) == 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17750a(Location location, int i) {
        try {
            if (location.isFromMockProvider()) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            Bundle extras = location.getExtras();
            if (extras != null && extras.getInt("satellites") > 0) {
                if (i == 0 && location.getAltitude() == 0.0d && location.getBearing() == 0.0f) {
                    if (location.getSpeed() == 0.0f) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17749a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = "2.0.201501131131".replace(".", "");
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*) as c"}, "type = 'table' AND name = '" + str.trim() + strReplace + DXBindingXConstant.SINGLE_QUOTE, null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.getInt(0) > 0) {
                                    z = true;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return z;
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            if (cursorQuery == null) {
                return true;
            }
            cursorQuery.close();
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17754a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList<String> arrayListM17765b = m17765b(str);
            String[] strArrSplit = str2.toString().split("#");
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                if (strArrSplit[i3].contains(",nb") || strArrSplit[i3].contains(",access")) {
                    i++;
                    if (arrayListM17765b.contains(strArrSplit[i3])) {
                        i2++;
                    }
                }
            }
            if (i2 * 2 >= ((double) (arrayListM17765b.size() + i)) * 0.618d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<String> m17765b(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("#");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",nb") || strArrSplit[i].contains(",access")) {
                    arrayList.add(strArrSplit[i]);
                }
            }
        }
        return arrayList;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public static boolean m17785g(Context context) {
        boolean zIsWifiEnabled;
        if (context == null) {
            return true;
        }
        if (f20897a == null) {
            f20897a = (WifiManager) m17742a(context, UtilityImpl.NET_TYPE_WIFI);
        }
        if (m17774c(context, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
            zIsWifiEnabled = f20897a.isWifiEnabled();
            if (zIsWifiEnabled && m17771c() > 17) {
                try {
                    return "true".equals(String.valueOf(C5631e.m17685a(f20897a, "isScanAlwaysAvailable", new Object[0])));
                } catch (Throwable unused) {
                    return zIsWifiEnabled;
                }
            }
        }
        C5628b.m17647a(new Exception("n_aws"), "OPENSDK_UTS", "iwfal_n_aws");
        zIsWifiEnabled = false;
        return zIsWifiEnabled ? zIsWifiEnabled : zIsWifiEnabled;
    }

    /* JADX INFO: renamed from: h */
    public static String m17786h(Context context) {
        NetworkInfo networkInfoM17772c = m17772c(context);
        if (networkInfoM17772c == null || !networkInfoM17772c.isConnectedOrConnecting()) {
            return "DISCONNECTED";
        }
        int type = networkInfoM17772c.getType();
        if (type == 1) {
            return "WIFI";
        }
        if (type != 0) {
            return "UNKNOWN";
        }
        String subtypeName = networkInfoM17772c.getSubtypeName();
        switch (networkInfoM17772c.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
                return "4G";
            default:
                if (!"GSM".equalsIgnoreCase(subtypeName)) {
                    return ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) ? "3G" : subtypeName;
                }
                break;
        }
        return "2G";
    }

    /* JADX INFO: renamed from: i */
    public static String m17788i(Context context) {
        String strM4404d = C3948fj.m4404d();
        if (TextUtils.isEmpty(strM4404d) || strM4404d.equals(C3775c.f5562a)) {
            strM4404d = C5634h.m17726a(context);
        }
        return TextUtils.isEmpty(strM4404d) ? C3775c.f5562a : strM4404d;
    }

    /* JADX INFO: renamed from: c */
    public static double m17770c(String str) throws NumberFormatException {
        return Double.parseDouble(str);
    }

    /* JADX INFO: renamed from: d */
    public static float m17775d(String str) throws NumberFormatException {
        return Float.parseFloat(str);
    }

    /* JADX INFO: renamed from: e */
    public static int m17779e(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    /* JADX INFO: renamed from: f */
    public static int m17782f(String str) throws NumberFormatException {
        return Integer.parseInt(str, 16);
    }

    /* JADX INFO: renamed from: g */
    public static byte m17784g(String str) throws NumberFormatException {
        return Byte.parseByte(str);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m17789j(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m17790k(Context context) {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.amap.api.location.APSService"), 128);
        } catch (Throwable unused) {
            serviceInfo = null;
        }
        return serviceInfo != null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m17766b(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(str, 256);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m17746a(File file) {
        FileInputStream fileInputStreamM17763b;
        InputStreamReader inputStreamReader;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStreamM17763b = m17763b(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStreamM17763b, Charset.defaultCharset());
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                arrayList.add(line);
                            } catch (Throwable unused) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStreamM17763b != null) {
                                    fileInputStreamM17763b.close();
                                }
                            }
                        }
                        bufferedReader2.close();
                        inputStreamReader.close();
                        if (fileInputStreamM17763b != null) {
                            fileInputStreamM17763b.close();
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    inputStreamReader = null;
                }
            } catch (Throwable unused4) {
                fileInputStreamM17763b = null;
                inputStreamReader = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static FileInputStream m17763b(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canRead()) {
                throw new IOException("File '" + file + "' cannot be read");
            }
            return new FileInputStream(file);
        }
        throw new FileNotFoundException("File '" + file + "' does not exist");
    }

    /* JADX INFO: renamed from: a */
    public static void m17747a(File file, String str) {
        FileOutputStream fileOutputStreamM17773c = null;
        try {
            try {
                fileOutputStreamM17773c = m17773c(file);
                if (str != null) {
                    fileOutputStreamM17773c.write(str.getBytes());
                }
                if (fileOutputStreamM17773c != null) {
                    try {
                        fileOutputStreamM17773c.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileOutputStreamM17773c != null) {
                    try {
                        fileOutputStreamM17773c.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            if (fileOutputStreamM17773c != null) {
                try {
                    fileOutputStreamM17773c.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private static FileOutputStream m17773c(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        } else {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    throw new IOException("Directory '" + parentFile + "' could not be created");
                }
                file.createNewFile();
            }
        }
        return new FileOutputStream(file, false);
    }

    /* JADX INFO: renamed from: l */
    public static String m17791l(Context context) {
        if (f20900d == null) {
            f20900d = C5617a.m17506a("MD5", C3945fg.m4290c(context));
        }
        return f20900d;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m17792m(Context context) {
        try {
            if (!m17794o(context)) {
                if (!m17793n(context)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    private static boolean m17793n(Context context) {
        return m17787h("vivo") && m17795p(context) && m17796q(context);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m17794o(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 31 || context == null || context.checkSelfPermission(C12995g.f54646g) == 0) {
                return false;
            }
            return context.checkSelfPermission(C12995g.f54647h) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17774c(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return context.checkSelfPermission(C3957fs.m4543c(str)) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    private static boolean m17795p(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            int i2 = context.getApplicationInfo().targetSdkVersion;
            return ((i == 30) && (i2 >= 23)) || ((i == 31) && (i2 <= 30 && i2 >= 23));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m17787h(String str) {
        try {
            String str2 = Build.MANUFACTURER;
            String str3 = Build.BRAND;
            if (!str2.equalsIgnoreCase(str)) {
                if (!str3.toLowerCase().contains(str)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private static boolean m17796q(Context context) {
        Cursor cursorQuery;
        boolean z;
        boolean z2 = false;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{"package_name", "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            z = false;
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    if (cursorQuery.getString(0) != null && cursorQuery.getInt(1) == 1) {
                        z = true;
                    }
                } catch (Throwable unused) {
                    z2 = z;
                    z = z2;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return z;
    }
}
