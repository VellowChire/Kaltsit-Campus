package com.byazt.p766xg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.autonavi.aps.amapapi.restruct.e$$ExternalSyntheticApiModelOutline0;
import com.autonavi.aps.amapapi.restruct.e$$ExternalSyntheticApiModelOutline1;
import com.byazt.p350em.InterfaceC7652t;
import com.byazt.p421ht.C8160vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p765xf.InterfaceC10701t;
import com.byazt.p765xf.InterfaceC10702vf;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 2478})
public class DeviceInfoUtils {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f49015a = false;

    /* JADX INFO: renamed from: cz */
    public static volatile long f49016cz = 0;

    /* JADX INFO: renamed from: dt */
    public static volatile boolean f49017dt = false;

    /* JADX INFO: renamed from: fo */
    public static volatile String f49018fo = null;

    /* JADX INFO: renamed from: g */
    public static volatile String f49019g = null;

    /* JADX INFO: renamed from: i */
    public static volatile boolean f49021i = true;

    /* JADX INFO: renamed from: l */
    public static volatile long f49024l = 0;

    /* JADX INFO: renamed from: mj */
    public static volatile BroadcastReceiver f49026mj = null;

    /* JADX INFO: renamed from: t */
    public static volatile boolean f49028t = false;

    /* JADX INFO: renamed from: vf */
    public static volatile int f49029vf = -1;

    /* JADX INFO: renamed from: w */
    public static volatile BroadcastReceiver f49030w;

    /* JADX INFO: renamed from: y */
    public static volatile ContentObserver f49031y;

    /* JADX INFO: renamed from: z */
    public static volatile long f49032z;

    /* JADX INFO: renamed from: ju */
    public static AtomicInteger f49023ju = new AtomicInteger(-1);

    /* JADX INFO: renamed from: h */
    public static AtomicBoolean f49020h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lg */
    public static volatile long f49025lg = System.currentTimeMillis();

    /* JADX INFO: renamed from: qa */
    public static volatile float f49027qa = -2.0f;

    /* JADX INFO: renamed from: jq */
    public static long f49022jq = 0;

    /* JADX INFO: renamed from: vf */
    public static int m52558vf() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / BaseConstants.Time.HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    /* JADX INFO: renamed from: com.byazt.xg.DeviceInfoUtils$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, 1638})
    public static class C10713vf implements InterfaceC7652t {

        /* JADX INFO: renamed from: vf */
        public InterfaceC10701t f49038vf;

        public C10713vf(InterfaceC10701t interfaceC10701t) {
            this.f49038vf = interfaceC10701t;
        }

