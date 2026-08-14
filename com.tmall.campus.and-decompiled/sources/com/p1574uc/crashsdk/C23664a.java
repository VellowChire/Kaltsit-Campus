package com.p1574uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.Log;
import android.util.SparseArray;
import com.p1574uc.crashsdk.export.LogType;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23666b;
import com.p1574uc.crashsdk.p1575a.C23670f;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.RunnableC23669e;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.crashsdk.a */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23664a {

    /* JADX INFO: renamed from: a */
    public static String f73795a = "";

    /* JADX INFO: renamed from: b */
    public static String f73796b = "";

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ boolean f73798d = true;

    /* JADX INFO: renamed from: e */
    private static final Map<String, String> f73799e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final List<String> f73800f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private static String f73801g = "";

    /* JADX INFO: renamed from: h */
    private static String f73802h = null;

    /* JADX INFO: renamed from: i */
    private static int f73803i = -1;

    /* JADX INFO: renamed from: j */
    private static long f73804j = 0;

    /* JADX INFO: renamed from: k */
    private static final HashMap<String, Object[]> f73805k = new HashMap<>();

    /* JADX INFO: renamed from: l */
    private static final List<String> f73806l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private static int f73807m = 0;

    /* JADX INFO: renamed from: n */
    private static int f73808n = 0;

    /* JADX INFO: renamed from: o */
    private static int f73809o = 0;

    /* JADX INFO: renamed from: p */
    private static int f73810p = 0;

    /* JADX INFO: renamed from: q */
    private static final HashMap<String, Object[]> f73811q = new HashMap<>();

    /* JADX INFO: renamed from: r */
    private static final List<String> f73812r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private static int f73813s = 0;

    /* JADX INFO: renamed from: t */
    private static int f73814t = 0;

    /* JADX INFO: renamed from: u */
    private static int f73815u = 0;

    /* JADX INFO: renamed from: v */
    private static int f73816v = 0;

    /* JADX INFO: renamed from: w */
    private static int f73817w = 0;

    /* JADX INFO: renamed from: x */
    private static int f73818x = 0;

    /* JADX INFO: renamed from: y */
    private static final SparseArray<Object[]> f73819y = new SparseArray<>();

    /* JADX INFO: renamed from: z */
    private static final List<Integer> f73820z = new ArrayList();

    /* JADX INFO: renamed from: A */
    private static final HashMap<String, Object[]> f73786A = new HashMap<>();

    /* JADX INFO: renamed from: B */
    private static final List<String> f73787B = new ArrayList();

    /* JADX INFO: renamed from: C */
    private static int f73788C = 0;

    /* JADX INFO: renamed from: D */
    private static int f73789D = 0;

    /* JADX INFO: renamed from: E */
    private static int f73790E = 0;

    /* JADX INFO: renamed from: c */
    static boolean f73797c = false;

    /* JADX INFO: renamed from: F */
    private static Runnable f73791F = new RunnableC23669e(201);

    /* JADX INFO: renamed from: G */
    private static boolean f73792G = false;

    /* JADX INFO: renamed from: H */
    private static boolean f73793H = false;

    /* JADX INFO: renamed from: I */
    private static boolean f73794I = false;

    /* JADX INFO: renamed from: o */
    private static boolean m81027o() {
        try {
            PackageInfo packageInfo = C23671g.m81073a().getPackageManager().getPackageInfo(f73795a, 0);
            f73802h = packageInfo.versionName;
            f73804j = packageInfo.lastUpdateTime;
            f73803i = packageInfo.versionCode;
            return true;
        } catch (Throwable th) {
            C23671g.m81091b(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m80997a() {
        String str = f73802h;
        if (str != null) {
            return str;
        }
        if (m81027o()) {
            return f73802h;
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static long m81010b() {
        return f73804j;
    }

    /* JADX INFO: renamed from: c */
    public static int m81014c() {
        if (f73803i == -1) {
            m81027o();
        }
        return f73803i;
    }

    /* JADX INFO: renamed from: a */
    public static void m81005a(String str, String str2) {
        Map<String, String> map = f73799e;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    f73800f.add(str);
                }
                map.put(str, str2);
                if (C23673b.f73915d) {
                    JNIBridge.nativeAddHeaderInfo(str, str2);
                }
                C23676e.m81373y();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m81016d() {
        StringBuilder sb = new StringBuilder();
        synchronized (f73799e) {
            try {
                for (String str : f73800f) {
                    String str2 = f73799e.get(str);
                    sb.append(str);
                    sb.append(ResponseProtocolType.COMMENT);
                    if (str2 != null) {
                        sb.append(str2);
                    }
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append(String.format(Locale.US, "(saved at %s)\n", C23676e.m81356n()));
        C23666b.m81038a(C23673b.m81212h(), sb.toString());
    }

    /* JADX INFO: renamed from: e */
    public static void m81017e() {
        if (!f73798d && !C23673b.f73915d) {
            throw new AssertionError();
        }
        synchronized (f73799e) {
            try {
                for (String str : f73800f) {
                    JNIBridge.nativeAddHeaderInfo(str, f73799e.get(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81001a(OutputStream outputStream, String str) {
        synchronized (f73799e) {
            try {
                for (String str2 : f73800f) {
                    try {
                        StringBuilder sb = new StringBuilder(11);
                        sb.append(str2);
                        sb.append(ResponseProtocolType.COMMENT);
                        String str3 = f73799e.get(str2);
                        if (str3 != null) {
                            sb.append(str3);
                        }
                        sb.append("\n");
                        outputStream.write(sb.toString().getBytes(str));
                    } catch (Throwable th) {
                        C23676e.m81289a(th, outputStream);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m81018f() {
        return new byte[]{24, 99, 121, 60};
    }

    /* JADX INFO: renamed from: a */
    public static int m80996a(String str, String str2, boolean z, boolean z2, int i, boolean z3) {
        int iRemoveType;
        int iIntValue;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            C23665a.m81031a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f73805k;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i);
                } else {
                    iRemoveType = i;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i2 = f73807m;
                    if (i2 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f73807m = i2 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i3 = f73808n;
                    if (i3 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f73808n = i3 + 1;
                    }
                }
                if (LogType.isForUnexp(iRemoveType) && !LogType.isForUnexp(iIntValue)) {
                    int i4 = f73809o;
                    if (i4 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    } else {
                        f73809o = i4 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i5 = f73810p;
                    if (i5 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f73810p = i5 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f73806l.add(str);
                }
                if (C23673b.f73915d && (1048833 & i) != 0) {
                    int iNativeAddDumpFile = JNIBridge.nativeAddDumpFile(str, str2, z, z2, i, z3);
                    if (!LogType.isForNative(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForUnexp(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    }
                    if (!LogType.isForANR(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), str2, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m81019g() {
        if (!f73798d && !C23673b.f73915d) {
            throw new AssertionError();
        }
        synchronized (f73805k) {
            try {
                for (String str : f73806l) {
                    Object[] objArr = f73805k.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddDumpFile(str, (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), iIntValue, ((Boolean) objArr[4]).booleanValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #3 {all -> 0x003e, blocks: (B:12:0x0025, B:14:0x002f, B:22:0x004a, B:24:0x0055, B:19:0x0043), top: B:77:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba A[Catch: all -> 0x00b4, TryCatch #2 {all -> 0x00b4, blocks: (B:36:0x0083, B:38:0x009f, B:40:0x00a7, B:45:0x00ba, B:46:0x00be, B:47:0x00c1), top: B:75:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1 A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #2 {all -> 0x00b4, blocks: (B:36:0x0083, B:38:0x009f, B:40:0x00a7, B:45:0x00ba, B:46:0x00be, B:47:0x00c1), top: B:75:0x0083 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81004a(OutputStream outputStream, String str, ArrayList<String> arrayList) {
        int i;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iM81301b;
        boolean z = arrayList == null;
        boolean zM81248F = C23676e.m81248F();
        synchronized (f73805k) {
            try {
                int i2 = 0;
                for (String str2 : f73806l) {
                    try {
                        Object[] objArr = f73805k.get(str2);
                        if (arrayList == null) {
                            if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                                if (!((Boolean) objArr[3]).booleanValue()) {
                                    try {
                                        outputStream.write((str2 + "\n").getBytes(str));
                                    } catch (Throwable th) {
                                        th = th;
                                        C23676e.m81289a(th, outputStream);
                                    }
                                }
                                i = i2 <= 153600 ? 153600 : i2;
                                try {
                                    int iMin = Math.min(20480, 153600 - i);
                                    zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                                    String str3 = (String) objArr[1];
                                    zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                    if (zM81248F || str3.startsWith("/proc/")) {
                                        if (!zBooleanValue) {
                                            iM81301b = C23676e.m81269a(outputStream, str3, iMin);
                                        } else {
                                            iM81301b = C23676e.m81301b(outputStream, str3, iMin);
                                        }
                                        i += iM81301b;
                                    } else {
                                        C23676e.m81285a(outputStream, "FILE", str3, iMin, zBooleanValue, zBooleanValue2);
                                    }
                                    i2 = i;
                                    if (!zBooleanValue2 && z && !zM81248F) {
                                        File file = new File(str3);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i2 = i;
                                    C23676e.m81289a(th, outputStream);
                                }
                            }
                        } else if (m81007a(arrayList, str2)) {
                            if (!((Boolean) objArr[3]).booleanValue()) {
                            }
                            if (i2 <= 153600) {
                            }
                            int iMin2 = Math.min(20480, 153600 - i);
                            zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                            String str32 = (String) objArr[1];
                            zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                            if (zM81248F) {
                                if (!zBooleanValue) {
                                }
                                i += iM81301b;
                                i2 = i;
                                if (!zBooleanValue2) {
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (arrayList != null && zM81248F) {
                    for (String str4 : arrayList) {
                        if (!m81007a(f73806l, str4)) {
                            C23676e.m81284a(outputStream, "CUSTOMDUMPFILE", str4);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m81020h() {
        StringBuilder sb = new StringBuilder();
        synchronized (f73805k) {
            try {
                boolean z = true;
                for (String str : f73806l) {
                    if (LogType.isForJava(((Integer) f73805k.get(str)[0]).intValue())) {
                        if (!z) {
                            sb.append("`");
                        }
                        sb.append(str);
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m80998a(String str) {
        HashMap<String, Object[]> map = f73805k;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr == null) {
                    return null;
                }
                return String.format(Locale.US, "%s%s%d%d", (String) objArr[1], "`", Integer.valueOf(((Boolean) objArr[2]).booleanValue() ? 1 : 0), Integer.valueOf(((Boolean) objArr[3]).booleanValue() ? 1 : 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81007a(List<String> list, String str) {
        if (C23671g.m81087a(str)) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0099 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:7:0x000d, B:9:0x0013, B:11:0x0027, B:16:0x002e, B:18:0x0038, B:20:0x003e, B:31:0x0058, B:25:0x0049, B:28:0x004e, B:32:0x005f, B:29:0x0052, B:33:0x0062, B:35:0x0069, B:37:0x006f, B:51:0x0099, B:53:0x00a0, B:55:0x00a8, B:57:0x00ae, B:59:0x00b2, B:61:0x00b8, B:62:0x00bc, B:64:0x00c4, B:66:0x00ca, B:68:0x00ce, B:70:0x00d4, B:71:0x00d8, B:73:0x00de, B:76:0x00e2, B:77:0x00e7, B:79:0x00eb, B:81:0x00f1, B:83:0x00fd, B:85:0x0103, B:87:0x010a, B:88:0x010f, B:90:0x0115, B:92:0x011b, B:93:0x0120, B:95:0x0126, B:97:0x012c, B:99:0x0134, B:100:0x0150, B:42:0x007b, B:45:0x0080, B:46:0x008a, B:49:0x0091), top: B:104:0x000d }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m80995a(String str, int i, Callable<String> callable, long j, int i2) {
        int iRemoveType;
        int iIntValue;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (str == null) {
            return 0;
        }
        HashMap<String, Object[]> map = f73811q;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i);
                    if (iIntValue == iRemoveType) {
                        return iIntValue;
                    }
                } else {
                    iRemoveType = i;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i3 = f73813s;
                    if (i3 < 8) {
                        if (j != 0) {
                            int i4 = f73817w;
                            if (i4 < 6) {
                                f73817w = i4 + 1;
                                f73813s = i3 + 1;
                            }
                        } else if (i3 - f73817w < 6) {
                            f73813s = i3 + 1;
                        }
                    }
                    iRemoveType = LogType.removeType(iRemoveType, 16);
                }
                if (!LogType.isForNative(iRemoveType) || LogType.isForNative(iIntValue)) {
                    z = false;
                    z2 = false;
                } else {
                    int i5 = f73814t;
                    if (i5 >= 6) {
                        z = false;
                        z2 = false;
                        z5 = true;
                        if (z5) {
                        }
                    } else if (j != 0) {
                        int i6 = f73818x;
                        if (i6 >= 4) {
                            z = false;
                            z2 = false;
                            z5 = true;
                            if (z5) {
                                iRemoveType = LogType.removeType(iRemoveType, 1);
                            }
                        } else {
                            f73818x = i6 + 1;
                            f73814t = i5 + 1;
                            z5 = false;
                            z = true;
                            z2 = true;
                            if (z5) {
                            }
                        }
                    } else if (i5 - f73818x >= 4) {
                        z = false;
                        z2 = false;
                        z5 = true;
                        if (z5) {
                        }
                    } else {
                        f73814t = i5 + 1;
                        z5 = false;
                        z2 = false;
                        z = true;
                        if (z5) {
                        }
                    }
                }
                if (!LogType.isForANR(iRemoveType) || LogType.isForANR(iIntValue)) {
                    z3 = false;
                } else {
                    int i7 = f73816v;
                    if (i7 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        z3 = false;
                    } else {
                        f73816v = i7 + 1;
                        z3 = true;
                    }
                }
                if (!LogType.isForUnexp(iRemoveType) || LogType.isForUnexp(iIntValue)) {
                    z4 = false;
                } else {
                    int i8 = f73815u;
                    if (i8 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        z4 = false;
                    } else {
                        f73815u = i8 + 1;
                        z4 = true;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f73812r.add(str);
                }
                if (C23673b.f73915d && (1048833 & i) != 0) {
                    int iNativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i, j, i2);
                    if (!LogType.isForNative(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                        if (z) {
                            f73814t--;
                        }
                        if (z2) {
                            f73818x--;
                        }
                    }
                    if (!LogType.isForANR(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        if (z3) {
                            f73816v--;
                        }
                    }
                    if (!LogType.isForUnexp(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        if (z4) {
                            f73815u--;
                        }
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), callable, Long.valueOf(j), Integer.valueOf(i2)});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m81021i() {
        if (!f73798d && !C23673b.f73915d) {
            throw new AssertionError();
        }
        synchronized (f73811q) {
            try {
                for (String str : f73812r) {
                    Object[] objArr = f73811q.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddCallbackInfo(str, iIntValue, ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|(2:52|8)|(3:60|10|(4:57|12|65|61)(4:56|18|(1:20)(1:21)|(1:26)(1:25)))(3:55|15|(4:58|17|62|61)(5:59|18|(0)(0)|(2:23|26)(0)|61))|48|29|63|61|5) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        com.p1574uc.crashsdk.C23676e.m81289a(r2, r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x005f, B:23:0x0077, B:25:0x007d, B:26:0x0085, B:21:0x006d, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81003a(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        Object[] objArr;
        int iIntValue;
        long jLongValue;
        String string;
        synchronized (f73811q) {
            try {
                for (String str3 : f73812r) {
                    try {
                        objArr = f73811q.get(str3);
                        iIntValue = ((Integer) objArr[0]).intValue();
                    } catch (Throwable th) {
                        C23676e.m81289a(th, outputStream);
                    }
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            outputStream.write((str3 + "\n").getBytes(str));
                            jLongValue = ((Long) objArr[2]).longValue();
                            if (jLongValue == 0) {
                                string = JNIBridge.nativeGetCallbackInfo(str3, jLongValue, ((Integer) objArr[3]).intValue(), false);
                            } else {
                                string = m81012b(str3, false).toString();
                            }
                            if (string == null && string.length() > 0) {
                                outputStream.write(string.getBytes(str));
                            } else {
                                outputStream.write("(data is null)\n".getBytes(str));
                            }
                        }
                    } else if (m81007a(arrayList, str3)) {
                        outputStream.write((str3 + "\n").getBytes(str));
                        jLongValue = ((Long) objArr[2]).longValue();
                        if (jLongValue == 0) {
                        }
                        if (string == null) {
                            outputStream.write("(data is null)\n".getBytes(str));
                        }
                    }
                    outputStream.write("\n".getBytes(str));
                    outputStream.write(str2.getBytes(str));
                }
                if (arrayList != null && C23676e.m81248F()) {
                    for (String str4 : arrayList) {
                        if (!m81007a(f73812r, str4)) {
                            C23676e.m81284a(outputStream, "CUSTOMCALLBACKINFO", str4);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m80999a(String str, boolean z) {
        String string;
        HashMap<String, Object[]> map = f73811q;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                long jLongValue = ((Long) objArr[2]).longValue();
                if (jLongValue != 0) {
                    string = JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), z);
                } else {
                    string = m81012b(str, z).toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    private static StringBuilder m81012b(String str, boolean z) {
        String strM81234a;
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr = f73811q.get(str);
            try {
                if (objArr == null) {
                    strM81234a = "Unknown callback: " + str;
                } else {
                    Callable callable = (Callable) objArr[1];
                    if (callable != null) {
                        strM81234a = (String) callable.call();
                    } else {
                        strM81234a = C23675d.m81234a(str, z);
                    }
                }
                if (strM81234a != null) {
                    sb.append(strM81234a);
                }
            } catch (Throwable th) {
                sb.append("[DEBUG] Callback occurred new exception:\n");
                sb.append(Log.getStackTraceString(th));
            }
        } catch (Throwable th2) {
            C23671g.m81082a(th2);
        }
        try {
            if (sb.length() == 0) {
                sb.append("(data is null)\n");
            }
        } catch (Throwable th3) {
            C23671g.m81082a(th3);
        }
        return sb;
    }

    /* JADX INFO: renamed from: j */
    public static String m81022j() {
        String string;
        synchronized (f73811q) {
            StringBuilder sb = new StringBuilder();
            List<String> list = f73812r;
            synchronized (list) {
                try {
                    boolean z = true;
                    for (String str : list) {
                        if (LogType.isForJava(((Integer) f73811q.get(str)[0]).intValue())) {
                            if (!z) {
                                sb.append("`");
                            }
                            sb.append(str);
                            z = false;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            string = sb.toString();
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81006a(String str, Thread thread) {
        if (thread == null) {
            return false;
        }
        SparseArray<Object[]> sparseArray = f73819y;
        synchronized (sparseArray) {
            try {
                int id = (int) thread.getId();
                if (sparseArray.get(id) == null) {
                    f73820z.add(Integer.valueOf(id));
                }
                sparseArray.put(id, new Object[]{new WeakReference(thread), str});
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4 A[Catch: all -> 0x00ce, TryCatch #6 {all -> 0x00ce, blocks: (B:36:0x00bd, B:38:0x00c4, B:41:0x00d0, B:43:0x00d5, B:45:0x00d9, B:46:0x00e2), top: B:71:0x00bd, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[Catch: all -> 0x00ce, TryCatch #6 {all -> 0x00ce, blocks: (B:36:0x00bd, B:38:0x00c4, B:41:0x00d0, B:43:0x00d5, B:45:0x00d9, B:46:0x00e2), top: B:71:0x00bd, outer: #4 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81002a(OutputStream outputStream, String str, String str2) {
        Thread thread;
        String str3;
        StackTraceElement[] stackTrace;
        int length;
        int i;
        Object[] objArr;
        synchronized (f73819y) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                for (Integer num : f73820z) {
                    int iIntValue = num.intValue();
                    String str4 = null;
                    try {
                        objArr = f73819y.get(iIntValue);
                    } catch (Throwable th) {
                        th = th;
                        thread = null;
                    }
                    if (objArr != null) {
                        thread = (Thread) ((WeakReference) objArr[0]).get();
                        try {
                            str3 = (String) objArr[1];
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (thread == null) {
                            try {
                                C23665a.m81032b("Thread (" + str3 + ", " + iIntValue + ") has exited!");
                            } catch (Throwable th3) {
                                th = th3;
                                str4 = str3;
                                C23676e.m81289a(th, outputStream);
                                str3 = str4;
                                try {
                                    Locale locale = Locale.US;
                                    outputStream.write(String.format(locale, "Thread Name: '%s'\n", str3).getBytes(str));
                                    outputStream.write(String.format(locale, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                                } catch (Throwable th4) {
                                    C23676e.m81289a(th4, outputStream);
                                }
                                try {
                                    stackTrace = thread.getStackTrace();
                                    if (stackTrace.length == 0) {
                                    }
                                    length = stackTrace.length;
                                    boolean z = true;
                                    i = 0;
                                    while (i < length) {
                                    }
                                } catch (Throwable th5) {
                                    C23676e.m81289a(th5, outputStream);
                                }
                                try {
                                    outputStream.write("\n".getBytes(str));
                                    outputStream.write(str2.getBytes(str));
                                } catch (Throwable th6) {
                                    C23676e.m81289a(th6, outputStream);
                                }
                            }
                        } else if (threadCurrentThread != thread) {
                            Locale locale2 = Locale.US;
                            outputStream.write(String.format(locale2, "Thread Name: '%s'\n", str3).getBytes(str));
                            outputStream.write(String.format(locale2, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                            stackTrace = thread.getStackTrace();
                            if (stackTrace.length == 0) {
                                outputStream.write("  (no stack frames)".getBytes(str));
                            }
                            length = stackTrace.length;
                            boolean z2 = true;
                            i = 0;
                            while (i < length) {
                                StackTraceElement stackTraceElement = stackTrace[i];
                                if (!z2) {
                                    outputStream.write("\n".getBytes(str));
                                }
                                outputStream.write(String.format(Locale.US, "  at %s", stackTraceElement.toString()).getBytes(str));
                                i++;
                                z2 = false;
                            }
                            outputStream.write("\n".getBytes(str));
                            outputStream.write(str2.getBytes(str));
                        }
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m80994a(String str, int i, int i2) {
        int iRemoveType;
        int iIntValue;
        if (str == null || i <= 0) {
            return 0;
        }
        if (i > 1500) {
            C23665a.m81031a("crashsdk", "createCachedInfo: capacity is too large!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f73786A;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[1]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i2);
                } else {
                    iRemoveType = i2;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i3 = f73788C;
                    if (i3 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f73788C = i3 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i4 = f73789D;
                    if (i4 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f73789D = i4 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i5 = f73790E;
                    if (i5 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f73790E = i5 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f73787B.add(str);
                }
                if (C23673b.f73915d && (i2 & 1048577) != 0) {
                    int iNativeCreateCachedInfo = JNIBridge.nativeCreateCachedInfo(str, i, iRemoveType);
                    if (!LogType.isForNative(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForANR(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(i), Integer.valueOf(iRemoveType), new ArrayList()});
                return iRemoveType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m81009b(String str, String str2) {
        int iAddType;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, 2048);
        }
        HashMap<String, Object[]> map = f73786A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr != null) {
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (list.size() >= iIntValue) {
                        list.remove(0);
                    }
                    list.add(str2);
                    iAddType = LogType.isForJava(iIntValue2) ? LogType.addType(0, 16) : 0;
                    if (!C23673b.f73915d) {
                        if (LogType.isForNative(iIntValue2)) {
                            iAddType = LogType.addType(iAddType, 1);
                        }
                        if (LogType.isForANR(iIntValue2)) {
                            iAddType = LogType.addType(iAddType, 1048576);
                        }
                    }
                    iAddType = iAddType;
                    iAddType = iIntValue2;
                } else {
                    iAddType = 0;
                }
                if (C23673b.f73915d && JNIBridge.nativeAddCachedInfo(str, str2)) {
                    if (LogType.isForNative(iAddType)) {
                        iAddType = LogType.addType(iAddType, 1);
                    }
                    if (LogType.isForANR(iAddType)) {
                        iAddType = LogType.addType(iAddType, 1048576);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iAddType;
    }

    /* JADX INFO: renamed from: k */
    public static void m81023k() {
        if (!f73798d && !C23673b.f73915d) {
            throw new AssertionError();
        }
        synchronized (f73786A) {
            try {
                for (String str : f73787B) {
                    Object[] objArr = f73786A.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if ((1048577 & iIntValue2) != 0 && JNIBridge.nativeCreateCachedInfo(str, iIntValue, iIntValue2) != 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext() && JNIBridge.nativeAddCachedInfo(str, (String) it.next())) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m81013b(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        synchronized (f73786A) {
            try {
                for (String str3 : f73787B) {
                    Object[] objArr = f73786A.get(str3);
                    Integer num = (Integer) objArr[0];
                    num.intValue();
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            try {
                                outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), num).getBytes(str));
                            } catch (Throwable th) {
                                C23676e.m81289a(th, outputStream);
                            }
                            try {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    outputStream.write(((String) it.next()).getBytes(str));
                                    outputStream.write("\n".getBytes(str));
                                }
                            } catch (Throwable th2) {
                                C23676e.m81289a(th2, outputStream);
                            }
                            try {
                                outputStream.write("\n".getBytes(str));
                                outputStream.write(str2.getBytes(str));
                            } catch (Throwable th3) {
                                C23676e.m81289a(th3, outputStream);
                            }
                        }
                    } else if (m81007a(arrayList, str3)) {
                    }
                }
                if (arrayList != null && C23676e.m81248F()) {
                    for (String str4 : arrayList) {
                        if (!m81007a(f73787B, str4)) {
                            C23676e.m81284a(outputStream, "CUSTOMCACHEDINFO", str4);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static String m81024l() {
        StringBuilder sb = new StringBuilder();
        synchronized (f73786A) {
            try {
                boolean z = true;
                for (String str : f73787B) {
                    if (LogType.isForJava(((Integer) f73786A.get(str)[1]).intValue())) {
                        if (!z) {
                            sb.append("`");
                        }
                        sb.append(str);
                        z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m81011b(String str) {
        StringBuilder sb = new StringBuilder();
        HashMap<String, Object[]> map = f73786A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                Integer num = (Integer) objArr[0];
                num.intValue();
                List list = (List) objArr[2];
                sb.append(String.format(Locale.US, "%s (%d/%d)\n", str, Integer.valueOf(list.size()), num));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: a */
    public static int m80993a(int i, String str) {
        ?? r0;
        if (C23671g.m81087a(str)) {
            str = Thread.currentThread().getName();
        }
        if (!LogType.isForNative(i) && !LogType.isForANR(i)) {
            r0 = 0;
        } else if (C23673b.f73915d) {
            synchronized (f73819y) {
                JNIBridge.nativeCmd(4, i, str, null);
            }
            boolean zIsForNative = LogType.isForNative(i);
            r0 = zIsForNative;
            if (LogType.isForANR(i)) {
                r0 = (zIsForNative ? 1 : 0) | 1048576;
            }
        } else {
            C23665a.m81031a("crashsdk", "crashsdk so has not loaded!", null);
            r0 = 0;
        }
        if (!LogType.isForJava(i)) {
            return r0;
        }
        m81006a(str, Thread.currentThread());
        return r0 | 16;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81008a(boolean z) {
        int iM81421E;
        if (!C23673b.f73914c) {
            C23665a.m81030a("crashsdk", "Unexp log not enabled, skip update unexp info!");
            return false;
        }
        if (C23676e.m81248F() || C23673b.m81169L()) {
            return false;
        }
        if (z) {
            C23670f.m81067a(f73791F);
            iM81421E = 0;
        } else {
            if (!C23673b.m81159B()) {
                C23665a.m81030a("crashsdk", "Stop update unexp info in background!");
                return false;
            }
            if (C23678g.m81421E() <= 0) {
                return false;
            }
            if (C23670f.m81071b(f73791F)) {
                return true;
            }
            iM81421E = C23678g.m81421E() * 1000;
        }
        C23670f.m81069a(0, f73791F, iM81421E);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList<String> m81015c(String str) {
        if (C23671g.m81087a(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : strArrSplit) {
            if (!C23671g.m81087a(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static String m81025m() throws Throwable {
        if (!f73792G) {
            String strM81036a = C23666b.m81036a(C23673b.m81217m());
            f73801g = strM81036a;
            f73792G = true;
            if (strM81036a == null) {
                f73801g = "";
            }
        }
        return f73801g;
    }

    /* JADX INFO: renamed from: n */
    public static void m81026n() {
        m81028p();
        if (f73793H) {
            if (C23673b.f73915d) {
                JNIBridge.set(128, f73801g);
            }
        } else {
            f73793H = true;
            C23670f.m81068a(0, new RunnableC23669e(202));
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m81028p() {
        if (!f73794I && C23676e.m81292a()) {
            if (C23673b.f73915d || !C23673b.f73918g) {
                String str = String.format(Locale.US, "%s/%s/%s", C23678g.m81434R(), C23678g.m81435S(), C23678g.m81436T());
                C23665a.m81033b("crashsdk", "UUID: " + C23676e.m81362q());
                C23665a.m81033b("crashsdk", "Version: " + str);
                C23665a.m81033b("crashsdk", "Process Name: " + C23676e.m81344h());
                f73794I = true;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81000a(int i) {
        if (i == 201) {
            C23665a.m81030a("crashsdk", "Begin update info ...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C23673b.f73915d && f73797c) {
                JNIBridge.nativeCmd(11, C23678g.m81421E(), String.valueOf(C23678g.m81422F()), null);
            }
            C23665a.m81030a("crashsdk", "Update info took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            m81008a(false);
            return;
        }
        if (i == 202) {
            m81028p();
            Locale locale = Locale.US;
            String str = String.format(locale, "%s/%s/%s", C23678g.m81434R(), C23678g.m81435S(), C23678g.m81436T());
            f73801g = m81025m();
            if (C23673b.f73915d) {
                JNIBridge.set(128, f73801g);
            }
            boolean z = !str.equals(f73801g);
            if (z) {
                C23666b.m81038a(C23673b.m81217m(), str);
            }
            if (z && C23678g.m81471u()) {
                C23665a.m81030a("crashsdk", String.format(locale, "Is new version ('%s' -> '%s'), deleting old stats data!", f73801g, str));
                C23673b.m81226v();
                return;
            }
            return;
        }
        if (!f73798d) {
            throw new AssertionError();
        }
    }
}
