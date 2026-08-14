package com.byazt.nmd;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import p007cj.mobile.adsdk.lib.constants.AdConstant;

/* JADX INFO: renamed from: com.byazt.nmd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 71})
public final class C9169dt {

    /* JADX INFO: renamed from: a */
    public static final Map<C8749w, Integer> f40674a;

    /* JADX INFO: renamed from: vf */
    public static final C9178t[] f40675vf;

    static {
        C9178t c9178t = new C9178t(C9178t.f40806w, "");
        C8749w c8749w = C9178t.f40804t;
        C9178t c9178t2 = new C9178t(c8749w, "GET");
        C9178t c9178t3 = new C9178t(c8749w, "POST");
        C8749w c8749w2 = C9178t.f40802dt;
        C9178t c9178t4 = new C9178t(c8749w2, "/");
        C9178t c9178t5 = new C9178t(c8749w2, "/index.html");
        C8749w c8749w3 = C9178t.f40803i;
        C9178t c9178t6 = new C9178t(c8749w3, "http");
        C9178t c9178t7 = new C9178t(c8749w3, "https");
        C8749w c8749w4 = C9178t.f40801a;
        f40675vf = new C9178t[]{c9178t, c9178t2, c9178t3, c9178t4, c9178t5, c9178t6, c9178t7, new C9178t(c8749w4, BasicPushStatus.SUCCESS_CODE), new C9178t(c8749w4, "204"), new C9178t(c8749w4, "206"), new C9178t(c8749w4, AdConstant.NATIVE_TYPE.LEFT_IMAGE), new C9178t(c8749w4, "400"), new C9178t(c8749w4, C5761cm.f21435b), new C9178t(c8749w4, "500"), new C9178t("accept-charset", ""), new C9178t("accept-encoding", "gzip, deflate"), new C9178t("accept-language", ""), new C9178t("accept-ranges", ""), new C9178t("accept", ""), new C9178t("access-control-allow-origin", ""), new C9178t("age", ""), new C9178t("allow", ""), new C9178t("authorization", ""), new C9178t(HttpHeaderConstant.CACHE_CONTROL, ""), new C9178t("content-disposition", ""), new C9178t(HttpHeaderConstant.CONTENT_ENCODING, ""), new C9178t("content-language", ""), new C9178t(HttpHeaderConstant.CONTENT_LENGTH, ""), new C9178t("content-location", ""), new C9178t("content-range", ""), new C9178t("content-type", ""), new C9178t("cookie", ""), new C9178t(MUSConstants.DATE, ""), new C9178t(HttpHeaderConstant.ETAG, ""), new C9178t("expect", ""), new C9178t("expires", ""), new C9178t("from", ""), new C9178t("host", ""), new C9178t("if-match", ""), new C9178t(HttpHeaderConstant.IF_MODIFIED_SINCE, ""), new C9178t(HttpHeaderConstant.IF_NONE_MATCH, ""), new C9178t("if-range", ""), new C9178t("if-unmodified-since", ""), new C9178t(HttpHeaderConstant.LAST_MODIFIED, ""), new C9178t("link", ""), new C9178t("location", ""), new C9178t("max-forwards", ""), new C9178t("proxy-authenticate", ""), new C9178t("proxy-authorization", ""), new C9178t("range", ""), new C9178t("referer", ""), new C9178t("refresh", ""), new C9178t("retry-after", ""), new C9178t("server", ""), new C9178t("set-cookie", ""), new C9178t("strict-transport-security", ""), new C9178t("transfer-encoding", ""), new C9178t("user-agent", ""), new C9178t("vary", ""), new C9178t("via", ""), new C9178t("www-authenticate", "")};
        f40674a = m43096vf();
    }

    /* JADX INFO: renamed from: com.byazt.nmd.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 111})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f40686a;

        /* JADX INFO: renamed from: dt */
        public int f40687dt;

        /* JADX INFO: renamed from: i */
        public final List<C9178t> f40688i;

        /* JADX INFO: renamed from: mj */
        public final int f40689mj;

        /* JADX INFO: renamed from: t */
        public int f40690t;

        /* JADX INFO: renamed from: vf */
        public C9178t[] f40691vf;

        /* JADX INFO: renamed from: w */
        public final InterfaceC8738i f40692w;

        /* JADX INFO: renamed from: y */
        public int f40693y;

        public vf(int i, InterfaceC8747tn interfaceC8747tn) {
            this(i, i, interfaceC8747tn);
        }

        public vf(int i, int i2, InterfaceC8747tn interfaceC8747tn) {
            this.f40688i = new ArrayList();
            this.f40691vf = new C9178t[8];
            this.f40686a = r0.length - 1;
            this.f40690t = 0;
            this.f40687dt = 0;
            this.f40689mj = i;
            this.f40693y = i2;
            this.f40692w = C8741l.m40578vf(interfaceC8747tn);
        }

        /* JADX INFO: renamed from: dt */
        private void m43106dt() {
            int i = this.f40693y;
            int i2 = this.f40687dt;
            if (i < i2) {
                if (i == 0) {
                    m43108i();
                } else {
                    m43113vf(i2 - i);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        private void m43108i() {
            Arrays.fill(this.f40691vf, (Object) null);
            this.f40686a = this.f40691vf.length - 1;
            this.f40690t = 0;
            this.f40687dt = 0;
        }

        /* JADX INFO: renamed from: vf */
        private int m43113vf(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f40691vf.length;
                while (true) {
                    length--;
                    i2 = this.f40686a;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.f40691vf[length].f40807g;
                    i -= i4;
                    this.f40687dt -= i4;
                    this.f40690t--;
                    i3++;
                }
                C9178t[] c9178tArr = this.f40691vf;
                System.arraycopy(c9178tArr, i2 + 1, c9178tArr, i2 + 1 + i3, this.f40690t);
                this.f40686a += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: vf */
        public void m43121vf() throws IOException {
            while (!this.f40692w.mo40554i()) {
                byte bMo40569y = this.f40692w.mo40569y();
                int i = bMo40569y & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((bMo40569y & 128) == 128) {
                    m43105a(m43120vf(i, ScanResult.TX_POWER_NOT_PRESENT) - 1);
                } else if (i == 64) {
                    m43110mj();
                } else if ((bMo40569y & InterfaceC5106c.f17081b) == 64) {
                    m43109i(m43120vf(i, 63) - 1);
                } else if ((bMo40569y & 32) == 32) {
                    int iM43120vf = m43120vf(i, 31);
                    this.f40693y = iM43120vf;
                    if (iM43120vf < 0 || iM43120vf > this.f40689mj) {
                        throw new IOException("Invalid dynamic table size update " + this.f40693y);
                    }
                    m43106dt();
                } else if (i == 16 || i == 0) {
                    m43116w();
                } else {
                    m43107dt(m43120vf(i, 15) - 1);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public List<C9178t> m43118a() {
            ArrayList arrayList = new ArrayList(this.f40688i);
            this.f40688i.clear();
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        private void m43105a(int i) throws IOException {
            if (m43111mj(i)) {
                this.f40688i.add(C9169dt.f40675vf[i]);
                return;
            }
            int iM43112t = m43112t(i - C9169dt.f40675vf.length);
            if (iM43112t >= 0) {
                C9178t[] c9178tArr = this.f40691vf;
                if (iM43112t <= c9178tArr.length - 1) {
                    this.f40688i.add(c9178tArr[iM43112t]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        /* JADX INFO: renamed from: t */
        private int m43112t(int i) {
            return this.f40686a + 1 + i;
        }

        /* JADX INFO: renamed from: dt */
        private void m43107dt(int i) throws IOException {
            this.f40688i.add(new C9178t(m43115w(i), m43119t()));
        }

        /* JADX INFO: renamed from: w */
        private void m43116w() throws IOException {
            this.f40688i.add(new C9178t(C9169dt.m43095vf(m43119t()), m43119t()));
        }

        /* JADX INFO: renamed from: i */
        private void m43109i(int i) throws IOException {
            m43114vf(-1, new C9178t(m43115w(i), m43119t()));
        }

        /* JADX INFO: renamed from: mj */
        private void m43110mj() throws IOException {
            m43114vf(-1, new C9178t(C9169dt.m43095vf(m43119t()), m43119t()));
        }

        /* JADX INFO: renamed from: w */
        private C8749w m43115w(int i) {
            if (m43111mj(i)) {
                return C9169dt.f40675vf[i].f40808mj;
            }
            return this.f40691vf[m43112t(i - C9169dt.f40675vf.length)].f40808mj;
        }

        /* JADX INFO: renamed from: mj */
        private boolean m43111mj(int i) {
            return i >= 0 && i <= C9169dt.f40675vf.length - 1;
        }

        /* JADX INFO: renamed from: vf */
        private void m43114vf(int i, C9178t c9178t) {
            this.f40688i.add(c9178t);
            int i2 = c9178t.f40807g;
            if (i != -1) {
                i2 -= this.f40691vf[m43112t(i)].f40807g;
            }
            int i3 = this.f40693y;
            if (i2 > i3) {
                m43108i();
                return;
            }
            int iM43113vf = m43113vf((this.f40687dt + i2) - i3);
            if (i == -1) {
                int i4 = this.f40690t + 1;
                C9178t[] c9178tArr = this.f40691vf;
                if (i4 > c9178tArr.length) {
                    C9178t[] c9178tArr2 = new C9178t[c9178tArr.length * 2];
                    System.arraycopy(c9178tArr, 0, c9178tArr2, c9178tArr.length, c9178tArr.length);
                    this.f40686a = this.f40691vf.length - 1;
                    this.f40691vf = c9178tArr2;
                }
                int i5 = this.f40686a;
                this.f40686a = i5 - 1;
                this.f40691vf[i5] = c9178t;
                this.f40690t++;
            } else {
                this.f40691vf[i + m43112t(i) + iM43113vf] = c9178t;
            }
            this.f40687dt += i2;
        }

        /* JADX INFO: renamed from: y */
        private int m43117y() throws IOException {
            return this.f40692w.mo40569y() & 255;
        }

        /* JADX INFO: renamed from: vf */
        public int m43120vf(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iM43117y = m43117y();
                if ((iM43117y & 128) == 0) {
                    return i2 + (iM43117y << i4);
                }
                i2 += (iM43117y & ScanResult.TX_POWER_NOT_PRESENT) << i4;
                i4 += 7;
            }
        }

        /* JADX INFO: renamed from: t */
        public C8749w m43119t() throws IOException {
            int iM43117y = m43117y();
            boolean z = (iM43117y & 128) == 128;
            int iM43120vf = m43120vf(iM43117y, ScanResult.TX_POWER_NOT_PRESENT);
            if (z) {
                return C8749w.m40649vf(C9182z.m43239vf().m43243vf(this.f40692w.mo40557mj(iM43120vf)));
            }
            return this.f40692w.mo40560t(iM43120vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Map<C8749w, Integer> m43096vf() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40675vf.length);
        int i = 0;
        while (true) {
            C9178t[] c9178tArr = f40675vf;
            if (i < c9178tArr.length) {
                if (!linkedHashMap.containsKey(c9178tArr[i].f40808mj)) {
                    linkedHashMap.put(c9178tArr[i].f40808mj, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 494})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f40676a;

        /* JADX INFO: renamed from: dt */
        public int f40677dt;

        /* JADX INFO: renamed from: fo */
        public boolean f40678fo;

        /* JADX INFO: renamed from: g */
        public int f40679g;

        /* JADX INFO: renamed from: i */
        public int f40680i;

        /* JADX INFO: renamed from: mj */
        public final C8746t f40681mj;

        /* JADX INFO: renamed from: t */
        public C9178t[] f40682t;

        /* JADX INFO: renamed from: vf */
        public int f40683vf;

        /* JADX INFO: renamed from: w */
        public int f40684w;

        /* JADX INFO: renamed from: y */
        public final boolean f40685y;

        public a(C8746t c8746t) {
            this(4096, true, c8746t);
        }

        public a(int i, boolean z, C8746t c8746t) {
            this.f40679g = Integer.MAX_VALUE;
            this.f40682t = new C9178t[8];
            this.f40677dt = r0.length - 1;
            this.f40680i = 0;
            this.f40684w = 0;
            this.f40683vf = i;
            this.f40676a = i;
            this.f40685y = z;
            this.f40681mj = c8746t;
        }

        /* JADX INFO: renamed from: vf */
        private void m43099vf() {
            Arrays.fill(this.f40682t, (Object) null);
            this.f40677dt = this.f40682t.length - 1;
            this.f40680i = 0;
            this.f40684w = 0;
        }

        /* JADX INFO: renamed from: a */
        private int m43097a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f40682t.length;
                while (true) {
                    length--;
                    i2 = this.f40677dt;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.f40682t[length].f40807g;
                    i -= i4;
                    this.f40684w -= i4;
                    this.f40680i--;
                    i3++;
                }
                C9178t[] c9178tArr = this.f40682t;
                System.arraycopy(c9178tArr, i2 + 1, c9178tArr, i2 + 1 + i3, this.f40680i);
                C9178t[] c9178tArr2 = this.f40682t;
                int i5 = this.f40677dt;
                Arrays.fill(c9178tArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f40677dt += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: vf */
        private void m43100vf(C9178t c9178t) {
            int i = c9178t.f40807g;
            int i2 = this.f40676a;
            if (i > i2) {
                m43099vf();
                return;
            }
            m43097a((this.f40684w + i) - i2);
            int i3 = this.f40680i + 1;
            C9178t[] c9178tArr = this.f40682t;
            if (i3 > c9178tArr.length) {
                C9178t[] c9178tArr2 = new C9178t[c9178tArr.length * 2];
                System.arraycopy(c9178tArr, 0, c9178tArr2, c9178tArr.length, c9178tArr.length);
                this.f40677dt = this.f40682t.length - 1;
                this.f40682t = c9178tArr2;
            }
            int i4 = this.f40677dt;
            this.f40677dt = i4 - 1;
            this.f40682t[i4] = c9178t;
            this.f40680i++;
            this.f40684w += i;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m43104vf(List<C9178t> list) throws IOException {
            int length;
            int length2;
            if (this.f40678fo) {
                int i = this.f40679g;
                if (i < this.f40676a) {
                    m43102vf(i, 31, 32);
                }
                this.f40678fo = false;
                this.f40679g = Integer.MAX_VALUE;
                m43102vf(this.f40676a, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C9178t c9178t = list.get(i2);
                C8749w c8749wMo40530w = c9178t.f40808mj.mo40530w();
                C8749w c8749w = c9178t.f40809y;
                Integer num = C9169dt.f40674a.get(c8749wMo40530w);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 <= 1 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        C9178t[] c9178tArr = C9169dt.f40675vf;
                        if (C9649t.m46161vf(c9178tArr[iIntValue].f40809y, c8749w)) {
                            length = length2;
                        } else if (C9649t.m46161vf(c9178tArr[length2].f40809y, c8749w)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i3 = this.f40677dt + 1;
                    int length3 = this.f40682t.length;
                    while (true) {
                        if (i3 >= length3) {
                            break;
                        }
                        if (C9649t.m46161vf(this.f40682t[i3].f40808mj, c8749wMo40530w)) {
                            if (C9649t.m46161vf(this.f40682t[i3].f40809y, c8749w)) {
                                length2 = (i3 - this.f40677dt) + C9169dt.f40675vf.length;
                                break;
                            } else if (length == -1) {
                                length = (i3 - this.f40677dt) + C9169dt.f40675vf.length;
                            }
                        }
                        i3++;
                    }
                }
                if (length2 != -1) {
                    m43102vf(length2, ScanResult.TX_POWER_NOT_PRESENT, 128);
                } else if (length == -1) {
                    this.f40681mj.mo40534g(64);
                    m43103vf(c8749wMo40530w);
                    m43103vf(c8749w);
                    m43100vf(c9178t);
                } else if (c8749wMo40530w.m40651vf(C9178t.f40805vf) && !C9178t.f40806w.equals(c8749wMo40530w)) {
                    m43102vf(length, 15, 0);
                    m43103vf(c8749w);
                } else {
                    m43102vf(length, 63, 64);
                    m43103vf(c8749w);
                    m43100vf(c9178t);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m43102vf(int i, int i2, int i3) {
            if (i < i2) {
                this.f40681mj.mo40534g(i | i3);
                return;
            }
            this.f40681mj.mo40534g(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f40681mj.mo40534g(128 | (i4 & ScanResult.TX_POWER_NOT_PRESENT));
                i4 >>>= 7;
            }
            this.f40681mj.mo40534g(i4);
        }

        /* JADX INFO: renamed from: vf */
        public void m43103vf(C8749w c8749w) throws IOException {
            if (this.f40685y && C9182z.m43239vf().m43241vf(c8749w) < c8749w.mo40522mj()) {
                C8746t c8746t = new C8746t();
                C9182z.m43239vf().m43242vf(c8749w, c8746t);
                C8749w c8749wM40614h = c8746t.m40614h();
                m43102vf(c8749wM40614h.mo40522mj(), ScanResult.TX_POWER_NOT_PRESENT, 128);
                this.f40681mj.mo40532a(c8749wM40614h);
                return;
            }
            m43102vf(c8749w.mo40522mj(), ScanResult.TX_POWER_NOT_PRESENT, 0);
            this.f40681mj.mo40532a(c8749w);
        }

        /* JADX INFO: renamed from: vf */
        public void m43101vf(int i) {
            this.f40683vf = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f40676a;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.f40679g = Math.min(this.f40679g, iMin);
            }
            this.f40678fo = true;
            this.f40676a = iMin;
            m43098a();
        }

        /* JADX INFO: renamed from: a */
        private void m43098a() {
            int i = this.f40676a;
            int i2 = this.f40684w;
            if (i < i2) {
                if (i == 0) {
                    m43099vf();
                } else {
                    m43097a(i2 - i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8749w m43095vf(C8749w c8749w) throws IOException {
        int iMo40522mj = c8749w.mo40522mj();
        for (int i = 0; i < iMo40522mj; i++) {
            byte bMo40524vf = c8749w.mo40524vf(i);
            if (bMo40524vf >= 65 && bMo40524vf <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c8749w.mo40526vf());
            }
        }
        return c8749w;
    }
}
