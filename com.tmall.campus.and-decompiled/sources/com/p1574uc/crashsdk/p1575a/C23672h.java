package com.p1574uc.crashsdk.p1575a;

import android.os.Build;
import android.os.Process;
import android.util.SparseArray;
import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.timepicker.TimeModel;
import com.p1574uc.crashsdk.C23664a;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23676e;
import com.p1574uc.crashsdk.C23678g;
import com.p1574uc.crashsdk.JNIBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.ByteCompanionObject;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.uc.crashsdk.a.h */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23672h {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73857a = true;

    /* JADX INFO: renamed from: b */
    private static final Object f73858b = new Object();

    /* JADX INFO: renamed from: c */
    private static final Map<String, String> f73859c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static int f73860d = 0;

    /* JADX INFO: renamed from: e */
    private static final Map<String, a> f73861e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final Object f73862f = new Object();

    /* JADX INFO: renamed from: g */
    private static final Object f73863g = new Object();

    /* JADX INFO: renamed from: h */
    private static final SparseArray<String> f73864h = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    private static boolean f73865i = false;

    /* JADX INFO: renamed from: j */
    private static boolean f73866j = false;

    /* JADX INFO: renamed from: k */
    private static final Object f73867k = new Object();

    /* JADX INFO: renamed from: l */
    private static String f73868l = null;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m81108a(long j) {
        return j < 524288 ? "512M" : String.format(Locale.US, "%dG", Long.valueOf(((j / 1024) + 512) / 1024));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81119a(StringBuilder sb, String str, long j) {
        m81129b(sb, str, String.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m81121a(StringBuilder sb, Map map) {
        for (String str : map.keySet()) {
            m81129b(sb, str, (String) map.get(str));
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Map m81134c(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("`")) {
            if (str2.length() > 1) {
                String[] strArrSplit = str2.split("=", 3);
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.a.h$a */
    /* JADX INFO: compiled from: ProGuard */
    public static class a {

        /* JADX INFO: renamed from: a */
        long f73869a = 0;

        /* JADX INFO: renamed from: b */
        int f73870b = 0;

        /* JADX INFO: renamed from: c */
        Map<String, String> f73871c = new HashMap();

        /* JADX INFO: renamed from: d */
        private String f73872d;

        /* JADX INFO: renamed from: e */
        private boolean f73873e;

        /* JADX INFO: renamed from: f */
        private boolean f73874f;

        public a(String str, boolean z, boolean z2) {
            this.f73873e = false;
            this.f73874f = false;
            this.f73872d = str;
            this.f73873e = z;
            this.f73874f = z2;
        }

        /* JADX INFO: renamed from: a */
        public final void m81154a(String str, String str2) {
            this.f73871c.put(str, str2);
        }

        /* JADX INFO: renamed from: a */
        public final void m81153a(String str, long j) {
            long jM81150d = m81150d(str) + j;
            if (jM81150d <= 100) {
                j = 0;
                if (jM81150d >= 0) {
                    j = jM81150d;
                }
            }
            m81154a(str, String.valueOf(j));
        }

        /* JADX INFO: renamed from: a */
        public final boolean m81155a(a aVar) {
            if (!this.f73874f) {
                C23665a.m81031a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f73872d), null);
                return false;
            }
            for (String str : aVar.f73871c.keySet()) {
                if (str.startsWith("c_")) {
                    m81154a(str, aVar.m81151a(str));
                } else {
                    long jM81150d = aVar.m81150d(str);
                    if (jM81150d == 0) {
                        m81154a(str, aVar.m81151a(str));
                    } else if (jM81150d < 100) {
                        m81153a(str, jM81150d);
                    }
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final String m81151a(String str) {
            return this.f73871c.get(str);
        }

        /* JADX INFO: renamed from: b */
        public final String m81156b(String str) {
            String strM81151a = m81151a(str);
            return strM81151a == null ? "" : strM81151a;
        }

        /* JADX INFO: renamed from: d */
        private long m81150d(String str) {
            return C23671g.m81093c(m81151a(str));
        }

        /* JADX INFO: renamed from: a */
        public final String m81152a(boolean z, boolean z2, boolean z3) {
            if (this.f73872d == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                C23672h.m81129b(sb, "lt", "uc");
                C23672h.m81129b(sb, "pre", C23678g.m81455e());
                C23672h.m81129b(sb, "pkg", C23664a.f73795a);
                C23672h.m81129b(sb, "rom", Build.VERSION.RELEASE);
                C23672h.m81129b(sb, "brd", Build.BRAND);
                C23672h.m81129b(sb, "model", Build.MODEL);
                C23672h.m81119a(sb, "sdk", Build.VERSION.SDK_INT);
                C23672h.m81129b(sb, "cpu", C23676e.m81329e());
                C23672h.m81129b(sb, "hdw", C23676e.m81334f());
                long jM81148o = C23672h.m81148o();
                C23672h.m81119a(sb, "ram", jM81148o);
                C23672h.m81129b(sb, "aram", C23672h.m81108a(jM81148o));
                C23672h.m81129b(sb, "cver", "3.3.0.0");
                C23672h.m81129b(sb, "cseq", "200915125514");
                C23672h.m81129b(sb, "ctag", "release");
                C23672h.m81129b(sb, "aver", C23664a.m80997a());
                C23672h.m81129b(sb, "ver", C23678g.m81434R());
                C23672h.m81129b(sb, "sver", C23678g.m81435S());
                C23672h.m81129b(sb, "seq", C23678g.m81436T());
                C23672h.m81129b(sb, "grd", C23673b.m81158A() ? "fg" : "bg");
                C23672h.m81129b(sb, "os", "android");
                sb.append("\n");
            }
            C23672h.m81129b(sb, "lt", this.f73872d);
            C23672h.m81121a(sb, this.f73871c);
            if (this.f73873e && !z2) {
                long j = this.f73869a;
                if (j != 0) {
                    C23672h.m81129b(sb, ScrollClickView.DIR_UP, String.valueOf(j));
                }
                if (z3) {
                    C23672h.m81129b(sb, "pid", String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(Process.myPid())));
                } else {
                    int i = this.f73870b;
                    if (i != 0) {
                        C23672h.m81129b(sb, "pid", String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(i)));
                    }
                }
            }
            sb.append("\n");
            return sb.toString();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m81157c(String str) {
            if (C23671g.m81087a(str)) {
                return false;
            }
            HashMap map = new HashMap();
            Map mapM81134c = C23672h.m81134c(str);
            String str2 = null;
            long jM81093c = 0;
            int iM81093c = 0;
            for (String str3 : mapM81134c.keySet()) {
                String str4 = (String) mapM81134c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f73873e && str3.equals(ScrollClickView.DIR_UP)) {
                    jM81093c = C23671g.m81093c(str4);
                } else if (this.f73873e && str3.equals("pid")) {
                    iM81093c = (int) C23671g.m81093c(str4);
                } else {
                    map.put(str3, str4);
                }
            }
            String str5 = this.f73872d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f73869a = jM81093c;
            this.f73870b = iM81093c;
            this.f73872d = str2;
            this.f73871c = map;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m81129b(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        sb.append("`");
    }

    /* JADX INFO: renamed from: a */
    public static void m81117a(String str) {
        synchronized (f73858b) {
            try {
                File file = new File(m81146m());
                a aVar = new a(XStateConstants.KEY_PV, true, true);
                String strM81095c = C23671g.m81095c(file);
                if (!C23671g.m81087a(strM81095c)) {
                    aVar.m81157c(strM81095c);
                }
                aVar.m81153a(str, 1L);
                aVar.m81153a("aujv", 1L);
                C23671g.m81085a(file, aVar.m81152a(false, false, false));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81111a() {
        m81112a(0, C23673b.m81165H() ? 700000L : 70000L);
    }

    /* JADX INFO: renamed from: b */
    public static void m81126b() {
        m81112a(2, 0L);
    }

    /* JADX INFO: renamed from: c */
    public static void m81135c() {
        m81112a(3, 0L);
    }

    /* JADX INFO: renamed from: a */
    private static void m81112a(int i, long j) {
        if (C23673b.m81163F()) {
            C23670f.m81069a(0, new RunnableC23669e(302, new Object[]{Integer.valueOf(i)}), j);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m81136d() {
        m81127b(2, 2000L);
        m81112a(1, 70000L);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81123a(String str, String str2) {
        String strReplaceAll;
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", "-");
            if (C23671g.m81087a(str2)) {
                strReplaceAll = "";
            } else {
                strReplaceAll = str2.replaceAll("[`=]", "-");
            }
            Map<String, String> map = f73859c;
            synchronized (map) {
                try {
                    if (map.get(str3) == null) {
                        int i = f73860d;
                        if (i >= 20) {
                            return false;
                        }
                        f73860d = i + 1;
                    }
                    map.put(str3, strReplaceAll);
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81116a(a aVar) {
        Map<String, String> map = f73859c;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    aVar.m81154a(str, f73859c.get(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81138e() {
        return f73866j;
    }

    /* JADX INFO: renamed from: b */
    private static void m81127b(int i, long j) {
        if (C23678g.m81431O()) {
            C23670f.m81069a(1, new RunnableC23669e(301, new Object[]{Integer.valueOf(i)}), j);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m81139f() {
        m81127b(1, 2000L);
    }

    /* JADX INFO: renamed from: g */
    public static void m81140g() {
        m81127b(3, 0L);
    }

    /* JADX INFO: renamed from: h */
    public static void m81141h() {
        m81127b(4, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81122a(boolean z) {
        m81114a(1, z);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81125a(boolean z, String str) {
        if (!C23673b.f73915d || z || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C23665a.m81033b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m81114a(int i, boolean z) {
        if (m81125a(z, "crash rate")) {
            return;
        }
        String str = C23678g.m81437U() + "cr.wa";
        C23673b.m81191a(f73858b, str, new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED, new Object[]{str, Integer.valueOf(i)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00ce, B:26:0x0038, B:28:0x0042, B:30:0x004a, B:32:0x0064, B:34:0x0069, B:39:0x0076, B:40:0x007d, B:46:0x0091, B:48:0x009d, B:54:0x00c7, B:51:0x00aa, B:53:0x00b4, B:45:0x0089), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00ce, B:26:0x0038, B:28:0x0042, B:30:0x004a, B:32:0x0064, B:34:0x0069, B:39:0x0076, B:40:0x007d, B:46:0x0091, B:48:0x009d, B:54:0x00c7, B:51:0x00aa, B:53:0x00b4, B:45:0x0089), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00ce, B:26:0x0038, B:28:0x0042, B:30:0x004a, B:32:0x0064, B:34:0x0069, B:39:0x0076, B:40:0x007d, B:46:0x0091, B:48:0x009d, B:54:0x00c7, B:51:0x00aa, B:53:0x00b4, B:45:0x0089), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00ce, B:26:0x0038, B:28:0x0042, B:30:0x004a, B:32:0x0064, B:34:0x0069, B:39:0x0076, B:40:0x007d, B:46:0x0091, B:48:0x009d, B:54:0x00c7, B:51:0x00aa, B:53:0x00b4, B:45:0x0089), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00ce, B:26:0x0038, B:28:0x0042, B:30:0x004a, B:32:0x0064, B:34:0x0069, B:39:0x0076, B:40:0x007d, B:46:0x0091, B:48:0x009d, B:54:0x00c7, B:51:0x00aa, B:53:0x00b4, B:45:0x0089), top: B:67:0x0023 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81115a(int i, Object[] objArr) {
        String strM81095c;
        a aVar;
        String str;
        long j;
        switch (i) {
            case 301:
                if (!f73857a && objArr == null) {
                    throw new AssertionError();
                }
                m81114a(((Integer) objArr[0]).intValue(), false);
                return;
            case 302:
                if (!f73857a && objArr == null) {
                    throw new AssertionError();
                }
                synchronized (f73858b) {
                    try {
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (iIntValue != 0) {
                            if (C23664a.f73796b.equals("2.0") || !C23673b.m81204c(268435456)) {
                                File file = new File(m81146m());
                                strM81095c = C23671g.m81095c(file);
                                aVar = new a(XStateConstants.KEY_PV, true, true);
                                if (!C23671g.m81087a(strM81095c)) {
                                    aVar.m81157c(strM81095c);
                                }
                                if (iIntValue == 0 || aVar.f73870b != Process.myPid()) {
                                    if (iIntValue != 0) {
                                        aVar.m81153a(XStateConstants.KEY_PV, 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m81153a(XStateConstants.KEY_PV, 1L);
                                            str = "npv";
                                        }
                                        String strM81362q = C23676e.m81362q();
                                        j = aVar.f73869a;
                                        if ((j == 0 || System.currentTimeMillis() - j >= 28800000) && m81132b(strM81362q, aVar.m81152a(true, true, false))) {
                                            aVar.f73871c = new HashMap();
                                            aVar.f73869a = System.currentTimeMillis();
                                            aVar.f73870b = Process.myPid();
                                        }
                                        C23671g.m81085a(file, aVar.m81152a(false, false, true));
                                    }
                                    aVar.m81153a(str, 1L);
                                    String strM81362q2 = C23676e.m81362q();
                                    j = aVar.f73869a;
                                    if (j == 0) {
                                        aVar.f73871c = new HashMap();
                                        aVar.f73869a = System.currentTimeMillis();
                                        aVar.f73870b = Process.myPid();
                                        C23671g.m81085a(file, aVar.m81152a(false, false, true));
                                    } else {
                                        aVar.f73871c = new HashMap();
                                        aVar.f73869a = System.currentTimeMillis();
                                        aVar.f73870b = Process.myPid();
                                        C23671g.m81085a(file, aVar.m81152a(false, false, true));
                                    }
                                }
                            }
                        } else if (!f73865i) {
                            f73865i = true;
                            if (C23664a.f73796b.equals("2.0")) {
                                File file2 = new File(m81146m());
                                strM81095c = C23671g.m81095c(file2);
                                aVar = new a(XStateConstants.KEY_PV, true, true);
                                if (!C23671g.m81087a(strM81095c)) {
                                }
                                if (iIntValue == 0) {
                                    if (iIntValue != 0) {
                                    }
                                    aVar.m81153a(str, 1L);
                                    String strM81362q22 = C23676e.m81362q();
                                    j = aVar.f73869a;
                                    if (j == 0) {
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                    break;
                }
                return;
            case 303:
                m81130b(false);
                return;
            default:
                if (!f73857a) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81131b(int i, Object[] objArr) {
        switch (i) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED /* 351 */:
                if (!f73857a && objArr == null) {
                    throw new AssertionError();
                }
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (iIntValue == 1) {
                    if (f73866j) {
                        return false;
                    }
                    f73866j = true;
                }
                File file = new File(str);
                ArrayList<a> arrayListM81110a = m81110a(file, "crp", 100);
                if (iIntValue != 4) {
                    a aVar = new a("crp", false, false);
                    if (iIntValue == 1) {
                        aVar.m81154a("et", String.valueOf(C23673b.m81166I()));
                        aVar.m81154a("ete", String.valueOf(C23673b.m81167J()));
                    } else if (iIntValue == 3) {
                        aVar.m81154a("et", "1");
                        aVar.m81154a("ete", "1");
                    } else if (iIntValue == 2) {
                        aVar.m81154a("hpv", "1");
                    }
                    aVar.m81154a("prc", C23676e.m81344h());
                    aVar.m81154a("imp", C23673b.m81163F() ? "1" : "0");
                    m81116a(aVar);
                    arrayListM81110a.add(0, aVar);
                }
                if (!arrayListM81110a.isEmpty()) {
                    boolean zM81132b = m81132b(C23676e.m81362q(), m81109a((Iterable<a>) arrayListM81110a, true, false).toString());
                    C23671g.m81090b(file);
                    if (!zM81132b) {
                        C23671g.m81085a(file, m81109a((Iterable<a>) arrayListM81110a, false, true).toString());
                    }
                }
                return true;
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT /* 352 */:
                if (f73857a || objArr != null) {
                    return m81137d((String) objArr[0]);
                }
                throw new AssertionError();
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS /* 353 */:
                if (f73857a || objArr != null) {
                    return m81133b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
                }
                throw new AssertionError();
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY /* 354 */:
                if (!f73857a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                boolean zM81132b2 = m81132b(C23676e.m81362q(), m81109a((Iterable<a>) m81110a(file2, "cst", 30), true, false).toString());
                if (zM81132b2) {
                    C23671g.m81090b(file2);
                }
                return zM81132b2;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m81109a(Iterable<a> iterable, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (a aVar : iterable) {
            if (z3) {
                sb.append(aVar.m81152a(z, z, z2));
                z3 = false;
            } else {
                sb.append(aVar.m81152a(false, z, z2));
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: a */
    public static void m81118a(String str, int i, int i2) {
        if (C23678g.m81431O()) {
            synchronized (f73862f) {
                try {
                    Map<String, a> map = f73861e;
                    a aVar = map.get(str);
                    if (aVar == null) {
                        aVar = new a("cst", false, true);
                        map.put(str, aVar);
                        m81116a(aVar);
                    }
                    SparseArray<String> sparseArray = f73864h;
                    synchronized (sparseArray) {
                        try {
                            if (sparseArray.size() == 0) {
                                m81113a(100, XStateConstants.KEY_PV);
                                m81113a(102, "hpv");
                                m81113a(1, "all");
                                m81113a(2, "afg");
                                m81113a(101, "abg");
                                m81113a(3, "jfg");
                                m81113a(4, "jbg");
                                m81113a(7, "nfg");
                                m81113a(8, "nbg");
                                m81113a(27, "nafg");
                                m81113a(28, "nabg");
                                m81113a(9, "nho");
                                m81113a(10, "uar");
                                m81113a(29, "ulm");
                                m81113a(30, "ukt");
                                m81113a(31, "uet");
                                m81113a(32, "urs");
                                m81113a(11, "ufg");
                                m81113a(12, "ubg");
                                m81113a(40, "anf");
                                m81113a(41, "anb");
                                m81113a(42, "ancf");
                                m81113a(43, "ancb");
                                m81113a(13, "lup");
                                m81113a(14, "luf");
                                m81113a(15, "lef");
                                m81113a(200, "ltf");
                                m81113a(16, "laf");
                                m81113a(22, "lac");
                                m81113a(23, "lau");
                                m81113a(17, "llf");
                                m81113a(18, "lul");
                                m81113a(19, "lub");
                                m81113a(20, "luc");
                                m81113a(21, "luu");
                                m81113a(24, "lzc");
                                m81113a(201, "lec");
                                m81113a(25, "lrc");
                                m81113a(26, "lss");
                            }
                        } finally {
                        }
                    }
                    String str2 = sparseArray.get(i);
                    if (str2 == null) {
                        C23665a.m81031a("crashsdk", "map key is not set with: " + i, null);
                    }
                    aVar.m81154a("prc", str);
                    if (str2 != null) {
                        aVar.m81154a(str2, String.valueOf(i2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m81142i() {
        if (C23678g.m81431O()) {
            C23670f.m81068a(1, new RunnableC23669e(303));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81130b(boolean z) {
        if (m81125a(z, "crash detail upload")) {
            return;
        }
        String str = C23678g.m81437U() + "dt.wa";
        C23673b.m81191a(f73862f, str, new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, new Object[]{str}));
        String strM81147n = m81147n();
        C23673b.m81191a(f73863g, strM81147n, new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY, new Object[]{strM81147n}));
    }

    /* JADX INFO: renamed from: d */
    private static boolean m81137d(String str) {
        File file = new File(str);
        for (a aVar : m81110a(file, "cst", 30)) {
            String strM81151a = aVar.m81151a("prc");
            if (!C23671g.m81087a(strM81151a)) {
                Map<String, a> map = f73861e;
                a aVar2 = map.get(strM81151a);
                if (aVar2 != null) {
                    aVar2.m81155a(aVar);
                } else {
                    map.put(strM81151a, aVar);
                }
            }
        }
        Map<String, a> map2 = f73861e;
        boolean zM81132b = m81132b(C23676e.m81362q(), m81109a((Iterable<a>) map2.values(), true, false).toString());
        C23671g.m81090b(file);
        if (zM81132b || C23671g.m81085a(file, m81109a((Iterable<a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81124a(String str, String str2, boolean z, boolean z2) {
        if (!C23678g.m81431O()) {
            return false;
        }
        return C23673b.m81191a(f73863g, m81147n(), new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, new Object[]{str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)}));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81133b(String str, String str2, boolean z, boolean z2) {
        a aVar;
        File file = new File(m81147n());
        ArrayList<a> arrayListM81110a = m81110a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<a> it = arrayListM81110a.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar = null;
                break;
            }
            aVar = it.next();
            if (str3.equals(aVar.m81156b("prc") + aVar.m81156b("typ"))) {
                break;
            }
        }
        if (aVar == null) {
            aVar = new a("cst", false, true);
            aVar.m81154a("prc", str);
            aVar.m81154a("typ", str2);
            m81116a(aVar);
            arrayListM81110a.add(aVar);
        }
        aVar.m81153a("cnt", 1L);
        if (z) {
            aVar.m81153a("lim", 1L);
        }
        if (z2) {
            aVar.m81153a("syu", 1L);
        }
        return C23671g.m81085a(file, m81109a((Iterable<a>) arrayListM81110a, false, false).toString());
    }

    /* JADX INFO: renamed from: a */
    private static void m81113a(int i, String str) {
        f73864h.put(i, str);
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<a> m81110a(File file, String str, int i) {
        ArrayList<String> arrayListM81077a = C23671g.m81077a(file, i);
        ArrayList<a> arrayList = new ArrayList<>();
        for (String str2 : arrayListM81077a) {
            a aVar = new a(str, false, false);
            if (aVar.m81157c(str2)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    private static String m81146m() {
        return C23678g.m81437U() + "pv.wa";
    }

    /* JADX INFO: renamed from: n */
    private static String m81147n() {
        return C23678g.m81437U() + "cdt.wa";
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81132b(String str, String str2) {
        boolean z;
        String string;
        byte[] bArrM81046a;
        byte[] bArrM81048a;
        if (C23671g.m81087a(str2)) {
            return true;
        }
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C23667c.m81041a(bArr, 0, C23667c.m81044a());
            C23667c.m81041a(bArr, 4, m81143j());
            C23667c.m81041a(bArr, 8, C23664a.m81018f());
            C23667c.m81041a(bArr, 12, C23668d.m81059d());
            bArrM81048a = C23667c.m81048a(bytes, bArr);
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        if (bArrM81048a != null) {
            bytes = bArrM81048a;
            z = true;
        } else {
            z = false;
        }
        if (str == null) {
            str = "unknown";
        }
        String str3 = C23678g.m81432P() ? "4ea4e41a3993" : "28ef1713347d";
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strM81098d = C23671g.m81098d(str3 + str + strValueOf + "AppChk#2014");
        if (strM81098d == null) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(m81149p());
            sb.append("?chk=");
            sb.append(strM81098d.substring(strM81098d.length() - 8, strM81098d.length()));
            sb.append("&vno=");
            sb.append(strValueOf);
            sb.append("&uuid=");
            sb.append(str);
            sb.append("&app=");
            sb.append(str3);
            if (z) {
                sb.append("&enc=aes");
            }
            string = sb.toString();
        }
        return (string == null || (bArrM81046a = C23667c.m81046a(string, bytes)) == null || !new String(bArrM81046a).contains("retcode=0")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static long m81148o() {
        Iterator<String> it = C23671g.m81077a(new File("/proc/meminfo"), 2).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next.contains("MemTotal:")) {
                try {
                    return Long.parseLong(next.replaceAll("\\D+", ""));
                } catch (NumberFormatException e) {
                    C23671g.m81082a(e);
                    return 0L;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m81143j() {
        return new byte[]{ByteCompanionObject.MAX_VALUE, 100, 110, 31};
    }

    /* JADX INFO: renamed from: b */
    public static void m81128b(String str) {
        synchronized (f73867k) {
            f73868l = str;
            C23666b.m81038a(C23673b.m81215k(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: p */
    private static String m81149p() {
        String strM81075a = f73868l;
        if (C23671g.m81087a(strM81075a)) {
            synchronized (f73867k) {
                try {
                    String str = "https://applog.uc.cn/collect";
                    if (C23678g.m81432P()) {
                        str = "https://gjapplog.ucweb.com/collect";
                    }
                    strM81075a = C23671g.m81075a(C23673b.m81215k(), str, true);
                    f73868l = strM81075a;
                } finally {
                }
            }
        }
        return strM81075a;
    }

    /* JADX INFO: renamed from: k */
    public static void m81144k() {
        synchronized (f73867k) {
            f73868l = null;
        }
    }
}
