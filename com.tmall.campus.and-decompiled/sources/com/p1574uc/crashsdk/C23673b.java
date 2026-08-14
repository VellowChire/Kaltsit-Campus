package com.p1574uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p120g.C4598c;
import com.beizi.fusion.widget.ScrollClickView;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23670f;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.C23672h;
import com.p1574uc.crashsdk.p1575a.RunnableC23669e;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.uc.crashsdk.b */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23673b {

    /* JADX INFO: renamed from: A */
    private static boolean f73875A = false;

    /* JADX INFO: renamed from: B */
    private static boolean f73876B = false;

    /* JADX INFO: renamed from: C */
    private static boolean f73877C = false;

    /* JADX INFO: renamed from: D */
    private static boolean f73878D = false;

    /* JADX INFO: renamed from: E */
    private static boolean f73879E = false;

    /* JADX INFO: renamed from: F */
    private static boolean f73880F = false;

    /* JADX INFO: renamed from: H */
    private static String f73882H = null;

    /* JADX INFO: renamed from: I */
    private static int f73883I = 0;

    /* JADX INFO: renamed from: J */
    private static boolean f73884J = false;

    /* JADX INFO: renamed from: K */
    private static boolean f73885K = false;

    /* JADX INFO: renamed from: L */
    private static boolean f73886L = true;

    /* JADX INFO: renamed from: M */
    private static RandomAccessFile f73887M = null;

    /* JADX INFO: renamed from: N */
    private static boolean f73888N = false;

    /* JADX INFO: renamed from: P */
    private static String f73890P = null;

    /* JADX INFO: renamed from: Q */
    private static boolean f73891Q = false;

    /* JADX INFO: renamed from: R */
    private static volatile Object[] f73892R = null;

    /* JADX INFO: renamed from: a */
    public static boolean f73901a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f73913b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f73914c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f73915d = false;

    /* JADX INFO: renamed from: f */
    public static boolean f73917f = false;

    /* JADX INFO: renamed from: g */
    public static boolean f73918g = true;

    /* JADX INFO: renamed from: h */
    public static boolean f73919h = false;

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ boolean f73920i = true;

    /* JADX INFO: renamed from: j */
    private static String f73921j = null;

    /* JADX INFO: renamed from: k */
    private static String f73922k = null;

    /* JADX INFO: renamed from: l */
    private static String f73923l = null;

    /* JADX INFO: renamed from: m */
    private static String f73924m = null;

    /* JADX INFO: renamed from: n */
    private static String f73925n = null;

    /* JADX INFO: renamed from: o */
    private static String f73926o = null;

    /* JADX INFO: renamed from: p */
    private static String f73927p = null;

    /* JADX INFO: renamed from: q */
    private static String f73928q = null;

    /* JADX INFO: renamed from: r */
    private static String f73929r = null;

    /* JADX INFO: renamed from: s */
    private static String f73930s = null;

    /* JADX INFO: renamed from: t */
    private static String f73931t = null;

    /* JADX INFO: renamed from: u */
    private static String f73932u = null;

    /* JADX INFO: renamed from: v */
    private static String f73933v = null;

    /* JADX INFO: renamed from: w */
    private static String f73934w = null;

    /* JADX INFO: renamed from: x */
    private static boolean f73935x = false;

    /* JADX INFO: renamed from: y */
    private static boolean f73936y = false;

    /* JADX INFO: renamed from: z */
    private static volatile boolean f73937z = false;

    /* JADX INFO: renamed from: e */
    public static final Object f73916e = new Object();

    /* JADX INFO: renamed from: G */
    private static final Object f73881G = new Object();

    /* JADX INFO: renamed from: O */
    private static final Object f73889O = new Object();

    /* JADX INFO: renamed from: S */
    private static Runnable f73893S = new RunnableC23669e(101);

    /* JADX INFO: renamed from: T */
    private static boolean f73894T = false;

    /* JADX INFO: renamed from: U */
    private static long f73895U = 0;

    /* JADX INFO: renamed from: V */
    private static final Object f73896V = new Object();

    /* JADX INFO: renamed from: W */
    private static long f73897W = 0;

    /* JADX INFO: renamed from: X */
    private static boolean f73898X = false;

    /* JADX INFO: renamed from: Y */
    private static boolean f73899Y = false;

    /* JADX INFO: renamed from: Z */
    private static boolean f73900Z = false;

    /* JADX INFO: renamed from: aa */
    private static long f73902aa = 0;

    /* JADX INFO: renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f73903ab = new WeakHashMap<>();

    /* JADX INFO: renamed from: ac */
    private static boolean f73904ac = false;

    /* JADX INFO: renamed from: ad */
    private static String f73905ad = null;

    /* JADX INFO: renamed from: ae */
    private static boolean f73906ae = false;

    /* JADX INFO: renamed from: af */
    private static boolean f73907af = false;

    /* JADX INFO: renamed from: ag */
    private static boolean f73908ag = false;

    /* JADX INFO: renamed from: ah */
    private static boolean f73909ah = false;

    /* JADX INFO: renamed from: ai */
    private static boolean f73910ai = false;

    /* JADX INFO: renamed from: aj */
    private static final Object f73911aj = new Object();

    /* JADX INFO: renamed from: ak */
    private static PendingIntent f73912ak = null;

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ boolean m81172O() {
        f73904ac = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m81185a() {
        String str = f73882H;
        if (str != null) {
            return str;
        }
        String strM81344h = C23676e.m81344h();
        if (C23671g.m81087a(strM81344h)) {
            f73882H = "LLUN";
        } else {
            int i = 0;
            if (strM81344h.length() > 48) {
                int length = strM81344h.length() - 48;
                strM81344h = strM81344h.substring(0, 48);
                i = length;
            }
            StringBuilder sb = new StringBuilder();
            byte[] bytes = strM81344h.getBytes();
            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                byte b = bytes[length2];
                if (b == 46) {
                    sb.append('0');
                } else if (b == 58) {
                    sb.append('1');
                } else if (b >= 97 && b <= 122) {
                    sb.append((char) (b - 32));
                } else if (b >= 65 && b <= 90) {
                    sb.append((char) b);
                } else if (b >= 48 && b <= 57) {
                    sb.append((char) b);
                } else {
                    sb.append('2');
                }
            }
            if (i > 0) {
                sb.append(String.valueOf(i));
            }
            f73882H = sb.toString();
        }
        return f73882H;
    }

    /* JADX INFO: renamed from: d */
    private static String m81205d(String str) {
        return C23678g.m81437U() + m81185a() + "." + str;
    }

    /* JADX INFO: renamed from: Q */
    private static String m81174Q() {
        if (f73921j == null) {
            f73921j = m81205d("ss");
        }
        return f73921j;
    }

    /* JADX INFO: renamed from: b */
    public static String m81197b() {
        if (f73922k == null) {
            f73922k = m81205d("ctj");
        }
        return f73922k;
    }

    /* JADX INFO: renamed from: R */
    private static String m81175R() {
        if (f73923l == null) {
            f73923l = m81205d("ctn");
        }
        return f73923l;
    }

    /* JADX INFO: renamed from: S */
    private static String m81176S() {
        if (f73924m == null) {
            f73924m = m81205d("cta");
        }
        return f73924m;
    }

    /* JADX INFO: renamed from: c */
    public static String m81202c() {
        if (f73925n == null) {
            f73925n = m81205d("st");
        }
        return f73925n;
    }

    /* JADX INFO: renamed from: e */
    private static File[] m81208e(String str) {
        if (!f73920i && str.length() <= 0) {
            throw new AssertionError();
        }
        File[] fileArrListFiles = new File(C23678g.m81437U()).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getPath().endsWith(str)) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    /* JADX INFO: renamed from: d */
    public static File[] m81206d() {
        return m81208e(".st");
    }

    /* JADX INFO: renamed from: a */
    public static String m81186a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".st");
        if (!f73920i && iLastIndexOf < 0) {
            throw new AssertionError();
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        if (strSubstring.length() <= 0) {
            return null;
        }
        return strSubstring + ".stcb";
    }

    /* JADX INFO: renamed from: e */
    public static String m81207e() {
        if (f73926o == null) {
            f73926o = m81205d("stcb");
        }
        return f73926o;
    }

    /* JADX INFO: renamed from: f */
    public static File[] m81210f() {
        return m81208e(".stcb");
    }

    /* JADX INFO: renamed from: g */
    public static String m81211g() {
        if (f73933v == null) {
            f73933v = m81205d("bati");
        }
        return f73933v;
    }

    /* JADX INFO: renamed from: h */
    public static String m81212h() {
        if (f73934w == null) {
            f73934w = m81205d("hdr");
        }
        return f73934w;
    }

    /* JADX INFO: renamed from: i */
    public static String m81213i() {
        if (f73928q == null) {
            f73928q = C23678g.m81437U() + ScrollClickView.DIR_UP;
        }
        return f73928q;
    }

    /* JADX INFO: renamed from: j */
    public static String m81214j() {
        if (f73929r == null) {
            f73929r = C23678g.m81437U() + "authu";
        }
        return f73929r;
    }

    /* JADX INFO: renamed from: k */
    public static String m81215k() {
        if (f73930s == null) {
            f73930s = C23678g.m81437U() + "statu";
        }
        return f73930s;
    }

    /* JADX INFO: renamed from: l */
    public static String m81216l() {
        if (f73931t == null) {
            f73931t = C23678g.m81437U() + "poli";
        }
        return f73931t;
    }

    /* JADX INFO: renamed from: m */
    public static String m81217m() {
        if (f73932u == null) {
            f73932u = C23678g.m81437U() + "ver";
        }
        return f73932u;
    }

    /* JADX INFO: renamed from: n */
    public static String m81218n() {
        return C23678g.m81437U() + "bvu";
    }

    /* JADX INFO: renamed from: o */
    public static String m81219o() {
        return C23678g.m81437U() + "fds";
    }

    /* JADX INFO: renamed from: p */
    public static String m81220p() {
        return C23671g.m81074a(new File(m81174Q()), 8, false);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m81221q() {
        return f73936y;
    }

    /* JADX INFO: renamed from: T */
    private static void m81177T() {
        if (f73937z || f73936y) {
            return;
        }
        synchronized (f73881G) {
            try {
                if (f73937z) {
                    return;
                }
                m81209f(C23678g.m81437U());
                String strM81220p = m81220p();
                File file = new File(m81197b());
                File file2 = new File(m81175R());
                f73875A = "f".equals(strM81220p);
                f73876B = "b".equals(strM81220p);
                f73878D = file.exists();
                boolean zExists = file2.exists();
                f73879E = zExists;
                boolean z = f73878D || zExists;
                f73877C = z;
                if (!z && (f73875A || f73876B)) {
                    boolean zM81222r = m81222r();
                    f73880F = zM81222r;
                    f73877C = zM81222r;
                }
                try {
                    if (m81230z()) {
                        m81183Z();
                    }
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                }
                f73937z = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m81222r() {
        if (!f73884J) {
            if (f73915d) {
                f73885K = JNIBridge.cmd(15) == 1;
            } else {
                f73885K = new File(m81176S()).exists();
            }
            f73884J = true;
        }
        return f73885K;
    }

    /* JADX INFO: renamed from: a */
    public static void m81188a(boolean z) {
        f73886L = z;
        if (f73915d) {
            JNIBridge.set(30, z);
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m81223s() {
        m81177T();
        return f73875A;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m81224t() {
        m81177T();
        return f73876B;
    }

    /* JADX INFO: renamed from: U */
    private static boolean m81178U() {
        m81177T();
        return f73877C;
    }

    /* JADX INFO: renamed from: V */
    private static boolean m81179V() {
        m81177T();
        return f73878D;
    }

    /* JADX INFO: renamed from: W */
    private static boolean m81180W() {
        m81177T();
        return f73879E;
    }

    /* JADX INFO: renamed from: X */
    private static boolean m81181X() {
        m81177T();
        return f73880F;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m81225u() {
        return f73935x;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076 A[EDGE_INSN: B:33:0x0076->B:23:0x0076 BREAK  A[LOOP:2: B:16:0x0065->B:21:0x0071]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090 A[SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81226v() {
        boolean z;
        m81209f(C23678g.m81437U());
        f73936y = true;
        f73875A = false;
        f73876B = false;
        f73877C = false;
        f73878D = false;
        f73879E = false;
        f73880F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {ScrollClickView.DIR_UP, "authu", "statu", "poli"};
        File[] fileArrListFiles = new File(C23678g.m81437U()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                int i = 0;
                while (true) {
                    if (i >= 7) {
                        z = false;
                        break;
                    } else {
                        if (name.endsWith(strArr[i])) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                if (!z) {
                    for (int i2 = 0; i2 < 4; i2++) {
                        if (name.equals(strArr2[i2])) {
                            break;
                        }
                    }
                    if (!z) {
                        C23665a.m81030a("crashsdk", "delete file: " + file.getPath());
                        C23671g.m81084a(file);
                    }
                } else if (!z) {
                }
            }
        }
        m81183Z();
    }

    /* JADX INFO: renamed from: w */
    public static void m81227w() {
        if (f73935x) {
            return;
        }
        f73935x = true;
        if (m81169L() || C23676e.m81369u()) {
            return;
        }
        m81209f(C23678g.m81437U());
        m81182Y();
        m81183Z();
    }

    /* JADX INFO: renamed from: Y */
    private static void m81182Y() {
        if (f73915d) {
            JNIBridge.set(26, f73935x);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m81198b(String str) {
        return "debug.crs." + str;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0042 -> B:30:0x0045). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: Z */
    private static void m81183Z() {
        if (!f73894T) {
            f73894T = true;
            try {
                new File(m81197b()).delete();
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
            try {
                new File(m81175R()).delete();
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
            try {
                if (f73915d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m81176S()).delete();
                }
            } catch (Throwable th3) {
                C23671g.m81082a(th3);
            }
        }
        Object[] objArrM81193ab = m81193ab();
        if (objArrM81193ab[0].equals(f73890P) || f73892R != null) {
            f73891Q = true;
            m81192aa();
        } else {
            m81189a(objArrM81193ab);
        }
    }

    /* JADX INFO: renamed from: aa */
    private static void m81192aa() {
        if (!C23670f.m81071b(f73893S)) {
            C23670f.m81068a(1, f73893S);
            return;
        }
        Object[] objArr = f73892R;
        if (objArr == null || !m81193ab()[0].equals(objArr[0])) {
            C23670f.m81067a(f73893S);
            C23670f.m81068a(1, f73893S);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81189a(Object[] objArr) {
        f73892R = objArr;
        synchronized (f73889O) {
            try {
                String str = (String) objArr[0];
                Long l = (Long) objArr[1];
                long jLongValue = l.longValue();
                if (jLongValue < f73895U) {
                    C23665a.m81034c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", l, Long.valueOf(f73895U)));
                    return;
                }
                f73895U = jLongValue;
                String strM81174Q = m81174Q();
                if (f73915d) {
                    RandomAccessFile randomAccessFile = f73887M;
                    if (randomAccessFile != null) {
                        C23671g.m81080a(randomAccessFile);
                        f73887M = null;
                    }
                    boolean zNativeChangeState = JNIBridge.nativeChangeState(strM81174Q, str, f73888N);
                    f73888N = false;
                    if (!zNativeChangeState) {
                        C23665a.m81032b("write state failed: " + str);
                    }
                } else {
                    RandomAccessFile randomAccessFile2 = f73887M;
                    if (randomAccessFile2 == null || f73888N) {
                        if (randomAccessFile2 != null) {
                            C23671g.m81080a(randomAccessFile2);
                            f73887M = null;
                        }
                        try {
                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(strM81174Q, "rw");
                            f73887M = randomAccessFile3;
                            randomAccessFile3.seek(0L);
                            f73888N = false;
                        } catch (Exception e) {
                            C23671g.m81082a(e);
                        }
                    }
                    try {
                        f73887M.write(str.getBytes());
                        f73887M.seek(0L);
                    } catch (Exception e2) {
                        C23671g.m81082a(e2);
                    }
                }
                f73890P = str;
                f73892R = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ab */
    private static Object[] m81193ab() {
        synchronized (f73896V) {
            try {
                long j = f73897W + 1;
                f73897W = j;
                if (f73935x) {
                    return new Object[]{C4541e.f11120a, Long.valueOf(j)};
                }
                if (m81159B()) {
                    return new Object[]{"f", Long.valueOf(f73897W)};
                }
                return new Object[]{"b", Long.valueOf(f73897W)};
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static boolean m81228x() {
        return m81209f(C23678g.m81437U());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m81229y() {
        return m81209f(C23678g.m81438V());
    }

    /* JADX INFO: renamed from: f */
    private static boolean m81209f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C23665a.m81031a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m81230z() {
        return f73898X || !m81195ad();
    }

    /* JADX INFO: renamed from: A */
    public static boolean m81158A() {
        return f73899Y || !m81195ad();
    }

    /* JADX INFO: renamed from: b */
    public static void m81201b(boolean z) {
        if (C23676e.m81369u()) {
            return;
        }
        if (z && f73935x) {
            if (C23678g.m81429M()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f73935x = false;
            m81182Y();
        }
        boolean z2 = C23676e.m81248F() || m81169L();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f73898X && !f73899Y && z) {
            long j = f73902aa;
            if (j != 0 && !z2 && jCurrentTimeMillis - j > C4598c.f12292a) {
                C23670f.m81069a(1, new RunnableC23669e(104), 1000L);
            }
        }
        f73902aa = jCurrentTimeMillis;
        f73899Y = z;
        if (z) {
            f73898X = true;
        }
        if (f73915d) {
            JNIBridge.nativeSetForeground(z);
        }
        if (f73935x || z2) {
            return;
        }
        m81177T();
        m81183Z();
        if (z) {
            C23664a.m81008a(false);
            if (!f73900Z) {
                C23676e.m81244B();
                f73900Z = true;
            }
        }
        if (!f73888N) {
            m81192aa();
        }
        C23676e.m81319c(z);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m81159B() {
        return f73899Y && !f73935x;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81190a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C23674c());
            if (!C23678g.m81426J()) {
                return true;
            }
            m81160C();
            return true;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m81160C() {
        C23670f.m81068a(2, new RunnableC23669e(100));
    }

    /* JADX INFO: renamed from: D */
    public static void m81161D() {
        String str;
        if (!f73915d || (str = f73905ad) == null) {
            return;
        }
        JNIBridge.set(129, str);
    }

    /* JADX INFO: renamed from: E */
    public static String m81162E() {
        String str = f73905ad;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public static void m81187a(int i) {
        Object objM81184a;
        Activity activity;
        int i2;
        boolean z = false;
        switch (i) {
            case 100:
                Object objM81194ac = m81194ac();
                if (objM81194ac == null || (objM81184a = m81184a(objM81194ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    Iterator it = ((Map) objM81184a).entrySet().iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        Object value = ((Map.Entry) it.next()).getValue();
                        if (value != null && (activity = (Activity) m81184a(value, (Class<?>) null, "activity")) != null) {
                            boolean zBooleanValue = ((Boolean) m81184a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) m81184a(value, (Class<?>) null, DXRecyclerLayout.LOAD_MORE_STOPED)).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f73903ab;
                            synchronized (weakHashMap) {
                                if (zBooleanValue || zBooleanValue2) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                    z2 = true;
                                }
                                weakHashMap.put(activity, Integer.valueOf(i2));
                                break;
                            }
                        }
                        z = true;
                    }
                    if (z) {
                        m81201b(z2);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                    return;
                }
            case 101:
                try {
                    boolean z3 = !new File(m81174Q()).exists();
                    f73888N = z3;
                    if (!z3 && !f73891Q) {
                        return;
                    }
                    m81189a(m81193ab());
                    f73891Q = false;
                    return;
                } catch (Throwable th2) {
                    C23671g.m81082a(th2);
                    return;
                }
            case 102:
                C23670f.m81068a(1, new RunnableC23669e(103));
                return;
            case 103:
                try {
                    C23671g.m81084a(new File(m81176S()));
                    return;
                } catch (Throwable th3) {
                    C23671g.m81082a(th3);
                    return;
                }
            case 104:
                C23672h.m81136d();
                C23677f.m81393a(102);
                if (m81163F()) {
                    C23676e.m81245C();
                    return;
                }
                return;
            default:
                if (!f73920i) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: ac */
    private static Object m81194ac() {
        Object objM81184a;
        Object objM81184a2 = m81184a((Application) C23671g.m81073a(), (Class<?>) Application.class, "mLoadedApk");
        if (objM81184a2 != null && (objM81184a = m81184a(objM81184a2, (Class<?>) null, "mActivityThread")) != null) {
            return objM81184a;
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(null, new Object[0]);
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Object m81184a(Object obj, Class<?> cls, String str) {
        if (obj == null) {
            return null;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m81163F() {
        if (!f73906ae) {
            if (!C23671g.m81087a(C23664a.f73795a) && C23664a.f73795a.equals(C23676e.m81344h())) {
                f73907af = true;
                if (f73915d) {
                    JNIBridge.set(2, true);
                }
            }
            f73906ae = true;
        }
        return f73907af;
    }

    /* JADX INFO: renamed from: G */
    public static void m81164G() {
        f73908ag = true;
        if (f73915d) {
            JNIBridge.set(34, true);
        }
    }

    /* JADX INFO: renamed from: H */
    public static boolean m81165H() {
        return f73908ag;
    }

    /* JADX INFO: renamed from: I */
    public static int m81166I() {
        boolean zM81178U = m81178U();
        return m81224t() ? zM81178U ? 3 : 6 : m81223s() ? zM81178U ? 2 : 5 : zM81178U ? 4 : 1;
    }

    /* JADX INFO: renamed from: J */
    public static int m81167J() {
        boolean zM81179V = m81179V();
        boolean zM81180W = m81180W();
        boolean zM81181X = m81181X();
        if (m81224t()) {
            if (zM81179V) {
                return 12;
            }
            if (zM81180W) {
                return 14;
            }
            return zM81181X ? 16 : 98;
        }
        if (!m81223s()) {
            return 1;
        }
        if (zM81179V) {
            return 11;
        }
        if (zM81180W) {
            return 13;
        }
        return zM81181X ? 15 : 97;
    }

    /* JADX INFO: renamed from: b */
    public static void m81199b(int i) {
        f73883I = i;
        m81168K();
    }

    /* JADX INFO: renamed from: K */
    public static void m81168K() {
        if (f73915d) {
            JNIBridge.nativeSet(27, f73883I, AgooConstants.ACK_PACK_NULL, null);
            JNIBridge.set(30, f73886L);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81204c(int i) {
        return (i & f73883I) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81191a(Object obj, String str, RunnableC23669e runnableC23669e) {
        FileChannel channel;
        boolean zM81063a;
        synchronized (obj) {
            FileChannel fileChannel = null;
            fileLockLock = null;
            FileLock fileLockLock = null;
            FileChannel fileChannel2 = null;
            boolean zM81063a2 = false;
            if (f73915d) {
                int iNativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (iNativeOpenFile < 0) {
                    C23665a.m81031a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                try {
                    boolean zNativeLockFile = JNIBridge.nativeLockFile(iNativeOpenFile, true);
                    try {
                        zM81063a = runnableC23669e.m81063a();
                        return zM81063a;
                    } finally {
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                    }
                } finally {
                    JNIBridge.nativeCloseFile(iNativeOpenFile);
                }
            }
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    C23671g.m81082a(e);
                }
            }
            try {
                try {
                    channel = new RandomAccessFile(file, "rw").getChannel();
                } catch (Throwable th) {
                    th = th;
                    C23671g.m81080a(fileChannel2);
                    throw th;
                }
            } catch (Exception e2) {
                try {
                    C23671g.m81082a(e2);
                    channel = null;
                } catch (Exception e3) {
                    e = e3;
                    C23671g.m81082a(e);
                    C23671g.m81080a(fileChannel);
                    zM81063a = zM81063a2;
                    return zM81063a;
                }
            }
            if (channel != null) {
                try {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e4) {
                        try {
                            C23671g.m81082a(e4);
                        } catch (Exception e5) {
                            e = e5;
                            fileChannel = channel;
                            C23671g.m81082a(e);
                            C23671g.m81080a(fileChannel);
                        }
                    }
                } catch (Throwable th2) {
                    fileChannel2 = channel;
                    th = th2;
                    C23671g.m81080a(fileChannel2);
                    throw th;
                }
            }
            try {
                zM81063a2 = runnableC23669e.m81063a();
                C23671g.m81080a(channel);
                zM81063a = zM81063a2;
                return zM81063a;
            } finally {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e6) {
                        C23671g.m81082a(e6);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ad */
    private static boolean m81195ad() {
        String strM81074a = C23671g.m81074a(new File("/proc/self/cgroup"), 512, false);
        if (C23671g.m81087a(strM81074a)) {
            return false;
        }
        return strM81074a.contains("/bg_non_interactive") || strM81074a.contains("/background");
    }

    /* JADX INFO: renamed from: L */
    public static boolean m81169L() {
        if (!f73910ai) {
            synchronized (f73911aj) {
                try {
                    if (!f73910ai) {
                        f73909ah = m81196ae();
                        f73910ai = true;
                    }
                } finally {
                }
            }
        }
        return f73909ah;
    }

    /* JADX INFO: renamed from: ae */
    private static boolean m81196ae() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                if (objInvoke != null && (objInvoke instanceof Boolean)) {
                    return ((Boolean) objInvoke).booleanValue();
                }
            }
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        int iMyUid = Process.myUid() % 100000;
        return iMyUid >= 99000 && iMyUid <= 99999;
    }

    /* JADX INFO: renamed from: M */
    public static void m81170M() {
        if (C23676e.m81248F() || m81169L() || f73912ak != null || C23678g.m81458h() < 0) {
            return;
        }
        try {
            Context contextM81073a = C23671g.m81073a();
            Intent launchIntentForPackage = contextM81073a.getPackageManager().getLaunchIntentForPackage(contextM81073a.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            f73912ak = PendingIntent.getActivity(contextM81073a, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81200b(Context context) {
        long j;
        boolean z;
        C23665a.m81029a("Restart APP");
        if (context == null) {
            return;
        }
        if (f73927p == null) {
            f73927p = m81205d("rt");
        }
        File file = new File(f73927p);
        try {
            j = Long.parseLong(C23671g.m81097d(file));
        } catch (Throwable th) {
            C23671g.m81082a(th);
            j = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (C23678g.m81458h() < 0 || (j > 0 && jCurrentTimeMillis - j <= C23678g.m81458h())) {
            z = false;
        } else {
            m81209f(C23678g.m81437U());
            C23671g.m81085a(file, String.valueOf(jCurrentTimeMillis));
            z = true;
        }
        C23665a.m81029a("lastTime: " + j + ", currentTime: " + jCurrentTimeMillis + ", needRestart: " + z);
        if (z) {
            try {
                C23675d.m81238a(true);
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
            m81171N();
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m81171N() {
        if (f73912ak == null) {
            C23665a.m81032b("Restart intent is null!");
            return false;
        }
        try {
            C23665a.m81030a("crashsdk", "restarting ...");
            ((AlarmManager) C23671g.m81073a().getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 200, f73912ak);
            return true;
        } catch (Throwable th) {
            C23671g.m81082a(th);
            return false;
        }
    }
}
