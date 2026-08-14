package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mtopsdk.common.util.HttpHeaderConstant;
import p007cj.mobile.adsdk.lib.constants.AdConstant;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.d */
/* JADX INFO: loaded from: classes2.dex */
final class C4972d {

    /* JADX INFO: renamed from: a */
    static final C4971c[] f15769a;

    /* JADX INFO: renamed from: b */
    static final Map<C5040f, Integer> f15770b;

    /* JADX INFO: renamed from: c */
    private static final int f15771c = 15;

    /* JADX INFO: renamed from: d */
    private static final int f15772d = 31;

    /* JADX INFO: renamed from: e */
    private static final int f15773e = 63;

    /* JADX INFO: renamed from: f */
    private static final int f15774f = 127;

    static {
        C4971c c4971c = new C4971c(C4971c.f15765k, "");
        C5040f c5040f = C4971c.f15762h;
        C4971c c4971c2 = new C4971c(c5040f, "GET");
        C4971c c4971c3 = new C4971c(c5040f, "POST");
        C5040f c5040f2 = C4971c.f15763i;
        C4971c c4971c4 = new C4971c(c5040f2, "/");
        C4971c c4971c5 = new C4971c(c5040f2, "/index.html");
        C5040f c5040f3 = C4971c.f15764j;
        C4971c c4971c6 = new C4971c(c5040f3, "http");
        C4971c c4971c7 = new C4971c(c5040f3, "https");
        C5040f c5040f4 = C4971c.f15761g;
        C4971c[] c4971cArr = {c4971c, c4971c2, c4971c3, c4971c4, c4971c5, c4971c6, c4971c7, new C4971c(c5040f4, BasicPushStatus.SUCCESS_CODE), new C4971c(c5040f4, "204"), new C4971c(c5040f4, "206"), new C4971c(c5040f4, AdConstant.NATIVE_TYPE.LEFT_IMAGE), new C4971c(c5040f4, "400"), new C4971c(c5040f4, C5761cm.f21435b), new C4971c(c5040f4, "500"), new C4971c("accept-charset", ""), new C4971c("accept-encoding", "gzip, deflate"), new C4971c("accept-language", ""), new C4971c("accept-ranges", ""), new C4971c("accept", ""), new C4971c("access-control-allow-origin", ""), new C4971c("age", ""), new C4971c("allow", ""), new C4971c("authorization", ""), new C4971c(HttpHeaderConstant.CACHE_CONTROL, ""), new C4971c("content-disposition", ""), new C4971c(HttpHeaderConstant.CONTENT_ENCODING, ""), new C4971c("content-language", ""), new C4971c(HttpHeaderConstant.CONTENT_LENGTH, ""), new C4971c("content-location", ""), new C4971c("content-range", ""), new C4971c("content-type", ""), new C4971c("cookie", ""), new C4971c(MUSConstants.DATE, ""), new C4971c(HttpHeaderConstant.ETAG, ""), new C4971c("expect", ""), new C4971c("expires", ""), new C4971c("from", ""), new C4971c("host", ""), new C4971c("if-match", ""), new C4971c(HttpHeaderConstant.IF_MODIFIED_SINCE, ""), new C4971c(HttpHeaderConstant.IF_NONE_MATCH, ""), new C4971c("if-range", ""), new C4971c("if-unmodified-since", ""), new C4971c(HttpHeaderConstant.LAST_MODIFIED, ""), new C4971c("link", ""), new C4971c("location", ""), new C4971c("max-forwards", ""), new C4971c("proxy-authenticate", ""), new C4971c("proxy-authorization", ""), new C4971c("range", ""), new C4971c("referer", ""), new C4971c("refresh", ""), new C4971c("retry-after", ""), new C4971c("server", ""), new C4971c("set-cookie", ""), new C4971c("strict-transport-security", ""), new C4971c("transfer-encoding", ""), new C4971c("user-agent", ""), new C4971c("vary", ""), new C4971c("via", ""), new C4971c("www-authenticate", "")};
        f15769a = c4971cArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c4971cArr.length);
        int i = 0;
        while (true) {
            C4971c[] c4971cArr2 = f15769a;
            if (i >= c4971cArr2.length) {
                f15770b = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(c4971cArr2[i].f15766l)) {
                    linkedHashMap.put(c4971cArr2[i].f15766l, Integer.valueOf(i));
                }
                i++;
            }
        }
    }

    private C4972d() {
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        C4971c[] f15775a;

        /* JADX INFO: renamed from: b */
        int f15776b;

        /* JADX INFO: renamed from: c */
        int f15777c;

        /* JADX INFO: renamed from: d */
        int f15778d;

        /* JADX INFO: renamed from: e */
        private final List<C4971c> f15779e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC5039e f15780f;

        /* JADX INFO: renamed from: g */
        private final int f15781g;

        /* JADX INFO: renamed from: h */
        private int f15782h;

        public a(InterfaceC5057w interfaceC5057w, byte b) {
            this(interfaceC5057w);
        }

        private a(InterfaceC5057w interfaceC5057w) {
            this.f15779e = new ArrayList();
            this.f15775a = new C4971c[8];
            this.f15776b = r0.length - 1;
            this.f15777c = 0;
            this.f15778d = 0;
            this.f15781g = 4096;
            this.f15782h = 4096;
            this.f15780f = C5048n.m13228a(interfaceC5057w);
        }

        /* JADX INFO: renamed from: c */
        private int m12204c() {
            return this.f15782h;
        }

        /* JADX INFO: renamed from: d */
        private void m12206d() {
            int i = this.f15782h;
            int i2 = this.f15778d;
            if (i < i2) {
                if (i == 0) {
                    m12208e();
                } else {
                    m12200a(i2 - i);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m12208e() {
            Arrays.fill(this.f15775a, (Object) null);
            this.f15776b = this.f15775a.length - 1;
            this.f15777c = 0;
            this.f15778d = 0;
        }

        /* JADX INFO: renamed from: a */
        private int m12200a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f15775a.length;
                while (true) {
                    length--;
                    i2 = this.f15776b;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.f15775a[length].f15768n;
                    i -= i4;
                    this.f15778d -= i4;
                    this.f15777c--;
                    i3++;
                }
                C4971c[] c4971cArr = this.f15775a;
                System.arraycopy(c4971cArr, i2 + 1, c4971cArr, i2 + 1 + i3, this.f15777c);
                this.f15776b += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: a */
        public final void m12216a() throws IOException {
            while (!this.f15780f.mo13111g()) {
                byte bMo13121k = this.f15780f.mo13121k();
                int i = bMo13121k & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((bMo13121k & 128) == 128) {
                    int iM12201a = m12201a(i, 127);
                    int i2 = iM12201a - 1;
                    if (m12213g(i2)) {
                        this.f15779e.add(C4972d.f15769a[i2]);
                    } else {
                        int iM12205c = m12205c(i2 - C4972d.f15769a.length);
                        if (iM12205c >= 0) {
                            C4971c[] c4971cArr = this.f15775a;
                            if (iM12205c < c4971cArr.length) {
                                this.f15779e.add(c4971cArr[iM12205c]);
                            }
                        }
                        throw new IOException("Header index too large " + iM12201a);
                    }
                } else if (i == 64) {
                    m12202a(new C4971c(C4972d.m12198a(m12215i()), m12215i()));
                } else if ((bMo13121k & InterfaceC5106c.f17081b) == 64) {
                    m12202a(new C4971c(m12210f(m12201a(i, 63) - 1), m12215i()));
                } else if ((bMo13121k & 32) == 32) {
                    int iM12201a2 = m12201a(i, 31);
                    this.f15782h = iM12201a2;
                    if (iM12201a2 < 0 || iM12201a2 > this.f15781g) {
                        throw new IOException("Invalid dynamic table size update " + this.f15782h);
                    }
                    m12206d();
                } else if (i == 16 || i == 0) {
                    this.f15779e.add(new C4971c(C4972d.m12198a(m12215i()), m12215i()));
                } else {
                    this.f15779e.add(new C4971c(m12210f(m12201a(i, 15) - 1), m12215i()));
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final List<C4971c> m12217b() {
            ArrayList arrayList = new ArrayList(this.f15779e);
            this.f15779e.clear();
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        private void m12203b(int i) throws IOException {
            if (m12213g(i)) {
                this.f15779e.add(C4972d.f15769a[i]);
                return;
            }
            int iM12205c = m12205c(i - C4972d.f15769a.length);
            if (iM12205c >= 0) {
                C4971c[] c4971cArr = this.f15775a;
                if (iM12205c < c4971cArr.length) {
                    this.f15779e.add(c4971cArr[iM12205c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* JADX INFO: renamed from: c */
        private int m12205c(int i) {
            return this.f15776b + 1 + i;
        }

        /* JADX INFO: renamed from: d */
        private void m12207d(int i) throws IOException {
            this.f15779e.add(new C4971c(m12210f(i), m12215i()));
        }

        /* JADX INFO: renamed from: f */
        private void m12211f() throws IOException {
            this.f15779e.add(new C4971c(C4972d.m12198a(m12215i()), m12215i()));
        }

        /* JADX INFO: renamed from: e */
        private void m12209e(int i) {
            m12202a(new C4971c(m12210f(i), m12215i()));
        }

        /* JADX INFO: renamed from: g */
        private void m12212g() {
            m12202a(new C4971c(C4972d.m12198a(m12215i()), m12215i()));
        }

        /* JADX INFO: renamed from: f */
        private C5040f m12210f(int i) throws IOException {
            if (m12213g(i)) {
                return C4972d.f15769a[i].f15766l;
            }
            int iM12205c = m12205c(i - C4972d.f15769a.length);
            if (iM12205c >= 0) {
                C4971c[] c4971cArr = this.f15775a;
                if (iM12205c < c4971cArr.length) {
                    return c4971cArr[iM12205c].f15766l;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* JADX INFO: renamed from: g */
        private static boolean m12213g(int i) {
            return i >= 0 && i <= C4972d.f15769a.length - 1;
        }

        /* JADX INFO: renamed from: a */
        private void m12202a(C4971c c4971c) {
            this.f15779e.add(c4971c);
            int i = c4971c.f15768n;
            int i2 = this.f15782h;
            if (i > i2) {
                m12208e();
                return;
            }
            m12200a((this.f15778d + i) - i2);
            int i3 = this.f15777c + 1;
            C4971c[] c4971cArr = this.f15775a;
            if (i3 > c4971cArr.length) {
                C4971c[] c4971cArr2 = new C4971c[c4971cArr.length * 2];
                System.arraycopy(c4971cArr, 0, c4971cArr2, c4971cArr.length, c4971cArr.length);
                this.f15776b = this.f15775a.length - 1;
                this.f15775a = c4971cArr2;
            }
            int i4 = this.f15776b;
            this.f15776b = i4 - 1;
            this.f15775a[i4] = c4971c;
            this.f15777c++;
            this.f15778d += i;
        }

        /* JADX INFO: renamed from: h */
        private int m12214h() {
            return this.f15780f.mo13121k() & 255;
        }

        /* JADX INFO: renamed from: a */
        private int m12201a(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iM12214h = m12214h();
                if ((iM12214h & 128) == 0) {
                    return i2 + (iM12214h << i4);
                }
                i2 += (iM12214h & 127) << i4;
                i4 += 7;
            }
        }

        /* JADX INFO: renamed from: i */
        private C5040f m12215i() {
            int iM12214h = m12214h();
            boolean z = (iM12214h & 128) == 128;
            int iM12201a = m12201a(iM12214h, 127);
            if (z) {
                return C5040f.m13158a(C4979k.m12359a().m12363a(this.f15780f.mo13114h(iM12201a)));
            }
            return this.f15780f.mo13102d(iM12201a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static Map<C5040f, Integer> m12199a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f15769a.length);
        int i = 0;
        while (true) {
            C4971c[] c4971cArr = f15769a;
            if (i < c4971cArr.length) {
                if (!linkedHashMap.containsKey(c4971cArr[i].f15766l)) {
                    linkedHashMap.put(c4971cArr[i].f15766l, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.d$b */
    public static final class b {

        /* JADX INFO: renamed from: g */
        private static final int f15783g = 4096;

        /* JADX INFO: renamed from: h */
        private static final int f15784h = 16384;

        /* JADX INFO: renamed from: a */
        int f15785a;

        /* JADX INFO: renamed from: b */
        int f15786b;

        /* JADX INFO: renamed from: c */
        C4971c[] f15787c;

        /* JADX INFO: renamed from: d */
        int f15788d;

        /* JADX INFO: renamed from: e */
        int f15789e;

        /* JADX INFO: renamed from: f */
        int f15790f;

        /* JADX INFO: renamed from: i */
        private final C5037c f15791i;

        /* JADX INFO: renamed from: j */
        private final boolean f15792j;

        /* JADX INFO: renamed from: k */
        private int f15793k;

        /* JADX INFO: renamed from: l */
        private boolean f15794l;

        public b(C5037c c5037c) {
            this(c5037c, (byte) 0);
        }

        private b(C5037c c5037c, byte b) {
            this.f15793k = Integer.MAX_VALUE;
            C4971c[] c4971cArr = new C4971c[8];
            this.f15787c = c4971cArr;
            this.f15788d = c4971cArr.length - 1;
            this.f15789e = 0;
            this.f15790f = 0;
            this.f15785a = 4096;
            this.f15786b = 4096;
            this.f15792j = true;
            this.f15791i = c5037c;
        }

        /* JADX INFO: renamed from: a */
        private void m12218a() {
            Arrays.fill(this.f15787c, (Object) null);
            this.f15788d = this.f15787c.length - 1;
            this.f15789e = 0;
            this.f15790f = 0;
        }

        /* JADX INFO: renamed from: b */
        private int m12222b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f15787c.length;
                while (true) {
                    length--;
                    i2 = this.f15788d;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.f15787c[length].f15768n;
                    i -= i4;
                    this.f15790f -= i4;
                    this.f15789e--;
                    i3++;
                }
                C4971c[] c4971cArr = this.f15787c;
                System.arraycopy(c4971cArr, i2 + 1, c4971cArr, i2 + 1 + i3, this.f15789e);
                C4971c[] c4971cArr2 = this.f15787c;
                int i5 = this.f15788d;
                Arrays.fill(c4971cArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f15788d += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: a */
        private void m12220a(C4971c c4971c) {
            int i = c4971c.f15768n;
            int i2 = this.f15786b;
            if (i > i2) {
                m12218a();
                return;
            }
            m12222b((this.f15790f + i) - i2);
            int i3 = this.f15789e + 1;
            C4971c[] c4971cArr = this.f15787c;
            if (i3 > c4971cArr.length) {
                C4971c[] c4971cArr2 = new C4971c[c4971cArr.length * 2];
                System.arraycopy(c4971cArr, 0, c4971cArr2, c4971cArr.length, c4971cArr.length);
                this.f15788d = this.f15787c.length - 1;
                this.f15787c = c4971cArr2;
            }
            int i4 = this.f15788d;
            this.f15788d = i4 - 1;
            this.f15787c[i4] = c4971c;
            this.f15789e++;
            this.f15790f += i;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m12225a(List<C4971c> list) {
            int length;
            int length2;
            if (this.f15794l) {
                int i = this.f15793k;
                if (i < this.f15786b) {
                    m12219a(i, 31, 32);
                }
                this.f15794l = false;
                this.f15793k = Integer.MAX_VALUE;
                m12219a(this.f15786b, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C4971c c4971c = list.get(i2);
                C5040f c5040fMo13197h = c4971c.f15766l.mo13197h();
                C5040f c5040f = c4971c.f15767m;
                Integer num = C4972d.f15770b.get(c5040fMo13197h);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 <= 1 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        C4971c[] c4971cArr = C4972d.f15769a;
                        if (Objects.equals(c4971cArr[iIntValue].f15767m, c5040f)) {
                            length = length2;
                        } else if (Objects.equals(c4971cArr[length2].f15767m, c5040f)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i3 = this.f15788d + 1;
                    int length3 = this.f15787c.length;
                    while (true) {
                        if (i3 >= length3) {
                            break;
                        }
                        if (Objects.equals(this.f15787c[i3].f15766l, c5040fMo13197h)) {
                            if (Objects.equals(this.f15787c[i3].f15767m, c5040f)) {
                                length2 = (i3 - this.f15788d) + C4972d.f15769a.length;
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.f15788d) + C4972d.f15769a.length;
                            }
                        }
                        i3++;
                    }
                }
                if (length2 != -1) {
                    m12219a(length2, 127, 128);
                } else if (length == -1) {
                    this.f15791i.mo13125l(64);
                    m12221a(c5040fMo13197h);
                    m12221a(c5040f);
                    m12220a(c4971c);
                } else if (c5040fMo13197h.m13192c(C4971c.f15755a) && !C4971c.f15765k.equals(c5040fMo13197h)) {
                    m12219a(length, 15, 0);
                    m12221a(c5040f);
                } else {
                    m12219a(length, 63, 64);
                    m12221a(c5040f);
                    m12220a(c4971c);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m12219a(int i, int i2, int i3) {
            if (i < i2) {
                this.f15791i.mo13125l(i | i3);
                return;
            }
            this.f15791i.mo13125l(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f15791i.mo13125l(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f15791i.mo13125l(i4);
        }

        /* JADX INFO: renamed from: a */
        private void m12221a(C5040f c5040f) {
            if (this.f15792j) {
                C4979k.m12359a();
                if (C4979k.m12358a(c5040f) < c5040f.mo13199j()) {
                    C5037c c5037c = new C5037c();
                    C4979k.m12359a();
                    C4979k.m12361a(c5040f, c5037c);
                    C5040f c5040fMo13140t = c5037c.mo13140t();
                    m12219a(c5040fMo13140t.mo13199j(), 127, 128);
                    this.f15791i.mo13100d(c5040fMo13140t);
                    return;
                }
            }
            m12219a(c5040f.mo13199j(), 127, 0);
            this.f15791i.mo13100d(c5040f);
        }

        /* JADX INFO: renamed from: a */
        public final void m12224a(int i) {
            this.f15785a = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f15786b;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.f15793k = Math.min(this.f15793k, iMin);
            }
            this.f15794l = true;
            this.f15786b = iMin;
            int i3 = this.f15790f;
            if (iMin < i3) {
                if (iMin == 0) {
                    m12218a();
                } else {
                    m12222b(i3 - iMin);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m12223b() {
            int i = this.f15786b;
            int i2 = this.f15790f;
            if (i < i2) {
                if (i == 0) {
                    m12218a();
                } else {
                    m12222b(i2 - i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5040f m12198a(C5040f c5040f) throws IOException {
        int iMo13199j = c5040f.mo13199j();
        for (int i = 0; i < iMo13199j; i++) {
            byte bMo13187b = c5040f.mo13187b(i);
            if (bMo13187b >= 65 && bMo13187b <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c5040f.mo13181a());
            }
        }
        return c5040f;
    }
}
