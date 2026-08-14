package com.byazt.p817zn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ckr.C7388vf;
import com.byazt.cxp.C7461dt;
import com.byazt.efs.C7629vf;
import com.byazt.mad.C8890a;
import com.byazt.p301ch.C7344a;
import com.byazt.p349el.C7646t;
import com.byazt.p505ln.C8808cz;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9532vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p806zc.C11051dt;
import com.byazt.wft.C10438t;
import com.byazt.yvs.C11009t;
import com.byazt.yvs.C11010vf;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 2455})
public class DeviceUtils {

    /* JADX INFO: renamed from: dt */
    public static volatile int f50901dt = -1;

    /* JADX INFO: renamed from: fo */
    public static volatile BroadcastReceiver f50902fo = null;

    /* JADX INFO: renamed from: i */
    public static volatile long f50905i = 0;

    /* JADX INFO: renamed from: t */
    public static volatile int f50910t = -1;

    /* JADX INFO: renamed from: w */
    public static volatile long f50912w = -1;

    /* JADX INFO: renamed from: z */
    public static volatile C7629vf f50914z;

    /* JADX INFO: renamed from: vf */
    public static final AtomicLong f50911vf = new AtomicLong();

    /* JADX INFO: renamed from: mj */
    public static volatile int f50909mj = -1;

    /* JADX INFO: renamed from: y */
    public static volatile boolean f50913y = false;

    /* JADX INFO: renamed from: g */
    public static volatile boolean f50903g = false;

    /* JADX INFO: renamed from: l */
    public static String f50907l = "";

    /* JADX INFO: renamed from: ju */
    public static String f50906ju = "";

    /* JADX INFO: renamed from: a */
    public static int f50900a = -1;

    /* JADX INFO: renamed from: h */
    public static long f50904h = 0;

    /* JADX INFO: renamed from: lg */
    public static long f50908lg = 0;

