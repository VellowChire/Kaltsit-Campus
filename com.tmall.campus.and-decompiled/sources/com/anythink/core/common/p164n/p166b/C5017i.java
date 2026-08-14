package com.anythink.core.common.p164n.p166b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5017i {

    /* JADX INFO: renamed from: bq */
    final String f16388bq;

    /* JADX INFO: renamed from: a */
    static final Comparator<String> f16293a = new Comparator<String>() { // from class: com.anythink.core.common.n.b.i.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(String str, String str2) {
            String str3 = str;
            String str4 = str2;
            int iMin = Math.min(str3.length(), str4.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str3.charAt(i);
                char cCharAt2 = str4.charAt(i);
                if (cCharAt != cCharAt2) {
                    return cCharAt < cCharAt2 ? -1 : 1;
                }
            }
            int length = str3.length();
            int length2 = str4.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        private static int m12695a(String str, String str2) {
            int iMin = Math.min(str.length(), str2.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt != cCharAt2) {
                    return cCharAt < cCharAt2 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: br */
    private static final Map<String, C5017i> f16363br = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public static final C5017i f16346b = m12694c("SSL_RSA_WITH_NULL_MD5");

    /* JADX INFO: renamed from: c */
    public static final C5017i f16364c = m12694c("SSL_RSA_WITH_NULL_SHA");

    /* JADX INFO: renamed from: d */
    public static final C5017i f16365d = m12694c("SSL_RSA_EXPORT_WITH_RC4_40_MD5");

    /* JADX INFO: renamed from: e */
    public static final C5017i f16366e = m12694c("SSL_RSA_WITH_RC4_128_MD5");

    /* JADX INFO: renamed from: f */
    public static final C5017i f16367f = m12694c("SSL_RSA_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: g */
    public static final C5017i f16368g = m12694c("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");

    /* JADX INFO: renamed from: h */
    public static final C5017i f16369h = m12694c("SSL_RSA_WITH_DES_CBC_SHA");

    /* JADX INFO: renamed from: i */
    public static final C5017i f16370i = m12694c("SSL_RSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: j */
    public static final C5017i f16371j = m12694c("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");

    /* JADX INFO: renamed from: k */
    public static final C5017i f16372k = m12694c("SSL_DHE_DSS_WITH_DES_CBC_SHA");

    /* JADX INFO: renamed from: l */
    public static final C5017i f16373l = m12694c("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: m */
    public static final C5017i f16374m = m12694c("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");

    /* JADX INFO: renamed from: n */
    public static final C5017i f16375n = m12694c("SSL_DHE_RSA_WITH_DES_CBC_SHA");

    /* JADX INFO: renamed from: o */
    public static final C5017i f16376o = m12694c("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: p */
    public static final C5017i f16377p = m12694c("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");

    /* JADX INFO: renamed from: q */
    public static final C5017i f16378q = m12694c("SSL_DH_anon_WITH_RC4_128_MD5");

    /* JADX INFO: renamed from: r */
    public static final C5017i f16379r = m12694c("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");

    /* JADX INFO: renamed from: s */
    public static final C5017i f16380s = m12694c("SSL_DH_anon_WITH_DES_CBC_SHA");

    /* JADX INFO: renamed from: t */
    public static final C5017i f16381t = m12694c("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: u */
    public static final C5017i f16382u = m12694c("TLS_KRB5_WITH_DES_CBC_SHA");

    /* JADX INFO: renamed from: v */
    public static final C5017i f16383v = m12694c("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: w */
    public static final C5017i f16384w = m12694c("TLS_KRB5_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: x */
    public static final C5017i f16385x = m12694c("TLS_KRB5_WITH_DES_CBC_MD5");

    /* JADX INFO: renamed from: y */
    public static final C5017i f16386y = m12694c("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");

    /* JADX INFO: renamed from: z */
    public static final C5017i f16387z = m12694c("TLS_KRB5_WITH_RC4_128_MD5");

    /* JADX INFO: renamed from: A */
    public static final C5017i f16267A = m12694c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");

    /* JADX INFO: renamed from: B */
    public static final C5017i f16268B = m12694c("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");

    /* JADX INFO: renamed from: C */
    public static final C5017i f16269C = m12694c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");

    /* JADX INFO: renamed from: D */
    public static final C5017i f16270D = m12694c("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");

    /* JADX INFO: renamed from: E */
    public static final C5017i f16271E = m12694c("TLS_RSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: F */
    public static final C5017i f16272F = m12694c("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: G */
    public static final C5017i f16273G = m12694c("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: H */
    public static final C5017i f16274H = m12694c("TLS_DH_anon_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: I */
    public static final C5017i f16275I = m12694c("TLS_RSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: J */
    public static final C5017i f16276J = m12694c("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: K */
    public static final C5017i f16277K = m12694c("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: L */
    public static final C5017i f16278L = m12694c("TLS_DH_anon_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: M */
    public static final C5017i f16279M = m12694c("TLS_RSA_WITH_NULL_SHA256");

    /* JADX INFO: renamed from: N */
    public static final C5017i f16280N = m12694c("TLS_RSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: O */
    public static final C5017i f16281O = m12694c("TLS_RSA_WITH_AES_256_CBC_SHA256");

    /* JADX INFO: renamed from: P */
    public static final C5017i f16282P = m12694c("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: Q */
    public static final C5017i f16283Q = m12694c("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");

    /* JADX INFO: renamed from: R */
    public static final C5017i f16284R = m12694c("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");

    /* JADX INFO: renamed from: S */
    public static final C5017i f16285S = m12694c("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");

    /* JADX INFO: renamed from: T */
    public static final C5017i f16286T = m12694c("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: U */
    public static final C5017i f16287U = m12694c("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");

    /* JADX INFO: renamed from: V */
    public static final C5017i f16288V = m12694c("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");

    /* JADX INFO: renamed from: W */
    public static final C5017i f16289W = m12694c("TLS_DH_anon_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: X */
    public static final C5017i f16290X = m12694c("TLS_DH_anon_WITH_AES_256_CBC_SHA256");

    /* JADX INFO: renamed from: Y */
    public static final C5017i f16291Y = m12694c("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");

    /* JADX INFO: renamed from: Z */
    public static final C5017i f16292Z = m12694c("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");

    /* JADX INFO: renamed from: aa */
    public static final C5017i f16320aa = m12694c("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");

    /* JADX INFO: renamed from: ab */
    public static final C5017i f16321ab = m12694c("TLS_PSK_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: ac */
    public static final C5017i f16322ac = m12694c("TLS_PSK_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: ad */
    public static final C5017i f16323ad = m12694c("TLS_PSK_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: ae */
    public static final C5017i f16324ae = m12694c("TLS_PSK_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: af */
    public static final C5017i f16325af = m12694c("TLS_RSA_WITH_SEED_CBC_SHA");

    /* JADX INFO: renamed from: ag */
    public static final C5017i f16326ag = m12694c("TLS_RSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: ah */
    public static final C5017i f16327ah = m12694c("TLS_RSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: ai */
    public static final C5017i f16328ai = m12694c("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: aj */
    public static final C5017i f16329aj = m12694c("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: ak */
    public static final C5017i f16330ak = m12694c("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: al */
    public static final C5017i f16331al = m12694c("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: am */
    public static final C5017i f16332am = m12694c("TLS_DH_anon_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: an */
    public static final C5017i f16333an = m12694c("TLS_DH_anon_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: ao */
    public static final C5017i f16334ao = m12694c("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");

    /* JADX INFO: renamed from: ap */
    public static final C5017i f16335ap = m12694c("TLS_FALLBACK_SCSV");

    /* JADX INFO: renamed from: aq */
    public static final C5017i f16336aq = m12694c("TLS_ECDH_ECDSA_WITH_NULL_SHA");

    /* JADX INFO: renamed from: ar */
    public static final C5017i f16337ar = m12694c("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: as */
    public static final C5017i f16338as = m12694c("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: at */
    public static final C5017i f16339at = m12694c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: au */
    public static final C5017i f16340au = m12694c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: av */
    public static final C5017i f16341av = m12694c("TLS_ECDHE_ECDSA_WITH_NULL_SHA");

    /* JADX INFO: renamed from: aw */
    public static final C5017i f16342aw = m12694c("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: ax */
    public static final C5017i f16343ax = m12694c("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: ay */
    public static final C5017i f16344ay = m12694c("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: az */
    public static final C5017i f16345az = m12694c("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: aA */
    public static final C5017i f16294aA = m12694c("TLS_ECDH_RSA_WITH_NULL_SHA");

    /* JADX INFO: renamed from: aB */
    public static final C5017i f16295aB = m12694c("TLS_ECDH_RSA_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: aC */
    public static final C5017i f16296aC = m12694c("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: aD */
    public static final C5017i f16297aD = m12694c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: aE */
    public static final C5017i f16298aE = m12694c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: aF */
    public static final C5017i f16299aF = m12694c("TLS_ECDHE_RSA_WITH_NULL_SHA");

    /* JADX INFO: renamed from: aG */
    public static final C5017i f16300aG = m12694c("TLS_ECDHE_RSA_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: aH */
    public static final C5017i f16301aH = m12694c("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: aI */
    public static final C5017i f16302aI = m12694c("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: aJ */
    public static final C5017i f16303aJ = m12694c("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: aK */
    public static final C5017i f16304aK = m12694c("TLS_ECDH_anon_WITH_NULL_SHA");

    /* JADX INFO: renamed from: aL */
    public static final C5017i f16305aL = m12694c("TLS_ECDH_anon_WITH_RC4_128_SHA");

    /* JADX INFO: renamed from: aM */
    public static final C5017i f16306aM = m12694c("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");

    /* JADX INFO: renamed from: aN */
    public static final C5017i f16307aN = m12694c("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: aO */
    public static final C5017i f16308aO = m12694c("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: aP */
    public static final C5017i f16309aP = m12694c("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: aQ */
    public static final C5017i f16310aQ = m12694c("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");

    /* JADX INFO: renamed from: aR */
    public static final C5017i f16311aR = m12694c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: aS */
    public static final C5017i f16312aS = m12694c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");

    /* JADX INFO: renamed from: aT */
    public static final C5017i f16313aT = m12694c("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: aU */
    public static final C5017i f16314aU = m12694c("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");

    /* JADX INFO: renamed from: aV */
    public static final C5017i f16315aV = m12694c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");

    /* JADX INFO: renamed from: aW */
    public static final C5017i f16316aW = m12694c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");

    /* JADX INFO: renamed from: aX */
    public static final C5017i f16317aX = m12694c("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: aY */
    public static final C5017i f16318aY = m12694c("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: aZ */
    public static final C5017i f16319aZ = m12694c("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: ba */
    public static final C5017i f16347ba = m12694c("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: bb */
    public static final C5017i f16348bb = m12694c("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: bc */
    public static final C5017i f16349bc = m12694c("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: bd */
    public static final C5017i f16350bd = m12694c("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: be */
    public static final C5017i f16351be = m12694c("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: bf */
    public static final C5017i f16352bf = m12694c("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");

    /* JADX INFO: renamed from: bg */
    public static final C5017i f16353bg = m12694c("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");

    /* JADX INFO: renamed from: bh */
    public static final C5017i f16354bh = m12694c("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");

    /* JADX INFO: renamed from: bi */
    public static final C5017i f16355bi = m12694c("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");

    /* JADX INFO: renamed from: bj */
    public static final C5017i f16356bj = m12694c("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");

    /* JADX INFO: renamed from: bk */
    public static final C5017i f16357bk = m12694c("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");

    /* JADX INFO: renamed from: bl */
    public static final C5017i f16358bl = m12694c("TLS_AES_128_GCM_SHA256");

    /* JADX INFO: renamed from: bm */
    public static final C5017i f16359bm = m12694c("TLS_AES_256_GCM_SHA384");

    /* JADX INFO: renamed from: bn */
    public static final C5017i f16360bn = m12694c("TLS_CHACHA20_POLY1305_SHA256");

    /* JADX INFO: renamed from: bo */
    public static final C5017i f16361bo = m12694c("TLS_AES_128_CCM_SHA256");

    /* JADX INFO: renamed from: bp */
    public static final C5017i f16362bp = m12694c("TLS_AES_128_CCM_8_SHA256");

    /* JADX INFO: renamed from: a */
    public static synchronized C5017i m12690a(String str) {
        C5017i c5017i;
        String str2;
        try {
            Map<String, C5017i> map = f16363br;
            c5017i = map.get(str);
            if (c5017i == null) {
                if (str.startsWith("TLS_")) {
                    str2 = "SSL_" + str.substring(4);
                } else if (str.startsWith("SSL_")) {
                    str2 = "TLS_" + str.substring(4);
                } else {
                    str2 = str;
                }
                c5017i = map.get(str2);
                if (c5017i == null) {
                    c5017i = new C5017i(str);
                }
                map.put(str, c5017i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c5017i;
    }

    /* JADX INFO: renamed from: b */
    private static String m12693b(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        }
        if (!str.startsWith("SSL_")) {
            return str;
        }
        return "TLS_" + str.substring(4);
    }

    /* JADX INFO: renamed from: a */
    public static List<C5017i> m12692a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m12690a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private C5017i(String str) {
        str.getClass();
        this.f16388bq = str;
    }

    /* JADX INFO: renamed from: c */
    private static C5017i m12694c(String str) {
        C5017i c5017i = new C5017i(str);
        f16363br.put(str, c5017i);
        return c5017i;
    }

    /* JADX INFO: renamed from: a */
    private String m12691a() {
        return this.f16388bq;
    }

    public final String toString() {
        return this.f16388bq;
    }
}