        @Override // com.byazt.p350em.InterfaceC7652t
        public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
            if (DeviceInfoUtils.f49023ju.get() == i) {
                return;
            }
            C8160vf.mIsNeedUpdateIp.set(true);
            DeviceInfoUtils.f49023ju.set(i);
            C10714a.f49043vf.set(true);
            DeviceInfoUtils.f49020h.set(true);
            InterfaceC9809i interfaceC9809i = (InterfaceC9809i) C9619dt.getService("armor_service");
            if (this.f49038vf.mo40090dt()) {
                return;
            }
            interfaceC9809i.updateNetworkStatus(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m52559vf(Context context, boolean z, InterfaceC9827vf interfaceC9827vf, int i) {
        if (f49029vf != -1) {
            return f49029vf;
        }
        if (z) {
            String strM52696vf = C10723y.m52696vf("dev06", 2592000000L, interfaceC9827vf);
            try {
                if (!TextUtils.isEmpty(strM52696vf)) {
                    f49029vf = Integer.parseInt(strM52696vf);
                }
            } catch (Exception unused) {
            }
            if (f49029vf != -1) {
                return f49029vf;
            }
        }
        if (m52551a(context)) {
            f49029vf = 3;
        } else if (m52564vf(context)) {
            f49029vf = 2;
        } else {
            f49029vf = 1;
        }
        if (z) {
            C10723y.m52699vf("dev06", String.valueOf(f49029vf), interfaceC9827vf, i);
        }
        return f49029vf;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52564vf(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52551a(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52562vf(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (f49015a) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                f49021i = powerManager.isScreenOn();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        try {
            f49030w = broadcastReceiver;
            context.getApplicationContext().registerReceiver(f49030w, intentFilter);
            f49015a = true;
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m52557t(Context context) {
        try {
            if (f49015a && f49030w != null) {
                context.getApplicationContext().unregisterReceiver(f49030w);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m52553dt(Context context) {
        try {
            if (f49028t && f49026mj != null) {
                context.getApplicationContext().unregisterReceiver(f49026mj);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m52554i(Context context) {
        if (f49017dt && f49031y != null) {
            context.getContentResolver().unregisterContentObserver(f49031y);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52563vf(long j, long j2) {
        return System.currentTimeMillis() - j > j2;
    }

    @InterfaceC10114vf(m49241vf = {0, 1, 317, 318})
    public static class ScreenStatusReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: vf */
        public InterfaceC10701t f49033vf;

        public ScreenStatusReceiver(InterfaceC10701t interfaceC10701t) {
            this.f49033vf = interfaceC10701t;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.xg.DeviceInfoUtils.ScreenStatusReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    ScreenStatusReceiver screenStatusReceiver = ScreenStatusReceiver.this;
                    screenStatusReceiver.m52572vf(intent, screenStatusReceiver.f49033vf.mo40090dt());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m52572vf(final Intent intent, boolean z) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceInfoUtils.f49021i = true;
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceInfoUtils.f49021i = false;
                if (z) {
                    return;
                }
                ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("updateScreenStatus") { // from class: com.byazt.xg.DeviceInfoUtils.ScreenStatusReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ((InterfaceC9809i) C9619dt.getService("armor_service")).updateScreenStatus(intent.getAction());
                    }
                });
                return;
            }
            if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceInfoUtils.f49025lg = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m52549a() {
        return f49025lg;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m52566w(Context context) {
        if (!f49021i && SystemClock.elapsedRealtime() - f49022jq >= 10000) {
            f49022jq = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null) {
                    f49021i = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return f49021i;
    }

    /* JADX INFO: renamed from: mj */
    public static float m52555mj(Context context) {
        if (f49027qa != -2.0f && !m52563vf(f49016cz, 30000L)) {
            return f49027qa;
        }
        int i = -1;
        if (context != null) {
            try {
                i = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            } catch (Throwable th) {
                C8826qa.m41125dt("DeviceInfoUtils", th.getMessage());
            }
        }
        if (i < 0) {
            f49027qa = -1.0f;
        } else {
            f49027qa = Math.round((i / 255.0f) * 10.0f) / 10.0f;
        }
        f49016cz = System.currentTimeMillis();
        return f49027qa;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52561vf(int i, InterfaceC9827vf interfaceC9827vf, Context context) {
        if (i == 0 && !TextUtils.isEmpty(f49019g) && !m52563vf(f49032z, 60000L)) {
            return f49019g;
        }
        if (i == 1 && !TextUtils.isEmpty(f49018fo) && !m52563vf(f49024l, 60000L)) {
            return f49018fo;
        }
        String strM52550a = m52550a(i, interfaceC9827vf, context);
        if (i == 0) {
            f49019g = strM52550a;
            f49032z = System.currentTimeMillis();
        } else if (i == 1) {
            f49018fo = strM52550a;
            f49024l = System.currentTimeMillis();
        }
        return strM52550a;
    }

    /* JADX INFO: renamed from: a */
    private static String m52550a(int i, InterfaceC9827vf interfaceC9827vf, Context context) {
        List<CellInfo> allCellInfo;
        int dbm;
        WifiInfo wifiInfoM52642vf;
        int iM41020t = C8816jq.m41020t(context);
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (iM41020t == 4) {
            if (i == 0) {
                try {
                    if (!customController.isCanUseWifiState() || (wifiInfoM52642vf = C10720t.m52642vf(interfaceC9827vf, context)) == null) {
                        return "unknown";
                    }
                    return wifiInfoM52642vf.getRssi() + "dBm";
                } catch (Throwable unused) {
                }
            }
            return "unknown";
        }
        if (customController.isCanUsePhoneState() && customController.isCanUseLocation() && i == 1) {
            try {
                if (C10720t.m52627a(context)) {
                    TelephonyManager telephonyManagerM52643vf = C10720t.m52643vf(context);
                    int i2 = Build.VERSION.SDK_INT;
                    if (telephonyManagerM52643vf == null || (allCellInfo = telephonyManagerM52643vf.getAllCellInfo()) == null) {
                        return "unknown";
                    }
                    CellInfo cellInfo = allCellInfo.get(0);
                    if (cellInfo instanceof CellInfoGsm) {
                        dbm = ((CellInfoGsm) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoCdma) {
                        dbm = ((CellInfoCdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoLte) {
                        dbm = ((CellInfoLte) cellInfo).getCellSignalStrength().getDbm();
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        dbm = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getDbm();
                    } else if (i2 >= 29 && e$$ExternalSyntheticApiModelOutline0.m17438m(cellInfo)) {
                        dbm = e$$ExternalSyntheticApiModelOutline1.m17439m(cellInfo).getCellSignalStrength().getDbm();
                    } else if (i2 >= 29 && DeviceInfoUtils$$ExternalSyntheticApiModelOutline0.m52567m(cellInfo)) {
                        dbm = DeviceInfoUtils$$ExternalSyntheticApiModelOutline1.m52568m(cellInfo).getCellSignalStrength().getDbm();
                    }
                    if (Integer.MIN_VALUE == dbm) {
                        return "unknown";
                    }
                    return dbm + "dBm";
                }
            } catch (Throwable unused2) {
            }
        }
        return "unknown";
    }
}
