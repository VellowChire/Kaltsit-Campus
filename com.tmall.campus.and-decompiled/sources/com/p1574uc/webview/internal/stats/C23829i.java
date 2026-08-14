package com.p1574uc.webview.internal.stats;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.setup.C23803g;
import com.p1574uc.webview.internal.setup.C23808l;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.setup.component.C23795y;
import com.p1574uc.webview.stat.C23832a;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.i */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23829i {

    /* JADX INFO: renamed from: a */
    private static final String f74847a = "i";

    /* JADX INFO: renamed from: h */
    private static int f74848h = -1;

    /* JADX INFO: renamed from: b */
    private C23830j f74849b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f74850c;

    /* JADX INFO: renamed from: d */
    private final SimpleDateFormat f74851d;

    /* JADX INFO: renamed from: e */
    private final List<C23824d> f74852e;

    /* JADX INFO: renamed from: f */
    private final b f74853f;

    /* JADX INFO: renamed from: g */
    private final c f74854g;

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.i$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C23829i f74861a = new C23829i(0);
    }

    public /* synthetic */ C23829i(byte b2) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m82357c(C23829i c23829i) {
        c23829i.f74850c = false;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C23829i m82347a() {
        return a.f74861a;
    }

    private C23829i() {
        this.f74849b = null;
        this.f74850c = false;
        this.f74851d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.f74852e = Collections.synchronizedList(new ArrayList());
        this.f74853f = new b();
        this.f74854g = new c();
    }

    /* JADX INFO: renamed from: a */
    public final void m82362a(final int i, final String str, final boolean z) {
        if (i < 0 || i > 2) {
            Log.m81517e(f74847a, "onPageView invalid type:" + i + ", url:" + str);
            return;
        }
        C23709d.m81684b("cmpv", new Runnable() { // from class: com.uc.webview.internal.stats.i.1
            @Override // java.lang.Runnable
            public final void run() {
                if (TextUtils.isEmpty(str) || !(str.startsWith("ext:") || str.startsWith("about:"))) {
                    C23832a.ax axVar = new C23832a.ax();
                    axVar.f75034b = i;
                    boolean z2 = z;
                    axVar.f75035c = z2 ? 0L : 1L;
                    axVar.f75036d = z2 ? 1L : 0L;
                    axVar.f75037e = C23829i.m82350a(str) ? 0L : 1L;
                    axVar.m82338l();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m82363a(String str, Map<String, String> map) {
        m82356c(map);
        this.f74852e.add(new C23824d(str, map));
        if ("sdkpv".equals(str)) {
            m82355c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m82364a(boolean z) {
        C23709d.m81680a("ssts", new Runnable() { // from class: com.uc.webview.internal.stats.i.2
            @Override // java.lang.Runnable
            public final void run() {
                C23829i.this.m82358d();
            }
        });
        m82354b(z);
    }

    /* JADX INFO: renamed from: c */
    private void m82355c() {
        if (this.f74850c) {
            return;
        }
        this.f74850c = true;
        C23709d.m81680a("uldsts", new Runnable() { // from class: com.uc.webview.internal.stats.i.3
            @Override // java.lang.Runnable
            public final void run() {
                C23829i.this.m82358d();
                C23829i.this.m82359e();
                C23829i.m82357c(C23829i.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public synchronized void m82358d() {
        if (!this.f74853f.m82366b()) {
            Log.m81515d(f74847a, "save failed: by sampling");
            return;
        }
        if (!m82360f()) {
            Log.m81514b();
            return;
        }
        if (this.f74852e.isEmpty()) {
            Log.m81514b();
            return;
        }
        Log.m81514b();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f74852e);
        this.f74852e.clear();
        this.f74849b.m82370a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public synchronized void m82359e() {
        C23695h.a aVarM81572a;
        try {
            c cVar = this.f74854g;
            if (!C23712a.f74157b) {
                cVar.f74870b = System.currentTimeMillis();
                long jM81577b = C23695h.m81577b("upl");
                cVar.f74869a = jM81577b;
                if (jM81577b > 0) {
                    if (cVar.f74870b - jM81577b < GlobalSettings.getIntValue(165)) {
                        Log.m81514b();
                    } else {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTimeInMillis(cVar.f74870b);
                        int i = calendar.get(11);
                        String stringValue = GlobalSettings.getStringValue(225);
                        if (!TextUtils.isEmpty(stringValue) && stringValue.contains(String.format("|%d|", Integer.valueOf(i)))) {
                            Log.m81514b();
                        }
                    }
                    Log.m81514b();
                    return;
                }
            }
            if (!m82360f()) {
                Log.m81514b();
                return;
            }
            Log.m81514b();
            List<C23824d> listM82369a = this.f74849b.m82369a();
            if (listM82369a != null && !listM82369a.isEmpty()) {
                new C23821a();
                boolean zM82304a = C23821a.m82304a(listM82369a);
                if (!zM82304a) {
                    zM82304a = new C23831k().m82373a(listM82369a);
                    "uploadToWA result:".concat(String.valueOf(zM82304a));
                    Log.m81514b();
                }
                c cVar2 = this.f74854g;
                if (zM82304a && (aVarM81572a = C23695h.m81572a()) != null) {
                    aVarM81572a.mo81588a("upl", cVar2.f74870b).mo81591a();
                }
                if (!zM82304a) {
                    Log.m81521w(f74847a, "upload failed: Uploaders failed");
                    this.f74852e.addAll(listM82369a);
                }
                return;
            }
            Log.m81514b();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized boolean m82360f() {
        if (this.f74849b == null) {
            Context context = EnvInfo.getContext();
            if (context == null) {
                Log.m81521w(f74847a, "initStorage failed: ctx is null");
                return false;
            }
            this.f74849b = new C23830j(PathUtils.m81599a(context));
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m82349a(Map<String, String> map) {
        map.put("u_pkg", EnvInfo.m81486f());
        map.put("u_pm", EnvInfo.m81491k());
        map.put("u_bd", EnvInfo.m81492l());
        map.put("u_osv", Build.VERSION.RELEASE);
        map.put("u_uud", EnvInfo.m81493m());
        map.put("u_utd", EnvInfo.m81494n());
    }

    /* JADX INFO: renamed from: c */
    private void m82356c(Map<String, String> map) {
        map.put("tm", this.f74851d.format(new Date(System.currentTimeMillis())));
        map.put("u_se", GlobalSettings.getBoolValue(98) ? "1" : "0");
        map.put("u_sr", String.valueOf(this.f74853f.m82365a()));
        map.put("u_ct", String.valueOf(C23766e.m81800c()));
        map.put("u_cr", String.valueOf(C23766e.m81801d()));
        map.put("u_eve", GlobalSettings.getStringValue(181));
        map.put("u_ebt", GlobalSettings.getStringValue(MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM));
        map.put("u_pf", EnvInfo.m81485e());
        map.put("u_arq", GlobalSettings.getStringValue(154));
        map.put("u_apd", GlobalSettings.getStringValue(219));
        map.put("u_aet", GlobalSettings.getStringValue(218));
        m82353b(map);
    }

    /* JADX INFO: renamed from: g */
    private static int m82361g() {
        C23808l c23808lM82224g;
        if (f74848h == -1 && (c23808lM82224g = C23811o.m82213b().m82224g()) != null) {
            f74848h = C23803g.m82119a(c23808lM82224g.coreVersion());
        }
        return f74848h;
    }

    /* JADX INFO: renamed from: b */
    public static void m82353b(Map<String, String> map) {
        map.put("u_sv", Build.Version.NAME);
        map.put("u_bt", com.p1574uc.webview.export.Build.TIME);
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        map.put("u_cv", iCoreVersion != null ? iCoreVersion.version() : com.p1574uc.webview.export.Build.CORE_VERSION);
        map.put("u_cbt", iCoreVersion != null ? iCoreVersion.buildTimestamp() : com.p1574uc.webview.export.Build.CORE_TIME);
        map.put("u_arch", EnvInfo.is64Bit() ? "64" : "32");
        int iM82361g = m82361g();
        if (iM82361g != -1) {
            map.put("u_funm", Integer.toString(iM82361g));
        }
        map.put("u_clib", C23795y.m82061a() ? "1" : "0");
    }

    /* JADX INFO: renamed from: b */
    private static void m82354b(boolean z) {
        if (z) {
            try {
                Thread.sleep(20L);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.i$b */
    /* JADX INFO: compiled from: U4Source */
    public class b {

        /* JADX INFO: renamed from: b */
        private final SimpleDateFormat f74863b = new SimpleDateFormat("yyyyMMdd");

        /* JADX INFO: renamed from: c */
        private int f74864c = -1;

        /* JADX INFO: renamed from: d */
        private String f74865d = null;

        /* JADX INFO: renamed from: e */
        private Random f74866e = null;

        public b() {
            C23709d.m81684b("inisr", new Runnable() { // from class: com.uc.webview.internal.stats.i.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.m82366b();
                }
            });
        }

        /* JADX INFO: renamed from: b */
        public final boolean m82366b() {
            return !GlobalSettings.getBoolValue(98) || m82365a() > 0;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized int m82365a() {
            C23695h.a aVarM81572a;
            try {
                if (this.f74864c < 0) {
                    try {
                        String str = this.f74863b.format(new Date());
                        if (!str.isEmpty() && !str.equals(this.f74865d)) {
                            int i = EnvInfo.m81490j() ? 2 : 100;
                            if (!str.equals(C23695h.m81581c("srt")) && (aVarM81572a = C23695h.m81572a()) != null) {
                                if (this.f74866e == null) {
                                    String strM81494n = EnvInfo.m81494n();
                                    if (TextUtils.isEmpty(strM81494n) || "null".equals(strM81494n)) {
                                        strM81494n = EnvInfo.m81493m();
                                    }
                                    this.f74866e = TextUtils.isEmpty(strM81494n) ? new Random() : new Random(((long) strM81494n.hashCode()) ^ System.nanoTime());
                                }
                                aVarM81572a.mo81589a("srt", str).mo81590a("srh", this.f74866e.nextInt(100) + 1 <= i).mo81591a();
                            }
                            if (!C23695h.m81576a("srh")) {
                                i = 0;
                            }
                            this.f74864c = i;
                            this.f74865d = str;
                        }
                        String str2 = C23829i.f74847a;
                        StringBuilder sb = new StringBuilder("initRate date=");
                        sb.append(this.f74865d);
                        sb.append(", rate=");
                        sb.append(this.f74864c);
                        sb.append(", hit=");
                        sb.append(this.f74864c > 0);
                        Log.m81515d(str2, sb.toString());
                    } catch (Throwable th) {
                        Log.m81516d(C23829i.f74847a, "initRate failed", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f74864c;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.i$c */
    /* JADX INFO: compiled from: U4Source */
    public class c {

        /* JADX INFO: renamed from: a */
        long f74869a = 0;

        /* JADX INFO: renamed from: b */
        long f74870b = 0;

        public c() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m82350a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://");
    }
}
