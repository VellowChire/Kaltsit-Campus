package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16609b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Typography;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.f */
/* JADX INFO: loaded from: classes5.dex */
public class C16594f {

    /* JADX INFO: renamed from: a */
    public static final char[] f61733a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b */
    public final String f61734b;

    /* JADX INFO: renamed from: c */
    public final String f61735c;

    /* JADX INFO: renamed from: d */
    public final String f61736d;

    /* JADX INFO: renamed from: e */
    public final String f61737e;

    /* JADX INFO: renamed from: f */
    public final int f61738f;

    /* JADX INFO: renamed from: g */
    public final List<String> f61739g;

    /* JADX INFO: renamed from: h */
    public final List<String> f61740h;

    /* JADX INFO: renamed from: i */
    public final String f61741i;

    /* JADX INFO: renamed from: j */
    public final String f61742j;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f61743a;

        /* JADX INFO: renamed from: d */
        public String f61746d;

        /* JADX INFO: renamed from: f */
        public final List<String> f61748f;

        /* JADX INFO: renamed from: g */
        public List<String> f61749g;

        /* JADX INFO: renamed from: h */
        public String f61750h;

        /* JADX INFO: renamed from: b */
        public String f61744b = "";

        /* JADX INFO: renamed from: c */
        public String f61745c = "";

        /* JADX INFO: renamed from: e */
        public int f61747e = -1;

