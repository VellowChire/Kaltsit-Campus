package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.C23765d;
import com.p1574uc.webview.internal.setup.C23803g;
import com.p1574uc.webview.internal.setup.C23808l;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.setup.C23813q;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23773c {

    /* JADX INFO: renamed from: a */
    static final boolean f74397a;

    /* JADX INFO: renamed from: b */
    static final String f74398b;

    /* JADX INFO: renamed from: c */
    static final String f74399c;

    /* JADX INFO: renamed from: d */
    static boolean f74400d;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$e */
    /* JADX INFO: compiled from: U4Source */
    public static class e extends f {

        /* JADX INFO: renamed from: a */
        final int f74405a = C23811o.m82213b().m82224g().coreVersion().getCoreFeature();

        /* JADX INFO: renamed from: b */
        final int f74406b = C23803g.m82120a(this.f74407c, C23773c.f74398b);
    }

    static {
        String strM81794a = C23765d.m81794a("debug.uc.patch.ver", "5.18.9.0");
        f74398b = strM81794a;
        String strM81794a2 = C23765d.m81794a("debug.uc.patch.seq", "250804174347");
        f74399c = strM81794a2;
        boolean z = ("5.18.9.0".equals(strM81794a) && strM81794a2.equals("250804174347")) ? false : true;
        boolean z2 = !z || C23765d.m81793a("debug.uc.patch.lite", 0) == 1;
        f74397a = z2;
        if (z) {
            C23778h.m81928c("U4Patch", ".");
            C23778h.m81927b("U4Patch", ". 版本修改: %s.%s vs %s.%s", strM81794a, strM81794a2, "5.18.9.0", "250804174347");
            if (!z2) {
                C23778h.m81928c("U4Patch", ". 禁用【小升大】");
            }
            C23778h.m81928c("U4Patch", ".");
        }
        f74400d = true;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$d */
    /* JADX INFO: compiled from: U4Source */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final String f74404a = GlobalSettings.get(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR, "");
    }

    /* JADX INFO: renamed from: a */
    public static String m81885a() {
        return d.f74404a;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final boolean[] f74401a;

        static {
            boolean[] zArr = new boolean[24];
            f74401a = zArr;
            Arrays.fill(zArr, false);
            String str = GlobalSettings.get(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, "");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                int iM81893a = m81893a(str2);
                if (iM81893a != -1) {
                    f74401a[iM81893a] = true;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m81893a(String str) {
            int i;
            if (str == null) {
                return -1;
            }
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return -1;
            }
            try {
                i = Integer.parseInt(strTrim);
            } catch (Throwable unused) {
            }
            if (i < 0 || i > 23) {
                return -1;
            }
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m81884a(long j) {
        if (!f74400d) {
            return 0L;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("峰谷配置: ");
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr = a.f74401a;
            if (i2 >= zArr.length) {
                break;
            }
            if (zArr[i2]) {
                sb.append(i2);
                sb.append(DinamicTokenizer.TokenCMA);
            }
            i2++;
        }
        int i3 = 1;
        sb.setLength(sb.length() - 1);
        C23778h.m81924a("U4Patch", "%s", sb.toString());
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j > jCurrentTimeMillis) {
                j = jCurrentTimeMillis;
            }
            i = (int) (jCurrentTimeMillis - j);
        }
        int i4 = GlobalSettings.get(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, 10);
        if (i4 > 0) {
            i3 = 120;
            if (i4 <= 120) {
                i3 = i4;
            }
        }
        long j2 = ((long) i3) * 1000;
        long j3 = i;
        if (j2 > j3) {
            return j2 - j3;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81886b() {
        return b.f74402a < 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m81887c() {
        return C23695h.m81583d("tryPatchCount");
    }

    /* JADX INFO: renamed from: e */
    public static void m81889e() {
        C23695h.m81574a("tryPatchCount", 0);
    }

    /* JADX INFO: renamed from: f */
    public static int m81890f() {
        int iM81583d = C23695h.m81583d("tryDLBaseCount") + 1;
        C23695h.m81574a("tryDLBaseCount", iM81583d);
        return iM81583d;
    }

    /* JADX INFO: renamed from: g */
    public static void m81891g() {
        C23695h.m81574a("tryDLBaseCount", 0);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m81892h() {
        return f74400d && c.f74403a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0032  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m81883a(int i, String str) {
        int i2;
        boolean z = C23795y.m82063b(str, "6.0.0.0") >= 0;
        int i3 = 45;
        if (i != 1 && i != 2) {
            if (i != 3) {
                i2 = 4;
                if (i == 4 || i == 101 || i == 102) {
                    i2 = z ? 10 : 5;
                } else if (i == 108 || i == 109) {
                    if (!z) {
                        i3 = 10;
                    }
                }
            }
            return (int) (((((double) i2) * 1024.0d) / 100.0d) * 1000.0d);
        }
        if (!z) {
            i3 = 20;
        }
        i2 = i3;
        return (int) (((((double) i2) * 1024.0d) / 100.0d) * 1000.0d);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$f */
    /* JADX INFO: compiled from: U4Source */
    public static class f {

        /* JADX INFO: renamed from: c */
        final String f74407c;

        /* JADX INFO: renamed from: d */
        final String f74408d;

        public f() {
            String strVersion;
            String strBuildTimestamp;
            C23808l c23808lM82224g = C23811o.m82213b().m82224g();
            if (c23808lM82224g.coreVersion() != null) {
                ICoreVersion iCoreVersionCoreVersion = c23808lM82224g.coreVersion();
                strVersion = iCoreVersionCoreVersion.version();
                strBuildTimestamp = iCoreVersionCoreVersion.buildTimestamp();
            } else {
                strVersion = C23773c.f74398b;
                strBuildTimestamp = C23773c.f74399c;
            }
            if ("5.18.9.0".equals(strVersion) && "250804174347".equals(strBuildTimestamp)) {
                strVersion = C23773c.f74398b;
                strBuildTimestamp = C23773c.f74399c;
            }
            this.f74407c = strVersion;
            this.f74408d = strBuildTimestamp;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$g */
    /* JADX INFO: compiled from: U4Source */
    public static class g extends e {

        /* JADX INFO: renamed from: e */
        final int f74409e;

        /* JADX INFO: renamed from: f */
        final boolean f74410f;

        /* JADX INFO: renamed from: g */
        final boolean f74411g;

        public g() {
            boolean z = false;
            int i = (C23811o.m82213b().m82224g().m82177g() || GlobalSettings.get(99, false)) ? 3 : C23813q.b.f74803a;
            this.f74409e = i;
            if (i != 1 && i != 2) {
                z = true;
            }
            this.f74410f = z;
            this.f74411g = C23773c.m81892h();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final int f74402a;

        static {
            int days = -1;
            if (EnvInfo.getContext() != null) {
                long jM81585e = C23695h.m81585e("cpnCreateTime");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jM81585e >= 0) {
                    days = jM81585e > jCurrentTimeMillis ? 0 : (int) TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis - jM81585e);
                }
                if (jM81585e < 0 || jM81585e > jCurrentTimeMillis) {
                    C23695h.m81575a("cpnCreateTime", jCurrentTimeMillis);
                }
            }
            f74402a = days;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.c$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c {

        /* JADX INFO: renamed from: a */
        static final boolean f74403a;

        static {
            boolean z = false;
            int i = GlobalSettings.get(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET, 0);
            if (i > 0 && C23773c.m81886b() && b.f74402a < i) {
                z = true;
            }
            f74403a = z;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m81888d() {
        int iM81583d = C23695h.m81583d("tryPatchCount") + 1;
        C23695h.m81574a("tryPatchCount", iM81583d);
        return iM81583d;
    }
}
