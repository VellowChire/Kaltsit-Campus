package com.byazt.p441in;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p470jv.C8578vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.in.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 80})
public class C8386w {

    /* JADX INFO: renamed from: vf */
    public static String f36925vf;

    /* JADX INFO: renamed from: z */
    public static C8383mj f36928z;

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f36917a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public static final AtomicBoolean f36924t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f36918dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static String f36921i = "";

    /* JADX INFO: renamed from: w */
    public static long f36926w = 0;

    /* JADX INFO: renamed from: mj */
    public static int f36923mj = 0;

    /* JADX INFO: renamed from: y */
    public static C8378a f36927y = null;

    /* JADX INFO: renamed from: g */
    public static volatile DisplayManager.DisplayListener f36920g = null;

    /* JADX INFO: renamed from: fo */
    public static volatile boolean f36919fo = false;

    /* JADX INFO: renamed from: l */
    public static final AtomicBoolean f36922l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static void m38409vf(C8383mj c8383mj) {
        f36928z = c8383mj;
    }

    /* JADX INFO: renamed from: vf */
    public static void m38405vf() {
        try {
            Context contextM38397t = m38397t();
            if (!m38390dt() || f36924t.getAndSet(true) || contextM38397t == null) {
                return;
            }
            if (f36927y != null) {
                C8378a.m38347vf((Application) contextM38397t).m38348a((Application) contextM38397t);
                f36927y = null;
            }
            if (f36920g != null) {
                ((DisplayManager) contextM38397t.getSystemService("display")).unregisterDisplayListener(f36920g);
                f36919fo = false;
                f36920g = null;
            }
        } catch (Throwable unused) {
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static String m38400vf(final long j) {
        if (C8381g.m38356a() && f36928z != null) {
            final Handler handlerM41000vf = C8811fo.m41000vf();
            final InterfaceC8387y interfaceC8387yM38410w = m38410w();
            AtomicBoolean atomicBoolean = f36922l;
            if (atomicBoolean.get()) {
                if (TextUtils.isEmpty(f36921i)) {
                    String strM26464gc = SoftDecTool.m26464gc();
                    if (!TextUtils.isEmpty(strM26464gc)) {
                        f36921i = strM26464gc;
                    }
                }
                return TextUtils.isEmpty(f36921i) ? "eyJzdHRzIjoxfQ==" : f36921i;
            }
            atomicBoolean.set(true);
            handlerM41000vf.post(new Runnable() { // from class: com.byazt.in.w.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObjectM26471t;
                    try {
                        if (!C8386w.f36924t.get()) {
                            C8378a unused = C8386w.f36927y = C8378a.m38347vf((Application) C8386w.f36928z.m38376vf());
                            C8386w.m38389a(handlerM41000vf);
                        }
                        C8382i.m38367vf(C8386w.f36928z.m38376vf());
                        if (SoftDecTool.acs == -1.0d) {
                            SoftDecTool.m26473ua();
                        }
                        AtomicLong atomicLong = new AtomicLong(j);
                        if (interfaceC8387yM38410w != null && !C8386w.f36918dt.getAndSet(true)) {
                            atomicLong.set(interfaceC8387yM38410w.mo38413vf());
                        }
                        Object objM38399vf = C8386w.m38399vf(1001, new Object[]{C8386w.f36928z.m38376vf(), Long.valueOf(atomicLong.get())});
                        if (objM38399vf instanceof String) {
                            String unused2 = C8386w.f36921i = (String) objM38399vf;
                        }
                        if (interfaceC8387yM38410w != null && !C8386w.f36917a.getAndSet(true)) {
                            JSONObject jSONObjectM39675vf = C8578vf.m39671vf().m39675vf(C8386w.f36928z.m38376vf(), C8386w.f36928z.m38373a());
                            if (jSONObjectM39675vf != null && jSONObjectM39675vf.length() > 0) {
                                interfaceC8387yM38410w.mo38415vf("detailed_app_info", jSONObjectM39675vf);
                            }
                            C8386w.f36917a.set(false);
                        }
                        if (interfaceC8387yM38410w != null && (jSONObjectM26471t = SoftDecTool.m26471t()) != null && jSONObjectM26471t.length() > 0) {
                            interfaceC8387yM38410w.mo38415vf("tc_info", jSONObjectM26471t);
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }
        if (TextUtils.isEmpty(f36921i)) {
            String strM26464gc2 = SoftDecTool.m26464gc();
            if (!TextUtils.isEmpty(strM26464gc2)) {
                f36921i = strM26464gc2;
            }
        }
        return TextUtils.isEmpty(f36921i) ? "eyJzdHRzIjoxfQ==" : f36921i;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static Object m38399vf(int i, Object[] objArr) {
        return SoftDecTool.m26458cn(i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    /* JADX INFO: renamed from: a */
    public static void m38389a(Handler handler) {
        if (!C8381g.m38356a() || f36919fo || m38397t() == null) {
            return;
        }
        f36919fo = true;
        if (f36920g == null) {
            f36920g = new DisplayManager.DisplayListener() { // from class: com.byazt.in.w.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int i) {
                    if (i != 0) {
                        try {
                            C8386w.m38399vf(1003, new Object[]{Integer.valueOf(i), C8386w.m38397t()});
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int i) {
                    if (i != 0) {
                        try {
                            C8386w.m38399vf(1004, new Object[]{Integer.valueOf(i), C8386w.m38397t()});
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int i) {
                    if (i != 0) {
                        try {
                            C8386w.m38399vf(1005, new Object[]{Integer.valueOf(i), C8386w.m38397t()});
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                    }
                }
            };
        }
        ((DisplayManager) m38397t().getSystemService("display")).registerDisplayListener(f36920g, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    /* JADX INFO: renamed from: a */
    public static String m38388a(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stts", 3);
            jSONObject.put("exception:", th.toString());
            jSONObject.put("stacktrace:", Arrays.toString(th.getStackTrace()));
            jSONObject.put("cause:", String.valueOf(th.getCause()));
            f36921i = Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 0);
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            f36921i = "eyJzdHRzIjozfQ==";
        }
        return f36921i;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static void m38408vf(final MotionEvent motionEvent) {
        if (motionEvent == null || !C8381g.m38356a() || m38397t() == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.in.w.3
                @Override // java.lang.Runnable
                public void run() {
                    C8386w.m38399vf(1002, new Object[]{Integer.valueOf(motionEvent.getDeviceId()), C8386w.m38397t()});
                }
            });
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    public static void m38406vf(long j, int i) {
        f36926w = j;
        f36923mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public static String m38402vf(String str, long j, int i, boolean z) {
        try {
            C8378a c8378a = f36927y;
            if (c8378a != null) {
                return c8378a.m38349vf(str, j, i, z);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m38403vf(String str, String str2) {
        Object objM38399vf = m38399vf(1010, new String[]{str, str2});
        return objM38399vf instanceof String ? (String) objM38399vf : str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m38387a() {
        if (f36925vf == null) {
            Object objM38399vf = m38399vf(1011, new Object[0]);
            if (objM38399vf instanceof String) {
                f36925vf = (String) objM38399vf;
            }
        }
        String str = f36925vf;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: t */
    public static Context m38397t() {
        C8383mj c8383mj = f36928z;
        if (c8383mj != null) {
            return c8383mj.m38376vf();
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m38390dt() {
        C8383mj c8383mj = f36928z;
        if (c8383mj != null) {
            return c8383mj.m38375t();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static String m38393i() {
        C8383mj c8383mj = f36928z;
        if (c8383mj != null) {
            return c8383mj.m38373a();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC8387y m38410w() {
        C8383mj c8383mj = f36928z;
        if (c8383mj != null) {
            return c8383mj.m38374dt();
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public static long m38396mj() {
        return f36926w;
    }

    /* JADX INFO: renamed from: y */
    public static int m38411y() {
        return f36923mj;
    }
}
