package com.p1574uc.crashsdk;

import android.util.SparseArray;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23670f;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.C23672h;
import com.p1574uc.crashsdk.p1575a.RunnableC23669e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.crashsdk.f */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23677f {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f74020a = true;

    /* JADX INFO: renamed from: b */
    private static final Object f74021b = new Object();

    /* JADX INFO: renamed from: c */
    private static final SparseArray<String> f74022c = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    private static final Object f74023d = new Object();

    /* JADX INFO: renamed from: e */
    private static boolean f74024e = false;

    /* JADX INFO: renamed from: a */
    public static void m81393a(int i) {
        m81394a(i, 1);
    }

    /* JADX INFO: renamed from: a */
    public static void m81394a(int i, int i2) {
        if (i2 == 0) {
            C23665a.m81032b("Add stat for type " + i + " with count 0!");
            return;
        }
        m81400a(C23673b.m81202c(), new RunnableC23669e(751, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81405b(int i, int i2) {
        try {
            C23673b.m81228x();
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        try {
            String strM81407c = m81407c(i);
            if (strM81407c == null) {
                C23665a.m81031a("crashsdk", "Stat type not exists: " + i, null);
                return false;
            }
            File file = new File(C23673b.m81202c());
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
            StringBuffer stringBufferM81392a = m81392a(file);
            if (C23671g.m81088a(stringBufferM81392a)) {
                if (stringBufferM81392a == null) {
                    stringBufferM81392a = new StringBuffer();
                }
                stringBufferM81392a.append("[");
                stringBufferM81392a.append(C23676e.m81344h());
                stringBufferM81392a.append("]\n");
            }
            m81396a(stringBufferM81392a, strM81407c, m81389a(stringBufferM81392a, strM81407c) + i2);
            return m81398a(file, stringBufferM81392a);
        } catch (Throwable th3) {
            C23671g.m81082a(th3);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static StringBuffer m81392a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        char[] cArrM81413d = m81413d();
        if (cArrM81413d == null) {
            C23665a.m81031a("crashsdk", "readCrashStatData alloc buffer failed!", null);
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                fileReader = new FileReader(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            int i = fileReader.read(cArrM81413d);
            if (i > 0) {
                fileReader2 = null;
                stringBuffer.append(cArrM81413d, 0, i);
            }
            C23671g.m81080a(fileReader);
        } catch (Exception e2) {
            e = e2;
            fileReader2 = fileReader;
            C23671g.m81082a(e);
            C23671g.m81080a(fileReader2);
        } catch (Throwable th2) {
            th = th2;
            fileReader2 = fileReader;
            C23671g.m81080a(fileReader2);
            throw th;
        }
        return stringBuffer;
    }

    /* JADX INFO: renamed from: a */
    private static String m81391a(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        int iIndexOf = stringBuffer.indexOf("[");
        if (iIndexOf < 0) {
            C23665a.m81031a("crashsdk", "getProcessName: Can not found process name start!", null);
            return null;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = stringBuffer.indexOf("]", i);
        if (iIndexOf2 < 0) {
            C23665a.m81031a("crashsdk", "getProcessName: Can not found process name end!", null);
            return null;
        }
        String strSubstring = stringBuffer.substring(i, iIndexOf2);
        if (strSubstring.length() > 0) {
            return strSubstring;
        }
        C23665a.m81031a("crashsdk", "getProcessName: process name is empty", null);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static int m81389a(StringBuffer stringBuffer, String str) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            return 0;
        }
        int iIndexOf2 = stringBuffer.indexOf("=", iIndexOf + str.length());
        if (iIndexOf2 < 0) {
            C23665a.m81032b(str + " line not contain '='!");
            return 0;
        }
        int i = iIndexOf2 + 1;
        int iIndexOf3 = stringBuffer.indexOf("\n", i);
        if (iIndexOf3 < 0) {
            iIndexOf3 = stringBuffer.length();
        }
        try {
            int i2 = Integer.parseInt(stringBuffer.substring(i, iIndexOf3));
            if (i2 < 0) {
                return 0;
            }
            return i2;
        } catch (NumberFormatException e) {
            C23671g.m81082a(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81396a(StringBuffer stringBuffer, String str, int i) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            if (i > 0) {
                stringBuffer.append(str);
                stringBuffer.append("=");
                stringBuffer.append(i);
                stringBuffer.append("\n");
                return;
            }
            return;
        }
        int iIndexOf2 = stringBuffer.indexOf("\n", iIndexOf);
        if (iIndexOf2 < 0) {
            iIndexOf2 = stringBuffer.length();
        }
        stringBuffer.replace(iIndexOf, iIndexOf2, str + "=" + String.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81398a(File file, StringBuffer stringBuffer) throws Throwable {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String string = stringBuffer.toString();
            fileWriter.write(string, 0, string.length());
            C23671g.m81080a(fileWriter);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            C23671g.m81082a(e);
            C23671g.m81080a(fileWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            C23671g.m81080a(fileWriter2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81406b(String str) throws Throwable {
        StringBuffer stringBuffer;
        File file = new File(str);
        StringBuffer stringBufferM81392a = m81392a(file);
        if (C23671g.m81088a(stringBufferM81392a)) {
            return false;
        }
        String strM81391a = m81391a(stringBufferM81392a);
        if (strM81391a == null || strM81391a.length() <= 0) {
            C23665a.m81031a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> sparseArrayM81414e = m81414e();
        HashMap map = new HashMap();
        boolean zM81429M = C23678g.m81429M();
        if (zM81429M) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("reportCrashStatImpl: processName: ");
            stringBuffer.append(strM81391a + "\n");
        } else {
            stringBuffer = null;
        }
        int i = 0;
        boolean z = false;
        while (i < sparseArrayM81414e.size()) {
            try {
                int iKeyAt = sparseArrayM81414e.keyAt(i);
                String str2 = sparseArrayM81414e.get(iKeyAt);
                SparseArray<String> sparseArray = sparseArrayM81414e;
                int iM81389a = m81389a(stringBufferM81392a, str2);
                if (iM81389a > 0) {
                    if (zM81429M) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(iKeyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(iM81389a);
                        stringBuffer.append("\n");
                    }
                    C23672h.m81118a(strM81391a, iKeyAt, iM81389a);
                    map.put(str2, Integer.valueOf(iM81389a));
                    m81396a(stringBufferM81392a, str2, 0);
                    z = true;
                }
                i++;
                sparseArrayM81414e = sparseArray;
            } catch (Throwable th) {
                if (z) {
                    m81398a(file, stringBufferM81392a);
                    if (map.size() > 0) {
                        String strM81186a = C23673b.m81186a(str);
                        if (map.size() > 0) {
                            if (C23671g.m81087a(strM81391a)) {
                                C23665a.m81031a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                            } else if (C23671g.m81087a(strM81186a)) {
                                C23665a.m81031a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                            } else {
                                m81400a(strM81186a, new RunnableC23669e(754, new Object[]{strM81391a, map, strM81186a}));
                            }
                        }
                    }
                }
                throw th;
            }
        }
        if (zM81429M) {
            C23665a.m81029a(stringBuffer.toString());
        }
        if (z) {
            m81398a(file, stringBufferM81392a);
            if (map.size() > 0) {
                String strM81186a2 = C23673b.m81186a(str);
                if (map.size() > 0) {
                    if (C23671g.m81087a(strM81391a)) {
                        C23665a.m81031a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                    } else if (C23671g.m81087a(strM81186a2)) {
                        C23665a.m81031a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                    } else {
                        m81400a(strM81186a2, new RunnableC23669e(754, new Object[]{strM81391a, map, strM81186a2}));
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m81395a(String str, HashMap<String, Integer> map, String str2) {
        try {
            C23673b.m81228x();
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
        try {
            File file = new File(str2);
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th2) {
                C23671g.m81082a(th2);
            }
            StringBuffer stringBufferM81392a = m81392a(file);
            if (C23671g.m81088a(stringBufferM81392a)) {
                if (stringBufferM81392a == null) {
                    stringBufferM81392a = new StringBuffer();
                }
                stringBufferM81392a.append("[");
                stringBufferM81392a.append(str);
                stringBufferM81392a.append("]\n");
            }
            boolean z = false;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                int iIntValue = entry.getValue().intValue();
                if (iIntValue > 0) {
                    String key = entry.getKey();
                    m81396a(stringBufferM81392a, key, iIntValue + m81389a(stringBufferM81392a, key));
                    z = true;
                }
            }
            if (z) {
                m81398a(file, stringBufferM81392a);
            }
        } catch (Throwable th3) {
            C23671g.m81082a(th3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81390a(boolean z) {
        if (z) {
            return m81410c(C23673b.m81207e()) ? 1 : 0;
        }
        File[] fileArrM81210f = C23673b.m81210f();
        if (fileArrM81210f == null) {
            return 0;
        }
        int i = 0;
        for (File file : fileArrM81210f) {
            if (m81410c(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m81410c(String str) {
        if (!C23671g.m81087a(str) && new File(str).exists()) {
            return m81400a(str, new RunnableC23669e(755, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m81412d(String str) throws Throwable {
        if (!f74020a && str == null) {
            throw new AssertionError();
        }
        File file = new File(str);
        StringBuffer stringBufferM81392a = m81392a(file);
        if (C23671g.m81088a(stringBufferM81392a)) {
            return false;
        }
        String strM81391a = m81391a(stringBufferM81392a);
        StringBuffer stringBuffer = null;
        if (strM81391a == null || strM81391a.length() <= 0) {
            C23665a.m81031a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> sparseArrayM81414e = m81414e();
        boolean zM81429M = C23678g.m81429M();
        if (zM81429M) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("notifyStatsDetailImpl: processName: ");
            stringBuffer.append(strM81391a + "\n");
        }
        boolean z = false;
        for (int i = 0; i < sparseArrayM81414e.size(); i++) {
            try {
                int iKeyAt = sparseArrayM81414e.keyAt(i);
                String str2 = sparseArrayM81414e.get(iKeyAt);
                int iM81389a = m81389a(stringBufferM81392a, str2);
                if (iM81389a > 0) {
                    if (zM81429M) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(iKeyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(iM81389a);
                        stringBuffer.append("\n");
                    }
                    C23675d.m81236a(strM81391a, iKeyAt, iM81389a);
                    m81396a(stringBufferM81392a, str2, 0);
                    z = true;
                }
            } catch (Throwable th) {
                if (z) {
                    m81398a(file, stringBufferM81392a);
                }
                throw th;
            }
        }
        if (zM81429M) {
            C23665a.m81029a(stringBuffer.toString());
        }
        if (z) {
            C23675d.m81236a(strM81391a, 1000000, 0);
        }
        if (z) {
            m81398a(file, stringBufferM81392a);
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static int m81403b(boolean z) {
        if (z) {
            return m81415e(C23673b.m81207e()) ? 1 : 0;
        }
        File[] fileArrM81210f = C23673b.m81210f();
        if (fileArrM81210f == null) {
            return 0;
        }
        int i = 0;
        for (File file : fileArrM81210f) {
            if (m81415e(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m81415e(String str) {
        if (!C23671g.m81087a(str) && new File(str).exists()) {
            return m81400a(str, new RunnableC23669e(756, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static char[] m81413d() {
        char[] cArr = null;
        int i = 1024;
        while (cArr == null && i > 0) {
            try {
                cArr = new char[i];
            } catch (Throwable unused) {
                i /= 2;
                if (i < 512) {
                    return cArr;
                }
            }
        }
        return cArr;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81400a(String str, RunnableC23669e runnableC23669e) {
        return C23673b.m81191a(f74021b, str, runnableC23669e);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81401a(String str, boolean z) {
        if (C23672h.m81125a(z, "crash detail report")) {
            return false;
        }
        return m81400a(str, new RunnableC23669e(752, new Object[]{str}));
    }

    /* JADX INFO: renamed from: c */
    private static String m81407c(int i) {
        String str;
        m81416f();
        SparseArray<String> sparseArray = f74022c;
        synchronized (sparseArray) {
            str = sparseArray.get(i);
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    private static SparseArray<String> m81414e() {
        SparseArray<String> sparseArrayClone;
        m81416f();
        SparseArray<String> sparseArray = f74022c;
        synchronized (sparseArray) {
            sparseArrayClone = sparseArray.clone();
        }
        return sparseArrayClone;
    }

    /* JADX INFO: renamed from: f */
    private static void m81416f() {
        SparseArray<String> sparseArray = f74022c;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() != 0) {
                    return;
                }
                sparseArray.put(100, "start_pv");
                sparseArray.put(102, "start_hpv");
                sparseArray.put(1, "all_all");
                sparseArray.put(2, "all_fg");
                sparseArray.put(101, "all_bg");
                sparseArray.put(3, "java_fg");
                sparseArray.put(4, "java_bg");
                sparseArray.put(7, "native_fg");
                sparseArray.put(8, "native_bg");
                sparseArray.put(27, "native_anr_fg");
                sparseArray.put(28, "native_anr_bg");
                sparseArray.put(9, "native_ok");
                sparseArray.put(10, "unexp_anr");
                sparseArray.put(29, "unexp_lowmem");
                sparseArray.put(30, "unexp_killed");
                sparseArray.put(31, "unexp_exit");
                sparseArray.put(32, "unexp_restart");
                sparseArray.put(11, "unexp_fg");
                sparseArray.put(12, "unexp_bg");
                sparseArray.put(40, "anr_fg");
                sparseArray.put(41, "anr_bg");
                sparseArray.put(42, "anr_cr_fg");
                sparseArray.put(43, "anr_cr_bg");
                sparseArray.put(13, "log_up_succ");
                sparseArray.put(14, "log_up_fail");
                sparseArray.put(15, "log_empty");
                sparseArray.put(200, "log_tmp");
                sparseArray.put(16, "log_abd_all");
                sparseArray.put(22, "log_abd_builtin");
                sparseArray.put(23, "log_abd_custom");
                sparseArray.put(17, "log_large");
                sparseArray.put(18, "log_up_all");
                sparseArray.put(19, "log_up_bytes");
                sparseArray.put(20, "log_up_crash");
                sparseArray.put(21, "log_up_custom");
                sparseArray.put(24, "log_zipped");
                sparseArray.put(201, "log_enced");
                sparseArray.put(25, "log_renamed");
                sparseArray.put(26, "log_safe_skip");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81409c(boolean z) {
        if (C23678g.m81431O() && !C23673b.m81169L()) {
            C23676e.m81349j();
            if (!C23672h.m81138e()) {
                C23672h.m81122a(z);
            }
            if (C23673b.m81163F()) {
                m81411d(z);
                m81401a(C23673b.m81202c(), z);
                C23672h.m81130b(z);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81388a() {
        File[] fileArrM81206d = C23673b.m81206d();
        if (fileArrM81206d == null) {
            return 0;
        }
        int i = 0;
        for (File file : fileArrM81206d) {
            if (m81401a(file.getAbsolutePath(), false)) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81399a(String str) {
        return m81400a(str, new RunnableC23669e(753, new Object[]{str}));
    }

    /* JADX INFO: renamed from: b */
    public static int m81402b() {
        File[] fileArrM81206d = C23673b.m81206d();
        if (fileArrM81206d == null) {
            return 0;
        }
        int i = 0;
        for (File file : fileArrM81206d) {
            if (m81399a(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: d */
    public static void m81411d(boolean z) {
        if (f74024e) {
            return;
        }
        synchronized (f74023d) {
            try {
                if (f74024e) {
                    return;
                }
                if (C23672h.m81125a(z, "crash detail")) {
                    return;
                }
                if (C23673b.m81223s()) {
                    m81394a(2, 1);
                    if (C23673b.m81222r()) {
                        m81394a(42, 1);
                    }
                } else {
                    if (C23673b.m81224t()) {
                        m81394a(101, 1);
                        if (C23673b.m81222r()) {
                            m81394a(43, 1);
                        }
                    }
                    m81394a(100, 1);
                    f74024e = true;
                }
                m81394a(1, 1);
                m81394a(100, 1);
                f74024e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81408c() {
        C23670f.m81069a(1, new RunnableC23669e(700), C3774b.f5560a);
    }

    /* JADX INFO: renamed from: b */
    public static void m81404b(int i) {
        if (i != 700) {
            return;
        }
        m81411d(false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81397a(int i, Object[] objArr) {
        switch (i) {
            case 751:
                if (f74020a || objArr != null) {
                    return m81405b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
                }
                throw new AssertionError();
            case 752:
                if (f74020a || objArr != null) {
                    return m81406b((String) objArr[0]);
                }
                throw new AssertionError();
            case 753:
                if (!f74020a && objArr == null) {
                    throw new AssertionError();
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (!f74020a && objArr == null) {
                    throw new AssertionError();
                }
                m81395a((String) objArr[0], (HashMap<String, Integer>) objArr[1], (String) objArr[2]);
                return true;
            case 755:
                if (f74020a || objArr != null) {
                    return m81412d((String) objArr[0]);
                }
                throw new AssertionError();
            case 756:
                if (!f74020a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                if (!file2.exists()) {
                    return false;
                }
                file2.delete();
                return true;
            default:
                return false;
        }
    }
}