        /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.f$a$a, reason: collision with other inner class name */
        public enum EnumC26197a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f61748f = arrayList;
            arrayList.add("");
        }

        /* JADX INFO: renamed from: a */
        public static String m72610a(byte[] bArr) {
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
                if (i6 > i4) {
                    i = i3;
                    i4 = i6;
                }
                i3 = i5 + 2;
            }
            C16609b c16609b = new C16609b();
            while (i2 < bArr.length) {
                if (i2 == i) {
                    c16609b.m72716b(58);
                    i2 += i4;
                    if (i2 == 16) {
                        c16609b.m72716b(58);
                    }
                } else {
                    if (i2 > 0) {
                        c16609b.m72716b(58);
                    }
                    c16609b.m72727d(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                    i2 += 2;
                }
            }
            return c16609b.mo72733h();
        }

        /* JADX INFO: renamed from: a */
        public static boolean m72611a(String str, int i, int i2, byte[] bArr, int i3) {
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

        /* JADX INFO: renamed from: b */
        public static int m72612b(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            boolean z = cCharAt < 'a' || cCharAt > 'z';
            boolean z2 = cCharAt < 'A' || cCharAt > 'Z';
            if (z && z2) {
                return -1;
            }
            for (int i3 = i + 1; i3 < i2; i3++) {
                char cCharAt2 = str.charAt(i3);
                if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == '.'))) {
                    if (cCharAt2 == ':') {
                        return i3;
                    }
                    return -1;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: c */
        public static int m72613c(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        /* JADX INFO: renamed from: d */
        public static int m72614d(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        /* JADX INFO: renamed from: e */
        public static String m72615e(String str, int i, int i2) {
            String strM72598b = C16594f.m72598b(str, i, i2, false);
            if (!strM72598b.contains(SymbolExpUtil.SYMBOL_COLON)) {
                return C16601m.m72686a(strM72598b);
            }
            InetAddress inetAddressM72616f = (strM72598b.startsWith("[") && strM72598b.endsWith("]")) ? m72616f(strM72598b, 1, strM72598b.length() - 1) : m72616f(strM72598b, 0, strM72598b.length());
            if (inetAddressM72616f == null) {
                return null;
            }
            byte[] address = inetAddressM72616f.getAddress();
            if (address.length == 16) {
                return m72610a(address);
            }
            throw new AssertionError();
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
        
            if (r4 == 16) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
        
            if (r5 != (-1)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x007e, code lost:
        
            r12 = r4 - r5;
            java.lang.System.arraycopy(r1, r5, r1, 16 - r12, r12);
            java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
        
            return java.net.InetAddress.getByAddress(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
        /* JADX INFO: renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static InetAddress m72616f(String str, int i, int i2) {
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
                                if (!str.regionMatches(i, ".", 0, 1) || !m72611a(str, i6, i2, bArr, i4 - 2)) {
                                    return null;
                                }
                                i4 += 2;
                            }
                        }
                        i6 = i;
                        int i82 = 0;
                        i = i6;
                        while (i < i2) {
                            int iM72595b = C16594f.m72595b(str.charAt(i));
                            if (iM72595b == -1) {
                                break;
                            }
                            i82 = (i82 << 4) + iM72595b;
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

        /* JADX INFO: renamed from: g */
        public static int m72617g(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(C16594f.m72597b(str, i, i2, "", false, false, false, true));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        /* JADX INFO: renamed from: a */
        public int m72618a() {
            int i = this.f61747e;
            return i != -1 ? i : C16594f.m72584a(this.f61743a);
        }

        /* JADX INFO: renamed from: a */
        public EnumC26197a m72619a(C16594f c16594f, String str) {
            int iM72685a;
            int i;
            int iM72683a = C16601m.m72683a(str, 0, str.length());
            int iM72690b = C16601m.m72690b(str, iM72683a, str.length());
            if (m72612b(str, iM72683a, iM72690b) != -1) {
                if (str.regionMatches(true, iM72683a, "https:", 0, 6)) {
                    this.f61743a = "https";
                    iM72683a += 6;
                } else {
                    if (!str.regionMatches(true, iM72683a, "http:", 0, 5)) {
                        return EnumC26197a.UNSUPPORTED_SCHEME;
                    }
                    this.f61743a = "http";
                    iM72683a += 5;
                }
            } else {
                if (c16594f == null) {
                    return EnumC26197a.MISSING_SCHEME;
                }
                this.f61743a = c16594f.f61734b;
            }
            int iM72613c = m72613c(str, iM72683a, iM72690b);
            char c = '?';
            char c2 = '#';
            if (iM72613c >= 2 || c16594f == null || !c16594f.f61734b.equals(this.f61743a)) {
                boolean z = false;
                boolean z2 = false;
                int i2 = iM72683a + iM72613c;
                while (true) {
                    iM72685a = C16601m.m72685a(str, i2, iM72690b, "@/\\?#");
                    byte bCharAt = iM72685a != iM72690b ? str.charAt(iM72685a) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c2 || bCharAt == 47 || bCharAt == 92 || bCharAt == c) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            i = iM72685a;
                            this.f61745c += "%40" + C16594f.m72597b(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                        } else {
                            int iM72684a = C16601m.m72684a(str, i2, iM72685a, ':');
                            i = iM72685a;
                            String strM72597b = C16594f.m72597b(str, i2, iM72684a, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            if (z2) {
                                strM72597b = this.f61744b + "%40" + strM72597b;
                            }
                            this.f61744b = strM72597b;
                            if (iM72684a != i) {
                                this.f61745c = C16594f.m72597b(str, iM72684a + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                                z = true;
                            }
                            z2 = true;
                        }
                        i2 = i + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int iM72614d = m72614d(str, i2, iM72685a);
                int i3 = iM72614d + 1;
                this.f61746d = m72615e(str, i2, iM72614d);
                if (i3 < iM72685a) {
                    int iM72617g = m72617g(str, i3, iM72685a);
                    this.f61747e = iM72617g;
                    if (iM72617g == -1) {
                        return EnumC26197a.INVALID_PORT;
                    }
                } else {
                    this.f61747e = C16594f.m72584a(this.f61743a);
                }
                if (this.f61746d == null) {
                    return EnumC26197a.INVALID_HOST;
                }
                iM72683a = iM72685a;
            } else {
                this.f61744b = c16594f.m72603a();
                this.f61745c = c16594f.m72605b();
                this.f61746d = c16594f.f61737e;
                this.f61747e = c16594f.f61738f;
                this.f61748f.clear();
                this.f61748f.addAll(c16594f.m72606c());
                if (iM72683a == iM72690b || str.charAt(iM72683a) == '#') {
                    m72620a(c16594f.m72607d());
                }
            }
            int iM72685a2 = C16601m.m72685a(str, iM72683a, iM72690b, "?#");
            m72622a(str, iM72683a, iM72685a2);
            if (iM72685a2 < iM72690b && str.charAt(iM72685a2) == '?') {
                int iM72684a2 = C16601m.m72684a(str, iM72685a2, iM72690b, '#');
                this.f61749g = C16594f.m72599b(C16594f.m72597b(str, iM72685a2 + 1, iM72684a2, " \"'<>#", true, false, true, true));
                iM72685a2 = iM72684a2;
            }
            if (iM72685a2 < iM72690b && str.charAt(iM72685a2) == '#') {
                this.f61750h = C16594f.m72597b(str, 1 + iM72685a2, iM72690b, "", true, false, false, false);
            }
            return EnumC26197a.SUCCESS;
        }

        /* JADX INFO: renamed from: a */
        public a m72620a(String str) {
            this.f61749g = str != null ? C16594f.m72599b(C16594f.m72588a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72621a(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (this.f61749g == null) {
                this.f61749g = new ArrayList();
            }
            this.f61749g.add(C16594f.m72588a(str, " \"'<>#&=", false, false, true, true));
            this.f61749g.add(str2 != null ? C16594f.m72588a(str2, " \"'<>#&=", false, false, true, true) : null);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final void m72622a(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f61748f.clear();
                this.f61748f.add("");
                i++;
            } else {
                List<String> list = this.f61748f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = C16601m.m72685a(str, i3, i2, "/\\");
                boolean z = i < i2;
                m72623a(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m72623a(String str, int i, int i2, boolean z, boolean z2) {
            String strM72597b = C16594f.m72597b(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true);
            if (m72625b(strM72597b)) {
                return;
            }
            if (m72627c(strM72597b)) {
                m72626c();
                return;
            }
            if (this.f61748f.get(r10.size() - 1).isEmpty()) {
                this.f61748f.set(r10.size() - 1, strM72597b);
            } else {
                this.f61748f.add(strM72597b);
            }
            if (z) {
                this.f61748f.add("");
            }
        }

        /* JADX INFO: renamed from: b */
        public C16594f m72624b() {
            if (this.f61743a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f61746d != null) {
                return new C16594f(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* JADX INFO: renamed from: b */
        public final boolean m72625b(String str) {
            return ".".equals(str) || "%2e".equalsIgnoreCase(str);
        }

        /* JADX INFO: renamed from: c */
        public final void m72626c() {
            if (!this.f61748f.remove(r0.size() - 1).isEmpty() || this.f61748f.isEmpty()) {
                this.f61748f.add("");
            } else {
                this.f61748f.set(r0.size() - 1, "");
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m72627c(String str) {
            return "..".equals(str) || "%2e.".equalsIgnoreCase(str) || ".%2e".equalsIgnoreCase(str) || "%2e%2e".equalsIgnoreCase(str);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f61743a);
            sb.append("://");
            if (!this.f61744b.isEmpty() || !this.f61745c.isEmpty()) {
                sb.append(this.f61744b);
                if (!this.f61745c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f61745c);
                }
                sb.append(DinamicTokenizer.TokenDLR);
            }
            if (this.f61746d.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f61746d);
                sb.append(']');
            } else {
                sb.append(this.f61746d);
            }
            int iM72618a = m72618a();
            if (iM72618a != C16594f.m72584a(this.f61743a)) {
                sb.append(':');
                sb.append(iM72618a);
            }
            C16594f.m72592a(sb, this.f61748f);
            if (this.f61749g != null) {
                sb.append('?');
                C16594f.m72600b(sb, this.f61749g);
            }
            if (this.f61750h != null) {
                sb.append('#');
                sb.append(this.f61750h);
            }
            return sb.toString();
        }
    }

    public C16594f(a aVar) {
        this.f61734b = aVar.f61743a;
        this.f61735c = m72589a(aVar.f61744b, false);
        this.f61736d = m72589a(aVar.f61745c, false);
        this.f61737e = aVar.f61746d;
        this.f61738f = aVar.m72618a();
        this.f61739g = m72604a(aVar.f61748f, false);
        List<String> list = aVar.f61749g;
        this.f61740h = list != null ? m72604a(list, true) : null;
        String str = aVar.f61750h;
        this.f61741i = str != null ? m72589a(str, false) : null;
        this.f61742j = aVar.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m72584a(String str) {
        if ("http".equals(str)) {
            return 80;
        }
        return "https".equals(str) ? 443 : -1;
    }

    /* JADX INFO: renamed from: a */
    public static String m72588a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m72597b(str, 0, str.length(), str2, z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: a */
    public static String m72589a(String str, boolean z) {
        return m72598b(str, 0, str.length(), z);
    }

    /* JADX INFO: renamed from: a */
    public static void m72590a(C16609b c16609b, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        C16609b c16609b2 = null;
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt == 43 && z3) {
                c16609b.mo72720b(z ? "+" : "%2B");
            } else if (m72593a(iCodePointAt, iCharCount, str, i2, str2, z, z2, z3, z4)) {
                if (c16609b2 == null) {
                    c16609b2 = new C16609b();
                }
                c16609b2.m72707a(iCodePointAt);
                while (!c16609b2.m72726c()) {
                    byte bM72731f = c16609b2.m72731f();
                    c16609b.m72716b(37);
                    char[] cArr = f61733a;
                    c16609b.m72716b((int) cArr[((bM72731f & 255) >> 4) & 15]);
                    c16609b.m72716b((int) cArr[bM72731f & 15]);
                }
            } else {
                c16609b.m72707a(iCodePointAt);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m72591a(C16609b c16609b, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iM72595b = m72595b(str.charAt(i + 1));
                int iM72595b2 = m72595b(str.charAt(i3));
                if (iM72595b != -1 && iM72595b2 != -1) {
                    c16609b.m72716b((iM72595b << 4) + iM72595b2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                c16609b.m72716b(32);
            } else {
                c16609b.m72707a(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72592a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(list.get(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72593a(int i, int i2, String str, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        if (i < 32 || i == 127) {
            return true;
        }
        if ((i >= 128 && z4) || str2.indexOf(i) != -1) {
            return true;
        }
        boolean z5 = !z || (z2 && !m72594a(str, i2, i3));
        if (i == 37 && z5) {
            return true;
        }
        return i == 43 && z3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72594a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && m72595b(str.charAt(i + 1)) != -1 && m72595b(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m72595b(char c) {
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

    /* JADX INFO: renamed from: b */
    public static String m72597b(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (m72593a(iCodePointAt, iCharCount, str, i2, str2, z, z2, z3, z4)) {
                C16609b c16609b = new C16609b();
                c16609b.m72710a(str, i, iCharCount);
                m72590a(c16609b, str, iCharCount, i2, str2, z, z2, z3, z4);
                return c16609b.mo72733h();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static String m72598b(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            boolean z2 = false;
            boolean z3 = cCharAt == '%';
            if (cCharAt == '+' && z) {
                z2 = true;
            }
            if (z3 || z2) {
                C16609b c16609b = new C16609b();
                c16609b.m72710a(str, i, i3);
                m72591a(c16609b, str, i3, i2, z);
                return c16609b.mo72733h();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m72599b(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                strSubstring = null;
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayList.add(strSubstring);
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m72600b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(C3734a.f5362h);
                sb.append(str2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C16594f m72602c(String str) {
        a aVar = new a();
        if (aVar.m72619a((C16594f) null, str) == a.EnumC26197a.SUCCESS) {
            return aVar.m72624b();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m72603a() {
        if (this.f61735c.isEmpty()) {
            return "";
        }
        int length = this.f61734b.length() + 3;
        String str = this.f61742j;
        return this.f61742j.substring(length, C16601m.m72685a(str, length, str.length(), ":@"));
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m72604a(List<String> list, boolean z) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(next != null ? m72589a(next, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public String m72605b() {
        if (this.f61736d.isEmpty()) {
            return "";
        }
        return this.f61742j.substring(this.f61742j.indexOf(58, this.f61734b.length() + 3) + 1, this.f61742j.indexOf(64));
    }

    /* JADX INFO: renamed from: c */
    public List<String> m72606c() {
        int iIndexOf = this.f61742j.indexOf(47, this.f61734b.length() + 3);
        String str = this.f61742j;
        int iM72685a = C16601m.m72685a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM72685a) {
            int i = iIndexOf + 1;
            int iM72684a = C16601m.m72684a(this.f61742j, i, iM72685a, DXTemplateNamePathUtil.DIR);
            arrayList.add(this.f61742j.substring(i, iM72684a));
            iIndexOf = iM72684a;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public String m72607d() {
        if (this.f61740h == null) {
            return null;
        }
        int iIndexOf = this.f61742j.indexOf(63);
        int i = iIndexOf + 1;
        String str = this.f61742j;
        return this.f61742j.substring(i, C16601m.m72684a(str, iIndexOf + 2, str.length(), '#'));
    }

    /* JADX INFO: renamed from: e */
    public String m72608e() {
        if (this.f61741i == null) {
            return null;
        }
        return this.f61742j.substring(this.f61742j.indexOf(35) + 1);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C16594f) && ((C16594f) obj).f61742j.equals(this.f61742j);
    }

    /* JADX INFO: renamed from: f */
    public a m72609f() {
        a aVar = new a();
        aVar.f61743a = this.f61734b;
        aVar.f61744b = m72603a();
        aVar.f61745c = m72605b();
        aVar.f61746d = this.f61737e;
        aVar.f61747e = this.f61738f != m72584a(this.f61734b) ? this.f61738f : -1;
        aVar.f61748f.clear();
        aVar.f61748f.addAll(m72606c());
        aVar.m72620a(m72607d());
        aVar.f61750h = m72608e();
        return aVar;
    }

    public int hashCode() {
        return this.f61742j.hashCode();
    }

    public String toString() {
        return this.f61742j;
    }
}
