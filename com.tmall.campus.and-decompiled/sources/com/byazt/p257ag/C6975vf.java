package com.byazt.p257ag;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.byazt.p441in.C8386w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ag.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 155, 16})
public class C6975vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C6975vf f28203vf;

    /* JADX INFO: renamed from: a */
    public volatile int f28204a;

    /* JADX INFO: renamed from: dt */
    public volatile int f28205dt = -1;

    /* JADX INFO: renamed from: i */
    public TelephonyManager f28206i;

    /* JADX INFO: renamed from: t */
    public ConnectivityManager f28207t;

    public C6975vf() {
        this.f28207t = null;
        this.f28206i = null;
        Context contextM38397t = C8386w.m38397t();
        if (contextM38397t != null) {
            this.f28207t = (ConnectivityManager) contextM38397t.getSystemService("connectivity");
            this.f28206i = (TelephonyManager) contextM38397t.getSystemService("phone");
        }
        m26698vf((int) (((C6973i.m26679vf().m26684t() / 1000) / 60) / 60));
    }

    /* JADX INFO: renamed from: vf */
    public static C6975vf m26691vf() {
        if (f28203vf == null) {
            synchronized (C6975vf.class) {
                try {
                    if (f28203vf == null) {
                        f28203vf = new C6975vf();
                    }
                } finally {
                }
            }
        }
        return f28203vf;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m26692vf(ConnectivityManager connectivityManager) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m26698vf(int i) {
        if (i <= 0) {
            this.f28204a = 1;
        } else if (i > 168) {
            this.f28204a = 168;
        } else {
            this.f28204a = i;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public int[] m26694a() {
        int[] iArr = new int[this.f28204a];
        LinkedList<JSONObject> linkedListM26655vf = C6971a.m26652vf().m26655vf("sp_net");
        if (linkedListM26655vf != null && !linkedListM26655vf.isEmpty()) {
            int iOptLong = (int) (((linkedListM26655vf.get(linkedListM26655vf.size() - 1).optLong("t", 0L) / 1000) / 60) / 60);
            for (JSONObject jSONObject : linkedListM26655vf) {
                long jOptLong = jSONObject.optLong("t", 0L);
                int iOptInt = jSONObject.optInt("val", 0);
                int i = iOptLong - ((int) (((jOptLong / 1000) / 60) / 60));
                if (i >= 0 && i < this.f28204a) {
                    iArr[i] = iOptInt;
                }
            }
        }
        return iArr;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public int[] m26697t() {
        int[] iArr = new int[this.f28204a];
        LinkedList<JSONObject> linkedListM26655vf = C6971a.m26652vf().m26655vf("sp_screen");
        if (linkedListM26655vf != null && linkedListM26655vf.size() > 0) {
            int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 1000) / 60) / 60);
            for (JSONObject jSONObject : linkedListM26655vf) {
                long jOptLong = jSONObject.optLong("t", 0L);
                int iOptInt = jSONObject.optInt("val", 0);
                int i = iCurrentTimeMillis - ((int) (((jOptLong / 1000) / 60) / 60));
                if (i >= 0 && i < this.f28204a) {
                    iArr[i] = iOptInt;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: dt */
    public int m26695dt() {
        this.f28205dt = m26693w();
        return this.f28205dt;
    }

    /* JADX INFO: renamed from: w */
    private int m26693w() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.f28207t;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || (activeNetwork = this.f28207t.getActiveNetwork()) == null || (networkCapabilities = this.f28207t.getNetworkCapabilities(activeNetwork)) == null) {
                return 0;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(0);
            boolean zHasTransport2 = networkCapabilities.hasTransport(1);
            if (m26692vf(this.f28207t) && zHasTransport2) {
                return 3;
            }
            if (zHasTransport2) {
                return 1;
            }
            return zHasTransport ? 2 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: i */
    public int m26696i() {
        TelephonyManager telephonyManager = this.f28206i;
        if (telephonyManager != null) {
            return telephonyManager.getSimState();
        }
        return -1;
    }
}
