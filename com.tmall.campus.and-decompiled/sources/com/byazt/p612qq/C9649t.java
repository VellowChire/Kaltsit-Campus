package com.byazt.p612qq;

import com.byazt.p403ha.C8099t;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.AbstractC8259td;
import com.byazt.p430ib.C8253ot;
import com.byazt.p430ib.C8260tn;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.qq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 730, 15})
public final class C9649t {

    /* JADX INFO: renamed from: dt */
    public static final AbstractC8259td f43290dt;

    /* JADX INFO: renamed from: t */
    public static final AbstractC8243gn f43301t;

    /* JADX INFO: renamed from: vf */
    public static final byte[] f43302vf;

    /* JADX INFO: renamed from: a */
    public static final String[] f43288a = new String[0];

    /* JADX INFO: renamed from: g */
    public static final C8749w f43292g = C8749w.m40644a("efbbbf");

    /* JADX INFO: renamed from: fo */
    public static final C8749w f43291fo = C8749w.m40644a("feff");

    /* JADX INFO: renamed from: z */
    public static final C8749w f43305z = C8749w.m40644a("fffe");

    /* JADX INFO: renamed from: l */
    public static final C8749w f43297l = C8749w.m40644a("0000ffff");

    /* JADX INFO: renamed from: ju */
    public static final C8749w f43296ju = C8749w.m40644a("ffff0000");

    /* JADX INFO: renamed from: i */
    public static final Charset f43294i = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: w */
    public static final Charset f43303w = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: h */
    public static final Charset f43293h = Charset.forName("UTF-16BE");

    /* JADX INFO: renamed from: lg */
    public static final Charset f43298lg = Charset.forName("UTF-16LE");

    /* JADX INFO: renamed from: qa */
    public static final Charset f43300qa = Charset.forName("UTF-32BE");

    /* JADX INFO: renamed from: cz */
    public static final Charset f43289cz = Charset.forName("UTF-32LE");

