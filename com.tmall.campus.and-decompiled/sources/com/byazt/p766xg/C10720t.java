package com.byazt.p766xg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p765xf.InterfaceC10701t;
import com.byazt.p765xf.InterfaceC10702vf;
import com.taobao.accs.utl.UtilityImpl;
import com.ubixnow.ooooo.o0O0o;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xg.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 15})
public class C10720t {

    /* JADX INFO: renamed from: a */
    public static volatile String f49069a;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f49070c;

    /* JADX INFO: renamed from: cp */
    public static volatile boolean f49071cp;

    /* JADX INFO: renamed from: cz */
    public static volatile boolean f49072cz;

    /* JADX INFO: renamed from: dt */
    public static volatile String f49073dt;

    /* JADX INFO: renamed from: e */
    public static volatile boolean f49074e;

    /* JADX INFO: renamed from: fo */
    public static volatile String f49075fo;

    /* JADX INFO: renamed from: g */
    public static volatile String f49076g;

    /* JADX INFO: renamed from: gn */
    public static volatile WifiManager f49077gn;

    /* JADX INFO: renamed from: h */
    public static volatile String f49078h;

    /* JADX INFO: renamed from: jq */
    public static volatile boolean f49080jq;

    /* JADX INFO: renamed from: ju */
    public static volatile String f49081ju;

    /* JADX INFO: renamed from: l */
    public static volatile String f49082l;

    /* JADX INFO: renamed from: mg */
    public static volatile TelephonyManager f49084mg;

    /* JADX INFO: renamed from: n */
    public static volatile WifiInfo f49086n;

    /* JADX INFO: renamed from: ot */
    public static volatile boolean f49087ot;

    /* JADX INFO: renamed from: p */
    public static volatile boolean f49088p;

    /* JADX INFO: renamed from: pw */
    public static volatile boolean f49089pw;

    /* JADX INFO: renamed from: qa */
    public static volatile boolean f49090qa;

    /* JADX INFO: renamed from: t */
    public static volatile String f49091t;

    /* JADX INFO: renamed from: td */
    public static volatile long f49092td;

    /* JADX INFO: renamed from: tn */
    public static volatile boolean f49093tn;

    /* JADX INFO: renamed from: vf */
    public static String f49094vf;

    /* JADX INFO: renamed from: w */
    public static volatile String f49095w;

    /* JADX INFO: renamed from: ww */
    public static volatile String f49096ww;

    /* JADX INFO: renamed from: yz */
    public static volatile boolean f49098yz;

    /* JADX INFO: renamed from: z */
    public static volatile String f49099z;

    /* JADX INFO: renamed from: i */
    public static AtomicBoolean f49079i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public static volatile String f49085mj = "";

    /* JADX INFO: renamed from: y */
    public static volatile boolean f49097y = true;

    /* JADX INFO: renamed from: lg */
    public static volatile String f49083lg = null;

