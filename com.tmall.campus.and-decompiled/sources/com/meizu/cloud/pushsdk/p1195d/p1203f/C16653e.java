package com.meizu.cloud.pushsdk.p1195d.p1203f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.f.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16653e {

    /* JADX INFO: renamed from: a */
    public static final String f62026a = "e";

    /* JADX INFO: renamed from: a */
    public static long m72930a(String str) {
        long j;
        long j2 = 0;
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                j = 1;
            } else if (cCharAt <= 2047) {
                j = 2;
            } else {
                if (cCharAt >= 55296 && cCharAt <= 57343) {
                    j2 += 4;
                    i++;
                } else if (cCharAt < 65535) {
                    j = 3;
                } else {
                    j2 += 4;
                }
                i++;
            }
            j2 += j;
            i++;
        }
        return j2;
    }

    /* JADX INFO: renamed from: a */
    public static String m72931a() {
        return Long.toString(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m72932a(Map map) {
        return new JSONObject((Map<?, ?>) map);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72933a(long j, long j2, long j3) {
        return j > j2 - j3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72934a(Context context) {
        try {
            String str = f62026a;
            C16651c.m72926c(str, "Checking tracker internet connectivity.", new Object[0]);
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            C16651c.m72925b(str, "Tracker connection online: %s", Boolean.valueOf(z));
            return z;
        } catch (Exception e) {
            C16651c.m72924a(f62026a, "Security exception checking connection: %s", e.toString());
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m72935b() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m72936b(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return telephonyManager.getNetworkOperatorName();
            }
            return null;
        } catch (Exception e) {
            C16651c.m72924a(f62026a, "getCarrier: %s", e.toString());
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: c */
    public static Location m72937c(Context context) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager == null) {
                C16651c.m72924a(f62026a, "Location Manager is null.", new Object[0]);
                return null;
            }
            Criteria criteria = new Criteria();
            criteria.setPowerRequirement(1);
            criteria.setAccuracy(2);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider == null) {
                C16651c.m72924a(f62026a, "Location Manager provider is null.", new Object[0]);
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
            C16651c.m72925b(f62026a, "Location found: %s", lastKnownLocation);
            return lastKnownLocation;
        } catch (Exception e) {
            C16651c.m72924a(f62026a, "Failed to retrieve location: %s", e.toString());
            return null;
        }
    }
}