    /* JADX INFO: renamed from: mj */
    public static final TimeZone f43299mj = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: y */
    public static final Comparator<String> f43304y = new Comparator<String>() { // from class: com.byazt.qq.t.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    /* JADX INFO: renamed from: jq */
    public static final Pattern f43295jq = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: vf */
    public static int m46142vf(char c) {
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
        f43302vf = bArr;
        f43301t = AbstractC8243gn.m37428vf(null, bArr);
        f43290dt = AbstractC8259td.m37590vf((C8253ot) null, bArr);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46156vf(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46161vf(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46157vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46158vf(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m46160vf(e)) {
                    throw e;
                }
            } catch (RuntimeException unused) {
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46159vf(InterfaceC8747tn interfaceC8747tn, int i, TimeUnit timeUnit) {
        try {
            return m46136a(interfaceC8747tn, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m46136a(InterfaceC8747tn interfaceC8747tn, int i, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jMo40512o_ = interfaceC8747tn.mo35051vf().mo40513t() ? interfaceC8747tn.mo35051vf().mo40512o_() - jNanoTime : Long.MAX_VALUE;
        interfaceC8747tn.mo35051vf().mo40514vf(Math.min(jMo40512o_, timeUnit.toNanos(i)) + jNanoTime);
        try {
            C8746t c8746t = new C8746t();
            while (interfaceC8747tn.mo35050vf(c8746t, 8192L) != -1) {
                c8746t.m40616jq();
            }
            if (jMo40512o_ == LongCompanionObject.MAX_VALUE) {
                interfaceC8747tn.mo35051vf().mo40516w();
                return true;
            }
            interfaceC8747tn.mo35051vf().mo40514vf(jNanoTime + jMo40512o_);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo40512o_ == LongCompanionObject.MAX_VALUE) {
                interfaceC8747tn.mo35051vf().mo40516w();
                return false;
            }
            interfaceC8747tn.mo35051vf().mo40514vf(jNanoTime + jMo40512o_);
            return false;
        } catch (Throwable th) {
            if (jMo40512o_ == LongCompanionObject.MAX_VALUE) {
                interfaceC8747tn.mo35051vf().mo40516w();
            } else {
                interfaceC8747tn.mo35051vf().mo40514vf(jNanoTime + jMo40512o_);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> List<T> m46153vf(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: vf */
    public static <T> List<T> m46154vf(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* JADX INFO: renamed from: vf */
    public static ThreadFactory m46155vf(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.byazt.qq.t.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                C8099t c8099t = new C8099t(runnable, "csj_" + str);
                c8099t.setDaemon(z);
                c8099t.setPriority(10);
                return c8099t;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m46163vf(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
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

    /* JADX INFO: renamed from: a */
    public static boolean m46137a(Comparator<String> comparator, String[] strArr, String[] strArr2) {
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

    /* JADX INFO: renamed from: vf */
    public static String m46148vf(C8260tn c8260tn, boolean z) {
        String strM37615mj;
        if (c8260tn.m37615mj().contains(SymbolExpUtil.SYMBOL_COLON)) {
            strM37615mj = "[" + c8260tn.m37615mj() + "]";
        } else {
            strM37615mj = c8260tn.m37615mj();
        }
        if (!z && c8260tn.m37620y() == C8260tn.m37595vf(c8260tn.m37617t())) {
            return strM37615mj;
        }
        return strM37615mj + SymbolExpUtil.SYMBOL_COLON + c8260tn.m37620y();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46160vf(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46146vf(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m46164vf(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46143vf(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static int m46135a(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3 + 1;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: t */
    public static String m46140t(String str, int i, int i2) {
        int iM46143vf = m46143vf(str, i, i2);
        return str.substring(iM46143vf, m46135a(str, iM46143vf, i2));
    }

    /* JADX INFO: renamed from: vf */
    public static int m46145vf(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46144vf(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m46149vf(String str) {
        InetAddress inetAddressM46138dt;
        if (str.contains(SymbolExpUtil.SYMBOL_COLON)) {
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressM46138dt = m46138dt(str, 1, str.length() - 1);
            } else {
                inetAddressM46138dt = m46138dt(str, 0, str.length());
            }
            if (inetAddressM46138dt == null) {
                return null;
            }
            byte[] address = inetAddressM46138dt.getAddress();
            if (address.length == 16) {
                return m46151vf(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + DXBindingXConstant.SINGLE_QUOTE);
        }
        try {
            if (!str.contains("toutiao") && !str.contains("bytedance")) {
                str = IDN.toASCII(str);
            }
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (m46139dt(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m46139dt(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m46134a(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m46141t(String str) {
        return f43295jq.matcher(str).matches();
    }

    /* JADX INFO: renamed from: vf */
    public static String m46150vf(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: vf */
    public static Charset m46152vf(InterfaceC8738i interfaceC8738i, Charset charset) throws IOException {
        if (interfaceC8738i.mo40566vf(0L, f43292g)) {
            interfaceC8738i.mo40570y(r0.mo40522mj());
            return f43294i;
        }
        if (interfaceC8738i.mo40566vf(0L, f43291fo)) {
            interfaceC8738i.mo40570y(r0.mo40522mj());
            return f43293h;
        }
        if (interfaceC8738i.mo40566vf(0L, f43305z)) {
            interfaceC8738i.mo40570y(r0.mo40522mj());
            return f43298lg;
        }
        if (interfaceC8738i.mo40566vf(0L, f43297l)) {
            interfaceC8738i.mo40570y(r0.mo40522mj());
            return f43300qa;
        }
        if (!interfaceC8738i.mo40566vf(0L, f43296ju)) {
            return charset;
        }
        interfaceC8738i.mo40570y(r0.mo40522mj());
        return f43289cz;
    }

    /* JADX INFO: renamed from: vf */
    public static AssertionError m46147vf(String str, Exception exc) {
        return (AssertionError) new AssertionError(str).initCause(exc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0078, code lost:
    
        if (r4 == 16) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r5 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        r12 = r4 - r5;
        java.lang.System.arraycopy(r1, r5, r1, 16 - r12, r12);
        java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        return java.net.InetAddress.getByAddress(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InetAddress m46138dt(String str, int i, int i2) {
        int i3;
        byte[] bArr = new byte[16];
        int i4 = 0;
        int i5 = -1;
        int i6 = -1;
        while (true) {
            if (i < i2) {
                if (i4 != 16) {
                    int i7 = i + 2;
                    if (i7 <= i2 && str.regionMatches(i, "::", 0, 2)) {
                        if (i5 == -1) {
                            i4 += 2;
                            i5 = i4;
                            if (i7 != i2) {
                                i6 = i7;
                                int i8 = 0;
                                i = i6;
                                while (i < i2) {
                                }
                                i3 = i - i6;
                                if (i3 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            break;
                        }
                        return null;
                    }
                    if (i4 != 0) {
                        if (str.regionMatches(i, SymbolExpUtil.SYMBOL_COLON, 0, 1)) {
                            i++;
                        } else {
                            if (!str.regionMatches(i, ".", 0, 1) || !m46162vf(str, i6, i2, bArr, i4 - 2)) {
                                return null;
                            }
                            i4 += 2;
                        }
                    }
                    i6 = i;
                    int i82 = 0;
                    i = i6;
                    while (i < i2) {
                        int iM46142vf = m46142vf(str.charAt(i));
                        if (iM46142vf == -1) {
                            break;
                        }
                        i82 = (i82 << 4) + iM46142vf;
                        i++;
                    }
                    i3 = i - i6;
                    if (i3 == 0 || i3 > 4) {
                        break;
                    }
                    int i9 = i4 + 1;
                    bArr[i4] = (byte) ((i82 >>> 8) & 255);
                    i4 += 2;
                    bArr[i9] = (byte) (i82 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m46162vf(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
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

    /* JADX INFO: renamed from: vf */
    private static String m46151vf(byte[] bArr) {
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
        C8746t c8746t = new C8746t();
        while (i2 < bArr.length) {
            if (i2 == i) {
                c8746t.mo40534g(58);
                i2 += i4;
                if (i2 == 16) {
                    c8746t.mo40534g(58);
                }
            } else {
                if (i2 > 0) {
                    c8746t.mo40534g(58);
                }
                c8746t.mo40542z(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return c8746t.m40617lg();
    }
}
