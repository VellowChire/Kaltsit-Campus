package com.anythink.core.common.p157m;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.C5077r;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.u */
/* JADX INFO: loaded from: classes2.dex */
public class C4917u extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private static final String f15316a = "u";

    /* JADX INFO: renamed from: b */
    public static final String f15317b = "sdk_custom";

    /* JADX INFO: renamed from: n */
    private static final String f15318n = "YXBpdjQ=";

    /* JADX INFO: renamed from: A */
    private JSONObject f15319A;

    /* JADX INFO: renamed from: B */
    private ATAdRequest f15320B;

    /* JADX INFO: renamed from: C */
    private String f15321C;

    /* JADX INFO: renamed from: D */
    private boolean f15322D;

    /* JADX INFO: renamed from: E */
    private final C4642bn f15323E;

    /* JADX INFO: renamed from: F */
    private String f15324F;

    /* JADX INFO: renamed from: G */
    private String f15325G;

    /* JADX INFO: renamed from: H */
    private String f15326H;

    /* JADX INFO: renamed from: c */
    Map<String, Object> f15327c;

    /* JADX INFO: renamed from: l */
    long f15328l;

    /* JADX INFO: renamed from: m */
    long f15329m;

    /* JADX INFO: renamed from: o */
    private String f15330o;

    /* JADX INFO: renamed from: p */
    private String f15331p;

    /* JADX INFO: renamed from: q */
    private String f15332q;

    /* JADX INFO: renamed from: r */
    private Context f15333r;

    /* JADX INFO: renamed from: s */
    private String f15334s;

    /* JADX INFO: renamed from: t */
    private String f15335t;

    /* JADX INFO: renamed from: u */
    private String f15336u;

    /* JADX INFO: renamed from: v */
    private Map<String, Object> f15337v;

    /* JADX INFO: renamed from: w */
    private Map<String, String> f15338w;

    /* JADX INFO: renamed from: x */
    private int f15339x;

    /* JADX INFO: renamed from: y */
    private JSONObject f15340y;

    /* JADX INFO: renamed from: z */
    private String f15341z;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: m */
    public final boolean mo7207m() {
        return true;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: n */
    public final int mo7208n() {
        return 183;
    }

    public C4917u(Context context, C4642bn c4642bn) {
        this.f15340y = null;
        this.f15323E = c4642bn;
        if (c4642bn != null) {
            this.f15334s = c4642bn.m9422b();
            this.f15335t = c4642bn.m9424c();
            this.f15333r = context;
            this.f15332q = c4642bn.m9425d();
            this.f15330o = C4569s.m8182b().m8338r();
            this.f15331p = C4569s.m8182b().m8318g(this.f15332q);
            this.f15336u = c4642bn.m9426e();
            this.f15327c = c4642bn.m9427f();
            this.f15337v = c4642bn.m9428g();
            this.f15339x = c4642bn.m9429h();
            this.f15338w = c4642bn.m9430i();
            this.f15340y = c4642bn.m9433l();
            this.f15341z = c4642bn.m9434m();
            this.f15319A = c4642bn.m9435n();
            this.f15320B = c4642bn.m9431j();
            this.f15326H = c4642bn.m9432k();
            this.f15324F = c4642bn.m9437p();
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f15328l = System.currentTimeMillis();
        this.f15329m = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public String mo7196b() {
        String strM10832b;
        if (!TextUtils.isEmpty(this.f15321C)) {
            strM10832b = this.f15321C;
        } else {
            C4685i.m10824a();
            strM10832b = C4685i.m10832b(true);
        }
        if (!TextUtils.isEmpty(strM10832b)) {
            this.f15325G = C5202p.m14677e(strM10832b);
        }
        return strM10832b;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        try {
            return mo7205k().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception unused) {
            return mo7205k().getBytes();
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return this.f15334s;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return this.f15333r;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return this.f15335t;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public JSONObject mo7203i() {
        Object obj;
        Object obj2;
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", this.f15334s);
            jSONObjectMo7203i.put(C4902f.f15217bn, this.f15332q);
            jSONObjectMo7203i.put("session_id", this.f15331p);
            jSONObjectMo7203i.put("nw_ver", C5198l.m14540h());
            jSONObjectMo7203i.put("exclude_myofferid", C5077r.m13367a().m13369a(this.f15333r));
            if (C4569s.m8182b().m8326l() != null) {
                jSONObjectMo7203i.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, C4569s.m8182b().m8326l());
            }
            String strM8228E = C4569s.m8182b().m8228E();
            if (!TextUtils.isEmpty(strM8228E)) {
                jSONObjectMo7203i.put("sy_id", strM8228E);
            }
            String strM8229F = C4569s.m8182b().m8229F();
            if (!TextUtils.isEmpty(strM8229F)) {
                jSONObjectMo7203i.put("bk_id", strM8229F);
            } else {
                C4569s.m8182b().m8325k(C4569s.m8182b().m8227D());
                jSONObjectMo7203i.put("bk_id", C4569s.m8182b().m8227D());
            }
            JSONObject jSONObjectM11773a = C4902f.m11773a(this.f15327c);
            if (jSONObjectM11773a != null) {
                jSONObjectMo7203i.put("custom", jSONObjectM11773a);
            }
            jSONObjectMo7203i.put("deny", C5198l.m14553m(C4569s.m8182b().m8317g()));
            if (C4569s.m8182b().m8225B()) {
                C4569s.m8182b().m8226C().fillRequestParam(jSONObjectMo7203i);
            }
            Map<String, Object> map = this.f15337v;
            if (map != null && (obj2 = map.get(ATAdConst.KEY.CP_PLACEMENT_ID)) != null) {
                jSONObjectMo7203i.put(C4902f.f15160aj, obj2.toString());
            }
            Map<String, String> map2 = this.f15338w;
            if (map2 != null && map2.size() != 0) {
                try {
                    jSONObjectMo7203i.put("cached", new JSONObject((Map<?, ?>) this.f15338w));
                } catch (Throwable unused) {
                }
            }
            jSONObjectMo7203i.put(C4902f.f15168ar, this.f15339x);
            JSONObject jSONObjectM15012a = C5250b.m15010a().m15012a(this.f15332q);
            if (jSONObjectM15012a != null) {
                jSONObjectMo7203i.put(C4902f.f15169as, jSONObjectM15012a);
            }
            if (C5162v.m14189a().m14240a(this.f15332q)) {
                jSONObjectMo7203i.put(C4902f.f15170at, 2);
            } else {
                jSONObjectMo7203i.put(C4902f.f15170at, 1);
            }
            if (ATAdxSetting.getInstance().isAdxNetworkMode(this.f15332q)) {
                jSONObjectMo7203i.put(C4902f.f15211bh, 1);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = this.f15340y;
                if (jSONObject2 != null && jSONObject2.length() > 0) {
                    Iterator<String> itKeys = this.f15340y.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.f15340y.get(next));
                    }
                }
                if (jSONObject.length() > 0) {
                    jSONObjectMo7203i.put(C4902f.f15213bj, jSONObject.toString());
                }
            } catch (Throwable unused2) {
            }
            jSONObjectMo7203i.put(C4902f.f15216bm, new JSONArray(ATAdConst.AD_SUPPORT_SDK_DSP_ID_ARRAY));
            if (!TextUtils.isEmpty(this.f15341z)) {
                jSONObjectMo7203i.put(C4902f.f15219bp, this.f15341z);
                JSONObject jSONObject3 = this.f15319A;
                if (jSONObject3 != null) {
                    jSONObjectMo7203i.put(C4902f.f15220bq, jSONObject3);
                }
            }
            ATAdRequest aTAdRequest = this.f15320B;
            if (aTAdRequest != null) {
                jSONObjectMo7203i.put(C4902f.f15179bB, aTAdRequest.getChannelSource());
            } else {
                jSONObjectMo7203i.put(C4902f.f15179bB, C4569s.m8182b().m8230G());
            }
            Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
            if (pairM8233K != null && (obj = pairM8233K.first) != null) {
                jSONObjectMo7203i.put(C4902f.f15180bC, ((Integer) obj).intValue());
            }
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                String strM15263e = c5263bM15374b.m15263e();
                if (!TextUtils.isEmpty(strM15263e)) {
                    jSONObjectMo7203i.put(C4902f.f15181bD, strM15263e);
                }
            }
            if (!TextUtils.isEmpty(this.f15324F)) {
                if (this.f15322D) {
                    this.f15324F += "_cdn";
                }
                jSONObjectMo7203i.put(C4902f.f15197bT, this.f15324F);
            }
            C4642bn c4642bn = this.f15323E;
            if (c4642bn != null && !TextUtils.isEmpty(c4642bn.m9432k())) {
                jSONObjectMo7203i.put(C4902f.f15196bS, this.f15323E.m9432k());
            }
            if (!TextUtils.isEmpty(this.f15325G)) {
                jSONObjectMo7203i.put("host", this.f15325G);
            }
        } catch (JSONException unused3) {
        }
        return jSONObjectMo7203i;
    }

    /* JADX INFO: renamed from: a */
    private void m11793a(JSONObject jSONObject) {
        JSONObject jSONObjectM15012a = C5250b.m15010a().m15012a(this.f15332q);
        if (jSONObjectM15012a != null) {
            jSONObject.put(C4902f.f15169as, jSONObjectM15012a);
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: j */
    public final JSONObject mo7204j() {
        return super.mo7204j();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public Object mo7193a(Object obj) {
        try {
            C4642bn c4642bn = this.f15323E;
            if (c4642bn != null) {
                c4642bn.m9423b(this.f15322D);
            }
            C5160f.m14143a("placement", this.f15332q, this.f15328l, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f15329m, this.f15320B, this.f15326H);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (this.f15327c != null) {
                    jSONObject.put(f15317b, new JSONObject((Map<?, ?>) this.f15327c));
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public void mo7195a(AdError adError) {
        C5160f.m14163a("placement", adError.getPlatformCode(), adError.getPlatformMSG(), mo7196b(), this.f15332q, "", "", this.f15320B, this.f15326H, 0);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: r */
    public final List<String> mo7590r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        arrayList.add("http_type");
        return arrayList;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11683a(C4875g.f14986a, this.f15332q);
    }

    /* JADX INFO: renamed from: b */
    public final C4917u m11795b(String str) {
        this.f15321C = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C4917u m11794a(boolean z) {
        this.f15322D = z;
        return this;
    }
}
