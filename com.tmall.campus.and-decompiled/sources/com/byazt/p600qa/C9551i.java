package com.byazt.p600qa;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.login4android.qrcode.data.QrCodeData;

/* JADX INFO: renamed from: com.byazt.qa.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 73})
public class C9551i {
    /* JADX INFO: renamed from: vf */
    public static String m45791vf(Context context) {
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(context, "applog_net_cache.dat", 0);
        if (System.currentTimeMillis() - sharedPreferencesM42942a.getLong("start_mills", 0L) < QrCodeData.QR_CODE_VALID_PERIOD) {
            String string = sharedPreferencesM42942a.getString("access", null);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String strM45790a = m45790a(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesM42942a.edit();
        if (!TextUtils.isEmpty(strM45790a)) {
            editorEdit.putString("access", strM45790a);
        }
        editorEdit.putLong("start_mills", System.currentTimeMillis());
        editorEdit.apply();
        return strM45790a;
    }

    /* JADX INFO: renamed from: a */
    private static String m45790a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            C9549fo.m45783a(e);
            activeNetworkInfo = null;
        } catch (Throwable unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return null;
        }
        int type = activeNetworkInfo.getType();
        if (1 == type) {
            return UtilityImpl.NET_TYPE_WIFI;
        }
        if (type != 0) {
            return null;
        }
        switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
        }
        return null;
    }
}
