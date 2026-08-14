package com.p1574uc.crashsdk.p1575a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23678g;
import com.p1574uc.crashsdk.JNIBridge;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.crashsdk.a.g */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23671g {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f73847a = true;

    /* JADX INFO: renamed from: b */
    private static Context f73848b = null;

    /* JADX INFO: renamed from: c */
    private static String f73849c = null;

    /* JADX INFO: renamed from: d */
    private static String f73850d = null;

    /* JADX INFO: renamed from: e */
    private static String f73851e = null;

    /* JADX INFO: renamed from: f */
    private static String f73852f = null;

    /* JADX INFO: renamed from: g */
    private static String f73853g = null;

    /* JADX INFO: renamed from: h */
    private static boolean f73854h = false;

    /* JADX INFO: renamed from: i */
    private static final Object f73855i = new Object();

    /* JADX INFO: renamed from: j */
    private static final char[] f73856j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static void m81081a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[524288];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            m81080a(fileInputStream2);
                            m81080a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        m81080a(fileInputStream);
                        m81080a(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81084a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m81084a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: b */
    public static void m81090b(File file) {
        m81085a(file, "");
    }

    /* JADX INFO: renamed from: c */
    public static String m81095c(File file) {
        FileInputStream fileInputStream;
        byte[] bArr;
        StringBuilder sb;
        String string = "";
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            bArr = new byte[256];
            sb = new StringBuilder();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                m81083a(th, false);
            } finally {
                m81080a(fileInputStream2);
            }
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i <= 0) {
                break;
            }
            sb.append(new String(bArr, 0, i));
            return string;
        }
        string = sb.toString();
        m81080a(fileInputStream);
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static String m81097d(File file) {
        return m81074a(file, 64, true);
    }

    /* JADX INFO: renamed from: a */
    public static String m81074a(File file, int i, boolean z) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i];
                int i2 = fileInputStream.read(bArr);
                if (i2 > 0) {
                    return new String(bArr, 0, i2);
                }
            } catch (Throwable th) {
                th = th;
                if (z) {
                    try {
                        m81083a(th, false);
                    } finally {
                        m81080a(fileInputStream);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m81100e(File file) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream = new FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                return bArr;
            } catch (Throwable th) {
                th = th;
                try {
                    m81083a(th, false);
                    return null;
                } finally {
                    m81080a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m81077a(File file, int i) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, 512);
                int i2 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i2++;
                        if (i > 0 && i2 >= i) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader = fileReader2;
                        try {
                            m81083a(th, false);
                            m81080a(fileReader);
                        } catch (Throwable th2) {
                            m81080a(fileReader);
                            m81080a(bufferedReader);
                            throw th2;
                        }
                    }
                }
                m81080a(fileReader2);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        m81080a(bufferedReader);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81086a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                m81080a(fileOutputStream2);
                return true;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    m81083a(th, false);
                    return false;
                } finally {
                    m81080a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81085a(File file, String str) {
        FileWriter fileWriter = null;
        try {
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                fileWriter2.write(str, 0, str.length());
                m81080a(fileWriter2);
                return true;
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter2;
                try {
                    m81083a(th, false);
                    return false;
                } finally {
                    m81080a(fileWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81080a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                m81083a(th, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r2
  0x0029: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0017, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m81075a(String str, String str2, boolean z) throws Throwable {
        String str3 = null;
        if (new File(str).exists()) {
            String strM81036a = C23666b.m81036a(str);
            if (!m81087a(strM81036a)) {
                if (z) {
                    strM81036a = strM81036a.trim();
                    if (strM81036a.toLowerCase().startsWith("http")) {
                        str3 = strM81036a;
                    }
                }
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81087a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81088a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81092b(String str) {
        return !m81087a(str);
    }

    /* JADX INFO: renamed from: c */
    public static long m81093c(String str) {
        if (m81087a(str)) {
            return 0L;
        }
        try {
            long j = Long.parseLong(str.trim());
            if (j < 0) {
                return 0L;
            }
            return j;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81082a(Throwable th) {
        m81083a(th, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m81091b(Throwable th) {
        m81083a(th, true);
    }

    /* JADX INFO: renamed from: a */
    private static void m81083a(Throwable th, boolean z) {
        if (!z) {
            try {
                if (!C23678g.m81429M()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    public static void m81079a(Context context) {
        if (f73848b != null) {
            C23665a.m81032b("mContext is existed");
        }
        f73848b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f73849c = applicationInfo.dataDir;
        f73850d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f73851e = (String) obj;
        } catch (Throwable th) {
            m81083a(th, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m81073a() {
        return f73848b;
    }

    /* JADX INFO: renamed from: b */
    public static String m81089b() {
        return f73849c;
    }

    /* JADX INFO: renamed from: c */
    public static String m81094c() {
        return f73850d;
    }

    /* JADX INFO: renamed from: d */
    public static String m81096d() {
        String str = f73851e;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81099e() {
        if (m81102g()) {
            return true;
        }
        return m81101f();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81101f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m81102g() {
        int iIndexOf;
        String strM81104i = m81104i();
        if (!m81087a(strM81104i) && (iIndexOf = strM81104i.indexOf(" root ")) > 0) {
            String strSubstring = strM81104i.substring(0, iIndexOf);
            if (strSubstring.contains("x") || strSubstring.contains("s")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static String m81103h() {
        m81107l();
        if (m81087a(f73852f)) {
            return "";
        }
        return f73852f;
    }

    /* JADX INFO: renamed from: i */
    public static String m81104i() {
        m81107l();
        if (m81087a(f73853g)) {
            return "";
        }
        return f73853g;
    }

    /* JADX INFO: renamed from: j */
    public static void m81105j() {
        C23670f.m81069a(0, new RunnableC23669e(800), 15000L);
    }

    /* JADX INFO: renamed from: a */
    public static void m81078a(int i) {
        if (i == 800) {
            m81107l();
        } else if (!f73847a) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m81107l() {
        String strTrim;
        int iIndexOf;
        int iIndexOf2;
        if (f73854h) {
            return;
        }
        synchronized (f73855i) {
            try {
                if (f73854h) {
                    return;
                }
                String strM81076a = m81076a(new String[]{"sh", "-c", "type su"});
                if (!m81087a(strM81076a) && (iIndexOf = (strTrim = strM81076a.trim()).indexOf(32)) > 0 && strTrim.contains("/su") && (iIndexOf2 = strTrim.indexOf(47, iIndexOf + 1)) > 0) {
                    String strSubstring = strTrim.substring(iIndexOf2);
                    f73852f = strSubstring;
                    String strM81076a2 = m81076a(new String[]{"ls", "-l", strSubstring});
                    if (!m81087a(strM81076a2)) {
                        f73853g = strM81076a2.trim();
                    }
                }
                f73854h = true;
                m81106k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m81106k() {
        if (C23673b.f73915d && f73854h) {
            JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, f73852f);
            JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, f73853g);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81076a(String[] strArr) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream());
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 512);
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            return sb.toString().trim();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        m81083a(th, false);
                        return null;
                    } finally {
                        m81080a(bufferedReader);
                        m81080a(inputStreamReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            inputStreamReader = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m81098d(String str) {
        try {
            byte[] bytes = str.getBytes(SymbolExpUtil.CHARSET_UTF8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                char[] cArr = f73856j;
                char c = cArr[(b & 240) >> 4];
                char c2 = cArr[b & 15];
                sb.append(c);
                sb.append(c2);
            }
            return sb.toString();
        } catch (Exception e) {
            C23665a.m81031a("crashsdk", "getMD5: ", e);
            return null;
        }
    }
}
