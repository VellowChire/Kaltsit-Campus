package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.OctUtil;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.s */
/* JADX INFO: compiled from: UserEnvInfoUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17251s {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static void m75157a(Context context) {
        int iM75141b;
        int iM75141b2;
        if (context != null) {
            C17250r c17250rM75156a = C17250r.m75156a();
            try {
                byte b = -1;
                if (C17306q.m75560a().f64250e > 1) {
                    iM75141b = C17247o.m75141b(context, "net", -1);
                    iM75141b2 = C17247o.m75141b(context, "isp", -1);
                } else {
                    iM75141b = -1;
                    iM75141b2 = -1;
                }
                if (iM75141b == -1) {
                    C17091g.d dVarM75159c = m75159c(context);
                    c17250rM75156a.f63789a = dVarM75159c;
                    C17247o.m75138a(context, "net", Integer.valueOf(dVarM75159c.m74071a()));
                } else {
                    c17250rM75156a.f63789a = C17091g.d.m74070a(iM75141b);
                }
                if (iM75141b2 == -1 && C17306q.m75560a().f64254i) {
                    String strM75642a = OctUtil.m75641a().m75642a(context, 1001);
                    if (!TextUtils.isEmpty(strM75642a)) {
                        int iHashCode = strM75642a.hashCode();
                        if (iHashCode != 49679477) {
                            switch (iHashCode) {
                                case 49679470:
                                    if (strM75642a.equals("46000")) {
                                        b = 0;
                                    }
                                    break;
                                case 49679471:
                                    if (strM75642a.equals("46001")) {
                                        b = 3;
                                    }
                                    break;
                                case 49679472:
                                    if (strM75642a.equals("46002")) {
                                        b = 1;
                                    }
                                    break;
                                case 49679473:
                                    if (strM75642a.equals("46003")) {
                                        b = 4;
                                    }
                                    break;
                            }
                        } else if (strM75642a.equals("46007")) {
                            b = 2;
                        }
                        if (b == 0 || b == 1 || b == 2) {
                            c17250rM75156a.f63790b = C17091g.c.ISP_CN_MOBILE;
                        } else if (b == 3) {
                            c17250rM75156a.f63790b = C17091g.c.ISP_CN_UNICOM;
                        } else if (b == 4) {
                            c17250rM75156a.f63790b = C17091g.c.ISP_CN_TEL;
                        } else {
                            c17250rM75156a.f63790b = C17091g.c.ISP_OTHER;
                        }
                    } else {
                        c17250rM75156a.f63790b = C17091g.c.ISP_UNKNOWN;
                    }
                    C17247o.m75138a(context, "isp", Integer.valueOf(c17250rM75156a.f63790b.m74069a()));
                } else {
                    c17250rM75156a.f63790b = C17091g.c.m74068a(iM75141b2);
                }
            } catch (Throwable th) {
                C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            }
            c17250rM75156a.f63791c = "0.0.0.0";
        }
    }

    /* JADX INFO: renamed from: c */
    private static C17091g.d m75159c(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager != null ? connectivityManager.getNetworkInfo(1) : null;
        if (networkInfo != null && networkInfo.isConnected()) {
            return C17091g.d.NET_WIFI;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return C17091g.d.NET_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return C17091g.d.NET_3G;
                    case 13:
                        return C17091g.d.NET_4G;
                    default:
                        return C17091g.d.NET_OTHER;
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
        return C17091g.d.NET_UNKNOWN;
    }

    /* JADX INFO: renamed from: b */
    public static String m75158b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }
}