    /* JADX INFO: renamed from: vf */
    public static TelephonyManager m52643vf(Context context) {
        if (f49084mg != null) {
            return f49084mg;
        }
        synchronized (C10720t.class) {
            try {
                if (f49084mg != null) {
                    return f49084mg;
                }
                f49084mg = (TelephonyManager) context.getSystemService("phone");
                return f49084mg;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private static WifiManager m52628dt(Context context) {
        if (f49077gn != null) {
            return f49077gn;
        }
        synchronized (C10720t.class) {
            try {
                if (f49077gn != null) {
                    return f49077gn;
                }
                f49077gn = (WifiManager) context.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI);
                return f49077gn;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static WifiInfo m52642vf(InterfaceC9827vf interfaceC9827vf, Context context) {
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (customController != null && (!customController.isCanUseWifiState() || !customController.isCanUseLocation())) {
            return f49086n;
        }
        if (f49086n != null) {
            return f49086n;
        }
        synchronized (C10720t.class) {
            try {
                if (f49086n != null) {
                    return f49086n;
                }
                WifiManager wifiManagerM52628dt = m52628dt(context);
                if (wifiManagerM52628dt == null) {
                    return f49086n;
                }
                f49086n = wifiManagerM52628dt.getConnectionInfo();
                return f49086n;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52647vf(Boolean bool, InterfaceC9827vf interfaceC9827vf, Context context) {
        if (!TextUtils.isEmpty(f49069a)) {
            return f49069a;
        }
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (bool == null) {
            return m52646vf(customController, customController != null && customController.isCanUsePhoneState(), context);
        }
        if (f49090qa) {
            return f49069a;
        }
        return m52646vf(customController, bool.booleanValue(), context);
    }

    /* JADX INFO: renamed from: vf */
    private static String m52646vf(InterfaceC10702vf interfaceC10702vf, boolean z, Context context) {
        if (interfaceC10702vf != null && !z) {
            String devImei = interfaceC10702vf.getDevImei();
            f49069a = devImei;
            return devImei;
        }
        if (f49090qa) {
            return f49069a;
        }
        m52634i(context);
        return f49069a;
    }

    /* JADX INFO: renamed from: i */
    private static void m52634i(Context context) {
        synchronized (C10720t.class) {
            try {
                if (f49090qa) {
                    return;
                }
                if (f49072cz) {
                    return;
                }
                if (C10715dt.m52592vf(context, "android.permission.READ_PHONE_STATE") == 0) {
                    f49072cz = true;
                    TelephonyManager telephonyManagerM52643vf = m52643vf(context);
                    if (telephonyManagerM52643vf == null) {
                        return;
                    }
                    try {
                        f49069a = telephonyManagerM52643vf.getImei();
                    } catch (Throwable unused) {
                    }
                    f49090qa = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m52626a(Boolean bool, InterfaceC9827vf interfaceC9827vf, Context context) {
        if (!TextUtils.isEmpty(f49095w)) {
            return f49095w;
        }
        if (bool == null) {
            InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
            if (customController != null && !customController.isCanUsePhoneState()) {
                return null;
            }
        } else {
            if (f49070c || f49072cz) {
                return f49095w;
            }
            if (!bool.booleanValue()) {
                return null;
            }
        }
        return m52652w(context);
    }

    /* JADX INFO: renamed from: w */
    private static String m52652w(Context context) {
        if (f49070c) {
            return f49095w;
        }
        synchronized (C10720t.class) {
            try {
                if (f49070c) {
                    return f49095w;
                }
                if (f49072cz) {
                    return f49069a;
                }
                TelephonyManager telephonyManagerM52643vf = m52643vf(context);
                if (telephonyManagerM52643vf == null) {
                    return f49095w;
                }
                try {
                    f49095w = telephonyManagerM52643vf.getSubscriberId();
                } catch (Throwable unused) {
                }
                f49070c = true;
                return f49095w;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m52641t(Boolean bool, InterfaceC9827vf interfaceC9827vf, Context context) {
        if (!TextUtils.isEmpty(f49091t)) {
            return f49091t;
        }
        if (bool == null) {
            InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
            if (customController != null && (!customController.isCanUseWifiState() || !customController.isCanUseLocation())) {
                return null;
            }
        } else {
            if (f49080jq) {
                return f49091t;
            }
            if (bool.booleanValue()) {
                return null;
            }
        }
        return m52631fo(interfaceC9827vf, context);
    }

    /* JADX INFO: renamed from: fo */
    private static String m52631fo(InterfaceC9827vf interfaceC9827vf, Context context) {
        WifiInfo wifiInfoM52642vf;
        if (f49080jq) {
            return f49091t;
        }
        synchronized (C10720t.class) {
            if (f49080jq) {
                return f49091t;
            }
            try {
                wifiInfoM52642vf = m52642vf(interfaceC9827vf, context);
            } catch (Throwable unused) {
            }
            if (wifiInfoM52642vf == null) {
                return f49091t;
            }
            f49091t = wifiInfoM52642vf.getSSID();
            f49080jq = true;
            return f49091t;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m52630dt(Boolean bool, InterfaceC9827vf interfaceC9827vf, Context context) {
        if (!TextUtils.isEmpty(f49073dt)) {
            return f49073dt;
        }
        if (bool == null) {
            InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
            if (customController != null && (!customController.isCanUseWifiState() || !customController.isCanUseLocation())) {
                return null;
            }
        } else {
            if (f49093tn) {
                return f49073dt;
            }
            if (bool.booleanValue()) {
                return null;
            }
        }
        return m52655z(interfaceC9827vf, context);
    }

    /* JADX INFO: renamed from: a */
    public static String m52624a(final InterfaceC9827vf interfaceC9827vf, final Context context) {
        if (!TextUtils.isEmpty(f49073dt) || f49093tn) {
            return f49073dt;
        }
        if (f49079i.get()) {
            return null;
        }
        f49079i.set(true);
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("") { // from class: com.byazt.xg.t.1
            @Override // java.lang.Runnable
            public void run() {
                C10720t.m52630dt(null, interfaceC9827vf, context);
                C10720t.f49079i.set(false);
            }
        });
        return null;
    }

    /* JADX INFO: renamed from: z */
    private static String m52655z(InterfaceC9827vf interfaceC9827vf, Context context) {
        if (f49093tn) {
            return f49073dt;
        }
        synchronized (C10720t.class) {
            try {
                if (f49093tn) {
                    return f49073dt;
                }
                f49073dt = m52639t(interfaceC9827vf, context);
                f49093tn = true;
                return f49073dt;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52645vf(InterfaceC9827vf interfaceC9827vf) {
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (customController != null && !customController.isCanUsePhoneState()) {
            return null;
        }
        if (!TextUtils.isEmpty(f49078h)) {
            return f49078h;
        }
        if (f49074e) {
            return f49078h;
        }
        synchronized (C10720t.class) {
            try {
                if (f49074e) {
                    return f49078h;
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    try {
                        f49078h = Build.getSerial();
                    } catch (Throwable unused) {
                    }
                } else {
                    f49078h = Build.SERIAL;
                }
                f49074e = true;
                return f49078h;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m52639t(InterfaceC9827vf interfaceC9827vf, Context context) {
        try {
            WifiInfo wifiInfoM52642vf = m52642vf(interfaceC9827vf, context);
            if (wifiInfoM52642vf == null) {
                return "02:00:00:00:00:00";
            }
            String bssid = wifiInfoM52642vf.getBSSID();
            return TextUtils.isEmpty(bssid) ? "02:00:00:00:00:00" : bssid;
        } catch (Throwable unused) {
            return "02:00:00:00:00:00";
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m52629dt(InterfaceC9827vf interfaceC9827vf, Context context) {
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (customController != null && !customController.isCanUsePhoneState()) {
            return "";
        }
        if (!TextUtils.isEmpty(f49085mj)) {
            return f49085mj;
        }
        if (f49087ot) {
            return f49085mj;
        }
        synchronized (C10720t.class) {
            try {
                if (f49087ot) {
                    return f49085mj;
                }
                TelephonyManager telephonyManagerM52643vf = m52643vf(context);
                if (telephonyManagerM52643vf == null) {
                    return f49085mj;
                }
                try {
                    f49085mj = telephonyManagerM52643vf.getSimOperator();
                } catch (Throwable unused) {
                }
                f49087ot = true;
                return f49085mj;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52627a(Context context) {
        if (f49071cp) {
            return f49097y;
        }
        synchronized (C10720t.class) {
            if (f49071cp) {
                return f49097y;
            }
            try {
                int simState = m52643vf(context).getSimState();
                if (1 == simState) {
                    f49097y = false;
                }
                if (simState == 0) {
                    f49097y = false;
                }
                f49071cp = true;
            } catch (Throwable unused) {
            }
            return f49097y;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m52633i(InterfaceC9827vf interfaceC9827vf, Context context) {
        try {
            m52635l(interfaceC9827vf, context);
            if (!TextUtils.isEmpty(f49076g)) {
                return f49076g;
            }
            if (!m52651vf(f49092td, 60000L)) {
                return f49096ww;
            }
            if (!m52627a(context)) {
                return null;
            }
            int i = context.getResources().getConfiguration().mcc;
            String strValueOf = i != 0 ? String.valueOf(i) : f49076g;
            f49096ww = strValueOf;
            f49092td = System.currentTimeMillis();
            return strValueOf;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m52653w(InterfaceC9827vf interfaceC9827vf, Context context) {
        m52635l(interfaceC9827vf, context);
        return f49075fo;
    }

    /* JADX INFO: renamed from: mj */
    public static String m52636mj(InterfaceC9827vf interfaceC9827vf, Context context) {
        m52635l(interfaceC9827vf, context);
        return f49099z;
    }

    /* JADX INFO: renamed from: y */
    public static String m52654y(InterfaceC9827vf interfaceC9827vf, Context context) {
        m52635l(interfaceC9827vf, context);
        return f49082l;
    }

    /* JADX INFO: renamed from: g */
    public static String m52632g(InterfaceC9827vf interfaceC9827vf, Context context) {
        m52635l(interfaceC9827vf, context);
        return f49081ju;
    }

    /* JADX INFO: renamed from: l */
    private static void m52635l(InterfaceC9827vf interfaceC9827vf, Context context) {
        String strM52629dt;
        String simOperatorName;
        String strSubstring;
        if (f49088p) {
            return;
        }
        synchronized (C10720t.class) {
            try {
                if (f49088p) {
                    return;
                }
                TelephonyManager telephonyManagerM52643vf = m52643vf(context);
                String strSubstring2 = null;
                try {
                    strM52629dt = telephonyManagerM52643vf.getNetworkOperator();
                } catch (Throwable unused) {
                    strM52629dt = null;
                }
                if (TextUtils.isEmpty(strM52629dt) || strM52629dt.length() < 5) {
                    strM52629dt = m52629dt(interfaceC9827vf, context);
                }
                try {
                    simOperatorName = telephonyManagerM52643vf.getSimOperatorName();
                } catch (Throwable unused2) {
                    simOperatorName = null;
                }
                if (TextUtils.isEmpty(strM52629dt) || strM52629dt.length() <= 4) {
                    strSubstring = null;
                } else {
                    strSubstring2 = strM52629dt.substring(0, 3);
                    strSubstring = strM52629dt.substring(3);
                }
                if (!TextUtils.isEmpty(strSubstring2)) {
                    f49076g = strSubstring2;
                }
                if (!TextUtils.isEmpty(strSubstring)) {
                    f49099z = strSubstring;
                }
                if (!TextUtils.isEmpty(simOperatorName)) {
                    f49081ju = simOperatorName;
                }
                try {
                    m52637mj(context);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
                f49088p = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private static synchronized void m52637mj(Context context) {
        String strValueOf;
        String strValueOf2;
        if (f49098yz) {
            return;
        }
        synchronized (C10720t.class) {
            f49098yz = true;
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
            if (subscriptionManager.getActiveSubscriptionInfoCount() < 2) {
                return;
            }
            List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList.size() < 2) {
                return;
            }
            for (int i = 0; i < 2; i++) {
                SubscriptionInfo subscriptionInfo = activeSubscriptionInfoList.get(i);
                if (Build.VERSION.SDK_INT >= 29) {
                    strValueOf = subscriptionInfo.getMccString();
                    strValueOf2 = subscriptionInfo.getMncString();
                } else {
                    strValueOf = String.valueOf(subscriptionInfo.getMcc());
                    strValueOf2 = String.valueOf(subscriptionInfo.getMnc());
                }
                if (i == 0) {
                    if (!TextUtils.isEmpty(strValueOf)) {
                        f49076g = strValueOf;
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        f49099z = strValueOf2;
                    }
                } else {
                    if (!TextUtils.isEmpty(strValueOf)) {
                        f49075fo = strValueOf;
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        f49082l = strValueOf2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    @SuppressLint({"TrulyRandom", "HardwareIds"})
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String m52638t(Context context) {
        String string = null;
        if (context == null) {
            return null;
        }
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            if (string.length() < 13) {
                string = "";
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: vf */
    private static void m52650vf(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        String strM52578vf = C10714a.m52578vf(interfaceC9827vf, z, i, interfaceC10701t);
        if (TextUtils.isEmpty(strM52578vf)) {
            strM52578vf = "DU:MM:YA:DD:RE:SS";
        }
        C10723y.m52699vf(o0O0o.o00Oo, strM52578vf, interfaceC9827vf, i);
        C10723y.m52699vf("new_mac_address", ((InterfaceC9809i) C9619dt.getService("armor_service")).encryptAESWithCBC(strM52578vf), interfaceC9827vf, i);
        f49083lg = strM52578vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52648vf(Boolean bool, InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        if (!TextUtils.isEmpty(f49083lg)) {
            return f49083lg;
        }
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (bool == null) {
            if (customController != null && !customController.isCanUseWifiState()) {
                return customController.getMacAddress();
            }
        } else {
            if (f49089pw) {
                return f49083lg;
            }
            if (customController != null && !bool.booleanValue()) {
                return customController.getMacAddress();
            }
        }
        return m52625a(interfaceC9827vf, z, i, interfaceC10701t);
    }

    /* JADX INFO: renamed from: a */
    private static String m52625a(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        if (f49089pw) {
            return f49083lg;
        }
        synchronized (C10720t.class) {
            try {
                if (f49089pw) {
                    return f49083lg;
                }
                f49083lg = m52640t(interfaceC9827vf, z, i, interfaceC10701t);
                f49089pw = true;
                return f49083lg;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m52640t(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        try {
            String strM52691a = C10723y.m52691a("new_mac_address", "", interfaceC9827vf);
            if (!TextUtils.isEmpty(strM52691a)) {
                JSONObject jSONObject = new JSONObject(strM52691a);
                long j = jSONObject.getLong("time");
                String strDecryptAESWithCBC = ((InterfaceC9809i) C9619dt.getService("armor_service")).decryptAESWithCBC(jSONObject.getString("value"));
                if (System.currentTimeMillis() - j <= 864000000) {
                    if (!TextUtils.isEmpty(strDecryptAESWithCBC)) {
                        return strDecryptAESWithCBC;
                    }
                }
            }
        } catch (Exception unused) {
        }
        m52650vf(interfaceC9827vf, z, i, interfaceC10701t);
        return f49083lg;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52651vf(long j, long j2) {
        return System.currentTimeMillis() - j > j2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52644vf(Context context, InterfaceC9827vf interfaceC9827vf) {
        TelephonyManager telephonyManagerM52643vf;
        try {
            InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
            if ((customController == null || customController.isCanUsePhoneState()) && (telephonyManagerM52643vf = m52643vf(context)) != null) {
                return telephonyManagerM52643vf.createForSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId()).getSimOperator();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
