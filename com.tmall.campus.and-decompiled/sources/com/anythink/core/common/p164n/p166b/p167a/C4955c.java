package com.anythink.core.common.p164n.p166b.p167a;

import com.anythink.core.common.p164n.p166b.AbstractC5003ae;
import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.C5032x;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4971c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5049o;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AccessControlException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4955c {

    /* JADX INFO: renamed from: a */
    public static final byte[] f15665a;

    /* JADX INFO: renamed from: d */
    public static final AbstractC5005ag f15668d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC5003ae f15669e;

    /* JADX INFO: renamed from: k */
    private static final Method f15675k;

    /* JADX INFO: renamed from: l */
    private static final Pattern f15676l;

    /* JADX INFO: renamed from: b */
    public static final String[] f15666b = new String[0];

    /* JADX INFO: renamed from: c */
    public static final C5029u f15667c = C5029u.m12809a(new String[0]);

    /* JADX INFO: renamed from: h */
    private static final C5049o f15672h = C5049o.m13245a(C5040f.m13165c("efbbbf"), C5040f.m13165c("feff"), C5040f.m13165c("fffe"), C5040f.m13165c("0000ffff"), C5040f.m13165c("ffff0000"));

    /* JADX INFO: renamed from: i */
    private static final Charset f15673i = Charset.forName("UTF-32BE");

    /* JADX INFO: renamed from: j */
    private static final Charset f15674j = Charset.forName("UTF-32LE");

    /* JADX INFO: renamed from: f */
    public static final TimeZone f15670f = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: g */
    public static final Comparator<String> f15671g = new Comparator<String>() { // from class: com.anythink.core.common.n.b.a.c.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(String str, String str2) {
            return str.compareTo(str2);
        }

        /* JADX INFO: renamed from: a */
        private static int m12103a(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    /* JADX INFO: renamed from: a */
    public static int m12065a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    static {
        byte[] bArr = new byte[0];
        f15665a = bArr;
        Method declaredMethod = null;
        f15668d = AbstractC5005ag.m12600a((C5032x) null, bArr);
        f15669e = AbstractC5003ae.m12549a((C5032x) null, bArr);
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        f15675k = declaredMethod;
        f15676l = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    /* JADX INFO: renamed from: a */
    public static void m12085a(Throwable th, Throwable th2) {
        Method method = f15675k;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    private C4955c() {
    }

    /* JADX INFO: renamed from: a */
    public static void m12083a(long j, long j2) {
        if (j2 < 0 || 0 > j || j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12084a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12087a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m12091a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m12086a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12090a(InterfaceC5057w interfaceC5057w, TimeUnit timeUnit) {
        try {
            return m12089a(interfaceC5057w, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12089a(InterfaceC5057w interfaceC5057w, int i, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jMo13212c_ = interfaceC5057w.mo11902a().mo13211b_() ? interfaceC5057w.mo11902a().mo13212c_() - jNanoTime : Long.MAX_VALUE;
        interfaceC5057w.mo11902a().mo13209a(Math.min(jMo13212c_, timeUnit.toNanos(i)) + jNanoTime);
        try {
            C5037c c5037c = new C5037c();
            while (interfaceC5057w.mo11903a_(c5037c, 8192L) != -1) {
                c5037c.m13146z();
            }
            if (jMo13212c_ == LongCompanionObject.MAX_VALUE) {
                interfaceC5057w.mo11902a().mo13215f();
                return true;
            }
            interfaceC5057w.mo11902a().mo13209a(jNanoTime + jMo13212c_);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo13212c_ == LongCompanionObject.MAX_VALUE) {
                interfaceC5057w.mo11902a().mo13215f();
                return false;
            }
            interfaceC5057w.mo11902a().mo13209a(jNanoTime + jMo13212c_);
            return false;
        } catch (Throwable th) {
            if (jMo13212c_ == LongCompanionObject.MAX_VALUE) {
                interfaceC5057w.mo11902a().mo13215f();
            } else {
                interfaceC5057w.mo11902a().mo13209a(jNanoTime + jMo13212c_);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> List<T> m12078a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> Map<K, V> m12080a(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    @SafeVarargs
    /* JADX INFO: renamed from: a */
    public static <T> List<T> m12079a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* JADX INFO: renamed from: a */
    public static ThreadFactory m12081a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.anythink.core.common.n.b.a.c.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static String[] m12093a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12098b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m12071a(C5030v c5030v, boolean z) {
        String strM12877f;
        if (c5030v.m12877f().contains(SymbolExpUtil.SYMBOL_COLON)) {
            strM12877f = "[" + c5030v.m12877f() + "]";
        } else {
            strM12877f = c5030v.m12877f();
        }
        if (!z && c5030v.m12878g() == C5030v.m12838a(c5030v.m12872b())) {
            return strM12877f;
        }
        return strM12877f + SymbolExpUtil.SYMBOL_COLON + c5030v.m12878g();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12091a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m12070a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m12094a(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static int m12066a(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: b */
    public static int m12096b(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3 + 1;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: c */
    public static String m12099c(String str, int i, int i2) {
        int iM12066a = m12066a(str, i, i2);
        return str.substring(iM12066a, m12096b(str, iM12066a, i2));
    }

    /* JADX INFO: renamed from: a */
    public static int m12068a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static int m12067a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static String m12072a(String str) {
        InetAddress inetAddressM12101d;
        if (str.contains(SymbolExpUtil.SYMBOL_COLON)) {
            int i = 0;
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressM12101d = m12101d(str, 1, str.length() - 1);
            } else {
                inetAddressM12101d = m12101d(str, 0, str.length());
            }
            if (inetAddressM12101d == null) {
                return null;
            }
            byte[] address = inetAddressM12101d.getAddress();
            if (address.length != 16) {
                if (address.length == 4) {
                    return inetAddressM12101d.getHostAddress();
                }
                throw new AssertionError("Invalid IPv6 address: '" + str + DXBindingXConstant.SINGLE_QUOTE);
            }
            int i2 = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < address.length) {
                int i5 = i3;
                while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                    i5 += 2;
                }
                int i6 = i5 - i3;
                if (i6 > i4 && i6 >= 4) {
                    i2 = i3;
                    i4 = i6;
                }
                i3 = i5 + 2;
            }
            C5037c c5037c = new C5037c();
            while (i < address.length) {
                if (i == i2) {
                    c5037c.mo13125l(58);
                    i += i4;
                    if (i == 16) {
                        c5037c.mo13125l(58);
                    }
                } else {
                    if (i > 0) {
                        c5037c.mo13125l(58);
                    }
                    c5037c.mo13131n(((address[i] & 255) << 8) | (address[i + 1] & 255));
                    i += 2;
                }
            }
            return c5037c.mo13141u();
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (m12102d(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m12102d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m12095b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12100c(String str) {
        return f15676l.matcher(str).matches();
    }

    /* JADX INFO: renamed from: a */
    public static String m12074a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Charset m12076a(InterfaceC5039e interfaceC5039e, Charset charset) {
        int iMo13056a = interfaceC5039e.mo13056a(f15672h);
        if (iMo13056a == -1) {
            return charset;
        }
        if (iMo13056a == 0) {
            return StandardCharsets.UTF_8;
        }
        if (iMo13056a == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (iMo13056a == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (iMo13056a == 3) {
            return f15673i;
        }
        if (iMo13056a == 4) {
            return f15674j;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: a */
    public static int m12069a(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(str + " < 0");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str + " too large.");
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str + " too small.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ce, code lost:
    
        if (r7 == r0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d0, code lost:
    
        if (r8 != (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d2, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d3, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e5, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00eb, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087 A[LOOP:2: B:25:0x004e->B:49:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0096 A[EDGE_INSN: B:89:0x0096->B:52:0x0096 BREAK  A[LOOP:2: B:25:0x004e->B:49:0x0087], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InetAddress m12101d(String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 16;
        byte[] bArr = new byte[16];
        int i7 = 0;
        int i8 = i;
        int i9 = 0;
        int i10 = -1;
        int i11 = -1;
        while (true) {
            if (i8 >= i2) {
                i3 = i6;
                break;
            }
            if (i9 != i6) {
                int i12 = i8 + 2;
                if (i12 <= i2 && str.regionMatches(i8, "::", i7, 2)) {
                    if (i10 == -1) {
                        i9 += 2;
                        if (i12 != i2) {
                            i10 = i9;
                            i11 = i12;
                            i8 = i11;
                            int i13 = 0;
                            while (i8 < i2) {
                            }
                            i5 = i8 - i11;
                            if (i5 == 0) {
                                break;
                            }
                            break;
                            break;
                        }
                        i3 = i6;
                        i10 = i9;
                        break;
                    }
                    return null;
                }
                if (i9 != 0) {
                    if (!str.regionMatches(i8, SymbolExpUtil.SYMBOL_COLON, i7, 1)) {
                        if (!str.regionMatches(i8, ".", i7, 1)) {
                            return null;
                        }
                        int i14 = i9 - 2;
                        int i15 = i14;
                        loop2: while (true) {
                            if (i11 < i2) {
                                if (i15 == i6) {
                                    break;
                                }
                                if (i15 == i14) {
                                    int i16 = i7;
                                    i4 = i11;
                                    while (i4 < i2) {
                                        char cCharAt = str.charAt(i4);
                                        if (cCharAt >= '0' && cCharAt <= '9') {
                                            if ((i16 == 0 && i11 != i4) || (i16 = ((i16 * 10) + cCharAt) - 48) > 255) {
                                                break loop2;
                                            }
                                            i4++;
                                        } else {
                                            break;
                                        }
                                    }
                                    if (i4 - i11 != 0) {
                                        break;
                                    }
                                    bArr[i15] = (byte) i16;
                                    i15++;
                                    i11 = i4;
                                    i6 = 16;
                                    i7 = 0;
                                } else {
                                    if (str.charAt(i11) != '.') {
                                        break;
                                    }
                                    i11++;
                                    int i162 = i7;
                                    i4 = i11;
                                    while (i4 < i2) {
                                    }
                                    if (i4 - i11 != 0) {
                                    }
                                }
                            } else if (i15 == i9 + 2) {
                                i9 += 2;
                                i3 = 16;
                            }
                        }
                        return null;
                    }
                    i8++;
                }
                i11 = i8;
                i8 = i11;
                int i132 = 0;
                while (i8 < i2) {
                    int iM12065a = m12065a(str.charAt(i8));
                    if (iM12065a == -1) {
                        break;
                    }
                    i132 = (i132 << 4) + iM12065a;
                    i8++;
                }
                i5 = i8 - i11;
                if (i5 == 0 || i5 > 4) {
                    break;
                }
                int i17 = i9 + 1;
                bArr[i9] = (byte) ((i132 >>> 8) & 255);
                i9 += 2;
                bArr[i17] = (byte) (i132 & 255);
                i6 = 16;
                i7 = 0;
            } else {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12092a(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == 16) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* JADX INFO: renamed from: a */
    private static String m12075a(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        C5037c c5037c = new C5037c();
        while (i2 < bArr.length) {
            if (i2 == i) {
                c5037c.mo13125l(58);
                i2 += i4;
                if (i2 == 16) {
                    c5037c.mo13125l(58);
                }
            } else {
                if (i2 > 0) {
                    c5037c.mo13125l(58);
                }
                c5037c.mo13131n(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return c5037c.mo13141u();
    }

    /* JADX INFO: renamed from: a */
    public static X509TrustManager m12082a() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5029u m12097b(List<C4971c> list) {
        C5029u.a aVar = new C5029u.a();
        for (C4971c c4971c : list) {
            AbstractC4937a.f15492a.mo11894a(aVar, c4971c.f15766l.mo13181a(), c4971c.f15767m.mo13181a());
        }
        return aVar.m12832a();
    }

    /* JADX INFO: renamed from: a */
    public static List<C4971c> m12077a(C5029u c5029u) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c5029u.m12818a(); i++) {
            arrayList.add(new C4971c(c5029u.m12819a(i), c5029u.m12822b(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static String m12073a(String str, String str2) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (AccessControlException unused) {
        }
        return property != null ? property : str2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12088a(C5030v c5030v, C5030v c5030v2) {
        return c5030v.m12877f().equals(c5030v2.m12877f()) && c5030v.m12878g() == c5030v2.m12878g() && c5030v.m12872b().equals(c5030v2.m12872b());
    }
}
