package p007cj.mobile;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ci {

    /* JADX INFO: renamed from: _H */
    public Set<String> f514_H;

    /* JADX INFO: renamed from: _O */
    public String f521_O;

    /* JADX INFO: renamed from: _P */
    public String f522_P;

    /* JADX INFO: renamed from: _Q */
    public boolean f523_Q;

    /* JADX INFO: renamed from: _R */
    public boolean f524_R;

    /* JADX INFO: renamed from: _c */
    public String f529_c;

    /* JADX INFO: renamed from: _d */
    public int f530_d;

    /* JADX INFO: renamed from: _m */
    public _cd f539_m;

    /* JADX INFO: renamed from: _n */
    public int f540_n;

    /* JADX INFO: renamed from: _o */
    public long f541_o;

    /* JADX INFO: renamed from: _p */
    public boolean f542_p;

    /* JADX INFO: renamed from: _q */
    public String f543_q;

    /* JADX INFO: renamed from: _r */
    public String f544_r;

    /* JADX INFO: renamed from: _s */
    public String f545_s;

    /* JADX INFO: renamed from: _t */
    public String f546_t;

    /* JADX INFO: renamed from: _u */
    public String f547_u;

    /* JADX INFO: renamed from: _v */
    public String f548_v;

    /* JADX INFO: renamed from: _w */
    public String f549_w;

    /* JADX INFO: renamed from: _x */
    public String f550_x;

    /* JADX INFO: renamed from: _a */
    public String f527_a = "";

    /* JADX INFO: renamed from: _b */
    public long f528_b = 0;

    /* JADX INFO: renamed from: _e */
    public int f531_e = 1;

    /* JADX INFO: renamed from: _f */
    public int f532_f = 0;

    /* JADX INFO: renamed from: _g */
    public double f533_g = 1.0d;

    /* JADX INFO: renamed from: _h */
    public long f534_h = 0;

    /* JADX INFO: renamed from: _i */
    public long f535_i = 0;

    /* JADX INFO: renamed from: _S */
    public int f525_S = 1;

    /* JADX INFO: renamed from: _T */
    public String f526_T = "";

    /* JADX INFO: renamed from: _j */
    public HashSet f536_j = new HashSet();

    /* JADX INFO: renamed from: _k */
    public HashSet f537_k = new HashSet();

    /* JADX INFO: renamed from: _l */
    public HashSet f538_l = new HashSet();

    /* JADX INFO: renamed from: _M */
    public HashSet f519_M = new HashSet();

    /* JADX INFO: renamed from: _N */
    public HashSet f520_N = new HashSet();

    /* JADX INFO: renamed from: _K */
    public HashSet f517_K = new HashSet();

    /* JADX INFO: renamed from: _L */
    public HashSet f518_L = new HashSet();

    /* JADX INFO: renamed from: _y */
    public Set<String> f551_y = new HashSet();

    /* JADX INFO: renamed from: _z */
    public Set<String> f552_z = new HashSet();

    /* JADX INFO: renamed from: _A */
    public Set<String> f507_A = new HashSet();

    /* JADX INFO: renamed from: _B */
    public Set<String> f508_B = new HashSet();

    /* JADX INFO: renamed from: _C */
    public Set<String> f509_C = new HashSet();

    /* JADX INFO: renamed from: _D */
    public Set<String> f510_D = new HashSet();

    /* JADX INFO: renamed from: _E */
    public Set<String> f511_E = new HashSet();

    /* JADX INFO: renamed from: _F */
    public Set<String> f512_F = new HashSet();

    /* JADX INFO: renamed from: _G */
    public Set<String> f513_G = new HashSet();

    /* JADX INFO: renamed from: _I */
    public Set<String> f515_I = new HashSet();

    /* JADX INFO: renamed from: _J */
    public Set<String> f516_J = new HashSet();

    /* JADX INFO: renamed from: _a */
    public final Set<String> m510_a() {
        if (this.f510_D.isEmpty()) {
            String str = this.f549_w;
            if (!TextUtils.isEmpty(str)) {
                this.f510_D.add(str);
            }
        }
        return this.f510_D;
    }

    /* JADX INFO: renamed from: _b */
    public final Set<String> m512_b() {
        if (this.f509_C.isEmpty()) {
            String str = this.f548_v;
            if (!TextUtils.isEmpty(str)) {
                this.f509_C.add(str);
            }
        }
        return this.f509_C;
    }

    /* JADX INFO: renamed from: _c */
    public final Set<String> m513_c() {
        if (this.f551_y.isEmpty()) {
            String str = TextUtils.isEmpty(this.f544_r) ? this.f543_q : this.f544_r;
            if (!TextUtils.isEmpty(str)) {
                this.f551_y.add(str);
            }
        }
        return this.f551_y;
    }

    /* JADX INFO: renamed from: _d */
    public final Set<String> m514_d() {
        if (this.f507_A.isEmpty()) {
            String str = TextUtils.isEmpty(this.f546_t) ? this.f543_q : this.f546_t;
            if (!TextUtils.isEmpty(str)) {
                this.f507_A.add(str);
            }
        }
        return this.f507_A;
    }

    /* JADX INFO: renamed from: _e */
    public final String m515_e() {
        return TextUtils.isEmpty(this.f522_P) ? this.f526_T : this.f522_P;
    }

    /* JADX INFO: renamed from: _f */
    public final Set<String> m516_f() {
        if (this.f511_E.isEmpty()) {
            String str = this.f550_x;
            if (!TextUtils.isEmpty(str)) {
                this.f511_E.add(str);
            }
        }
        return this.f511_E;
    }

    /* JADX INFO: renamed from: _g */
    public final Set<String> m517_g() {
        if (this.f508_B.isEmpty()) {
            String str = TextUtils.isEmpty(this.f547_u) ? this.f543_q : this.f547_u;
            if (!TextUtils.isEmpty(str)) {
                this.f508_B.add(str);
            }
        }
        return this.f508_B;
    }

    /* JADX INFO: renamed from: _h */
    public final Set<String> m518_h() {
        if (this.f552_z.isEmpty()) {
            String str = TextUtils.isEmpty(this.f546_t) ? this.f543_q : this.f545_s;
            if (!TextUtils.isEmpty(str)) {
                this.f552_z.add(str);
            }
        }
        return this.f552_z;
    }

    /* JADX INFO: renamed from: _i */
    public final int m519_i() {
        return this.f531_e;
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("DispatchPolicyCustomerItem{hashcode='");
        sbM779_a.append(hashCode());
        sbM779_a.append(DinamicTokenizer.TokenSQ);
        sbM779_a.append("slotId='");
        StringBuilder sbM798_a = C1597_j.m798_a(sbM779_a, this.f527_a, DinamicTokenizer.TokenSQ, ", adKey=");
        sbM798_a.append(this.f528_b);
        sbM798_a.append(", consumerType='");
        StringBuilder sbM798_a2 = C1597_j.m798_a(sbM798_a, this.f529_c, DinamicTokenizer.TokenSQ, ", consumerSlotType=");
        sbM798_a2.append(this.f530_d);
        sbM798_a2.append(", weight=");
        sbM798_a2.append(this.f531_e);
        sbM798_a2.append(", level=");
        sbM798_a2.append(this.f532_f);
        sbM798_a2.append(", discRatio=");
        sbM798_a2.append(this.f533_g);
        sbM798_a2.append(", consumerPrice=");
        sbM798_a2.append(this.f534_h);
        sbM798_a2.append(", consumerOrgPrice=");
        sbM798_a2.append(this.f535_i);
        sbM798_a2.append(", targetingGeo=");
        sbM798_a2.append(this.f536_j);
        sbM798_a2.append(", targetingHour=");
        sbM798_a2.append(this.f537_k);
        sbM798_a2.append(", targetingOsVersion=");
        sbM798_a2.append(this.f538_l);
        sbM798_a2.append(", frequencyPolicy=");
        sbM798_a2.append(this.f539_m);
        sbM798_a2.append(", bidCreativeQuantity=");
        sbM798_a2.append(this.f540_n);
        sbM798_a2.append(", creativeAliveDuration=");
        sbM798_a2.append(this.f541_o);
        sbM798_a2.append(", ignore=");
        sbM798_a2.append(this.f542_p);
        sbM798_a2.append(", tracking='");
        StringBuilder sbM798_a3 = C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(sbM798_a2, this.f543_q, DinamicTokenizer.TokenSQ, ", bidTracking='"), this.f544_r, DinamicTokenizer.TokenSQ, ", impTracking='"), this.f545_s, DinamicTokenizer.TokenSQ, ", clickTracking='"), this.f546_t, DinamicTokenizer.TokenSQ, ", errorTracking='"), this.f547_u, DinamicTokenizer.TokenSQ, ", bidSucTracking='"), this.f548_v, DinamicTokenizer.TokenSQ, ", bidSelectedTracking='"), this.f549_w, DinamicTokenizer.TokenSQ, ", dpTracking='"), this.f550_x, DinamicTokenizer.TokenSQ, ", bidTrackingUrls=");
        sbM798_a3.append(this.f551_y);
        sbM798_a3.append(", impTrackingUrls=");
        sbM798_a3.append(this.f552_z);
        sbM798_a3.append(", clickTrackingUrls=");
        sbM798_a3.append(this.f507_A);
        sbM798_a3.append(", errorTrackingUrls=");
        sbM798_a3.append(this.f508_B);
        sbM798_a3.append(", bidSucTrackingUrls=");
        sbM798_a3.append(this.f509_C);
        sbM798_a3.append(", bidSelectedTrackingUrls=");
        sbM798_a3.append(this.f510_D);
        sbM798_a3.append(", dpTrackingUrls=");
        sbM798_a3.append(this.f511_E);
        sbM798_a3.append(", vpTrackingUrls=");
        sbM798_a3.append(this.f512_F);
        sbM798_a3.append(", filterTrackingUrls=");
        sbM798_a3.append(this.f513_G);
        sbM798_a3.append(", noticeBidLossTracking=");
        sbM798_a3.append(this.f515_I);
        sbM798_a3.append(", noticeBidWinTracking=");
        sbM798_a3.append(this.f516_J);
        sbM798_a3.append(", whitelist=");
        sbM798_a3.append(this.f517_K);
        sbM798_a3.append(", blockPackets=");
        sbM798_a3.append(this.f518_L);
        sbM798_a3.append(", blackAppList=");
        sbM798_a3.append(this.f519_M);
        sbM798_a3.append(", blackKeywordList=");
        sbM798_a3.append(this.f520_N);
        sbM798_a3.append(", vendorId='");
        StringBuilder sbM798_a4 = C1597_j.m798_a(C1597_j.m798_a(sbM798_a3, this.f521_O, DinamicTokenizer.TokenSQ, ", consumerSlotId='"), this.f522_P, DinamicTokenizer.TokenSQ, ", hotSpot=");
        sbM798_a4.append(this.f523_Q);
        sbM798_a4.append(", twicePrompt=");
        sbM798_a4.append(this.f524_R);
        sbM798_a4.append(", layer=");
        sbM798_a4.append(this.f525_S);
        sbM798_a4.append(DinamicTokenizer.TokenRBR);
        return sbM798_a4.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x022d A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0239 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0245 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0251 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025d A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0269 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0178 A[Catch: JSONException -> 0x007b, TRY_LEAVE, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019f A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e5 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f1 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fd A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0209 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0215 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0221 A[Catch: JSONException -> 0x007b, TryCatch #2 {JSONException -> 0x007b, blocks: (B:3:0x0005, B:5:0x0040, B:11:0x0076, B:15:0x0080, B:21:0x0091, B:23:0x0098, B:26:0x00af, B:28:0x00b5, B:30:0x00bb, B:32:0x00ca, B:33:0x00cf, B:34:0x00d2, B:37:0x00eb, B:39:0x00f1, B:41:0x00f7, B:43:0x0106, B:44:0x010b, B:45:0x010e, B:48:0x0120, B:50:0x0126, B:51:0x0136, B:54:0x013f, B:56:0x0145, B:57:0x0155, B:60:0x015e, B:62:0x0164, B:63:0x0170, B:65:0x0178, B:67:0x018e, B:69:0x0192, B:71:0x0196, B:73:0x019f, B:74:0x01e0, B:78:0x01ea, B:82:0x01f6, B:86:0x0202, B:90:0x020e, B:94:0x021a, B:98:0x0226, B:102:0x0232, B:106:0x023e, B:110:0x024a, B:114:0x0256, B:118:0x0262, B:122:0x026e, B:121:0x0269, B:117:0x025d, B:113:0x0251, B:109:0x0245, B:105:0x0239, B:101:0x022d, B:97:0x0221, B:93:0x0215, B:89:0x0209, B:85:0x01fd, B:81:0x01f1, B:77:0x01e5, B:18:0x008a, B:22:0x0096, B:8:0x006f, B:14:0x007e, B:66:0x017d), top: B:132:0x0005, inners: #0 }] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m511_a(JSONObject jSONObject, _cj _cjVar, _ck _ckVar) {
        int iOptInt;
        JSONObject jSONObject2;
        long jOptLong;
        JSONObject jSONObject3;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArrayOptJSONArray4;
        JSONArray jSONArrayOptJSONArray5;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Set<String> hashSet;
        Set<String> hashSet2;
        Set<String> hashSet3;
        Set<String> hashSet4;
        Set<String> hashSet5;
        Set<String> hashSet6;
        Set<String> hashSet7;
        Set<String> hashSet8;
        Set<String> hashSet9;
        Set<String> hashSet10;
        Set<String> hashSet11;
        Set<String> hashSet12;
        try {
            this.f528_b = jSONObject.optLong("adKey");
            this.f531_e = jSONObject.optInt("weight");
            this.f533_g = jSONObject.optDouble("discRatio", 1.0d);
            this.f525_S = jSONObject.optInt("layer");
            this.f542_p = jSONObject.optBoolean("ignore");
            this.f530_d = jSONObject.optInt("consumerSlotType");
            try {
                this.f532_f = jSONObject.getInt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL);
            } catch (Exception unused) {
            }
            this.f523_Q = jSONObject.optBoolean("hotSpot");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("consumer");
            this.f529_c = jSONObjectOptJSONObject3.optString("consumerType");
            this.f521_O = jSONObjectOptJSONObject3.optString("vendorId");
            this.f522_P = jSONObjectOptJSONObject3.optString("consumerSlotId");
            if (jSONObjectOptJSONObject3.has("bidCreativeQuantity")) {
                jSONObject2 = jSONObjectOptJSONObject3;
            } else {
                if (!jSONObject.has("bidCreativeQuantity")) {
                    iOptInt = _cjVar.f560_h;
                    this.f540_n = iOptInt;
                    if (!jSONObjectOptJSONObject3.has("creativeAliveDuration")) {
                        jSONObject3 = jSONObjectOptJSONObject3;
                    } else {
                        if (!jSONObject.has("creativeAliveDuration")) {
                            jOptLong = _cjVar.f559_g;
                            this.f541_o = jOptLong;
                            this.f524_R = _cjVar.f577_y;
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("whitelist");
                            HashMap map = new HashMap(_cjVar.f561_i);
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i);
                                    if (jSONObject4 != null) {
                                        _aw _awVarM424_a = new _aw().m424_a(jSONObject4);
                                        if (_awVarM424_a.m425_a()) {
                                            map.put(_awVarM424_a.f322_b, _awVarM424_a);
                                        }
                                    }
                                }
                            }
                            this.f517_K.addAll(map.values());
                            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("blockPacket");
                            HashMap map2 = new HashMap(_cjVar.f562_j);
                            if (jSONArrayOptJSONArray2 != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    JSONObject jSONObject5 = jSONArrayOptJSONArray2.getJSONObject(i2);
                                    if (jSONObject5 != null) {
                                        _aw _awVarM424_a2 = new _aw().m424_a(jSONObject5);
                                        if (_awVarM424_a2.m425_a()) {
                                            map2.put(_awVarM424_a2.f322_b, _awVarM424_a2);
                                        }
                                    }
                                }
                            }
                            this.f518_L.addAll(map2.values());
                            jSONArrayOptJSONArray3 = jSONObject.optJSONArray("geoCode");
                            if (jSONArrayOptJSONArray3 != null) {
                                for (int i3 = 0; i3 != jSONArrayOptJSONArray3.length(); i3++) {
                                    this.f536_j.add(Long.valueOf(jSONArrayOptJSONArray3.getLong(i3)));
                                }
                            }
                            jSONArrayOptJSONArray4 = jSONObject.optJSONArray(C4576a.a.f12000l);
                            if (jSONArrayOptJSONArray4 != null) {
                                for (int i4 = 0; i4 != jSONArrayOptJSONArray4.length(); i4++) {
                                    this.f537_k.add(Long.valueOf(jSONArrayOptJSONArray4.getLong(i4)));
                                }
                            }
                            jSONArrayOptJSONArray5 = jSONObject.optJSONArray("osVersion");
                            if (jSONArrayOptJSONArray5 != null) {
                                for (int i5 = 0; i5 != jSONArrayOptJSONArray5.length(); i5++) {
                                    this.f538_l.add(jSONArrayOptJSONArray5.getString(i5));
                                }
                            }
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("freqControl");
                            if (jSONObjectOptJSONObject != null) {
                                _cd _cdVar = new _cd();
                                try {
                                    jSONObjectOptJSONObject.getInt("freqCount");
                                    jSONObjectOptJSONObject.getInt("periodUnit");
                                    jSONObjectOptJSONObject.getInt("periodCount");
                                    this.f539_m = _cdVar;
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    return false;
                                }
                            }
                            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("trackingData");
                            if (jSONObjectOptJSONObject2 != null) {
                                this.f543_q = jSONObjectOptJSONObject2.optString(C4875g.f14992g);
                                this.f545_s = jSONObjectOptJSONObject2.optString("impTracking");
                                this.f546_t = jSONObjectOptJSONObject2.optString("clickTracking");
                                this.f544_r = jSONObjectOptJSONObject2.optString("bidTracking");
                                this.f547_u = jSONObjectOptJSONObject2.optString("errorTracking");
                                this.f548_v = jSONObjectOptJSONObject2.optString("bidSucTracking");
                                this.f549_w = jSONObjectOptJSONObject2.optString("bidSelectedTracking");
                                this.f550_x = jSONObjectOptJSONObject2.optString("dpTracking");
                            }
                            hashSet = _ckVar.f583_F;
                            if (hashSet == null) {
                                hashSet = new HashSet<>();
                            }
                            this.f510_D = hashSet;
                            hashSet2 = _ckVar.f582_E;
                            if (hashSet2 == null) {
                                hashSet2 = new HashSet<>();
                            }
                            this.f509_C = hashSet2;
                            hashSet3 = _ckVar.f622_z;
                            if (hashSet3 == null) {
                                hashSet3 = new HashSet<>();
                            }
                            this.f551_y = hashSet3;
                            hashSet4 = _ckVar.f579_B;
                            if (hashSet4 == null) {
                                hashSet4 = new HashSet<>();
                            }
                            this.f507_A = hashSet4;
                            hashSet5 = _ckVar.f584_G;
                            if (hashSet5 == null) {
                                hashSet5 = new HashSet<>();
                            }
                            this.f511_E = hashSet5;
                            hashSet6 = _ckVar.f581_D;
                            if (hashSet6 == null) {
                                hashSet6 = new HashSet<>();
                            }
                            this.f508_B = hashSet6;
                            hashSet7 = _ckVar.f578_A;
                            if (hashSet7 == null) {
                                hashSet7 = new HashSet<>();
                            }
                            this.f552_z = hashSet7;
                            hashSet8 = _ckVar.f585_H;
                            if (hashSet8 == null) {
                                hashSet8 = new HashSet<>();
                            }
                            this.f512_F = hashSet8;
                            hashSet9 = _ckVar.f580_C;
                            if (hashSet9 == null) {
                                hashSet9 = new HashSet<>();
                            }
                            this.f514_H = hashSet9;
                            hashSet10 = _ckVar.f586_I;
                            if (hashSet10 == null) {
                                hashSet10 = new HashSet<>();
                            }
                            this.f513_G = hashSet10;
                            hashSet11 = _ckVar.f587_J;
                            if (hashSet11 == null) {
                                hashSet11 = new HashSet<>();
                            }
                            this.f515_I = hashSet11;
                            hashSet12 = _ckVar.f588_K;
                            if (hashSet12 == null) {
                                hashSet12 = new HashSet<>();
                            }
                            this.f516_J = hashSet12;
                            m510_a().addAll(_cjVar.f568_p);
                            m512_b().addAll(_cjVar.f567_o);
                            m513_c().addAll(_cjVar.f563_k);
                            m514_d().addAll(_cjVar.f565_m);
                            m516_f().addAll(_cjVar.f569_q);
                            m517_g().addAll(_cjVar.f566_n);
                            m518_h().addAll(_cjVar.f564_l);
                            this.f512_F.addAll(_cjVar.f570_r);
                            this.f513_G.addAll(_cjVar.f571_s);
                            this.f515_I.addAll(_cjVar.f572_t);
                            this.f516_J.addAll(_cjVar.f573_u);
                            this.f514_H.addAll(_cjVar.f574_v);
                            return true;
                        }
                        jSONObject3 = jSONObject;
                    }
                    jOptLong = jSONObject3.optLong("creativeAliveDuration");
                    this.f541_o = jOptLong;
                    this.f524_R = _cjVar.f577_y;
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("whitelist");
                    HashMap map3 = new HashMap(_cjVar.f561_i);
                    if (jSONArrayOptJSONArray != null) {
                    }
                    this.f517_K.addAll(map3.values());
                    jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("blockPacket");
                    HashMap map22 = new HashMap(_cjVar.f562_j);
                    if (jSONArrayOptJSONArray2 != null) {
                    }
                    this.f518_L.addAll(map22.values());
                    jSONArrayOptJSONArray3 = jSONObject.optJSONArray("geoCode");
                    if (jSONArrayOptJSONArray3 != null) {
                    }
                    jSONArrayOptJSONArray4 = jSONObject.optJSONArray(C4576a.a.f12000l);
                    if (jSONArrayOptJSONArray4 != null) {
                    }
                    jSONArrayOptJSONArray5 = jSONObject.optJSONArray("osVersion");
                    if (jSONArrayOptJSONArray5 != null) {
                    }
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("freqControl");
                    if (jSONObjectOptJSONObject != null) {
                    }
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("trackingData");
                    if (jSONObjectOptJSONObject2 != null) {
                    }
                    hashSet = _ckVar.f583_F;
                    if (hashSet == null) {
                    }
                    this.f510_D = hashSet;
                    hashSet2 = _ckVar.f582_E;
                    if (hashSet2 == null) {
                    }
                    this.f509_C = hashSet2;
                    hashSet3 = _ckVar.f622_z;
                    if (hashSet3 == null) {
                    }
                    this.f551_y = hashSet3;
                    hashSet4 = _ckVar.f579_B;
                    if (hashSet4 == null) {
                    }
                    this.f507_A = hashSet4;
                    hashSet5 = _ckVar.f584_G;
                    if (hashSet5 == null) {
                    }
                    this.f511_E = hashSet5;
                    hashSet6 = _ckVar.f581_D;
                    if (hashSet6 == null) {
                    }
                    this.f508_B = hashSet6;
                    hashSet7 = _ckVar.f578_A;
                    if (hashSet7 == null) {
                    }
                    this.f552_z = hashSet7;
                    hashSet8 = _ckVar.f585_H;
                    if (hashSet8 == null) {
                    }
                    this.f512_F = hashSet8;
                    hashSet9 = _ckVar.f580_C;
                    if (hashSet9 == null) {
                    }
                    this.f514_H = hashSet9;
                    hashSet10 = _ckVar.f586_I;
                    if (hashSet10 == null) {
                    }
                    this.f513_G = hashSet10;
                    hashSet11 = _ckVar.f587_J;
                    if (hashSet11 == null) {
                    }
                    this.f515_I = hashSet11;
                    hashSet12 = _ckVar.f588_K;
                    if (hashSet12 == null) {
                    }
                    this.f516_J = hashSet12;
                    m510_a().addAll(_cjVar.f568_p);
                    m512_b().addAll(_cjVar.f567_o);
                    m513_c().addAll(_cjVar.f563_k);
                    m514_d().addAll(_cjVar.f565_m);
                    m516_f().addAll(_cjVar.f569_q);
                    m517_g().addAll(_cjVar.f566_n);
                    m518_h().addAll(_cjVar.f564_l);
                    this.f512_F.addAll(_cjVar.f570_r);
                    this.f513_G.addAll(_cjVar.f571_s);
                    this.f515_I.addAll(_cjVar.f572_t);
                    this.f516_J.addAll(_cjVar.f573_u);
                    this.f514_H.addAll(_cjVar.f574_v);
                    return true;
                }
                jSONObject2 = jSONObject;
            }
            iOptInt = jSONObject2.optInt("bidCreativeQuantity");
            this.f540_n = iOptInt;
            if (!jSONObjectOptJSONObject3.has("creativeAliveDuration")) {
            }
            jOptLong = jSONObject3.optLong("creativeAliveDuration");
            this.f541_o = jOptLong;
            this.f524_R = _cjVar.f577_y;
            jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("whitelist");
            HashMap map32 = new HashMap(_cjVar.f561_i);
            if (jSONArrayOptJSONArray != null) {
            }
            this.f517_K.addAll(map32.values());
            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("blockPacket");
            HashMap map222 = new HashMap(_cjVar.f562_j);
            if (jSONArrayOptJSONArray2 != null) {
            }
            this.f518_L.addAll(map222.values());
            jSONArrayOptJSONArray3 = jSONObject.optJSONArray("geoCode");
            if (jSONArrayOptJSONArray3 != null) {
            }
            jSONArrayOptJSONArray4 = jSONObject.optJSONArray(C4576a.a.f12000l);
            if (jSONArrayOptJSONArray4 != null) {
            }
            jSONArrayOptJSONArray5 = jSONObject.optJSONArray("osVersion");
            if (jSONArrayOptJSONArray5 != null) {
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject("freqControl");
            if (jSONObjectOptJSONObject != null) {
            }
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("trackingData");
            if (jSONObjectOptJSONObject2 != null) {
            }
            hashSet = _ckVar.f583_F;
            if (hashSet == null) {
            }
            this.f510_D = hashSet;
            hashSet2 = _ckVar.f582_E;
            if (hashSet2 == null) {
            }
            this.f509_C = hashSet2;
            hashSet3 = _ckVar.f622_z;
            if (hashSet3 == null) {
            }
            this.f551_y = hashSet3;
            hashSet4 = _ckVar.f579_B;
            if (hashSet4 == null) {
            }
            this.f507_A = hashSet4;
            hashSet5 = _ckVar.f584_G;
            if (hashSet5 == null) {
            }
            this.f511_E = hashSet5;
            hashSet6 = _ckVar.f581_D;
            if (hashSet6 == null) {
            }
            this.f508_B = hashSet6;
            hashSet7 = _ckVar.f578_A;
            if (hashSet7 == null) {
            }
            this.f552_z = hashSet7;
            hashSet8 = _ckVar.f585_H;
            if (hashSet8 == null) {
            }
            this.f512_F = hashSet8;
            hashSet9 = _ckVar.f580_C;
            if (hashSet9 == null) {
            }
            this.f514_H = hashSet9;
            hashSet10 = _ckVar.f586_I;
            if (hashSet10 == null) {
            }
            this.f513_G = hashSet10;
            hashSet11 = _ckVar.f587_J;
            if (hashSet11 == null) {
            }
            this.f515_I = hashSet11;
            hashSet12 = _ckVar.f588_K;
            if (hashSet12 == null) {
            }
            this.f516_J = hashSet12;
            m510_a().addAll(_cjVar.f568_p);
            m512_b().addAll(_cjVar.f567_o);
            m513_c().addAll(_cjVar.f563_k);
            m514_d().addAll(_cjVar.f565_m);
            m516_f().addAll(_cjVar.f569_q);
            m517_g().addAll(_cjVar.f566_n);
            m518_h().addAll(_cjVar.f564_l);
            this.f512_F.addAll(_cjVar.f570_r);
            this.f513_G.addAll(_cjVar.f571_s);
            this.f515_I.addAll(_cjVar.f572_t);
            this.f516_J.addAll(_cjVar.f573_u);
            this.f514_H.addAll(_cjVar.f574_v);
            return true;
        } catch (JSONException e2) {
            Logger.m1202d(e2.getMessage());
            return false;
        }
    }
}
