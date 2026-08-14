package com.byazt.p505ln;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.accs.utl.UtilityImpl;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.ln.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 181})
public class C8816jq {

    /* JADX INFO: renamed from: vf */
    public static final Map<InterfaceC7652t, Object> f39100vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f39098a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public static final Object f39099t = new Object();

    /* JADX INFO: renamed from: vf */
    public static boolean m41021vf(Context context) {
        return m41020t(context) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m41016a(Context context) {
        int iM41020t = m41020t(context);
        if (iM41020t == 1) {
            return 0;
        }
        if (iM41020t == 4) {
            return 1;
        }
        if (iM41020t == 5) {
            return 4;
        }
        if (iM41020t != 6) {
            return iM41020t;
        }
        return 6;
    }

    /* JADX INFO: renamed from: t */
    public static int m41020t(Context context) {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRealNetworkType(60000L);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m41017dt(Context context) {
        return m41020t(context) == 4;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m41018i(Context context) {
        return m41020t(context) == 5;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m41023w(Context context) {
        return m41020t(context) == 6;
    }

    /* JADX INFO: renamed from: mj */
    public static String m41019mj(Context context) {
        int iM41020t = m41020t(context);
        if (iM41020t == 2) {
            return UtilityImpl.NET_TYPE_2G;
        }
        if (iM41020t == 3) {
            return UtilityImpl.NET_TYPE_3G;
        }
        if (iM41020t == 4) {
            return UtilityImpl.NET_TYPE_WIFI;
        }
        if (iM41020t == 5) {
            return UtilityImpl.NET_TYPE_4G;
        }
        if (iM41020t == 6) {
            return "5g";
        }
        return "mobile";
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41022vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
