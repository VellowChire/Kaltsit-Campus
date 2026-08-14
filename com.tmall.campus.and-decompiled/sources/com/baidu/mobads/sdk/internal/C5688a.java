package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p887p0.C13009t;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5688a {

    /* JADX INFO: renamed from: a */
    public static final String f20919a = "none";

    /* JADX INFO: renamed from: b */
    public static final String f20920b = "text";

    /* JADX INFO: renamed from: c */
    public static final String f20921c = "static_image";

    /* JADX INFO: renamed from: d */
    public static final String f20922d = "gif";

    /* JADX INFO: renamed from: e */
    public static final String f20923e = "rich_media";

    /* JADX INFO: renamed from: f */
    public static final String f20924f = "html";

    /* JADX INFO: renamed from: g */
    public static final String f20925g = "hybrid";

    /* JADX INFO: renamed from: h */
    public static final String f20926h = "video";

    /* JADX INFO: renamed from: i */
    public static final String f20927i = "live";

    /* JADX INFO: renamed from: j */
    private static final long f20928j = 1750000;

    /* JADX INFO: renamed from: A */
    private String f20929A;

    /* JADX INFO: renamed from: B */
    private String f20930B;

    /* JADX INFO: renamed from: C */
    private String f20931C;

    /* JADX INFO: renamed from: D */
    private String f20932D;

    /* JADX INFO: renamed from: E */
    private String f20933E;

    /* JADX INFO: renamed from: F */
    private String f20934F;

    /* JADX INFO: renamed from: G */
    private String f20935G;

    /* JADX INFO: renamed from: H */
    private int f20936H;

    /* JADX INFO: renamed from: I */
    private String f20937I;

    /* JADX INFO: renamed from: J */
    private int f20938J;

    /* JADX INFO: renamed from: K */
    private int f20939K;

    /* JADX INFO: renamed from: L */
    private int f20940L;

    /* JADX INFO: renamed from: M */
    private int f20941M;

    /* JADX INFO: renamed from: N */
    private int f20942N;

    /* JADX INFO: renamed from: O */
    private int f20943O;

    /* JADX INFO: renamed from: P */
    private String f20944P;

    /* JADX INFO: renamed from: R */
    private List<String> f20946R;

    /* JADX INFO: renamed from: S */
    private JSONObject f20947S;

    /* JADX INFO: renamed from: T */
    private long f20948T;

    /* JADX INFO: renamed from: U */
    private long f20949U;

    /* JADX INFO: renamed from: V */
    private String f20950V;

    /* JADX INFO: renamed from: W */
    private String f20951W;

    /* JADX INFO: renamed from: X */
    private String f20952X;

    /* JADX INFO: renamed from: Y */
    private String f20953Y;

    /* JADX INFO: renamed from: Z */
    private String f20954Z;

    /* JADX INFO: renamed from: aa */
    private String f20955aa;

    /* JADX INFO: renamed from: ab */
    private String f20956ab;

    /* JADX INFO: renamed from: ac */
    private JSONObject f20957ac;

    /* JADX INFO: renamed from: ad */
    private int f20958ad;

    /* JADX INFO: renamed from: ae */
    private int f20959ae;

    /* JADX INFO: renamed from: af */
    private int f20960af;

    /* JADX INFO: renamed from: ag */
    private List<String> f20961ag;

    /* JADX INFO: renamed from: ai */
    private String f20963ai;

    /* JADX INFO: renamed from: aj */
    private String f20964aj;

    /* JADX INFO: renamed from: an */
    private JSONObject f20968an;

    /* JADX INFO: renamed from: ao */
    private JSONObject f20969ao;

    /* JADX INFO: renamed from: ap */
    private int f20970ap;

    /* JADX INFO: renamed from: aq */
    private String f20971aq;

    /* JADX INFO: renamed from: k */
    private String f20972k;

    /* JADX INFO: renamed from: l */
    private String f20973l;

    /* JADX INFO: renamed from: m */
    private String f20974m;

    /* JADX INFO: renamed from: n */
    private String f20975n;

    /* JADX INFO: renamed from: o */
    private int f20976o;

    /* JADX INFO: renamed from: p */
    private int f20977p;

    /* JADX INFO: renamed from: q */
    private String f20978q;

    /* JADX INFO: renamed from: r */
    private long f20979r;

    /* JADX INFO: renamed from: s */
    private int f20980s;

    /* JADX INFO: renamed from: u */
    private String f20982u;

    /* JADX INFO: renamed from: v */
    private String f20983v;

    /* JADX INFO: renamed from: w */
    private String f20984w;

    /* JADX INFO: renamed from: x */
    private String f20985x;

    /* JADX INFO: renamed from: y */
    private String f20986y;

    /* JADX INFO: renamed from: z */
    private String f20987z;

    /* JADX INFO: renamed from: t */
    private int f20981t = 1;

    /* JADX INFO: renamed from: Q */
    private String f20945Q = "none";

    /* JADX INFO: renamed from: ah */
    private int f20962ah = 0;

    /* JADX INFO: renamed from: ak */
    private int f20965ak = 0;

    /* JADX INFO: renamed from: al */
    private int f20966al = 0;

    /* JADX INFO: renamed from: am */
    private int f20967am = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m17814a(int i) {
        return (i < 28 || 31 == i || 32 == i || 38 == i || 39 == i || 40 == i || 42 < i) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014f A[Catch: all -> 0x00b9, JSONException -> 0x00bc, TryCatch #4 {JSONException -> 0x00bc, all -> 0x00b9, blocks: (B:5:0x007e, B:8:0x0090, B:10:0x00a1, B:15:0x00bf, B:17:0x00cb, B:19:0x00d6, B:21:0x00dc, B:22:0x00de, B:24:0x00e4, B:26:0x00ea, B:28:0x00f2, B:32:0x00fb, B:34:0x0105, B:35:0x0122, B:37:0x0128, B:38:0x012e, B:40:0x0136, B:42:0x013c, B:44:0x0146, B:47:0x014f, B:49:0x015d, B:51:0x0164, B:52:0x016c, B:54:0x0172), top: B:117:0x007e }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5688a m17812a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        C5688a c5688a = new C5688a();
        c5688a.f20969ao = jSONObject;
        c5688a.f20947S = jSONObject.optJSONObject("remoteParams");
        c5688a.f20972k = jSONObject.optString("tit");
        c5688a.f20973l = jSONObject.optString("desc");
        c5688a.f20974m = jSONObject.optString(RemoteMessageConst.Notification.ICON);
        c5688a.f20975n = jSONObject.optString("w_picurl");
        c5688a.f20976o = jSONObject.optInt("w");
        c5688a.f20977p = jSONObject.optInt(IAdInterListener.AdReqParam.HEIGHT);
        c5688a.f20978q = jSONObject.optString("appname");
        c5688a.f20951W = jSONObject.optString("adLogo");
        c5688a.f20952X = jSONObject.optString("baiduLogo");
        c5688a.f20958ad = jSONObject.optInt("region_click", 2);
        c5688a.f20959ae = jSONObject.optInt("dl_dialog", 2);
        c5688a.f20956ab = jSONObject.optString("btn");
        try {
            String strOptString = jSONObject.optString("control_flags");
            if (!TextUtils.isEmpty(strOptString)) {
                String strOptString2 = new JSONObject(strOptString).optString("innovate");
                if (!TextUtils.isEmpty(strOptString2)) {
                    JSONObject jSONObject3 = new JSONObject(strOptString2);
                    c5688a.f20953Y = jSONObject3.optString("gjico");
                    c5688a.f20954Z = jSONObject3.optString("gjtxt");
                    c5688a.f20955aa = jSONObject3.optString("gjurl");
                }
            }
            String strOptString3 = jSONObject.optString("cloud_control");
            if (!TextUtils.isEmpty(strOptString3)) {
                JSONObject jSONObject4 = new JSONObject(strOptString3);
                if (jSONObject4.has("cta") && jSONObject4.optInt("cta", 1) == 0) {
                    c5688a.f20956ab = "";
                }
                if (jSONObject4.has("marketing")) {
                    int iOptInt = jSONObject4.optInt("marketing", 0);
                    if (iOptInt == 1) {
                        JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("marketing_logo");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            int i = 0;
                            for (int i2 = 2; i < i2; i2 = 2) {
                                String strOptString4 = jSONArrayOptJSONArray.optString(i);
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    JSONObject jSONObject5 = new JSONObject(strOptString4);
                                    c5688a.f20953Y = jSONObject5.optString("gjico", c5688a.f20953Y);
                                    c5688a.f20954Z = jSONObject5.optString("gjtxt", c5688a.f20954Z);
                                    c5688a.f20955aa = jSONObject5.optString("gjurl", c5688a.f20955aa);
                                }
                                i++;
                            }
                        }
                    } else if (iOptInt == 0) {
                        c5688a.f20953Y = "";
                        c5688a.f20954Z = "";
                        c5688a.f20955aa = "";
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject4.optJSONArray("btn_style");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    jSONObject2 = null;
                    if (jSONObject2 != null) {
                        c5688a.f20960af = jSONObject2.optInt("type", 0);
                        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("colors");
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() == 4) {
                            c5688a.f20961ag = new ArrayList();
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                                c5688a.f20961ag.add(jSONArrayOptJSONArray3.optString(i3));
                            }
                        }
                    }
                } else {
                    String strOptString5 = jSONArrayOptJSONArray2.optString(0);
                    if (!TextUtils.isEmpty(strOptString5)) {
                        jSONObject2 = new JSONObject(strOptString5);
                    }
                    if (jSONObject2 != null) {
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        c5688a.f20957ac = jSONObject.optJSONObject("monitors");
        c5688a.f20979r = jSONObject.optLong("sz");
        c5688a.f20980s = jSONObject.optInt("auto_play", 0);
        c5688a.f20981t = jSONObject.optInt("auto_play_non_wifi", 1);
        c5688a.f20986y = jSONObject.optString(PushConstants.URI_PACKAGE_NAME);
        c5688a.f20936H = jSONObject.optInt("act");
        c5688a.f20937I = jSONObject.optString("apo", "");
        c5688a.f20982u = jSONObject.optString("bidlayer", "");
        c5688a.f20983v = jSONObject.optString("ads_bidlayer", "");
        c5688a.f20984w = jSONObject.optString("enc_bid_price", "");
        c5688a.f20985x = jSONObject.optString("author_display_name", "");
        c5688a.f20938J = jSONObject.optInt("container_width");
        c5688a.f20939K = jSONObject.optInt("container_height");
        c5688a.f20940L = jSONObject.optInt("size_type");
        int iOptInt2 = jSONObject.optInt("style_type");
        c5688a.f20941M = iOptInt2;
        c5688a.f20942N = m17811a(jSONObject, iOptInt2, 29);
        c5688a.f20987z = jSONObject.optString("vurl", "");
        c5688a.f20943O = jSONObject.optInt("duration", 0);
        String strOptString6 = jSONObject.optString("live_flv", "");
        c5688a.f20929A = strOptString6;
        if (TextUtils.isEmpty(strOptString6)) {
            c5688a.f20929A = jSONObject.optString("live_hls", "");
        }
        c5688a.f20944P = jSONObject.optString("type");
        c5688a.f20930B = jSONObject.optString(f20924f, null);
        c5688a.f20932D = jSONObject.optString("app_version", "");
        c5688a.f20931C = jSONObject.optString("publisher", "");
        c5688a.f20935G = jSONObject.optString("permission_link", "");
        c5688a.f20933E = jSONObject.optString("privacy_link", "");
        c5688a.f20934F = jSONObject.optString("function_link", "");
        c5688a.f20962ah = jSONObject.optInt("media_player_render", 0);
        c5688a.f20963ai = jSONObject.optString("qk", "");
        c5688a.f20964aj = jSONObject.optString("buyer", "");
        c5688a.f20965ak = jSONObject.optInt("is_ecafd_direct_ad", 0);
        c5688a.f20966al = jSONObject.optInt("ecafd_promote_bind", 0);
        c5688a.f20967am = jSONObject.optInt("ecafd_promote_order", 0);
        c5688a.f20970ap = jSONObject.optInt("act_time", 0);
        c5688a.f20971aq = jSONObject.optString("act_text", "");
        try {
            String strOptString7 = jSONObject.optString("media_key");
            if (!TextUtils.isEmpty(strOptString7)) {
                c5688a.f20968an = new JSONObject(strOptString7);
            }
        } catch (Throwable th2) {
            C5719az.m18088b(th2);
        }
        try {
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("morepics");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                c5688a.f20946R = new ArrayList();
                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                    c5688a.f20946R.add(jSONArrayOptJSONArray4.getString(i4));
                }
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(c5688a.f20930B)) {
            c5688a.f20945Q = f20924f;
        } else {
            String str = c5688a.f20944P;
            if (str != null) {
                if (str.equals("text")) {
                    c5688a.f20944P = "text";
                } else if (c5688a.f20944P.equals("image")) {
                    if (!TextUtils.isEmpty(c5688a.f20975n)) {
                        int iLastIndexOf = c5688a.f20975n.toLowerCase(Locale.getDefault()).lastIndexOf(46);
                        if ((iLastIndexOf >= 0 ? c5688a.f20975n.toLowerCase(Locale.getDefault()).substring(iLastIndexOf) : "").contains(".gif")) {
                            c5688a.f20945Q = "gif";
                        } else {
                            c5688a.f20945Q = f20921c;
                        }
                    }
                } else if (c5688a.f20944P.equals(C13009t.f54762w)) {
                    c5688a.f20945Q = f20923e;
                } else if (c5688a.f20944P.equals("video")) {
                    c5688a.f20945Q = "video";
                } else if (c5688a.f20944P.equals("live")) {
                    c5688a.f20945Q = "live";
                }
            }
        }
        JSONObject jSONObject6 = c5688a.f20947S;
        if (jSONObject6 != null) {
            c5688a.f20948T = jSONObject6.optLong("createTime", 0L);
            c5688a.f20949U = c5688a.f20947S.optLong(AdvertCacheDBModel.COLUMN_EXPIRE_TIME, f20928j);
            c5688a.f20951W = c5688a.f20947S.optString("adLogo", C5823z.f21854aO);
            c5688a.f20952X = c5688a.f20947S.optString("baiduLogo", C5823z.f21855aP);
            c5688a.f20950V = c5688a.f20947S.optString("uniqueId", "");
        }
        return c5688a;
    }

    /* JADX INFO: renamed from: a */
    public String m17842a(String str) {
        if (this.f20968an == null) {
            return null;
        }
        JSONObject jSONObject = this.f20969ao;
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("apo") : null;
        String strOptString = this.f20968an.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        if (TextUtils.equals(strOptString, "fallback") && jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString("fallback");
        }
        if (TextUtils.equals(strOptString, UTDataCollectorNodeColumn.PAGE) && jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString(UTDataCollectorNodeColumn.PAGE);
        }
        JSONObject jSONObject2 = this.f20969ao;
        if (jSONObject2 != null) {
            return jSONObject2.optString(strOptString);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static List<C5688a> m17813a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    arrayList.add(m17812a(jSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static int m17811a(JSONObject jSONObject, int i, int i2) {
        String[] strArrSplit;
        int i3 = 0;
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("st_op");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("tp_id");
                    if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("opt_style_") && (strArrSplit = strOptString.substring(10).split("_")) != null && strArrSplit.length > 0) {
                        i3 = Integer.parseInt(strArrSplit[0]);
                    }
                }
            } catch (Throwable th) {
                C5743bv.m18291a().m18309d(th.getMessage());
            }
        }
        if (m17814a(i3)) {
            i = i3;
        } else if (!m17814a(i)) {
            i = i2;
        }
        if (i == 42) {
            return 41;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public String m17841a() {
        return this.f20972k;
    }

    /* JADX INFO: renamed from: b */
    public String m17846b() {
        return this.f20973l;
    }

    /* JADX INFO: renamed from: c */
    public String m17847c() {
        return this.f20974m;
    }

    /* JADX INFO: renamed from: d */
    public String m17848d() {
        return this.f20975n;
    }

    /* JADX INFO: renamed from: e */
    public int m17849e() {
        return this.f20976o;
    }

    /* JADX INFO: renamed from: f */
    public int m17850f() {
        return this.f20977p;
    }

    /* JADX INFO: renamed from: g */
    public String m17851g() {
        return this.f20978q;
    }

    /* JADX INFO: renamed from: h */
    public String m17852h() {
        return this.f20951W;
    }

    /* JADX INFO: renamed from: i */
    public String m17853i() {
        return this.f20952X;
    }

    /* JADX INFO: renamed from: j */
    public long m17854j() {
        return this.f20979r;
    }

    /* JADX INFO: renamed from: k */
    public int m17855k() {
        return this.f20980s;
    }

    /* JADX INFO: renamed from: l */
    public int m17856l() {
        return this.f20981t;
    }

    /* JADX INFO: renamed from: m */
    public String m17857m() {
        return this.f20986y;
    }

    /* JADX INFO: renamed from: n */
    public String m17858n() {
        return this.f20987z;
    }

    /* JADX INFO: renamed from: o */
    public String m17859o() {
        return this.f20929A;
    }

    /* JADX INFO: renamed from: p */
    public String m17860p() {
        return this.f20930B;
    }

    /* JADX INFO: renamed from: q */
    public int m17861q() {
        return this.f20936H;
    }

    /* JADX INFO: renamed from: r */
    public String m17862r() {
        return this.f20937I;
    }

    /* JADX INFO: renamed from: s */
    public int m17863s() {
        return this.f20938J;
    }

    /* JADX INFO: renamed from: t */
    public int m17864t() {
        return this.f20939K;
    }

    /* JADX INFO: renamed from: u */
    public int m17865u() {
        return this.f20940L;
    }

    /* JADX INFO: renamed from: v */
    public int m17866v() {
        return this.f20941M;
    }

    /* JADX INFO: renamed from: w */
    public int m17867w() {
        return this.f20942N;
    }

    /* JADX INFO: renamed from: x */
    public int m17868x() {
        return this.f20943O;
    }

    /* JADX INFO: renamed from: y */
    public String m17869y() {
        return this.f20945Q;
    }

    /* JADX INFO: renamed from: z */
    public long m17870z() {
        return this.f20948T;
    }

    /* JADX INFO: renamed from: A */
    public String m17815A() {
        if (!TextUtils.isEmpty(this.f20983v)) {
            return this.f20983v;
        }
        return this.f20982u;
    }

    /* JADX INFO: renamed from: B */
    public String m17816B() {
        return this.f20984w;
    }

    /* JADX INFO: renamed from: C */
    public int m17817C() {
        return this.f20970ap;
    }

    /* JADX INFO: renamed from: D */
    public String m17818D() {
        return this.f20971aq;
    }

    /* JADX INFO: renamed from: E */
    public String m17819E() {
        return this.f20985x;
    }

    /* JADX INFO: renamed from: F */
    public String m17820F() {
        return this.f20932D;
    }

    /* JADX INFO: renamed from: G */
    public String m17821G() {
        return this.f20931C;
    }

    /* JADX INFO: renamed from: H */
    public String m17822H() {
        return this.f20933E;
    }

    /* JADX INFO: renamed from: I */
    public String m17823I() {
        return this.f20934F;
    }

    /* JADX INFO: renamed from: J */
    public String m17824J() {
        return this.f20935G;
    }

    /* JADX INFO: renamed from: K */
    public long m17825K() {
        return this.f20949U;
    }

    /* JADX INFO: renamed from: L */
    public List<String> m17826L() {
        return this.f20946R;
    }

    /* JADX INFO: renamed from: M */
    public String m17827M() {
        return this.f20950V;
    }

    /* JADX INFO: renamed from: N */
    public JSONObject m17828N() {
        return this.f20947S;
    }

    /* JADX INFO: renamed from: O */
    public String m17829O() {
        return this.f20953Y;
    }

    /* JADX INFO: renamed from: P */
    public String m17830P() {
        return this.f20954Z;
    }

    /* JADX INFO: renamed from: Q */
    public String m17831Q() {
        return this.f20955aa;
    }

    /* JADX INFO: renamed from: R */
    public String m17832R() {
        String str = this.f20956ab;
        if (str != null && str.length() > 4) {
            return "";
        }
        return this.f20956ab;
    }

    /* JADX INFO: renamed from: S */
    public int m17833S() {
        return this.f20960af;
    }

    /* JADX INFO: renamed from: T */
    public List<String> m17834T() {
        return this.f20961ag;
    }

    /* JADX INFO: renamed from: U */
    public JSONObject m17835U() {
        return this.f20957ac;
    }

    /* JADX INFO: renamed from: V */
    public int m17836V() {
        return this.f20958ad;
    }

    /* JADX INFO: renamed from: W */
    public int m17837W() {
        return this.f20959ae;
    }

    /* JADX INFO: renamed from: X */
    public int m17838X() {
        return this.f20962ah;
    }

    /* JADX INFO: renamed from: Y */
    public JSONObject m17839Y() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uniqueId", this.f20950V);
            jSONObject.put("tit", this.f20972k);
            jSONObject.put("desc", this.f20973l);
            jSONObject.put(PushConstants.URI_PACKAGE_NAME, this.f20986y);
            jSONObject.put("appname", this.f20978q);
            jSONObject.put("act", this.f20936H);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Z */
    public String m17840Z() {
        return this.f20963ai;
    }

    /* JADX INFO: renamed from: aa */
    public String m17843aa() {
        if (!TextUtils.isEmpty(this.f20964aj)) {
            try {
                long j = Long.parseLong(this.f20964aj);
                int length = this.f20964aj.length();
                if (j > 100000 && length > 5) {
                    return this.f20964aj.substring(length - 4, length);
                }
                return "";
            } catch (Throwable th) {
                C5719az.m18088b(th);
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: ab */
    public int m17844ab() {
        if (this.f20965ak > 0) {
            return this.f20966al;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ac */
    public int m17845ac() {
        return this.f20967am;
    }
}
