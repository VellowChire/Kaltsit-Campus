package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p271az.C7066d;
import com.byazt.p326dk.C7521vf;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p377fu.C7884a;
import com.byazt.p427hz.C8192dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p568on.C9321a;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11149yz;
import com.byazt.sql.C9992vf;
import com.byazt.uwb.InterfaceC10278fo;
import com.byazt.uwb.InterfaceC10279g;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.uwb.InterfaceC10285y;
import com.byazt.uwb.InterfaceC10286z;
import com.byazt.wuj.C10554vf;
import com.byazt.xjb.C10735vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.zmq.C11104t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.k */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 871})
public class C7088k implements InterfaceC10278fo, InterfaceC10279g, InterfaceC10281mj, InterfaceC10285y, InterfaceC10286z {

    /* JADX INFO: renamed from: a */
    public String f29169a;

    /* JADX INFO: renamed from: ab */
    public int f29170ab;

    /* JADX INFO: renamed from: ag */
    public C7070dh f29172ag;

    /* JADX INFO: renamed from: au */
    public Map<String, Object> f29173au;

    /* JADX INFO: renamed from: ay */
    public int f29174ay;

    /* JADX INFO: renamed from: bt */
    public String f29180bt;

    /* JADX INFO: renamed from: c */
    public String f29181c;

    /* JADX INFO: renamed from: ce */
    public int f29182ce;

    /* JADX INFO: renamed from: ci */
    public String f29183ci;

    /* JADX INFO: renamed from: cj */
    public String f29184cj;

    /* JADX INFO: renamed from: cm */
    public long f29185cm;

    /* JADX INFO: renamed from: d */
    public int f29189d;

    /* JADX INFO: renamed from: da */
    public int f29190da;

    /* JADX INFO: renamed from: dd */
    public C7116u f29191dd;

    /* JADX INFO: renamed from: df */
    public JSONObject f29193df;

    /* JADX INFO: renamed from: dg */
    public C7096mp f29194dg;

    /* JADX INFO: renamed from: dt */
    public C9321a f29197dt;

    /* JADX INFO: renamed from: e */
    public C7083i f29198e;

    /* JADX INFO: renamed from: ed */
    public boolean f29199ed;

    /* JADX INFO: renamed from: ef */
    public String f29200ef;

    /* JADX INFO: renamed from: ej */
    public C7114td f29201ej;

    /* JADX INFO: renamed from: el */
    public int f29202el;

    /* JADX INFO: renamed from: eo */
    public boolean f29204eo;

    /* JADX INFO: renamed from: f */
    public boolean f29206f;

    /* JADX INFO: renamed from: fb */
    public int f29207fb;

    /* JADX INFO: renamed from: fj */
    public int f29209fj;

    /* JADX INFO: renamed from: fk */
    public long f29210fk;

    /* JADX INFO: renamed from: fm */
    public String f29211fm;

    /* JADX INFO: renamed from: fw */
    public C7124xp f29213fw;

    /* JADX INFO: renamed from: fx */
    public int f29214fx;

    /* JADX INFO: renamed from: fy */
    public String f29215fy;

    /* JADX INFO: renamed from: g */
    public String f29216g;

    /* JADX INFO: renamed from: gb */
    public C7123xj f29217gb;

    /* JADX INFO: renamed from: gd */
    public C7062bp f29218gd;

    /* JADX INFO: renamed from: gg */
    public C7081h f29219gg;

    /* JADX INFO: renamed from: gm */
    public String f29220gm;

    /* JADX INFO: renamed from: gn */
    public JSONObject f29221gn;

    /* JADX INFO: renamed from: gx */
    public String f29224gx;

    /* JADX INFO: renamed from: gz */
    public int f29225gz;

    /* JADX INFO: renamed from: hb */
    public C7085jq f29227hb;

    /* JADX INFO: renamed from: hu */
    public int f29228hu;

    /* JADX INFO: renamed from: i */
    public int f29230i;

    /* JADX INFO: renamed from: ib */
    public boolean f29231ib;

    /* JADX INFO: renamed from: ic */
    public int f29232ic;

    /* JADX INFO: renamed from: ie */
    public volatile String f29233ie;

    /* JADX INFO: renamed from: ig */
    public boolean f29235ig;

    /* JADX INFO: renamed from: in */
    public C7084if f29237in;

    /* JADX INFO: renamed from: ir */
    public C7064cp f29238ir;

    /* JADX INFO: renamed from: j */
    public C7089kn f29239j;

    /* JADX INFO: renamed from: ja */
    public int f29240ja;

    /* JADX INFO: renamed from: jc */
    public C7094mg f29241jc;

    /* JADX INFO: renamed from: jg */
    public int f29242jg;

    /* JADX INFO: renamed from: jl */
    public String f29243jl;

    /* JADX INFO: renamed from: jq */
    public String f29244jq;

    /* JADX INFO: renamed from: ju */
    public JSONObject f29246ju;

    /* JADX INFO: renamed from: jw */
    public C7061b f29247jw;

    /* JADX INFO: renamed from: kd */
    public String f29249kd;

    /* JADX INFO: renamed from: kl */
    public C7128yz f29250kl;

    /* JADX INFO: renamed from: kn */
    public String f29251kn;

    /* JADX INFO: renamed from: kx */
    public int f29252kx;

    /* JADX INFO: renamed from: l */
    public JSONObject f29253l;

    /* JADX INFO: renamed from: lg */
    public String f29254lg;

    /* JADX INFO: renamed from: lw */
    public int f29258lw;

    /* JADX INFO: renamed from: mg */
    public String f29261mg;

    /* JADX INFO: renamed from: mj */
    public C7113tc f29263mj;

    /* JADX INFO: renamed from: mp */
    public boolean f29264mp;

    /* JADX INFO: renamed from: mr */
    public C9992vf f29266mr;

    /* JADX INFO: renamed from: mu */
    public int f29267mu;

    /* JADX INFO: renamed from: mv */
    public C7127yq f29268mv;

    /* JADX INFO: renamed from: my */
    public JSONObject f29269my;

    /* JADX INFO: renamed from: n */
    public String f29270n;

    /* JADX INFO: renamed from: ni */
    public boolean f29271ni;

    /* JADX INFO: renamed from: nn */
    public C7110s f29272nn;

    /* JADX INFO: renamed from: nx */
    public C7121ww f29273nx;

    /* JADX INFO: renamed from: o */
    public boolean f29274o;

    /* JADX INFO: renamed from: om */
    public JSONObject f29276om;

    /* JADX INFO: renamed from: or */
    public int f29277or;

    /* JADX INFO: renamed from: os */
    public JSONObject f29278os;

    /* JADX INFO: renamed from: ot */
    public String f29279ot;

    /* JADX INFO: renamed from: pe */
    public long f29284pe;

    /* JADX INFO: renamed from: po */
    public C7104ox f29285po;

    /* JADX INFO: renamed from: pr */
    public int f29286pr;

    /* JADX INFO: renamed from: pv */
    public String f29287pv;

    /* JADX INFO: renamed from: pw */
    public C7103ot f29288pw;

    /* JADX INFO: renamed from: q */
    public int f29289q;

    /* JADX INFO: renamed from: qb */
    public String f29291qb;

    /* JADX INFO: renamed from: qh */
    public boolean f29292qh;

    /* JADX INFO: renamed from: qm */
    public C7107pw f29293qm;

    /* JADX INFO: renamed from: qr */
    public int f29295qr;

    /* JADX INFO: renamed from: qt */
    public boolean f29296qt;

    /* JADX INFO: renamed from: r */
    public long f29298r;

    /* JADX INFO: renamed from: rc */
    public JSONObject f29300rc;

    /* JADX INFO: renamed from: rd */
    public volatile String f29301rd;

    /* JADX INFO: renamed from: rj */
    public int f29302rj;

    /* JADX INFO: renamed from: rl */
    public String f29303rl;

    /* JADX INFO: renamed from: rm */
    public int f29304rm;

    /* JADX INFO: renamed from: rp */
    public String f29305rp;

    /* JADX INFO: renamed from: s */
    public long f29307s;

    /* JADX INFO: renamed from: sl */
    public C7119w f29309sl;

    /* JADX INFO: renamed from: sm */
    public JSONObject f29310sm;

    /* JADX INFO: renamed from: st */
    public String f29311st;

    /* JADX INFO: renamed from: su */
    public C7075fj f29312su;

    /* JADX INFO: renamed from: sx */
    public int f29314sx;

    /* JADX INFO: renamed from: sz */
    public C7074f f29315sz;

    /* JADX INFO: renamed from: t */
    public String f29316t;

    /* JADX INFO: renamed from: ta */
    public C7126yf f29317ta;

    /* JADX INFO: renamed from: td */
    public int f29320td;

    /* JADX INFO: renamed from: te */
    public int f29321te;

    /* JADX INFO: renamed from: tk */
    public String f29322tk;

    /* JADX INFO: renamed from: tm */
    public C7073em f29323tm;

    /* JADX INFO: renamed from: tn */
    public long f29324tn;

    /* JADX INFO: renamed from: to */
    public String f29325to;

    /* JADX INFO: renamed from: ty */
    public String f29326ty;

    /* JADX INFO: renamed from: u */
    public C7063c f29327u;

    /* JADX INFO: renamed from: ud */
    public String f29328ud;

    /* JADX INFO: renamed from: uh */
    public C7066d f29329uh;

    /* JADX INFO: renamed from: uj */
    public int f29330uj;

    /* JADX INFO: renamed from: us */
    public JSONObject f29331us;

    /* JADX INFO: renamed from: uz */
    public volatile JSONObject f29333uz;

    /* JADX INFO: renamed from: v */
    public int f29334v;

    /* JADX INFO: renamed from: vc */
    public JSONObject f29335vc;

    /* JADX INFO: renamed from: vf */
    public C7120wh f29336vf;

    /* JADX INFO: renamed from: vi */
    public boolean f29337vi;

    /* JADX INFO: renamed from: vz */
    public C7521vf f29338vz;

    /* JADX INFO: renamed from: w */
    public int f29339w;

    /* JADX INFO: renamed from: we */
    public C7059ab f29340we;

    /* JADX INFO: renamed from: wj */
    public int f29342wj;

    /* JADX INFO: renamed from: wm */
    public boolean f29343wm;

    /* JADX INFO: renamed from: wq */
    public C7115tn f29344wq;

    /* JADX INFO: renamed from: ww */
    public C7065cz f29345ww;

    /* JADX INFO: renamed from: xd */
    public String f29347xd;

    /* JADX INFO: renamed from: xj */
    public int f29348xj;

    /* JADX INFO: renamed from: xp */
    public C7086jr f29349xp;

    /* JADX INFO: renamed from: xq */
    public C7068dd f29350xq;

    /* JADX INFO: renamed from: y */
    public C7109r f29352y;

    /* JADX INFO: renamed from: yf */
    public C7762a f29354yf;

    /* JADX INFO: renamed from: yk */
    public C7091lg f29355yk;

    /* JADX INFO: renamed from: yr */
    public C7129z f29357yr;

    /* JADX INFO: renamed from: yu */
    public C7111sh f29358yu;

    /* JADX INFO: renamed from: yw */
    public int f29359yw;

    /* JADX INFO: renamed from: yz */
    public String f29360yz;

    /* JADX INFO: renamed from: z */
    public String f29361z;

    /* JADX INFO: renamed from: zi */
    public C7122x f29363zi;

    /* JADX INFO: renamed from: zn */
    public int f29364zn;

    /* JADX INFO: renamed from: zq */
    public String f29365zq;

    /* JADX INFO: renamed from: zv */
    public String f29366zv;

    /* JADX INFO: renamed from: fo */
    public int f29212fo = -1;

    /* JADX INFO: renamed from: h */
    public List<C7109r> f29226h = new ArrayList();

    /* JADX INFO: renamed from: qa */
    public List<String> f29290qa = new ArrayList();

    /* JADX INFO: renamed from: cz */
    public List<String> f29188cz = new ArrayList();

    /* JADX INFO: renamed from: cp */
    public String f29186cp = "0";

    /* JADX INFO: renamed from: p */
    public String f29282p = "0";

