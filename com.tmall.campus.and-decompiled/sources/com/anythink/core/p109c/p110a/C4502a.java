package com.anythink.core.p109c.p110a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C5060o;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.AbstractC4868b;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4502a extends AbstractC4868b {

    /* JADX INFO: renamed from: K */
    private static final String f10677K = "a";

    /* JADX INFO: renamed from: a */
    public static final int f10678a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f10679b = 1;

    /* JADX INFO: renamed from: c */
    public static final String f10680c = "ex_pkg";

    /* JADX INFO: renamed from: A */
    String f10681A;

    /* JADX INFO: renamed from: B */
    JSONObject f10682B;

    /* JADX INFO: renamed from: C */
    public long f10683C;

    /* JADX INFO: renamed from: D */
    public long f10684D;

    /* JADX INFO: renamed from: E */
    public long f10685E;

    /* JADX INFO: renamed from: F */
    public long f10686F;

    /* JADX INFO: renamed from: G */
    public long f10687G;

    /* JADX INFO: renamed from: H */
    public long f10688H;

    /* JADX INFO: renamed from: I */
    public int f10689I;

    /* JADX INFO: renamed from: J */
    public long f10690J;

    /* JADX INFO: renamed from: L */
    private int f10691L;

    /* JADX INFO: renamed from: M */
    private final String f10692M = C5273l.a.f18766j;

    /* JADX INFO: renamed from: N */
    private final String f10693N = "request_id";

    /* JADX INFO: renamed from: O */
    private final String f10694O = "ch_info";

    /* JADX INFO: renamed from: P */
    private final String f10695P = C4902f.f15220bq;

    /* JADX INFO: renamed from: Q */
    private final String f10696Q = DXBindingXConstant.f71227NP;

    /* JADX INFO: renamed from: R */
    private final String f10697R = "hb_size";

    /* JADX INFO: renamed from: S */
    private final String f10698S = "last_wf";

    /* JADX INFO: renamed from: T */
    private final String f10699T = "co";

    /* JADX INFO: renamed from: U */
    private final String f10700U = C5273l.a.f18650S;

    /* JADX INFO: renamed from: V */
    private final String f10701V = "debug";

    /* JADX INFO: renamed from: W */
    private final String f10702W = C4902f.f15213bj;

    /* JADX INFO: renamed from: X */
    private final String f10703X = "last_win";

    /* JADX INFO: renamed from: Y */
    private final String f10704Y = "last_m_data";

    /* JADX INFO: renamed from: Z */
    private int f10705Z;

    /* JADX INFO: renamed from: aa */
    private ATAdRequest f10706aa;

    /* JADX INFO: renamed from: ab */
    private long f10707ab;

    /* JADX INFO: renamed from: ac */
    private long f10708ac;

    /* JADX INFO: renamed from: l */
    String f10709l;

    /* JADX INFO: renamed from: m */
    String f10710m;

    /* JADX INFO: renamed from: n */
    String f10711n;

    /* JADX INFO: renamed from: o */
    String f10712o;

    /* JADX INFO: renamed from: p */
    String f10713p;

    /* JADX INFO: renamed from: q */
    String f10714q;

    /* JADX INFO: renamed from: r */
    String f10715r;

    /* JADX INFO: renamed from: s */
    String f10716s;

    /* JADX INFO: renamed from: t */
    int f10717t;

    /* JADX INFO: renamed from: u */
    int f10718u;

    /* JADX INFO: renamed from: v */
    int f10719v;

    /* JADX INFO: renamed from: w */
    String f10720w;

    /* JADX INFO: renamed from: x */
    String f10721x;

    /* JADX INFO: renamed from: y */
    String f10722y;

    /* JADX INFO: renamed from: z */
    String f10723z;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 1;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return null;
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
    /* JADX INFO: renamed from: n */
    public final int mo7208n() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT;
    }

    public C4502a(String str, String str2, String str3, List<JSONObject> list, int i, C5273l c5273l) {
        this.f10705Z = 0;
        this.f10709l = str3;
        this.f10712o = str;
        this.f10713p = str2;
        this.f10691L = i;
        JSONArray jSONArray = new JSONArray();
        Iterator<JSONObject> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        this.f10710m = C5196j.m14471a(jSONArray.toString().getBytes());
        if (c5273l != null) {
            this.f10717t = c5273l.m15660ag();
            this.f10718u = c5273l.m15676aw();
            this.f10705Z = c5273l.m15649aS();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7589a(C4503b c4503b) {
        String str = c4503b.f10724a;
        if (str != null) {
            this.f10711n = C5196j.m14471a(str.getBytes());
        }
        this.f10719v = c4503b.f10729f;
        if (!TextUtils.isEmpty(c4503b.f10725b) && !TextUtils.equals("[]", c4503b.f10725b)) {
            this.f10714q = C5196j.m14471a(c4503b.f10725b.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10726c) && !TextUtils.equals("[]", c4503b.f10726c)) {
            this.f10715r = C5196j.m14471a(c4503b.f10726c.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10727d) && !TextUtils.equals("[]", c4503b.f10727d)) {
            this.f10720w = C5196j.m14471a(c4503b.f10727d.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10728e) && !TextUtils.equals("[]", c4503b.f10728e)) {
            this.f10721x = C5196j.m14471a(c4503b.f10728e.getBytes());
        }
        this.f10722y = "";
        if (!TextUtils.isEmpty(c4503b.f10730g)) {
            this.f10722y = C5196j.m14471a(c4503b.f10730g.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10731h)) {
            this.f10716s = C5196j.m14471a(c4503b.f10731h.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10732i) && !TextUtils.equals("{}", c4503b.f10732i)) {
            this.f10723z = C5196j.m14471a(c4503b.f10732i.getBytes());
        }
        if (!TextUtils.isEmpty(c4503b.f10733j) && !TextUtils.equals("[]", c4503b.f10733j)) {
            this.f10681A = C5196j.m14471a(c4503b.f10733j.getBytes());
        }
        this.f10682B = c4503b.f10734k;
        this.f10683C = c4503b.f10735l;
        this.f10684D = c4503b.f10736m;
        this.f10685E = c4503b.f10737n;
        this.f10686F = c4503b.f10738o;
        this.f10687G = c4503b.f10739p;
        this.f10688H = c4503b.f10740q;
        this.f10689I = c4503b.f10741r;
        this.f10690J = c4503b.f10742s;
        this.f10706aa = c4503b.f10743t;
    }

    /* JADX INFO: renamed from: c */
    private void m7587c(int i) {
        this.f10719v = i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        return this.f10712o;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7588a(int i, Object obj) {
        super.mo7588a(i, obj);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        HashMap map = new HashMap();
        if (this.f10691L == 0) {
            map.put("Accept-Encoding", "gzip");
        }
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return mo7205k().getBytes();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: i */
    public final JSONObject mo7203i() {
        C5273l c5273lM15756b;
        JSONObject jSONObjectM15643aM;
        Object obj;
        JSONObject jSONObjectM15013a;
        JSONObject jSONObjectMo7203i = super.mo7203i();
        try {
            jSONObjectMo7203i.put("app_id", C4569s.m8182b().m8334p());
            jSONObjectMo7203i.put(C4902f.f15217bn, this.f10713p);
            jSONObjectMo7203i.put("session_id", C4569s.m8182b().m8318g(this.f10713p));
            jSONObjectMo7203i.put("t_g_id", this.f10717t);
            jSONObjectMo7203i.put("gro_id", this.f10718u);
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
            jSONObjectMo7203i.put("deny", C5198l.m14553m(C4569s.m8182b().m8317g()));
            if (this.f10691L == 0) {
                jSONObjectMo7203i.put("misk_spt", C5060o.m13270a().m13280c());
                C5060o.m13270a();
                jSONObjectMo7203i.put("misk_pt_det", C5060o.m13271b());
            }
            JSONObject jSONObjectM11772a = C4902f.m11772a(this.f10713p);
            if (jSONObjectM11772a != null) {
                jSONObjectMo7203i.put("customs", jSONObjectM11772a);
            }
            C4902f.m11775a(jSONObjectMo7203i);
            C5275n c5275nM15745a = C5275n.m15745a(C4569s.m8182b().m8317g());
            String str = this.f10713p;
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (!TextUtils.isEmpty(str) && (c5273lM15756b = c5275nM15745a.m15756b(str)) != null && (jSONObjectM15643aM = c5273lM15756b.m15643aM()) != null) {
                        jSONObjectMo7203i.put(C5273l.a.f18685aa, jSONObjectM15643aM);
                    }
                } catch (Exception unused) {
                }
            }
            if (this.f10705Z > 0 && (jSONObjectM15013a = C5250b.m15010a().m15013a(this.f10713p, this.f10705Z)) != null) {
                jSONObjectMo7203i.put(C4902f.f15169as, jSONObjectM15013a);
            }
            if (ATAdxSetting.getInstance().isAdxNetworkMode(this.f10713p)) {
                jSONObjectMo7203i.put(C4902f.f15211bh, 1);
                jSONObjectMo7203i.put("adap_c", this.f10682B);
            }
            boolean zM14623b = C5201o.m14623b();
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            jSONObjectMo7203i.put(GlobalSetting.COPPA, (c5263bM15374b.m15281t() == 2 && zM14623b) ? 1 : 2);
            jSONObjectMo7203i.put(GlobalSetting.CCPA, c5263bM15374b.m15280s() == 3 ? 1 : 2);
            jSONObjectMo7203i.put("bid_ver", 1);
            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
            if (c4568rM8298c != null) {
                c4568rM8298c.fillRequestDataForDl(jSONObjectMo7203i);
            }
            long j = this.f10683C;
            if (j > 0) {
                jSONObjectMo7203i.put("l_t_bstart", j);
            }
            long j2 = this.f10684D;
            if (j2 > 0) {
                jSONObjectMo7203i.put("l_t_breq", j2);
            }
            long j3 = this.f10685E;
            if (j3 > 0) {
                jSONObjectMo7203i.put("h_s_t", j3);
            }
            long j4 = this.f10686F;
            if (j4 > 0) {
                jSONObjectMo7203i.put("h_b_to", j4);
            }
            long j5 = this.f10687G;
            if (j5 > 0) {
                jSONObjectMo7203i.put(C5273l.a.f18633B, j5);
            }
            long j6 = this.f10688H;
            if (j6 > 0) {
                jSONObjectMo7203i.put("sp_to", j6);
            }
            Pair<Integer, List<String>> pairM8233K = C4569s.m8182b().m8233K();
            if (pairM8233K != null && (obj = pairM8233K.first) != null) {
                jSONObjectMo7203i.put(C4902f.f15180bC, ((Integer) obj).intValue());
            }
            String strM15263e = c5263bM15374b.m15263e();
            if (!TextUtils.isEmpty(strM15263e)) {
                jSONObjectMo7203i.put(C4902f.f15181bD, strM15263e);
            }
            ATAdRequest aTAdRequest = this.f10706aa;
            if (aTAdRequest != null) {
                jSONObjectMo7203i.put(C4902f.f15179bB, aTAdRequest.getChannelSource());
            } else {
                jSONObjectMo7203i.put(C4902f.f15179bB, C4569s.m8182b().m8230G());
            }
        } catch (Exception unused2) {
        }
        return jSONObjectMo7203i;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: j */
    public final JSONObject mo7204j() {
        JSONObject jSONObjectMo7204j = super.mo7204j();
        try {
            jSONObjectMo7204j.put("p_ls", this.f10689I);
            jSONObjectMo7204j.put("p_lt_f_i", this.f10690J);
        } catch (Throwable unused) {
        }
        return jSONObjectMo7204j;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        String string = mo7203i().toString();
        String string2 = mo7204j().toString();
        HashMap map = new HashMap();
        String strM14469a = C5196j.m14469a(string);
        String strM14469a2 = C5196j.m14469a(string2);
        map.put("p", strM14469a);
        map.put(C4902f.f15121X, strM14469a2);
        map.put(C5273l.a.f18766j, this.f10710m);
        map.put("request_id", this.f10709l);
        int i = this.f10719v;
        if (i > 0) {
            map.put("hb_size", Integer.valueOf(i));
        }
        if (this.f10691L == 0) {
            if (!TextUtils.isEmpty(this.f10711n)) {
                map.put("ch_info", this.f10711n);
            }
            if (!TextUtils.isEmpty(this.f10714q)) {
                map.put(C4902f.f15220bq, this.f10714q);
            }
            if (!TextUtils.isEmpty(this.f10715r)) {
                map.put(DXBindingXConstant.f71227NP, this.f10715r);
            }
            if (!TextUtils.isEmpty(this.f10720w)) {
                map.put("last_wf", this.f10720w);
            }
            if (!TextUtils.isEmpty(this.f10721x)) {
                map.put("co", this.f10721x);
            }
            map.put(C5273l.a.f18650S, this.f10722y);
            if (C4569s.m8182b().m8326l() != null) {
                map.put(f10680c, C5196j.m14469a(C4569s.m8182b().m8326l().toString()));
            }
            if (C4569s.m8182b().m8231H() && C4569s.m8182b().m8224A()) {
                map.put("debug", 1);
            }
            if (!TextUtils.isEmpty(this.f10716s)) {
                map.put(C4902f.f15213bj, this.f10716s);
            }
            if (!TextUtils.isEmpty(this.f10723z)) {
                map.put("last_win", this.f10723z);
            }
            if (!TextUtils.isEmpty(this.f10681A)) {
                map.put("last_m_data", this.f10681A);
            }
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : setKeySet) {
                jSONObject.put(str, map.get(str));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f10707ab = System.currentTimeMillis();
        this.f10708ac = SystemClock.elapsedRealtime();
        super.mo7194a(i, interfaceC4915s);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        try {
            C5160f.m14142a(C4875g.f14994i, this.f10713p, this.f10707ab, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.f10708ac, this.f10706aa);
            return new JSONObject(obj.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: r */
    public final List<String> mo7590r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C4559i.ab.f11308a);
        return arrayList;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11682a(C4875g.f14994i);
    }
}
