package com.byazt.p763xd;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.byazt.ckr.C7386i;
import com.byazt.cxp.C7461dt;
import com.byazt.cxp.C7462i;
import com.byazt.cxp.C7463t;
import com.byazt.msj.C8993vf;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7078gn;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7093m;
import com.byazt.p271az.C7098my;
import com.byazt.p271az.C7105p;
import com.byazt.p271az.C7106po;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7123xj;
import com.byazt.p271az.C7125y;
import com.byazt.p275bc.C7156a;
import com.byazt.p278bf.C7172g;
import com.byazt.p301ch.C7344a;
import com.byazt.p319dc.C7477vf;
import com.byazt.p349el.C7646t;
import com.byazt.p370fm.C7834ot;
import com.byazt.p375fs.C7872vf;
import com.byazt.p377fu.C7885dt;
import com.byazt.p397gs.C8055dt;
import com.byazt.p415hn.C8140vf;
import com.byazt.p433if.C8311mj;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p508lr.C8852vf;
import com.byazt.p545nl.C9151a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9291t;
import com.byazt.p572os.C9366vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9406n;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p667sy.C10075vf;
import com.byazt.p670ta.C10095a;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p767xh.C10726dt;
import com.byazt.p773xp.C10813vf;
import com.byazt.p800yx.C11023vf;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11133n;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11139r;
import com.byazt.p817zn.C11141t;
import com.byazt.p817zn.C11146ww;
import com.byazt.p817zn.C11147xj;
import com.byazt.p817zn.C11149yz;
import com.byazt.p827zz.MultiWebview;
import com.byazt.plt.C9497vf;
import com.byazt.pny.C9507w;
import com.byazt.ski.C9944a;
import com.byazt.wft.C10438t;
import com.byazt.whp.C10446a;
import com.byazt.wuu.C10556t;
import com.byazt.xft.C10706a;
import com.byazt.xft.C10709t;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.dinamicx.DXError;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xd.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 305, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10674z implements InterfaceC10667i {

    /* JADX INFO: renamed from: dt */
    public static int f48688dt = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    public static int f48689i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j */
    public static final String f48690j = null;

    /* JADX INFO: renamed from: t */
    public static int f48694t = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ac */
    public float f48697ac;

    /* JADX INFO: renamed from: ag */
    public String f48698ag;

    /* JADX INFO: renamed from: am */
    public volatile boolean f48699am;

    /* JADX INFO: renamed from: au */
    public String f48700au;

    /* JADX INFO: renamed from: aw */
    public JSONObject f48701aw;

    /* JADX INFO: renamed from: ay */
    public String f48702ay;

    /* JADX INFO: renamed from: az */
    public int f48703az;

    /* JADX INFO: renamed from: b */
    public String f48704b;

    /* JADX INFO: renamed from: bh */
    public String f48705bh;

    /* JADX INFO: renamed from: bl */
    public int f48706bl;

    /* JADX INFO: renamed from: bm */
    public boolean f48707bm;

    /* JADX INFO: renamed from: bo */
    public final Object f48708bo;

    /* JADX INFO: renamed from: bt */
    public boolean f48710bt;

    /* JADX INFO: renamed from: bv */
    public int f48711bv;

    /* JADX INFO: renamed from: cf */
    public String f48714cf;

    /* JADX INFO: renamed from: ci */
    public int f48715ci;

    /* JADX INFO: renamed from: cj */
    public String f48716cj;

    /* JADX INFO: renamed from: cm */
    public String f48717cm;

    /* JADX INFO: renamed from: cw */
    public int f48719cw;

    /* JADX INFO: renamed from: dd */
    public C7106po f48723dd;

    /* JADX INFO: renamed from: de */
    public JSONArray f48724de;

    /* JADX INFO: renamed from: df */
    public int f48725df;

    /* JADX INFO: renamed from: dj */
    public int f48728dj;

    /* JADX INFO: renamed from: dl */
    public int f48729dl;

    /* JADX INFO: renamed from: dq */
    public boolean f48730dq;

    /* JADX INFO: renamed from: dx */
    public JSONObject f48731dx;

    /* JADX INFO: renamed from: ed */
    public int f48733ed;

    /* JADX INFO: renamed from: ef */
    public int f48734ef;

    /* JADX INFO: renamed from: ej */
    public JSONObject f48735ej;

    /* JADX INFO: renamed from: el */
    public boolean f48736el;

    /* JADX INFO: renamed from: eo */
    public boolean f48738eo;

    /* JADX INFO: renamed from: et */
    public JSONObject f48739et;

    /* JADX INFO: renamed from: fa */
    public final AtomicInteger f48741fa;

    /* JADX INFO: renamed from: fb */
    public boolean f48742fb;

    /* JADX INFO: renamed from: fm */
    public int f48746fm;

    /* JADX INFO: renamed from: fw */
    public C10669mj f48748fw;

    /* JADX INFO: renamed from: fx */
    public boolean f48749fx;

    /* JADX INFO: renamed from: fy */
    public int f48750fy;

    /* JADX INFO: renamed from: gb */
    public JSONArray f48752gb;

    /* JADX INFO: renamed from: gd */
    public int f48753gd;

    /* JADX INFO: renamed from: gg */
    public boolean f48754gg;

    /* JADX INFO: renamed from: gh */
    public int f48755gh;

    /* JADX INFO: renamed from: gk */
    public Boolean f48756gk;

    /* JADX INFO: renamed from: gm */
    public C7093m f48757gm;

    /* JADX INFO: renamed from: gn */
    public String f48758gn;

    /* JADX INFO: renamed from: gx */
    public int f48761gx;

    /* JADX INFO: renamed from: gz */
    public float f48762gz;

    /* JADX INFO: renamed from: hb */
    public JSONObject f48764hb;

    /* JADX INFO: renamed from: hc */
    public int f48765hc;

    /* JADX INFO: renamed from: hj */
    public boolean f48766hj;

    /* JADX INFO: renamed from: hk */
    public int f48767hk;

    /* JADX INFO: renamed from: hu */
    public int f48768hu;

    /* JADX INFO: renamed from: ib */
    public volatile int f48770ib;

    /* JADX INFO: renamed from: ic */
    public String f48771ic;

    /* JADX INFO: renamed from: ie */
    public float f48772ie;

    /* JADX INFO: renamed from: if */
    public JSONObject f48773if;

    /* JADX INFO: renamed from: ig */
    public int f48774ig;

    /* JADX INFO: renamed from: il */
    public String f48775il;

    /* JADX INFO: renamed from: in */
    public int f48776in;

    /* JADX INFO: renamed from: ir */
    public JSONObject f48777ir;

    /* JADX INFO: renamed from: iu */
    public volatile int f48778iu;

    /* JADX INFO: renamed from: iw */
    public boolean f48779iw;

    /* JADX INFO: renamed from: iz */
    public int f48780iz;

    /* JADX INFO: renamed from: jc */
    public int f48781jc;

    /* JADX INFO: renamed from: jg */
    public long f48782jg;

    /* JADX INFO: renamed from: jl */
    public int f48783jl;

    /* JADX INFO: renamed from: jo */
    public boolean f48784jo;

    /* JADX INFO: renamed from: jr */
    public long f48786jr;

    /* JADX INFO: renamed from: jw */
    public boolean f48788jw;

    /* JADX INFO: renamed from: kd */
    public int f48790kd;

    /* JADX INFO: renamed from: kl */
    public Object f48791kl;

    /* JADX INFO: renamed from: kw */
    public int f48793kw;

    /* JADX INFO: renamed from: kx */
    public C7834ot f48794kx;

    /* JADX INFO: renamed from: lf */
    public int f48796lf;

    /* JADX INFO: renamed from: ll */
    public int f48798ll;

    /* JADX INFO: renamed from: lm */
    public Boolean f48799lm;

    /* JADX INFO: renamed from: ln */
    public float f48800ln;

    /* JADX INFO: renamed from: lw */
    public int f48802lw;

    /* JADX INFO: renamed from: ma */
    public int f48805ma;

    /* JADX INFO: renamed from: mi */
    public JSONObject f48807mi;

    /* JADX INFO: renamed from: mj */
    public volatile InterfaceC10751t f48808mj;

    /* JADX INFO: renamed from: mn */
    public int f48809mn;

    /* JADX INFO: renamed from: mr */
    public boolean f48812mr;

    /* JADX INFO: renamed from: mu */
    public int f48813mu;

    /* JADX INFO: renamed from: mv */
    public String f48814mv;

    /* JADX INFO: renamed from: ni */
    public List<Integer> f48817ni;

    /* JADX INFO: renamed from: nn */
    public int f48818nn;

    /* JADX INFO: renamed from: nx */
    public String f48819nx;

    /* JADX INFO: renamed from: of */
    public boolean f48821of;

    /* JADX INFO: renamed from: oi */
    public String f48822oi;

    /* JADX INFO: renamed from: om */
    public int f48823om;

    /* JADX INFO: renamed from: os */
    public int f48825os;

    /* JADX INFO: renamed from: oy */
    public C10668l f48828oy;

    /* JADX INFO: renamed from: pb */
    public String f48830pb;

    /* JADX INFO: renamed from: pd */
    public Map<String, Object> f48831pd;

    /* JADX INFO: renamed from: pe */
    public int f48832pe;

    /* JADX INFO: renamed from: pi */
    public int f48833pi;

    /* JADX INFO: renamed from: pr */
    public int f48835pr;

    /* JADX INFO: renamed from: pv */
    public JSONObject f48836pv;

    /* JADX INFO: renamed from: q */
    public int f48838q;

    /* JADX INFO: renamed from: qb */
    public String f48840qb;

    /* JADX INFO: renamed from: qh */
    public volatile SharedPreferences f48841qh;

    /* JADX INFO: renamed from: qm */
    public String f48842qm;

    /* JADX INFO: renamed from: qq */
    public volatile InterfaceC10751t f48843qq;

    /* JADX INFO: renamed from: qr */
    public int f48844qr;

    /* JADX INFO: renamed from: qt */
    public boolean f48845qt;

    /* JADX INFO: renamed from: qw */
    public JSONObject f48846qw;

    /* JADX INFO: renamed from: rb */
    public int f48848rb;

    /* JADX INFO: renamed from: rc */
    public Boolean f48849rc;

    /* JADX INFO: renamed from: rd */
    public float f48850rd;

    /* JADX INFO: renamed from: ri */
    public int f48851ri;

    /* JADX INFO: renamed from: rj */
    public JSONObject f48852rj;

    /* JADX INFO: renamed from: rl */
    public boolean f48853rl;

    /* JADX INFO: renamed from: rm */
    public int f48854rm;

    /* JADX INFO: renamed from: rp */
    public JSONObject f48855rp;

    /* JADX INFO: renamed from: rx */
    public float f48856rx;

    /* JADX INFO: renamed from: sa */
    public int f48858sa;

    /* JADX INFO: renamed from: sh */
    public String f48859sh;

    /* JADX INFO: renamed from: sl */
    public JSONObject f48860sl;

    /* JADX INFO: renamed from: sm */
    public int f48861sm;

    /* JADX INFO: renamed from: st */
    public final int f48862st;

    /* JADX INFO: renamed from: su */
    public JSONObject f48863su;

    /* JADX INFO: renamed from: sv */
    public String f48864sv;

    /* JADX INFO: renamed from: sz */
    public int f48866sz;

    /* JADX INFO: renamed from: ta */
    public SharedPreferences f48867ta;

    /* JADX INFO: renamed from: tb */
    public float f48868tb;

    /* JADX INFO: renamed from: te */
    public boolean f48871te;

    /* JADX INFO: renamed from: tk */
    public long f48872tk;

    /* JADX INFO: renamed from: tl */
    public int f48873tl;

    /* JADX INFO: renamed from: tm */
    public int f48874tm;

    /* JADX INFO: renamed from: to */
    public String f48876to;

    /* JADX INFO: renamed from: tq */
    public boolean f48877tq;

    /* JADX INFO: renamed from: ty */
    public JSONObject f48878ty;

    /* JADX INFO: renamed from: ud */
    public int f48880ud;

    /* JADX INFO: renamed from: uj */
    public int f48882uj;

    /* JADX INFO: renamed from: us */
    public int f48883us;

    /* JADX INFO: renamed from: ut */
    public float f48884ut;

    /* JADX INFO: renamed from: uz */
    public int f48885uz;

    /* JADX INFO: renamed from: v */
    public int f48886v;

    /* JADX INFO: renamed from: ve */
    public int f48888ve;

    /* JADX INFO: renamed from: vi */
    public int f48890vi;

    /* JADX INFO: renamed from: vp */
    public boolean f48891vp;

    /* JADX INFO: renamed from: vz */
    public boolean f48892vz;

    /* JADX INFO: renamed from: w */
    public volatile InterfaceC10749i f48893w;

    /* JADX INFO: renamed from: we */
    public String f48894we;

    /* JADX INFO: renamed from: wi */
    public boolean f48896wi;

    /* JADX INFO: renamed from: wj */
    public boolean f48897wj;

    /* JADX INFO: renamed from: wm */
    public final String f48898wm;

    /* JADX INFO: renamed from: wq */
    public JSONObject f48899wq;

    /* JADX INFO: renamed from: xc */
    public Boolean f48902xc;

    /* JADX INFO: renamed from: xd */
    public JSONObject f48903xd;

    /* JADX INFO: renamed from: xg */
    public boolean f48904xg;

    /* JADX INFO: renamed from: xi */
    public boolean f48905xi;

    /* JADX INFO: renamed from: xn */
    public int f48907xn;

    /* JADX INFO: renamed from: xp */
    public C7872vf f48908xp;

    /* JADX INFO: renamed from: xq */
    public String f48909xq;

    /* JADX INFO: renamed from: xw */
    public Boolean f48910xw;

    /* JADX INFO: renamed from: y */
    public int f48912y;

    /* JADX INFO: renamed from: yk */
    public JSONObject f48915yk;

    /* JADX INFO: renamed from: yr */
    public int f48917yr;

    /* JADX INFO: renamed from: yu */
    public volatile SharedPreferences f48918yu;

    /* JADX INFO: renamed from: yw */
    public volatile boolean f48919yw;

    /* JADX INFO: renamed from: zc */
    public C10663a f48922zc;

    /* JADX INFO: renamed from: zi */
    public JSONObject f48923zi;

    /* JADX INFO: renamed from: zn */
    public int f48924zn;

    /* JADX INFO: renamed from: zq */
    public C10672w f48925zq;

    /* JADX INFO: renamed from: zv */
    public int f48926zv;

    /* JADX INFO: renamed from: zx */
    public boolean f48927zx;

    /* JADX INFO: renamed from: ja */
    public static final int[] f48691ja = {1, 3, 5};

    /* JADX INFO: renamed from: se */
    public static volatile boolean f48693se = false;

    /* JADX INFO: renamed from: jx */
    public static volatile boolean f48692jx = true;

    /* JADX INFO: renamed from: g */
    public int f48751g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: fo */
    public Set<String> f48747fo = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: z */
    public int f48921z = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l */
    public int f48795l = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ju */
    public int f48787ju = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    public int f48763h = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: lg */
    public String f48797lg = null;

    /* JADX INFO: renamed from: qa */
    public int f48839qa = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: cz */
    public int f48720cz = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: jq */
    public int f48785jq = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: tn */
    public int f48875tn = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public int f48712c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: ot */
    public int f48826ot = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: cp */
    public int f48718cp = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public int f48829p = 0;

    /* JADX INFO: renamed from: e */
    public int f48732e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: pw */
    public int f48837pw = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ww */
    public int f48900ww = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: td */
    public int f48870td = -1;

    /* JADX INFO: renamed from: yz */
    public int f48920yz = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: mg */
    public int f48806mg = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public String f48816n = null;

    /* JADX INFO: renamed from: vf */
    public int f48889vf = 0;

    /* JADX INFO: renamed from: r */
    public int f48847r = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s */
    public int f48857s = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public int f48695a = 10;

    /* JADX INFO: renamed from: xj */
    public int f48906xj = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: fj */
    public C10706a f48744fj = null;

    /* JADX INFO: renamed from: po */
    public int f48834po = 1;

    /* JADX INFO: renamed from: ab */
    public C7885dt f48696ab = null;

    /* JADX INFO: renamed from: mp */
    public boolean f48810mp = false;

    /* JADX INFO: renamed from: f */
    public int f48740f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: m */
    public int f48804m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k */
    public final Map<String, C10671vf> f48789k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: bp */
    public Map<String, C8055dt> f48709bp = new HashMap();

    /* JADX INFO: renamed from: yq */
    public Set<String> f48916yq = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: em */
    public final List<Object> f48737em = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: o */
    public JSONObject f48820o = null;

    /* JADX INFO: renamed from: u */
    public String f48879u = "";

    /* JADX INFO: renamed from: tc */
    public int f48869tc = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: dg */
    public int f48726dg = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ls */
    public long f48801ls = 0;

    /* JADX INFO: renamed from: x */
    public Set<String> f48901x = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: yf */
    public Set<String> f48914yf = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: d */
    public Set<String> f48721d = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: or */
    public int f48824or = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: dh */
    public int f48727dh = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: kn */
    public long f48792kn = 2147483647L;

    /* JADX INFO: renamed from: hz */
    public int f48769hz = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: gt */
    public int f48760gt = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: gq */
    public int f48759gq = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: my */
    public int f48815my = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: mq */
    public int f48811mq = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: vc */
    public int f48887vc = 0;

    /* JADX INFO: renamed from: da */
    public long f48722da = 0;

    /* JADX INFO: renamed from: ox */
    public int f48827ox = 0;

    /* JADX INFO: renamed from: wh */
    public long f48895wh = 0;

    /* JADX INFO: renamed from: fc */
    public int f48743fc = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: xz */
    public JSONObject f48911xz = null;

    /* JADX INFO: renamed from: ce */
    public JSONObject f48713ce = null;

    /* JADX INFO: renamed from: sx */
    public Set<String> f48865sx = null;

    /* JADX INFO: renamed from: uh */
    public Set<String> f48881uh = null;

    /* JADX INFO: renamed from: yb */
    public JSONObject f48913yb = null;

    /* JADX INFO: renamed from: lz */
    public int f48803lz = 3;

    /* JADX INFO: renamed from: fk */
    public int f48745fk = Integer.MAX_VALUE;

    public C10674z() {
        int iM31012t = C7344a.m31012t();
        this.f48862st = iM31012t;
        this.f48880ud = iM31012t;
        this.f48898wm = "live_sdk_conf";
        this.f48750fy = Integer.MAX_VALUE;
        this.f48734ef = Integer.MAX_VALUE;
        this.f48717cm = null;
        this.f48876to = null;
        this.f48890vi = Integer.MAX_VALUE;
        this.f48783jl = Integer.MAX_VALUE;
        this.f48790kd = Integer.MAX_VALUE;
        this.f48882uj = 0;
        this.f48868tb = 0.0f;
        this.f48856rx = 0.0f;
        this.f48710bt = false;
        this.f48697ac = 8.5f;
        this.f48884ut = 7.3f;
        this.f48894we = null;
        this.f48705bh = null;
        this.f48830pb = null;
        this.f48698ag = "apps.bytesfield.com";
        this.f48802lw = Integer.MAX_VALUE;
        this.f48886v = Integer.MAX_VALUE;
        this.f48768hu = 0;
        this.f48838q = 2;
        this.f48919yw = false;
        this.f48800ln = -1.0f;
        this.f48762gz = 2.1474836E9f;
        this.f48855rp = null;
        this.f48844qr = Integer.MAX_VALUE;
        this.f48924zn = 2;
        this.f48915yk = null;
        this.f48903xd = null;
        this.f48754gg = false;
        this.f48866sz = 3;
        this.f48832pe = 0;
        this.f48776in = 1;
        this.f48874tm = Integer.MAX_VALUE;
        this.f48852rj = null;
        this.f48813mu = 0;
        this.f48840qb = null;
        this.f48739et = null;
        this.f48835pr = 0;
        this.f48917yr = 0;
        this.f48864sv = null;
        this.f48861sm = 1;
        this.f48853rl = true;
        this.f48845qt = false;
        this.f48878ty = null;
        this.f48746fm = 1;
        this.f48771ic = "跳过";
        this.f48761gx = 0;
        this.f48925zq = new C10672w();
        this.f48733ed = 0;
        this.f48885uz = 0;
        this.f48716cj = "";
        this.f48842qm = "95d9ae8de4e66aaf458fdd49879c67fa";
        this.f48819nx = "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/uchain/20108/uchain_dsl.bin";
        this.f48926zv = -1;
        this.f48872tk = -1L;
        this.f48854rm = 0;
        this.f48782jg = 2147483647L;
        this.f48725df = Integer.MAX_VALUE;
        this.f48883us = Integer.MAX_VALUE;
        this.f48825os = Integer.MAX_VALUE;
        this.f48781jc = Integer.MAX_VALUE;
        this.f48818nn = Integer.MAX_VALUE;
        this.f48753gd = Integer.MAX_VALUE;
        this.f48848rb = Integer.MAX_VALUE;
        this.f48770ib = Integer.MAX_VALUE;
        this.f48841qh = null;
        this.f48807mi = null;
        this.f48846qw = null;
        this.f48735ej = null;
        this.f48918yu = null;
        this.f48791kl = new Object();
        this.f48893w = null;
        this.f48764hb = null;
        this.f48897wj = false;
        this.f48742fb = false;
        this.f48749fx = false;
        this.f48871te = false;
        this.f48817ni = new ArrayList();
        this.f48730dq = false;
        this.f48772ie = -1.0f;
        this.f48719cw = -1;
        this.f48850rd = -1.0f;
        this.f48823om = -1;
        this.f48703az = 0;
        this.f48912y = 0;
        this.f48748fw = new C10669mj();
        this.f48828oy = null;
        this.f48738eo = true;
        this.f48736el = false;
        this.f48798ll = 0;
        this.f48715ci = Integer.MAX_VALUE;
        this.f48892vz = false;
        this.f48812mr = false;
        this.f48766hj = false;
        this.f48729dl = 0;
        this.f48851ri = 1;
        this.f48831pd = new HashMap();
        this.f48714cf = "";
        this.f48902xc = null;
        this.f48756gk = null;
        this.f48731dx = null;
        this.f48896wi = true;
        this.f48905xi = true;
        this.f48904xg = false;
        this.f48821of = false;
        this.f48779iw = false;
        this.f48907xn = Integer.MAX_VALUE;
        this.f48699am = true;
        this.f48778iu = Integer.MAX_VALUE;
        this.f48891vp = true;
        this.f48793kw = 0;
        this.f48711bv = 0;
        this.f48741fa = new AtomicInteger(-1);
        this.f48796lf = -1;
        this.f48888ve = -1;
        this.f48858sa = -1;
        this.f48799lm = null;
        this.f48910xw = null;
        this.f48767hk = 1000;
        this.f48873tl = 1;
        this.f48755gh = 0;
        this.f48765hc = 0;
        this.f48728dj = -1;
        this.f48877tq = false;
        this.f48927zx = true;
        this.f48706bl = Integer.MAX_VALUE;
        this.f48805ma = Integer.MAX_VALUE;
        this.f48809mn = Integer.MAX_VALUE;
        this.f48708bo = new Object();
        this.f48758gn = C10735vf.m52726dt();
    }

    /* JADX INFO: renamed from: a */
    public String m52214a() {
        return this.f48758gn;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC10749i m52384t() {
        if (this.f48893w == null) {
            this.f48893w = C10726dt.m52705a(this.f48758gn, m52197i());
        }
        return this.f48893w;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m52247dt() {
        return this.f48851ri == 1;
    }

    /* JADX INFO: renamed from: i */
    public static String m52197i() {
        return "tt_sdk_settings_other_bst";
    }

    /* JADX INFO: renamed from: w */
    public static String m52206w() {
        if (C10096vf.m49118y()) {
            return "tt_sdk_lp_w_list_bst";
        }
        return "tt_sdk_lp_w_list";
    }

    /* JADX INFO: renamed from: mj */
    public static String m52201mj() {
        if (C10096vf.m49118y()) {
            return "tt_sdk_settings_slot_bst";
        }
        return "tt_sdk_settings_slot";
    }

    /* JADX INFO: renamed from: y */
    public static String m52211y() {
        if (C10096vf.m49118y()) {
            return "tt_sdk_settings_slot_splash_bst";
        }
        return "tt_sdk_settings_slot_splash";
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC10751t m52270g() {
        if (this.f48843qq == null) {
            this.f48843qq = C10726dt.m52709vf(this.f48758gn, m52201mj());
        }
        if (C11133n.m54441a() != 1) {
            return null;
        }
        return this.f48843qq;
    }

    /* JADX INFO: renamed from: jo */
    private InterfaceC10751t m52199jo() {
        if (this.f48808mj == null) {
            this.f48808mj = C10726dt.m52709vf(this.f48758gn, m52206w());
        }
        return this.f48808mj;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m52263fo() {
        if (this.f48728dj == -1) {
            this.f48728dj = m52384t().getInt("stats_report_register_info", 0);
        }
        return this.f48728dj == 1;
    }

    /* JADX INFO: renamed from: z */
    private void m52213z(int i) {
        if (i <= 0) {
            i = 1;
        }
        C8311mj.m38031vf(i);
    }

    /* JADX INFO: renamed from: z */
    public boolean m52437z() {
        if (this.f48741fa.get() == -1) {
            this.f48741fa.set(m52384t().get("lottie_disable_os7_and_below", 0));
        }
        return this.f48741fa.get() == 1;
    }

    /* JADX INFO: renamed from: l */
    public int m52314l() {
        if (this.f48796lf == -1) {
            this.f48796lf = m52384t().get("lottie_image_cache_resource_limit", 30);
        }
        return this.f48796lf;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m52307ju() {
        if (this.f48888ve == -1) {
            this.f48888ve = m52384t().get("lottie_zip_download_disable", false) ? 1 : 0;
        }
        return this.f48888ve == 1;
    }

    /* JADX INFO: renamed from: h */
    public boolean m52283h() {
        if (this.f48858sa == -1) {
            this.f48858sa = m52384t().getInt("video_size_gap_report", 0);
        }
        return this.f48858sa == 1;
    }

    /* JADX INFO: renamed from: lg */
    public JSONObject m52316lg() {
        if (this.f48701aw == null) {
            String str = m52384t().get("settings_json_str", "");
            if (!TextUtils.isEmpty(str)) {
                String strM41161t = C8831vf.m41161t(str);
                if (!TextUtils.isEmpty(strM41161t)) {
                    try {
                        this.f48701aw = new JSONObject(strM41161t);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return this.f48701aw;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x066f A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0707 A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x072e A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x074a A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0766 A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x07be A[Catch: all -> 0x01b5, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0822 A[Catch: all -> 0x01b5, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0867 A[Catch: all -> 0x087d, TRY_LEAVE, TryCatch #18 {all -> 0x087d, blocks: (B:156:0x0861, B:158:0x0867), top: B:235:0x0861 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0897 A[Catch: all -> 0x01b5, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x09f7 A[Catch: all -> 0x01b5, JSONException -> 0x09fe, TRY_LEAVE, TryCatch #11 {JSONException -> 0x09fe, blocks: (B:163:0x09e7, B:165:0x09f7), top: B:222:0x09e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0bb8 A[Catch: all -> 0x01b5, Exception -> 0x0bd7, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01d8 A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0776 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0b79 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x073e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0791 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0b98 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0717 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x075a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0246 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x065a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x021f A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029e A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ce A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02fe A[Catch: all -> 0x01b5, TRY_LEAVE, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x031a A[Catch: all -> 0x01b5, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x052b A[Catch: all -> 0x01b5, LOOP:0: B:68:0x0525->B:70:0x052b, LOOP_END, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05a2 A[Catch: all -> 0x01b5, LOOP:1: B:76:0x059c->B:78:0x05a2, LOOP_END, TryCatch #14 {, blocks: (B:3:0x0001, B:5:0x01ad, B:11:0x01bc, B:13:0x01cc, B:17:0x01d8, B:19:0x01e8, B:20:0x01ef, B:22:0x01ff, B:26:0x021f, B:28:0x022f, B:29:0x0236, B:31:0x0246, B:32:0x024d, B:34:0x025d, B:35:0x0264, B:37:0x027e, B:41:0x029e, B:43:0x02ae, B:47:0x02ce, B:49:0x02de, B:53:0x02fe, B:55:0x030e, B:59:0x031a, B:63:0x04f6, B:65:0x051b, B:67:0x0521, B:68:0x0525, B:70:0x052b, B:71:0x0537, B:73:0x0592, B:75:0x0598, B:76:0x059c, B:78:0x05a2, B:79:0x05ae, B:80:0x05b0, B:92:0x05e9, B:93:0x05eb, B:105:0x0624, B:107:0x0636, B:111:0x064a, B:113:0x065a, B:117:0x066f, B:119:0x06fb, B:123:0x0707, B:125:0x0717, B:127:0x0724, B:131:0x072e, B:133:0x073e, B:137:0x074a, B:139:0x075a, B:143:0x0766, B:145:0x0776, B:146:0x0781, B:148:0x0791, B:152:0x07be, B:154:0x0822, B:155:0x0830, B:159:0x087d, B:161:0x0897, B:162:0x089d, B:163:0x09e7, B:165:0x09f7, B:166:0x09fe, B:168:0x0b79, B:172:0x0b88, B:174:0x0b98, B:175:0x0b9f, B:177:0x0bb8, B:178:0x0bc1, B:180:0x0bc7, B:182:0x0bd7, B:171:0x0b85, B:151:0x07bb, B:142:0x0763, B:136:0x0747, B:130:0x072b, B:122:0x0704, B:116:0x0666, B:110:0x0641, B:186:0x0be0, B:188:0x0be2, B:58:0x0317, B:52:0x02e7, B:46:0x02b7, B:40:0x0287, B:25:0x0208, B:16:0x01d5, B:10:0x01b9, B:94:0x05ec, B:96:0x0604, B:98:0x060a, B:99:0x060e, B:101:0x0614, B:104:0x0623, B:81:0x05b1, B:83:0x05c9, B:85:0x05cf, B:86:0x05d3, B:88:0x05d9, B:91:0x05e8), top: B:228:0x0001, inners: #1, #3, #4, #5, #6, #7, #8, #9, #12, #15, #16, #19, #21, #23, #24, #25, #26 }] */
    @Override // com.byazt.p763xd.InterfaceC10667i
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void mo52116vf() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Set<String> set;
        Set<String> set2;
        String str9;
        String str10;
        String str11;
        InterfaceC9809i interfaceC9809iM54313a;
        String str12;
        String str13;
        String str14;
        String str15;
        int i;
        Boolean boolValueOf;
        String str16;
        String str17;
        String str18;
        JSONObject jSONObject;
        String str19;
        Iterator<String> it;
        Iterator<String> it2;
        m52384t();
        this.f48919yw = true;
        this.f48760gt = this.f48893w.get("adlog_exception_batch", 100);
        this.f48775il = this.f48893w.get("url_stats", "api-access.pangolin-sdk-toutiao1.com");
        this.f48851ri = this.f48893w.get("open_mini_game", 1);
        this.f48814mv = this.f48893w.get("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        this.f48788jw = this.f48893w.get("enable_apm_pv", false);
        this.f48876to = this.f48893w.get("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.f48704b = this.f48893w.get("xpath", "");
        this.f48786jr = this.f48893w.get("data_time", 0L);
        this.f48734ef = this.f48893w.get("fetch_template", 3600);
        this.f48750fy = this.f48893w.get("vbtt", 5);
        this.f48859sh = this.f48893w.get("template_ids", this.f48840qb);
        this.f48700au = this.f48893w.get("pyload_h5", this.f48840qb);
        this.f48723dd = C7106po.m28736vf(this.f48893w.get("insert_js_config", this.f48840qb));
        this.f48869tc = this.f48893w.get("splash_check_type", 1);
        this.f48759gq = this.f48893w.get("adlog_debug", 0);
        this.f48769hz = this.f48893w.get("adlog_batch", 10);
        this.f48792kn = this.f48893w.get("adlog_interval", 5000L);
        this.f48829p = this.f48893w.get("splash_enable_rotate", 0);
        this.f48785jq = this.f48893w.get("enable_kite", 0);
        this.f48760gt = this.f48893w.get("adlog_exception_batch", 100);
        this.f48815my = this.f48893w.get("adlog_monitor", 1);
        this.f48870td = this.f48893w.get("enable_ttvideo", -1);
        this.f48920yz = this.f48893w.get("enable_zaid", 0);
        this.f48806mg = this.f48893w.get("player_stats_check_switch", 1);
        this.f48732e = this.f48893w.get("enable_cdn_opt", 0);
        this.f48900ww = this.f48893w.get("download_button_effect", 0);
        this.f48827ox = this.f48893w.get("enable_dl_ext", this.f48887vc);
        this.f48804m = this.f48893w.get("enable_oaid_frequency", 0);
        this.f48895wh = this.f48893w.get("ext_use_type", this.f48722da);
        this.f48811mq = this.f48893w.get("enable_glgpu", 0);
        this.f48889vf = this.f48893w.get("launch_strategy", 0);
        this.f48847r = this.f48893w.get("dl_popup_duration", 1000);
        this.f48857s = this.f48893w.get("opt_show_check", 0);
        this.f48794kx = C7834ot.m34562vf(this.f48893w.get("tpl_timeout_ctrl", ""), this.f48758gn);
        this.f48703az = this.f48893w.get("enableUChainDownLoad", 0);
        MultiWebview.setMaxWebViewCount(this.f48893w.get("open_webview_count", 0));
        String str20 = this.f48893w.get("digest", "");
        if (!TextUtils.isEmpty(str20)) {
            try {
                this.f48773if = new JSONObject(str20);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            str = this.f48893w.get("pitaya_general_settings", "");
            if (TextUtils.isEmpty(str)) {
                try {
                    this.f48911xz = new JSONObject(str);
                } catch (Exception e2) {
                    C8826qa.m41139vf(e2);
                }
                str2 = this.f48893w.get("dl_notification", "");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        this.f48923zi = new JSONObject(str2);
                    } catch (Exception unused) {
                    }
                }
                str3 = this.f48893w.get("live_stream_cof", "");
                if (TextUtils.isEmpty(str3)) {
                    try {
                        this.f48899wq = new JSONObject(str3);
                    } catch (Exception e3) {
                        C8826qa.m41125dt("parse exception", "e:" + e3.getMessage());
                    }
                    str4 = this.f48893w.get("volume", "");
                    if (!TextUtils.isEmpty(str4)) {
                        try {
                            this.f48777ir = new JSONObject(str4);
                        } catch (Exception unused2) {
                        }
                    }
                    String str21 = this.f48893w.get("brightness", "");
                    if (!TextUtils.isEmpty(str4)) {
                        try {
                            this.f48836pv = new JSONObject(str21);
                        } catch (Exception unused3) {
                        }
                    }
                    String str22 = this.f48893w.get("video_start", "");
                    if (!TextUtils.isEmpty(str4)) {
                        try {
                            this.f48860sl = new JSONObject(str22);
                        } catch (Exception unused4) {
                        }
                    }
                    this.f48874tm = this.f48893w.get("disable_show_url", 0);
                    str5 = this.f48893w.get("sensor_direction", "");
                    if (TextUtils.isEmpty(str5)) {
                        try {
                            this.f48852rj = new JSONObject(str5);
                        } catch (Exception e4) {
                            C8826qa.m41125dt("parse ex", "e:" + e4.getMessage());
                        }
                        str6 = this.f48893w.get("pitaya_business_conf", "");
                        if (TextUtils.isEmpty(str6)) {
                            try {
                                this.f48863su = new JSONObject(str6);
                            } catch (Exception e5) {
                                C8826qa.m41125dt("parse exception", "e:" + e5.getMessage());
                            }
                            str7 = this.f48893w.get("pitaya_applog_event_filter", "");
                            if (TextUtils.isEmpty(str7)) {
                                try {
                                    this.f48752gb = new JSONArray(str7);
                                } catch (Exception e6) {
                                    C8826qa.m41125dt("parse exception", "e:" + e6.getMessage());
                                }
                                str8 = this.f48893w.get("http_drop", "");
                                if (TextUtils.isEmpty(str8)) {
                                    try {
                                        this.f48913yb = new JSONObject(str8);
                                    } catch (Exception e7) {
                                        C8826qa.m41139vf(e7);
                                    }
                                    this.f48803lz = this.f48893w.get("stats_batch", 5);
                                    this.f48745fk = this.f48893w.get("max_memory_event_count", 10000);
                                    this.f48743fc = this.f48893w.get("switch_audio_focus", 0);
                                    this.f48906xj = this.f48893w.get("download_receiver_enable", 1);
                                    this.f48880ud = this.f48893w.get("event_switch", this.f48862st);
                                    this.f48695a = this.f48893w.get("pre_fetch_cnt", 10);
                                    this.f48824or = this.f48893w.get("if_both_open", 0);
                                    this.f48822oi = this.f48893w.get("tpl_infos", this.f48840qb);
                                    this.f48872tk = this.f48893w.get("gnd_prefetch_cache_ttl", 0L);
                                    this.f48926zv = this.f48893w.get("gnd_prefetch_cache_size", 5);
                                    this.f48762gz = this.f48893w.get("global_sample", 1.0f);
                                    this.f48726dg = this.f48893w.get("app_list_control", 0);
                                    this.f48890vi = this.f48893w.get("max_tpl_cnts", 100);
                                    this.f48783jl = this.f48893w.get("fetch_tpl_timeout_ctrl", 5000);
                                    this.f48790kd = this.f48893w.get("interact_show_after_time", 500);
                                    this.f48882uj = this.f48893w.get("fetch_tpl_timeout_ctrl_bad_device", 300);
                                    this.f48868tb = this.f48893w.get("tpl_render_error_rate_h5", 4.5f);
                                    this.f48710bt = this.f48893w.get("tpl_enable_render_timeout_opt", false);
                                    this.f48856rx = this.f48893w.get("tpl_render_error_rate_native", 1.0f);
                                    this.f48749fx = this.f48893w.get("enable", false);
                                    this.f48697ac = this.f48893w.get("mid_value", 8.5f);
                                    this.f48884ut = this.f48893w.get("low_value", 7.3f);
                                    this.f48707bm = this.f48893w.get("open_single_abi", false);
                                    this.f48907xn = this.f48893w.get("show_callback_mult", 0);
                                    this.f48886v = this.f48893w.get("webview_cache_count", 0);
                                    this.f48768hu = this.f48893w.get("webview_cache_count_v3", 0);
                                    this.f48838q = this.f48893w.get("webview_render_concurrent_count", 2);
                                    this.f48909xq = this.f48893w.get("policy_url", f48690j);
                                    this.f48902xc = Boolean.valueOf(this.f48893w.get("use_mediation_map", false));
                                    this.f48801ls = this.f48893w.get("hit_app_list_time", 0L);
                                    this.f48901x.clear();
                                    this.f48816n = this.f48893w.get("apm_pv_config", "");
                                    this.f48894we = this.f48893w.get("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
                                    this.f48705bh = this.f48893w.get("play_component_ugen_engine_url", "");
                                    this.f48830pb = this.f48893w.get("local_res_zip_url", "");
                                    this.f48698ag = this.f48893w.get("ad_pkg_info_url", "apps.bytesfield.com");
                                    this.f48802lw = this.f48893w.get("sp_key_if_sp_cache", 1);
                                    this.f48875tn = this.f48893w.get("express_gesture_enable", 0);
                                    this.f48826ot = this.f48893w.get("opt_click_chain", 0);
                                    this.f48718cp = this.f48893w.get("main_start_downloader", 0);
                                    this.f48712c = this.f48893w.get("app_express_gesture_priority", -1);
                                    this.f48771ic = this.f48893w.get("splash_close_text", "跳过");
                                    this.f48740f = this.f48893w.get("network_module", 1);
                                    C10813vf.m52863vf().m52865vf(this.f48740f == 2);
                                    this.f48751g = this.f48893w.get("web_upload_enable", 0);
                                    set = this.f48893w.get("web_upload_content_type", Collections.synchronizedSet(new HashSet()));
                                    this.f48747fo.clear();
                                    if (set != null && set.size() != 0) {
                                        it2 = set.iterator();
                                        while (it2.hasNext()) {
                                            this.f48747fo.add(it2.next());
                                        }
                                    }
                                    this.f48921z = this.f48893w.get("web_upload_send_restowv", 0);
                                    this.f48795l = this.f48893w.get("web_upload_max_single_file", 2);
                                    this.f48787ju = this.f48893w.get("web_upload_max_zip_file", 5);
                                    this.f48720cz = this.f48893w.get("web_upload_max_retry", 0);
                                    this.f48797lg = this.f48893w.get("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
                                    this.f48839qa = this.f48893w.get("web_upload_storage_type", 0);
                                    this.f48763h = this.f48893w.get("web_upload_report_only_wifi", 0);
                                    set2 = this.f48893w.get("hit_app_list_data", Collections.synchronizedSet(new HashSet()));
                                    if (set2 != null && !set2.isEmpty()) {
                                        it = set2.iterator();
                                        while (it.hasNext()) {
                                            this.f48901x.add(it.next());
                                        }
                                    }
                                    synchronized (this.f48914yf) {
                                        try {
                                            this.f48914yf.clear();
                                            Set<String> set3 = this.f48893w.get("scheme_list_data", Collections.synchronizedSet(new HashSet()));
                                            if (set3 != null && !set3.isEmpty()) {
                                                Iterator<String> it3 = set3.iterator();
                                                while (it3.hasNext()) {
                                                    this.f48914yf.add(it3.next());
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                    synchronized (this.f48721d) {
                                        try {
                                            this.f48721d.clear();
                                            Set<String> set4 = this.f48893w.get("top_scheme_list_data", Collections.synchronizedSet(new HashSet()));
                                            if (set4 != null && !set4.isEmpty()) {
                                                Iterator<String> it4 = set4.iterator();
                                                while (it4.hasNext()) {
                                                    this.f48721d.add(it4.next());
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                    String str23 = this.f48893w.get("download_sdk_config", "");
                                    this.f48879u = str23;
                                    if (!TextUtils.isEmpty(str23)) {
                                        try {
                                            this.f48820o = new JSONObject(this.f48879u);
                                        } catch (JSONException e8) {
                                            C8826qa.m41129t("TTSdkSettings", e8);
                                        }
                                        str9 = this.f48893w.get("thread_config", "");
                                        if (TextUtils.isEmpty(str9)) {
                                            try {
                                                this.f48903xd = new JSONObject(str9);
                                                C8140vf.m36744a();
                                            } catch (JSONException e9) {
                                                C8826qa.m41129t("TTSdkSettings", e9);
                                            }
                                            this.f48800ln = this.f48893w.get("call_stack_rate", 0.0f);
                                            this.f48844qr = this.f48893w.get("read_video_from_cache", 1);
                                            this.f48924zn = this.f48893w.get("brand_video_cache_count", 2);
                                            this.f48754gg = this.f48893w.get("enable_bw_screen_detection", false);
                                            this.f48866sz = this.f48893w.get("splash_card_show_max_count", 3);
                                            this.f48744fj = C10706a.m52505vf(this.f48893w.get("clog_config", this.f48840qb));
                                            this.f48696ab = C7885dt.m34863vf(this.f48893w.get("oncall_upload", ""));
                                            this.f48834po = this.f48893w.get("feedback_opt", 1);
                                            this.f48810mp = this.f48893w.get("check_live_room", false);
                                            this.f48853rl = this.f48893w.get("can_init_live", true);
                                            this.f48845qt = this.f48893w.get("new_app_list", false);
                                            str10 = this.f48893w.get("plugin_update_state", "");
                                            if (TextUtils.isEmpty(str10)) {
                                                try {
                                                    this.f48878ty = new JSONObject(str10);
                                                } catch (JSONException e10) {
                                                    C8826qa.m41139vf(e10);
                                                }
                                                str11 = this.f48893w.get("antispam_autoclick_detect", "");
                                                if (TextUtils.isEmpty(str11)) {
                                                    try {
                                                        this.f48807mi = new JSONObject(str11);
                                                        interfaceC9809iM54313a = C11117e.m54313a();
                                                    } catch (JSONException e11) {
                                                        C8826qa.m41139vf(e11);
                                                    }
                                                    if (interfaceC9809iM54313a != null) {
                                                        interfaceC9809iM54313a.updateHARSettings(this.f48807mi);
                                                        str12 = this.f48893w.get("plugin_retry_opt", "");
                                                        if (TextUtils.isEmpty(str12)) {
                                                            try {
                                                                this.f48846qw = new JSONObject(str12);
                                                            } catch (JSONException e12) {
                                                                C8826qa.m41139vf(e12);
                                                            }
                                                            str13 = this.f48893w.get("plugin_downloader_settings", "");
                                                            if (TextUtils.isEmpty(str13)) {
                                                                try {
                                                                    this.f48735ej = new JSONObject(str13);
                                                                } catch (JSONException e13) {
                                                                    C8826qa.m41139vf(e13);
                                                                }
                                                                str14 = this.f48893w.get("app_live_config", "");
                                                                if (!TextUtils.isEmpty(str14)) {
                                                                    try {
                                                                        this.f48922zc = C10663a.m52096vf(new JSONObject(str14));
                                                                    } catch (JSONException unused5) {
                                                                    }
                                                                }
                                                                str15 = this.f48893w.get("pglam", "");
                                                                if (TextUtils.isEmpty(str15)) {
                                                                    try {
                                                                        JSONObject jSONObject2 = new JSONObject(str15);
                                                                        this.f48739et = jSONObject2;
                                                                        C11141t.m54629vf(jSONObject2);
                                                                        f48694t = this.f48739et.optInt("pgl_4TypeEncrypt_close", 0);
                                                                        f48688dt = this.f48739et.optInt("pgl_soIntegrity_check", 0);
                                                                        f48689i = this.f48739et.optInt("pgl_soverfailstrategy_enable", 0);
                                                                    } catch (JSONException e14) {
                                                                        C8826qa.m41139vf(e14);
                                                                    }
                                                                    this.f48835pr = this.f48893w.get("pglam_main_enable", 0);
                                                                    this.f48917yr = this.f48893w.get("pglam_dns_check_enable", 0);
                                                                    this.f48864sv = this.f48893w.get("pglam_clazz_check", "");
                                                                    this.f48861sm = this.f48893w.get("ud_enable", 1);
                                                                    this.f48761gx = m52208wi().getInt("is_kv_cache_type", 0);
                                                                    this.f48733ed = m52208wi().getInt("kv_init_type", 0);
                                                                    this.f48798ll = this.f48893w.get("open_dl_type", 0);
                                                                    this.f48702ay = this.f48893w.get("app_dl_scheme_list", "");
                                                                    i = this.f48893w.get("lp_url_sw", 0);
                                                                    this.f48885uz = i;
                                                                    if (i == 1) {
                                                                        this.f48716cj = m52199jo().get("lp_list", "");
                                                                    }
                                                                    this.f48842qm = m52208wi().getString("md5", "");
                                                                    String string = m52208wi().getString("url", "");
                                                                    this.f48819nx = string;
                                                                    C10556t.m51583vf(this.f48842qm, string, this.f48758gn);
                                                                    boolValueOf = Boolean.valueOf(this.f48893w.get("rule_engine_enable", false));
                                                                    this.f48849rc = boolValueOf;
                                                                    try {
                                                                        if (boolValueOf.booleanValue()) {
                                                                            JSONArray jSONArray = new JSONArray(this.f48893w.get("rule_engine_list", ""));
                                                                            this.f48724de = jSONArray;
                                                                            C10446a.m50995vf(jSONArray, this.f48758gn);
                                                                        }
                                                                    } catch (Throwable unused6) {
                                                                    }
                                                                    this.f48746fm = this.f48893w.get("is_open_isw", 1);
                                                                    str16 = this.f48893w.get("live_sdk_conf", this.f48840qb);
                                                                    if (!TextUtils.isEmpty(str16)) {
                                                                        this.f48757gm = C7093m.m28565vf(str16);
                                                                    }
                                                                    this.f48912y = this.f48893w.get("npth_enable_type", 0);
                                                                    this.f48832pe = this.f48893w.get("scheme_get_type", 0);
                                                                    this.f48776in = this.f48893w.get("scheme_get_num", 1);
                                                                    this.f48813mu = this.f48893w.get("if_query_all_package", 0);
                                                                    this.f48738eo = this.f48893w.get("is_sp_send_meta", true);
                                                                    this.f48748fw = C10669mj.m52127vf(this.f48893w.get("opt_config", ""));
                                                                    this.f48828oy = C10668l.m52119vf(this.f48893w.get("user_interaction_config", ""));
                                                                    this.f48925zq = C10672w.m52169vf(this.f48893w.get("kv_config", ""));
                                                                    this.f48736el = this.f48893w.get("is_first_plugin_resources", false);
                                                                    this.f48715ci = this.f48893w.get("m_vids_join", 0);
                                                                    this.f48854rm = this.f48893w.get("mini_event_upload_version", 0);
                                                                    this.f48782jg = this.f48893w.get("bg_web_readd_t", C3774b.f5560a);
                                                                    this.f48725df = this.f48893w.get("title_priority", 0);
                                                                    this.f48883us = this.f48893w.get("splash_video_opt_enable", 0);
                                                                    this.f48837pw = this.f48893w.get("support_live_code", -1);
                                                                    this.f48825os = this.f48893w.get("gesture_through_enable", 0);
                                                                    this.f48781jc = this.f48893w.get("disable_effects", 0);
                                                                    this.f48818nn = this.f48893w.get("enable_layout_restrict", 0);
                                                                    this.f48753gd = this.f48893w.get("refresh_req_num", 2);
                                                                    this.f48848rb = this.f48893w.get("refresh_max_times", 1);
                                                                    this.f48770ib = this.f48893w.get("settings_open", 1);
                                                                    this.f48774ig = this.f48893w.get("shake_trigger_control", 0);
                                                                    this.f48892vz = this.f48893w.get("preload_switch", false);
                                                                    this.f48812mr = this.f48893w.get("cache_ana_lru_switch", false);
                                                                    this.f48766hj = this.f48893w.get("cache_ana_expire_switch", false);
                                                                    this.f48729dl = this.f48893w.get("preload_time_point", 0);
                                                                    this.f48896wi = this.f48893w.get("is_adapt_density", true);
                                                                    this.f48905xi = this.f48893w.get("is_adapt_landscape", true);
                                                                    this.f48784jo = this.f48893w.get("app_info_cache_switch", false);
                                                                    this.f48699am = this.f48893w.get("disable_easy_playable", true);
                                                                    this.f48778iu = this.f48893w.get("enable_target_34", 1);
                                                                    try {
                                                                        str19 = this.f48893w.get("dex_strategy", "");
                                                                        if (!TextUtils.isEmpty(str19)) {
                                                                            this.f48731dx = new JSONObject(str19);
                                                                        }
                                                                    } catch (JSONException unused7) {
                                                                    }
                                                                    this.f48891vp = this.f48893w.get("disable_repeat_render", true);
                                                                    this.f48793kw = this.f48893w.get("status_bar_adapt", 0);
                                                                    this.f48767hk = this.f48893w.get("jump_shield_short_duration", 1000);
                                                                    this.f48873tl = this.f48893w.get("replace_dummy_video", 1);
                                                                    this.f48780iz = this.f48893w.get("template_pull_timeout", -1);
                                                                    this.f48833pi = this.f48893w.get("template_pull_type", 0);
                                                                    this.f48904xg = this.f48893w.get("view_check_by_window", false);
                                                                    this.f48821of = this.f48893w.get("shake_twist_bind_show", false);
                                                                    this.f48779iw = this.f48893w.get("view_check_by_click", false);
                                                                    this.f48799lm = Boolean.valueOf(this.f48893w.get("node_line_enable", false));
                                                                    this.f48910xw = Boolean.valueOf(this.f48893w.get("node_line_detail_enable", false));
                                                                    C8826qa.m41136vf("Tme_node_line", " local n_l_en:" + this.f48799lm);
                                                                    C8826qa.m41136vf("Tme_node_line", " local n_l_d_en:" + this.f48910xw);
                                                                    this.f48706bl = this.f48893w.get("dynamic_ugen_v3", 0);
                                                                    this.f48805ma = this.f48893w.get("creative_ugen_v3", 0);
                                                                    this.f48809mn = this.f48893w.get("creative_ugen_v2", 0);
                                                                    this.f48871te = this.f48893w.get("enable", true);
                                                                    this.f48730dq = this.f48893w.get("session_enable", false);
                                                                    this.f48772ie = this.f48893w.get("feature_stack_rate", 0.0f);
                                                                    this.f48719cw = this.f48893w.get("view_traverse_depth", 20);
                                                                    this.f48850rd = this.f48893w.get("feature_chain_factor", 1.0f);
                                                                    this.f48823om = this.f48893w.get("feature_req_switch", 0);
                                                                    this.f48877tq = this.f48893w.get("ignore_query_result", false);
                                                                    m52213z(this.f48893w.get("lottie_composition_cache_size", 20));
                                                                    this.f48796lf = this.f48893w.get("lottie_image_cache_resource_limit", 30);
                                                                    this.f48888ve = this.f48893w.get("lottie_zip_download_disable", false) ? 1 : 0;
                                                                    m52356qa();
                                                                    this.f48755gh = this.f48893w.get("endcard_lazy", 0);
                                                                    this.f48765hc = this.f48893w.get("is_adapt_two_finger", 0);
                                                                    this.f48927zx = this.f48893w.get("enable_dynamic_clear_cache", true);
                                                                    C7123xj.m28993a(this.f48893w);
                                                                    C7116u.m28870a(this.f48893w);
                                                                    C7125y.m29029vf(this.f48893w);
                                                                    C7078gn.m27965vf(this.f48893w);
                                                                    C7110s.m28789vf(this.f48893w);
                                                                    C7084if.m28050a(this.f48893w);
                                                                    C7105p.m28734vf(this.f48893w);
                                                                    str17 = this.f48893w.get("video_cache_config", "");
                                                                    if (!TextUtils.isEmpty(str17)) {
                                                                        try {
                                                                            JSONObject jSONObject3 = new JSONObject(str17);
                                                                            this.f48915yk = jSONObject3;
                                                                            C11023vf.m53816vf(jSONObject3);
                                                                        } catch (JSONException e15) {
                                                                            C8826qa.m41139vf(e15);
                                                                        }
                                                                    }
                                                                    str18 = this.f48893w.get("log_rate_conf", "");
                                                                    if (!TextUtils.isEmpty(str18)) {
                                                                        try {
                                                                            this.f48855rp = new JSONObject(str18);
                                                                        } catch (Exception unused8) {
                                                                        }
                                                                    }
                                                                    try {
                                                                        this.f48714cf = this.f48893w.get("ad_slot_conf_block", "");
                                                                        jSONObject = new JSONObject(this.f48714cf);
                                                                        if (jSONObject.length() > 0) {
                                                                            this.f48831pd.clear();
                                                                            Iterator<String> itKeys = jSONObject.keys();
                                                                            while (itKeys.hasNext()) {
                                                                                String next = itKeys.next();
                                                                                this.f48831pd.put(next, jSONObject.opt(next));
                                                                            }
                                                                        }
                                                                    } catch (Exception unused9) {
                                                                    }
                                                                    m52193cz();
                                                                    C8852vf.m41216vf(true);
                                                                } else {
                                                                    this.f48835pr = this.f48893w.get("pglam_main_enable", 0);
                                                                    this.f48917yr = this.f48893w.get("pglam_dns_check_enable", 0);
                                                                    this.f48864sv = this.f48893w.get("pglam_clazz_check", "");
                                                                    this.f48861sm = this.f48893w.get("ud_enable", 1);
                                                                    this.f48761gx = m52208wi().getInt("is_kv_cache_type", 0);
                                                                    this.f48733ed = m52208wi().getInt("kv_init_type", 0);
                                                                    this.f48798ll = this.f48893w.get("open_dl_type", 0);
                                                                    this.f48702ay = this.f48893w.get("app_dl_scheme_list", "");
                                                                    i = this.f48893w.get("lp_url_sw", 0);
                                                                    this.f48885uz = i;
                                                                    if (i == 1) {
                                                                    }
                                                                    this.f48842qm = m52208wi().getString("md5", "");
                                                                    String string2 = m52208wi().getString("url", "");
                                                                    this.f48819nx = string2;
                                                                    C10556t.m51583vf(this.f48842qm, string2, this.f48758gn);
                                                                    boolValueOf = Boolean.valueOf(this.f48893w.get("rule_engine_enable", false));
                                                                    this.f48849rc = boolValueOf;
                                                                    if (boolValueOf.booleanValue()) {
                                                                    }
                                                                    this.f48746fm = this.f48893w.get("is_open_isw", 1);
                                                                    str16 = this.f48893w.get("live_sdk_conf", this.f48840qb);
                                                                    if (!TextUtils.isEmpty(str16)) {
                                                                    }
                                                                    this.f48912y = this.f48893w.get("npth_enable_type", 0);
                                                                    this.f48832pe = this.f48893w.get("scheme_get_type", 0);
                                                                    this.f48776in = this.f48893w.get("scheme_get_num", 1);
                                                                    this.f48813mu = this.f48893w.get("if_query_all_package", 0);
                                                                    this.f48738eo = this.f48893w.get("is_sp_send_meta", true);
                                                                    this.f48748fw = C10669mj.m52127vf(this.f48893w.get("opt_config", ""));
                                                                    this.f48828oy = C10668l.m52119vf(this.f48893w.get("user_interaction_config", ""));
                                                                    this.f48925zq = C10672w.m52169vf(this.f48893w.get("kv_config", ""));
                                                                    this.f48736el = this.f48893w.get("is_first_plugin_resources", false);
                                                                    this.f48715ci = this.f48893w.get("m_vids_join", 0);
                                                                    this.f48854rm = this.f48893w.get("mini_event_upload_version", 0);
                                                                    this.f48782jg = this.f48893w.get("bg_web_readd_t", C3774b.f5560a);
                                                                    this.f48725df = this.f48893w.get("title_priority", 0);
                                                                    this.f48883us = this.f48893w.get("splash_video_opt_enable", 0);
                                                                    this.f48837pw = this.f48893w.get("support_live_code", -1);
                                                                    this.f48825os = this.f48893w.get("gesture_through_enable", 0);
                                                                    this.f48781jc = this.f48893w.get("disable_effects", 0);
                                                                    this.f48818nn = this.f48893w.get("enable_layout_restrict", 0);
                                                                    this.f48753gd = this.f48893w.get("refresh_req_num", 2);
                                                                    this.f48848rb = this.f48893w.get("refresh_max_times", 1);
                                                                    this.f48770ib = this.f48893w.get("settings_open", 1);
                                                                    this.f48774ig = this.f48893w.get("shake_trigger_control", 0);
                                                                    this.f48892vz = this.f48893w.get("preload_switch", false);
                                                                    this.f48812mr = this.f48893w.get("cache_ana_lru_switch", false);
                                                                    this.f48766hj = this.f48893w.get("cache_ana_expire_switch", false);
                                                                    this.f48729dl = this.f48893w.get("preload_time_point", 0);
                                                                    this.f48896wi = this.f48893w.get("is_adapt_density", true);
                                                                    this.f48905xi = this.f48893w.get("is_adapt_landscape", true);
                                                                    this.f48784jo = this.f48893w.get("app_info_cache_switch", false);
                                                                    this.f48699am = this.f48893w.get("disable_easy_playable", true);
                                                                    this.f48778iu = this.f48893w.get("enable_target_34", 1);
                                                                    str19 = this.f48893w.get("dex_strategy", "");
                                                                    if (!TextUtils.isEmpty(str19)) {
                                                                    }
                                                                    this.f48891vp = this.f48893w.get("disable_repeat_render", true);
                                                                    this.f48793kw = this.f48893w.get("status_bar_adapt", 0);
                                                                    this.f48767hk = this.f48893w.get("jump_shield_short_duration", 1000);
                                                                    this.f48873tl = this.f48893w.get("replace_dummy_video", 1);
                                                                    this.f48780iz = this.f48893w.get("template_pull_timeout", -1);
                                                                    this.f48833pi = this.f48893w.get("template_pull_type", 0);
                                                                    this.f48904xg = this.f48893w.get("view_check_by_window", false);
                                                                    this.f48821of = this.f48893w.get("shake_twist_bind_show", false);
                                                                    this.f48779iw = this.f48893w.get("view_check_by_click", false);
                                                                    this.f48799lm = Boolean.valueOf(this.f48893w.get("node_line_enable", false));
                                                                    this.f48910xw = Boolean.valueOf(this.f48893w.get("node_line_detail_enable", false));
                                                                    C8826qa.m41136vf("Tme_node_line", " local n_l_en:" + this.f48799lm);
                                                                    C8826qa.m41136vf("Tme_node_line", " local n_l_d_en:" + this.f48910xw);
                                                                    this.f48706bl = this.f48893w.get("dynamic_ugen_v3", 0);
                                                                    this.f48805ma = this.f48893w.get("creative_ugen_v3", 0);
                                                                    this.f48809mn = this.f48893w.get("creative_ugen_v2", 0);
                                                                    this.f48871te = this.f48893w.get("enable", true);
                                                                    this.f48730dq = this.f48893w.get("session_enable", false);
                                                                    this.f48772ie = this.f48893w.get("feature_stack_rate", 0.0f);
                                                                    this.f48719cw = this.f48893w.get("view_traverse_depth", 20);
                                                                    this.f48850rd = this.f48893w.get("feature_chain_factor", 1.0f);
                                                                    this.f48823om = this.f48893w.get("feature_req_switch", 0);
                                                                    this.f48877tq = this.f48893w.get("ignore_query_result", false);
                                                                    m52213z(this.f48893w.get("lottie_composition_cache_size", 20));
                                                                    this.f48796lf = this.f48893w.get("lottie_image_cache_resource_limit", 30);
                                                                    this.f48888ve = this.f48893w.get("lottie_zip_download_disable", false) ? 1 : 0;
                                                                    m52356qa();
                                                                    this.f48755gh = this.f48893w.get("endcard_lazy", 0);
                                                                    this.f48765hc = this.f48893w.get("is_adapt_two_finger", 0);
                                                                    this.f48927zx = this.f48893w.get("enable_dynamic_clear_cache", true);
                                                                    C7123xj.m28993a(this.f48893w);
                                                                    C7116u.m28870a(this.f48893w);
                                                                    C7125y.m29029vf(this.f48893w);
                                                                    C7078gn.m27965vf(this.f48893w);
                                                                    C7110s.m28789vf(this.f48893w);
                                                                    C7084if.m28050a(this.f48893w);
                                                                    C7105p.m28734vf(this.f48893w);
                                                                    str17 = this.f48893w.get("video_cache_config", "");
                                                                    if (!TextUtils.isEmpty(str17)) {
                                                                    }
                                                                    str18 = this.f48893w.get("log_rate_conf", "");
                                                                    if (!TextUtils.isEmpty(str18)) {
                                                                    }
                                                                    this.f48714cf = this.f48893w.get("ad_slot_conf_block", "");
                                                                    jSONObject = new JSONObject(this.f48714cf);
                                                                    if (jSONObject.length() > 0) {
                                                                    }
                                                                    m52193cz();
                                                                    C8852vf.m41216vf(true);
                                                                }
                                                            } else {
                                                                str14 = this.f48893w.get("app_live_config", "");
                                                                if (!TextUtils.isEmpty(str14)) {
                                                                }
                                                                str15 = this.f48893w.get("pglam", "");
                                                                if (TextUtils.isEmpty(str15)) {
                                                                }
                                                            }
                                                        } else {
                                                            str13 = this.f48893w.get("plugin_downloader_settings", "");
                                                            if (TextUtils.isEmpty(str13)) {
                                                            }
                                                        }
                                                    } else {
                                                        str12 = this.f48893w.get("plugin_retry_opt", "");
                                                        if (TextUtils.isEmpty(str12)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                str11 = this.f48893w.get("antispam_autoclick_detect", "");
                                                if (TextUtils.isEmpty(str11)) {
                                                }
                                            }
                                        } else {
                                            this.f48800ln = this.f48893w.get("call_stack_rate", 0.0f);
                                            this.f48844qr = this.f48893w.get("read_video_from_cache", 1);
                                            this.f48924zn = this.f48893w.get("brand_video_cache_count", 2);
                                            this.f48754gg = this.f48893w.get("enable_bw_screen_detection", false);
                                            this.f48866sz = this.f48893w.get("splash_card_show_max_count", 3);
                                            this.f48744fj = C10706a.m52505vf(this.f48893w.get("clog_config", this.f48840qb));
                                            this.f48696ab = C7885dt.m34863vf(this.f48893w.get("oncall_upload", ""));
                                            this.f48834po = this.f48893w.get("feedback_opt", 1);
                                            this.f48810mp = this.f48893w.get("check_live_room", false);
                                            this.f48853rl = this.f48893w.get("can_init_live", true);
                                            this.f48845qt = this.f48893w.get("new_app_list", false);
                                            str10 = this.f48893w.get("plugin_update_state", "");
                                            if (TextUtils.isEmpty(str10)) {
                                            }
                                        }
                                    } else {
                                        str9 = this.f48893w.get("thread_config", "");
                                        if (TextUtils.isEmpty(str9)) {
                                        }
                                    }
                                } else {
                                    this.f48803lz = this.f48893w.get("stats_batch", 5);
                                    this.f48745fk = this.f48893w.get("max_memory_event_count", 10000);
                                    this.f48743fc = this.f48893w.get("switch_audio_focus", 0);
                                    this.f48906xj = this.f48893w.get("download_receiver_enable", 1);
                                    this.f48880ud = this.f48893w.get("event_switch", this.f48862st);
                                    this.f48695a = this.f48893w.get("pre_fetch_cnt", 10);
                                    this.f48824or = this.f48893w.get("if_both_open", 0);
                                    this.f48822oi = this.f48893w.get("tpl_infos", this.f48840qb);
                                    this.f48872tk = this.f48893w.get("gnd_prefetch_cache_ttl", 0L);
                                    this.f48926zv = this.f48893w.get("gnd_prefetch_cache_size", 5);
                                    this.f48762gz = this.f48893w.get("global_sample", 1.0f);
                                    this.f48726dg = this.f48893w.get("app_list_control", 0);
                                    this.f48890vi = this.f48893w.get("max_tpl_cnts", 100);
                                    this.f48783jl = this.f48893w.get("fetch_tpl_timeout_ctrl", 5000);
                                    this.f48790kd = this.f48893w.get("interact_show_after_time", 500);
                                    this.f48882uj = this.f48893w.get("fetch_tpl_timeout_ctrl_bad_device", 300);
                                    this.f48868tb = this.f48893w.get("tpl_render_error_rate_h5", 4.5f);
                                    this.f48710bt = this.f48893w.get("tpl_enable_render_timeout_opt", false);
                                    this.f48856rx = this.f48893w.get("tpl_render_error_rate_native", 1.0f);
                                    this.f48749fx = this.f48893w.get("enable", false);
                                    this.f48697ac = this.f48893w.get("mid_value", 8.5f);
                                    this.f48884ut = this.f48893w.get("low_value", 7.3f);
                                    this.f48707bm = this.f48893w.get("open_single_abi", false);
                                    this.f48907xn = this.f48893w.get("show_callback_mult", 0);
                                    this.f48886v = this.f48893w.get("webview_cache_count", 0);
                                    this.f48768hu = this.f48893w.get("webview_cache_count_v3", 0);
                                    this.f48838q = this.f48893w.get("webview_render_concurrent_count", 2);
                                    this.f48909xq = this.f48893w.get("policy_url", f48690j);
                                    this.f48902xc = Boolean.valueOf(this.f48893w.get("use_mediation_map", false));
                                    this.f48801ls = this.f48893w.get("hit_app_list_time", 0L);
                                    this.f48901x.clear();
                                    this.f48816n = this.f48893w.get("apm_pv_config", "");
                                    this.f48894we = this.f48893w.get("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
                                    this.f48705bh = this.f48893w.get("play_component_ugen_engine_url", "");
                                    this.f48830pb = this.f48893w.get("local_res_zip_url", "");
                                    this.f48698ag = this.f48893w.get("ad_pkg_info_url", "apps.bytesfield.com");
                                    this.f48802lw = this.f48893w.get("sp_key_if_sp_cache", 1);
                                    this.f48875tn = this.f48893w.get("express_gesture_enable", 0);
                                    this.f48826ot = this.f48893w.get("opt_click_chain", 0);
                                    this.f48718cp = this.f48893w.get("main_start_downloader", 0);
                                    this.f48712c = this.f48893w.get("app_express_gesture_priority", -1);
                                    this.f48771ic = this.f48893w.get("splash_close_text", "跳过");
                                    this.f48740f = this.f48893w.get("network_module", 1);
                                    C10813vf.m52863vf().m52865vf(this.f48740f == 2);
                                    this.f48751g = this.f48893w.get("web_upload_enable", 0);
                                    set = this.f48893w.get("web_upload_content_type", Collections.synchronizedSet(new HashSet()));
                                    this.f48747fo.clear();
                                    if (set != null) {
                                        it2 = set.iterator();
                                        while (it2.hasNext()) {
                                        }
                                    }
                                    this.f48921z = this.f48893w.get("web_upload_send_restowv", 0);
                                    this.f48795l = this.f48893w.get("web_upload_max_single_file", 2);
                                    this.f48787ju = this.f48893w.get("web_upload_max_zip_file", 5);
                                    this.f48720cz = this.f48893w.get("web_upload_max_retry", 0);
                                    this.f48797lg = this.f48893w.get("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
                                    this.f48839qa = this.f48893w.get("web_upload_storage_type", 0);
                                    this.f48763h = this.f48893w.get("web_upload_report_only_wifi", 0);
                                    set2 = this.f48893w.get("hit_app_list_data", Collections.synchronizedSet(new HashSet()));
                                    if (set2 != null) {
                                        it = set2.iterator();
                                        while (it.hasNext()) {
                                        }
                                    }
                                    synchronized (this.f48914yf) {
                                    }
                                }
                            } else {
                                str8 = this.f48893w.get("http_drop", "");
                                if (TextUtils.isEmpty(str8)) {
                                }
                            }
                        } else {
                            str7 = this.f48893w.get("pitaya_applog_event_filter", "");
                            if (TextUtils.isEmpty(str7)) {
                            }
                        }
                    } else {
                        str6 = this.f48893w.get("pitaya_business_conf", "");
                        if (TextUtils.isEmpty(str6)) {
                        }
                    }
                } else {
                    str4 = this.f48893w.get("volume", "");
                    if (!TextUtils.isEmpty(str4)) {
                    }
                    String str212 = this.f48893w.get("brightness", "");
                    if (!TextUtils.isEmpty(str4)) {
                    }
                    String str222 = this.f48893w.get("video_start", "");
                    if (!TextUtils.isEmpty(str4)) {
                    }
                    this.f48874tm = this.f48893w.get("disable_show_url", 0);
                    str5 = this.f48893w.get("sensor_direction", "");
                    if (TextUtils.isEmpty(str5)) {
                    }
                }
            } else {
                str2 = this.f48893w.get("dl_notification", "");
                if (!TextUtils.isEmpty(str2)) {
                }
                str3 = this.f48893w.get("live_stream_cof", "");
                if (TextUtils.isEmpty(str3)) {
                }
            }
        } else {
            str = this.f48893w.get("pitaya_general_settings", "");
            if (TextUtils.isEmpty(str)) {
            }
        }
    }

    /* JADX INFO: renamed from: qa */
    public void m52356qa() {
        C9507w.m45465vf().m45467vf(this.f48893w.get("req_exemption_cfg", ""));
    }

    /* JADX INFO: renamed from: cz */
    public static void m52193cz() {
        C10674z c10674zM44357a = C9390c.m44357a();
        if (c10674zM44357a != null) {
            boolean zM52259fc = c10674zM44357a.m52259fc();
            if (C9291t.m43897a(C9420y.m44864qa().m44927po()).booleanValue(1) != zM52259fc) {
                C9420y.m44864qa().m44927po().apply(C9289dt.m43885vf().m43888vf(10).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("downloadPath", C7172g.m29374vf(zM52259fc))).m43887a());
            }
            if (c10674zM44357a.f48853rl && c10674zM44357a.f48757gm != null) {
                C9285a.m43852vf().m43853a();
            }
            C9406n.m44686t();
            C10075vf.m49046vf().m49047vf(C9390c.getContext());
            C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.xd.z.1
                @Override // java.lang.Runnable
                public void run() {
                    C7646t.m33134vf().m33150vf(C9390c.m44357a().m52428yb());
                }
            }, C3774b.f5560a);
        }
    }

    /* JADX INFO: renamed from: dt */
    private static C10671vf m52194dt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("code_id");
        boolean zM54704vf = C11149yz.m54704vf(jSONObject, "enable_bidding_cache", false);
        long jM54696vf = C11149yz.m54696vf(jSONObject, "bidding_cache_skip_time", 0L);
        boolean zM54704vf2 = C11149yz.m54704vf(jSONObject, "enable_bidding_pre_fetch", false);
        int iM54695vf = C11149yz.m54695vf(jSONObject, "auto_play", 1);
        int iM54695vf2 = C11149yz.m54695vf(jSONObject, "rv_preload", 2);
        int iM54695vf3 = C11149yz.m54695vf(jSONObject, "nv_preload", 1);
        int iM54695vf4 = C11149yz.m54695vf(jSONObject, "sp_preload", 0);
        int iM54695vf5 = C11149yz.m54695vf(jSONObject, "skip_time_displayed", 0);
        int iM54695vf6 = C11149yz.m54695vf(jSONObject, "reg_creative_control", 1);
        int iM54695vf7 = C11149yz.m54695vf(jSONObject, "rv_skip_time", 0);
        int iM54695vf8 = C11149yz.m54695vf(jSONObject, "iv_skip_time", 0);
        int iM54695vf9 = C11149yz.m54695vf(jSONObject, "stop_time", 1500);
        boolean zM54704vf3 = C11149yz.m54704vf(jSONObject, "close_on_click", false);
        int iM54695vf10 = C11149yz.m54695vf(jSONObject, "splash_load_type", 2);
        int iM54695vf11 = C11149yz.m54695vf(jSONObject, "splash_buffer_time", 100);
        int iM54695vf12 = C11149yz.m54695vf(jSONObject, "time_out_control", 2000);
        int iM54695vf13 = C11149yz.m54695vf(jSONObject, "time_out_control_type", 0);
        int iM54695vf14 = C11149yz.m54695vf(jSONObject, "slot_type", -1);
        return C10671vf.m52146vf().m52164vf(strOptString).m52167y(iM54695vf).m52152g(iM54695vf2).m52151fo(iM54695vf3).m52168z(iM54695vf5).m52156l(iM54695vf6).m52166w(iM54695vf7).m52150dt(iM54695vf4).m52154i(iM54695vf9).m52160t(iM54695vf12).m52155ju(iM54695vf10).m52153h(iM54695vf11).m52158mj(iM54695vf8).m52161t(zM54704vf3).m52157lg(iM54695vf13).m52163vf(jM54696vf).m52149a(zM54704vf).m52165vf(zM54704vf2).m52148a(iM54695vf14).m52162vf(C11149yz.m54695vf(jSONObject, "refresh_rit_sw", 0));
    }

    /* JADX INFO: renamed from: i */
    private void m52198i(JSONObject jSONObject) {
        Object objRemove = jSONObject.remove("ad_slot_conf_list");
        Object objRemove2 = jSONObject.remove("ad_slot_conf_block");
        String string = jSONObject.toString();
        try {
            jSONObject.putOpt("ad_slot_conf_list", objRemove);
            jSONObject.putOpt("ad_slot_conf_block", objRemove2);
            this.f48701aw = new JSONObject(string);
            m52384t().put("settings_json_str", C8831vf.m41160a(string));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p763xd.InterfaceC10667i
    /* JADX INFO: renamed from: t */
    public void mo52115t(final JSONObject jSONObject) {
        C7462i.a aVar;
        C7462i.a aVar2;
        m52198i(jSONObject);
        this.f48894we = m52205vf(jSONObject, "dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        this.f48705bh = jSONObject.optString("play_component_ugen_engine_url", "");
        this.f48717cm = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
        this.f48876to = jSONObject.optString("app_log_url", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.f48704b = jSONObject.optString("xpath");
        this.f48773if = jSONObject.optJSONObject("digest");
        this.f48786jr = jSONObject.optLong("data_time");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
        C7462i.a aVar3 = new C7462i.a();
        if (jSONObjectOptJSONObject != null) {
            aVar3.m31790vf(jSONObjectOptJSONObject.optLong("duration") * 1000);
            aVar3.m31789vf(jSONObjectOptJSONObject.optInt("max"));
            aVar3.m31788vf((float) jSONObjectOptJSONObject.optDouble("agg_multiple"));
        }
        this.f48750fy = jSONObject.optInt("vbtt", 5);
        this.f48734ef = jSONObject.optInt("fetch_tpl_interval", 3600);
        this.f48909xq = jSONObject.optString("privacy_url", f48690j);
        this.f48902xc = Boolean.valueOf(jSONObject.optBoolean("use_mediation_map"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
        if (jSONObjectOptJSONObject2 != null) {
            aVar3.m31791vf(jSONObjectOptJSONObject2.optString("version"));
            aVar3.m31781a(jSONObjectOptJSONObject2.optString(RemoteMessageConst.MessageBody.PARAM));
        } else {
            C7462i.m31753vf().m31769mj();
        }
        this.f48844qr = jSONObject.optInt("read_video_from_cache", 1);
        this.f48754gg = jSONObject.optBoolean("enable_bw_screen_detection", false);
        m52207w(jSONObject.optJSONObject("web_upload"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
        this.f48855rp = jSONObjectOptJSONObject3;
        if (jSONObjectOptJSONObject3 != null) {
            this.f48762gz = (float) jSONObjectOptJSONObject3.optDouble("global_sample", 1.0d);
            if (this.f48855rp.has("call_stack_rate")) {
                this.f48800ln = (float) this.f48855rp.optDouble("call_stack_rate");
            } else {
                this.f48800ln = this.f48762gz;
            }
        } else {
            this.f48762gz = 1.0f;
        }
        this.f48772ie = 0.0f;
        this.f48719cw = 20;
        this.f48850rd = 1.0f;
        this.f48823om = 0;
        JSONObject jSONObject2 = this.f48855rp;
        if (jSONObject2 != null) {
            this.f48772ie = (float) jSONObject2.optDouble("feature_stack_rate", 0.0d);
            this.f48719cw = this.f48855rp.optInt("view_traverse_depth", 20);
            this.f48850rd = (float) this.f48855rp.optDouble("feature_chain_factor", 1.0d);
            this.f48823om = this.f48855rp.optInt("feature_req_switch", 0);
        }
        this.f48700au = jSONObject.optString("pyload_h5");
        this.f48723dd = C7106po.m28737vf(jSONObject.optJSONObject("insert_js_config"));
        this.f48869tc = m52200mj(jSONObject);
        C8826qa.m41125dt("splashLoad", "setting-》mSplashCheckType=" + this.f48869tc);
        this.f48824or = jSONObject.optInt("if_both_open", 0);
        this.f48727dh = jSONObject.optInt("support_tnc", Integer.MAX_VALUE);
        this.f48726dg = jSONObject.optInt("al", 1);
        this.f48890vi = jSONObject.optInt("max_tpl_cnts", 100);
        C7463t.m31802vf().m31808a(jSONObject);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject4 != null) {
            this.f48775il = jSONObjectOptJSONObject4.optString("stats_url", "api-access.pangolin-sdk-toutiao1.com");
            this.f48851ri = jSONObjectOptJSONObject4.optInt("mini_game_preload", 1);
            this.f48814mv = jSONObjectOptJSONObject4.optString("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
            this.f48788jw = jSONObjectOptJSONObject4.optBoolean("enable_apm_pv", false);
            this.f48707bm = jSONObjectOptJSONObject4.optBoolean("open_single_abi", false);
            this.f48907xn = jSONObjectOptJSONObject4.optBoolean("show_callback_mult", false) ? 1 : 0;
            this.f48783jl = jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl", 5000);
            this.f48790kd = jSONObjectOptJSONObject4.optInt("interact_show_after_time", 500);
            this.f48882uj = jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl_bad_device", 300);
            this.f48868tb = (float) jSONObjectOptJSONObject4.optDouble("tpl_render_error_rate_h5", 4.5d);
            this.f48856rx = (float) jSONObjectOptJSONObject4.optDouble("tpl_render_error_rate_native", 1.0d);
            this.f48710bt = jSONObjectOptJSONObject4.optBoolean("tpl_enable_render_timeout_opt", false);
            String strOptString = jSONObjectOptJSONObject4.optString("tpl_timeout_ctrl");
            if (!TextUtils.isEmpty(strOptString)) {
                this.f48794kx = C7834ot.m34562vf(strOptString, this.f48758gn);
            }
            this.f48802lw = jSONObjectOptJSONObject4.optInt("if_sp_cache", 1);
            aVar3.m31793vf(jSONObjectOptJSONObject4.optBoolean("is_spl_cache_remove_change", false));
            this.f48875tn = jSONObjectOptJSONObject4.optInt("express_gesture_enable", 0);
            this.f48826ot = jSONObjectOptJSONObject4.optInt("opt_click_chain", 0);
            this.f48718cp = jSONObjectOptJSONObject4.optInt("main_start_downloader", 0);
            this.f48712c = jSONObjectOptJSONObject4.optInt("app_express_gesture_priority", -1);
            this.f48886v = jSONObjectOptJSONObject4.optInt("webview_cache_count", 0);
            this.f48768hu = jSONObjectOptJSONObject4.optInt("webview_cache_count_v3", 0);
            this.f48838q = jSONObjectOptJSONObject4.optInt("webview_render_concurrent_count", 2);
            this.f48829p = jSONObjectOptJSONObject4.optInt("splash_enable_rotate", 0);
            this.f48698ag = jSONObjectOptJSONObject4.optString("ad_pkg_info_url", "apps.bytesfield.com");
            this.f48771ic = jSONObjectOptJSONObject4.optString("splash_close_text", "跳过");
            this.f48740f = jSONObjectOptJSONObject4.optInt("network_module", 1);
            aVar3.m31780a(jSONObjectOptJSONObject4.optInt("cypher_version", DXError.DXERROR_PIPELINE_EXCEPTION_RUNTIMECONTEXT_NULL));
            C10813vf.m52863vf().m52865vf(this.f48740f != 2);
            this.f48759gq = jSONObjectOptJSONObject4.optInt("adlog_debug", 0);
            this.f48769hz = jSONObjectOptJSONObject4.optInt("adlog_batch", 10);
            this.f48792kn = jSONObjectOptJSONObject4.optLong("adlog_interval", 5000L);
            this.f48785jq = jSONObjectOptJSONObject4.optInt("enable_kite", 0);
            this.f48760gt = jSONObjectOptJSONObject4.optInt("adlog_exception_batch", 100);
            this.f48815my = jSONObjectOptJSONObject4.optInt("adlog_monitor", 1);
            this.f48870td = jSONObjectOptJSONObject4.optInt("enable_ttvideo", -1);
            this.f48920yz = jSONObjectOptJSONObject4.optInt("enable_zaid", 0);
            this.f48806mg = jSONObjectOptJSONObject4.optInt("player_stats_check_switch", 1);
            this.f48732e = jSONObjectOptJSONObject4.optInt("enable_cdn_opt", 0);
            this.f48900ww = jSONObjectOptJSONObject4.optInt("download_button_effect", 0);
            this.f48895wh = jSONObjectOptJSONObject4.optLong("ext_use_type", this.f48722da);
            this.f48811mq = jSONObjectOptJSONObject4.optInt("enable_glgpu", 0);
            this.f48827ox = jSONObjectOptJSONObject4.optInt("enable_dl_ext", this.f48887vc);
            this.f48804m = jSONObjectOptJSONObject4.optInt("enable_oaid_frequency", 0);
            this.f48906xj = jSONObjectOptJSONObject4.optInt("download_receiver_enable", 1);
            this.f48889vf = jSONObjectOptJSONObject4.optInt("launch_strategy", 0);
            this.f48847r = jSONObjectOptJSONObject4.optInt("dl_popup_duration", 1000);
            this.f48857s = jSONObjectOptJSONObject4.optInt("opt_show_check", 0);
            this.f48774ig = jSONObjectOptJSONObject4.optInt("shake_trigger_control", 0);
            this.f48911xz = jSONObjectOptJSONObject4.optJSONObject("pitaya_general_settings");
            this.f48913yb = jSONObjectOptJSONObject4.optJSONObject("http_drop");
            this.f48803lz = jSONObjectOptJSONObject4.optInt("stats_batch", 5);
            this.f48745fk = jSONObjectOptJSONObject4.optInt("max_memory_event_count", 10000);
            this.f48899wq = jSONObjectOptJSONObject4.optJSONObject("live_stream_cof");
            this.f48923zi = jSONObjectOptJSONObject4.optJSONObject("dl_notification");
            this.f48874tm = jSONObjectOptJSONObject4.optInt("disable_show_url", 0);
            this.f48777ir = jSONObjectOptJSONObject4.optJSONObject("volume");
            this.f48836pv = jSONObjectOptJSONObject4.optJSONObject("brightness");
            this.f48860sl = jSONObjectOptJSONObject4.optJSONObject("video_start");
            this.f48852rj = jSONObjectOptJSONObject4.optJSONObject("sensor_direction");
            this.f48863su = jSONObjectOptJSONObject4.optJSONObject("pitaya_business_conf");
            this.f48752gb = jSONObjectOptJSONObject4.optJSONArray("pitaya_applog_event_filter");
            aVar3.m31786t(jSONObjectOptJSONObject4.optInt("spl_cache_conf", 30));
            aVar3.m31782dt(jSONObjectOptJSONObject4.optInt("spl_thread_conf", 1));
            aVar3.m31784i(jSONObjectOptJSONObject4.optInt("spl_common_conf", 0));
            aVar3.m31795w(jSONObjectOptJSONObject4.optInt("spl_cache_expired", 0));
            aVar3.m31787t(jSONObjectOptJSONObject4.optString("drop_cache_black_conf", ""));
            aVar3.m31792vf(this.f48863su);
            aVar3.m31785mj(jSONObjectOptJSONObject4.optInt("splash_render_timeout_backup", 100));
            C7477vf.vf vfVar = new C7477vf.vf();
            vfVar.m31873vf(jSONObjectOptJSONObject4.optInt("store_isolate_conf", 3));
            vfVar.m31874vf();
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("client_intelligence_conf");
            if (jSONObjectOptJSONObject5 != null) {
                this.f48897wj = jSONObjectOptJSONObject5.optBoolean("net_rating");
                this.f48764hb = jSONObjectOptJSONObject5.optJSONObject("net_rating_config");
                this.f48742fb = jSONObjectOptJSONObject5.optBoolean("device_rating");
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("bytebench_rating");
            if (jSONObjectOptJSONObject6 != null) {
                this.f48749fx = jSONObjectOptJSONObject6.optBoolean("enable");
                aVar = aVar3;
                this.f48697ac = (float) jSONObjectOptJSONObject6.optDouble("mid_value");
                this.f48884ut = (float) jSONObjectOptJSONObject6.optDouble("low_value");
            } else {
                aVar = aVar3;
            }
            this.f48871te = true;
            this.f48817ni.add(1);
            this.f48817ni.add(3);
            this.f48817ni.add(5);
            this.f48730dq = true;
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("realtime_feature");
            if (jSONObjectOptJSONObject7 != null) {
                this.f48871te = jSONObjectOptJSONObject7.optBoolean("enable", true);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject7.optJSONArray("time_window");
                this.f48817ni.clear();
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        this.f48817ni.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                    }
                } else {
                    this.f48817ni.add(1);
                    this.f48817ni.add(3);
                    this.f48817ni.add(5);
                }
                this.f48730dq = jSONObjectOptJSONObject7.optBoolean("session_enable", false);
            }
            JSONObject jSONObject3 = this.f48855rp;
            if (jSONObject3 == null || !jSONObject3.has("feature_stack_rate")) {
                this.f48772ie = (float) jSONObjectOptJSONObject4.optDouble("feature_stack_rate", this.f48772ie);
            }
            JSONObject jSONObject4 = this.f48855rp;
            if (jSONObject4 == null || !jSONObject4.has("view_traverse_depth")) {
                this.f48719cw = jSONObjectOptJSONObject4.optInt("view_traverse_depth", this.f48719cw);
            }
            JSONObject jSONObject5 = this.f48855rp;
            if (jSONObject5 == null || !jSONObject5.has("feature_chain_factor")) {
                this.f48850rd = (float) jSONObjectOptJSONObject4.optDouble("feature_chain_factor", this.f48850rd);
            }
            JSONObject jSONObject6 = this.f48855rp;
            if (jSONObject6 == null || !jSONObject6.has("feature_req_switch")) {
                this.f48823om = jSONObjectOptJSONObject4.optInt("feature_req_switch", this.f48823om);
            }
            this.f48880ud = jSONObjectOptJSONObject4.optInt("event_switch", this.f48862st);
            this.f48743fc = jSONObjectOptJSONObject4.optInt("switch_audio_focus", 0);
            this.f48816n = jSONObjectOptJSONObject4.optString("apm_pv_config", "");
            this.f48866sz = jSONObjectOptJSONObject4.optInt("splash_card_show_max_count", 3);
            this.f48695a = jSONObjectOptJSONObject4.optInt("pre_fetch_cnt", 10);
            this.f48926zv = jSONObjectOptJSONObject4.optInt("gnd_prefetch_cache_size", 5);
            this.f48872tk = jSONObjectOptJSONObject4.optLong("gnd_prefetch_cache_ttl", 0L);
            this.f48908xp = C7872vf.m34734vf(jSONObjectOptJSONObject4.optJSONObject("white_check_config"));
            this.f48832pe = jSONObjectOptJSONObject4.optInt("scheme_get_type", 0);
            this.f48776in = jSONObjectOptJSONObject4.optInt("scheme_get_num", 1);
            this.f48813mu = jSONObjectOptJSONObject4.optInt("if_query_all_package", 0);
            this.f48744fj = C10706a.m52506vf(jSONObjectOptJSONObject4.optJSONObject("clog_config"));
            this.f48696ab = C7885dt.m34864vf(jSONObjectOptJSONObject4.optJSONObject("oncall_upload"));
            this.f48834po = jSONObjectOptJSONObject4.optInt("feedback_opt", 1);
            this.f48810mp = jSONObjectOptJSONObject4.optBoolean("check_live_room", false);
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject4.optJSONObject("pglam");
            this.f48739et = jSONObjectOptJSONObject8;
            if (jSONObjectOptJSONObject8 != null) {
                C11141t.m54629vf(jSONObjectOptJSONObject8);
                this.f48835pr = this.f48739et.optInt("pglam_main_enable", 0);
                this.f48917yr = this.f48739et.optInt("pglam_dns_check_enable", 0);
                this.f48864sv = this.f48739et.optString("pglam_clazz_check", "");
                f48694t = this.f48739et.optInt("pgl_4TypeEncrypt_close", 0);
                f48688dt = this.f48739et.optInt("pgl_soIntegrity_check", 0);
                f48689i = this.f48739et.optInt("pgl_soverfailstrategy_enable", 0);
            }
            this.f48861sm = jSONObjectOptJSONObject4.optInt("ud_enable", 1);
            this.f48903xd = jSONObjectOptJSONObject4.optJSONObject("thread_config");
            C8140vf.m36744a();
            this.f48845qt = jSONObjectOptJSONObject4.optBoolean("new_app_list", false);
            this.f48922zc = C10663a.m52096vf(jSONObjectOptJSONObject4.optJSONObject("app_live_config"));
            this.f48878ty = jSONObjectOptJSONObject4.optJSONObject("plugin_update_state");
            this.f48807mi = jSONObjectOptJSONObject4.optJSONObject("antispam_autoclick_detect");
            InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
            if (interfaceC9809iM54313a != null) {
                interfaceC9809iM54313a.updateHARSettings(this.f48807mi);
            }
            this.f48746fm = jSONObjectOptJSONObject4.optInt("is_open_isw", 1);
            this.f48761gx = jSONObjectOptJSONObject4.optInt("is_kv_cache_type", 0);
            this.f48733ed = jSONObjectOptJSONObject4.optInt("kv_init_type", 0);
            this.f48798ll = jSONObjectOptJSONObject4.optInt("open_dl_type", 0);
            this.f48702ay = jSONObjectOptJSONObject4.optString("app_dl_scheme_list", "");
            int iOptInt = jSONObjectOptJSONObject4.optInt("lp_url_sw", 0);
            this.f48885uz = iOptInt;
            if (iOptInt == 1) {
                this.f48716cj = jSONObjectOptJSONObject4.optString("lp_list", "");
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject4.optJSONObject("uchain");
            if (jSONObjectOptJSONObject9 != null) {
                String strOptString2 = jSONObjectOptJSONObject9.optString("md5", "");
                String strOptString3 = jSONObjectOptJSONObject9.optString("url", "");
                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    this.f48842qm = strOptString2;
                    this.f48819nx = strOptString3;
                }
            }
            C10556t.m51583vf(this.f48842qm, this.f48819nx, this.f48758gn);
            JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject4.optJSONObject("ruleEngine");
            if (jSONObjectOptJSONObject10 != null) {
                Boolean boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject10.optBoolean("enable"));
                this.f48849rc = boolValueOf;
                if (boolValueOf.booleanValue()) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject10.optJSONArray("rules");
                    this.f48724de = jSONArrayOptJSONArray2;
                    C10446a.m50995vf(jSONArrayOptJSONArray2, this.f48758gn);
                }
            }
            this.f48715ci = jSONObjectOptJSONObject4.optInt("m_vids_join", 0);
            this.f48854rm = jSONObjectOptJSONObject4.optInt("mini_event_upload_version", 0);
            this.f48782jg = jSONObjectOptJSONObject4.optLong("bg_web_readd_t", C3774b.f5560a);
            this.f48725df = jSONObjectOptJSONObject4.optInt("title_priority", 0);
            this.f48883us = jSONObjectOptJSONObject4.optInt("splash_video_opt_enable", 0);
            this.f48837pw = jSONObjectOptJSONObject4.optInt("support_live_code", -1);
            this.f48825os = jSONObjectOptJSONObject4.optInt("gesture_through_enable", 0);
            this.f48781jc = jSONObjectOptJSONObject4.optInt("disable_effects", 0);
            this.f48818nn = jSONObjectOptJSONObject4.optInt("enable_layout_restrict", 0);
            this.f48753gd = jSONObjectOptJSONObject4.optInt("refresh_req_num", 2);
            this.f48848rb = jSONObjectOptJSONObject4.optInt("refresh_max_times", 1);
            this.f48912y = jSONObjectOptJSONObject4.optInt("npth_enable_type", 0);
            this.f48738eo = jSONObjectOptJSONObject4.optBoolean("is_sp_send_meta", true);
            this.f48748fw = C10669mj.m52127vf(jSONObjectOptJSONObject4.optString("opt_config"));
            this.f48828oy = C10668l.m52119vf(jSONObjectOptJSONObject4.optString("user_interaction_config"));
            this.f48925zq = C10672w.m52169vf(jSONObjectOptJSONObject4.optString("kv_config"));
            this.f48892vz = jSONObjectOptJSONObject4.optBoolean("preload_switch", false);
            this.f48812mr = jSONObjectOptJSONObject4.optBoolean("cache_ana_lru_switch", false);
            this.f48766hj = jSONObjectOptJSONObject4.optBoolean("cache_ana_expire_switch", false);
            this.f48729dl = jSONObjectOptJSONObject4.optInt("preload_time_point", 0);
            this.f48896wi = jSONObjectOptJSONObject4.optBoolean("is_adapt_density", true);
            this.f48905xi = jSONObjectOptJSONObject4.optBoolean("is_adapt_landscape", true);
            this.f48699am = jSONObjectOptJSONObject4.optBoolean("disable_easy_playable", true);
            this.f48778iu = jSONObjectOptJSONObject4.optInt("enable_target_34", 1);
            this.f48784jo = jSONObjectOptJSONObject4.optBoolean("app_info_cache_switch", false);
            this.f48891vp = jSONObjectOptJSONObject4.optBoolean("disable_repeat_render", true);
            this.f48793kw = jSONObjectOptJSONObject4.optInt("status_bar_adapt", 0);
            this.f48731dx = jSONObjectOptJSONObject4.optJSONObject("dex_strategy");
            this.f48767hk = jSONObjectOptJSONObject4.optInt("jump_shield_short_duration", 1000);
            this.f48873tl = jSONObjectOptJSONObject4.optInt("replace_dummy_video", 1);
            this.f48780iz = jSONObjectOptJSONObject4.optInt("template_pull_timeout", -1);
            this.f48833pi = jSONObjectOptJSONObject4.optInt("template_pull_type", 0);
            JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject4.optJSONObject("view_report_opt");
            if (jSONObjectOptJSONObject11 != null) {
                this.f48904xg = jSONObjectOptJSONObject11.optBoolean("view_check_by_window", false);
                this.f48821of = jSONObjectOptJSONObject11.optBoolean("shake_twist_bind_show", false);
                this.f48779iw = jSONObjectOptJSONObject11.optBoolean("view_check_by_click", false);
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject4.optJSONObject("tt_csj_lifecycle_opt");
            if (jSONObjectOptJSONObject12 != null) {
                this.f48799lm = Boolean.valueOf(jSONObjectOptJSONObject12.optBoolean("node_line_enable", false));
                this.f48910xw = Boolean.valueOf(jSONObjectOptJSONObject12.optBoolean("node_line_detail_enable", false));
                C8826qa.m41136vf("Tme_node_line", " net n_l_en:" + this.f48799lm);
                C8826qa.m41136vf("Tme_node_line", " net n_l_d_en:" + this.f48910xw);
            }
            C11147xj.m54691vf();
            JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject4.optJSONObject("ugen_event_center_config");
            if (jSONObjectOptJSONObject13 == null) {
                jSONObjectOptJSONObject13 = new JSONObject();
            }
            this.f48706bl = jSONObjectOptJSONObject13.optInt("dynamic_ugen_v3", 0);
            this.f48805ma = jSONObjectOptJSONObject13.optInt("creative_ugen_v3", 0);
            this.f48809mn = jSONObjectOptJSONObject13.optInt("creative_ugen_v2", 0);
            this.f48736el = jSONObjectOptJSONObject4.optBoolean("is_first_plugin_resources", false);
            int iOptInt2 = jSONObjectOptJSONObject4.optInt("open_webview_count");
            MultiWebview.setMaxWebViewCount(iOptInt2);
            m52384t().put("open_webview_count", iOptInt2);
            new C7156a().m29274vf(jSONObjectOptJSONObject4);
            int iOptInt3 = jSONObjectOptJSONObject4.optInt("lottie_composition_cache_size", 20);
            m52213z(iOptInt3);
            m52384t().put("lottie_composition_cache_size", iOptInt3);
            this.f48796lf = jSONObjectOptJSONObject4.optInt("lottie_image_cache_resource_limit", 30);
            m52384t().put("lottie_image_cache_resource_limit", this.f48796lf);
            this.f48888ve = jSONObjectOptJSONObject4.optBoolean("lottie_zip_download_disable", false) ? 1 : 0;
            m52384t().put("lottie_zip_download_disable", this.f48888ve == 1);
            C9366vf.m44271vf(this.f48796lf, this.f48888ve == 1);
            JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject4.optJSONObject("video_opt");
            if (jSONObjectOptJSONObject14 != null) {
                this.f48858sa = jSONObjectOptJSONObject14.optInt("video_size_gap_report", 0);
                m52384t().put("video_size_gap_report", this.f48858sa);
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject4.optJSONObject("req_exemption_cfg");
            C9507w.m45465vf().m45469vf(jSONObjectOptJSONObject15);
            if (jSONObjectOptJSONObject15 != null) {
                m52384t().put("req_exemption_cfg", jSONObjectOptJSONObject15.toString());
            } else {
                m52384t().remove("req_exemption_cfg");
            }
            this.f48755gh = jSONObjectOptJSONObject4.optInt("endcard_lazy", 0);
            this.f48765hc = jSONObjectOptJSONObject4.optInt("is_adapt_two_finger", 0);
            this.f48711bv = jSONObjectOptJSONObject4.optInt("lottie_disable_os7_and_below", 0);
            this.f48728dj = jSONObjectOptJSONObject4.optInt("stats_report_register_info", 0);
            this.f48877tq = jSONObjectOptJSONObject4.optBoolean("ignore_query_result", false);
            this.f48927zx = jSONObjectOptJSONObject4.optBoolean("enable_dynamic_clear_cache", true);
            String strOptString4 = jSONObjectOptJSONObject4.optString("local_res_zip_url", "");
            C7386i.m31136vf().m31142vf(strOptString4);
            this.f48830pb = strOptString4;
            this.f48703az = jSONObjectOptJSONObject4.optInt("enableUChainDownLoad", 0);
        } else {
            aVar = aVar3;
        }
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("download_config");
        if (jSONObjectOptJSONObject16 != null) {
            aVar2 = aVar;
            aVar2.m31796y(jSONObjectOptJSONObject16.optInt("if_storage_internal", 1));
        } else {
            aVar2 = aVar;
        }
        aVar2.m31794vf();
        C7123xj.m28994a(jSONObject);
        C7116u.m28900vf(jSONObject);
        C7110s.m28790vf(jSONObject);
        C7125y.m29030vf(jSONObject);
        C7084if.m28066vf(jSONObject);
        C7105p.m28735vf(jSONObject);
        new C10095a(128).m49109vf(new Runnable() { // from class: com.byazt.xd.z.2
            @Override // java.lang.Runnable
            public void run() {
                C7078gn.m27967vf(jSONObject, new C7078gn.vf() { // from class: com.byazt.xd.z.2.1
                    @Override // com.byazt.p271az.C7078gn.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo27983vf(C7078gn.t tVar) {
                        C7078gn.m27966vf(C10674z.this.f48893w, tVar);
                    }

                    @Override // com.byazt.p271az.C7078gn.vf
                    /* JADX INFO: renamed from: a */
                    public void mo27982a(C7078gn.t tVar) {
                        C7078gn.m27961a(C10674z.this.f48893w, tVar);
                    }
                });
            }
        });
        C7098my.m28614vf(jSONObject);
        this.f48801ls = System.currentTimeMillis();
        this.f48901x.clear();
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("spam_app_list");
        if (jSONArrayOptJSONArray3 != null) {
            int length = jSONArrayOptJSONArray3.length();
            for (int i2 = 0; i2 < length; i2++) {
                String strOptString5 = jSONArrayOptJSONArray3.optString(i2);
                if (!TextUtils.isEmpty(strOptString5)) {
                    this.f48901x.add(strOptString5);
                }
            }
        }
        synchronized (this.f48914yf) {
            try {
                this.f48914yf.clear();
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("scheme_check_list");
                if (jSONArrayOptJSONArray4 != null) {
                    int length2 = jSONArrayOptJSONArray4.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        String strOptString6 = jSONArrayOptJSONArray4.optString(i3);
                        if (!TextUtils.isEmpty(strOptString6)) {
                            this.f48914yf.add(strOptString6);
                        }
                    }
                }
            } finally {
            }
        }
        synchronized (this.f48721d) {
            try {
                this.f48721d.clear();
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("top_scheme_list");
                if (jSONArrayOptJSONArray5 != null) {
                    int length3 = jSONArrayOptJSONArray5.length();
                    for (int i4 = 0; i4 < length3; i4++) {
                        String strOptString7 = jSONArrayOptJSONArray5.optString(i4);
                        if (!TextUtils.isEmpty(strOptString7)) {
                            this.f48721d.add(strOptString7);
                        }
                    }
                }
            } finally {
            }
        }
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("download_sdk_config");
        if (jSONObjectOptJSONObject17 != null) {
            this.f48879u = jSONObjectOptJSONObject17.toString();
        } else {
            this.f48879u = "";
        }
        this.f48820o = jSONObjectOptJSONObject17;
        try {
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("ad_slot_conf_block");
            if (jSONObjectOptJSONObject18 != null) {
                this.f48714cf = jSONObjectOptJSONObject18.toString();
                this.f48831pd.clear();
                Iterator<String> itKeys = jSONObjectOptJSONObject18.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f48831pd.put(next, jSONObjectOptJSONObject18.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        if (C7463t.m31802vf().m31811fo() || !C9420y.m44864qa().m44899gn()) {
            m52212y(jSONObject);
        }
        C10438t.m50957t(15, this.f48717cm);
        if (C10438t.m50963vf()) {
            JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("test_tool_urls") : null;
            if (jSONObjectOptJSONObject19 != null) {
                if (jSONObjectOptJSONObject19.has("qa_tool_host")) {
                    try {
                        String host = new URL(jSONObjectOptJSONObject19.optString("qa_tool_host")).getHost();
                        if (!TextUtils.isEmpty(host)) {
                            C9420y.m44864qa().m44893fo(host);
                        }
                    } catch (MalformedURLException unused2) {
                    }
                }
                if (!TextUtils.isEmpty(C9420y.m44864qa().m44883dg())) {
                    if (jSONObjectOptJSONObject19.has("ad_preview_url")) {
                        C9420y.m44864qa().m44972z(jSONObjectOptJSONObject19.optString("ad_preview_url"));
                    }
                    if (jSONObjectOptJSONObject19.has("basic_info_url")) {
                        C9420y.m44864qa().m44911l(jSONObjectOptJSONObject19.optString("basic_info_url"));
                    }
                }
            }
        }
        this.f48924zn = jSONObject.optInt("pre_cache_brand_count", this.f48924zn);
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("video_cache_config");
        this.f48915yk = jSONObjectOptJSONObject20;
        if (jSONObjectOptJSONObject20 != null) {
            C11023vf.m53816vf(jSONObjectOptJSONObject20);
        }
        m52193cz();
        m52195dx();
        C10709t.m52532vf(this.f48744fj);
        m52204tn(this.f48758gn);
        C8852vf.m41216vf(false);
    }

    /* JADX INFO: renamed from: vf */
    private String m52205vf(JSONObject jSONObject, String str, String str2) {
        String strOptString = jSONObject.optString(str, str2);
        if (!C9420y.m44864qa().m44931sh()) {
            return strOptString;
        }
        String string = m52384t().getString(str + "_qa_modify_setting", "");
        return TextUtils.isEmpty(string) ? strOptString : string;
    }

    @Override // com.byazt.p763xd.InterfaceC10667i
    /* JADX INFO: renamed from: vf */
    public void mo52117vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        this.f48713ce = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            this.f48846qw = jSONObjectOptJSONObject.optJSONObject("plugin_retry_opt");
            this.f48735ej = jSONObjectOptJSONObject.optJSONObject("plugin_downloader_settings");
            C7463t.m31802vf().m31817vf(jSONObjectOptJSONObject);
            m52196g(jSONObjectOptJSONObject);
            this.f48827ox = jSONObjectOptJSONObject.optInt("enable_dl_ext", this.f48887vc);
            this.f48895wh = jSONObjectOptJSONObject.optLong("ext_use_type", this.f48722da);
            C9406n.m44686t();
        }
    }

    @Override // com.byazt.p763xd.InterfaceC10667i
    /* JADX INFO: renamed from: a */
    public void mo52114a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject2 != null) {
            this.f48853rl = jSONObjectOptJSONObject2.optBoolean("can_init_live", true);
        }
        if (!this.f48853rl || (jSONObjectOptJSONObject = jSONObject.optJSONObject("live_sdk_conf")) == null) {
            return;
        }
        this.f48757gm = C7093m.m28566vf(jSONObjectOptJSONObject);
        C9285a.m43852vf().m43853a();
    }

    /* JADX INFO: renamed from: vf */
    public <T> T m52406vf(String str, T t) {
        try {
            if (this.f48831pd.containsKey(str)) {
                T t2 = (T) this.f48831pd.get(str);
                if (t2 != null) {
                    return t2;
                }
            }
        } catch (Exception unused) {
        }
        return t;
    }

    /* JADX INFO: renamed from: tn */
    private void m52204tn(final String str) {
        C10182i.m49719a(new AbstractRunnableC10183mj("") { // from class: com.byazt.xd.z.3
            @Override // java.lang.Runnable
            public void run() {
                C8993vf.m42088vf(str);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    private void m52207w(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f48751g = jSONObject.optInt("enable", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content_type");
            this.f48747fo.clear();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        this.f48747fo.add(strOptString);
                    }
                }
            }
            this.f48921z = jSONObject.optInt("send_response_to_webview", 0);
            this.f48795l = jSONObject.optInt("max_report_size_single", 2);
            this.f48787ju = jSONObject.optInt("max_report_size_total", 5);
            this.f48720cz = jSONObject.optInt("max_report_times", 0);
            this.f48797lg = jSONObject.optString("report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
            this.f48839qa = jSONObject.optInt("storage_type", 0);
            this.f48763h = jSONObject.optInt("report_only_wifi_enable", 0);
            return;
        }
        this.f48751g = 0;
        this.f48747fo.clear();
        this.f48921z = 0;
        this.f48795l = 2;
        this.f48787ju = 5;
        this.f48720cz = 0;
        this.f48797lg = "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/";
        this.f48839qa = 0;
        this.f48763h = 0;
    }

    /* JADX INFO: renamed from: mj */
    private int m52200mj(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("splash_check_type", 1);
        this.f48869tc = iOptInt;
        if (iOptInt == 0 || iOptInt == 1) {
            return iOptInt;
        }
        return 1;
    }

    /* JADX INFO: renamed from: dx */
    private void m52195dx() {
        m52384t();
        this.f48893w.put("open_mini_game", this.f48851ri);
        if (!"https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".equals(this.f48814mv) && !TextUtils.isEmpty(this.f48814mv)) {
            this.f48893w.put("img_bucket", this.f48814mv);
        }
        SharedPreferences.Editor editorEdit = m52208wi().edit();
        this.f48893w.put("url_stats", this.f48775il);
        this.f48893w.put("url_alog", this.f48876to);
        editorEdit.putString("url_stats", this.f48775il);
        editorEdit.putString("url_alog", this.f48876to);
        this.f48893w.put("xpath", this.f48704b);
        if (this.f48773if != null) {
            this.f48893w.put("digest", this.f48773if.toString());
        }
        this.f48893w.put("data_time", this.f48786jr);
        this.f48893w.put("fetch_template", this.f48734ef);
        this.f48893w.put("pyload_h5", this.f48700au);
        InterfaceC10749i interfaceC10749i = this.f48893w;
        C7106po c7106po = this.f48723dd;
        interfaceC10749i.put("insert_js_config", c7106po != null ? c7106po.toString() : "");
        InterfaceC10749i interfaceC10749i2 = this.f48893w;
        C7872vf c7872vf = this.f48908xp;
        interfaceC10749i2.put("white_check_config", c7872vf != null ? c7872vf.toString() : "");
        this.f48893w.put("splash_check_type", this.f48869tc);
        this.f48893w.put("if_both_open", this.f48824or);
        this.f48893w.put("adlog_exception_batch", this.f48760gt);
        this.f48893w.put("adlog_interval", this.f48792kn);
        this.f48893w.put("enable_kite", this.f48785jq);
        this.f48893w.put("adlog_batch", this.f48769hz);
        this.f48893w.put("adlog_debug", this.f48759gq);
        this.f48893w.put("adlog_monitor", this.f48815my);
        this.f48893w.put("enable_ttvideo", this.f48870td);
        this.f48893w.put("enable_zaid", this.f48920yz);
        this.f48893w.put("player_stats_check_switch", this.f48806mg);
        this.f48893w.put("enable_cdn_opt", this.f48732e);
        this.f48893w.put("download_button_effect", this.f48900ww);
        this.f48893w.put("ext_use_type", this.f48895wh);
        this.f48893w.put("enable_glgpu", 0);
        this.f48893w.put("enable_dl_ext", this.f48827ox);
        this.f48893w.put("enable_oaid_frequency", this.f48804m);
        this.f48893w.put("download_receiver_enable", this.f48906xj);
        this.f48893w.put("launch_strategy", this.f48889vf);
        this.f48893w.put("dl_popup_duration", this.f48847r);
        this.f48893w.put("switch_audio_focus", this.f48743fc);
        this.f48893w.put("opt_show_check", this.f48857s);
        if (this.f48911xz != null) {
            this.f48893w.put("pitaya_general_settings", this.f48911xz.toString());
        }
        if (this.f48899wq != null) {
            this.f48893w.put("live_stream_cof", this.f48899wq.toString());
        }
        if (this.f48860sl != null) {
            this.f48893w.put("video_start", this.f48860sl.toString());
        }
        if (this.f48777ir != null) {
            this.f48893w.put("volume", this.f48777ir.toString());
        }
        if (this.f48836pv != null) {
            this.f48893w.put("brightness", this.f48836pv.toString());
        }
        if (this.f48923zi != null) {
            this.f48893w.put("dl_notification", this.f48923zi.toString());
        }
        this.f48893w.put("disable_show_url", this.f48874tm);
        if (this.f48852rj != null) {
            this.f48893w.put("sensor_direction", this.f48852rj.toString());
        }
        if (this.f48863su != null) {
            this.f48893w.put("pitaya_business_conf", this.f48863su.toString());
        }
        if (this.f48752gb != null) {
            this.f48893w.put("pitaya_applog_event_filter", this.f48752gb.toString());
        }
        InterfaceC10749i interfaceC10749i3 = this.f48893w;
        JSONObject jSONObject = this.f48913yb;
        interfaceC10749i3.put("http_drop", jSONObject == null ? "" : jSONObject.toString());
        this.f48893w.put("stats_batch", this.f48803lz);
        this.f48893w.put("max_memory_event_count", this.f48745fk);
        this.f48893w.put("event_switch", this.f48880ud);
        this.f48893w.put("pre_fetch_cnt", this.f48695a);
        this.f48893w.put("web_upload_enable", this.f48751g);
        this.f48893w.put("web_upload_content_type", this.f48747fo);
        this.f48893w.put("web_upload_send_restowv", this.f48921z);
        this.f48893w.put("web_upload_max_retry", this.f48720cz);
        this.f48893w.put("web_upload_max_single_file", this.f48795l);
        this.f48893w.put("web_upload_max_zip_file", this.f48787ju);
        this.f48893w.put("web_upload_report_url", this.f48797lg);
        this.f48893w.put("web_upload_storage_type", this.f48839qa);
        this.f48893w.put("web_upload_report_only_wifi", this.f48763h);
        this.f48893w.put("app_list_control", this.f48726dg);
        this.f48893w.put("max_tpl_cnts", this.f48890vi);
        this.f48893w.put("fetch_tpl_timeout_ctrl", this.f48783jl);
        this.f48893w.put("interact_show_after_time", this.f48790kd);
        this.f48893w.put("fetch_tpl_timeout_ctrl_bad_device", this.f48882uj);
        this.f48893w.put("tpl_render_error_rate_h5", this.f48868tb);
        this.f48893w.put("tpl_render_error_rate_native", this.f48856rx);
        this.f48893w.put("mid_value", this.f48697ac);
        this.f48893w.put("low_value", this.f48884ut);
        this.f48893w.put("tpl_enable_render_timeout_opt", this.f48710bt);
        this.f48893w.put("open_single_abi", this.f48707bm);
        InterfaceC10749i interfaceC10749i4 = this.f48893w;
        int i = this.f48907xn;
        if (i == Integer.MAX_VALUE) {
            i = 0;
        }
        interfaceC10749i4.put("show_callback_mult", i);
        this.f48893w.put("webview_cache_count", this.f48886v);
        this.f48893w.put("webview_cache_count_v3", this.f48768hu);
        this.f48893w.put("webview_render_concurrent_count", this.f48838q);
        this.f48893w.put("enable_apm_pv", this.f48788jw);
        this.f48893w.put("hit_app_list_time", this.f48801ls);
        this.f48893w.put("hit_app_list_data", this.f48901x);
        this.f48893w.put("scheme_list_data", this.f48914yf);
        this.f48893w.put("top_scheme_list_data", this.f48721d);
        this.f48893w.put("policy_url", this.f48909xq);
        InterfaceC10749i interfaceC10749i5 = this.f48893w;
        Boolean bool = this.f48902xc;
        interfaceC10749i5.put("use_mediation_map", bool != null ? bool.booleanValue() : false);
        this.f48893w.put("apm_pv_config", this.f48816n);
        this.f48893w.put("dyn_draw_engine_url", this.f48894we);
        this.f48893w.put("play_component_ugen_engine_url", this.f48705bh);
        this.f48893w.put("local_res_zip_url", this.f48830pb);
        this.f48893w.put("ad_pkg_info_url", this.f48698ag);
        this.f48893w.put("sp_key_if_sp_cache", this.f48802lw);
        this.f48893w.put("download_sdk_config", this.f48879u);
        InterfaceC10749i interfaceC10749i6 = this.f48893w;
        JSONObject jSONObject2 = this.f48903xd;
        interfaceC10749i6.put("thread_config", jSONObject2 != null ? jSONObject2.toString() : "");
        this.f48893w.put("npth_enable_type", this.f48912y);
        this.f48893w.put("is_sp_send_meta", this.f48738eo);
        this.f48893w.put("opt_config", this.f48748fw.toString());
        InterfaceC10749i interfaceC10749i7 = this.f48893w;
        C10668l c10668l = this.f48828oy;
        interfaceC10749i7.put("user_interaction_config", c10668l != null ? c10668l.toString() : "");
        this.f48893w.put("kv_config", this.f48925zq.toString());
        this.f48893w.put("is_first_plugin_resources", this.f48736el);
        this.f48893w.put("vbtt", this.f48750fy);
        this.f48893w.put("preload_switch", this.f48892vz);
        this.f48893w.put("cache_ana_lru_switch", this.f48812mr);
        this.f48893w.put("cache_ana_expire_switch", this.f48766hj);
        this.f48893w.put("preload_time_point", this.f48729dl);
        this.f48893w.put("app_info_cache_switch", this.f48784jo);
        this.f48893w.put("is_adapt_density", this.f48896wi);
        this.f48893w.put("is_adapt_landscape", this.f48905xi);
        this.f48893w.put("disable_easy_playable", this.f48699am);
        this.f48893w.put("enable_target_34", this.f48778iu);
        InterfaceC10749i interfaceC10749i8 = this.f48893w;
        JSONObject jSONObject3 = this.f48731dx;
        interfaceC10749i8.put("dex_strategy", jSONObject3 == null ? "" : jSONObject3.toString());
        this.f48893w.put("disable_repeat_render", this.f48891vp);
        this.f48893w.put("status_bar_adapt", this.f48793kw);
        this.f48893w.put("jump_shield_short_duration", this.f48767hk);
        this.f48893w.put("replace_dummy_video", this.f48873tl);
        this.f48893w.put("template_pull_timeout", this.f48780iz);
        this.f48893w.put("template_pull_type", this.f48833pi);
        if (!TextUtils.isEmpty(this.f48859sh)) {
            this.f48893w.put("template_ids", this.f48859sh);
        }
        if (!TextUtils.isEmpty(this.f48822oi)) {
            this.f48893w.put("tpl_infos", this.f48822oi);
        }
        InterfaceC10749i interfaceC10749i9 = this.f48893w;
        C7834ot c7834ot = this.f48794kx;
        interfaceC10749i9.put("tpl_timeout_ctrl", c7834ot != null ? c7834ot.toString() : "");
        this.f48893w.put("call_stack_rate", this.f48800ln);
        this.f48893w.put("gnd_prefetch_cache_ttl", this.f48872tk);
        this.f48893w.put("gnd_prefetch_cache_size", this.f48926zv);
        this.f48893w.put("global_sample", this.f48762gz);
        this.f48893w.put("read_video_from_cache", this.f48844qr);
        this.f48893w.put("brand_video_cache_count", this.f48924zn);
        this.f48893w.put("enable_bw_screen_detection", this.f48754gg);
        this.f48893w.put("splash_card_show_max_count", this.f48866sz);
        InterfaceC10749i interfaceC10749i10 = this.f48893w;
        C10706a c10706a = this.f48744fj;
        interfaceC10749i10.put("clog_config", c10706a != null ? c10706a.toString() : "");
        InterfaceC10749i interfaceC10749i11 = this.f48893w;
        C7885dt c7885dt = this.f48696ab;
        interfaceC10749i11.put("oncall_upload", c7885dt != null ? c7885dt.toString() : "");
        this.f48893w.put("feedback_opt", this.f48834po);
        this.f48893w.put("check_live_room", this.f48810mp);
        this.f48893w.put("can_init_live", this.f48853rl);
        this.f48893w.put("new_app_list", this.f48845qt);
        InterfaceC10749i interfaceC10749i12 = this.f48893w;
        C10663a c10663a = this.f48922zc;
        interfaceC10749i12.put("app_live_config", c10663a != null ? c10663a.toString() : "");
        InterfaceC10749i interfaceC10749i13 = this.f48893w;
        JSONObject jSONObject4 = this.f48878ty;
        interfaceC10749i13.put("plugin_update_state", jSONObject4 != null ? jSONObject4.toString() : "");
        InterfaceC10749i interfaceC10749i14 = this.f48893w;
        JSONObject jSONObject5 = this.f48807mi;
        interfaceC10749i14.put("antispam_autoclick_detect", jSONObject5 != null ? jSONObject5.toString() : "");
        InterfaceC10749i interfaceC10749i15 = this.f48893w;
        JSONObject jSONObject6 = this.f48846qw;
        interfaceC10749i15.put("plugin_retry_opt", jSONObject6 != null ? jSONObject6.toString() : "");
        InterfaceC10749i interfaceC10749i16 = this.f48893w;
        JSONObject jSONObject7 = this.f48735ej;
        interfaceC10749i16.put("plugin_downloader_settings", jSONObject7 != null ? jSONObject7.toString() : "");
        InterfaceC10749i interfaceC10749i17 = this.f48893w;
        JSONObject jSONObject8 = this.f48739et;
        interfaceC10749i17.put("pglam", jSONObject8 != null ? jSONObject8.toString() : "");
        this.f48893w.put("pglam_main_enable", this.f48835pr);
        this.f48893w.put("pglam_dns_check_enable", this.f48917yr);
        this.f48893w.put("pglam_clazz_check", this.f48864sv);
        this.f48893w.put("ud_enable", this.f48861sm);
        this.f48893w.put("is_open_isw", this.f48746fm);
        editorEdit.putInt("pgl_soIntegrity_check", f48688dt);
        editorEdit.putInt("pgl_soverfailstrategy_enable", f48689i);
        editorEdit.putInt("is_kv_cache_type", this.f48761gx);
        editorEdit.putInt("kv_init_type", this.f48733ed);
        editorEdit.putString("md5", this.f48842qm);
        editorEdit.putString("url", this.f48819nx);
        editorEdit.apply();
        if (this.f48849rc != null) {
            this.f48893w.put("rule_engine_enable", this.f48849rc.booleanValue());
            if (this.f48849rc.booleanValue() && this.f48724de != null) {
                this.f48893w.put("rule_engine_list", this.f48724de.toString());
            }
        }
        this.f48893w.put("lp_url_sw", this.f48885uz);
        if (this.f48885uz == 1 && (C7463t.m31802vf().m31811fo() || !C9420y.m44864qa().m44899gn())) {
            m52199jo().put("lp_list", this.f48716cj);
        }
        if (this.f48757gm != null) {
            this.f48893w.put("live_sdk_conf", this.f48757gm.toString());
        }
        this.f48893w.put("open_dl_type", this.f48798ll);
        this.f48893w.put("app_dl_scheme_list", this.f48702ay);
        this.f48893w.put("scheme_get_type", this.f48832pe);
        this.f48893w.put("scheme_get_num", this.f48776in);
        this.f48893w.put("if_query_all_package", this.f48813mu);
        if (this.f48915yk != null) {
            this.f48893w.put("video_cache_config", this.f48915yk.toString());
        }
        if (this.f48855rp != null) {
            this.f48893w.put("log_rate_conf", this.f48855rp.toString());
        }
        this.f48893w.put("splash_close_text", this.f48771ic);
        this.f48893w.put("network_module", this.f48740f);
        this.f48893w.put("m_vids_join", this.f48715ci);
        this.f48893w.put("mini_event_upload_version", this.f48854rm);
        this.f48893w.put("bg_web_readd_t", this.f48782jg);
        this.f48893w.put("title_priority", this.f48725df);
        this.f48893w.put("splash_video_opt_enable", this.f48883us);
        this.f48893w.put("support_live_code", this.f48837pw);
        this.f48893w.put("gesture_through_enable", this.f48825os);
        this.f48893w.put("disable_effects", this.f48781jc);
        this.f48893w.put("enable_layout_restrict", this.f48818nn);
        this.f48893w.put("refresh_req_num", this.f48753gd);
        this.f48893w.put("refresh_max_times", this.f48848rb);
        this.f48893w.put("shake_trigger_control", this.f48774ig);
        this.f48893w.put("net_rating", this.f48897wj);
        this.f48893w.put("device_rating", this.f48742fb);
        this.f48893w.put("bytebench_rating", this.f48749fx);
        InterfaceC10749i interfaceC10749i18 = this.f48893w;
        JSONObject jSONObject9 = this.f48764hb;
        interfaceC10749i18.put("net_rating_config", jSONObject9 != null ? jSONObject9.toString() : "");
        this.f48893w.put("express_gesture_enable", this.f48875tn);
        this.f48893w.put("opt_click_chain", this.f48826ot);
        this.f48893w.put("main_start_downloader", this.f48718cp);
        this.f48893w.put("app_express_gesture_priority", this.f48712c);
        this.f48893w.put("ad_slot_conf_block", this.f48714cf);
        this.f48893w.put("view_check_by_window", this.f48904xg);
        this.f48893w.put("shake_twist_bind_show", this.f48821of);
        this.f48893w.put("view_check_by_click", this.f48779iw);
        this.f48893w.put("node_line_enable", this.f48799lm.booleanValue());
        this.f48893w.put("node_line_detail_enable", this.f48910xw.booleanValue());
        this.f48893w.put("dynamic_ugen_v3", this.f48706bl);
        this.f48893w.put("creative_ugen_v3", this.f48805ma);
        this.f48893w.put("creative_ugen_v2", this.f48809mn);
        this.f48893w.put("enable", this.f48871te);
        this.f48893w.put("session_enable", this.f48730dq);
        this.f48893w.put("feature_stack_rate", this.f48772ie);
        this.f48893w.put("view_traverse_depth", this.f48719cw);
        this.f48893w.put("feature_chain_factor", this.f48850rd);
        this.f48893w.put("feature_req_switch", this.f48823om);
        this.f48893w.put("endcard_lazy", this.f48755gh);
        this.f48893w.put("is_adapt_two_finger", this.f48765hc);
        this.f48893w.put("stats_report_register_info", this.f48728dj);
        this.f48893w.put("lottie_disable_os7_and_below", this.f48711bv);
        this.f48893w.put("ignore_query_result", this.f48877tq);
        this.f48893w.put("splash_enable_rotate", this.f48829p);
        this.f48893w.put("enable_dynamic_clear_cache", this.f48927zx);
        if (this.f48713ce != null) {
            this.f48893w.put("app_common_config", this.f48713ce.toString());
        }
        C7123xj.m29003vf(this.f48893w);
        C7116u.m28899vf(this.f48893w);
        C7125y.m29022a(this.f48893w);
        C7078gn.m27960a(this.f48893w);
        C7110s.m28767a(this.f48893w);
        C7084if.m28065vf(this.f48893w);
        C7105p.m28732a(this.f48893w);
    }

    /* JADX INFO: renamed from: y */
    private void m52212y(JSONObject jSONObject) {
        int length;
        SharedPreferences.Editor editorEdit;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ad_slot_conf_list");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return;
        }
        this.f48789k.clear();
        m52380sv();
        InterfaceC10751t interfaceC10751tM52270g = m52270g();
        SharedPreferences.Editor editorEdit2 = null;
        if (interfaceC10751tM52270g == null) {
            if (this.f48841qh == null) {
                this.f48841qh = C9151a.m42942a(C9390c.getContext(), C9497vf.m45421a(C10735vf.m52729vf().m52730vf(this.f48758gn), m52201mj()), 0);
            }
            editorEdit = this.f48841qh.edit();
        } else {
            editorEdit = null;
        }
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            C10671vf c10671vfM52194dt = m52194dt(jSONObjectOptJSONObject);
            if (c10671vfM52194dt != null) {
                this.f48789k.put(c10671vfM52194dt.f48670vf, c10671vfM52194dt);
                if (C7461dt.m31667vf().m31694mj(c10671vfM52194dt.m52159t())) {
                    if (editorEdit2 == null && this.f48918yu != null) {
                        editorEdit2 = this.f48918yu.edit();
                    }
                    if (editorEdit2 != null) {
                        editorEdit2.putString(m52191c(c10671vfM52194dt.f48670vf), jSONObjectOptJSONObject.toString());
                    }
                }
                if (interfaceC10751tM52270g != null) {
                    interfaceC10751tM52270g.put(m52191c(c10671vfM52194dt.f48670vf), jSONObjectOptJSONObject.toString());
                } else if (editorEdit != null) {
                    editorEdit.putString(m52191c(c10671vfM52194dt.f48670vf), jSONObjectOptJSONObject.toString());
                }
                C10438t.m50961vf(c10671vfM52194dt.f48670vf, jSONObjectOptJSONObject);
            }
        }
        if (editorEdit2 != null) {
            try {
                editorEdit2.commit();
            } catch (Throwable th) {
                C8826qa.m41121a("TTSdkSetting", "saveSlotConfig failed:" + th.getMessage());
                return;
            }
        }
        if (editorEdit != null) {
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: c */
    private String m52191c(String str) {
        return "ad_slot_conf_".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: jq */
    public boolean m52303jq() {
        return this.f48774ig == 1;
    }

    /* JADX INFO: renamed from: tn */
    public String m52393tn() {
        if (TextUtils.isEmpty(this.f48717cm)) {
            this.f48717cm = C7463t.m31802vf().m31810dt();
        }
        return this.f48717cm;
    }

    /* JADX INFO: renamed from: c */
    public boolean m52228c() {
        if (this.f48870td == -1) {
            this.f48870td = m52384t().get("enable_ttvideo", -1);
        }
        int i = this.f48870td;
        if (i == 0) {
            return false;
        }
        return (i == 1 && (C11137pw.m54604qa() || C11137pw.m54601lg())) ? false : true;
    }

    /* JADX INFO: renamed from: ot */
    public boolean m52343ot() {
        if (this.f48920yz == Integer.MIN_VALUE) {
            this.f48920yz = m52384t().get("enable_zaid", 0);
        }
        return this.f48920yz != 0;
    }

    /* JADX INFO: renamed from: cp */
    public boolean m52234cp() {
        if (this.f48806mg == Integer.MIN_VALUE) {
            this.f48806mg = m52384t().get("player_stats_check_switch", 1);
        }
        return this.f48806mg == 1;
    }

    /* JADX INFO: renamed from: p */
    public boolean m52346p() {
        if (this.f48875tn == Integer.MIN_VALUE) {
            this.f48875tn = m52384t().get("express_gesture_enable", 0);
        }
        return this.f48875tn == 1;
    }

    /* JADX INFO: renamed from: e */
    public int m52249e() {
        if (this.f48712c == Integer.MIN_VALUE) {
            this.f48712c = m52384t().get("app_express_gesture_priority", -1);
        }
        return this.f48712c;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m52353pw() {
        if (this.f48718cp == Integer.MIN_VALUE) {
            this.f48718cp = m52384t().get("main_start_downloader", 0);
        }
        return this.f48718cp == 1;
    }

    /* JADX INFO: renamed from: ww */
    public int m52418ww() {
        return this.f48829p;
    }

    /* JADX INFO: renamed from: td */
    public String m52389td() {
        if (TextUtils.isEmpty(this.f48775il)) {
            String str = m52384t().get("url_stats", "api-access.pangolin-sdk-toutiao1.com");
            this.f48775il = str;
            if (TextUtils.isEmpty(str)) {
                this.f48775il = "api-access.pangolin-sdk-toutiao1.com";
            }
        }
        return this.f48775il;
    }

    /* JADX INFO: renamed from: yz */
    public String m52435yz() {
        if (TextUtils.isEmpty(this.f48814mv)) {
            this.f48814mv = m52384t().get("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        }
        return this.f48814mv;
    }

    /* JADX INFO: renamed from: mg */
    public boolean m52324mg() {
        boolean z = m52384t().get("enable_apm_pv", false);
        this.f48788jw = z;
        return z;
    }

    /* JADX INFO: renamed from: gn */
    public void m52277gn() {
        this.f48717cm = "api-access.pangolin-sdk-toutiao-b.com";
    }

    /* JADX INFO: renamed from: n */
    public String m52334n() {
        if (TextUtils.isEmpty(this.f48876to)) {
            String str = m52384t().get("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
            this.f48876to = str;
            if (TextUtils.isEmpty(str)) {
                this.f48876to = "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
            }
        }
        return this.f48876to;
    }

    /* JADX INFO: renamed from: r */
    public boolean m52364r() {
        if (this.f48759gq == Integer.MAX_VALUE) {
            this.f48759gq = m52384t().get("adlog_debug", 0);
        }
        return this.f48759gq == 1;
    }

    /* JADX INFO: renamed from: s */
    public boolean m52374s() {
        if (this.f48815my == Integer.MAX_VALUE) {
            this.f48815my = m52384t().get("adlog_monitor", 1);
        }
        return this.f48815my != 0;
    }

    /* JADX INFO: renamed from: xj */
    public long m52422xj() {
        if (this.f48792kn == 2147483647L) {
            this.f48792kn = m52384t().get("adlog_interval", 5000L);
        }
        return this.f48792kn;
    }

    /* JADX INFO: renamed from: fj */
    public boolean m52260fj() {
        if (this.f48785jq == Integer.MAX_VALUE) {
            this.f48785jq = m52384t().get("enable_kite", 0);
        }
        return this.f48785jq == 1;
    }

    /* JADX INFO: renamed from: po */
    public int m52350po() {
        if (this.f48769hz == Integer.MAX_VALUE) {
            this.f48769hz = m52384t().get("adlog_batch", 10);
        }
        return this.f48769hz;
    }

    /* JADX INFO: renamed from: ab */
    public boolean m52217ab() {
        if (this.f48827ox == this.f48887vc) {
            this.f48827ox = m52384t().get("enable_dl_ext", this.f48887vc);
        }
        return this.f48827ox == 1;
    }

    /* JADX INFO: renamed from: mp */
    public boolean m52328mp() {
        if (this.f48804m == Integer.MIN_VALUE) {
            this.f48804m = m52384t().get("enable_oaid_frequency", 0);
        }
        return this.f48804m == 1;
    }

    /* JADX INFO: renamed from: f */
    public int m52257f() {
        if (this.f48803lz == 3) {
            this.f48803lz = m52384t().get("stats_batch", 5);
        }
        int i = this.f48803lz;
        if (i <= 0 || i > 100) {
            return 5;
        }
        return i;
    }

    /* JADX INFO: renamed from: m */
    public int m52323m() {
        if (this.f48745fk == Integer.MAX_VALUE) {
            this.f48745fk = m52384t().get("max_memory_event_count", 10000);
        }
        int i = this.f48745fk;
        if (i < 100) {
            return 10000;
        }
        return i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m52309k() {
        if (this.f48906xj == Integer.MAX_VALUE) {
            this.f48906xj = m52384t().get("download_receiver_enable", 1);
        }
        return this.f48906xj != 0;
    }

    /* JADX INFO: renamed from: bp */
    public boolean m52226bp() {
        if (this.f48743fc == Integer.MAX_VALUE) {
            this.f48743fc = m52384t().get("switch_audio_focus", 0);
        }
        return this.f48743fc == 1;
    }

    /* JADX INFO: renamed from: oi */
    public boolean m52339oi() {
        if (this.f48880ud == this.f48862st) {
            this.f48880ud = m52384t().get("event_switch", this.f48862st);
        }
        return this.f48880ud == 1;
    }

    /* JADX INFO: renamed from: sh */
    public int m52375sh() {
        if (this.f48695a == 10) {
            this.f48695a = m52384t().get("pre_fetch_cnt", 10);
        }
        return this.f48695a;
    }

    /* JADX INFO: renamed from: yq */
    public long m52431yq() {
        if (this.f48895wh == this.f48722da) {
            this.f48895wh = m52384t().get("ext_use_type", this.f48722da);
        }
        return this.f48895wh;
    }

    /* JADX INFO: renamed from: em */
    public boolean m52254em() {
        if (this.f48811mq == Integer.MAX_VALUE) {
            this.f48811mq = m52384t().get("enable_glgpu", 0);
        }
        return this.f48811mq == 1;
    }

    /* JADX INFO: renamed from: if */
    public boolean m52293if() {
        if (this.f48889vf == 0) {
            this.f48889vf = m52384t().get("launch_strategy", 0);
        }
        return this.f48889vf == 1;
    }

    /* JADX INFO: renamed from: jr */
    public boolean m52305jr() {
        if (this.f48857s == Integer.MAX_VALUE) {
            this.f48857s = m52384t().get("opt_show_check", 0);
        }
        return this.f48857s == 1;
    }

    /* JADX INFO: renamed from: b */
    public int m52223b() {
        if (this.f48760gt == Integer.MAX_VALUE) {
            this.f48760gt = m52384t().get("adlog_exception_batch", 100);
        }
        return this.f48760gt;
    }

    /* JADX INFO: renamed from: vf */
    public void m52407vf(int i) {
        this.f48727dh = i;
    }

    /* JADX INFO: renamed from: o */
    public boolean m52338o() {
        if (this.f48727dh == Integer.MAX_VALUE) {
            this.f48727dh = 1;
        }
        return this.f48727dh == 1;
    }

    /* JADX INFO: renamed from: u */
    public String m52396u() {
        if (TextUtils.isEmpty(this.f48704b)) {
            this.f48704b = m52384t().get("xpath", "");
        }
        return this.f48704b;
    }

    /* JADX INFO: renamed from: au */
    public JSONObject m52220au() {
        if (this.f48773if == null) {
            String str = m52384t().get("digest", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f48773if = new JSONObject(str);
                } catch (Exception unused) {
                }
            }
        }
        return this.f48773if;
    }

    /* JADX INFO: renamed from: dd */
    public long m52239dd() {
        if (this.f48786jr == 0) {
            this.f48786jr = m52384t().get("data_time", 0L);
        }
        return this.f48786jr;
    }

    /* JADX INFO: renamed from: xp */
    public float m52423xp() {
        if (this.f48800ln < 0.0f) {
            this.f48800ln = m52384t().get("call_stack_rate", 0.0f);
        }
        return this.f48800ln;
    }

    /* JADX INFO: renamed from: tc */
    public int m52388tc() {
        if (this.f48751g == Integer.MAX_VALUE) {
            this.f48751g = m52384t().get("web_upload_enable", 0);
        }
        return this.f48751g;
    }

    /* JADX INFO: renamed from: dg */
    public Set<String> m52242dg() {
        Set<String> set;
        if (this.f48747fo.isEmpty() && (set = m52384t().get("web_upload_content_type", Collections.synchronizedSet(new HashSet()))) != null && set.size() != 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                this.f48747fo.add(it.next());
            }
        }
        return this.f48747fo;
    }

    /* JADX INFO: renamed from: ls */
    public int m52320ls() {
        if (this.f48921z == Integer.MAX_VALUE) {
            this.f48921z = m52384t().get("web_upload_send_restowv", 0);
        }
        return this.f48921z;
    }

    /* JADX INFO: renamed from: x */
    public int m52419x() {
        if (this.f48795l == Integer.MAX_VALUE) {
            this.f48795l = m52384t().get("web_upload_max_single_file", 2);
        }
        return this.f48795l;
    }

    /* JADX INFO: renamed from: yf */
    public int m52429yf() {
        if (this.f48787ju == Integer.MAX_VALUE) {
            this.f48787ju = m52384t().get("web_upload_max_zip_file", 5);
        }
        return this.f48787ju;
    }

    /* JADX INFO: renamed from: d */
    public int m52237d() {
        if (this.f48720cz == Integer.MAX_VALUE) {
            this.f48720cz = m52384t().get("web_upload_max_retry", 0);
        }
        return this.f48720cz;
    }

    /* JADX INFO: renamed from: or */
    public int m52341or() {
        if (this.f48763h == Integer.MAX_VALUE) {
            this.f48763h = m52384t().get("web_upload_report_only_wifi", 0);
        }
        return this.f48763h;
    }

    /* JADX INFO: renamed from: dh */
    public String m52243dh() {
        if (TextUtils.equals(this.f48797lg, "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/")) {
            this.f48797lg = m52384t().get("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
        }
        return this.f48797lg;
    }

    /* JADX INFO: renamed from: kn */
    public int m52312kn() {
        if (this.f48839qa == Integer.MAX_VALUE) {
            this.f48839qa = m52384t().get("web_upload_storage_type", 0);
        }
        return this.f48839qa;
    }

    /* JADX INFO: renamed from: hz */
    public C7106po m52287hz() {
        if (this.f48723dd == null) {
            this.f48723dd = C7106po.m28736vf(m52384t().get("insert_js_config", ""));
        }
        return this.f48723dd;
    }

    /* JADX INFO: renamed from: gt */
    public C7872vf m52279gt() {
        if (this.f48908xp == null) {
            this.f48908xp = C7872vf.m34733vf(m52384t().get("white_check_config", ""));
        }
        return this.f48908xp;
    }

    /* JADX INFO: renamed from: gq */
    public JSONObject m52278gq() {
        if (this.f48820o == null) {
            String str = m52384t().get("download_sdk_config", "");
            this.f48879u = str;
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f48820o = new JSONObject(this.f48879u);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return this.f48820o;
    }

    /* JADX INFO: renamed from: my */
    public JSONObject m52333my() {
        return this.f48903xd;
    }

    /* JADX INFO: renamed from: mq */
    public int m52329mq() {
        if (this.f48869tc == Integer.MAX_VALUE) {
            this.f48869tc = m52384t().get("splash_check_type", 1);
        }
        return this.f48869tc;
    }

    /* JADX INFO: renamed from: a */
    public boolean m52215a(int i) {
        return m52426y(i) != 0;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52408vf(String str) {
        return m52236cz(str).f48661jq;
    }

    /* JADX INFO: renamed from: a */
    public boolean m52216a(String str) {
        return m52236cz(str).f48669tn;
    }

    /* JADX INFO: renamed from: t */
    public long m52383t(String str) {
        return m52236cz(str).f48653c;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m52404vc() {
        return m52329mq() == 1;
    }

    /* JADX INFO: renamed from: da */
    public boolean m52238da() {
        if (this.f48762gz == 2.1474836E9f) {
            this.f48762gz = m52384t().get("global_sample", 1.0f);
        }
        return C9944a.m48004vf(this.f48762gz, false);
    }

    /* JADX INFO: renamed from: ox */
    public String m52344ox() {
        if (TextUtils.isEmpty(this.f48816n)) {
            this.f48816n = m52384t().get("apm_pv_config", "");
        }
        return this.f48816n;
    }

    /* JADX INFO: renamed from: wh */
    public JSONObject m52414wh() {
        if (this.f48855rp == null) {
            try {
                this.f48855rp = new JSONObject(m52384t().get("log_rate_conf", ""));
            } catch (Exception unused) {
            }
        }
        return this.f48855rp;
    }

    /* JADX INFO: renamed from: fc */
    public boolean m52259fc() {
        return C7462i.m31753vf().m31778y();
    }

    /* JADX INFO: renamed from: xz */
    public JSONObject m52425xz() {
        return this.f48911xz;
    }

    /* JADX INFO: renamed from: ce */
    public JSONObject m52229ce() {
        if (this.f48913yb == null) {
            String str = m52384t().get("http_drop", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f48913yb = new JSONObject(str);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return this.f48913yb;
    }

    /* JADX INFO: renamed from: sx */
    public JSONObject m52381sx() {
        return this.f48899wq;
    }

    /* JADX INFO: renamed from: uh */
    public JSONObject m52398uh() {
        return this.f48777ir;
    }

    /* JADX INFO: renamed from: yb */
    public JSONObject m52428yb() {
        return this.f48836pv;
    }

    /* JADX INFO: renamed from: lz */
    public JSONObject m52322lz() {
        return this.f48860sl;
    }

    /* JADX INFO: renamed from: fk */
    public JSONObject m52261fk() {
        return this.f48923zi;
    }

    /* JADX INFO: renamed from: st */
    public JSONObject m52378st() {
        return this.f48852rj;
    }

    /* JADX INFO: renamed from: ud */
    public JSONObject m52397ud() {
        return this.f48863su;
    }

    /* JADX INFO: renamed from: wm */
    public JSONArray m52416wm() {
        return this.f48752gb;
    }

    /* JADX INFO: renamed from: gm */
    public C7093m m52276gm() {
        return this.f48757gm;
    }

    /* JADX INFO: renamed from: fy */
    public C7885dt m52268fy() {
        return this.f48696ab;
    }

    /* JADX INFO: renamed from: ef */
    public boolean m52251ef() {
        if (this.f48874tm == Integer.MAX_VALUE) {
            this.f48874tm = this.f48893w.get("disable_show_url", 0);
        }
        return this.f48874tm == 1;
    }

    /* JADX INFO: renamed from: cm */
    public String m52233cm() {
        if (TextUtils.isEmpty(this.f48894we)) {
            this.f48894we = m52384t().get("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        }
        return this.f48894we;
    }

    /* JADX INFO: renamed from: to */
    public String m52394to() {
        if (TextUtils.isEmpty(this.f48705bh)) {
            this.f48705bh = m52384t().get("play_component_ugen_engine_url", "");
        }
        return this.f48705bh;
    }

    /* JADX INFO: renamed from: vi */
    public String m52409vi() {
        if (TextUtils.isEmpty(this.f48830pb)) {
            this.f48830pb = m52384t().get("local_res_zip_url", "");
        }
        return this.f48830pb;
    }

    /* JADX INFO: renamed from: jl */
    public String m52302jl() {
        if (TextUtils.isEmpty(this.f48698ag)) {
            this.f48698ag = m52384t().get("ad_pkg_info_url", "apps.bytesfield.com");
        }
        if (TextUtils.isEmpty(this.f48698ag)) {
            this.f48698ag = "apps.bytesfield.com";
        }
        return this.f48698ag;
    }

    /* JADX INFO: renamed from: kd */
    public String m52310kd() {
        if (TextUtils.isEmpty(this.f48771ic)) {
            this.f48771ic = m52384t().get("splash_close_text", "跳过");
        }
        if (TextUtils.isEmpty(this.f48771ic)) {
            this.f48771ic = "跳过";
        }
        return this.f48771ic;
    }

    /* JADX INFO: renamed from: uj */
    public int m52399uj() {
        return C7462i.m31753vf().m31763g();
    }

    /* JADX INFO: renamed from: tb */
    public boolean m52387tb() {
        int iM52399uj = m52399uj();
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        return (iM52399uj == 40001 || iM52399uj == 40002 || iM52399uj == 4) && interfaceC9809iM54313a != null && interfaceC9809iM54313a.getArmorLoadStatus();
    }

    /* JADX INFO: renamed from: rx */
    public boolean m52373rx() {
        if (this.f48732e == Integer.MAX_VALUE) {
            this.f48732e = m52384t().getInt("enable_cdn_opt", 0);
        }
        return this.f48732e == 1;
    }

    /* JADX INFO: renamed from: bt */
    public int m52227bt() {
        if (this.f48900ww == Integer.MAX_VALUE) {
            this.f48900ww = m52384t().getInt("download_button_effect", 0);
        }
        return this.f48900ww;
    }

    /* JADX INFO: renamed from: ac */
    public boolean m52218ac() {
        if (this.f48770ib == Integer.MAX_VALUE) {
            this.f48770ib = m52384t().get("settings_open", 1);
        }
        return this.f48770ib == 1;
    }

    /* JADX INFO: renamed from: t */
    public void m52385t(int i) {
        if (this.f48770ib != i) {
            this.f48770ib = i;
            m52384t().put("settings_open", this.f48770ib);
        }
    }

    /* JADX INFO: renamed from: ut */
    public boolean m52401ut() {
        return this.f48832pe != 1;
    }

    /* JADX INFO: renamed from: bm */
    public int m52225bm() {
        int i = this.f48776in;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: il */
    public boolean m52295il() {
        return this.f48813mu == 1;
    }

    /* JADX INFO: renamed from: mv */
    public int m52332mv() {
        if (this.f48715ci == Integer.MAX_VALUE) {
            this.f48715ci = m52384t().get("m_vids_join", 0);
        }
        int i = this.f48715ci;
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    /* JADX INFO: renamed from: jw */
    public boolean m52308jw() {
        return Build.VERSION.SDK_INT < this.f48854rm;
    }

    /* JADX INFO: renamed from: we */
    public long m52413we() {
        if (this.f48782jg == 2147483647L) {
            this.f48782jg = m52384t().get("bg_web_readd_t", C3774b.f5560a);
        }
        return this.f48782jg;
    }

    /* JADX INFO: renamed from: bh */
    public boolean m52224bh() {
        if (this.f48725df == Integer.MAX_VALUE) {
            this.f48725df = m52384t().get("title_priority", 0);
        }
        return this.f48725df == 1;
    }

    /* JADX INFO: renamed from: pb */
    public boolean m52347pb() {
        if (this.f48883us == Integer.MAX_VALUE) {
            this.f48883us = m52384t().get("splash_video_opt_enable", 0);
        }
        return this.f48883us == 1;
    }

    /* JADX INFO: renamed from: ag */
    public boolean m52219ag() {
        if (this.f48825os == Integer.MAX_VALUE) {
            this.f48825os = m52384t().get("gesture_through_enable", 0);
        }
        return this.f48825os == 1;
    }

    /* JADX INFO: renamed from: lw */
    public boolean m52321lw() {
        if (this.f48781jc == Integer.MAX_VALUE) {
            this.f48781jc = m52384t().get("disable_effects", 0);
        }
        return this.f48781jc == 1;
    }

    /* JADX INFO: renamed from: v */
    public boolean m52403v() {
        if (this.f48818nn == Integer.MAX_VALUE) {
            this.f48818nn = m52384t().get("enable_layout_restrict", 0);
        }
        return this.f48818nn == 1;
    }

    /* JADX INFO: renamed from: hu */
    public boolean m52286hu() {
        if (this.f48706bl == Integer.MAX_VALUE) {
            this.f48706bl = m52384t().get("dynamic_ugen_v3", 0);
        }
        return this.f48706bl == 1;
    }

    /* JADX INFO: renamed from: q */
    public boolean m52354q() {
        if (this.f48805ma == Integer.MAX_VALUE) {
            this.f48805ma = m52384t().get("creative_ugen_v3", 0);
        }
        return this.f48805ma == 1;
    }

    /* JADX INFO: renamed from: yw */
    public boolean m52434yw() {
        if (this.f48809mn == Integer.MAX_VALUE) {
            this.f48809mn = m52384t().get("creative_ugen_v2", 0);
        }
        return this.f48809mn == 1;
    }

    /* JADX INFO: renamed from: ln */
    public int m52319ln() {
        if (this.f48753gd == Integer.MAX_VALUE) {
            this.f48753gd = m52384t().get("refresh_req_num", 2);
        }
        if (this.f48753gd <= 0) {
            this.f48753gd = 2;
        }
        return this.f48753gd;
    }

    /* JADX INFO: renamed from: qq */
    public int m52360qq() {
        if (this.f48848rb == Integer.MAX_VALUE) {
            this.f48848rb = m52384t().get("refresh_max_times", 1);
        }
        if (this.f48848rb < 0) {
            this.f48848rb = 1;
        }
        return this.f48848rb;
    }

    /* JADX INFO: renamed from: ta */
    public String m52386ta() {
        if (TextUtils.isEmpty(this.f48909xq)) {
            this.f48909xq = m52384t().get("policy_url", f48690j);
        }
        return this.f48909xq;
    }

    /* JADX INFO: renamed from: gz */
    public boolean m52281gz() {
        if (!TextUtils.isEmpty(C9414td.f41932i) && C9414td.f41932i.compareTo(C9414td.f41930fo) < 0) {
            return false;
        }
        Boolean bool = this.f48756gk;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f48902xc == null) {
            this.f48902xc = Boolean.valueOf(m52384t().get("use_mediation_map", false));
        }
        Boolean bool2 = this.f48902xc;
        this.f48756gk = bool2;
        return bool2.booleanValue();
    }

    /* JADX INFO: renamed from: dt */
    public boolean m52248dt(String str) {
        int i = C9390c.m44357a().m52236cz(String.valueOf(str)).f48656dt;
        if (i != 1) {
            return i == 2 && C8816jq.m41020t(C9390c.getContext()) != 0;
        }
        return C8816jq.m41017dt(C9390c.getContext());
    }

    /* JADX INFO: renamed from: i */
    public boolean m52289i(String str) {
        return m52236cz(String.valueOf(str)).f48660i == 1;
    }

    /* JADX INFO: renamed from: w */
    public int m52412w(String str) {
        return m52355qa(str).f48663l;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m52327mj(String str) {
        return str == null || C9390c.m44357a().m52355qa(str).f48657fo == 0;
    }

    /* JADX INFO: renamed from: y */
    public int m52427y(String str) {
        if (str == null) {
            return 1500;
        }
        return C9390c.m44357a().m52236cz(str).f48673z;
    }

    /* JADX INFO: renamed from: dt */
    public int m52246dt(int i) {
        return Math.max(m52236cz(String.valueOf(i)).f48672y, 0);
    }

    /* JADX INFO: renamed from: i */
    public int m52288i(int i) {
        return Math.max(m52236cz(String.valueOf(i)).f48658g, 0);
    }

    /* JADX INFO: renamed from: g */
    public boolean m52271g(String str) {
        try {
            C10671vf c10671vfM52236cz = C9390c.m44357a().m52236cz(String.valueOf(str));
            if (c10671vfM52236cz != null) {
                return c10671vfM52236cz.f48659h != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: fo */
    public boolean m52265fo(String str) {
        try {
            C10671vf c10671vfM52355qa = C9390c.m44357a().m52355qa(String.valueOf(str));
            if (c10671vfM52355qa != null) {
                return c10671vfM52355qa.f48659h != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    public int m52436z(String str) {
        return m52236cz(str).f48665mj;
    }

    /* JADX INFO: renamed from: rp */
    public List<String> m52372rp() {
        if (this.f48801ls + C5735bn.f21294e < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f48901x.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: qr */
    public int m52361qr() {
        if (this.f48802lw == Integer.MAX_VALUE) {
            this.f48802lw = m52384t().get("sp_key_if_sp_cache", 1);
        }
        return this.f48802lw;
    }

    /* JADX INFO: renamed from: zn */
    public JSONObject m52440zn() {
        if (this.f48915yk == null) {
            try {
                String str = m52384t().get("video_cache_config", "");
                if (!TextUtils.isEmpty(str)) {
                    this.f48915yk = new JSONObject(str);
                }
            } catch (Throwable th) {
                C8826qa.m41121a("TTSdkSettings", th.getMessage());
            }
        }
        return this.f48915yk;
    }

    /* JADX INFO: renamed from: yk */
    public List<String> m52430yk() {
        if (this.f48801ls + C5735bn.f21294e < System.currentTimeMillis()) {
            return null;
        }
        Map<String, Boolean> mapM54680a = C11146ww.m54680a(86400000L);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f48914yf) {
            try {
                for (String str : this.f48914yf) {
                    if (!mapM54680a.containsKey(str.replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""))) {
                        arrayList.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.byazt.xd.z.4
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(String str2, String str3) {
                try {
                    return Integer.parseInt(Uri.parse(str2).getQueryParameter("tt_csj_scheme_priority")) - Integer.parseInt(Uri.parse(str3).getQueryParameter("tt_csj_scheme_priority"));
                } catch (Throwable unused) {
                    return 0;
                }
            }
        });
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ((String) arrayList.get(i)).replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: xd */
    public Set<String> m52421xd() {
        if (this.f48721d.size() == 0) {
            return null;
        }
        return this.f48721d;
    }

    /* JADX INFO: renamed from: gg */
    public boolean m52274gg() {
        if (this.f48726dg == Integer.MAX_VALUE) {
            this.f48726dg = m52384t().get("app_list_control", 0);
        }
        return this.f48726dg == 1;
    }

    /* JADX INFO: renamed from: sz */
    public int m52382sz() {
        if (this.f48890vi == Integer.MAX_VALUE) {
            this.f48890vi = m52384t().get("max_tpl_cnts", 100);
        }
        return this.f48890vi;
    }

    /* JADX INFO: renamed from: xq */
    public boolean m52424xq() {
        return this.f48707bm;
    }

    /* JADX INFO: renamed from: j */
    public boolean m52298j() {
        if (this.f48907xn == Integer.MAX_VALUE) {
            this.f48907xn = m52384t().get("show_callback_mult", 0);
        }
        return this.f48907xn == 1;
    }

    /* JADX INFO: renamed from: pe */
    public int m52349pe() {
        if (this.f48790kd == Integer.MAX_VALUE) {
            this.f48790kd = m52384t().get("interact_show_after_time", 500);
        }
        return this.f48790kd;
    }

    /* JADX INFO: renamed from: in */
    public int m52296in() {
        if (this.f48882uj == 0) {
            this.f48882uj = m52384t().get("fetch_tpl_timeout_ctrl_bad_device", 300);
        }
        return this.f48882uj;
    }

    /* JADX INFO: renamed from: tm */
    public boolean m52392tm() {
        if (!this.f48710bt) {
            this.f48710bt = m52384t().get("tpl_enable_render_timeout_opt", false);
        }
        return this.f48710bt;
    }

    /* JADX INFO: renamed from: wq */
    public float m52417wq() {
        if (this.f48868tb == 0.0f) {
            this.f48868tb = m52384t().get("tpl_render_error_rate_h5", 4.5f);
        }
        return this.f48868tb;
    }

    /* JADX INFO: renamed from: zi */
    public float m52439zi() {
        if (this.f48856rx == 0.0f) {
            this.f48856rx = m52384t().get("tpl_render_error_rate_native", 1.0f);
        }
        return this.f48856rx;
    }

    /* JADX INFO: renamed from: su */
    public float m52379su() {
        if (this.f48884ut == 0.0f) {
            this.f48884ut = m52384t().get("low_value", 7.3f);
        }
        return this.f48884ut;
    }

    /* JADX INFO: renamed from: vf */
    public int m52405vf(String str, int i) {
        if (i == 0 || i == 9) {
            return m52306ju(str);
        }
        return m52315l(str);
    }

    /* JADX INFO: renamed from: gb */
    public boolean m52272gb() {
        if (!this.f48871te) {
            this.f48871te = m52384t().get("enable", true);
        }
        return this.f48871te;
    }

    /* JADX INFO: renamed from: ir */
    public boolean m52297ir() {
        if (!this.f48730dq) {
            this.f48730dq = m52384t().get("session_enable", false);
        }
        return this.f48730dq;
    }

    /* JADX INFO: renamed from: sl */
    public float m52376sl() {
        if (this.f48772ie < 0.0f) {
            this.f48772ie = m52384t().get("feature_stack_rate", 0.0f);
        }
        float f = this.f48772ie;
        if (f < 0.0f || f > 1.0f) {
            return 0.0f;
        }
        return f;
    }

    /* JADX INFO: renamed from: pv */
    public int m52352pv() {
        if (this.f48719cw <= 0) {
            this.f48719cw = m52384t().get("view_traverse_depth", 20);
        }
        int i = this.f48719cw;
        if (i <= 0) {
            return 20;
        }
        return i;
    }

    /* JADX INFO: renamed from: rj */
    public float m52369rj() {
        if (this.f48850rd < 0.0f) {
            this.f48850rd = m52384t().get("feature_chain_factor", 1.0f);
        }
        float f = this.f48850rd;
        if (f <= 0.0f) {
            return 1.0f;
        }
        if (f > 100.0f) {
            return 100.0f;
        }
        return f;
    }

    /* JADX INFO: renamed from: mu */
    public int m52331mu() {
        if (this.f48823om < 0) {
            this.f48823om = m52384t().get("feature_req_switch", 0);
        }
        int i = this.f48823om;
        if (i == 0 || i == 1) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: qb */
    public List<Integer> m52357qb() {
        return new ArrayList(this.f48817ni);
    }

    /* JADX INFO: renamed from: l */
    public int m52315l(String str) {
        int iM34563a;
        if (this.f48794kx == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                iM34563a = this.f48794kx.m34563a("banner");
                break;
            case "rewarded_video":
                iM34563a = this.f48794kx.m34563a("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                iM34563a = this.f48794kx.m34563a(AKConst.TYPE_FULL_SCREEN);
                break;
            case "embeded_ad":
                iM34563a = this.f48794kx.m34563a("feed");
                break;
            case "draw_ad":
                iM34563a = this.f48794kx.m34563a(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                iM34563a = 5000;
                break;
        }
        if (iM34563a <= 0) {
            return 5000;
        }
        return iM34563a;
    }

    /* JADX INFO: renamed from: ju */
    public int m52306ju(String str) {
        int iM34564vf;
        if (this.f48794kx == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                iM34564vf = this.f48794kx.m34564vf("banner");
                break;
            case "rewarded_video":
                iM34564vf = this.f48794kx.m34564vf("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                iM34564vf = this.f48794kx.m34564vf(AKConst.TYPE_FULL_SCREEN);
                break;
            case "embeded_ad":
                iM34564vf = this.f48794kx.m34564vf("feed");
                break;
            case "draw_ad":
                iM34564vf = this.f48794kx.m34564vf(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                iM34564vf = 5000;
                break;
        }
        if (iM34564vf <= 0) {
            return 5000;
        }
        return iM34564vf;
    }

    /* JADX INFO: renamed from: et */
    public int m52256et() {
        if (this.f48886v == Integer.MAX_VALUE) {
            this.f48886v = m52384t().get("webview_cache_count", 0);
        }
        int i = this.f48886v;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    /* JADX INFO: renamed from: pr */
    public int m52351pr() {
        if (this.f48768hu == Integer.MAX_VALUE) {
            this.f48768hu = m52384t().get("webview_cache_count_v3", 0);
        }
        int i = this.f48768hu;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    /* JADX INFO: renamed from: w */
    public int m52411w(int i) {
        int i2 = m52236cz(String.valueOf(i)).f48652a;
        if (i2 <= 0 || i2 > 5) {
            return 1;
        }
        return i2;
    }

    /* JADX INFO: renamed from: mj */
    public int m52326mj(int i) {
        return m52236cz(String.valueOf(i)).f48671w;
    }

    /* JADX INFO: renamed from: y */
    public int m52426y(int i) {
        int i2 = m52355qa(String.valueOf(i)).f48664lg;
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return i2;
        }
        return 2;
    }

    /* JADX INFO: renamed from: g */
    public int m52269g(int i) {
        return m52355qa(String.valueOf(i)).f48667qa;
    }

    /* JADX INFO: renamed from: h */
    public int m52282h(String str) {
        return m52355qa(String.valueOf(str)).f48655cz;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m52264fo(int i) {
        return m52236cz(String.valueOf(i)).f48662ju;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m52317lg(String str) {
        return m52236cz(str).m52147a() == 1;
    }

    /* JADX INFO: renamed from: yr */
    public int m52432yr() {
        if (this.f48750fy == Integer.MAX_VALUE) {
            this.f48750fy = m52384t().get("vbtt", 5);
        }
        return this.f48750fy;
    }

    /* JADX INFO: renamed from: qa */
    public C10671vf m52355qa(String str) {
        if (str == null) {
            return m52194dt(new JSONObject());
        }
        C10671vf c10671vfM52202ot = this.f48789k.get(str);
        if (c10671vfM52202ot == null) {
            c10671vfM52202ot = m52202ot(str);
        }
        if (c10671vfM52202ot != null) {
            return c10671vfM52202ot;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return m52194dt(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: cz */
    public C10671vf m52236cz(String str) {
        if (str == null) {
            return m52194dt(new JSONObject());
        }
        C10671vf c10671vfM52192cp = this.f48789k.get(str);
        if (c10671vfM52192cp == null) {
            c10671vfM52192cp = m52192cp(str);
        }
        if (c10671vfM52192cp != null) {
            return c10671vfM52192cp;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return m52194dt(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: sv */
    public void m52380sv() {
        if (this.f48918yu == null) {
            synchronized (this.f48791kl) {
                try {
                    if (this.f48918yu == null) {
                        this.f48918yu = C9151a.m42942a(C9390c.getContext(), C9497vf.m45421a(C10735vf.m52729vf().m52730vf(this.f48758gn), m52211y()), 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ot */
    private C10671vf m52202ot(String str) {
        C10671vf c10671vfM52194dt = null;
        try {
            m52380sv();
            String string = this.f48918yu.getString(m52191c(str), null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            c10671vfM52194dt = m52194dt(new JSONObject(string));
            this.f48789k.put(str, c10671vfM52194dt);
            return c10671vfM52194dt;
        } catch (Throwable th) {
            C8826qa.m41121a("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return c10671vfM52194dt;
        }
    }

    /* JADX INFO: renamed from: cp */
    private C10671vf m52192cp(String str) {
        String string;
        InterfaceC10751t interfaceC10751tM52270g = m52270g();
        C10671vf c10671vfM52194dt = null;
        try {
            if (interfaceC10751tM52270g != null) {
                string = interfaceC10751tM52270g.get(m52191c(str), "");
            } else {
                if (this.f48841qh == null) {
                    this.f48841qh = C9151a.m42942a(C9390c.getContext(), C9497vf.m45421a(C10735vf.m52729vf().m52730vf(this.f48758gn), m52201mj()), 0);
                }
                string = this.f48841qh.getString(m52191c(str), "");
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            c10671vfM52194dt = m52194dt(new JSONObject(string));
            this.f48789k.put(str, c10671vfM52194dt);
            return c10671vfM52194dt;
        } catch (Throwable th) {
            C8826qa.m41121a("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return c10671vfM52194dt;
        }
    }

    /* JADX INFO: renamed from: sm */
    public boolean m52377sm() {
        return this.f48919yw;
    }

    /* JADX INFO: renamed from: rl */
    public int m52370rl() {
        if (this.f48926zv == -1) {
            this.f48926zv = m52384t().get("gnd_prefetch_cache_size", 5);
        }
        return this.f48926zv;
    }

    /* JADX INFO: renamed from: qt */
    public long m52362qt() {
        if (this.f48872tk == -1) {
            this.f48872tk = m52384t().get("gnd_prefetch_cache_ttl", 0L);
        }
        return this.f48872tk;
    }

    /* JADX INFO: renamed from: zc */
    public int m52438zc() {
        if (this.f48778iu == Integer.MAX_VALUE) {
            this.f48778iu = m52384t().get("enable_target_34", 1);
        }
        return this.f48778iu;
    }

    /* JADX INFO: renamed from: ty */
    public boolean m52395ty() {
        return this.f48891vp;
    }

    /* JADX INFO: renamed from: fm */
    public int m52262fm() {
        return this.f48793kw;
    }

    /* JADX INFO: renamed from: ic */
    public int m52291ic() {
        return this.f48767hk;
    }

    /* JADX INFO: renamed from: gx */
    public boolean m52280gx() {
        return this.f48873tl != 1;
    }

    /* JADX INFO: renamed from: zq */
    public int m52441zq() {
        return this.f48780iz;
    }

    /* JADX INFO: renamed from: ed */
    public int m52250ed() {
        return this.f48833pi;
    }

    /* JADX INFO: renamed from: uz */
    public boolean m52402uz() {
        if (this.f48844qr == Integer.MAX_VALUE) {
            this.f48844qr = m52384t().get("read_video_from_cache", 1);
        }
        return this.f48844qr == 1;
    }

    /* JADX INFO: renamed from: cj */
    public int m52232cj() {
        return this.f48866sz;
    }

    /* JADX INFO: renamed from: qm */
    public int m52359qm() {
        return this.f48924zn;
    }

    /* JADX INFO: renamed from: nx */
    public int m52337nx() {
        int i = m52384t().get("npth_enable_type", 0);
        this.f48912y = i;
        return i;
    }

    /* JADX INFO: renamed from: rc */
    public boolean m52366rc() {
        return this.f48738eo;
    }

    /* JADX INFO: renamed from: de */
    public boolean m52240de() {
        return this.f48748fw.f48637t;
    }

    /* JADX INFO: renamed from: zv */
    public boolean m52442zv() {
        return this.f48748fw.f48638vf;
    }

    /* JADX INFO: renamed from: tk */
    public C10669mj m52391tk() {
        return this.f48748fw;
    }

    /* JADX INFO: renamed from: rm */
    public C10672w m52371rm() {
        return this.f48925zq;
    }

    /* JADX INFO: renamed from: jg */
    public boolean m52301jg() {
        if (!f48693se) {
            synchronized (this.f48708bo) {
                try {
                    if (!f48693se) {
                        f48692jx = m52384t().get("disable_easy_playable", true);
                        f48693se = true;
                    }
                } finally {
                }
            }
        }
        return f48692jx;
    }

    /* JADX INFO: renamed from: df */
    public boolean m52241df() {
        return this.f48810mp;
    }

    /* JADX INFO: renamed from: us */
    public int m52400us() {
        if (f48694t == Integer.MAX_VALUE) {
            String str = this.f48893w.get("pglam", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    f48694t = new JSONObject(str).optInt("pgl_4TypeEncrypt_close", 0);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                    return 0;
                }
            }
        }
        return f48694t;
    }

    /* JADX INFO: renamed from: os */
    public int m52342os() {
        if (f48688dt == Integer.MAX_VALUE) {
            f48688dt = m52208wi().getInt("pgl_soIntegrity_check", 0);
        }
        return f48688dt;
    }

    /* JADX INFO: renamed from: jc */
    public int m52300jc() {
        if (f48689i == Integer.MAX_VALUE) {
            f48689i = m52208wi().getInt("pgl_soverfailstrategy_enable", 0);
        }
        return f48689i;
    }

    /* JADX INFO: renamed from: nn */
    public int m52336nn() {
        return this.f48917yr;
    }

    /* JADX INFO: renamed from: gd */
    public String[] m52273gd() {
        String str = this.f48864sv;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.f48864sv.split("//");
    }

    /* JADX INFO: renamed from: rb */
    public boolean m52365rb() {
        return this.f48853rl;
    }

    /* JADX INFO: renamed from: ig */
    public boolean m52294ig() {
        return this.f48845qt;
    }

    /* JADX INFO: renamed from: ib */
    public JSONObject m52290ib() {
        return this.f48878ty;
    }

    /* JADX INFO: renamed from: qh */
    public C10663a m52358qh() {
        return this.f48922zc;
    }

    /* JADX INFO: renamed from: mi */
    public boolean m52325mi() {
        return C9414td.m44762y() && this.f48746fm == 1;
    }

    /* JADX INFO: renamed from: qw */
    public int m52363qw() {
        if (this.f48761gx == 0) {
            this.f48761gx = m52208wi().getInt("is_kv_cache_type", 0);
        }
        return this.f48761gx;
    }

    /* JADX INFO: renamed from: ej */
    public int m52252ej() {
        return this.f48761gx;
    }

    /* JADX INFO: renamed from: yu */
    public int m52433yu() {
        if (this.f48733ed == 0) {
            this.f48733ed = m52208wi().getInt("kv_init_type", 0);
        }
        return this.f48733ed;
    }

    /* JADX INFO: renamed from: kl */
    public String m52311kl() {
        if (this.f48885uz != 1) {
            return "";
        }
        if (!TextUtils.isEmpty(this.f48716cj)) {
            return this.f48716cj;
        }
        String str = m52199jo().get("lp_list", this.f48716cj);
        this.f48716cj = str;
        return str;
    }

    /* JADX INFO: renamed from: hb */
    public String m52284hb() {
        if (TextUtils.isEmpty(this.f48842qm)) {
            this.f48842qm = m52208wi().getString("md5", "");
        }
        return this.f48842qm;
    }

    /* JADX INFO: renamed from: wj */
    public String m52415wj() {
        if (TextUtils.isEmpty(this.f48819nx)) {
            this.f48819nx = m52208wi().getString("url", "");
        }
        return this.f48819nx;
    }

    /* JADX INFO: renamed from: fb */
    public boolean m52258fb() {
        if (this.f48849rc == null) {
            this.f48849rc = Boolean.valueOf(m52384t().get("rule_engine_enable", false));
        }
        return this.f48849rc.booleanValue();
    }

    /* JADX INFO: renamed from: jq */
    public boolean m52304jq(String str) {
        if (TextUtils.isEmpty(str) || str.equals("http") || str.equals("https")) {
            return false;
        }
        if (this.f48798ll == 0) {
            this.f48798ll = m52384t().get("open_dl_type", 0);
        }
        int i = this.f48798ll;
        if (i == 0) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        return m52203p(str);
    }

    /* JADX INFO: renamed from: p */
    private boolean m52203p(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f48702ay)) {
            this.f48702ay = m52384t().get("app_dl_scheme_list", "");
        }
        if (TextUtils.isEmpty(this.f48702ay)) {
            return false;
        }
        String[] strArrSplit = this.f48702ay.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length == 0) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: fx */
    public boolean m52267fx() {
        return this.f48892vz;
    }

    /* JADX INFO: renamed from: ja */
    public boolean m52299ja() {
        return this.f48812mr;
    }

    /* JADX INFO: renamed from: te */
    public boolean m52390te() {
        return this.f48766hj;
    }

    /* JADX INFO: renamed from: ni */
    public int m52335ni() {
        return this.f48729dl;
    }

    /* JADX INFO: renamed from: dq */
    public JSONObject m52245dq() {
        return this.f48846qw;
    }

    /* JADX INFO: renamed from: ie */
    public int m52292ie() {
        return this.f48703az;
    }

    /* JADX INFO: renamed from: cw */
    public JSONObject m52235cw() {
        return this.f48735ej;
    }

    /* JADX INFO: renamed from: rd */
    public boolean m52367rd() {
        if (this.f48861sm == 1) {
            this.f48861sm = m52384t().get("ud_enable", 1);
        }
        return this.f48861sm == 1;
    }

    /* JADX INFO: renamed from: wi */
    private SharedPreferences m52208wi() {
        if (this.f48867ta == null) {
            this.f48867ta = C9151a.m42942a(C9390c.getContext(), m52197i(), 0);
        }
        return this.f48867ta;
    }

    /* JADX INFO: renamed from: om */
    public boolean m52340om() {
        return this.f48742fb;
    }

    /* JADX INFO: renamed from: az */
    public boolean m52222az() {
        return this.f48749fx;
    }

    /* JADX INFO: renamed from: fw */
    public JSONObject m52266fw() {
        if (this.f48731dx == null) {
            String str = m52384t().get("dex_strategy", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f48731dx = new JSONObject(str);
                } catch (JSONException unused) {
                }
            }
        }
        return this.f48731dx;
    }

    /* JADX INFO: renamed from: oy */
    public boolean m52345oy() {
        return this.f48896wi;
    }

    /* JADX INFO: renamed from: eo */
    public boolean m52255eo() {
        return this.f48905xi;
    }

    /* JADX INFO: renamed from: el */
    public boolean m52253el() {
        return this.f48904xg;
    }

    /* JADX INFO: renamed from: ll */
    public boolean m52318ll() {
        return this.f48821of;
    }

    /* JADX INFO: renamed from: ay */
    public boolean m52221ay() {
        return this.f48779iw;
    }

    /* JADX INFO: renamed from: ci */
    public boolean m52231ci() {
        return this.f48834po == 1;
    }

    /* JADX INFO: renamed from: kx */
    public boolean m52313kx() {
        if (this.f48799lm == null) {
            this.f48799lm = Boolean.valueOf(m52384t().get("node_line_enable", false));
        }
        return this.f48799lm.booleanValue();
    }

    /* JADX INFO: renamed from: vz */
    public JSONObject m52410vz() {
        if (this.f48713ce == null) {
            try {
                this.f48713ce = new JSONObject(m52384t().get("app_common_config", ""));
            } catch (JSONException unused) {
            }
        }
        return this.f48713ce;
    }

    /* JADX INFO: renamed from: g */
    private void m52196g(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bottom_tab_white_list");
            if (jSONArrayOptJSONArray != null) {
                Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        setSynchronizedSet.add(strOptString);
                    }
                }
                this.f48865sx = setSynchronizedSet;
                m52384t().put("bottom_tab_white_list", jSONArrayOptJSONArray.toString());
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("bottom_tab_black_list");
            if (jSONArrayOptJSONArray2 != null) {
                Set<String> setSynchronizedSet2 = Collections.synchronizedSet(new HashSet());
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                    if (strOptString2 != null && !strOptString2.isEmpty()) {
                        setSynchronizedSet2.add(strOptString2);
                    }
                }
                this.f48881uh = setSynchronizedSet2;
                m52384t().put("bottom_tab_black_list", jSONArrayOptJSONArray2.toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: xi */
    private Set<String> m52210xi() {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        try {
            String str = m52384t().get("bottom_tab_white_list", "");
            if (str != null && !str.isEmpty()) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String strOptString = jSONArray.optString(i);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        setSynchronizedSet.add(strOptString);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return setSynchronizedSet;
    }

    /* JADX INFO: renamed from: xg */
    private Set<String> m52209xg() {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        try {
            String str = m52384t().get("bottom_tab_black_list", "");
            if (str != null && !str.isEmpty()) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String strOptString = jSONArray.optString(i);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        setSynchronizedSet.add(strOptString);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return setSynchronizedSet;
    }

    /* JADX INFO: renamed from: mr */
    public Set<String> m52330mr() {
        if (this.f48865sx == null) {
            this.f48865sx = m52210xi();
        }
        return this.f48865sx;
    }

    /* JADX INFO: renamed from: hj */
    public Set<String> m52285hj() {
        if (this.f48881uh == null) {
            this.f48881uh = m52209xg();
        }
        return this.f48881uh;
    }

    /* JADX INFO: renamed from: dl */
    public boolean m52244dl() {
        if (this.f48910xw == null) {
            this.f48910xw = Boolean.valueOf(m52384t().get("node_line_detail_enable", false));
        }
        return this.f48910xw.booleanValue();
    }

    /* JADX INFO: renamed from: ri */
    public boolean m52368ri() {
        return this.f48755gh == 1;
    }

    /* JADX INFO: renamed from: pd */
    public boolean m52348pd() {
        return this.f48877tq;
    }

    /* JADX INFO: renamed from: cf */
    public boolean m52230cf() {
        return this.f48765hc == 1;
    }

    /* JADX INFO: renamed from: xc */
    public C10668l m52420xc() {
        return this.f48828oy;
    }

    /* JADX INFO: renamed from: gk */
    public boolean m52275gk() {
        return this.f48927zx;
    }
}