    /* JADX INFO: renamed from: m */
    public int f29260m = 100;

    /* JADX INFO: renamed from: k */
    public long f29248k = -1;

    /* JADX INFO: renamed from: bp */
    public long f29179bp = -1;

    /* JADX INFO: renamed from: oi */
    public long f29275oi = -1;

    /* JADX INFO: renamed from: sh */
    public int f29308sh = -1;

    /* JADX INFO: renamed from: yq */
    public int f29356yq = 1;

    /* JADX INFO: renamed from: em */
    public long f29203em = System.currentTimeMillis();

    /* JADX INFO: renamed from: if */
    public String f29234if = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: jr */
    public int f29245jr = 1;

    /* JADX INFO: renamed from: b */
    public String f29176b = "";

    /* JADX INFO: renamed from: tc */
    public boolean f29319tc = false;

    /* JADX INFO: renamed from: ls */
    public int f29257ls = -200;

    /* JADX INFO: renamed from: x */
    public int f29346x = 0;

    /* JADX INFO: renamed from: dh */
    public int f29195dh = 1;

    /* JADX INFO: renamed from: hz */
    public int f29229hz = 0;

    /* JADX INFO: renamed from: gt */
    public int f29223gt = 0;

    /* JADX INFO: renamed from: gq */
    public int f29222gq = 0;

    /* JADX INFO: renamed from: mq */
    public int f29265mq = 1;

    /* JADX INFO: renamed from: ox */
    public int f29280ox = 0;

    /* JADX INFO: renamed from: wh */
    public int f29341wh = 0;

    /* JADX INFO: renamed from: fc */
    public int f29208fc = 0;

    /* JADX INFO: renamed from: xz */
    public int f29351xz = 0;

    /* JADX INFO: renamed from: yb */
    public int f29353yb = 1;

    /* JADX INFO: renamed from: lz */
    public boolean f29259lz = false;

    /* JADX INFO: renamed from: tb */
    public int f29318tb = 1;

    /* JADX INFO: renamed from: rx */
    public float f29306rx = 100.0f;

    /* JADX INFO: renamed from: ac */
    public int f29171ac = 0;

    /* JADX INFO: renamed from: ut */
    public int f29332ut = 2;

    /* JADX INFO: renamed from: bm */
    public int f29178bm = 0;

    /* JADX INFO: renamed from: il */
    public int f29236il = 100;

    /* JADX INFO: renamed from: bh */
    public int f29177bh = 2;

    /* JADX INFO: renamed from: pb */
    public int f29283pb = 2;

    /* JADX INFO: renamed from: ln */
    public float f29256ln = 0.07f;

    /* JADX INFO: renamed from: qq */
    public float f29294qq = 0.0f;

    /* JADX INFO: renamed from: et */
    public long f29205et = 0;

    /* JADX INFO: renamed from: sv */
    public boolean f29313sv = true;

    /* JADX INFO: renamed from: zc */
    public int f29362zc = -1;

    /* JADX INFO: renamed from: de */
    public int f29192de = 0;

    /* JADX INFO: renamed from: rb */
    public int f29299rb = 0;

    /* JADX INFO: renamed from: mi */
    public long f29262mi = 0;

    /* JADX INFO: renamed from: qw */
    public int f29297qw = 0;

    /* JADX INFO: renamed from: dq */
    public List<C7099n> f29196dq = new ArrayList();

    /* JADX INFO: renamed from: cw */
    public int f29187cw = -1;

    /* JADX INFO: renamed from: az */
    public int f29175az = 1;

    /* JADX INFO: renamed from: oy */
    public int f29281oy = -1001;

    /* JADX INFO: renamed from: ll */
    public int f29255ll = 0;

    /* JADX INFO: renamed from: vf */
    public String m28425vf() {
        return this.f29301rd;
    }

