package com.p1574uc.crashsdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import com.alibaba.fastjson.asm.Opcodes;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p157m.C4902f;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.utils.FileUtil;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.mxchip.nordicscanner.ScanResult;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.p1574uc.crashsdk.export.LogType;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23666b;
import com.p1574uc.crashsdk.p1575a.C23667c;
import com.p1574uc.crashsdk.p1575a.C23668d;
import com.p1574uc.crashsdk.p1575a.C23670f;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.C23672h;
import com.p1574uc.crashsdk.p1575a.RunnableC23669e;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.mtop.intf.MtopParamType;

/* JADX INFO: renamed from: com.uc.crashsdk.e */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23676e implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73973a = true;

    /* JADX INFO: renamed from: b */
    private static long f73979b;

    /* JADX INFO: renamed from: i */
    private static String f73985i;

    /* JADX INFO: renamed from: e */
    private final List<FileInputStream> f74003e = new ArrayList();

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f73980c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private static boolean f73981d = false;

    /* JADX INFO: renamed from: f */
    private static long f73982f = 0;

    /* JADX INFO: renamed from: g */
    private static long f73983g = -1;

    /* JADX INFO: renamed from: h */
    private static boolean f73984h = true;

    /* JADX INFO: renamed from: j */
    private static String f73986j = "";

    /* JADX INFO: renamed from: k */
    private static String f73987k = null;

    /* JADX INFO: renamed from: l */
    private static String f73988l = null;

    /* JADX INFO: renamed from: m */
    private static String f73989m = null;

    /* JADX INFO: renamed from: n */
    private static final Object f73990n = new Object();

    /* JADX INFO: renamed from: o */
    private static final Object f73991o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Object f73992p = new Object();

    /* JADX INFO: renamed from: q */
    private static final Object f73993q = new Object();

    /* JADX INFO: renamed from: r */
    private static final ArrayList<String> f73994r = new ArrayList<>();

    /* JADX INFO: renamed from: s */
    private static int f73995s = 0;

    /* JADX INFO: renamed from: t */
    private static String f73996t = null;

    /* JADX INFO: renamed from: u */
    private static boolean f73997u = false;

    /* JADX INFO: renamed from: v */
    private static String f73998v = null;

    /* JADX INFO: renamed from: w */
    private static String f73999w = null;

    /* JADX INFO: renamed from: x */
    private static final Object f74000x = new Object();

    /* JADX INFO: renamed from: y */
    private static final Object f74001y = new Object();

    /* JADX INFO: renamed from: z */
    private static Map<String, Integer> f74002z = null;

    /* JADX INFO: renamed from: A */
    private static String f73947A = null;

    /* JADX INFO: renamed from: B */
    private static int f73948B = -1;

    /* JADX INFO: renamed from: C */
    private static int f73949C = -1;

    /* JADX INFO: renamed from: D */
    private static int f73950D = -1;

    /* JADX INFO: renamed from: E */
    private static int f73951E = -1;

    /* JADX INFO: renamed from: F */
    private static int f73952F = -1;

    /* JADX INFO: renamed from: G */
    private static int f73953G = -1;

    /* JADX INFO: renamed from: H */
    private static int f73954H = -1;

    /* JADX INFO: renamed from: I */
    private static String f73955I = "?";

    /* JADX INFO: renamed from: J */
    private static boolean f73956J = false;

    /* JADX INFO: renamed from: K */
    private static boolean f73957K = false;

    /* JADX INFO: renamed from: L */
    private static int f73958L = 0;

    /* JADX INFO: renamed from: M */
    private static int f73959M = 0;

    /* JADX INFO: renamed from: N */
    private static boolean f73960N = false;

    /* JADX INFO: renamed from: O */
    private static RunnableC23669e f73961O = new RunnableC23669e(405);

    /* JADX INFO: renamed from: P */
    private static c f73962P = new c(0);

    /* JADX INFO: renamed from: Q */
    private static boolean f73963Q = false;

    /* JADX INFO: renamed from: R */
    private static final RunnableC23669e f73964R = new RunnableC23669e(TTAdConstant.IMAGE_URL_CODE);

    /* JADX INFO: renamed from: S */
    private static Thread.UncaughtExceptionHandler f73965S = null;

    /* JADX INFO: renamed from: T */
    private static Throwable f73966T = null;

    /* JADX INFO: renamed from: U */
    private static boolean f73967U = false;

    /* JADX INFO: renamed from: V */
    private static boolean f73968V = false;

    /* JADX INFO: renamed from: W */
    private static Runnable f73969W = null;

    /* JADX INFO: renamed from: X */
    private static final Object f73970X = new Object();

    /* JADX INFO: renamed from: Y */
    private static int f73971Y = 101;

    /* JADX INFO: renamed from: Z */
    private static Runnable f73972Z = new RunnableC23669e(407);

    /* JADX INFO: renamed from: aa */
    private static final Object f73974aa = new Object();

    /* JADX INFO: renamed from: ab */
    private static volatile boolean f73975ab = false;

    /* JADX INFO: renamed from: ac */
    private static ParcelFileDescriptor f73976ac = null;

    /* JADX INFO: renamed from: ad */
    private static boolean f73977ad = false;

    /* JADX INFO: renamed from: ae */
    private static boolean f73978ae = false;

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ int m81252J() {
        int i = f73958L + 1;
        f73958L = i;
        return i;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m81253K() {
        StringBuilder sbM81266X;
        if (C23673b.f73915d && (sbM81266X = m81266X()) != null) {
            JNIBridge.set(125, sbM81266X.toString());
        }
        f73957K = true;
        m81267Y();
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ int m81254L() {
        f73958L = 0;
        return 0;
    }

    public C23676e() {
        try {
            m81255M();
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m81255M() {
        int iM81423G = C23678g.m81423G();
        for (int i = 0; i < iM81423G; i++) {
            try {
                this.f74003e.add(new FileInputStream("/dev/null"));
            } catch (Exception e) {
                C23671g.m81082a(e);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static boolean m81256N() {
        if (C23678g.m81430N()) {
            return true;
        }
        return m81292a();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81292a() {
        if (f73982f == 0) {
            f73982f = 2L;
            if (m81343h(C23673b.m81198b("logs")) == 1) {
                f73982f = 1L;
            }
        }
        return f73982f == 1;
    }

    /* JADX INFO: renamed from: h */
    private static long m81343h(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public static long m81302b() {
        if (f73983g == -1) {
            f73983g = m81343h(C23673b.m81198b("local"));
        }
        return f73983g;
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$a */
    /* JADX INFO: compiled from: ProGuard */
    public static class a extends OutputStream {

        /* JADX INFO: renamed from: a */
        private final long f74004a;

        /* JADX INFO: renamed from: b */
        private final OutputStream f74005b;

        /* JADX INFO: renamed from: c */
        private int f74006c = 0;

        /* JADX INFO: renamed from: d */
        private int f74007d = 0;

        /* JADX INFO: renamed from: e */
        private boolean f74008e = false;

        public a(long j, OutputStream outputStream) {
            this.f74004a = j;
            this.f74005b = outputStream;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int m81376a(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            this.f74007d += i2;
            if (this.f74008e) {
                return 0;
            }
            int iM81475y = C23678g.m81475y();
            if (iM81475y > 0) {
                int i4 = this.f74006c;
                i3 = i4 + i2 > iM81475y ? iM81475y - i4 : i2;
            }
            this.f74006c += i3;
            if (this.f74004a != 0) {
                m81377b(new String(bArr, i, i3));
            } else {
                this.f74005b.write(bArr, i, i3);
            }
            if (i3 < i2) {
                this.f74008e = true;
            }
            return i3;
        }

        /* JADX INFO: renamed from: a */
        public final void m81378a() {
            try {
                if (this.f74007d - this.f74006c > 0) {
                    m81379a("\n");
                    m81379a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                m81379a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Integer.valueOf(this.f74007d), Integer.valueOf(this.f74006c), Integer.valueOf(C23678g.m81475y()), Integer.valueOf(this.f74007d - this.f74006c)));
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m81379a(String str) throws IOException {
            if (C23676e.f73984h && C23676e.m81256N()) {
                C23665a.m81035d("DEBUG", str);
            }
            if (this.f74004a != 0) {
                m81377b(str);
            } else {
                this.f74005b.write(str.getBytes("UTF-8"));
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            if (C23676e.f73984h && C23676e.m81256N()) {
                C23665a.m81035d("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i)));
            }
            if (this.f74004a != 0) {
                m81377b(String.format(Locale.US, "%c", Integer.valueOf(i)));
            } else {
                this.f74005b.write(i);
            }
            this.f74006c++;
            this.f74007d++;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            if (C23676e.f73984h && C23676e.m81256N()) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                if (i2 != 1 || bArr2[0] != 10) {
                    try {
                        C23665a.m81035d("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            m81376a(bArr, i, i2);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            if (C23676e.f73984h && C23676e.m81256N() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    C23665a.m81035d("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            m81376a(bArr, 0, bArr.length);
        }

        /* JADX INFO: renamed from: b */
        private void m81377b(String str) {
            if (C23673b.f73915d) {
                JNIBridge.nativeClientWriteData(this.f74004a, str);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static String m81346i(String str) {
        try {
            return str.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: O */
    private static String m81257O() {
        return C23678g.m81455e() + "_";
    }

    /* JADX INFO: renamed from: c */
    public static void m81316c() {
        f73985i = null;
    }

    /* JADX INFO: renamed from: d */
    public static String m81322d() {
        String str = f73985i;
        if (str != null) {
            return str;
        }
        String strM81348j = m81348j(null);
        f73985i = strM81348j;
        return strM81348j;
    }

    /* JADX INFO: renamed from: j */
    private static String m81348j(String str) {
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis()) + new Random().nextInt(65536);
        }
        return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", m81257O(), C23678g.m81434R(), C23678g.m81436T(), m81346i(Build.MODEL), m81346i(Build.VERSION.RELEASE), str);
    }

    /* JADX INFO: renamed from: P */
    private static String m81258P() {
        return C23673b.m81159B() ? "fg" : "bg";
    }

    /* JADX INFO: renamed from: Q */
    private static byte[] m81259Q() {
        byte[] bArr = null;
        int i = 1024;
        while (bArr == null && i > 0) {
            try {
                bArr = new byte[i];
            } catch (Throwable unused) {
                i /= 2;
                if (i < 16) {
                    return bArr;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: k */
    private static String m81351k(String str) {
        return String.format(Locale.US, "%s%s_%s_%s.log", m81322d(), m81356n(), m81258P(), str);
    }

    /* JADX INFO: renamed from: a */
    public static void m81279a(int i, Object[] objArr) {
        int i2;
        switch (i) {
            case 401:
                JNIBridge.nativeCmd(10, C23673b.m81166I() == 5 ? 1L : 0L, null, null);
                C23664a.f73797c = true;
                C23664a.m81008a(false);
                f73957K = true;
                m81267Y();
                m81373y();
                return;
            case 402:
                Object obj = f73970X;
                synchronized (obj) {
                    try {
                        if (f73969W == null) {
                            return;
                        }
                        f73968V = true;
                        if (C23673b.m81221q()) {
                            return;
                        }
                        if (!C23668d.m81060e()) {
                            C23665a.m81034c("DEBUG", C23668d.m81057b());
                            return;
                        }
                        if (!m81326d(LogType.UNEXP_TYPE)) {
                            C23665a.m81035d("DEBUG", "unexp sample miss");
                            return;
                        }
                        int iNativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(C23678g.m81465o(), C23678g.m81466p());
                        if (iNativeGenerateUnexpLog != 0) {
                            C23677f.m81393a(11);
                            if ((iNativeGenerateUnexpLog & LogType.UNEXP_KILL_PROCESS) != 0) {
                                f73971Y = 105;
                                i2 = 30;
                            } else if ((iNativeGenerateUnexpLog & 8448) != 0) {
                                f73971Y = 104;
                                i2 = 31;
                            } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                f73971Y = 106;
                                i2 = 32;
                            } else {
                                if ((iNativeGenerateUnexpLog & LogType.UNEXP_ANR) != 0) {
                                    f73971Y = 103;
                                    C23677f.m81393a(10);
                                } else if ((iNativeGenerateUnexpLog & 2304) != 0) {
                                    f73971Y = 107;
                                    C23677f.m81393a(29);
                                } else {
                                    f73971Y = 102;
                                }
                                m81291a(true);
                            }
                            C23677f.m81393a(i2);
                            m81291a(true);
                        }
                        synchronized (obj) {
                            f73969W = null;
                            break;
                        }
                        return;
                    } finally {
                    }
                }
            case 403:
                m81300aa();
                return;
            case 404:
            default:
                if (!f73973a) {
                    throw new AssertionError();
                }
                return;
            case 405:
                f73957K = false;
                StringBuilder sbM81266X = m81266X();
                String strM81211g = C23673b.m81211g();
                if (sbM81266X != null) {
                    C23671g.m81085a(new File(strM81211g), sbM81266X.toString());
                    return;
                }
                return;
            case 406:
                if (!f73973a && objArr == null) {
                    throw new AssertionError();
                }
                m81287a((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                return;
            case 407:
                try {
                    C23664a.m81016d();
                    return;
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                    return;
                }
            case 408:
                synchronized (f73974aa) {
                    try {
                        if (!f73975ab && C23678g.m81431O() && C23673b.m81230z()) {
                            C23673b.m81223s();
                            C23672h.m81139f();
                            C23677f.m81408c();
                            if (C23673b.m81163F()) {
                                m81245C();
                            }
                            if (C23678g.m81431O()) {
                                m81290a(Calendar.getInstance());
                            }
                            f73975ab = true;
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                m81324d(false);
                return;
            case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                m81299a(false, true);
                return;
            case TTAdConstant.IMAGE_CODE /* 411 */:
                if (C23673b.f73915d) {
                    JNIBridge.set(28, m81326d(LogType.NATIVE_TYPE));
                    JNIBridge.set(29, m81326d(LogType.ANR_TYPE));
                    return;
                }
                return;
            case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                if (!f73963Q && C23673b.m81159B() && C23678g.m81427K()) {
                    m81305b(C23671g.m81073a());
                    return;
                }
                if (f73963Q) {
                    if (C23673b.m81159B() && C23678g.m81427K()) {
                        return;
                    }
                    try {
                        C23671g.m81073a().unregisterReceiver(f73962P);
                        f73963Q = false;
                        return;
                    } catch (Throwable th2) {
                        C23671g.m81082a(th2);
                        return;
                    }
                }
                return;
            case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                JNIBridge.cmd(8);
                return;
            case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                try {
                    if (m81325d(C23671g.m81073a())) {
                        return;
                    }
                    int i3 = f73959M + 1;
                    f73959M = i3;
                    if (i3 < 10) {
                        m81265W();
                        return;
                    } else {
                        if (C23673b.f73915d) {
                            JNIBridge.set(130, "(get failed)");
                            return;
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    C23671g.m81082a(th3);
                    return;
                }
            case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                if (!f73973a && objArr == null) {
                    throw new AssertionError();
                }
                long jLongValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= jLongValue) {
                    C23672h.m81140g();
                    C23677f.m81393a(100);
                    m81324d(true);
                    C23677f.m81390a(true);
                    C23672h.m81126b();
                } else {
                    C23672h.m81141h();
                    C23672h.m81142i();
                    C23672h.m81135c();
                }
                m81290a(calendar);
                break;
                break;
            case 416:
                break;
        }
        m81264V();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81313b(int i, Object[] objArr) {
        if (i == 451) {
            if (f73973a || objArr != null) {
                return m81296a((String) objArr[0], (d) objArr[1]);
            }
            throw new AssertionError();
        }
        if (i == 452) {
            if (!f73973a && objArr == null) {
                throw new AssertionError();
            }
            String str = (String) objArr[0];
            d dVar = (d) objArr[1];
            return C23671g.m81086a(new File(str), String.format(Locale.US, "%d %d %d %d", Long.valueOf(dVar.f74009a), Long.valueOf(dVar.f74010b), Integer.valueOf(dVar.f74011c), Integer.valueOf(dVar.f74012d)).getBytes());
        }
        if (f73973a) {
            return false;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: R */
    private static String m81260R() {
        if (C23673b.m81163F() && !f73981d) {
            return "ucebujava";
        }
        return LogType.JAVA_TYPE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m81291a(boolean z) {
        File[] fileArrListFiles;
        try {
            if (C23673b.m81229y() && (fileArrListFiles = new File(C23678g.m81438V()).listFiles()) != null) {
                int iM81462l = C23678g.m81462l();
                int iM81463m = C23678g.m81463m();
                if (fileArrListFiles.length < Math.min(iM81462l, iM81463m)) {
                    return;
                }
                Object[] objArr = 0;
                int i = 0;
                int i2 = 0;
                for (File file : fileArrListFiles) {
                    if (m81314b(file)) {
                        i++;
                    } else {
                        i2++;
                    }
                }
                int i3 = (!z || i < iM81462l) ? 0 : (i - iM81462l) + 1;
                int i4 = (z || i2 < iM81463m) ? 0 : (i2 - iM81463m) + 1;
                if (i3 == 0 && i4 == 0) {
                    return;
                }
                Arrays.sort(fileArrListFiles, new b(objArr == true ? 1 : 0));
                int i5 = i3;
                int i6 = i4;
                for (File file2 : fileArrListFiles) {
                    boolean zM81314b = m81314b(file2);
                    if (zM81314b && i5 > 0) {
                        C23665a.m81030a("crashsdk", "Delete oldest crash log: " + file2.getPath());
                        file2.delete();
                        i5 += -1;
                    } else if (!zM81314b && i6 > 0) {
                        C23665a.m81030a("crashsdk", "Delete oldest custom log: " + file2.getPath());
                        file2.delete();
                        i6 += -1;
                    }
                    if (i5 == 0 && i6 == 0) {
                        break;
                    }
                }
                C23677f.m81394a(16, i3 + i4);
                if (i3 > 0) {
                    C23677f.m81394a(22, i3);
                }
                if (i4 > 0) {
                    C23677f.m81394a(23, i4);
                }
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$b */
    /* JADX INFO: compiled from: ProGuard */
    public static class b implements Comparator<File> {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m81308b(OutputStream outputStream, String str, String str2) {
        String strM81366s;
        String strNativeGet;
        try {
            outputStream.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m81289a(th, outputStream);
        }
        try {
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), m81356n()).getBytes("UTF-8"));
            Object[] objArr = new Object[3];
            objArr[0] = m81329e();
            if (C23671g.m81087a(f73988l)) {
                m81261S();
            }
            objArr[1] = f73988l;
            objArr[2] = m81334f();
            outputStream.write(String.format(locale, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", objArr).getBytes("UTF-8"));
        } catch (Throwable th2) {
            m81289a(th2, outputStream);
        }
        try {
            Locale locale2 = Locale.US;
            outputStream.write(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)).getBytes("UTF-8"));
            outputStream.write(("Build fingerprint: '" + Build.FINGERPRINT + "'\n").getBytes("UTF-8"));
            Object[] objArr2 = new Object[4];
            objArr2[0] = m81277a(new Date(f73979b));
            objArr2[1] = Long.valueOf(Runtime.getRuntime().maxMemory());
            objArr2[2] = C23671g.m81096d();
            objArr2[3] = C23673b.m81159B() ? "fg" : "bg";
            outputStream.write(String.format(locale2, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", objArr2).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m81289a(th3, outputStream);
        }
        try {
            Locale locale3 = Locale.US;
            outputStream.write(String.format(locale3, "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n", C23678g.m81434R(), C23678g.m81435S(), C23678g.m81436T(), Integer.valueOf(C23664a.m81014c())).getBytes("UTF-8"));
            String str3 = "0";
            String str4 = "";
            if (C23673b.f73915d) {
                String strNativeGet2 = JNIBridge.nativeGet(1, 0L, null);
                strNativeGet = JNIBridge.nativeGet(2, 0L, null);
                str3 = strNativeGet2;
            } else {
                strNativeGet = "";
            }
            outputStream.write(String.format(locale3, "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n", "3.3.0.0", str3, "200915125514", strNativeGet, "release").getBytes("UTF-8"));
            if (str != null) {
                str4 = str;
            }
            outputStream.write(("Report Name: " + str4.substring(str4.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th4) {
            m81289a(th4, outputStream);
        }
        try {
            if (f73978ae) {
                strM81366s = m81366s("UUID");
            } else {
                strM81366s = f73947A;
            }
            outputStream.write(String.format("UUID: %s\n", strM81366s).getBytes("UTF-8"));
            outputStream.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            m81289a(th5, outputStream);
        }
        try {
            String strM81162E = C23673b.m81162E();
            if (C23671g.m81087a(strM81162E)) {
                strM81162E = "(none)";
            }
            outputStream.write(("Activity: " + strM81162E + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            m81289a(th6, outputStream);
        }
        m81283a(outputStream);
        try {
            C23664a.m81001a(outputStream, "UTF-8");
            if (f73978ae) {
                f73984h = false;
                outputStream.write(m81366s(MtopParamType.HEADER).getBytes("UTF-8"));
                f73984h = true;
            }
        } catch (Throwable th7) {
            m81289a(th7, outputStream);
        }
        m81283a(outputStream);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:6|(3:73|7|(4:11|(3:13|(2:15|76)(1:77)|16)|75|17))|18|(8:63|20|67|21|25|(1:27)|28|(1:(1:31)(1:32)))|(2:71|33)|(11:35|65|36|44|69|45|(1:49)|52|(1:56)|59|60)(8:42|69|45|(2:47|49)|52|(2:54|56)|59|60)|43|44|69|45|(0)|52|(0)|59|60) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0106, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013d, code lost:
    
        com.p1574uc.crashsdk.p1575a.C23671g.m81082a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7 A[Catch: all -> 0x0106, TryCatch #3 {all -> 0x0106, blocks: (B:45:0x00d1, B:47:0x00d7, B:49:0x00df, B:52:0x0108, B:54:0x010e, B:56:0x0116), top: B:69:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010e A[Catch: all -> 0x0106, TryCatch #3 {all -> 0x0106, blocks: (B:45:0x00d1, B:47:0x00d7, B:49:0x00df, B:52:0x0108, B:54:0x010e, B:56:0x0116), top: B:69:0x00d1 }] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m81329e() {
        String str;
        String str2;
        Method declaredMethod;
        String str3;
        String str4;
        if (!C23671g.m81087a(f73986j)) {
            return f73986j;
        }
        String str5 = null;
        try {
            Field declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null && (obj instanceof String[])) {
                String[] strArr = (String[]) obj;
                StringBuilder sb = new StringBuilder();
                int length = strArr.length;
                int i = 0;
                boolean z = true;
                while (i < length) {
                    String str6 = strArr[i];
                    if (!z) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.append(str6);
                    i++;
                    z = false;
                }
                f73986j = sb.toString();
            }
        } catch (Throwable unused) {
        }
        if (C23671g.m81087a(f73986j)) {
            try {
                str3 = Build.CPU_ABI;
            } catch (Throwable unused2) {
                str3 = null;
            }
            try {
                str4 = Build.CPU_ABI2;
            } catch (Throwable unused3) {
                str4 = null;
            }
            boolean z2 = !C23671g.m81087a(str3);
            if (z2) {
                f73986j = str3;
            }
            if (!C23671g.m81087a(str4)) {
                if (z2) {
                    f73986j += SymbolExpUtil.SYMBOL_COMMA;
                    f73986j += str4;
                } else {
                    f73986j = str4;
                }
            }
        }
        try {
            declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th = th;
            str = null;
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
            str = (String) declaredMethod.invoke(null, "ro.product.cpu.abi", null);
            try {
                str2 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi2", null);
            } catch (Throwable th2) {
                th = th2;
                C23671g.m81082a(th);
                str2 = null;
            }
            str5 = str;
            if (!C23671g.m81087a(str5) && !f73986j.contains(str5)) {
                f73986j += SymbolExpUtil.SYMBOL_COMMA;
                f73986j += str5;
            }
            if (!C23671g.m81087a(str2) && !f73986j.contains(str2)) {
                f73986j += SymbolExpUtil.SYMBOL_COMMA;
                f73986j += str2;
            }
            return f73986j;
        }
        str2 = null;
        if (!C23671g.m81087a(str5)) {
            f73986j += SymbolExpUtil.SYMBOL_COMMA;
            f73986j += str5;
        }
        if (!C23671g.m81087a(str2)) {
            f73986j += SymbolExpUtil.SYMBOL_COMMA;
            f73986j += str2;
        }
        return f73986j;
        C23671g.m81082a(th);
        str2 = null;
        str5 = str;
        if (!C23671g.m81087a(str5)) {
        }
        if (!C23671g.m81087a(str2)) {
        }
        return f73986j;
    }

    /* JADX INFO: renamed from: f */
    public static String m81334f() {
        if (C23671g.m81087a(f73987k)) {
            m81261S();
        }
        return f73987k;
    }

    /* JADX INFO: renamed from: S */
    private static void m81261S() {
        String strTrim;
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        String strTrim2 = "-";
        try {
            strTrim = Build.HARDWARE;
        } catch (Throwable th2) {
            C23671g.m81082a(th2);
            strTrim = "-";
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith("Hardware")) {
                            strTrim = line.substring(line.indexOf(SymbolExpUtil.SYMBOL_COLON) + 1).trim();
                        } else if (line.startsWith("Processor")) {
                            strTrim2 = line.substring(line.indexOf(SymbolExpUtil.SYMBOL_COLON) + 1).trim();
                        }
                        i++;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            C23671g.m81082a(th);
                            C23671g.m81080a(fileReader);
                        } catch (Throwable th4) {
                            C23671g.m81080a(fileReader);
                            C23671g.m81080a(bufferedReader);
                            throw th4;
                        }
                    }
                } while (i < 2);
                C23671g.m81080a(fileReader);
            } catch (Throwable th5) {
                bufferedReader = null;
                th = th5;
            }
        } catch (Throwable th6) {
            bufferedReader = null;
            th = th6;
            fileReader = null;
        }
        C23671g.m81080a(bufferedReader);
        f73987k = strTrim;
        f73988l = strTrim2;
    }

    /* JADX INFO: renamed from: g */
    public static String m81338g() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("JavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / 1024);
            sb.append(" kB\n");
            sb.append("JavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / 1024);
            sb.append(" kB\n");
            sb.append("NativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb.append(" kB\n");
            sb.append("NativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / 1024);
            sb.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) C23671g.m81073a().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb.append("availMem:   ");
                    sb.append(memoryInfo.availMem / 1024);
                    sb.append(" kB\n");
                    sb.append("threshold:  ");
                    sb.append(memoryInfo.threshold / 1024);
                    sb.append(" kB\n");
                    sb.append("lowMemory:  ");
                    sb.append(memoryInfo.lowMemory);
                    sb.append("\n");
                }
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
            return sb.toString();
        } catch (Throwable th2) {
            C23671g.m81082a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81275a(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{C4902f.f15209bf, "-ef"}).getInputStream()));
            boolean zM81092b = C23671g.m81092b(str);
            boolean zM81092b2 = C23671g.m81092b(str2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (!zM81092b || !line.contains(str)) {
                        if ((zM81092b2 && line.contains(str2)) || (line.indexOf(47) < 0 && line.indexOf(46) > 0)) {
                        }
                    }
                    byteArrayOutputStream.write(line.getBytes("UTF-8"));
                    byteArrayOutputStream.write("\n".getBytes("UTF-8"));
                } else {
                    return byteArrayOutputStream.toString("UTF-8");
                }
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return "exception exists.";
        }
    }

    /* JADX INFO: renamed from: a */
    private static BufferedReader m81271a(InputStreamReader inputStreamReader) {
        BufferedReader bufferedReader = null;
        int i = 8192;
        while (bufferedReader == null && i > 0) {
            try {
                bufferedReader = new BufferedReader(inputStreamReader, i);
            } catch (Throwable unused) {
                i /= 2;
                if (i < 512) {
                    return bufferedReader;
                }
            }
        }
        return bufferedReader;
    }

    /* JADX INFO: renamed from: a */
    private static void m81283a(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m81289a(th, outputStream);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m81307b(OutputStream outputStream) {
        BufferedReader bufferedReaderM81271a = null;
        try {
            try {
                outputStream.write("logcat:\n".getBytes("UTF-8"));
            } finally {
            }
            if (C23678g.m81464n() <= 0) {
                try {
                    outputStream.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
                } catch (Throwable th) {
                    m81289a(th, outputStream);
                }
                m81283a(outputStream);
                return;
            }
            int iM81464n = C23678g.m81464n();
            bufferedReaderM81271a = m81271a(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", "events", "-b", "main", "-v", "threadtime", "-t", String.valueOf(iM81464n)}).getInputStream()));
            if (bufferedReaderM81271a == null) {
                try {
                    outputStream.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                } catch (Throwable th2) {
                    m81289a(th2, outputStream);
                }
                m81283a(outputStream);
                return;
            }
            f73984h = false;
            int i = 0;
            int i2 = 0;
            while (true) {
                String line = bufferedReaderM81271a.readLine();
                if (line != null) {
                    i++;
                    if (i2 < iM81464n && !line.contains(" I auditd ") && !line.contains(" I liblog ")) {
                        outputStream.write(line.getBytes("UTF-8"));
                        outputStream.write("\n".getBytes("UTF-8"));
                        i2++;
                    }
                } else {
                    try {
                        break;
                    } catch (Throwable th3) {
                        m81289a(th3, outputStream);
                    }
                }
                m81283a(outputStream);
                return;
            }
            outputStream.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i), Integer.valueOf(i2)).getBytes("UTF-8"));
            f73984h = true;
            m81283a(outputStream);
            return;
            m81283a(outputStream);
            return;
        } finally {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m81317c(OutputStream outputStream) {
        HashSet hashSet;
        Throwable th;
        File[] fileArrListFiles;
        try {
            outputStream.write("disk info:\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m81289a(th2, outputStream);
        }
        if (f73978ae) {
            f73984h = false;
            try {
                outputStream.write(m81366s("FSSTAT").getBytes("UTF-8"));
            } catch (Throwable th3) {
                m81289a(th3, outputStream);
            }
            f73984h = true;
        } else {
            try {
                hashSet = new HashSet();
                try {
                    m81286a(outputStream, m81273a(new File(C23671g.m81089b())), hashSet);
                } catch (Throwable th4) {
                    th = th4;
                    m81289a(th, outputStream);
                }
            } catch (Throwable th5) {
                hashSet = null;
                th = th5;
            }
            try {
                m81286a(outputStream, m81273a(Environment.getExternalStorageDirectory()), hashSet);
                File file = new File("/storage");
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            m81286a(outputStream, m81273a(file2), hashSet);
                        }
                    }
                }
            } catch (Throwable th6) {
                m81289a(th6, outputStream);
            }
        }
        m81283a(outputStream);
    }

    /* JADX INFO: renamed from: a */
    private static String m81273a(File file) {
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (Throwable unused) {
            canonicalPath = null;
        }
        return C23671g.m81087a(canonicalPath) ? file.getPath() : canonicalPath;
    }

    /* JADX INFO: renamed from: a */
    private static void m81286a(OutputStream outputStream, String str, Set<String> set) {
        if (C23671g.m81087a(str) || set.contains(str) || str.equals("/storage/emulated")) {
            return;
        }
        set.add(str);
        try {
            StatFs statFs = new StatFs(str);
            long jM81270a = m81270a(statFs, "getBlockCountLong", "getBlockCount");
            long jM81270a2 = m81270a(statFs, "getBlockSizeLong", "getBlockSize");
            if ((jM81270a / 1024) * jM81270a2 < FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                return;
            }
            long jM81270a3 = m81270a(statFs, "getAvailableBlocksLong", "getAvailableBlocks");
            long jM81270a4 = m81270a(statFs, "getFreeBlocksLong", "getFreeBlocks");
            try {
                Locale locale = Locale.US;
                outputStream.write(String.format(locale, "%s:\n", str).getBytes("UTF-8"));
                double d2 = jM81270a2;
                outputStream.write(String.format(locale, "  total:      %d kB\n", Long.valueOf((long) (((jM81270a * 1.0d) * d2) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  available:  %d kB\n", Long.valueOf((long) (((jM81270a3 * 1.0d) * d2) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  free:       %d kB\n", Long.valueOf((long) (((jM81270a4 * 1.0d) * d2) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  block size: %d B\n\n", Long.valueOf(jM81270a2)).getBytes("UTF-8"));
            } catch (Throwable th) {
                m81289a(th, outputStream);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m81270a(StatFs statFs, String str, String str2) {
        try {
            Method declaredMethod = StatFs.class.getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(statFs, new Object[0]);
            if (objInvoke != null && (objInvoke instanceof Long)) {
                return ((Long) objInvoke).longValue();
            }
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, new Class[0]);
            declaredMethod2.setAccessible(true);
            Object objInvoke2 = declaredMethod2.invoke(statFs, new Object[0]);
            if (objInvoke2 == null || !(objInvoke2 instanceof Integer)) {
                return 0L;
            }
            return ((Integer) objInvoke2).intValue();
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m81323d(OutputStream outputStream) {
        int iM81424H;
        if (C23673b.f73915d) {
            String strM81219o = C23673b.m81219o();
            f73984h = false;
            if (1 == JNIBridge.cmd(17, strM81219o)) {
                File file = new File(strM81219o);
                try {
                    byte[] bArrM81100e = C23671g.m81100e(file);
                    if (bArrM81100e != null) {
                        outputStream.write(bArrM81100e);
                    }
                } catch (Throwable th) {
                    m81289a(th, outputStream);
                }
                try {
                    file.delete();
                } catch (Throwable th2) {
                    m81289a(th2, outputStream);
                }
                f73984h = true;
                m81283a(outputStream);
            }
            f73984h = true;
            return;
        }
        File[] fileArrListFiles = null;
        try {
            iM81424H = C23678g.m81424H();
        } catch (Throwable th3) {
            th = th3;
            iM81424H = 900;
        }
        try {
            fileArrListFiles = new File("/proc/self/fd").listFiles();
            if (fileArrListFiles == null) {
                outputStream.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
            } else {
                outputStream.write(String.format(Locale.US, "opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), Integer.valueOf(iM81424H)).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            th = th4;
            m81289a(th, outputStream);
        }
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length >= iM81424H) {
                    outputStream.write("opened files:\n".getBytes("UTF-8"));
                    StringBuilder sb = new StringBuilder();
                    try {
                        for (File file2 : fileArrListFiles) {
                            sb.append(file2.getName());
                            sb.append(" -> ");
                            sb.append(file2.getCanonicalPath());
                            sb.append("\n");
                        }
                    } catch (Throwable th5) {
                        m81289a(th5, outputStream);
                    }
                    outputStream.write(sb.toString().getBytes("UTF-8"));
                }
            } catch (Throwable th6) {
                m81289a(th6, outputStream);
            }
        }
        m81283a(outputStream);
    }

    /* JADX INFO: renamed from: e */
    private static void m81330e(OutputStream outputStream) {
        int iM81425I;
        int length;
        File[] fileArrListFiles = null;
        try {
            iM81425I = C23678g.m81425I();
            try {
                fileArrListFiles = new File("/proc/self/task").listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                length = fileArrListFiles.length;
                if (length < iM81425I) {
                    return;
                }
            } catch (Throwable th) {
                th = th;
                C23671g.m81082a(th);
                length = 0;
            }
        } catch (Throwable th2) {
            th = th2;
            iM81425I = 300;
        }
        if (fileArrListFiles == null) {
            return;
        }
        try {
            outputStream.write("threads info:\n".getBytes("UTF-8"));
            outputStream.write(String.format(Locale.US, "threads count: %d, dump limit: %d.\n", Integer.valueOf(length), Integer.valueOf(iM81425I)).getBytes("UTF-8"));
            outputStream.write(" tid     name\n".getBytes("UTF-8"));
            for (File file : fileArrListFiles) {
                outputStream.write(String.format(Locale.US, "%5s %s\n", file.getName(), m81352l(C23671g.m81074a(new File(file.getPath(), "comm"), 128, false))).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            m81289a(th3, outputStream);
        }
        m81283a(outputStream);
    }

    /* JADX INFO: renamed from: f */
    private static void m81336f(OutputStream outputStream) {
        BufferedReader bufferedReader;
        int iIndexOf;
        if (C23673b.f73915d) {
            try {
                outputStream.write("solib build id:\n".getBytes("UTF-8"));
            } catch (Throwable th) {
                m81289a(th, outputStream);
            }
            FileReader fileReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
                try {
                    bufferedReader = new BufferedReader(fileReader2, 512);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.endsWith(".so") && (iIndexOf = line.indexOf(47)) != -1) {
                                String strSubstring = line.substring(iIndexOf);
                                if (strSubstring.contains("/data/") || strSubstring.contains(C23664a.f73795a)) {
                                    if (!arrayList.contains(strSubstring)) {
                                        arrayList.add(strSubstring);
                                        if (f73978ae) {
                                            try {
                                                outputStream.write((String.format("$^%s`%s^$", "SOBUILDID", strSubstring) + "\n").getBytes("UTF-8"));
                                            } catch (Throwable th2) {
                                                m81289a(th2, outputStream);
                                            }
                                        } else {
                                            outputStream.write(String.format(Locale.US, "%s: %s\n", strSubstring, JNIBridge.nativeGet(3, 0L, strSubstring)).getBytes("UTF-8"));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileReader = fileReader2;
                            try {
                                m81289a(th, outputStream);
                                C23671g.m81080a(fileReader);
                                C23671g.m81080a(bufferedReader);
                                m81283a(outputStream);
                            } catch (Throwable th4) {
                                C23671g.m81080a(fileReader);
                                C23671g.m81080a(bufferedReader);
                                throw th4;
                            }
                        }
                    }
                    C23671g.m81080a(fileReader2);
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = null;
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
            }
            C23671g.m81080a(bufferedReader);
            m81283a(outputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81281a(a aVar) {
        try {
            aVar.m81379a(String.format(Locale.US, "log end: %s\n", m81356n()));
        } catch (Throwable th) {
            m81289a(th, aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m81306b(a aVar) {
        f73984h = false;
        try {
            aVar.write((m81366s("LOG_END") + "\n").getBytes("UTF-8"));
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        f73984h = true;
    }

    /* JADX INFO: renamed from: a */
    public static int m81269a(OutputStream outputStream, String str, int i) {
        int i2 = 0;
        if (str == null) {
            m81283a(outputStream);
            return 0;
        }
        try {
            String strM81036a = C23666b.m81036a(str);
            if (strM81036a == null) {
                strM81036a = "file: '" + str + "' not found or decode failed!";
            }
            int length = strM81036a.length();
            if (length <= i + 32) {
                i = length;
            }
            if (i > 0) {
                try {
                    outputStream.write(strM81036a.getBytes("UTF-8"), 0, i);
                    outputStream.write("\n".getBytes("UTF-8"));
                } catch (Throwable th) {
                    th = th;
                    i2 = i;
                    m81289a(th, outputStream);
                    i = i2;
                }
            }
            if (i < strM81036a.length()) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(strM81036a.length() - i)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        m81283a(outputStream);
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static int m81301b(OutputStream outputStream, String str, int i) {
        int i2;
        DataInputStream dataInputStream;
        int i3;
        DataInputStream dataInputStream2 = null;
        int i4 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                byte[] bArrM81259Q = m81259Q();
                if (bArrM81259Q == null) {
                    outputStream.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    return 0;
                }
                dataInputStream = new DataInputStream(new FileInputStream(file));
                i3 = 0;
                i2 = 0;
                boolean z = false;
                while (true) {
                    try {
                        int i5 = dataInputStream.read(bArrM81259Q);
                        if (i5 == -1) {
                            break;
                        }
                        i3 += i5;
                        int i6 = i - i2;
                        if (i5 <= i6 + 32) {
                            i6 = i5;
                        }
                        if (i6 > 0 && !z) {
                            outputStream.write(bArrM81259Q, 0, i6);
                            i2 += i6;
                        }
                        if (!z) {
                            z = i6 < i5 || i2 >= i;
                        }
                    } catch (Throwable th) {
                        th = th;
                        i4 = i2;
                        dataInputStream2 = dataInputStream;
                        try {
                            m81289a(th, outputStream);
                            C23671g.m81080a(dataInputStream2);
                            i2 = i4;
                        } finally {
                            C23671g.m81080a(dataInputStream2);
                        }
                    }
                }
            } else {
                outputStream.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                dataInputStream = null;
                i3 = 0;
                i2 = 0;
            }
            if (i2 > 0) {
                outputStream.write("\n".getBytes("UTF-8"));
            }
            if (i2 < i3) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(i3 - i2)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        m81283a(outputStream);
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static String m81272a(int i) {
        try {
            String strM81074a = C23671g.m81074a(new File(String.format(Locale.US, "/proc/%d/cmdline", Integer.valueOf(i))), 128, false);
            if (C23671g.m81092b(strM81074a)) {
                return m81352l(strM81074a);
            }
            return "unknown";
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return "unknown";
        }
    }

    /* JADX INFO: renamed from: l */
    private static String m81352l(String str) {
        if (C23671g.m81092b(str)) {
            int iIndexOf = str.indexOf(0);
            if (iIndexOf >= 0) {
                str = str.substring(0, iIndexOf);
            }
            return str.trim();
        }
        return "";
    }

    /* JADX INFO: renamed from: h */
    public static String m81344h() {
        String str = f73989m;
        if (str != null) {
            return str;
        }
        String strM81272a = m81272a(Process.myPid());
        f73989m = strM81272a;
        return strM81272a;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02e2 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #25 {all -> 0x0053, blocks: (B:19:0x0040, B:56:0x010c, B:87:0x0189, B:93:0x0198, B:95:0x019c, B:100:0x01b0, B:99:0x01ad, B:106:0x01bb, B:126:0x0202, B:131:0x0216, B:154:0x02cc, B:160:0x02de, B:162:0x02e2, B:167:0x02f6, B:166:0x02f3, B:178:0x030a, B:180:0x030e, B:185:0x0322, B:184:0x031f, B:186:0x0324, B:191:0x0330, B:177:0x0307, B:172:0x02fe, B:159:0x02db, B:136:0x022e, B:130:0x0213, B:125:0x01ff, B:115:0x01d2, B:111:0x01c4, B:105:0x01b8, B:92:0x0195, B:86:0x0186, B:82:0x0165, B:77:0x013e, B:72:0x0129, B:66:0x011e, B:61:0x0115, B:55:0x0109, B:51:0x00fb, B:47:0x00ee, B:32:0x0095, B:25:0x004f, B:18:0x003d, B:79:0x0142, B:68:0x0123, B:116:0x01d5, B:118:0x01d9, B:121:0x01ed, B:123:0x01f3, B:96:0x019e, B:33:0x0098, B:40:0x00c4, B:42:0x00ca, B:44:0x00d4, B:39:0x00c1, B:34:0x00a1, B:36:0x00b2, B:187:0x032a, B:163:0x02e4, B:101:0x01b2, B:48:0x00f1, B:168:0x02f8, B:13:0x0032, B:15:0x0036, B:74:0x012e, B:107:0x01be, B:173:0x0301, B:83:0x0168, B:52:0x00fe, B:21:0x0049, B:112:0x01c7, B:127:0x0208, B:88:0x018f, B:57:0x010f, B:29:0x0057, B:155:0x02d5, B:62:0x0118, B:181:0x0310), top: B:244:0x0032, inners: #0, #1, #2, #4, #6, #8, #9, #10, #11, #12, #13, #14, #16, #17, #18, #19, #20, #21, #22, #23, #24, #26, #27, #28, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x030e A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #25 {all -> 0x0053, blocks: (B:19:0x0040, B:56:0x010c, B:87:0x0189, B:93:0x0198, B:95:0x019c, B:100:0x01b0, B:99:0x01ad, B:106:0x01bb, B:126:0x0202, B:131:0x0216, B:154:0x02cc, B:160:0x02de, B:162:0x02e2, B:167:0x02f6, B:166:0x02f3, B:178:0x030a, B:180:0x030e, B:185:0x0322, B:184:0x031f, B:186:0x0324, B:191:0x0330, B:177:0x0307, B:172:0x02fe, B:159:0x02db, B:136:0x022e, B:130:0x0213, B:125:0x01ff, B:115:0x01d2, B:111:0x01c4, B:105:0x01b8, B:92:0x0195, B:86:0x0186, B:82:0x0165, B:77:0x013e, B:72:0x0129, B:66:0x011e, B:61:0x0115, B:55:0x0109, B:51:0x00fb, B:47:0x00ee, B:32:0x0095, B:25:0x004f, B:18:0x003d, B:79:0x0142, B:68:0x0123, B:116:0x01d5, B:118:0x01d9, B:121:0x01ed, B:123:0x01f3, B:96:0x019e, B:33:0x0098, B:40:0x00c4, B:42:0x00ca, B:44:0x00d4, B:39:0x00c1, B:34:0x00a1, B:36:0x00b2, B:187:0x032a, B:163:0x02e4, B:101:0x01b2, B:48:0x00f1, B:168:0x02f8, B:13:0x0032, B:15:0x0036, B:74:0x012e, B:107:0x01be, B:173:0x0301, B:83:0x0168, B:52:0x00fe, B:21:0x0049, B:112:0x01c7, B:127:0x0208, B:88:0x018f, B:57:0x010f, B:29:0x0057, B:155:0x02d5, B:62:0x0118, B:181:0x0310), top: B:244:0x0032, inners: #0, #1, #2, #4, #6, #8, #9, #10, #11, #12, #13, #14, #16, #17, #18, #19, #20, #21, #22, #23, #24, #26, #27, #28, #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0335  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m81276a(Throwable th, String str, long j, boolean z) {
        a aVar;
        a aVar2 = null;
        try {
            if (!C23673b.m81169L()) {
                C23678g.m81445a();
                m81291a(true);
            }
            aVar = new a(j, j == 0 ? new FileOutputStream(str) : null);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                if (C23673b.f73915d) {
                    JNIBridge.set(Opcodes.IAND, str);
                }
            } catch (Throwable th3) {
                C23671g.m81082a(th3);
            }
            m81308b(aVar, str, m81260R());
            if (z) {
                try {
                    aVar.flush();
                } catch (Throwable th4) {
                    C23671g.m81082a(th4);
                }
            }
            try {
                aVar.write(("Process Name: '" + m81344h() + "'\n").getBytes("UTF-8"));
                aVar.write(("Thread Name: '" + Thread.currentThread().getName() + "'\n").getBytes("UTF-8"));
            } catch (Throwable th5) {
                C23671g.m81082a(th5);
            }
            try {
                aVar.write("Back traces starts.\n".getBytes("UTF-8"));
                try {
                    Field declaredField = Throwable.class.getDeclaredField("detailMessage");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(th);
                    if (obj != null) {
                        declaredField.set(th, ((String) obj).replaceAll("\n\t", "\n->  "));
                    }
                } catch (Throwable th6) {
                    C23671g.m81082a(th6);
                }
                String message = th.getMessage();
                if (message != null && !message.equals(th.getLocalizedMessage())) {
                    aVar.write(("Message: " + message + "\n").getBytes("UTF-8"));
                }
            } catch (Throwable th7) {
                C23671g.m81082a(th7);
            }
            try {
                th.printStackTrace(new PrintStream(aVar));
            } catch (Throwable th8) {
                C23671g.m81082a(th8);
            }
            try {
                aVar.write("Back traces ends.\n".getBytes("UTF-8"));
            } catch (Throwable th9) {
                C23671g.m81082a(th9);
            }
            m81283a((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th10) {
                C23671g.m81082a(th10);
            }
            try {
                C23664a.m81002a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            } catch (Throwable th11) {
                C23671g.m81082a(th11);
            }
            if (z) {
                try {
                    aVar.flush();
                } catch (Throwable th12) {
                    C23671g.m81082a(th12);
                }
            }
            try {
                aVar.write("meminfo:\n".getBytes("UTF-8"));
                m81301b(aVar, "/proc/meminfo", 10240);
            } catch (Throwable th13) {
                m81289a(th13, aVar);
            }
            try {
                String str2 = String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()));
                aVar.write("status:\n".getBytes("UTF-8"));
                m81301b(aVar, str2, 10240);
            } catch (Throwable th14) {
                m81289a(th14, aVar);
            }
            try {
                aVar.write(("memory info:\n" + m81338g()).getBytes("UTF-8"));
            } catch (Throwable th15) {
                m81289a(th15, aVar);
            }
            m81283a((OutputStream) aVar);
            m81340g(aVar);
            try {
                C23664a.m81004a(aVar, "UTF-8", (ArrayList<String>) null);
            } catch (Throwable th16) {
                m81289a(th16, aVar);
            }
            if (f73978ae) {
                f73984h = false;
                try {
                    aVar.write(m81366s("JAVADUMPFILES").getBytes("UTF-8"));
                } catch (Throwable th17) {
                    m81289a(th17, aVar);
                }
                f73984h = true;
            }
            try {
                aVar.flush();
            } catch (Throwable th18) {
                C23671g.m81082a(th18);
            }
            m81307b((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th19) {
                C23671g.m81082a(th19);
            }
            try {
                aVar.write("battery info:\n".getBytes("UTF-8"));
            } catch (Throwable th20) {
                m81289a(th20, aVar);
            }
            try {
                if (f73978ae) {
                    f73984h = false;
                    aVar.write(m81366s("BATTERYINFO").getBytes("UTF-8"));
                    f73984h = true;
                } else {
                    StringBuilder sbM81266X = m81266X();
                    if (sbM81266X != null) {
                        aVar.write(sbM81266X.toString().getBytes("UTF-8"));
                    }
                }
            } catch (Throwable th21) {
                m81289a(th21, aVar);
            }
            m81283a((OutputStream) aVar);
            m81317c(aVar);
            try {
                aVar.write("device status:\n".getBytes("UTF-8"));
            } catch (Throwable th22) {
                m81289a(th22, aVar);
            }
            if (!f73978ae) {
                try {
                    Locale locale = Locale.US;
                    aVar.write(String.format(locale, "has root: %s\n", Boolean.valueOf(C23671g.m81099e())).getBytes("UTF-8"));
                    String str3 = Build.TAGS;
                    String str4 = str3 != null ? str3 : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("build tags: ");
                    sb.append(str4);
                    if (C23671g.m81101f()) {
                        sb.append(" (default root)");
                    }
                    sb.append("\n");
                    aVar.write(sb.toString().getBytes("UTF-8"));
                    String strM81103h = C23671g.m81103h();
                    if (C23671g.m81092b(strM81103h)) {
                        aVar.write(String.format(locale, "su binary: %s\n", strM81103h).getBytes("UTF-8"));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("su permission: ");
                        sb2.append(C23671g.m81102g() ? "valid (" : "invalid (");
                        sb2.append(C23671g.m81104i());
                        sb2.append(")\n");
                        aVar.write(sb2.toString().getBytes("UTF-8"));
                    }
                } catch (Throwable th23) {
                    th = th23;
                    m81289a(th, aVar);
                }
                m81283a((OutputStream) aVar);
                m81323d(aVar);
                m81330e(aVar);
                C23664a.m81013b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                if (f73978ae) {
                }
                aVar.flush();
                C23664a.m81003a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                if (f73978ae) {
                }
                aVar.m81378a();
                m81281a(aVar);
                aVar.flush();
                if (j != 0) {
                }
                C23671g.m81080a(aVar);
            } else {
                try {
                    f73984h = false;
                    aVar.write(m81366s("DEVICESTATUS").getBytes("UTF-8"));
                    f73984h = true;
                } catch (Throwable th24) {
                    th = th24;
                    m81289a(th, aVar);
                }
                m81283a((OutputStream) aVar);
                m81323d(aVar);
                m81330e(aVar);
                try {
                    C23664a.m81013b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                } catch (Throwable th25) {
                    m81289a(th25, aVar);
                }
                if (f73978ae) {
                    f73984h = false;
                    try {
                        aVar.write(m81366s("JAVACACHEDINFOS").getBytes("UTF-8"));
                    } catch (Throwable th26) {
                        m81289a(th26, aVar);
                    }
                    f73984h = true;
                }
                try {
                    aVar.flush();
                } catch (Throwable th27) {
                    C23671g.m81082a(th27);
                }
                try {
                    C23664a.m81003a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                } catch (Throwable th28) {
                    m81289a(th28, aVar);
                }
                if (f73978ae) {
                    f73984h = false;
                    try {
                        aVar.write(m81366s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                    } catch (Throwable th29) {
                        m81289a(th29, aVar);
                    }
                    f73984h = true;
                }
                aVar.m81378a();
                m81281a(aVar);
                try {
                    aVar.flush();
                } catch (Throwable th30) {
                    C23671g.m81082a(th30);
                }
                if (j != 0) {
                    m81306b(aVar);
                }
                C23671g.m81080a(aVar);
            }
        } catch (Throwable th31) {
            th = th31;
            aVar2 = aVar;
            try {
                m81289a(th, aVar2);
            } finally {
                if (j != 0) {
                    m81306b(aVar2);
                }
                C23671g.m81080a(aVar2);
            }
        }
        if (!f73978ae) {
            m81365r(str);
        }
        try {
            m81310b(!f73978ae ? m81274a(m81354m(str)) : str, LogType.JAVA_TYPE);
        } catch (Throwable th32) {
            C23671g.m81082a(th32);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    private static void m81340g(OutputStream outputStream) {
        String strM81025m;
        try {
            outputStream.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m81289a(th, outputStream);
        }
        try {
            if (f73978ae) {
                strM81025m = m81366s("LASTVER");
            } else {
                strM81025m = C23664a.m81025m();
            }
            outputStream.write(String.format(Locale.US, "last version: '%s'\n", strM81025m).getBytes("UTF-8"));
        } catch (Throwable th2) {
            m81289a(th2, outputStream);
        }
        try {
            ArrayList<String> arrayList = f73994r;
            synchronized (arrayList) {
                try {
                    if (f73996t != null) {
                        outputStream.write(String.format(Locale.US, "generating log: %s\n", f73996t).getBytes("UTF-8"));
                    }
                    if (f73995s > 0 || arrayList.size() > 0) {
                        outputStream.write(String.format(Locale.US, "generated %d logs, recent are:\n", Integer.valueOf(f73995s)).getBytes("UTF-8"));
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            outputStream.write(String.format(Locale.US, "* %s\n", it.next()).getBytes("UTF-8"));
                        }
                    }
                } finally {
                }
            }
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "dumping all threads: %s\n", Boolean.valueOf(f73997u)).getBytes("UTF-8"));
            String str = f73998v;
            if (str != null) {
                outputStream.write(String.format(locale, "dumping threads: %s\n", str).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            m81289a(th3, outputStream);
        }
        m81283a(outputStream);
    }

    /* JADX INFO: renamed from: m */
    private static String m81354m(String str) {
        String strM81037a = C23666b.m81037a(str, C23678g.m81473w(), C23678g.m81472v());
        if (!str.equals(strM81037a)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        return strM81037a;
    }

    /* JADX INFO: renamed from: a */
    public static String m81274a(String str) {
        int iLastIndexOf;
        int iIndexOf;
        int i;
        int iIndexOf2;
        File file;
        byte[] bArrM81100e;
        byte[] bArrM81052b;
        if (!C23678g.m81474x() || (iLastIndexOf = str.lastIndexOf(47)) <= 0 || (iIndexOf = str.indexOf(95, iLastIndexOf)) <= iLastIndexOf || (iIndexOf2 = str.indexOf(95, (i = iIndexOf + 1))) <= iIndexOf) {
            return str;
        }
        String strM81098d = C23671g.m81098d("CrashSDK" + str.substring(iLastIndexOf + 1, iIndexOf) + str.substring(i, iIndexOf2));
        if (strM81098d == null || (bArrM81100e = C23671g.m81100e((file = new File(str)))) == null || bArrM81100e.length <= 0) {
            return str;
        }
        try {
            bArrM81052b = C23667c.m81052b(bArrM81100e, strM81098d.substring(0, 16).getBytes());
        } catch (Throwable th) {
            C23671g.m81082a(th);
            bArrM81052b = null;
        }
        if (bArrM81052b == null) {
            return str;
        }
        String str2 = str + ".ec";
        File file2 = new File(str2 + ".tmp");
        if (!C23671g.m81086a(file2, bArrM81052b)) {
            return str;
        }
        if (!file2.renameTo(new File(str2))) {
            file2.delete();
            return str;
        }
        file.delete();
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m81289a(Throwable th, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
        }
        C23671g.m81082a(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02fa A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x0068, B:149:0x03c8, B:20:0x0070, B:22:0x0080, B:24:0x0092, B:27:0x00b0, B:29:0x00c0, B:33:0x00cf, B:44:0x00fb, B:40:0x00ed, B:64:0x01c9, B:66:0x01dd, B:68:0x01e1, B:69:0x01e3, B:71:0x01e8, B:72:0x01ea, B:73:0x01ef, B:83:0x0213, B:85:0x0232, B:87:0x0238, B:89:0x0241, B:90:0x0247, B:92:0x0266, B:93:0x0274, B:95:0x0286, B:97:0x0296, B:98:0x02a7, B:112:0x02eb, B:115:0x02fa, B:118:0x0309, B:121:0x031b, B:123:0x0329, B:125:0x0336, B:128:0x033d, B:132:0x034a, B:134:0x0356, B:136:0x036f, B:137:0x0374, B:139:0x0383, B:141:0x0390, B:147:0x03b4, B:152:0x03da, B:154:0x03e1, B:156:0x03e8, B:158:0x03ef, B:160:0x03f6, B:162:0x03fd, B:168:0x040f, B:170:0x0416, B:172:0x041d, B:174:0x0424, B:166:0x0408, B:140:0x038a, B:142:0x03a8, B:144:0x03ac, B:100:0x02af, B:102:0x02b5, B:105:0x02bd, B:107:0x02c1, B:109:0x02d5, B:111:0x02d9, B:77:0x01fa, B:79:0x0208, B:81:0x020e, B:63:0x01c6, B:175:0x042c), top: B:194:0x000a, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bd  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m81287a(String str, boolean z, boolean z2) {
        Object obj;
        int i;
        boolean z3;
        boolean z4;
        File[] fileArr;
        int i2;
        int i3;
        int i4;
        String str2;
        int i5;
        File file;
        C23665a.m81030a("crashsdk", "crashsdk uploading logs");
        synchronized (f73990n) {
            try {
            } catch (Throwable th) {
                try {
                    C23671g.m81082a(th);
                    if (z2) {
                        obj = f73990n;
                    }
                } finally {
                }
            }
            if (C23671g.m81092b(str)) {
                String strM81438V = C23678g.m81438V();
                File file2 = new File(strM81438V);
                if (file2.exists()) {
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles == null) {
                        C23665a.m81032b("List folder failed: " + strM81438V);
                    } else {
                        int length = fileArrListFiles.length;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        int i13 = 0;
                        int i14 = 0;
                        boolean z5 = false;
                        boolean z6 = false;
                        boolean z7 = false;
                        while (true) {
                            if (i6 >= length) {
                                i = i9;
                                z3 = z5;
                                z4 = z6;
                                break;
                            }
                            File file3 = fileArrListFiles[i6];
                            if (file3.isFile()) {
                                String name = file3.getName();
                                fileArr = fileArrListFiles;
                                if (name.endsWith(".tmp")) {
                                    if ((System.currentTimeMillis() - file3.lastModified()) / 1000 > 30) {
                                        i2 = length;
                                        C23665a.m81032b("delete legacy tmp file: " + name);
                                        i8++;
                                        C23671g.m81084a(file3);
                                    }
                                    i3 = i12;
                                    i6++;
                                    fileArrListFiles = fileArr;
                                    i12 = i3;
                                    length = i2;
                                } else {
                                    i2 = length;
                                    z3 = z5;
                                    z4 = z6;
                                    if (file3.length() == 0) {
                                        i7++;
                                        C23671g.m81084a(file3);
                                    } else {
                                        if (z) {
                                            long jCurrentTimeMillis = (System.currentTimeMillis() - file3.lastModified()) / 1000;
                                            boolean z8 = jCurrentTimeMillis < 0 || (jCurrentTimeMillis >= 2 && (jCurrentTimeMillis >= 5 || !file3.getName().endsWith(".log")));
                                            C23665a.m81029a(String.format(Locale.US, "file: %s, modify interval: %d s, safe upload: %s", file3.getName(), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(z8)));
                                            if (!z8) {
                                                i9++;
                                            }
                                        }
                                        try {
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i = i9;
                                        }
                                        if (C23678g.m81461k()) {
                                            Matcher matcher = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher(file3.getName());
                                            if (matcher.matches()) {
                                                i = i9;
                                                try {
                                                    file = new File(C23678g.m81438V() + String.format(Locale.US, "%s%s_%s_%s.%s", m81348j(matcher.group(2)), m81356n(), m81258P(), matcher.group(1), matcher.group(3)));
                                                    C23665a.m81030a("crashsdk", "File " + file3.getPath() + " matches, rename to " + file.getPath());
                                                    file3.renameTo(file);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    C23671g.m81082a(th);
                                                }
                                            } else {
                                                i = i9;
                                                file = file3;
                                            }
                                            if (file != file3) {
                                                i13++;
                                            }
                                            file3 = file;
                                            String path = file3.getPath();
                                            boolean[] zArrM81357n = m81357n(path);
                                            String strM81303b = m81303b(path, zArrM81357n[0], zArrM81357n[1]);
                                            if (path != strM81303b) {
                                                if (zArrM81357n[0]) {
                                                    i12++;
                                                }
                                                if (zArrM81357n[1]) {
                                                    i10++;
                                                }
                                                file3 = new File(strM81303b);
                                            }
                                            File fileM81233a = C23675d.m81233a(file3);
                                            if (fileM81233a == null) {
                                                fileM81233a = null;
                                            } else if (file3 != fileM81233a && !file3.getName().equals(fileM81233a.getName()) && file3.exists()) {
                                                file3.delete();
                                            }
                                            if (fileM81233a == null) {
                                                C23665a.m81032b("onBeforeUploadLog return null, skip upload: " + file3.getAbsolutePath());
                                            } else {
                                                int iM81476z = C23678g.m81476z();
                                                if (iM81476z <= 0 || fileM81233a.length() < iM81476z) {
                                                    d dVar = new d((byte) 0);
                                                    dVar.f74010b = 0L;
                                                    dVar.f74009a = System.currentTimeMillis();
                                                    String strM81262T = m81262T();
                                                    if (new File(strM81262T).exists()) {
                                                        m81295a(strM81262T, new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, new Object[]{strM81262T, dVar}));
                                                    }
                                                    long jM81417A = C23678g.m81417A();
                                                    int iM81418B = C23678g.m81418B();
                                                    int iM81419C = C23678g.m81419C();
                                                    if (jM81417A >= 0) {
                                                        i3 = i12;
                                                        i4 = i13;
                                                        if (dVar.f74010b + fileM81233a.length() > jM81417A) {
                                                            dVar.f74013e = true;
                                                            str2 = "Reach max upload bytes: " + jM81417A;
                                                        }
                                                        C23665a.m81032b(str2);
                                                        if (!dVar.f74013e) {
                                                            i13 = i4;
                                                            z6 = z4;
                                                            i9 = i;
                                                            z5 = true;
                                                        } else if (dVar.f74015g) {
                                                            i13 = i4;
                                                            z5 = z3;
                                                            i9 = i;
                                                            z6 = true;
                                                        } else if (dVar.f74014f) {
                                                            i13 = i4;
                                                            z5 = z3;
                                                            z6 = z4;
                                                            i9 = i;
                                                            z7 = true;
                                                        } else {
                                                            String name2 = fileM81233a.getName();
                                                            if (name2.startsWith(m81257O())) {
                                                                String[] strArrSplit = name2.split("_", 10);
                                                                String str3 = strArrSplit.length == 9 ? strArrSplit[1] : null;
                                                                boolean z9 = str3 != null && str3.equals(C23678g.m81434R());
                                                                if (C23667c.m81042a(fileM81233a, fileM81233a.getName(), str)) {
                                                                    C23665a.m81031a("crashsdk", "Uploaded log: " + fileM81233a.getName(), null);
                                                                    if (z9) {
                                                                        C23677f.m81393a(13);
                                                                    }
                                                                    dVar.f74010b += fileM81233a.length();
                                                                    if (m81314b(fileM81233a)) {
                                                                        dVar.f74011c++;
                                                                    } else {
                                                                        dVar.f74012d++;
                                                                    }
                                                                    String strM81262T2 = m81262T();
                                                                    m81295a(strM81262T2, new RunnableC23669e(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME, new Object[]{strM81262T2, dVar}));
                                                                    fileM81233a.delete();
                                                                    i5 = 3;
                                                                    i14 = 0;
                                                                } else {
                                                                    i14++;
                                                                    if (z9) {
                                                                        C23677f.m81393a(14);
                                                                    }
                                                                    i5 = 3;
                                                                }
                                                                if (i14 >= i5) {
                                                                    C23665a.m81031a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                    i13 = i4;
                                                                    i12 = i3;
                                                                    break;
                                                                } else {
                                                                    i13 = i4;
                                                                    z5 = z3;
                                                                    z6 = z4;
                                                                    i9 = i;
                                                                }
                                                            }
                                                        }
                                                        i6++;
                                                        fileArrListFiles = fileArr;
                                                        i12 = i3;
                                                        length = i2;
                                                    } else {
                                                        i3 = i12;
                                                        i4 = i13;
                                                    }
                                                    if (!C23678g.m81456f()) {
                                                        if (m81314b(fileM81233a)) {
                                                            if (iM81418B >= 0 && dVar.f74011c >= iM81418B) {
                                                                dVar.f74015g = true;
                                                                str2 = "Reach max upload builtin log count: " + iM81418B;
                                                                C23665a.m81032b(str2);
                                                            }
                                                        } else if (iM81419C >= 0 && dVar.f74012d >= iM81419C) {
                                                            dVar.f74014f = true;
                                                            str2 = "Reach max upload custom log count: " + iM81419C;
                                                            C23665a.m81032b(str2);
                                                        }
                                                    }
                                                    if (!dVar.f74013e) {
                                                    }
                                                    i6++;
                                                    fileArrListFiles = fileArr;
                                                    i12 = i3;
                                                    length = i2;
                                                } else {
                                                    i11++;
                                                    C23671g.m81084a(fileM81233a);
                                                }
                                            }
                                            i3 = i12;
                                            z5 = z3;
                                            z6 = z4;
                                            i9 = i;
                                            i6++;
                                            fileArrListFiles = fileArr;
                                            i12 = i3;
                                            length = i2;
                                        }
                                    }
                                    i3 = i12;
                                    z5 = z3;
                                    z6 = z4;
                                    i6++;
                                    fileArrListFiles = fileArr;
                                    i12 = i3;
                                    length = i2;
                                }
                            } else {
                                C23671g.m81084a(file3);
                                fileArr = fileArrListFiles;
                            }
                            i2 = length;
                            i3 = i12;
                            i6++;
                            fileArrListFiles = fileArr;
                            i12 = i3;
                            length = i2;
                        }
                        if (i8 > 0) {
                            C23677f.m81394a(200, i8);
                        }
                        if (i7 > 0) {
                            C23677f.m81394a(15, i7);
                        }
                        if (i11 > 0) {
                            C23677f.m81394a(17, i11);
                        }
                        if (z3) {
                            C23677f.m81393a(19);
                        }
                        if (z4) {
                            C23677f.m81393a(20);
                        }
                        if (z7) {
                            C23677f.m81393a(21);
                        }
                        if (z3 || z4 || z7) {
                            C23677f.m81393a(18);
                        }
                        if (i12 > 0) {
                            C23677f.m81394a(24, i12);
                        }
                        if (i10 > 0) {
                            C23677f.m81394a(201, i10);
                        }
                        if (i13 > 0) {
                            C23677f.m81394a(25, i13);
                        }
                        if (i > 0) {
                            C23677f.m81394a(26, i);
                        }
                    }
                } else {
                    C23665a.m81030a("crashsdk", "Folder not exist: " + strM81438V);
                }
            } else {
                C23665a.m81030a("crashsdk", "upload url is empty!");
            }
            if (z2) {
                obj = f73990n;
                obj.notify();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m81347i() {
        return f73981d;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81299a(boolean z, boolean z2) {
        if (!f73981d) {
            if (C23673b.f73915d) {
                JNIBridge.set(1, true);
            }
            f73981d = true;
        }
        try {
            String strM81350k = m81350k();
            if (C23671g.m81087a(strM81350k)) {
                C23665a.m81030a("crashsdk", "CrashHandler url is empty!");
                return false;
            }
            Object obj = f73990n;
            synchronized (obj) {
                if (C23670f.m81068a(z ? 1 : 0, new RunnableC23669e(406, new Object[]{strM81350k, Boolean.valueOf(z2), Boolean.valueOf(z)})) && z) {
                    try {
                        obj.wait();
                    } catch (InterruptedException e) {
                        C23671g.m81082a(e);
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81312b(boolean z) {
        try {
            boolean zM81469s = C23678g.m81468r() && C23673b.m81163F() && !f73981d;
            if (!zM81469s) {
                zM81469s = C23678g.m81469s();
            }
            if (zM81469s) {
                if (z) {
                    String strM81350k = m81350k();
                    if (C23671g.m81087a(strM81350k)) {
                        return;
                    }
                    m81349j();
                    m81287a(strM81350k, false, false);
                    return;
                }
                m81299a(true, false);
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m81349j() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: T */
    private static String m81262T() {
        return C23678g.m81437U() + "bytes";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: a */
    private static boolean m81295a(String str, RunnableC23669e runnableC23669e) {
        boolean zM81063a;
        FileChannel channel;
        Exception e;
        synchronized (f73991o) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e2) {
                    C23671g.m81082a(e2);
                }
            }
            ?? r5 = 0;
            fileLockLock = null;
            FileLock fileLockLock = null;
            zM81063a = false;
            try {
                try {
                    try {
                        channel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th) {
                        th = th;
                        r5 = file;
                        C23671g.m81080a((Closeable) r5);
                        throw th;
                    }
                } catch (Exception e3) {
                    try {
                        C23671g.m81082a(e3);
                        channel = null;
                    } catch (Exception e4) {
                        channel = null;
                        e = e4;
                        C23671g.m81082a(e);
                        C23671g.m81080a(channel);
                        return zM81063a;
                    }
                }
                if (channel != null) {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e5) {
                        try {
                            C23671g.m81082a(e5);
                        } catch (Exception e6) {
                            e = e6;
                            C23671g.m81082a(e);
                        }
                    }
                }
                try {
                    zM81063a = runnableC23669e.m81063a();
                    C23671g.m81080a(channel);
                } finally {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e7) {
                            C23671g.m81082a(e7);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return zM81063a;
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$d */
    /* JADX INFO: compiled from: ProGuard */
    public static class d {

        /* JADX INFO: renamed from: a */
        long f74009a;

        /* JADX INFO: renamed from: b */
        long f74010b;

        /* JADX INFO: renamed from: c */
        int f74011c;

        /* JADX INFO: renamed from: d */
        int f74012d;

        /* JADX INFO: renamed from: e */
        boolean f74013e;

        /* JADX INFO: renamed from: f */
        boolean f74014f;

        /* JADX INFO: renamed from: g */
        boolean f74015g;

        private d() {
            this.f74009a = 0L;
            this.f74010b = 0L;
            this.f74011c = 0;
            this.f74012d = 0;
            this.f74013e = false;
            this.f74014f = false;
            this.f74015g = false;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81296a(String str, d dVar) {
        String strM81074a = C23671g.m81074a(new File(str), 64, false);
        if (strM81074a == null) {
            return false;
        }
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(strM81074a);
            if (matcher.find()) {
                long j = Long.parseLong(matcher.group(1));
                if (System.currentTimeMillis() - j < 86400000) {
                    dVar.f74010b = Long.parseLong(matcher.group(2));
                    dVar.f74011c = Integer.parseInt(matcher.group(3));
                    dVar.f74012d = Integer.parseInt(matcher.group(4));
                    dVar.f74009a = j;
                }
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81314b(File file) {
        int iIndexOf;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(95);
        if (iLastIndexOf <= 0 || (iIndexOf = name.indexOf(46, iLastIndexOf)) <= 0) {
            return false;
        }
        String strSubstring = name.substring(iLastIndexOf + 1, iIndexOf);
        return LogType.JAVA_TYPE.equals(strSubstring) || "ucebujava".equals(strSubstring) || LogType.NATIVE_TYPE.equals(strSubstring) || "ucebujni".equals(strSubstring) || LogType.UNEXP_TYPE.equals(strSubstring) || LogType.ANR_TYPE.equals(strSubstring);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean[] m81357n(String str) {
        int i;
        boolean zM81472v = C23678g.m81472v();
        boolean zM81474x = C23678g.m81474x();
        if (zM81472v || zM81474x) {
            if (str.endsWith(".tmp") || str.contains(".ec")) {
                zM81472v = false;
                zM81474x = false;
            } else {
                int iLastIndexOf = str.lastIndexOf(File.separatorChar);
                if (iLastIndexOf < 0) {
                    iLastIndexOf = 0;
                    i = 0;
                } else {
                    i = 0;
                }
                do {
                    iLastIndexOf = str.indexOf(95, iLastIndexOf);
                    if (iLastIndexOf >= 0) {
                        i++;
                        iLastIndexOf++;
                    }
                } while (iLastIndexOf >= 0);
                if (i == 8) {
                    String strM81473w = C23678g.m81473w();
                    if (!str.endsWith(".log")) {
                        if (C23671g.m81087a(strM81473w) || !str.endsWith(strM81473w)) {
                        }
                    } else if (C23671g.m81087a(strM81473w) || str.indexOf(".log", str.lastIndexOf(95)) != str.lastIndexOf(".log")) {
                    }
                    zM81472v = false;
                }
            }
        }
        return new boolean[]{zM81472v, zM81474x};
    }

    /* JADX INFO: renamed from: b */
    private static String m81303b(String str, boolean z, boolean z2) {
        if (z) {
            try {
                str = m81354m(str);
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }
        if (!z2) {
            return str;
        }
        try {
            return m81274a(str);
        } catch (Throwable th2) {
            C23671g.m81082a(th2);
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX INFO: renamed from: a */
    public static boolean m81298a(StringBuffer stringBuffer, String str, long j, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long j2;
        boolean z;
        boolean zM81294a;
        if (f73980c.get()) {
            C23665a.m81032b("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z2 = f73978ae || C23673b.m81169L();
        if (!z2 && !C23668d.m81060e()) {
            C23665a.m81034c("DEBUG", C23668d.m81057b());
            return false;
        }
        if (!m81326d(str)) {
            C23665a.m81035d("DEBUG", "custom log sample miss: " + str);
            return false;
        }
        if (m81268Z()) {
            C23665a.m81032b("Processing native crash, skip generate custom log: " + str);
            return false;
        }
        if (stringBuffer == null || str == null) {
            return false;
        }
        String strM81274a = C23678g.m81438V() + m81351k(str);
        ?? r11 = (j & 32) != 0 ? 1 : 0;
        if (z2) {
            long jNativeClientCreateConnection = C23673b.f73915d ? JNIBridge.nativeClientCreateConnection(strM81274a, "custom", str, r11) : 0L;
            if (jNativeClientCreateConnection == 0) {
                C23665a.m81035d("DEBUG", "skip custom log: " + str);
                return false;
            }
            j2 = jNativeClientCreateConnection;
        } else {
            if (m81297a(m81344h(), str, (boolean) r11)) {
                return false;
            }
            C23678g.m81445a();
            m81291a(false);
            j2 = 0;
        }
        synchronized (f73992p) {
            z = r11;
            zM81294a = m81294a(strM81274a, j2, stringBuffer, str, j, arrayList, arrayList2, arrayList3, str2);
        }
        if (zM81294a && !z2) {
            m81311b(m81344h(), str, z);
        }
        if (j2 != 0) {
            JNIBridge.nativeClientCloseConnection(j2);
        }
        if (!zM81294a) {
            return false;
        }
        if (!z2) {
            m81365r(strM81274a);
        }
        if (!z2) {
            strM81274a = m81274a(m81354m(strM81274a));
        }
        m81310b(strM81274a, str);
        if (z == 0 || z2) {
            return true;
        }
        try {
            m81299a(true, false);
            return true;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81297a(String str, String str2, boolean z) {
        if (!m81359o(str2)) {
            return false;
        }
        C23672h.m81124a(str, str2, true, z);
        C23665a.m81032b(String.format(Locale.US, "Custom log '%s' has reach max count!", str2));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m81311b(String str, String str2, boolean z) {
        C23672h.m81124a(str, str2, false, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: o */
    private static boolean m81359o(String str) {
        boolean z;
        boolean z2;
        FileWriter fileWriter;
        int i;
        synchronized (f73993q) {
            try {
                File file = new File(C23678g.m81437U() + "customlog");
                String strM81074a = C23671g.m81074a(file, 1024, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuffer stringBuffer = new StringBuffer();
                if (strM81074a != null) {
                    stringBuffer.append(strM81074a);
                    Matcher matcher = Pattern.compile("([^\\n\\r\\t\\s]+) (\\d+) (\\d+)").matcher(stringBuffer);
                    for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
                        if (str.equals(matcher.group(1))) {
                            long j = Long.parseLong(matcher.group(2));
                            if (jCurrentTimeMillis - j < 86400000) {
                                try {
                                    i = Integer.parseInt(matcher.group(3));
                                } catch (Exception e) {
                                    C23671g.m81082a(e);
                                    i = 0;
                                }
                            } else {
                                i = 0;
                                j = jCurrentTimeMillis;
                            }
                            int iM81420D = C23678g.m81420D();
                            z2 = iM81420D >= 0 && i >= iM81420D;
                            stringBuffer.replace(matcher.start(), matcher.end(), String.format(Locale.US, "%s %d %d", str, Long.valueOf(j), Integer.valueOf(i + 1)));
                            z = true;
                        }
                    }
                    z = false;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                if (!z) {
                    stringBuffer.append(String.format(Locale.US, "%s %d 1\n", str, Long.valueOf(jCurrentTimeMillis)));
                }
                ?? r1 = 0;
                FileWriter fileWriter2 = null;
                try {
                    try {
                        fileWriter = new FileWriter(file);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    String string = stringBuffer.toString();
                    int length = string.length();
                    fileWriter.write(string, 0, length);
                    C23671g.m81080a(fileWriter);
                    r1 = length;
                } catch (Exception e3) {
                    e = e3;
                    fileWriter2 = fileWriter;
                    C23671g.m81082a(e);
                    C23671g.m81080a(fileWriter2);
                    r1 = fileWriter2;
                } catch (Throwable th2) {
                    th = th2;
                    r1 = fileWriter;
                    C23671g.m81080a((Closeable) r1);
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    private static void m81282a(a aVar, String str, long j) {
        String strNativeDumpThreads;
        String str2 = null;
        if (C23673b.f73915d) {
            try {
                aVar.flush();
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
            strNativeDumpThreads = JNIBridge.nativeDumpThreads(str, j);
            if (f73978ae || strNativeDumpThreads == null || strNativeDumpThreads.length() >= 512 || !strNativeDumpThreads.startsWith("/") || strNativeDumpThreads.indexOf(10) >= 0) {
                str2 = strNativeDumpThreads;
            } else {
                if (!new File(strNativeDumpThreads).exists()) {
                    str2 = "Can not found " + strNativeDumpThreads;
                }
                String str3 = str2;
                str2 = strNativeDumpThreads;
                strNativeDumpThreads = str3;
            }
        } else {
            strNativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (strNativeDumpThreads != null) {
            try {
                aVar.write(strNativeDumpThreads.getBytes("UTF-8"));
                aVar.write("\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
            m81283a((OutputStream) aVar);
        } else if (str2 != null && !f73978ae) {
            m81301b(aVar, str2, 1048576);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            aVar.flush();
        } catch (Throwable th3) {
            C23671g.m81082a(th3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m81294a(String str, long j, StringBuffer stringBuffer, String str2, long j2, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str3) {
        FileOutputStream fileOutputStream;
        a aVar;
        if (j == 0) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                aVar = null;
                C23671g.m81082a(th);
                if (aVar != null) {
                }
            }
        } else {
            fileOutputStream = null;
        }
        try {
            aVar = new a(j, fileOutputStream);
            try {
                synchronized (f73994r) {
                    try {
                        f73996t = str;
                        if (C23673b.f73915d) {
                            JNIBridge.set(Opcodes.IAND, f73996t);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                C23671g.m81082a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = null;
        }
        if (aVar != null) {
            return false;
        }
        if ((j2 & 1) != 0) {
            try {
                m81308b(aVar, str, str2);
            } finally {
                try {
                } finally {
                }
            }
        }
        try {
            aVar.write(stringBuffer.toString().getBytes());
            aVar.write("\n".getBytes("UTF-8"));
            aVar.flush();
        } catch (Throwable th4) {
            m81289a(th4, aVar);
        }
        m81283a((OutputStream) aVar);
        if ((j2 & 4) != 0) {
            m81307b((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th5) {
                C23671g.m81082a(th5);
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            C23664a.m81004a(aVar, "UTF-8", arrayList);
        }
        if (arrayList2 != null && arrayList2.size() > 0) {
            C23664a.m81003a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            C23664a.m81013b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
        }
        if (str3 != null) {
            try {
                aVar.flush();
            } catch (Throwable th6) {
                m81289a(th6, aVar);
            }
            try {
                aVar.write("threads dump:\n".getBytes("UTF-8"));
            } catch (Throwable th7) {
                m81289a(th7, aVar);
            }
            f73984h = false;
            f73998v = str3;
            try {
                m81282a(aVar, str3, j);
            } catch (Throwable th8) {
                m81289a(th8, aVar);
            }
            f73998v = null;
            f73984h = true;
        }
        if ((j2 & 8) != 0 && j == 0) {
            try {
                aVar.flush();
            } catch (Throwable th9) {
                m81289a(th9, aVar);
            }
            try {
                aVar.write("all threads dump:\n".getBytes("UTF-8"));
            } catch (Throwable th10) {
                m81289a(th10, aVar);
            }
            f73997u = true;
            try {
                m81282a(aVar, "all", 0L);
            } catch (Throwable th11) {
                m81289a(th11, aVar);
            }
            f73997u = false;
        }
        if ((j2 & 16) != 0) {
            m81336f(aVar);
        }
        if ((j2 & 2) != 0) {
            aVar.m81378a();
            m81281a(aVar);
        }
        if (j != 0) {
            m81306b(aVar);
        }
        try {
            ArrayList<String> arrayList4 = f73994r;
            synchronized (arrayList4) {
                try {
                    f73995s++;
                    String str4 = f73996t;
                    if (str4 != null) {
                        arrayList4.add(str4);
                        if (arrayList4.size() > 3) {
                            arrayList4.remove(0);
                        }
                        if (C23673b.f73915d) {
                            JNIBridge.set(ScanResult.TX_POWER_NOT_PRESENT, f73996t);
                        }
                        f73996t = null;
                    }
                    if (C23673b.f73915d) {
                        JNIBridge.set(25, f73995s);
                    }
                } finally {
                }
            }
        } catch (Throwable th12) {
            C23671g.m81082a(th12);
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static String m81350k() {
        String strM81075a = f73999w;
        if (C23671g.m81087a(strM81075a)) {
            synchronized (f74000x) {
                try {
                    strM81075a = C23671g.m81075a(C23673b.m81213i(), C23678g.m81432P() ? "https://up4-intl.ucweb.com/upload" : "https://up4.ucweb.com/upload", true);
                    f73999w = strM81075a;
                } finally {
                }
            }
        }
        return strM81075a;
    }

    /* JADX INFO: renamed from: b */
    public static void m81309b(String str) {
        synchronized (f74000x) {
            f73999w = str;
            C23666b.m81038a(C23673b.m81213i(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m81353l() {
        synchronized (f74000x) {
            f73999w = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81318c(String str) {
        synchronized (f74001y) {
            C23666b.m81038a(C23673b.m81216l(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81326d(String str) {
        if (f73978ae) {
            return true;
        }
        try {
            return m81361p(str);
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x001c, B:11:0x0027, B:12:0x0031, B:40:0x00b3, B:52:0x00d9, B:59:0x00f4, B:55:0x00e4, B:66:0x0101, B:69:0x010b, B:13:0x0037, B:15:0x003f, B:16:0x0048, B:18:0x0050, B:20:0x0058, B:22:0x0060, B:28:0x006f, B:30:0x0079, B:32:0x0086, B:34:0x0090, B:35:0x009b, B:37:0x00a5), top: B:73:0x0003 }] */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m81361p(String str) {
        boolean z;
        int iIntValue;
        Integer num;
        synchronized (f74001y) {
            try {
                z = false;
                if (f74002z == null) {
                    f74002z = m81363q(C23671g.m81075a(C23673b.m81216l(), "all:1", false));
                }
                if (f74002z.containsKey("all")) {
                    num = f74002z.get("all");
                } else if (f74002z.containsKey(str)) {
                    num = f74002z.get(str);
                } else {
                    boolean z2 = LogType.JAVA_TYPE.equals(str) || LogType.NATIVE_TYPE.equals(str) || LogType.ANR_TYPE.equals(str) || LogType.UNEXP_TYPE.equals(str);
                    if (z2 && f74002z.containsKey(AVErrorInfo.CRASH)) {
                        num = f74002z.get(AVErrorInfo.CRASH);
                    } else if (!z2 && f74002z.containsKey("nocrash")) {
                        num = f74002z.get("nocrash");
                    } else if (f74002z.containsKey("other")) {
                        num = f74002z.get("other");
                    } else {
                        iIntValue = 1;
                        if (iIntValue != 0) {
                            long j = iIntValue;
                            if (j < 0) {
                                long j2 = j == -2 ? 7L : j == -3 ? 15L : j == -4 ? 60L : 30L;
                                long jM81010b = C23664a.m81010b();
                                long jCurrentTimeMillis = jM81010b == 0 ? -1L : (System.currentTimeMillis() - jM81010b) / 86400000;
                                j = jCurrentTimeMillis <= j2 ? 1L : jCurrentTimeMillis - j2;
                            }
                            if (j == 1 || j <= 0 || System.currentTimeMillis() % j == 0) {
                                z = true;
                            }
                        }
                    }
                }
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: q */
    private static Map<String, Integer> m81363q(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split(SymbolExpUtil.SYMBOL_VERTICALBAR, 30)) {
            String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COLON, 3);
            if (strArrSplit.length == 2) {
                String strTrim = strArrSplit[0].trim();
                if (!C23671g.m81087a(strTrim)) {
                    int i = 1;
                    try {
                        i = Integer.parseInt(strArrSplit[1].trim(), 10);
                    } catch (Throwable th) {
                        C23671g.m81082a(th);
                    }
                    map.put(strTrim, Integer.valueOf(i));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: m */
    public static void m81355m() {
        if (f73978ae) {
            return;
        }
        C23670f.m81069a(1, new RunnableC23669e(TTAdConstant.IMAGE_CODE), 1000L);
    }

    /* JADX INFO: renamed from: n */
    public static String m81356n() {
        return m81277a(new Date());
    }

    /* JADX INFO: renamed from: a */
    private static String m81277a(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    /* JADX INFO: renamed from: o */
    public static void m81358o() {
        f73979b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: r */
    private static void m81365r(String str) {
        if (C23678g.m81467q()) {
            try {
                m81300aa();
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
            if (str == null || "".equals(str)) {
                return;
            }
            try {
                File file = new File(C23678g.m81439W());
                if (!file.exists()) {
                    file.mkdirs();
                }
                C23665a.m81030a("crashsdk", "copy log to: " + file);
                C23671g.m81081a(new File(str), file);
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m81310b(String str, String str2) {
        try {
            C23675d.m81237a(str, m81344h(), str2);
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m81360p() {
        String strM81074a;
        Throwable th;
        File file;
        if (C23671g.m81087a(f73947A)) {
            String string = null;
            try {
                file = new File(C23678g.m81437U() + "unique");
            } catch (Throwable th2) {
                strM81074a = string;
                th = th2;
            }
            if (file.exists()) {
                strM81074a = C23671g.m81074a(file, 48, false);
                try {
                    if (strM81074a != null) {
                        try {
                            if (strM81074a.length() == 36) {
                                string = strM81074a.replaceAll("[^0-9a-zA-Z-]", "-");
                            }
                        } catch (Exception e) {
                            C23671g.m81082a(e);
                            string = strM81074a;
                        }
                    } else {
                        string = strM81074a;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    C23671g.m81082a(th);
                    string = strM81074a;
                }
                f73947A = string;
            }
            if (C23671g.m81087a(string)) {
                C23673b.m81164G();
                string = UUID.randomUUID().toString();
                if (!C23671g.m81087a(string)) {
                    C23671g.m81086a(file, string.getBytes());
                }
            }
            f73947A = string;
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m81362q() {
        return f73947A;
    }

    /* JADX INFO: renamed from: s */
    private static String m81366s(String str) {
        return String.format("$^%s^$", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m81285a(OutputStream outputStream, String str, String str2, int i, boolean z, boolean z2) {
        f73984h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s`%d`%d,%d^$", str, str2, Integer.valueOf(i), Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0)).getBytes("UTF-8"));
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        f73984h = true;
        m81283a(outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m81284a(OutputStream outputStream, String str, String str2) {
        f73984h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s^$", str, str2).getBytes("UTF-8"));
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        f73984h = true;
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$c */
    /* JADX INFO: compiled from: ProGuard */
    public static class c extends BroadcastReceiver {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
                int unused = C23676e.f73948B = intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1);
                int unused2 = C23676e.f73949C = intent.getIntExtra("scale", -1);
                int unused3 = C23676e.f73950D = intent.getIntExtra("voltage", -1);
                int unused4 = C23676e.f73951E = intent.getIntExtra("health", -1);
                int unused5 = C23676e.f73952F = intent.getIntExtra("plugged", -1);
                int unused6 = C23676e.f73953G = intent.getIntExtra("status", -1);
                int unused7 = C23676e.f73954H = intent.getIntExtra("temperature", -1);
                String unused8 = C23676e.f73955I = intent.getStringExtra("technology");
                if (C23676e.m81252J() >= 2) {
                    C23676e.m81253K();
                    C23676e.m81254L();
                    return;
                }
                return;
            }
            if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                boolean unused9 = C23676e.f73956J = "android.intent.action.BATTERY_LOW".equals(action);
                C23676e.m81253K();
            } else if ("android.intent.action.ANR".equals(action)) {
                try {
                    C23676e.m81325d(context);
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private static boolean m81263U() {
        return Build.VERSION.SDK_INT < 29;
    }

    /* JADX INFO: renamed from: a */
    public static void m81280a(Context context) {
        try {
            if (m81263U()) {
                context.registerReceiver(new c((byte) 0), new IntentFilter("android.intent.action.ANR"), null, C23670f.m81064a(3));
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m81325d(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (true) {
            if (it.hasNext()) {
                ActivityManager.ProcessErrorStateInfo next = it.next();
                if (next.pid == iMyPid) {
                    f73960N = true;
                    if (m81256N()) {
                        C23665a.m81035d("crashsdk", "ANR occurred in process: " + next.processName);
                    }
                    if (C23673b.f73915d) {
                        JNIBridge.set(130, next.longMsg);
                    }
                }
            } else if (C23673b.f73915d) {
                m81264V();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: V */
    private static void m81264V() {
        if (f73960N || C23673b.m81163F() || C23673b.m81169L()) {
            return;
        }
        JNIBridge.cmd(18);
    }

    /* JADX INFO: renamed from: r */
    public static void m81364r() {
        f73960N = false;
        if (!C23673b.m81159B()) {
            C23670f.m81069a(3, new RunnableC23669e(416), 11000L);
        }
        if (m81263U()) {
            return;
        }
        f73959M = 0;
        m81265W();
    }

    /* JADX INFO: renamed from: W */
    private static void m81265W() {
        C23670f.m81069a(3, new RunnableC23669e(TTAdConstant.VIDEO_URL_CODE), 1000L);
    }

    /* JADX INFO: renamed from: X */
    private static StringBuilder m81266X() {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("level: ");
            sb.append(f73948B);
            sb.append("\n");
            sb.append("scale: ");
            sb.append(f73949C);
            sb.append("\n");
            switch (f73951E) {
                case 1:
                    str = " (Unknown)";
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb.append("health: ");
            sb.append(f73951E);
            sb.append(str);
            sb.append("\n");
            int i = f73952F;
            String str2 = i != 0 ? i != 1 ? i != 2 ? i != 4 ? " (?)" : " (Wireless)" : " (USB port)" : " (AC charger)" : " (None)";
            sb.append("pluged: ");
            sb.append(f73952F);
            sb.append(str2);
            sb.append("\n");
            int i2 = f73953G;
            String str3 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? " (?)" : " (Full)" : " (Not charging)" : " (Discharging)" : " (Charging)" : " (Unknown)";
            sb.append("status: ");
            sb.append(f73953G);
            sb.append(str3);
            sb.append("\n");
            sb.append("voltage: ");
            sb.append(f73950D);
            sb.append("\n");
            sb.append("temperature: ");
            sb.append(f73954H);
            sb.append("\n");
            sb.append("technology: ");
            sb.append(f73955I);
            sb.append("\n");
            sb.append("battery low: ");
            sb.append(f73956J);
            sb.append("\n");
            return sb;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: Y */
    private static void m81267Y() {
        if (C23673b.f73914c && f73957K && C23664a.f73797c) {
            f73957K = false;
            if (C23670f.m81071b(f73961O)) {
                return;
            }
            C23670f.m81069a(0, f73961O, 2000L);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81305b(Context context) {
        if (C23678g.m81427K()) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(f73962P, intentFilter, null, C23670f.m81064a(1));
                f73963Q = true;
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81319c(boolean z) {
        if (f73963Q) {
            if (z && C23678g.m81427K()) {
                return;
            }
        } else if (!z || !C23678g.m81427K()) {
            return;
        }
        RunnableC23669e runnableC23669e = f73964R;
        if (C23670f.m81071b(runnableC23669e)) {
            C23670f.m81067a(runnableC23669e);
        }
        C23670f.m81069a(0, runnableC23669e, C3774b.f5560a);
    }

    /* JADX INFO: renamed from: s */
    public static void m81367s() {
        f73965S = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C23676e());
    }

    /* JADX INFO: renamed from: t */
    public static void m81368t() {
        Thread.setDefaultUncaughtExceptionHandler(f73965S);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m81375a(thread, th, false);
    }

    /* JADX INFO: renamed from: Z */
    private static boolean m81268Z() {
        return C23673b.f73915d && JNIBridge.nativeIsCrashing();
    }

    /* JADX INFO: renamed from: u */
    public static boolean m81369u() {
        return f73980c.get() || m81268Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f A[Catch: all -> 0x0169, LOOP:0: B:115:0x0159->B:117:0x015f, LOOP_END, TryCatch #25 {all -> 0x0169, blocks: (B:114:0x0153, B:115:0x0159, B:117:0x015f, B:120:0x016b), top: B:557:0x0153, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189 A[Catch: all -> 0x0187, TryCatch #43 {all -> 0x0187, blocks: (B:124:0x0178, B:126:0x017e, B:132:0x0191, B:131:0x0189), top: B:591:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x04fd A[Catch: all -> 0x0505, TryCatch #42 {all -> 0x0505, blocks: (B:388:0x04e1, B:391:0x04ec, B:393:0x04fd, B:395:0x0501, B:398:0x0507, B:401:0x050f), top: B:589:0x04e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x050d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0547 A[Catch: all -> 0x055c, TRY_LEAVE, TryCatch #22 {all -> 0x055c, blocks: (B:410:0x0531, B:412:0x0547), top: B:550:0x0531 }] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x05b7 A[Catch: all -> 0x05bf, TryCatch #9 {all -> 0x05bf, blocks: (B:442:0x059b, B:445:0x05a6, B:447:0x05b7, B:449:0x05bb, B:452:0x05c1, B:455:0x05c9), top: B:525:0x059b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x05c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0610 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0629 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0662 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x04b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:585:0x056f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:615:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:616:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:617:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [long] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [long] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m81375a(Thread thread, Throwable th, boolean z) {
        boolean z2;
        boolean z3;
        ?? r13;
        Throwable th2;
        boolean z4;
        boolean z5;
        boolean zM81459i;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        boolean z6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        boolean zM81470t;
        String str;
        Throwable th3;
        boolean z7;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        Throwable th4;
        boolean z8;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4;
        Throwable th5;
        boolean z9;
        boolean z10;
        boolean zM81459i2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler5;
        Throwable th6;
        boolean z11;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler6;
        Throwable th7;
        boolean z12;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler7;
        String strM81457g;
        Iterator<FileInputStream> it;
        boolean z13;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler8;
        boolean z14 = (f73978ae && C23673b.f73915d) || C23673b.m81169L();
        try {
            r13 = 4;
        } catch (Throwable th8) {
            th = th8;
            z2 = z14;
            z3 = false;
        }
        if (f73980c.getAndSet(true)) {
            try {
                if (Process.myPid() > 0) {
                    C23665a.m81035d("DEBUG", "another thread is generating java report!");
                    C23665a.m81035d("DEBUG", "current thread exception is:");
                    m81288a(th);
                    int i = 0;
                    while (!f73967U) {
                        try {
                            Thread.sleep(1000L);
                        } catch (Throwable th9) {
                            C23671g.m81082a(th9);
                        }
                        i++;
                        if (i >= 4) {
                            break;
                        }
                    }
                    Process.killProcess(Process.myPid());
                    if (z) {
                        try {
                        } catch (Throwable th10) {
                            th = th10;
                            z6 = false;
                        }
                        if (C23678g.m81468r() && !z14) {
                            try {
                                m81299a(true, false);
                            } catch (Throwable th11) {
                                th = th11;
                                z6 = true;
                                C23671g.m81082a(th);
                                if (!z6) {
                                }
                            }
                        } else if (!z14) {
                            m81312b(false);
                        }
                    }
                    try {
                        C23677f.m81409c(false);
                    } catch (Throwable th12) {
                        C23671g.m81082a(th12);
                    }
                    try {
                        boolean zM81459i3 = C23678g.m81459i();
                        if (!C23668d.m81060e()) {
                            zM81459i3 = true;
                        }
                        C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i3);
                        if (zM81459i3 && (uncaughtExceptionHandler2 = f73965S) != null) {
                            uncaughtExceptionHandler2.uncaughtException(thread, th);
                        }
                        if (C23673b.m81159B() && !z14) {
                            C23673b.m81200b(C23671g.m81073a());
                        }
                    } catch (Throwable th13) {
                        C23671g.m81082a(th13);
                    }
                    f73967U = true;
                    if (Process.myPid() > 0) {
                        Process.killProcess(Process.myPid());
                        return;
                    }
                    return;
                }
                f73966T = th;
                if (z14 && !C23668d.m81060e()) {
                    C23665a.m81034c("DEBUG", C23668d.m81057b());
                    if (z) {
                        try {
                        } catch (Throwable th14) {
                            th = th14;
                            z13 = false;
                        }
                        if (C23678g.m81468r() && !z14) {
                            try {
                                m81299a(true, false);
                            } catch (Throwable th15) {
                                th = th15;
                                z13 = true;
                                C23671g.m81082a(th);
                                if (!z13) {
                                }
                            }
                        } else if (!z14) {
                            m81312b(false);
                        }
                    }
                    try {
                        C23677f.m81409c(false);
                    } catch (Throwable th16) {
                        C23671g.m81082a(th16);
                    }
                    try {
                        boolean zM81459i4 = C23678g.m81459i();
                        if (!C23668d.m81060e()) {
                            zM81459i4 = true;
                        }
                        C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i4);
                        if (zM81459i4 && (uncaughtExceptionHandler8 = f73965S) != null) {
                            uncaughtExceptionHandler8.uncaughtException(thread, th);
                        }
                        if (C23673b.m81159B() && !z14) {
                            C23673b.m81200b(C23671g.m81073a());
                        }
                    } catch (Throwable th17) {
                        C23671g.m81082a(th17);
                    }
                    f73967U = true;
                    if (Process.myPid() > 0) {
                        Process.killProcess(Process.myPid());
                        return;
                    }
                    return;
                }
                C23665a.m81035d("DEBUG", "begin to generate java report");
                try {
                    it = this.f74003e.iterator();
                    while (it.hasNext()) {
                        C23671g.m81080a(it.next());
                    }
                    this.f74003e.clear();
                } catch (Throwable th18) {
                    C23671g.m81082a(th18);
                }
                try {
                    zM81470t = C23678g.m81470t();
                } catch (Throwable th19) {
                    th = th19;
                    zM81470t = false;
                }
                try {
                    strM81457g = C23678g.m81457g();
                    if (strM81457g != null || strM81457g.equals("")) {
                        strM81457g = m81351k(m81260R());
                    }
                    str = C23678g.m81438V() + strM81457g;
                    z3 = false;
                } catch (Throwable th20) {
                    th = th20;
                    C23665a.m81035d("DEBUG", "get java log name failed: " + th);
                    m81288a(th);
                    C23665a.m81035d("DEBUG", "original exception is: " + th);
                    m81288a(th);
                    z3 = true;
                    str = null;
                }
                try {
                    try {
                        if (z14) {
                            try {
                                C23678g.m81445a();
                                try {
                                    if (C23673b.m81159B()) {
                                        C23677f.m81393a(3);
                                    } else {
                                        C23677f.m81393a(4);
                                    }
                                } catch (Throwable th21) {
                                    C23671g.m81082a(th21);
                                }
                            } catch (Throwable th22) {
                                C23671g.m81082a(th22);
                            }
                            try {
                                new File(C23673b.m81197b()).createNewFile();
                            } catch (Throwable th23) {
                                C23671g.m81082a(th23);
                            }
                            if (zM81470t) {
                                C23665a.m81035d("DEBUG", "omit java crash");
                                if (z) {
                                    try {
                                    } catch (Throwable th24) {
                                        th4 = th24;
                                        z8 = false;
                                    }
                                    if (C23678g.m81468r() && !z14) {
                                        try {
                                            m81299a(true, false);
                                        } catch (Throwable th25) {
                                            th4 = th25;
                                            z8 = true;
                                            C23671g.m81082a(th4);
                                            if (!z8) {
                                            }
                                        }
                                    } else if (!z14) {
                                        m81312b(false);
                                    }
                                }
                                try {
                                    C23677f.m81409c(false);
                                } catch (Throwable th26) {
                                    C23671g.m81082a(th26);
                                }
                                try {
                                    boolean zM81459i5 = C23678g.m81459i();
                                    if (!C23668d.m81060e()) {
                                        zM81459i5 = true;
                                    }
                                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i5);
                                    if (zM81459i5 && (uncaughtExceptionHandler4 = f73965S) != null) {
                                        uncaughtExceptionHandler4.uncaughtException(thread, th);
                                    }
                                    if (C23673b.m81159B() && !z14) {
                                        C23673b.m81200b(C23671g.m81073a());
                                    }
                                } catch (Throwable th27) {
                                    C23671g.m81082a(th27);
                                }
                                f73967U = true;
                                if (Process.myPid() > 0) {
                                    Process.killProcess(Process.myPid());
                                    return;
                                }
                                return;
                            }
                            if (!m81326d(LogType.JAVA_TYPE)) {
                                C23665a.m81035d("DEBUG", "java log sample miss");
                                if (z) {
                                    try {
                                    } catch (Throwable th28) {
                                        th3 = th28;
                                        z7 = false;
                                    }
                                    if (C23678g.m81468r() && !z14) {
                                        try {
                                            m81299a(true, false);
                                        } catch (Throwable th29) {
                                            th3 = th29;
                                            z7 = true;
                                            C23671g.m81082a(th3);
                                            if (!z7) {
                                            }
                                        }
                                    } else if (!z14) {
                                        m81312b(false);
                                    }
                                }
                                try {
                                    C23677f.m81409c(false);
                                } catch (Throwable th30) {
                                    C23671g.m81082a(th30);
                                }
                                try {
                                    boolean zM81459i6 = C23678g.m81459i();
                                    if (!C23668d.m81060e()) {
                                        zM81459i6 = true;
                                    }
                                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i6);
                                    if (zM81459i6 && (uncaughtExceptionHandler3 = f73965S) != null) {
                                        uncaughtExceptionHandler3.uncaughtException(thread, th);
                                    }
                                    if (C23673b.m81159B() && !z14) {
                                        C23673b.m81200b(C23671g.m81073a());
                                    }
                                } catch (Throwable th31) {
                                    C23671g.m81082a(th31);
                                }
                                f73967U = true;
                                if (Process.myPid() > 0) {
                                    Process.killProcess(Process.myPid());
                                    return;
                                }
                                return;
                            }
                            r13 = 0;
                        } else {
                            if (zM81470t) {
                                str = "omit";
                                C23665a.m81035d("DEBUG", "omit java crash");
                            }
                            long jNativeClientCreateConnection = C23673b.f73915d ? JNIBridge.nativeClientCreateConnection(str, LogType.JAVA_TYPE, null, 0) : 0L;
                            r13 = jNativeClientCreateConnection;
                            if (jNativeClientCreateConnection == 0) {
                                C23665a.m81035d("DEBUG", "skip java crash:");
                                m81288a(th);
                                if (jNativeClientCreateConnection != 0 && C23673b.f73915d) {
                                    JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                }
                                if (z) {
                                    try {
                                    } catch (Throwable th32) {
                                        th7 = th32;
                                        z12 = false;
                                    }
                                    if (C23678g.m81468r() && !z14) {
                                        try {
                                            m81299a(true, false);
                                        } catch (Throwable th33) {
                                            th7 = th33;
                                            z12 = true;
                                            C23671g.m81082a(th7);
                                            if (!z12) {
                                            }
                                        }
                                    } else if (!z14) {
                                        m81312b(false);
                                    }
                                }
                                try {
                                    C23677f.m81409c(false);
                                } catch (Throwable th34) {
                                    C23671g.m81082a(th34);
                                }
                                try {
                                    boolean zM81459i7 = C23678g.m81459i();
                                    if (!C23668d.m81060e()) {
                                        zM81459i7 = true;
                                    }
                                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i7);
                                    if (zM81459i7 && (uncaughtExceptionHandler7 = f73965S) != null) {
                                        uncaughtExceptionHandler7.uncaughtException(thread, th);
                                    }
                                    if (C23673b.m81159B() && !z14) {
                                        C23673b.m81200b(C23671g.m81073a());
                                    }
                                } catch (Throwable th35) {
                                    C23671g.m81082a(th35);
                                }
                                f73967U = true;
                                if (Process.myPid() > 0) {
                                    Process.killProcess(Process.myPid());
                                    return;
                                }
                                return;
                            }
                            if (zM81470t) {
                                if (jNativeClientCreateConnection != 0 && C23673b.f73915d) {
                                    JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                }
                                if (z) {
                                    try {
                                    } catch (Throwable th36) {
                                        th6 = th36;
                                        z11 = false;
                                    }
                                    if (C23678g.m81468r() && !z14) {
                                        try {
                                            m81299a(true, false);
                                        } catch (Throwable th37) {
                                            th6 = th37;
                                            z11 = true;
                                            C23671g.m81082a(th6);
                                            if (!z11) {
                                            }
                                        }
                                    } else if (!z14) {
                                        m81312b(false);
                                    }
                                }
                                try {
                                    C23677f.m81409c(false);
                                } catch (Throwable th38) {
                                    C23671g.m81082a(th38);
                                }
                                try {
                                    boolean zM81459i8 = C23678g.m81459i();
                                    if (!C23668d.m81060e()) {
                                        zM81459i8 = true;
                                    }
                                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i8);
                                    if (zM81459i8 && (uncaughtExceptionHandler6 = f73965S) != null) {
                                        uncaughtExceptionHandler6.uncaughtException(thread, th);
                                    }
                                    if (C23673b.m81159B() && !z14) {
                                        C23673b.m81200b(C23671g.m81073a());
                                    }
                                } catch (Throwable th39) {
                                    C23671g.m81082a(th39);
                                }
                                f73967U = true;
                                if (Process.myPid() > 0) {
                                    Process.killProcess(Process.myPid());
                                    return;
                                }
                                return;
                            }
                        }
                        boolean z15 = th instanceof OutOfMemoryError;
                        m81276a(th, str, r13, z15);
                        C23665a.m81035d("DEBUG", "generate java report finished");
                        if (C23673b.m81169L() && z15 && C23678g.m81460j()) {
                            String name = new File(str).getName();
                            String strM81439W = C23678g.m81439W();
                            File file = new File(strM81439W);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String str2 = String.format(Locale.US, "%s%s.hprof", strM81439W, name);
                            C23665a.m81035d("DEBUG", "begin dump hprof: " + str2);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                Debug.dumpHprofData(str2);
                            } catch (Throwable th40) {
                                C23671g.m81082a(th40);
                            }
                            StringBuilder sb = new StringBuilder("end dump hprof, use ");
                            z2 = z14;
                            try {
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb.append(" ms");
                                C23665a.m81035d("DEBUG", sb.toString());
                            } catch (Throwable th41) {
                                th = th41;
                            }
                        } else {
                            z2 = z14;
                        }
                        if (r13 != 0 && C23673b.f73915d) {
                            JNIBridge.nativeClientCloseConnection(r13);
                        }
                        if (!z) {
                            try {
                            } catch (Throwable th42) {
                                th5 = th42;
                                z9 = false;
                            }
                            if (C23678g.m81468r() && !z2) {
                                try {
                                    m81299a(true, false);
                                } catch (Throwable th43) {
                                    th5 = th43;
                                    z9 = true;
                                    C23671g.m81082a(th5);
                                    if (!z9) {
                                    }
                                    C23677f.m81409c(z10);
                                    zM81459i2 = C23678g.m81459i();
                                    if (!C23668d.m81060e()) {
                                    }
                                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i2);
                                    if (zM81459i2) {
                                    }
                                    if (C23673b.m81159B()) {
                                    }
                                    f73967U = true;
                                    if (Process.myPid() > 0) {
                                    }
                                }
                            } else if (!z2) {
                                z10 = false;
                                m81312b(false);
                            }
                            z10 = false;
                        }
                        try {
                            C23677f.m81409c(z10);
                        } catch (Throwable th44) {
                            C23671g.m81082a(th44);
                        }
                        try {
                            zM81459i2 = C23678g.m81459i();
                            if (!C23668d.m81060e()) {
                                zM81459i2 = true;
                            }
                            C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i2);
                            if (zM81459i2 && (uncaughtExceptionHandler5 = f73965S) != null) {
                                uncaughtExceptionHandler5.uncaughtException(thread, th);
                            }
                            if (C23673b.m81159B() && !z2) {
                                C23673b.m81200b(C23671g.m81073a());
                            }
                        } catch (Throwable th45) {
                            C23671g.m81082a(th45);
                        }
                        f73967U = true;
                        if (Process.myPid() > 0) {
                            Process.killProcess(Process.myPid());
                            return;
                        }
                        return;
                    } catch (Throwable th46) {
                        th = th46;
                        z2 = z14;
                    }
                } catch (Throwable th47) {
                    th = th47;
                    z2 = z14;
                    r13 = 0;
                }
            } catch (Throwable th48) {
                th = th48;
                z3 = false;
                z2 = z14;
                r13 = 0;
                C23665a.m81035d("DEBUG", "exception occurs while java log: " + th);
                m81288a(th);
                if (!z3) {
                }
                if (r13 != 0) {
                    JNIBridge.nativeClientCloseConnection(r13);
                }
                if (!z) {
                }
                C23677f.m81409c(z5);
                try {
                    zM81459i = C23678g.m81459i();
                    if (!C23668d.m81060e()) {
                    }
                    C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i);
                    if (zM81459i) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                    if (C23673b.m81159B()) {
                        C23673b.m81200b(C23671g.m81073a());
                    }
                } catch (Throwable th49) {
                    C23671g.m81082a(th49);
                }
                f73967U = true;
                if (Process.myPid() > 0) {
                }
            }
            r13 = 0;
        } else {
            f73966T = th;
            if (z14) {
            }
            C23665a.m81035d("DEBUG", "begin to generate java report");
            it = this.f74003e.iterator();
            while (it.hasNext()) {
            }
            this.f74003e.clear();
            zM81470t = C23678g.m81470t();
            strM81457g = C23678g.m81457g();
            if (strM81457g != null) {
                strM81457g = m81351k(m81260R());
                str = C23678g.m81438V() + strM81457g;
                z3 = false;
                if (z14) {
                }
                boolean z152 = th instanceof OutOfMemoryError;
                m81276a(th, str, r13, z152);
                C23665a.m81035d("DEBUG", "generate java report finished");
                if (C23673b.m81169L()) {
                    z2 = z14;
                }
                if (r13 != 0) {
                    JNIBridge.nativeClientCloseConnection(r13);
                }
                if (!z) {
                }
                C23677f.m81409c(z10);
                zM81459i2 = C23678g.m81459i();
                if (!C23668d.m81060e()) {
                }
                C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i2);
                if (zM81459i2) {
                    uncaughtExceptionHandler5.uncaughtException(thread, th);
                }
                if (C23673b.m81159B()) {
                    C23673b.m81200b(C23671g.m81073a());
                }
                f73967U = true;
                if (Process.myPid() > 0) {
                }
            }
        }
        try {
            C23665a.m81035d("DEBUG", "exception occurs while java log: " + th);
            m81288a(th);
            if (!z3) {
                C23665a.m81035d("DEBUG", "original exception is: " + th);
                m81288a(th);
            }
            if (r13 != 0 && C23673b.f73915d) {
                JNIBridge.nativeClientCloseConnection(r13);
            }
            if (!z) {
                try {
                } catch (Throwable th50) {
                    th2 = th50;
                    z4 = false;
                }
                if (C23678g.m81468r() && !z2) {
                    try {
                        m81299a(true, false);
                    } catch (Throwable th51) {
                        th2 = th51;
                        z4 = true;
                        C23671g.m81082a(th2);
                        if (!z4) {
                        }
                        C23677f.m81409c(z5);
                        zM81459i = C23678g.m81459i();
                        if (!C23668d.m81060e()) {
                        }
                        C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i);
                        if (zM81459i) {
                        }
                        if (C23673b.m81159B()) {
                        }
                        f73967U = true;
                        if (Process.myPid() > 0) {
                        }
                    }
                } else if (!z2) {
                    z5 = false;
                    m81312b(false);
                }
                z5 = false;
            }
            try {
                C23677f.m81409c(z5);
            } catch (Throwable th52) {
                C23671g.m81082a(th52);
            }
            zM81459i = C23678g.m81459i();
            if (!C23668d.m81060e()) {
                zM81459i = true;
            }
            C23665a.m81030a("crashsdk", "Call java default handler: " + zM81459i);
            if (zM81459i && (uncaughtExceptionHandler = f73965S) != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
            if (C23673b.m81159B() && !z2) {
                C23673b.m81200b(C23671g.m81073a());
            }
            f73967U = true;
            if (Process.myPid() > 0) {
                Process.killProcess(Process.myPid());
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81288a(Throwable th) {
        try {
            C23665a.m81035d("DEBUG", m81278a(th.getStackTrace(), (String) null).toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: v */
    public static Throwable m81370v() {
        return f73966T;
    }

    /* JADX INFO: renamed from: w */
    public static int m81371w() {
        if (C23673b.m81166I() == 5) {
            return f73971Y;
        }
        return 100;
    }

    /* JADX INFO: renamed from: x */
    public static void m81372x() {
        long jM81465o = C23678g.m81465o();
        if (jM81465o < 0) {
            return;
        }
        boolean z = C23673b.m81166I() == 5;
        C23670f.m81068a(0, new RunnableC23669e(401));
        if (z) {
            RunnableC23669e runnableC23669e = new RunnableC23669e(402);
            f73969W = runnableC23669e;
            C23670f.m81069a(0, runnableC23669e, jM81465o);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m81373y() {
        if (C23673b.f73914c && C23664a.f73797c && !C23670f.m81071b(f73972Z)) {
            C23670f.m81069a(0, f73972Z, 1000L);
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m81374z() {
        synchronized (f73970X) {
            try {
                Runnable runnable = f73969W;
                if (runnable == null || f73968V) {
                    return false;
                }
                C23670f.m81067a(runnable);
                f73969W = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81331e(String str) {
        try {
            if (!C23671g.m81092b(str) || !str.startsWith("lib") || !str.endsWith(".so")) {
                return false;
            }
            System.loadLibrary(str.substring(3, str.length() - 3));
            return true;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81304b(int i) {
        C23670f.m81069a(0, new RunnableC23669e(TTAdConstant.IMAGE_LIST_SIZE_CODE), i * 1000);
    }

    /* JADX INFO: renamed from: aa */
    private static void m81300aa() {
        String strM81439W = C23678g.m81439W();
        File file = new File(strM81439W);
        if (file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 150) {
                    Arrays.sort(fileArrListFiles, new b((byte) 0));
                    int length = fileArrListFiles.length - 150;
                    if (length < 0) {
                        length = 0;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (i < fileArrListFiles.length) {
                        File file2 = fileArrListFiles[i];
                        boolean z = i < length;
                        if ((!z && jCurrentTimeMillis - file2.lastModified() >= 432000000) || z) {
                            try {
                                file2.delete();
                                i2++;
                                i3 = 0;
                            } catch (Throwable th) {
                                i3++;
                                C23671g.m81082a(th);
                            }
                            if (i3 >= 3) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            break;
                        }
                    }
                    C23665a.m81029a("Removed " + i2 + " logs in " + strM81439W);
                }
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m81243A() {
        if (C23678g.m81467q()) {
            C23670f.m81069a(0, new RunnableC23669e(403), 10000L);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m81244B() {
        if (f73975ab || C23673b.m81169L()) {
            return;
        }
        C23670f.m81069a(1, new RunnableC23669e(408), 1000L);
    }

    /* JADX INFO: renamed from: a */
    private static void m81290a(Calendar calendar) {
        if (C23678g.m81433Q()) {
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            long j = timeInMillis2 - timeInMillis;
            long j2 = C12930bg.f54279s;
            if (j <= C12930bg.f54279s) {
                j2 = 1000 + j;
            }
            C23670f.m81069a(0, new RunnableC23669e(TTAdConstant.VIDEO_COVER_URL_CODE, new Object[]{Long.valueOf(timeInMillis2)}), j2);
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m81245C() {
        C23670f.m81069a(1, new RunnableC23669e(TTAdConstant.IMAGE_LIST_CODE), 7000L);
    }

    /* JADX INFO: renamed from: d */
    public static void m81324d(boolean z) {
        C23677f.m81411d(false);
        if (z) {
            C23677f.m81401a(C23673b.m81202c(), false);
            C23672h.m81142i();
        } else {
            C23677f.m81388a();
            C23672h.m81142i();
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m81328e(boolean z) {
        return C23677f.m81390a(z);
    }

    /* JADX INFO: renamed from: f */
    public static int m81333f(boolean z) {
        int iM81402b;
        if (z) {
            iM81402b = C23677f.m81399a(C23673b.m81202c()) ? 1 : 0;
        } else {
            iM81402b = C23677f.m81402b();
        }
        int iM81403b = C23677f.m81403b(z);
        return iM81403b > iM81402b ? iM81403b : iM81402b;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static StringBuilder m81278a(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb = new StringBuilder();
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z = str == null;
            int i = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i++;
                sb.append("  at ");
                sb.append(stackTraceElement.toString());
                sb.append("\n");
                if (!z && stackTraceElement.getMethodName().contains(str)) {
                    sb.delete(0, sb.length());
                    z = true;
                    i = 0;
                }
            }
            if (i == 0) {
            }
        } else {
            sb.append("  (no java stack)\n");
        }
        return sb;
    }

    /* JADX INFO: renamed from: f */
    public static StringBuilder m81335f(String str) {
        return m81278a(Thread.currentThread().getStackTrace(), str);
    }

    /* JADX INFO: renamed from: D */
    public static void m81246D() {
        int iM81428L = C23678g.m81428L();
        boolean z = false;
        boolean z2 = true;
        if (iM81428L != 0 && iM81428L != 3 && iM81428L != 4 && iM81428L == 1) {
            z2 = false;
        }
        if (!z2) {
            C23665a.m81030a("crashsdk", "SIG 3 is disabled by settings");
        }
        boolean zM81169L = C23673b.m81169L();
        if (Looper.getMainLooper() == Looper.myLooper() || !z2) {
            z = z2;
        } else {
            C23670f.m81068a(2, new RunnableC23669e(TTAdConstant.VIDEO_INFO_CODE));
        }
        JNIBridge.nativeCmd(7, zM81169L ? 1L : 0L, null, null);
        if (z) {
            JNIBridge.cmd(8);
        }
    }

    /* JADX INFO: renamed from: E */
    public static ParcelFileDescriptor m81247E() {
        if (!C23673b.f73915d) {
            C23665a.m81035d("crashsdk", "Crash so is not loaded!");
            return null;
        }
        ParcelFileDescriptor parcelFileDescriptor = f73976ac;
        if (parcelFileDescriptor != null) {
            return parcelFileDescriptor;
        }
        int iCmd = (int) JNIBridge.cmd(14);
        if (iCmd == -1) {
            return null;
        }
        ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(iCmd);
        f73976ac = parcelFileDescriptorAdoptFd;
        f73977ad = true;
        return parcelFileDescriptorAdoptFd;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81293a(ParcelFileDescriptor parcelFileDescriptor) {
        if (f73977ad) {
            C23665a.m81035d("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
            return false;
        }
        if (!C23673b.f73915d) {
            C23665a.m81035d("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (f73976ac != null) {
            C23665a.m81034c("crashsdk", "Has already set host fd!");
        }
        f73976ac = parcelFileDescriptor;
        int fd = parcelFileDescriptor.getFd();
        int iNativeCmd = (int) JNIBridge.nativeCmd(13, fd, null, null);
        f73978ae = iNativeCmd != -1;
        return fd == -1 || iNativeCmd != -1;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m81248F() {
        return f73978ae;
    }

    /* JADX INFO: renamed from: G */
    public static void m81249G() {
        String strM81438V = C23678g.m81438V();
        File file = new File(strM81438V);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                C23665a.m81032b("Ucebu can not list folder: " + strM81438V);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().contains("ucebu")) {
                    m81299a(false, false);
                    return;
                }
            }
        }
    }
}
