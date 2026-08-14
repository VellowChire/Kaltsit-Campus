package com.byazt.p766xg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.byazt.p350em.InterfaceC7651i;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.xg.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10717g {

    /* JADX INFO: renamed from: a */
    public static volatile int f49053a = -1;

    /* JADX INFO: renamed from: t */
    public static volatile int f49057t = 60000;

    /* JADX INFO: renamed from: vf */
    public static volatile long f49058vf;

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f49054dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static final Map<InterfaceC7652t, Object> f49055i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w */
    public static AtomicBoolean f49059w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mj */
    public static final Object f49056mj = new Object();

    /* JADX INFO: renamed from: y */
    public static InterfaceC7651i f49060y = null;

    /* JADX INFO: renamed from: vf */
    public static void m52615vf(InterfaceC7651i interfaceC7651i) {
        f49060y = interfaceC7651i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52617vf(InterfaceC7652t interfaceC7652t, Context context) {
        if (interfaceC7652t == null) {
            return;
        }
        if (!f49059w.get()) {
            try {
                context.registerReceiver(new vf(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                f49059w.set(true);
            } catch (Throwable unused) {
            }
        }
        f49055i.put(interfaceC7652t, f49056mj);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52616vf(InterfaceC7652t interfaceC7652t) {
        if (interfaceC7652t == null) {
            return;
        }
        f49055i.remove(interfaceC7652t);
    }

    /* JADX INFO: renamed from: vf */
    public static int m52612vf(Context context, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f49058vf + j <= jElapsedRealtime) {
            return m52603a(context);
        }
        if (f49053a == -1) {
            return m52603a(context);
        }
        if (jElapsedRealtime - f49058vf >= f49057t) {
            m52606a(context, (Intent) null, false, false);
        }
        return f49053a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m52603a(Context context) {
        f49053a = m52607t(context);
        f49058vf = SystemClock.elapsedRealtime();
        return f49053a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52606a(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            f49053a = 0;
        } else if (f49054dt.compareAndSet(false, true)) {
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.xg.g.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = C10717g.f49053a = z2 ? 0 : C10717g.m52603a(context);
                    if (z) {
                        C10717g.m52605a(context, intent, C10717g.f49053a, z2);
                    }
                    C10717g.f49054dt.set(false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52605a(Context context, Intent intent, int i, boolean z) {
        Map<InterfaceC7652t, Object> map = f49055i;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (InterfaceC7652t interfaceC7652t : map.keySet()) {
            if (interfaceC7652t != null) {
                interfaceC7652t.onNetworkChanged(context, intent, !z, i);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static int m52607t(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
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
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        InterfaceC7651i interfaceC7651i = f49060y;
                        return (interfaceC7651i == null || !interfaceC7651i.mo33163vf(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xg.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, 147})
    public static class vf extends BroadcastReceiver {
        private vf() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (C10717g.f49055i != null && C10717g.f49055i.size() > 0) {
                z = true;
            }
            C10717g.m52606a(context, intent, z, booleanExtra);
        }
    }
}