    /* JADX INFO: renamed from: vf */
    public void m28475vf(String str) {
        this.f29301rd = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m28449vf(C7099n c7099n) {
        if (c7099n == null) {
            return;
        }
        if (this.f29196dq == null) {
            this.f29196dq = new ArrayList();
        }
        this.f29196dq.add(c7099n);
    }

    /* JADX INFO: renamed from: a */
    public C7099n m28116a(String str) {
        List<C7099n> list = this.f29196dq;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.f29196dq.size(); i++) {
                C7099n c7099n = this.f29196dq.get(i);
                if (c7099n != null) {
                    String strM28622vf = c7099n.m28622vf();
                    if (!TextUtils.isEmpty(strM28622vf) && strM28622vf.equals(str)) {
                        return c7099n;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: pw */
    public synchronized String m28347pw() {
        try {
            if (TextUtils.isEmpty(this.f29233ie)) {
                String strM54512ju = C11136po.m54512ju(this);
                String strMo28335p = mo28335p();
                String strMo28171dt = mo28171dt();
                if (TextUtils.isEmpty(strM54512ju)) {
                    strM54512ju = "0";
                }
                if (TextUtils.isEmpty(strMo28171dt)) {
                    strMo28171dt = "0";
                }
                if (TextUtils.isEmpty(strMo28335p)) {
                    strMo28335p = "0";
                }
                this.f29233ie = strM54512ju + "_" + strMo28335p + "_" + strMo28171dt;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29233ie;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: s_ */
    public boolean mo28378s_() {
        return this.f29271ni;
    }

    /* JADX INFO: renamed from: vf */
    public void m28478vf(boolean z) {
        this.f29271ni = z;
    }

    /* JADX INFO: renamed from: ww */
    public boolean m28497ww() {
        return this.f29187cw == 3;
    }

    /* JADX INFO: renamed from: td */
    public int m28401td() {
        return this.f29187cw;
    }

    /* JADX INFO: renamed from: vf */
    public void m28428vf(int i) {
        this.f29187cw = i;
    }

    /* JADX INFO: renamed from: yz */
    public int m28529yz() {
        return this.f29321te;
    }

    /* JADX INFO: renamed from: a */
    public void m28120a(int i) {
        this.f29321te = i;
    }

    /* JADX INFO: renamed from: t */
    public void m28391t(int i) {
        this.f29255ll = i;
    }

    /* JADX INFO: renamed from: mg */
    public int m28297mg() {
        return this.f29255ll;
    }

    /* JADX INFO: renamed from: dt */
    public void m28172dt(int i) {
        this.f29202el = i;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: mj */
    public int mo28301mj() {
        return this.f29202el;
    }

    /* JADX INFO: renamed from: gn */
    public boolean m28222gn() {
        return this.f29204eo && m28127ab();
    }

    /* JADX INFO: renamed from: a */
    public void m28124a(boolean z) {
        this.f29204eo = z;
    }

    /* JADX INFO: renamed from: i */
    public void m28236i(int i) {
        this.f29342wj = i;
    }

    /* JADX INFO: renamed from: w */
    public void m28483w(int i) {
        if (this.f29174ay == 0) {
            this.f29174ay = i;
        }
    }

    /* JADX INFO: renamed from: n */
    public int m28315n() {
        return this.f29174ay;
    }

    /* JADX INFO: renamed from: r */
    public int m28363r() {
        return this.f29342wj;
    }

    /* JADX INFO: renamed from: s */
    public boolean m28377s() {
        return m28363r() == 1;
    }

    /* JADX INFO: renamed from: mj */
    public void m28302mj(int i) {
        this.f29207fb = i;
    }

    /* JADX INFO: renamed from: xj */
    public int m28505xj() {
        return this.f29207fb;
    }

    /* JADX INFO: renamed from: fj */
    public boolean m28197fj() {
        return this.f29207fb == 1;
    }

    /* JADX INFO: renamed from: y */
    public void m28514y(int i) {
        this.f29214fx = i;
    }

    /* JADX INFO: renamed from: po */
    public int m28342po() {
        return this.f29214fx;
    }

    /* JADX INFO: renamed from: ab */
    public boolean m28127ab() {
        return m28342po() == 1;
    }

    /* JADX INFO: renamed from: g */
    public void m28210g(int i) {
        this.f29240ja = i;
    }

    /* JADX INFO: renamed from: mp */
    public int m28307mp() {
        return this.f29240ja;
    }

    /* JADX INFO: renamed from: f */
    public boolean m28191f() {
        return m28307mp() == 1;
    }

    /* JADX INFO: renamed from: m */
    public String m28294m() {
        return this.f29303rl;
    }

    /* JADX INFO: renamed from: t */
    public void m28393t(String str) {
        this.f29303rl = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m28477vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f29227hb = new C7085jq();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_template_info");
            if (jSONObjectOptJSONObject != null) {
                this.f29227hb.m28076vf(jSONObjectOptJSONObject.optString("lottie_tmp_url"));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aigc");
            if (jSONObjectOptJSONObject2 != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("bg_anim_img_android");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    this.f29227hb.m28077vf(arrayList);
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject3 != null) {
                            C7109r c7109r = new C7109r();
                            c7109r.m28761vf(jSONObjectOptJSONObject3.optInt("width"));
                            c7109r.m28753a(jSONObjectOptJSONObject3.optInt("height"));
                            c7109r.m28762vf(jSONObjectOptJSONObject3.optString("url"));
                            arrayList.add(c7109r);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("bg_videos");
                if (jSONArrayOptJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    this.f29227hb.m28073a(arrayList2);
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i2);
                        if (jSONObjectOptJSONObject4 != null) {
                            C8192dt c8192dt = new C8192dt();
                            c8192dt.setFileHash(jSONObjectOptJSONObject4.optString("file_hash"));
                            c8192dt.setResolution(jSONObjectOptJSONObject4.optString(CommonCode.MapKey.HAS_RESOLUTION));
                            c8192dt.setVideo_duration(jSONObjectOptJSONObject4.optDouble("video_duration"));
                            c8192dt.setVideo_url(jSONObjectOptJSONObject4.optString(C4594s.a.f12185b));
                            arrayList2.add(c8192dt);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public C7085jq m28270k() {
        return this.f29227hb;
    }

    /* JADX INFO: renamed from: bp */
    public boolean m28140bp() {
        return this.f29235ig;
    }

    /* JADX INFO: renamed from: t */
    public void m28395t(boolean z) {
        this.f29235ig = z;
    }

    /* JADX INFO: renamed from: oi */
    public boolean m28325oi() {
        return this.f29231ib;
    }

    /* JADX INFO: renamed from: dt */
    public void m28176dt(boolean z) {
        this.f29231ib = z;
    }

    /* JADX INFO: renamed from: sh */
    public boolean m28381sh() {
        return this.f29292qh;
    }

    /* JADX INFO: renamed from: i */
    public void m28240i(boolean z) {
        this.f29292qh = z;
    }

    /* JADX INFO: renamed from: yq */
    public String m28524yq() {
        return this.f29184cj;
    }

    /* JADX INFO: renamed from: dt */
    public void m28174dt(String str) {
        this.f29184cj = str;
    }

    /* JADX INFO: renamed from: em */
    public String m28185em() {
        return this.f29211fm;
    }

    /* JADX INFO: renamed from: i */
    public void m28238i(String str) {
        this.f29211fm = str;
    }

    /* JADX INFO: renamed from: if */
    public int m28244if() {
        return this.f29232ic;
    }

    /* JADX INFO: renamed from: fo */
    public void m28201fo(int i) {
        this.f29232ic = i;
    }

    /* JADX INFO: renamed from: jr */
    public String m28262jr() {
        return this.f29224gx;
    }

    /* JADX INFO: renamed from: w */
    public void m28485w(String str) {
        this.f29224gx = str;
    }

    /* JADX INFO: renamed from: b */
    public String m28135b() {
        return this.f29365zq;
    }

    /* JADX INFO: renamed from: mj */
    public void m28304mj(String str) {
        this.f29365zq = str;
    }

    /* JADX INFO: renamed from: w */
    public void m28487w(boolean z) {
        this.f29199ed = z;
    }

    /* JADX INFO: renamed from: o */
    public boolean m28322o() {
        return this.f29199ed;
    }

    /* JADX INFO: renamed from: a */
    public void m28123a(JSONObject jSONObject) {
        this.f29333uz = jSONObject;
    }

    /* JADX INFO: renamed from: u */
    public JSONObject m28412u() {
        return this.f29333uz;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28109vf(C7088k c7088k) {
        return c7088k != null && c7088k.m28423vc() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28101a(C7088k c7088k) {
        return c7088k != null && c7088k.m28160da() == 1;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28108t(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        return c7088k.m28539zc() == 5 || c7088k.m28539zc() == 15 || c7088k.m28539zc() == 166;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m28103dt(C7088k c7088k) {
        try {
            if (c7088k.m28256jg() != null) {
                if (c7088k.m28256jg().optInt("parent_type") == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: au */
    public long m28131au() {
        return this.f29210fk;
    }

    /* JADX INFO: renamed from: vf */
    public void m28429vf(long j) {
        this.f29210fk = j;
    }

    /* JADX INFO: renamed from: dd */
    public String m28161dd() {
        return this.f29311st;
    }

    /* JADX INFO: renamed from: y */
    public void m28516y(String str) {
        this.f29311st = str;
    }

    /* JADX INFO: renamed from: a */
    public void m28121a(long j) {
        this.f29284pe = j;
    }

    /* JADX INFO: renamed from: xp */
    public long m28509xp() {
        return this.f29284pe;
    }

    /* JADX INFO: renamed from: z */
    public void m28534z(int i) {
        this.f29252kx = i;
    }

    /* JADX INFO: renamed from: tc */
    public int m28399tc() {
        if (C7115tn.m28849dt(this)) {
            return 0;
        }
        return this.f29252kx;
    }

    /* JADX INFO: renamed from: dg */
    public C7521vf m28165dg() {
        return this.f29338vz;
    }

    /* JADX INFO: renamed from: vf */
    public void m28470vf(C7521vf c7521vf) {
        this.f29338vz = c7521vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m28474vf(C9992vf c9992vf) {
        this.f29266mr = c9992vf;
    }

    /* JADX INFO: renamed from: ls */
    public C9992vf m28290ls() {
        return this.f29266mr;
    }

    /* JADX INFO: renamed from: x */
    public String m28498x() {
        return this.f29328ud;
    }

    /* JADX INFO: renamed from: g */
    public void m28212g(String str) {
        this.f29328ud = str;
    }

    /* JADX INFO: renamed from: yf */
    public boolean m28522yf() {
        return this.f29343wm;
    }

    /* JADX INFO: renamed from: mj */
    public void m28306mj(boolean z) {
        this.f29343wm = z;
    }

    /* JADX INFO: renamed from: d */
    public String m28158d() {
        return this.f29220gm;
    }

    /* JADX INFO: renamed from: fo */
    public void m28203fo(String str) {
        this.f29220gm = str;
    }

    /* JADX INFO: renamed from: or */
    public String m28327or() {
        return this.f29325to;
    }

    /* JADX INFO: renamed from: z */
    public void m28536z(String str) {
        this.f29325to = str;
    }

    /* JADX INFO: renamed from: dh */
    public boolean m28168dh() {
        return this.f29337vi;
    }

    /* JADX INFO: renamed from: y */
    public void m28518y(boolean z) {
        this.f29337vi = z;
    }

    /* JADX INFO: renamed from: t */
    public void m28392t(long j) {
        this.f29185cm = j;
    }

    /* JADX INFO: renamed from: kn */
    public String m28274kn() {
        return this.f29200ef;
    }

    /* JADX INFO: renamed from: l */
    public void m28280l(String str) {
        this.f29200ef = str;
    }

    /* JADX INFO: renamed from: hz */
    public long m28234hz() {
        return this.f29185cm;
    }

    /* JADX INFO: renamed from: ju */
    public void m28266ju(String str) {
        this.f29215fy = str;
    }

    /* JADX INFO: renamed from: l */
    public void m28279l(int i) {
        this.f29286pr = i;
    }

    /* JADX INFO: renamed from: gt */
    public int m28224gt() {
        return this.f29286pr;
    }

    /* JADX INFO: renamed from: gq */
    public int m28223gq() {
        return this.f29283pb;
    }

    /* JADX INFO: renamed from: vf */
    public void m28426vf(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.f29283pb = 2;
        } else {
            this.f29283pb = (int) d;
        }
    }

    /* JADX INFO: renamed from: my */
    public int m28314my() {
        return this.f29177bh;
    }

    /* JADX INFO: renamed from: a */
    public void m28118a(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.f29177bh = 2;
        } else {
            this.f29177bh = (int) d;
        }
    }

    /* JADX INFO: renamed from: mq */
    public int m28310mq() {
        return this.f29209fj;
    }

    /* JADX INFO: renamed from: ju */
    public void m28265ju(int i) {
        this.f29209fj = i;
    }

    /* JADX INFO: renamed from: vc */
    public int m28423vc() {
        return this.f29351xz;
    }

    /* JADX INFO: renamed from: h */
    public void m28228h(int i) {
        this.f29351xz = i;
    }

    /* JADX INFO: renamed from: da */
    public int m28160da() {
        return this.f29208fc;
    }

    /* JADX INFO: renamed from: lg */
    public void m28285lg(int i) {
        this.f29208fc = i;
    }

    /* JADX INFO: renamed from: ox */
    public C7116u m28333ox() {
        return this.f29191dd;
    }

    /* JADX INFO: renamed from: vf */
    public void m28459vf(C7116u c7116u) {
        this.f29191dd = c7116u;
    }

    /* JADX INFO: renamed from: wh */
    public C7110s m28490wh() {
        return this.f29272nn;
    }

    /* JADX INFO: renamed from: vf */
    public void m28454vf(C7110s c7110s) {
        this.f29272nn = c7110s;
    }

    /* JADX INFO: renamed from: fc */
    public int m28194fc() {
        return this.f29229hz;
    }

    /* JADX INFO: renamed from: qa */
    public void m28353qa(int i) {
        this.f29229hz = i;
    }

    /* JADX INFO: renamed from: xz */
    public boolean m28512xz() {
        return this.f29229hz == 1;
    }

    /* JADX INFO: renamed from: ce */
    public C7073em m28146ce() {
        return this.f29323tm;
    }

    /* JADX INFO: renamed from: vf */
    public void m28438vf(C7073em c7073em) {
        this.f29323tm = c7073em;
    }

    /* JADX INFO: renamed from: sx */
    public C7084if m28387sx() {
        return this.f29237in;
    }

    /* JADX INFO: renamed from: vf */
    public void m28443vf(C7084if c7084if) {
        this.f29237in = c7084if;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: t_ */
    public String mo28396t_() {
        return this.f29322tk;
    }

    /* JADX INFO: renamed from: h */
    public void m28229h(String str) {
        this.f29322tk = str;
    }

    /* JADX INFO: renamed from: uh */
    public int m28416uh() {
        return this.f29304rm;
    }

    /* JADX INFO: renamed from: cz */
    public void m28155cz(int i) {
        this.f29304rm = i;
    }

    /* JADX INFO: renamed from: yb */
    public C7115tn m28520yb() {
        return this.f29344wq;
    }

    /* JADX INFO: renamed from: vf */
    public void m28458vf(C7115tn c7115tn) {
        this.f29344wq = c7115tn;
    }

    /* JADX INFO: renamed from: lz */
    public C7122x m28293lz() {
        return this.f29363zi;
    }

    /* JADX INFO: renamed from: vf */
    public void m28463vf(C7122x c7122x) {
        this.f29363zi = c7122x;
    }

    /* JADX INFO: renamed from: fk */
    public int m28198fk() {
        return this.f29222gq;
    }

    /* JADX INFO: renamed from: jq */
    public void m28260jq(int i) {
        this.f29222gq = i;
    }

    /* JADX INFO: renamed from: st */
    public int m28384st() {
        return this.f29362zc;
    }

    /* JADX INFO: renamed from: tn */
    public void m28408tn(int i) {
        this.f29362zc = i;
    }

    /* JADX INFO: renamed from: ud */
    public int m28415ud() {
        return this.f29223gt;
    }

    /* JADX INFO: renamed from: c */
    public void m28144c(int i) {
        this.f29223gt = i;
    }

    /* JADX INFO: renamed from: wm */
    public int m28493wm() {
        return this.f29195dh;
    }

    /* JADX INFO: renamed from: ot */
    public void m28331ot(int i) {
        this.f29195dh = i;
    }

    /* JADX INFO: renamed from: gm */
    public int m28219gm() {
        if (m28183ej() != 100.0f || C7084if.m28061vf(this) == 2) {
            return 0;
        }
        return this.f29346x;
    }

    /* JADX INFO: renamed from: cp */
    public void m28152cp(int i) {
        this.f29346x = i;
    }

    /* JADX INFO: renamed from: fy */
    public C7762a m28208fy() {
        return this.f29354yf;
    }

    /* JADX INFO: renamed from: vf */
    public void m28471vf(C7762a c7762a) {
        if (c7762a == null) {
            C7762a c7762a2 = this.f29354yf;
            if (c7762a2 != null) {
                this.f29354yf = new C7112t(c7762a2);
                return;
            }
            return;
        }
        this.f29354yf = c7762a;
    }

    /* JADX INFO: renamed from: ef */
    public int m28182ef() {
        return this.f29189d;
    }

    /* JADX INFO: renamed from: p */
    public void m28336p(int i) {
        this.f29189d = i;
    }

    /* JADX INFO: renamed from: cm */
    public int m28150cm() {
        return this.f29277or;
    }

    /* JADX INFO: renamed from: e */
    public void m28179e(int i) {
        this.f29277or = i;
    }

    /* JADX INFO: renamed from: to */
    public int m28410to() {
        return this.f29257ls;
    }

    /* JADX INFO: renamed from: pw */
    public void m28348pw(int i) {
        this.f29257ls = i;
    }

    /* JADX INFO: renamed from: vi */
    public int m28479vi() {
        return this.f29265mq;
    }

    /* JADX INFO: renamed from: ww */
    public void m28495ww(int i) {
        this.f29265mq = i;
    }

    /* JADX INFO: renamed from: jl */
    public int m28257jl() {
        return this.f29190da;
    }

    /* JADX INFO: renamed from: td */
    public void m28402td(int i) {
        this.f29190da = i;
    }

    /* JADX INFO: renamed from: yz */
    public void m28530yz(int i) {
        this.f29353yb = i;
    }

    /* JADX INFO: renamed from: kd */
    public int m28272kd() {
        return this.f29353yb;
    }

    /* JADX INFO: renamed from: uj */
    public int m28417uj() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 1;
        }
        return c7066d.m27719vf();
    }

    /* JADX INFO: renamed from: tb */
    public String m28398tb() {
        C7066d c7066d = this.f29329uh;
        return c7066d == null ? "" : c7066d.m27682a();
    }

    /* JADX INFO: renamed from: rx */
    public boolean m28374rx() {
        C7066d c7066d = this.f29329uh;
        return c7066d == null || c7066d.m27717t();
    }

    /* JADX INFO: renamed from: bt */
    public int m28141bt() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 50;
        }
        return c7066d.m27690dt();
    }

    /* JADX INFO: renamed from: ac */
    public int m28128ac() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 236;
        }
        return c7066d.m27699i();
    }

    /* JADX INFO: renamed from: ut */
    public int m28419ut() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 82;
        }
        return c7066d.m27725w();
    }

    /* JADX INFO: renamed from: bm */
    public int m28138bm() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 56;
        }
        return c7066d.m27708mj();
    }

    /* JADX INFO: renamed from: il */
    public int m28247il() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 0;
        }
        return c7066d.m27695g();
    }

    /* JADX INFO: renamed from: mv */
    public String m28313mv() {
        C7066d c7066d = this.f29329uh;
        return c7066d == null ? "#008DEA" : c7066d.m27693fo();
    }

    /* JADX INFO: renamed from: jw */
    public String m28269jw() {
        C7066d c7066d = this.f29329uh;
        return c7066d == null ? "点击查看" : c7066d.m27729z();
    }

    /* JADX INFO: renamed from: we */
    public int m28489we() {
        C7066d c7066d = this.f29329uh;
        if (c7066d == null) {
            return 0;
        }
        return c7066d.m27727y();
    }

    /* JADX INFO: renamed from: bh */
    public int m28137bh() {
        return this.f29289q;
    }

    /* JADX INFO: renamed from: mg */
    public void m28298mg(int i) {
        this.f29289q = i;
    }

    /* JADX INFO: renamed from: pb */
    public int m28338pb() {
        return this.f29359yw;
    }

    /* JADX INFO: renamed from: gn */
    public void m28220gn(int i) {
        this.f29359yw = i;
    }

    /* JADX INFO: renamed from: ag */
    public C7066d.a m28129ag() {
        C7066d c7066d = this.f29329uh;
        if (c7066d != null) {
            return c7066d.m27704l();
        }
        return null;
    }

    /* JADX INFO: renamed from: lw */
    public C7066d.a m28292lw() {
        C7066d c7066d = this.f29329uh;
        if (c7066d != null) {
            return c7066d.m27702ju();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public C7066d.vf m28421v() {
        C7066d c7066d = this.f29329uh;
        if (c7066d != null) {
            return c7066d.m27697h();
        }
        return null;
    }

    /* JADX INFO: renamed from: aw */
    private float m28102aw() {
        if (this.f29329uh == null) {
            return 5.0f;
        }
        return r0.m27706lg();
    }

    /* JADX INFO: renamed from: hu */
    public int m28233hu() {
        C7070dh c7070dh = this.f29172ag;
        if (c7070dh == null) {
            return 2;
        }
        return c7070dh.m27767vf();
    }

    /* JADX INFO: renamed from: q */
    public int m28350q() {
        C7070dh c7070dh = this.f29172ag;
        if (c7070dh == null) {
            return 16;
        }
        return c7070dh.m27759a();
    }

    /* JADX INFO: renamed from: yw */
    public int m28528yw() {
        C7070dh c7070dh = this.f29172ag;
        if (c7070dh == null) {
            return 30;
        }
        return c7070dh.m27765t();
    }

    /* JADX INFO: renamed from: ln */
    public int m28289ln() {
        C7126yf c7126yf = this.f29317ta;
        if (c7126yf == null) {
            return 0;
        }
        return c7126yf.m29105vf();
    }

    /* JADX INFO: renamed from: qq */
    public int m28359qq() {
        C7126yf c7126yf = this.f29317ta;
        if (c7126yf == null) {
            return 90;
        }
        return c7126yf.m29101a();
    }

    /* JADX INFO: renamed from: ta */
    public int m28397ta() {
        C7126yf c7126yf = this.f29317ta;
        if (c7126yf == null) {
            return 90;
        }
        return c7126yf.m29103t();
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: u_ */
    public C7063c mo28414u_() {
        return this.f29327u;
    }

    /* JADX INFO: renamed from: vf */
    public void m28432vf(C7063c c7063c) {
        this.f29327u = c7063c;
    }

    /* JADX INFO: renamed from: gz */
    public JSONObject m28226gz() {
        return this.f29310sm;
    }

    /* JADX INFO: renamed from: t */
    public void m28394t(JSONObject jSONObject) {
        this.f29310sm = jSONObject;
    }

    /* JADX INFO: renamed from: rp */
    public C7066d m28373rp() {
        return this.f29329uh;
    }

    /* JADX INFO: renamed from: vf */
    public void m28435vf(C7066d c7066d) {
        this.f29329uh = c7066d;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: jq */
    public C7119w mo28259jq() {
        return this.f29309sl;
    }

    /* JADX INFO: renamed from: vf */
    public void m28460vf(C7119w c7119w) {
        this.f29309sl = c7119w;
    }

    /* JADX INFO: renamed from: qr */
    public String m28360qr() {
        return this.f29287pv;
    }

    /* JADX INFO: renamed from: lg */
    public void m28286lg(String str) {
        this.f29287pv = str;
    }

    /* JADX INFO: renamed from: zn */
    public int m28541zn() {
        return this.f29302rj;
    }

    /* JADX INFO: renamed from: n */
    public void m28316n(int i) {
        this.f29302rj = i;
    }

    /* JADX INFO: renamed from: yk */
    public int m28523yk() {
        return this.f29267mu;
    }

    /* JADX INFO: renamed from: r */
    public void m28364r(int i) {
        if (i != 1) {
            i = 0;
        }
        this.f29267mu = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28451vf(C7104ox c7104ox) {
        this.f29285po = c7104ox;
    }

    /* JADX INFO: renamed from: xd */
    public C7104ox m28502xd() {
        return this.f29285po;
    }

    /* JADX INFO: renamed from: gg */
    public int m28217gg() {
        return this.f29170ab;
    }

    /* JADX INFO: renamed from: s */
    public void m28375s(int i) {
        this.f29170ab = i;
    }

    /* JADX INFO: renamed from: sz */
    public int m28388sz() {
        int i = this.f29308sh;
        if (i != -1) {
            return i;
        }
        if (C11136po.m54586z(this) == 7) {
            return 0;
        }
        return (C11136po.m54586z(this) == 8 && m28183ej() == 100.0f) ? 0 : 1;
    }

    /* JADX INFO: renamed from: xj */
    public void m28506xj(int i) {
        this.f29308sh = i;
    }

    /* JADX INFO: renamed from: xq */
    public boolean m28511xq() {
        return this.f29356yq == 1;
    }

    /* JADX INFO: renamed from: j */
    public int m28253j() {
        return this.f29356yq;
    }

    /* JADX INFO: renamed from: fj */
    public void m28195fj(int i) {
        this.f29356yq = i;
    }

    /* JADX INFO: renamed from: pe */
    public String m28340pe() {
        return this.f29360yz;
    }

    /* JADX INFO: renamed from: qa */
    public void m28354qa(String str) {
        this.f29360yz = str;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: g */
    public int mo28209g() {
        return this.f29230i;
    }

    /* JADX INFO: renamed from: po */
    public void m28343po(int i) {
        this.f29230i = i;
    }

    /* JADX INFO: renamed from: in */
    public int m28248in() {
        return this.f29339w;
    }

    /* JADX INFO: renamed from: ab */
    public void m28125ab(int i) {
        this.f29339w = i;
    }

    /* JADX INFO: renamed from: tm */
    public C7113tc m28406tm() {
        return this.f29263mj;
    }

    /* JADX INFO: renamed from: wq */
    public int m28494wq() {
        if (m28406tm() != null) {
            return m28406tm().m28832a();
        }
        return -1;
    }

    /* JADX INFO: renamed from: zi */
    public boolean m28540zi() {
        boolean z = m28406tm() != null && m28406tm().m28834vf();
        return (z && m28248in() == 4) ? m28494wq() >= 0 : z;
    }

    /* JADX INFO: renamed from: vf */
    public void m28456vf(C7113tc c7113tc) {
        this.f29263mj = c7113tc;
    }

    /* JADX INFO: renamed from: su */
    public C7109r m28385su() {
        return this.f29352y;
    }

    /* JADX INFO: renamed from: vf */
    public void m28453vf(C7109r c7109r) {
        this.f29352y = c7109r;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: a */
    public String mo28117a() {
        if (m28385su() != null) {
            return m28385su().m28759vf();
        }
        return "";
    }

    @Override // com.byazt.uwb.InterfaceC10278fo, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: y */
    public String mo28513y() {
        return this.f29216g;
    }

    /* JADX INFO: renamed from: cz */
    public void m28156cz(String str) {
        this.f29216g = str;
    }

    /* JADX INFO: renamed from: gb */
    public int m28215gb() {
        return this.f29212fo;
    }

    /* JADX INFO: renamed from: mp */
    public void m28308mp(int i) {
        this.f29212fo = i;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: t */
    public String mo28389t() {
        return this.f29361z;
    }

    /* JADX INFO: renamed from: jq */
    public void m28261jq(String str) {
        this.f29361z = str;
    }

    /* JADX INFO: renamed from: ir */
    public JSONObject m28249ir() {
        return this.f29253l;
    }

    /* JADX INFO: renamed from: dt */
    public void m28175dt(JSONObject jSONObject) {
        this.f29253l = jSONObject;
    }

    /* JADX INFO: renamed from: sl */
    public JSONObject m28382sl() {
        return this.f29246ju;
    }

    /* JADX INFO: renamed from: i */
    public void m28239i(JSONObject jSONObject) {
        this.f29246ju = jSONObject;
    }

    /* JADX INFO: renamed from: pv */
    public List<C7109r> m28346pv() {
        return this.f29226h;
    }

    /* JADX INFO: renamed from: a */
    public void m28122a(C7109r c7109r) {
        this.f29226h.add(c7109r);
    }

    /* JADX INFO: renamed from: rj */
    public String m28370rj() {
        return this.f29254lg;
    }

    /* JADX INFO: renamed from: tn */
    public void m28409tn(String str) {
        this.f29254lg = str;
    }

    /* JADX INFO: renamed from: mu */
    public List<String> m28312mu() {
        return this.f29290qa;
    }

    /* JADX INFO: renamed from: qb */
    public List<String> m28356qb() {
        return this.f29188cz;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: v_ */
    public String mo28422v_() {
        return this.f29244jq;
    }

    /* JADX INFO: renamed from: c */
    public void m28145c(String str) {
        this.f29244jq = str;
    }

    /* JADX INFO: renamed from: et */
    public long m28188et() {
        return this.f29324tn;
    }

    /* JADX INFO: renamed from: dt */
    public void m28173dt(long j) {
        this.f29324tn = j;
    }

    /* JADX INFO: renamed from: pr */
    public String m28345pr() {
        return this.f29181c;
    }

    /* JADX INFO: renamed from: ot */
    public void m28332ot(String str) {
        this.f29181c = str;
    }

    /* JADX INFO: renamed from: yr */
    public String m28526yr() {
        return this.f29279ot;
    }

    /* JADX INFO: renamed from: cp */
    public void m28153cp(String str) {
        this.f29279ot = str;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: dt */
    public String mo28171dt() {
        return this.f29186cp;
    }

    /* JADX INFO: renamed from: p */
    public void m28337p(String str) {
        this.f29186cp = str;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: lg */
    public C7083i mo28284lg() {
        return this.f29198e;
    }

    /* JADX INFO: renamed from: vf */
    public void m28442vf(C7083i c7083i) {
        this.f29198e = c7083i;
    }

    /* JADX INFO: renamed from: sv */
    public C7103ot m28386sv() {
        return this.f29288pw;
    }

    /* JADX INFO: renamed from: vf */
    public void m28450vf(C7103ot c7103ot) {
        this.f29288pw = c7103ot;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: h */
    public C7065cz mo28227h() {
        return this.f29345ww;
    }

    /* JADX INFO: renamed from: vf */
    public void m28434vf(C7065cz c7065cz) {
        this.f29345ww = c7065cz;
    }

    @Override // com.byazt.uwb.InterfaceC10278fo, com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: w_ */
    public String mo28488w_() {
        return this.f29261mg;
    }

    /* JADX INFO: renamed from: e */
    public void m28180e(String str) {
        this.f29261mg = str;
    }

    /* JADX INFO: renamed from: sm */
    public int m28383sm() {
        return this.f29182ce;
    }

    /* JADX INFO: renamed from: f */
    public void m28189f(int i) {
        this.f29182ce = i;
    }

    /* JADX INFO: renamed from: rl */
    public int m28371rl() {
        return this.f29314sx;
    }

    /* JADX INFO: renamed from: m */
    public void m28295m(int i) {
        this.f29314sx = Math.max(0, i);
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cp */
    public String mo28151cp() {
        return this.f29270n;
    }

    /* JADX INFO: renamed from: pw */
    public void m28349pw(String str) {
        this.f29270n = str;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: p */
    public String mo28335p() {
        return this.f29282p;
    }

    /* JADX INFO: renamed from: ww */
    public void m28496ww(String str) {
        this.f29282p = str;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: q_ */
    public JSONObject mo28351q_() {
        if (this.f29221gn == null) {
            try {
                if (!TextUtils.isEmpty(this.f29261mg)) {
                    this.f29221gn = new JSONObject(this.f29261mg);
                }
            } catch (JSONException unused) {
            }
        }
        return this.f29221gn;
    }

    /* JADX INFO: renamed from: qt */
    public String m28361qt() {
        try {
            return mo28351q_().optString("convert_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: zc */
    public int m28539zc() {
        return this.f29320td;
    }

    /* JADX INFO: renamed from: k */
    public void m28271k(int i) {
        this.f29320td = i;
    }

    /* JADX INFO: renamed from: ty */
    public long m28411ty() {
        return this.f29298r;
    }

    /* JADX INFO: renamed from: i */
    public void m28237i(long j) {
        this.f29298r = j;
    }

    /* JADX INFO: renamed from: fm */
    public long m28199fm() {
        return this.f29307s;
    }

    /* JADX INFO: renamed from: w */
    public void m28484w(long j) {
        this.f29307s = j;
    }

    /* JADX INFO: renamed from: ic */
    public int m28242ic() {
        return this.f29348xj;
    }

    /* JADX INFO: renamed from: bp */
    public void m28139bp(int i) {
        this.f29348xj = i;
    }

    /* JADX INFO: renamed from: gx */
    public boolean m28225gx() {
        return this.f29264mp;
    }

    /* JADX INFO: renamed from: g */
    public void m28214g(boolean z) {
        this.f29264mp = z;
    }

    /* JADX INFO: renamed from: zq */
    public boolean m28542zq() {
        return this.f29206f;
    }

    /* JADX INFO: renamed from: fo */
    public void m28205fo(boolean z) {
        this.f29206f = z;
    }

    /* JADX INFO: renamed from: ed */
    public long m28181ed() {
        return this.f29203em;
    }

    /* JADX INFO: renamed from: mj */
    public void m28303mj(long j) {
        this.f29203em = j;
    }

    /* JADX INFO: renamed from: uz */
    public String m28420uz() {
        return this.f29234if;
    }

    /* JADX INFO: renamed from: td */
    public void m28403td(String str) {
        this.f29234if = str;
    }

    /* JADX INFO: renamed from: oi */
    public void m28324oi(int i) {
        this.f29245jr = i;
    }

    /* JADX INFO: renamed from: cj */
    public int m28149cj() {
        return this.f29245jr;
    }

    /* JADX INFO: renamed from: yz */
    public void m28531yz(String str) {
        this.f29176b = str;
    }

    /* JADX INFO: renamed from: qm */
    public String m28358qm() {
        return this.f29176b;
    }

    /* JADX INFO: renamed from: nx */
    public boolean m28320nx() {
        return (TextUtils.isEmpty(C11136po.m54512ju(this)) || TextUtils.isEmpty(this.f29176b) || C11136po.m54512ju(this).contains(this.f29176b)) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public int m28532z(boolean z) {
        if (this.f29206f || z) {
            return m28106lm();
        }
        return 102;
    }

    /* JADX INFO: renamed from: lm */
    private int m28106lm() {
        return this.f29260m;
    }

    /* JADX INFO: renamed from: sh */
    public void m28380sh(int i) {
        int i2 = this.f29260m;
        if (i2 == 100 || i2 == 102) {
            this.f29260m = i;
        }
    }

    /* JADX INFO: renamed from: rc */
    public long m28367rc() {
        return this.f29248k;
    }

    /* JADX INFO: renamed from: y */
    public void m28515y(long j) {
        this.f29248k = j;
    }

    /* JADX INFO: renamed from: de */
    public long m28163de() {
        return this.f29179bp;
    }

    /* JADX INFO: renamed from: g */
    public void m28211g(long j) {
        this.f29179bp = j;
    }

    /* JADX INFO: renamed from: zv */
    public long m28543zv() {
        return this.f29275oi;
    }

    /* JADX INFO: renamed from: fo */
    public void m28202fo(long j) {
        this.f29275oi = j;
    }

    /* JADX INFO: renamed from: tk */
    public boolean m28405tk() {
        return this.f29274o;
    }

    /* JADX INFO: renamed from: l */
    public void m28282l(boolean z) {
        this.f29274o = z;
    }

    /* JADX INFO: renamed from: rm */
    public Map<String, Object> m28372rm() {
        return this.f29173au;
    }

    /* JADX INFO: renamed from: vf */
    public void m28476vf(Map<String, Object> map) {
        this.f29173au = map;
    }

    /* JADX INFO: renamed from: jg */
    public JSONObject m28256jg() {
        return this.f29269my;
    }

    /* JADX INFO: renamed from: w */
    public void m28486w(JSONObject jSONObject) {
        this.f29269my = jSONObject;
    }

    /* JADX INFO: renamed from: df */
    public JSONObject m28164df() {
        return this.f29335vc;
    }

    /* JADX INFO: renamed from: mj */
    public void m28305mj(JSONObject jSONObject) {
        this.f29335vc = jSONObject;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: e */
    public String mo28178e() {
        return this.f29251kn;
    }

    /* JADX INFO: renamed from: mg */
    public void m28299mg(String str) {
        this.f29251kn = str;
    }

    /* JADX INFO: renamed from: us */
    public int m28418us() {
        return this.f29280ox;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: x_ */
    public boolean mo28500x_() {
        return m28418us() == 1;
    }

    /* JADX INFO: renamed from: yq */
    public void m28525yq(int i) {
        this.f29280ox = i;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cz */
    public boolean mo28157cz() {
        return m28329os() == 1;
    }

    /* JADX INFO: renamed from: os */
    public int m28329os() {
        return this.f29341wh;
    }

    /* JADX INFO: renamed from: em */
    public void m28186em(int i) {
        this.f29341wh = i;
    }

    /* JADX INFO: renamed from: jc */
    public String m28255jc() {
        return this.f29169a;
    }

    /* JADX INFO: renamed from: gn */
    public void m28221gn(String str) {
        this.f29169a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m28473vf(C9321a c9321a) {
        this.f29197dt = c9321a;
    }

    /* JADX INFO: renamed from: nn */
    public C9321a m28319nn() {
        C7884a.m34859vf();
        return this.f29197dt;
    }

    /* JADX INFO: renamed from: gd */
    public C7127yq m28216gd() {
        return this.f29268mv;
    }

    /* JADX INFO: renamed from: vf */
    public void m28467vf(C7127yq c7127yq) {
        this.f29268mv = c7127yq;
    }

    /* JADX INFO: renamed from: rb */
    public C7075fj m28366rb() {
        return this.f29312su;
    }

    /* JADX INFO: renamed from: vf */
    public void m28440vf(C7075fj c7075fj) {
        this.f29312su = c7075fj;
    }

    /* JADX INFO: renamed from: ig */
    public String m28246ig() {
        return this.f29249kd;
    }

    /* JADX INFO: renamed from: n */
    public void m28317n(String str) {
        this.f29249kd = str;
    }

    /* JADX INFO: renamed from: ib */
    public boolean m28241ib() {
        return m28357qh() != 1;
    }

    /* JADX INFO: renamed from: qh */
    public int m28357qh() {
        return this.f29330uj;
    }

    /* JADX INFO: renamed from: if */
    public void m28245if(int i) {
        this.f29330uj = i;
    }

    /* JADX INFO: renamed from: mi */
    public String m28300mi() {
        return this.f29243jl;
    }

    /* JADX INFO: renamed from: r */
    public void m28365r(String str) {
        this.f29243jl = str;
    }

    /* JADX INFO: renamed from: qw */
    public int m28362qw() {
        if (this.f29318tb != 2) {
            this.f29318tb = 1;
        }
        return this.f29318tb;
    }

    /* JADX INFO: renamed from: jr */
    public void m28263jr(int i) {
        this.f29318tb = i;
    }

    /* JADX INFO: renamed from: ej */
    public float m28183ej() {
        if (this.f29306rx <= 0.0f) {
            this.f29306rx = 100.0f;
        }
        return (this.f29306rx * 1000.0f) / 1000.0f;
    }

    /* JADX INFO: renamed from: s */
    public void m28376s(String str) {
        this.f29291qb = str;
    }

    /* JADX INFO: renamed from: yu */
    public String m28527yu() {
        return this.f29291qb;
    }

    /* JADX INFO: renamed from: z */
    public void m28535z(long j) {
        if (j != 0) {
            this.f29205et = j;
        } else {
            this.f29205et = System.currentTimeMillis() / 1000;
        }
    }

    /* JADX INFO: renamed from: kl */
    public long m28273kl() {
        return this.f29205et;
    }

    /* JADX INFO: renamed from: vf */
    public void m28427vf(float f) {
        this.f29306rx = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7088k c7088k = (C7088k) obj;
            if (this.f29186cp.equals(c7088k.f29186cp) && this.f29261mg.equals(c7088k.f29261mg)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f29186cp.hashCode() * 31) + this.f29261mg.hashCode();
    }

    /* JADX INFO: renamed from: hb */
    public boolean m28231hb() {
        if (C10554vf.m51549vf(this)) {
            return true;
        }
        if (this.f29226h.isEmpty()) {
            return false;
        }
        if (this.f29320td == 4 && this.f29226h.size() < 3) {
            return false;
        }
        Iterator<C7109r> it = this.f29226h.iterator();
        while (it.hasNext()) {
            if (!it.next().m28756i()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: wj */
    public boolean m28492wj() {
        if (m28319nn() != null) {
            return m28319nn().m44047w();
        }
        return false;
    }

    /* JADX INFO: renamed from: fb */
    public int m28193fb() {
        return this.f29258lw;
    }

    /* JADX INFO: renamed from: b */
    public void m28136b(int i) {
        if (i < 12) {
            i = 12;
        }
        if (i > 20) {
            i = 20;
        }
        this.f29258lw = i;
    }

    /* JADX INFO: renamed from: fx */
    public int m28207fx() {
        return this.f29334v;
    }

    /* JADX INFO: renamed from: o */
    public void m28321o(int i) {
        if (i < 0 || i > 180) {
            this.f29334v = 50;
        } else {
            this.f29334v = i;
        }
    }

    /* JADX INFO: renamed from: ja */
    public boolean m28254ja() {
        int iM54483cz = C11136po.m54483cz(this);
        return iM54483cz == 3 || iM54483cz == 6;
    }

    /* JADX INFO: renamed from: te */
    public String m28404te() {
        if (!TextUtils.isEmpty(this.f29180bt)) {
            this.f29180bt = this.f29180bt.trim();
        }
        return this.f29180bt;
    }

    /* JADX INFO: renamed from: xj */
    public void m28507xj(String str) {
        this.f29180bt = str;
    }

    /* JADX INFO: renamed from: ni */
    public int m28318ni() {
        return this.f29171ac;
    }

    /* JADX INFO: renamed from: u */
    public void m28413u(int i) {
        this.f29171ac = i;
    }

    /* JADX INFO: renamed from: dq */
    public int m28170dq() {
        return this.f29236il;
    }

    /* JADX INFO: renamed from: au */
    public void m28132au(int i) {
        if (i < 0 || i > 100) {
            return;
        }
        this.f29236il = i;
    }

    /* JADX INFO: renamed from: ie */
    public JSONObject m28243ie() {
        return this.f29300rc;
    }

    /* JADX INFO: renamed from: y */
    public void m28517y(JSONObject jSONObject) {
        this.f29300rc = jSONObject;
    }

    /* JADX INFO: renamed from: cw */
    public C7107pw m28154cw() {
        return this.f29293qm;
    }

    /* JADX INFO: renamed from: rd */
    public C7121ww m28368rd() {
        return this.f29273nx;
    }

    /* JADX INFO: renamed from: vf */
    public void m28452vf(C7107pw c7107pw) {
        this.f29293qm = c7107pw;
        if (c7107pw != null) {
            String strM28739a = c7107pw.m28739a();
            String strM28741t = this.f29293qm.m28741t();
            if (TextUtils.isEmpty(strM28739a)) {
                return;
            }
            C9488fo.m45374vf(strM28739a, strM28741t, (InterfaceC9492t) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28462vf(C7121ww c7121ww) {
        this.f29273nx = c7121ww;
    }

    /* JADX INFO: renamed from: om */
    public int m28326om() {
        return C7115tn.m28850fo(this);
    }

    /* JADX INFO: renamed from: az */
    public int m28134az() {
        JSONObject jSONObject = this.f29253l;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: fw */
    public C7061b m28206fw() {
        return this.f29247jw;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: y_ */
    public boolean mo28519y_() {
        return m28206fw() != null;
    }

    /* JADX INFO: renamed from: vf */
    public void m28431vf(C7061b c7061b) {
        this.f29247jw = c7061b;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: z_ */
    public boolean mo28538z_() {
        C7061b c7061b = this.f29247jw;
        return c7061b != null && c7061b.m27610vf();
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: w */
    public int mo28482w() {
        if (mo28414u_() != null) {
            return mo28414u_().m27646dt();
        }
        return -1;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: c */
    public C7059ab mo28143c() {
        return this.f29340we;
    }

    /* JADX INFO: renamed from: vf */
    public void m28430vf(C7059ab c7059ab) {
        this.f29340we = c7059ab;
    }

    /* JADX INFO: renamed from: oy */
    public float m28334oy() {
        float f = this.f29256ln;
        if (f < 0.07f || f > 0.175f) {
            this.f29256ln = 0.07f;
        }
        return this.f29256ln;
    }

    /* JADX INFO: renamed from: a */
    public void m28119a(float f) {
        this.f29256ln = f;
    }

    /* JADX INFO: renamed from: eo */
    public float m28187eo() {
        float f = this.f29294qq;
        if (f < 0.0f || f > 50.0f) {
            this.f29294qq = 0.0f;
        }
        return this.f29294qq;
    }

    /* JADX INFO: renamed from: t */
    public void m28390t(float f) {
        this.f29294qq = f;
    }

    @Override // com.byazt.uwb.InterfaceC10278fo
    /* JADX INFO: renamed from: A_ */
    public C7120wh mo28112A_() {
        return this.f29336vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m28461vf(C7120wh c7120wh) {
        this.f29336vf = c7120wh;
    }

    /* JADX INFO: renamed from: fj */
    public void m28196fj(String str) {
        this.f29316t = str;
    }

    /* JADX INFO: renamed from: el */
    public String m28184el() {
        if (TextUtils.isEmpty(this.f29316t)) {
            return C10735vf.m52728t();
        }
        return this.f29316t;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ll */
    public JSONObject m28288ll() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s_sig_ts", m28527yu());
            jSONObject.put("ad_rec_stamp", m28273kl());
            jSONObject.put("interaction_type", mo28209g());
            jSONObject.put("target_url", mo28513y());
            jSONObject.put("use_sdk_player", m28160da());
            jSONObject.put("use_media_video_player", m28423vc());
            jSONObject.put("landing_scroll_percentage", m28215gb());
            jSONObject.put("gecko_id", mo28389t());
            jSONObject.put("extension", m28249ir());
            jSONObject.put("overlay", m28382sl());
            jSONObject.put(MediationConstant.EXTRA_ADID, mo28171dt());
            jSONObject.put("source", m28340pe());
            jSONObject.put("package_name", m28255jc());
            jSONObject.put("screenshot", m28225gx());
            jSONObject.put("play_bar_style", m28219gm());
            jSONObject.put("play_bar_show_time", m28410to());
            jSONObject.put("if_block_lp", m28194fc());
            jSONObject.put("cache_sort", m28479vi());
            jSONObject.put("if_sp_cache", m28257jl());
            jSONObject.put("splash_timeout_stage", m28272kd());
            jSONObject.put("is_cache", m28542zq());
            jSONObject.put("cache_type", m28106lm());
            C11104t.m54146vf(this, jSONObject, true);
            jSONObject.putOpt("applist_info", m28283lf());
            jSONObject.put("meta_hashcode", m28315n());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", m28314my());
            jSONObject2.put("other", m28223gq());
            jSONObject.put("set_click_type", jSONObject2);
            C7109r c7109rM28385su = m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", c7109rM28385su.m28759vf());
                jSONObject3.put("height", c7109rM28385su.m28758t());
                jSONObject3.put("width", c7109rM28385su.m28752a());
                jSONObject.put(RemoteMessageConst.Notification.ICON, jSONObject3);
            }
            Object objM28256jg = m28256jg();
            if (objM28256jg != null) {
                jSONObject.put("session_params", objM28256jg);
            }
            Object objM28164df = m28164df();
            if (objM28164df != null) {
                jSONObject.put("cache_control", objM28164df);
            }
            C7762a c7762aM28208fy = m28208fy();
            if (c7762aM28208fy != null) {
                jSONObject.put("adslot", C11149yz.m54702vf(c7762aM28208fy));
            }
            List<C7109r> listM28346pv = m28346pv();
            if (listM28346pv != null) {
                JSONArray jSONArray = new JSONArray();
                for (C7109r c7109r : listM28346pv) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("url", c7109r.m28759vf());
                    jSONObject4.put("height", c7109r.m28758t());
                    jSONObject4.put("width", c7109r.m28752a());
                    jSONObject4.put("image_preview", c7109r.m28764w());
                    jSONObject4.put("image_key", c7109r.m28757mj());
                    jSONArray.put(jSONObject4);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listM28312mu = m28312mu();
            if (listM28312mu != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listM28312mu.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listM28356qb = m28356qb();
            if (listM28356qb != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listM28356qb.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            jSONObject.put("phone_num", m28370rj());
            jSONObject.put("title", mo28422v_());
            jSONObject.put("download_num", m28188et());
            jSONObject.put("description", m28345pr());
            jSONObject.put("ext", mo28488w_());
            jSONObject.put("req_id", mo28151cp());
            jSONObject.put("image_mode", m28539zc());
            jSONObject.put("intercept_flag", m28182ef());
            jSONObject.put("web_inspector", m28150cm());
            jSONObject.put("button_text", m28526yr());
            jSONObject.put("ad_logo", m28493wm());
            jSONObject.put("video_adaptation", m28415ud());
            jSONObject.put("feed_video_opentype", m28198fk());
            jSONObject.put("feed_reward_type", m28384st());
            jSONObject.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, m28362qw());
            jSONObject.put("aspect_ratio", m28183ej());
            jSONObject.put("aspect_margin", m28334oy());
            jSONObject.put("corner_radius", m28187eo());
            C7083i c7083iMo28284lg = mo28284lg();
            if (c7083iMo28284lg != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("app_name", c7083iMo28284lg.m28041t());
                jSONObject5.put("package_name", c7083iMo28284lg.m28037dt());
                jSONObject5.put("download_url", c7083iMo28284lg.m28034a());
                jSONObject5.put("score", c7083iMo28284lg.m28039i());
                str = "height";
                try {
                    jSONObject5.put("comment_num", c7083iMo28284lg.m28047w());
                    jSONObject5.put("quick_app_url", c7083iMo28284lg.m28044vf());
                    jSONObject5.put("app_size", c7083iMo28284lg.m28040mj());
                    jSONObject.put("app", jSONObject5);
                } catch (Exception unused) {
                }
            } else {
                str = "height";
            }
            C7103ot c7103otM28386sv = m28386sv();
            if (c7103otM28386sv != null) {
                jSONObject.put("download_sdk_conf", c7103otM28386sv.m28706t());
            }
            if (m28333ox() != null) {
                m28333ox().m28906a(jSONObject);
            }
            if (m28218gk() != null) {
                m28218gk().m28095vf(jSONObject);
            }
            if (mo28227h() != null) {
                mo28227h().m27674vf(jSONObject);
            }
            if (m28319nn() != null) {
                m28319nn().m44046vf(jSONObject);
            }
            if (m28387sx() != null) {
                m28387sx().m28071a(jSONObject);
            }
            if (m28146ce() != null) {
                m28146ce().m27825vf(jSONObject);
            }
            if (m28520yb() != null) {
                m28520yb().m28865vf(jSONObject);
            }
            if (m28216gd() != null) {
                m28216gd().m29116vf(jSONObject);
            }
            if (m28293lz() != null) {
                m28293lz().m28989vf(jSONObject);
            }
            if (m28366rb() != null) {
                m28366rb().m27851vf(jSONObject);
            }
            if (m28206fw() != null) {
                m28206fw().m27609vf(jSONObject);
            }
            if (m28490wh() != null) {
                m28490wh().m28802a(jSONObject);
            }
            jSONObject.put("count_down", m28242ic());
            jSONObject.put("expiration_time", m28411ty());
            jSONObject.put("client_expiration_time", m28411ty());
            jSONObject.put("_child_metas", m28501xc());
            jSONObject.put("_meta_life_record", m28192fa().m27616vf());
            jSONObject.put("src_req_id", m28358qm());
            jSONObject.put("player_type", m28133ay());
            jSONObject.put("video_encode_type", m28217gg());
            jSONObject.put("feed_video_finish_type", m28310mq());
            jSONObject.put("video_voice_control", m28388sz());
            jSONObject.put("if_show_win", m28253j());
            if (m28502xd() != null) {
                m28502xd().m28730vf(jSONObject);
            }
            if (mo28414u_() != null) {
                mo28414u_().m27651vf(jSONObject);
            }
            jSONObject.put("if_both_open", m28418us());
            jSONObject.put("if_double_deeplink", m28329os());
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("splash_clickarea", m28417uj());
            jSONObject6.put("splash_clicktext", m28398tb());
            jSONObject6.put("area_height", m28141bt());
            jSONObject6.put("area_width", m28128ac());
            jSONObject6.put("area_blank_height", m28419ut());
            jSONObject6.put("half_blank_height", m28138bm());
            jSONObject6.put("splash_style_id", m28247il());
            jSONObject6.put("btn_background_dest_color", m28313mv());
            jSONObject6.put("top_splash_clicktext", m28269jw());
            jSONObject6.put("splash_load_time_optimization", m28489we());
            jSONObject6.put("text_config", m28129ag() != null ? m28129ag().m27732vf() : null);
            jSONObject6.put("top_text_config", m28292lw() != null ? m28292lw().m27732vf() : null);
            jSONObject6.put("sliding_distance", m28102aw());
            jSONObject6.put("slide_area", m28421v() != null ? m28421v().m27735i() : null);
            jSONObject.put("splash_control", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("position", m28233hu());
            jSONObject7.put("left_or_right_margin", m28350q());
            jSONObject7.put("top_or_bottom_margin", m28528yw());
            C7070dh c7070dh = this.f29172ag;
            jSONObject7.put("skip_style", c7070dh == null ? 1 : c7070dh.m27761dt());
            C7070dh c7070dh2 = this.f29172ag;
            jSONObject7.put("hide_native_skip_logo", c7070dh2 == null ? 0 : c7070dh2.m27763i());
            jSONObject.put("skip_control", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("show_type", m28289ln());
            jSONObject8.put("blank", m28359qq());
            jSONObject8.put("half_blank", m28397ta());
            jSONObject.put("splash_compliance_bar", jSONObject8);
            jSONObject.put("fix_click_sequence", m28297mg());
            if (m28372rm() != null) {
                JSONObject jSONObject9 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = m28372rm().entrySet();
                if (setEntrySet != null && !setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject9.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject9);
            }
            jSONObject.put("isDirectDownload", m28140bp());
            jSONObject.put("page_render_type", m28399tc());
            jSONObject.put("promotion_type", m28224gt());
            jSONObject.put("if_lpua_package", this.f29242jg);
            jSONObject.put("click_freq", this.f29299rb);
            C7521vf c7521vfM28165dg = m28165dg();
            if (c7521vfM28165dg != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("id", c7521vfM28165dg.m32188vf());
                jSONObject10.put("md5", c7521vfM28165dg.m32183a());
                jSONObject10.put("url", c7521vfM28165dg.m32186t());
                jSONObject10.put("scene", c7521vfM28165dg.m32185dt());
                jSONObject.put("ugeno", jSONObject10);
            }
            C9992vf c9992vfM28290ls = m28290ls();
            if (c9992vfM28290ls != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("product_infos", c9992vfM28290ls.m48243vf());
                jSONObject11.put("coupon", c9992vfM28290ls.m48236a());
                jSONObject11.put("render_config", c9992vfM28290ls.m48241t());
                jSONObject11.put("live_room_data", c9992vfM28290ls.m48238dt());
                jSONObject11.putOpt("ec_mall_conf", c9992vfM28290ls.m48240i());
                jSONObject.put("dylite_info", jSONObject11);
            }
            jSONObject.put("native_lp_data", m28185em());
            jSONObject.put("native_lp_tpl_id", m28244if());
            jSONObject.put("native_lp_ugen_url", m28262jr());
            jSONObject.put("native_lp_ugen_md5", m28135b());
            jSONObject.put("download_url", m28524yq());
            jSONObject.put("native_lp_is_preload", m28322o());
            if (m28322o()) {
                jSONObject.put("native_lp_content", m28412u());
            }
            jSONObject.put("market_url", mo28178e());
            jSONObject.put("close_on_dislike", m28232hj());
            C7119w c7119wMo28259jq = mo28259jq();
            if (c7119wMo28259jq != null) {
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("developer_name", c7119wMo28259jq.m28938mj());
                jSONObject12.put("app_version", c7119wMo28259jq.m28934i());
                jSONObject12.put("permissions", c7119wMo28259jq.m28937l());
                jSONObject12.put("privacy_policy_url", c7119wMo28259jq.m28949y());
                jSONObject12.put("package_name", c7119wMo28259jq.m28936ju());
                jSONObject12.put("app_name", c7119wMo28259jq.m28933h());
                jSONObject12.put("score", c7119wMo28259jq.m28940t());
                jSONObject12.put("creative_tags", c7119wMo28259jq.m28927dt());
                jSONObject12.put("permissions_url", c7119wMo28259jq.m28924a());
                jSONObject12.put("desc_url", c7119wMo28259jq.m28931g());
                jSONObject12.put("reg_number", c7119wMo28259jq.m28929fo());
                jSONObject12.put("reg_url", c7119wMo28259jq.m28951z());
                jSONObject.put("app_manage", jSONObject12);
            }
            C7107pw c7107pwM28154cw = m28154cw();
            if (c7107pwM28154cw != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("ugen_dialog_url", c7107pwM28154cw.m28739a());
                jSONObject13.put("ugen_dialog_md5", c7107pwM28154cw.m28741t());
                jSONObject13.put("dialog_style", c7107pwM28154cw.m28743vf());
                jSONObject.put("easy_dl_dialog", jSONObject13);
            }
            if (m28243ie() != null) {
                jSONObject.put("easy_pl_material", m28243ie());
            }
            jSONObject.put("micro_app_type", m28401td());
            jSONObject.put("app_manage_type", m28541zn());
            int i = 1;
            if (m28523yk() != 1) {
                i = 0;
            }
            jSONObject.put("lp_down_rule", i);
            jSONObject.put("auction_price", m28246ig());
            jSONObject.put(C5255e.a.f18114h, m28274kn());
            jSONObject.put("ad_info", m28300mi());
            jSONObject.put("adx_name", m28404te());
            jSONObject.put("no_default_ttdsp_price", m28357qh());
            jSONObject.put("endcard_close_time", m28318ni());
            jSONObject.put("proportion_watching", m28170dq());
            jSONObject.put("video_skip_result", m28169dl());
            jSONObject.put("shake_value", m28193fb());
            jSONObject.put("deep_shake_value", m28147cf());
            jSONObject.put("rotation_angle", m28207fx());
            jSONObject.put("calculation_method", m28137bh());
            jSONObject.put("calculation_method_twist", m28338pb());
            jSONObject.put("show_poll_time", m28481vz());
            jSONObject.put("dynamic_join_type", m28383sm());
            jSONObject.put("dynamic_join_duration", m28371rl());
            jSONObject.put("is_web_meta", mo28378s_());
            jSONObject.put("union_session_key", mo28330ot());
            jSONObject.put("cache_ext", m28161dd());
            jSONObject.put("cache_time", m28131au());
            jSONObject.put("req_id", m28498x());
            jSONObject.put("is_cache", m28522yf());
            jSONObject.put("log_ext", m28158d());
            jSONObject.put("material_key", m28327or());
            jSONObject.put("need_get_materials", m28168dh());
            jSONObject.put("s_send_ts", m28234hz());
            jSONObject.put("parse_material_ts", m28509xp());
            C7120wh c7120wh = this.f29336vf;
            if (c7120wh != null) {
                jSONObject.put("wc_miniapp_info", c7120wh.m28958g());
            }
            Object obj = this.f29316t;
            if (obj != null) {
                jSONObject.put("app_id", obj);
            }
            C7129z c7129zM28258jo = m28258jo();
            if (c7129zM28258jo != null) {
                JSONObject jSONObject14 = new JSONObject();
                jSONObject14.put("click_trigger_type", c7129zM28258jo.m29125vf());
                jSONObject14.put("shake_start_time", c7129zM28258jo.m29122a());
                jSONObject14.put("shake_end_time", c7129zM28258jo.m29124t());
                jSONObject.put("click_trigger_config", jSONObject14);
            }
            jSONObject.put("web_monitor_rate", m28529yz());
            if (m28406tm() != null) {
                m28406tm().m28833vf(jSONObject);
            }
        } catch (Exception unused2) {
            str = "height";
        }
        if (m28491wi() != null) {
            m28491wi().m28602vf(jSONObject);
        }
        try {
            jSONObject.put("is_ec_mall", m28177dx() ? 1 : 0);
            jSONObject.put("live_room_id", mo28200fo());
            jSONObject.put("ad_type", m28311mr());
            jSONObject.put("live_interaction_type", mo28235i());
            jSONObject.put("ec_schema", mo28396t_());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            jSONObject.put("ecom_live_params", mo28278l());
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        C7123xj c7123xjM28503xg = m28503xg();
        if (c7123xjM28503xg != null) {
            c7123xjM28503xg.m29012vf(jSONObject);
        }
        C7064cp c7064cpMo28264ju = mo28264ju();
        if (c7064cpMo28264ju != null) {
            c7064cpMo28264ju.m27660vf(jSONObject);
        }
        C7059ab c7059abMo28143c = mo28143c();
        if (c7059abMo28143c != null) {
            try {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("reward_live_deep_link_user_id", c7059abMo28143c.m27585vf());
                jSONObject15.put("reward_live_deep_link_request_id", c7059abMo28143c.m27588w());
                jSONObject15.put("reward_live_deep_link_room_id", c7059abMo28143c.m27577a());
                jSONObject15.put("reward_live_last_time", c7059abMo28143c.m27581i());
                jSONObject15.put("reawrd_live_short_touch_params", c7059abMo28143c.m27583t());
                jSONObject15.put("reawrd_live_extra_pangle_scheme_params", c7059abMo28143c.m27579dt());
                jSONObject.put("reward_live_deep_link_params", jSONObject15);
            } catch (Exception unused3) {
            }
        }
        C7091lg c7091lgM28369ri = m28369ri();
        if (c7091lgM28369ri != null) {
            try {
                JSONObject jSONObject16 = new JSONObject();
                jSONObject16.put("style_type", c7091lgM28369ri.m28557vf());
                jSONObject16.put("image_url", c7091lgM28369ri.m28548a());
                jSONObject16.put("position", c7091lgM28369ri.m28555t());
                jSONObject16.put("image_height", c7091lgM28369ri.m28552dt());
                jSONObject16.put("image_scale_rate", c7091lgM28369ri.m28561w());
                jSONObject16.put("image_gif_url", c7091lgM28369ri.m28553i());
                jSONObject16.put("image_gif_aspect_ratio", c7091lgM28369ri.m28554mj());
                jSONObject.put("dynamic_join_coupon_style", jSONObject16);
            } catch (Exception unused4) {
            }
        }
        C7081h c7081hMo28407tn = mo28407tn();
        if (c7081hMo28407tn != null) {
            try {
                jSONObject.put("coupon", c7081hMo28407tn.m28005vf());
            } catch (JSONException e3) {
                C8826qa.m41139vf(e3);
            }
        }
        C7074f c7074fMo28533z = mo28533z();
        if (c7074fMo28533z != null) {
            try {
                jSONObject.put("live_info", c7074fMo28533z.m27834vf());
            } catch (JSONException unused5) {
            }
        }
        C7068dd c7068ddMo28114C_ = mo28114C_();
        if (c7068ddMo28114C_ != null) {
            try {
                jSONObject.put("saas_info", c7068ddMo28114C_.m27749vf());
            } catch (JSONException unused6) {
            }
        }
        C7124xp c7124xpMo28115D_ = mo28115D_();
        if (c7124xpMo28115D_ != null) {
            try {
                jSONObject.put("saas_on_click_material", c7124xpMo28115D_.m29019vf());
            } catch (JSONException unused7) {
            }
        }
        try {
            jSONObject.put("live_sdk_status_while_first_click", this.f29281oy);
        } catch (JSONException unused8) {
        }
        Object objM28226gz = m28226gz();
        if (objM28226gz != null) {
            try {
                jSONObject.put("group_info", objM28226gz);
            } catch (Exception unused9) {
            }
        }
        C7089kn c7089knM28339pd = m28339pd();
        if (c7089knM28339pd != null) {
            try {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("video_adapter_type", c7089knM28339pd.m28546vf());
                jSONObject17.put("video_mute_type", c7089knM28339pd.m28544a());
                jSONObject.put("video_config", jSONObject17);
            } catch (Exception unused10) {
            }
        }
        try {
            jSONObject.put("not_valid_download_url", mo28113B_());
        } catch (JSONException e4) {
            C8826qa.m41139vf(e4);
        }
        try {
            jSONObject.put("dynamic_configs", mo28352qa());
            String strM28251iw = m28251iw();
            if (!TextUtils.isEmpty(strM28251iw)) {
                jSONObject.put("gnd_prefetch_cache_key", strM28251iw);
                jSONObject.put("gnd_prefetch_timing", m28323of());
            }
        } catch (JSONException e5) {
            C8826qa.m41139vf(e5);
        }
        try {
            jSONObject.put("twist_config", m28508xn());
            jSONObject.put("shake_interact_conf", m28130am());
            jSONObject.put("twist_interact_conf", m28250iu());
        } catch (JSONException e6) {
            C8826qa.m41139vf(e6);
        }
        try {
            C7094mg c7094mg = this.f29241jc;
            if (c7094mg != null) {
                c7094mg.m28582a(jSONObject);
            }
        } catch (Throwable unused11) {
        }
        try {
            C7110s c7110s = this.f29272nn;
            if (c7110s != null) {
                c7110s.m28802a(jSONObject);
            }
        } catch (Throwable unused12) {
        }
        C7085jq c7085jqM28270k = m28270k();
        if (c7085jqM28270k != null) {
            try {
                JSONObject jSONObject18 = new JSONObject();
                jSONObject18.put("lottie_tmp_url", c7085jqM28270k.m28074t());
                JSONArray jSONArray4 = new JSONArray();
                List<C7109r> listM28075vf = c7085jqM28270k.m28075vf();
                if (listM28075vf != null) {
                    for (C7109r c7109r2 : listM28075vf) {
                        if (c7109r2 != null) {
                            JSONObject jSONObject19 = new JSONObject();
                            jSONObject19.put("width", c7109r2.m28752a());
                            str2 = str;
                            jSONObject19.put(str2, c7109r2.m28758t());
                            jSONObject19.put("url", c7109r2.m28759vf());
                            jSONArray4.put(jSONObject19);
                        } else {
                            str2 = str;
                        }
                        str = str2;
                    }
                }
                JSONArray jSONArray5 = new JSONArray();
                List<C8192dt> listM28072a = c7085jqM28270k.m28072a();
                if (listM28072a != null) {
                    for (C8192dt c8192dt : listM28072a) {
                        if (c8192dt != null) {
                            JSONObject jSONObject20 = new JSONObject();
                            jSONObject20.put("file_hash", c8192dt.getFileHash());
                            jSONObject20.put(CommonCode.MapKey.HAS_RESOLUTION, c8192dt.getResolution());
                            jSONObject20.put("video_duration", c8192dt.getVideo_duration());
                            jSONObject20.put(C4594s.a.f12185b, c8192dt.getVideo_url());
                            jSONArray5.put(jSONObject20);
                        }
                    }
                }
                JSONObject jSONObject21 = new JSONObject();
                jSONObject21.put("bg_anim_img_android", jSONArray4);
                jSONObject21.put("bg_videos", jSONArray5);
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("sdk_template_info", jSONObject18);
                jSONObject22.put("aigc", jSONObject21);
                jSONObject.put("sdk_derive_info", jSONObject22);
            } catch (JSONException unused13) {
            }
        }
        try {
            jSONObject.put("disable_video_join", m28363r());
            jSONObject.put("disable_top_bar", m28342po());
            jSONObject.put("disable_rtn_button", m28307mp());
            jSONObject.put("disable_safe_area", m28222gn());
            jSONObject.put("disable_slide_return", m28505xj());
        } catch (Throwable unused14) {
        }
        try {
            jSONObject.put("_ad_index", m28149cj());
        } catch (JSONException unused15) {
        }
        try {
            jSONObject.put("is_height_resize", m28379sa());
        } catch (JSONException unused16) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: po */
    public void m28344po(String str) {
        this.f29326ty = str;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: qa */
    public String mo28352qa() {
        return this.f29326ty;
    }

    /* JADX INFO: renamed from: ju */
    public void m28268ju(boolean z) {
        this.f29296qt = z;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: B_ */
    public boolean mo28113B_() {
        return this.f29296qt;
    }

    /* JADX INFO: renamed from: ay */
    public int m28133ay() {
        return this.f29178bm;
    }

    /* JADX INFO: renamed from: dd */
    public void m28162dd(int i) {
        this.f29178bm = i;
    }

    /* JADX INFO: renamed from: ci */
    public C7070dh m28148ci() {
        return this.f29172ag;
    }

    /* JADX INFO: renamed from: vf */
    public void m28437vf(C7070dh c7070dh) {
        this.f29172ag = c7070dh;
    }

    /* JADX INFO: renamed from: kx */
    public C7126yf m28277kx() {
        return this.f29317ta;
    }

    /* JADX INFO: renamed from: vf */
    public void m28466vf(C7126yf c7126yf) {
        this.f29317ta = c7126yf;
    }

    /* JADX INFO: renamed from: vz */
    public int m28481vz() {
        return this.f29225gz;
    }

    /* JADX INFO: renamed from: xp */
    public void m28510xp(int i) {
        int i2 = 500;
        if (i == Integer.MIN_VALUE) {
            i = C11136po.m54586z(this) == 3 ? 500 : 1000;
        }
        if (i >= 500) {
            i2 = 3000;
            if (i <= 3000) {
                i2 = i;
            }
        }
        this.f29225gz = i2;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: fo */
    public String mo28200fo() {
        return this.f29305rp;
    }

    /* JADX INFO: renamed from: ab */
    public void m28126ab(String str) {
        this.f29305rp = str;
    }

    /* JADX INFO: renamed from: mr */
    public int m28311mr() {
        return this.f29295qr;
    }

    /* JADX INFO: renamed from: tc */
    public void m28400tc(int i) {
        this.f29295qr = i;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: i */
    public int mo28235i() {
        return this.f29364zn;
    }

    /* JADX INFO: renamed from: dg */
    public void m28166dg(int i) {
        this.f29364zn = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28444vf(C7086jr c7086jr) {
        this.f29349xp = c7086jr;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: l */
    public String mo28278l() {
        return this.f29347xd;
    }

    /* JADX INFO: renamed from: mp */
    public void m28309mp(String str) {
        this.f29347xd = str;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: tn */
    public C7081h mo28407tn() {
        return this.f29219gg;
    }

    /* JADX INFO: renamed from: vf */
    public void m28441vf(C7081h c7081h) {
        this.f29219gg = c7081h;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: z */
    public C7074f mo28533z() {
        return this.f29315sz;
    }

    /* JADX INFO: renamed from: vf */
    public void m28439vf(C7074f c7074f) {
        this.f29315sz = c7074f;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: C_ */
    public C7068dd mo28114C_() {
        return this.f29350xq;
    }

    /* JADX INFO: renamed from: vf */
    public void m28436vf(C7068dd c7068dd) {
        this.f29350xq = c7068dd;
    }

    /* JADX INFO: renamed from: hj */
    public boolean m28232hj() {
        return this.f29259lz;
    }

    /* JADX INFO: renamed from: h */
    public void m28230h(boolean z) {
        this.f29259lz = z;
    }

    /* JADX INFO: renamed from: dl */
    public int m28169dl() {
        return this.f29332ut;
    }

    /* JADX INFO: renamed from: ls */
    public void m28291ls(int i) {
        if (i <= 0 || i > 9) {
            this.f29332ut = 3;
        } else {
            this.f29332ut = i;
        }
    }

    /* JADX INFO: renamed from: ri */
    public C7091lg m28369ri() {
        return this.f29355yk;
    }

    /* JADX INFO: renamed from: vf */
    public void m28446vf(C7091lg c7091lg) {
        this.f29355yk = c7091lg;
    }

    /* JADX INFO: renamed from: pd */
    public C7089kn m28339pd() {
        return this.f29239j;
    }

    /* JADX INFO: renamed from: vf */
    public void m28445vf(C7089kn c7089kn) {
        this.f29239j = c7089kn;
    }

    /* JADX INFO: renamed from: cf */
    public int m28147cf() {
        if (this.f29230i == 4 && TextUtils.isEmpty(this.f29251kn)) {
            return this.f29228hu;
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public void m28499x(int i) {
        this.f29228hu = i;
    }

    /* JADX INFO: renamed from: f */
    public void m28190f(String str) {
        this.f29183ci = str;
    }

    /* JADX INFO: renamed from: xc */
    public String m28501xc() {
        return this.f29183ci;
    }

    /* JADX INFO: renamed from: gk */
    public C7086jr m28218gk() {
        return this.f29349xp;
    }

    /* JADX INFO: renamed from: jo */
    public C7129z m28258jo() {
        return this.f29357yr;
    }

    /* JADX INFO: renamed from: vf */
    public void m28469vf(C7129z c7129z) {
        this.f29357yr = c7129z;
    }

    /* JADX INFO: renamed from: lg */
    public void m28287lg(boolean z) {
        this.f29319tc = z;
    }

    /* JADX INFO: renamed from: dx */
    public boolean m28177dx() {
        return this.f29319tc;
    }

    /* JADX INFO: renamed from: vf */
    public void m28448vf(C7096mp c7096mp) {
        this.f29194dg = c7096mp;
    }

    /* JADX INFO: renamed from: wi */
    public C7096mp m28491wi() {
        return this.f29194dg;
    }

    /* JADX INFO: renamed from: vf */
    public void m28472vf(C8192dt c8192dt) {
        if (this.f29285po == null) {
            this.f29285po = new C7104ox();
        }
        this.f29285po.m28729vf(c8192dt);
    }

    /* JADX INFO: renamed from: qa */
    public void m28355qa(boolean z) {
        this.f29313sv = z;
    }

    /* JADX INFO: renamed from: xi */
    public boolean m28504xi() {
        return this.f29313sv;
    }

    /* JADX INFO: renamed from: vf */
    public void m28464vf(C7123xj c7123xj) {
        this.f29217gb = c7123xj;
    }

    /* JADX INFO: renamed from: xg */
    public C7123xj m28503xg() {
        return this.f29217gb;
    }

    /* JADX INFO: renamed from: vf */
    public void m28433vf(C7064cp c7064cp) {
        this.f29238ir = c7064cp;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: ju */
    public C7064cp mo28264ju() {
        return this.f29238ir;
    }

    /* JADX INFO: renamed from: of */
    public int m28323of() {
        return this.f29192de;
    }

    /* JADX INFO: renamed from: yf */
    public void m28521yf(int i) {
        this.f29192de = i;
    }

    /* JADX INFO: renamed from: iw */
    public String m28251iw() {
        return this.f29366zv;
    }

    /* JADX INFO: renamed from: m */
    public void m28296m(String str) {
        this.f29366zv = str;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m28105i(C7088k c7088k) {
        return c7088k != null && c7088k.f29242jg == 1;
    }

    /* JADX INFO: renamed from: d */
    public void m28159d(int i) {
        this.f29299rb = i;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m28110w(C7088k c7088k) {
        if (c7088k == null || c7088k.f29262mi <= 0 || c7088k.f29299rb <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - c7088k.f29262mi < ((long) c7088k.f29299rb);
        if (z) {
            c7088k.f29297qw++;
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.k.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, C7088k.this.f29297qw);
                    jSONObject.put("click_freq", C7088k.this.f29299rb);
                    return C10935a.m53374a().m53397vf("click_intercept").m53401y(C7088k.this.mo28488w_()).m53378a(jSONObject.toString());
                }
            }, "click_intercept");
        }
        return z;
    }

    /* JADX INFO: renamed from: mj */
    public static void m28107mj(C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        c7088k.f29262mi = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: or */
    public void m28328or(int i) {
        this.f29242jg = i;
    }

    /* JADX INFO: renamed from: xn */
    public JSONObject m28508xn() {
        return this.f29193df;
    }

    /* JADX INFO: renamed from: g */
    public void m28213g(JSONObject jSONObject) {
        this.f29193df = jSONObject;
    }

    /* JADX INFO: renamed from: am */
    public JSONObject m28130am() {
        return this.f29331us;
    }

    /* JADX INFO: renamed from: fo */
    public void m28204fo(JSONObject jSONObject) {
        this.f29331us = jSONObject;
    }

    /* JADX INFO: renamed from: iu */
    public JSONObject m28250iu() {
        return this.f29278os;
    }

    /* JADX INFO: renamed from: z */
    public void m28537z(JSONObject jSONObject) {
        this.f29278os = jSONObject;
    }

    /* JADX INFO: renamed from: vp */
    public String m28480vp() {
        return hashCode() + mo28151cp() + m28509xp();
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: ot */
    public String mo28330ot() {
        String strOptString;
        JSONObject jSONObject = this.f29269my;
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("session_id");
        }
        return TextUtils.isEmpty(strOptString) ? m28480vp() : strOptString;
    }

    /* JADX INFO: renamed from: vf */
    public void m28447vf(C7094mg c7094mg) {
        this.f29241jc = c7094mg;
    }

    /* JADX INFO: renamed from: kw */
    public C7094mg m28276kw() {
        return this.f29241jc;
    }

    /* JADX INFO: renamed from: vf */
    public void m28457vf(C7114td c7114td) {
        this.f29201ej = c7114td;
    }

    /* JADX INFO: renamed from: iz */
    public C7114td m28252iz() {
        return this.f29201ej;
    }

    /* JADX INFO: renamed from: vf */
    public void m28455vf(C7111sh c7111sh) {
        this.f29358yu = c7111sh;
    }

    /* JADX INFO: renamed from: pi */
    public C7111sh m28341pi() {
        return this.f29358yu;
    }

    /* JADX INFO: renamed from: vf */
    public void m28468vf(C7128yz c7128yz) {
        this.f29250kl = c7128yz;
    }

    /* JADX INFO: renamed from: bv */
    public C7128yz m28142bv() {
        return this.f29250kl;
    }

    /* JADX INFO: renamed from: fa */
    public C7062bp m28192fa() {
        if (this.f29218gd == null) {
            this.f29218gd = new C7062bp(this);
        }
        return this.f29218gd;
    }

    /* JADX INFO: renamed from: l */
    public void m28281l(JSONObject jSONObject) {
        this.f29218gd = new C7062bp(this, jSONObject);
    }

    /* JADX INFO: renamed from: lf */
    public JSONObject m28283lf() {
        return this.f29276om;
    }

    /* JADX INFO: renamed from: ju */
    public void m28267ju(JSONObject jSONObject) {
        this.f29276om = jSONObject;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: D_ */
    public C7124xp mo28115D_() {
        return this.f29213fw;
    }

    /* JADX INFO: renamed from: vf */
    public void m28465vf(C7124xp c7124xp) {
        this.f29213fw = c7124xp;
    }

    /* JADX INFO: renamed from: ve */
    public int m28424ve() {
        return this.f29281oy;
    }

    /* JADX INFO: renamed from: dh */
    public void m28167dh(int i) {
        this.f29281oy = i;
    }

    /* JADX INFO: renamed from: sa */
    public int m28379sa() {
        return this.f29175az;
    }

    /* JADX INFO: renamed from: kn */
    public void m28275kn(int i) {
        this.f29175az = i;
    }
}
