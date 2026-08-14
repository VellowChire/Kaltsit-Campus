package com.byazt.p551nt;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.byazt.p420hs.C8157vf;
import com.byazt.p505ln.C8816jq;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11114cp;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.byazt.nt.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 193})
public class C9223cp {
    /* JADX INFO: renamed from: vf */
    private static int m43489vf(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                if (i == 5) {
                    return 4;
                }
                if (i != 6) {
                    return i;
                }
                return 5;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43490vf() {
        return ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid();
    }

    /* JADX INFO: renamed from: a */
    public static int m43484a() {
        return m43489vf(C8157vf.m36867l().m36875cp().mo49556t() ? C11114cp.m54301vf() : 0);
    }

    /* JADX INFO: renamed from: t */
    public static String m43487t() {
        return m43485a(C8157vf.m36867l().m36875cp().mo49556t() ? C11114cp.m54301vf() : 0);
    }

    /* JADX INFO: renamed from: a */
    private static String m43485a(int i) {
        if (i == 0) {
            return "unknown";
        }
        if (i == 2) {
            return UtilityImpl.NET_TYPE_2G;
        }
        if (i == 3) {
            return UtilityImpl.NET_TYPE_3G;
        }
        if (i == 4) {
            return UtilityImpl.NET_TYPE_WIFI;
        }
        if (i == 5) {
            return UtilityImpl.NET_TYPE_4G;
        }
        if (i == 6) {
            return "5g";
        }
        return "mobile";
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43491vf(Context context) {
        NetworkInfo[] allNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43486a(Context context) {
        return C8816jq.m41020t(context) == 3;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m43488t(Context context) {
        return C8816jq.m41020t(context) == 2;
    }
}