    /* JADX INFO: renamed from: vf */
    public static boolean m54193vf() {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).isScreenOn();
    }

    /* JADX INFO: renamed from: a */
    public static String m54172a() {
        String androidId = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getAndroidId();
        String str = f50907l;
        if (str == null || !str.equals(androidId)) {
            f50907l = androidId;
            C10438t.m50950a(9, androidId);
        }
        return androidId;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54189vf(Boolean bool) {
        String imei = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getImei(bool);
        String str = f50906ju;
        if (str == null || !str.equals(imei)) {
            f50906ju = imei;
            C10438t.m50950a(6, imei);
        }
        return imei;
    }

    /* JADX INFO: renamed from: t */
    public static void m54186t() {
        m54175dt();
        m54180i();
        m54196w();
        m54188vf(0);
        m54188vf(1);
        ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getNewIpAddrs(false);
        C11143tn.m54632a((String) null);
    }

    /* JADX INFO: renamed from: dt */
    public static int m54175dt() {
        int iM41016a = C8816jq.m41016a(C9390c.getContext());
        f50910t = iM41016a;
        return iM41016a;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54195vf(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54174a(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54192vf(JSONObject jSONObject) throws JSONException {
        if (C11150z.m54707a()) {
            jSONObject.putOpt("os_new", "harmony");
            jSONObject.putOpt("harmonyos_api", C11150z.m54711i());
            jSONObject.putOpt("harmonyos_version", C11150z.m54721w());
            jSONObject.putOpt("harmonyos_release_type", C11150z.m54714mj());
            jSONObject.putOpt("harmonyos_build_version", C11150z.m54722y());
            jSONObject.putOpt("pure_mode", Integer.valueOf(C11150z.m54719vf(C9390c.getContext()) ? 1 : 2));
        } else {
            jSONObject.putOpt("os_new", "android");
        }
        jSONObject.putOpt("rom_name", Build.BRAND);
    }

    /* JADX INFO: renamed from: i */
    public static float m54180i() {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getScreenBright();
    }

    /* JADX INFO: renamed from: com.byazt.zn.DeviceUtils$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, SecExceptionCode.SEC_ERROR_LBSRISK_INIT_JNI_FAILED})
    public static class C11110vf {

        /* JADX INFO: renamed from: a */
        public static float f50918a = 0.0f;

        /* JADX INFO: renamed from: vf */
        public static int f50919vf = -1;

        /* JADX INFO: renamed from: vf */
        public static int m54202vf(Context context) {
            C7344a.m31015vf(context);
            return f50919vf;
        }

        /* JADX INFO: renamed from: a */
        public static float m54201a(Context context) {
            C7344a.m31009a(context);
            return f50918a;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54187t(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @InterfaceC10114vf(m49241vf = {0, 1, 104, 2409})
    public static class DeviceStatusBroadCastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.zn.DeviceUtils.DeviceStatusBroadCastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    DeviceStatusBroadCastReceiver.this.m54199vf(intent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m54199vf(Intent intent) {
            int intExtra = -1;
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                boolean booleanExtra = intent.getBooleanExtra("present", false);
                if (booleanExtra) {
                    int intExtra2 = intent.getIntExtra("status", -1);
                    if (intExtra2 == -1) {
                        C11110vf.f50919vf = intExtra2;
                    } else if (intExtra2 == 2) {
                        C11110vf.f50919vf = 1;
                    } else {
                        C11110vf.f50919vf = 0;
                    }
                } else {
                    C11110vf.f50919vf = 2;
                }
                C11110vf.f50918a = (intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
                if (!C9420y.m44864qa().m44899gn()) {
                    C7344a.m31016vf(booleanExtra);
                }
            }
            try {
                intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
            } catch (Exception unused) {
            }
            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intExtra == 3) {
                C8811fo.m41000vf().post(new AbstractRunnableC10183mj("tt_vol") { // from class: com.byazt.zn.DeviceUtils.DeviceStatusBroadCastReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int i;
                        try {
                            AudioManager audioManager = (AudioManager) C9390c.getContext().getSystemService("audio");
                            if (audioManager == null) {
                                return;
                            }
                            int streamVolume = audioManager.getStreamVolume(3);
                            if (streamVolume != DeviceUtils.f50909mj) {
                                C7646t.m33134vf().m33147vf(streamVolume);
                            }
                            if (DeviceUtils.f50909mj != -1) {
                                if (streamVolume == 0) {
                                    i = 0;
                                } else {
                                    i = streamVolume - DeviceUtils.f50909mj > 0 ? 2 : 1;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (jCurrentTimeMillis - DeviceUtils.f50908lg > 1000) {
                                    C10944h.m53427vf(i, -1);
                                }
                                long unused2 = DeviceUtils.f50908lg = jCurrentTimeMillis;
                            }
                            int unused3 = DeviceUtils.f50909mj = streamVolume;
                        } catch (Exception unused4) {
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m54196w() {
        if (f50901dt != -1 && !m54194vf(f50905i, 60000L)) {
            return f50901dt;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) C9390c.getContext().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        f50901dt = accessibilityManager.isEnabled() ? 1 : 0;
        f50905i = System.currentTimeMillis();
        return f50901dt;
    }

    /* JADX INFO: renamed from: mj */
    public static void m54184mj() {
        if (C9390c.getContext() != null) {
            int iM54511ju = C11136po.m54511ju();
            C7461dt.m31667vf().m31704vf("cpu_cnt", iM54511ju);
            C11136po.f51069vf = iM54511ju;
            int iM54536t = C11136po.m54536t(C11136po.m54511ju());
            C7461dt.m31667vf().m31704vf("cpu_max_freq", iM54536t);
            C11136po.f51055a = iM54536t;
            int iM54486dt = C11136po.m54486dt(C11136po.m54511ju());
            C7461dt.m31667vf().m31704vf("cpu_min_freq", iM54486dt);
            C11136po.f51068t = iM54486dt;
            String strM54498g = C11136po.m54498g("MemTotal");
            if (strM54498g != null) {
                C7461dt.m31667vf().m31706vf("total_memory", strM54498g);
                C11136po.f51057dt = strM54498g;
            }
            long jM54509jq = C11136po.m54509jq();
            C7461dt.m31667vf().m31705vf("internal_storage", jM54509jq);
            C11136po.f51061i = jM54509jq;
            long jM40983vf = C8808cz.m40983vf();
            C7461dt.m31667vf().m31705vf("free_storage", jM40983vf);
            C11136po.f51070w = jM40983vf;
            long jM54525ot = C11136po.m54525ot();
            C7461dt.m31667vf().m31705vf("sdcard_storage", jM54525ot);
            C11136po.f51066mj = jM54525ot;
            boolean zM54527p = C11136po.m54527p();
            C7461dt.m31667vf().m31704vf("is_root", zM54527p ? 1 : 0);
            C11136po.f51071y = zM54527p ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m54176dt(Context context) {
        if (!f50913y) {
            try {
                f50902fo = new DeviceStatusBroadCastReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                context.getApplicationContext().registerReceiver(f50902fo, intentFilter);
                f50913y = true;
            } catch (Throwable unused) {
            }
        }
        if (f50903g) {
            return;
        }
        C7629vf c7629vf = new C7629vf(C9390c.getContext(), C8811fo.m40998a(), new C7629vf.vf() { // from class: com.byazt.zn.DeviceUtils.1
            @Override // com.byazt.efs.C7629vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo33041vf(int i) {
                boolean zM54187t = DeviceUtils.m54187t(C9390c.getContext());
                int i2 = DeviceUtils.f50900a;
                if (i2 == -1) {
                    DeviceUtils.f50900a = i;
                    return;
                }
                int i3 = i2 - i;
                DeviceUtils.f50900a = i;
                if (zM54187t) {
                    if (Math.abs(i3) > 20) {
                        int i4 = i3 > 0 ? 1 : 2;
                        C7646t.m33134vf().m33151vf(true);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - DeviceUtils.f50904h > 1000) {
                            C10944h.m53427vf(-1, i4);
                        }
                        long unused2 = DeviceUtils.f50904h = jCurrentTimeMillis;
                        return;
                    }
                    return;
                }
                if (i != -1) {
                    C10944h.m53427vf(-1, i3 > 0 ? 1 : 2);
                }
                C7646t.m33134vf().m33151vf(true);
            }
        });
        f50914z = c7629vf;
        c7629vf.m33040vf();
        f50903g = true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54188vf(int i) {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getNetworkSignalType(i);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54194vf(long j, long j2) {
        return System.currentTimeMillis() - j > j2;
    }

    /* JADX INFO: renamed from: y */
    public static int m54197y() {
        return (int) (C9390c.getContext().getResources().getConfiguration().fontScale * 16.0f);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m54190vf(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", C9420y.m44864qa().m44925ot());
            jSONObject.put("name", C9420y.m44864qa().m44879cp());
            m54173a(jSONObject);
            C8890a.m41308a(jSONObject);
            jSONObject.put("is_paid_app", C9420y.m44864qa().m44926p());
            if (!C7461dt.m31667vf().m31694mj(i)) {
                jSONObject.put("network_speed", C9532vf.m45682vf());
            }
            jSONObject.put("apk_sign", C7388vf.m31156z());
            jSONObject.put("useful_open_sdk", C11051dt.m53921t().m53926a());
            jSONObject.put("real_app_name", C7388vf.m31146fo());
            jSONObject.put("app_cold_startup_time", C11009t.m53743t().m53757vf());
            jSONObject.put("sdk_init_timestamp", C11009t.m53743t().m53750a());
            if (z) {
                jSONObject.put("session_ad_index", f50911vf.addAndGet(1L));
                if (C9390c.m44357a().m52272gb()) {
                    long jM53767t = C11010vf.m53767t();
                    jSONObject.put("app_total_7_duration", C11010vf.m53764dt() + jM53767t);
                    jSONObject.put("app_use_7_duration", jM53767t);
                    jSONObject.put("start_session", C11010vf.m53765i());
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static void m54173a(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", C11136po.m54582y());
            jSONObject.put("version_code", C11136po.m54497g());
            jSONObject.put("version", C11136po.m54494fo());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54191vf(long j) {
        if (j == -1 || f50912w == j) {
            return;
        }
        f50912w = j;
        C7461dt.m31667vf().m31705vf("dev19", j);
    }

    /* JADX INFO: renamed from: g */
    public static long m54178g() {
        if (f50912w != -1) {
            return f50912w;
        }
        return C7461dt.m31667vf().m31669a("dev19", -1L);
    }

    /* JADX INFO: renamed from: fo */
    public static int m54177fo() {
        if (f50909mj >= 0) {
            return f50909mj;
        }
        try {
            AudioManager audioManager = (AudioManager) C9390c.getContext().getSystemService("audio");
            if (audioManager == null) {
                return 0;
            }
            int streamVolume = audioManager.getStreamVolume(3);
            C7646t.m33134vf().m33139a(streamVolume);
            f50909mj = streamVolume;
            return f50909mj;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m54198z() {
        try {
            if (f50913y && f50902fo != null) {
                C9390c.getContext().getApplicationContext().unregisterReceiver(f50902fo);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m54182l() {
        if (f50903g && f50914z != null) {
            f50914z.m33039a();
        }
    }
}
