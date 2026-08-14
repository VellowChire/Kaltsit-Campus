package com.anythink.core.p215e;

import android.location.Location;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATRewardInfo;
import com.anythink.core.api.ATSDKGlobalSetting;
import com.anythink.core.api.ATUserDeviceInfo;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.bridge.C4493c;
import com.anythink.core.bridge.entity.C4494a;
import com.anythink.core.bridge.entity.C4496c;
import com.anythink.core.bridge.entity.C4497d;
import com.anythink.core.bridge.entity.C4498e;
import com.anythink.core.bridge.entity.C4499f;
import com.anythink.core.bridge.entity.C4500g;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p115b.C4540d;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4617ap;
import com.anythink.core.common.p121h.C4627az;
import com.anythink.core.common.p121h.C4630bb;
import com.anythink.core.common.p121h.C4640bl;
import com.anythink.core.common.p121h.C4649bu;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4675q;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p157m.C4917u;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5205s;
import com.anythink.core.common.p202v.C5206t;
import com.byazt.p549nr.BaseConstants;
import com.taobao.login4android.qrcode.data.QrCodeData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5273l extends C5266e {

    /* JADX INFO: renamed from: a */
    public static final String f18477a = "Placement";

    /* JADX INFO: renamed from: b */
    public static final int f18478b = 0;

    /* JADX INFO: renamed from: c */
    public static final int f18479c = 1;

    /* JADX INFO: renamed from: e */
    public static final int f18480e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f18481f = 1;

    /* JADX INFO: renamed from: g */
    public static final int f18482g = 2;

    /* JADX INFO: renamed from: h */
    public static final int f18483h = 3;

    /* JADX INFO: renamed from: A */
    private long f18484A;

    /* JADX INFO: renamed from: B */
    private long f18485B;

    /* JADX INFO: renamed from: C */
    private long f18486C;

    /* JADX INFO: renamed from: D */
    private int f18487D;

    /* JADX INFO: renamed from: E */
    private String f18488E;

    /* JADX INFO: renamed from: F */
    private C4649bu f18489F;

    /* JADX INFO: renamed from: G */
    private int f18490G;

    /* JADX INFO: renamed from: H */
    private String f18491H;

    /* JADX INFO: renamed from: I */
    private int f18492I;

    /* JADX INFO: renamed from: J */
    private int f18493J;

    /* JADX INFO: renamed from: K */
    private String f18494K;

    /* JADX INFO: renamed from: L */
    private Map<String, Object> f18495L;

    /* JADX INFO: renamed from: M */
    private Map<String, ATRewardInfo> f18496M;

    /* JADX INFO: renamed from: N */
    private ATRewardInfo f18497N;

    /* JADX INFO: renamed from: O */
    private String f18498O;

    /* JADX INFO: renamed from: P */
    private String f18499P;

    /* JADX INFO: renamed from: Q */
    private long f18500Q;

    /* JADX INFO: renamed from: R */
    private String f18501R;

    /* JADX INFO: renamed from: S */
    private long f18502S;

    /* JADX INFO: renamed from: T */
    private int f18503T;

    /* JADX INFO: renamed from: U */
    private long f18504U;

    /* JADX INFO: renamed from: V */
    private int f18505V;

    /* JADX INFO: renamed from: W */
    private List<C4627az> f18506W;

    /* JADX INFO: renamed from: X */
    private C4630bb f18507X;

    /* JADX INFO: renamed from: Y */
    private long f18508Y;

    /* JADX INFO: renamed from: Z */
    private double f18509Z;

    /* JADX INFO: renamed from: aA */
    private int f18510aA;

    /* JADX INFO: renamed from: aB */
    private int f18511aB;

    /* JADX INFO: renamed from: aD */
    private int f18513aD;

    /* JADX INFO: renamed from: aH */
    private double[][] f18517aH;

    /* JADX INFO: renamed from: aJ */
    private int f18519aJ;

    /* JADX INFO: renamed from: aK */
    private C5267f f18520aK;

    /* JADX INFO: renamed from: aM */
    private boolean f18522aM;

    /* JADX INFO: renamed from: aN */
    private int f18523aN;

    /* JADX INFO: renamed from: aO */
    private int f18524aO;

    /* JADX INFO: renamed from: aP */
    private int f18525aP;

    /* JADX INFO: renamed from: aQ */
    private long f18526aQ;

    /* JADX INFO: renamed from: aR */
    private long f18527aR;

    /* JADX INFO: renamed from: aS */
    private long f18528aS;

    /* JADX INFO: renamed from: aT */
    private int f18529aT;

    /* JADX INFO: renamed from: aU */
    private int f18530aU;

    /* JADX INFO: renamed from: aV */
    private JSONArray f18531aV;

    /* JADX INFO: renamed from: aW */
    private JSONArray f18532aW;

    /* JADX INFO: renamed from: aX */
    private JSONArray f18533aX;

    /* JADX INFO: renamed from: aY */
    private JSONArray f18534aY;

    /* JADX INFO: renamed from: aZ */
    private JSONArray f18535aZ;

    /* JADX INFO: renamed from: aa */
    private String f18536aa;

    /* JADX INFO: renamed from: ab */
    private List<String> f18537ab;

    /* JADX INFO: renamed from: ac */
    private String f18538ac;

    /* JADX INFO: renamed from: ad */
    private String f18539ad;

    /* JADX INFO: renamed from: ae */
    private String f18540ae;

    /* JADX INFO: renamed from: af */
    private String f18541af;

    /* JADX INFO: renamed from: ag */
    private long f18542ag;

    /* JADX INFO: renamed from: ah */
    private String f18543ah;

    /* JADX INFO: renamed from: ai */
    private String f18544ai;

    /* JADX INFO: renamed from: aj */
    private double f18545aj;

    /* JADX INFO: renamed from: ak */
    private long f18546ak;

    /* JADX INFO: renamed from: al */
    private long f18547al;

    /* JADX INFO: renamed from: am */
    private long f18548am;

    /* JADX INFO: renamed from: an */
    private long f18549an;

    /* JADX INFO: renamed from: ao */
    private int f18550ao;

    /* JADX INFO: renamed from: ap */
    private int f18551ap;

    /* JADX INFO: renamed from: aq */
    private int f18552aq;

    /* JADX INFO: renamed from: ar */
    private long f18553ar;

    /* JADX INFO: renamed from: as */
    private JSONObject f18554as;

    /* JADX INFO: renamed from: at */
    private JSONObject f18555at;

    /* JADX INFO: renamed from: au */
    private String f18556au;

    /* JADX INFO: renamed from: av */
    private String f18557av;

    /* JADX INFO: renamed from: aw */
    private int f18558aw;

    /* JADX INFO: renamed from: ax */
    private int f18559ax;

    /* JADX INFO: renamed from: ay */
    private List<Integer> f18560ay;

    /* JADX INFO: renamed from: az */
    private int f18561az;

    /* JADX INFO: renamed from: bA */
    private int f18562bA;

    /* JADX INFO: renamed from: bB */
    private C4610ai f18563bB;

    /* JADX INFO: renamed from: bC */
    private List<String> f18564bC;

    /* JADX INFO: renamed from: bD */
    private JSONObject f18565bD;

    /* JADX INFO: renamed from: bH */
    private JSONObject f18569bH;

    /* JADX INFO: renamed from: bJ */
    private long f18571bJ;

    /* JADX INFO: renamed from: bK */
    private int f18572bK;

    /* JADX INFO: renamed from: bM */
    private long f18574bM;

    /* JADX INFO: renamed from: bN */
    private List<C4540d> f18575bN;

    /* JADX INFO: renamed from: bO */
    private int f18576bO;

    /* JADX INFO: renamed from: bP */
    private String f18577bP;

    /* JADX INFO: renamed from: bQ */
    private String f18578bQ;

    /* JADX INFO: renamed from: bR */
    private long f18579bR;

    /* JADX INFO: renamed from: bS */
    private double f18580bS;

    /* JADX INFO: renamed from: bT */
    private int f18581bT;

    /* JADX INFO: renamed from: bU */
    private int f18582bU;

    /* JADX INFO: renamed from: bV */
    private int f18583bV;

    /* JADX INFO: renamed from: bW */
    private int f18584bW;

    /* JADX INFO: renamed from: bX */
    private JSONObject f18585bX;

    /* JADX INFO: renamed from: bY */
    private int f18586bY;

    /* JADX INFO: renamed from: bZ */
    private long f18587bZ;

    /* JADX INFO: renamed from: ba */
    private JSONArray f18588ba;

    /* JADX INFO: renamed from: bb */
    private JSONArray f18589bb;

    /* JADX INFO: renamed from: bc */
    private JSONArray f18590bc;

    /* JADX INFO: renamed from: bd */
    private JSONArray f18591bd;

    /* JADX INFO: renamed from: be */
    private JSONArray f18592be;

    /* JADX INFO: renamed from: bf */
    private JSONArray f18593bf;

    /* JADX INFO: renamed from: bg */
    private JSONArray f18594bg;

    /* JADX INFO: renamed from: bh */
    private long f18595bh;

    /* JADX INFO: renamed from: bi */
    private int f18596bi;

    /* JADX INFO: renamed from: bj */
    private int f18597bj;

    /* JADX INFO: renamed from: bk */
    private int f18598bk;

    /* JADX INFO: renamed from: bl */
    private List<Integer> f18599bl;

    /* JADX INFO: renamed from: bn */
    private int f18601bn;

    /* JADX INFO: renamed from: bo */
    private String f18602bo;

    /* JADX INFO: renamed from: bp */
    private int f18603bp;

    /* JADX INFO: renamed from: bq */
    private int f18604bq;

    /* JADX INFO: renamed from: br */
    private int[] f18605br;

    /* JADX INFO: renamed from: bt */
    private Boolean f18607bt;

    /* JADX INFO: renamed from: bu */
    private int f18608bu;

    /* JADX INFO: renamed from: bv */
    private String f18609bv;

    /* JADX INFO: renamed from: bw */
    private C4617ap f18610bw;

    /* JADX INFO: renamed from: bx */
    private int f18611bx;

    /* JADX INFO: renamed from: by */
    private int f18612by;

    /* JADX INFO: renamed from: bz */
    private int f18613bz;

    /* JADX INFO: renamed from: i */
    ATAdRequest f18614i;

    /* JADX INFO: renamed from: j */
    private String f18615j;

    /* JADX INFO: renamed from: k */
    private long f18616k;

    /* JADX INFO: renamed from: l */
    private long f18617l;

    /* JADX INFO: renamed from: m */
    private int f18618m;

    /* JADX INFO: renamed from: n */
    private int f18619n;

    /* JADX INFO: renamed from: o */
    private int f18620o;

    /* JADX INFO: renamed from: p */
    private long f18621p;

    /* JADX INFO: renamed from: q */
    private long f18622q;

    /* JADX INFO: renamed from: r */
    private long f18623r;

    /* JADX INFO: renamed from: s */
    private int f18624s;

    /* JADX INFO: renamed from: t */
    private int f18625t;

    /* JADX INFO: renamed from: u */
    private int f18626u;

    /* JADX INFO: renamed from: v */
    private int f18627v;

    /* JADX INFO: renamed from: w */
    private List<C4652bx> f18628w;

    /* JADX INFO: renamed from: x */
    private Map<String, C4652bx> f18629x;

    /* JADX INFO: renamed from: y */
    private int f18630y;

    /* JADX INFO: renamed from: z */
    private int f18631z;

    /* JADX INFO: renamed from: aC */
    private int f18512aC = 0;

    /* JADX INFO: renamed from: aE */
    private int f18514aE = 10;

    /* JADX INFO: renamed from: aF */
    private int f18515aF = 10;

    /* JADX INFO: renamed from: aG */
    private int f18516aG = 2;

    /* JADX INFO: renamed from: aI */
    private int f18518aI = 1;

    /* JADX INFO: renamed from: aL */
    private C4675q f18521aL = new C4675q();

    /* JADX INFO: renamed from: bm */
    private int f18600bm = 2;

    /* JADX INFO: renamed from: bs */
    private int f18606bs = 2;

    /* JADX INFO: renamed from: bE */
    private int f18566bE = 1;

    /* JADX INFO: renamed from: bF */
    private int f18567bF = 10000;

    /* JADX INFO: renamed from: bG */
    private int f18568bG = 3000;

    /* JADX INFO: renamed from: bI */
    private int f18570bI = 1;

    /* JADX INFO: renamed from: bL */
    private int f18573bL = 2;

    /* JADX INFO: renamed from: com.anythink.core.e.l$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final String f18632A = "req_w_time";

        /* JADX INFO: renamed from: B */
        public static final String f18633B = "wf_loadts";

        /* JADX INFO: renamed from: C */
        public static final String f18634C = "req_ug_type";

        /* JADX INFO: renamed from: D */
        public static final String f18635D = "req_ug_numsp";

        /* JADX INFO: renamed from: E */
        public static final String f18636E = "bf_ldf_rf_sw";

        /* JADX INFO: renamed from: F */
        public static final String f18637F = "hb_start_time";

        /* JADX INFO: renamed from: G */
        public static final String f18638G = "dsp_list";

        /* JADX INFO: renamed from: H */
        public static final String f18639H = "bid_floor";

        /* JADX INFO: renamed from: I */
        public static final String f18640I = "max_unit_ids";

        /* JADX INFO: renamed from: J */
        public static final String f18641J = "xdb_list";

        /* JADX INFO: renamed from: K */
        public static final String f18642K = "s2s_bd_max";

        /* JADX INFO: renamed from: L */
        public static final String f18643L = "req_merge";

        /* JADX INFO: renamed from: M */
        public static final String f18644M = "exclude_id_max";

        /* JADX INFO: renamed from: N */
        public static final String f18645N = "install_id_max";

        /* JADX INFO: renamed from: O */
        public static final String f18646O = "install_ids";

        /* JADX INFO: renamed from: P */
        public static final String f18647P = "exclude_ids";

        /* JADX INFO: renamed from: Q */
        public static final String f18648Q = "is_test";

        /* JADX INFO: renamed from: R */
        public static final String f18649R = "gsp_rates";

        /* JADX INFO: renamed from: S */
        public static final String f18650S = "adx_ext";

        /* JADX INFO: renamed from: T */
        public static final String f18651T = "wf_id";

        /* JADX INFO: renamed from: U */
        public static final String f18652U = "sysh_mtg_sw";

        /* JADX INFO: renamed from: V */
        public static final String f18653V = "mid_gdt_sw";

        /* JADX INFO: renamed from: W */
        public static final String f18654W = "lm_lrqf_interval_sws";

        /* JADX INFO: renamed from: X */
        public static final String f18655X = "wf_lscb_type";

        /* JADX INFO: renamed from: Y */
        public static final String f18656Y = "reqid_pg_sw";

        /* JADX INFO: renamed from: Z */
        public static final String f18657Z = "sr_sw";

        /* JADX INFO: renamed from: a */
        public static final String f18658a = "hb_bid_timeout";

        /* JADX INFO: renamed from: aA */
        public static final String f18659aA = "unique_id";

        /* JADX INFO: renamed from: aB */
        public static final String f18660aB = "e_key_data";

        /* JADX INFO: renamed from: aC */
        public static final String f18661aC = "c_pub_key";

        /* JADX INFO: renamed from: aD */
        public static final String f18662aD = "s_id";

        /* JADX INFO: renamed from: aE */
        public static final String f18663aE = "c_id";

        /* JADX INFO: renamed from: aF */
        public static final String f18664aF = "sp_sdk_pri_timeout";

        /* JADX INFO: renamed from: aG */
        public static final String f18665aG = "dn_c2shb_list";

        /* JADX INFO: renamed from: aH */
        public static final String f18666aH = "dn_s2shb_list";

        /* JADX INFO: renamed from: aI */
        public static final String f18667aI = "bid_wait_other_time";

        /* JADX INFO: renamed from: aJ */
        public static final String f18668aJ = "h_s_t_auto_sdk_to_time";

        /* JADX INFO: renamed from: aK */
        public static final String f18669aK = "ps_ct_out_cus";

        /* JADX INFO: renamed from: aL */
        public static final String f18670aL = "autoload_t";

        /* JADX INFO: renamed from: aM */
        public static final String f18671aM = "ads_lg_st";

        /* JADX INFO: renamed from: aN */
        public static final String f18672aN = "rotation_num";

        /* JADX INFO: renamed from: aO */
        public static final String f18673aO = "rotation_inter";

        /* JADX INFO: renamed from: aP */
        public static final String f18674aP = "rotation_cache_ts";

        /* JADX INFO: renamed from: aQ */
        public static final String f18675aQ = "adx_id_b_sw";

        /* JADX INFO: renamed from: aR */
        public static final String f18676aR = "addr_st";

        /* JADX INFO: renamed from: aS */
        public static final String f18677aS = "i_r_sw";

        /* JADX INFO: renamed from: aT */
        public static final String f18678aT = "strategy_domain_type_key";

        /* JADX INFO: renamed from: aU */
        public static final String f18679aU = "anr_dyna_st";

        /* JADX INFO: renamed from: aV */
        private static final String f18680aV = "ps_id_timeout";

        /* JADX INFO: renamed from: aW */
        private static final String f18681aW = "ps_ct";

        /* JADX INFO: renamed from: aX */
        private static final String f18682aX = "ps_ct_out";

        /* JADX INFO: renamed from: aY */
        private static final String f18683aY = "pucs";

        /* JADX INFO: renamed from: aZ */
        private static final String f18684aZ = "ad_delivery_sw";

        /* JADX INFO: renamed from: aa */
        public static final String f18685aa = "p_c";

        /* JADX INFO: renamed from: ab */
        public static final String f18686ab = "has_1st_rl";

        /* JADX INFO: renamed from: ac */
        public static final String f18687ac = "updateTime";

        /* JADX INFO: renamed from: ad */
        public static final String f18688ad = "upd_type";

        /* JADX INFO: renamed from: ae */
        public static final String f18689ae = "upd_th";

        /* JADX INFO: renamed from: af */
        public static final String f18690af = "value_n";

        /* JADX INFO: renamed from: ag */
        public static final String f18691ag = "bid_value_n";

        /* JADX INFO: renamed from: ah */
        public static final String f18692ah = "sto_stg";

        /* JADX INFO: renamed from: ai */
        public static final String f18693ai = "lf_rt_itr";

        /* JADX INFO: renamed from: aj */
        public static final String f18694aj = "wf2_mode_sw";

        /* JADX INFO: renamed from: ak */
        public static final String f18695ak = "wf2_req_ug_type";

        /* JADX INFO: renamed from: al */
        public static final String f18696al = "wf2_mode_req_num";

        /* JADX INFO: renamed from: am */
        public static final String f18697am = "am_est_num";

        /* JADX INFO: renamed from: an */
        public static final String f18698an = "share_pl_id";

        /* JADX INFO: renamed from: ao */
        public static final String f18699ao = "s2s_sw";

        /* JADX INFO: renamed from: ap */
        public static final String f18700ap = "bd_req_bid_sw";

        /* JADX INFO: renamed from: aq */
        public static final String f18701aq = "bn_template_id";

        /* JADX INFO: renamed from: ar */
        public static final String f18702ar = "mix_click_type";

        /* JADX INFO: renamed from: as */
        public static final String f18703as = "auto_refresh_type";

        /* JADX INFO: renamed from: at */
        public static final String f18704at = "wf_sw";

        /* JADX INFO: renamed from: au */
        public static final String f18705au = "wf_obj";

        /* JADX INFO: renamed from: av */
        public static final String f18706av = "pl_wf_st_type";

        /* JADX INFO: renamed from: aw */
        public static final String f18707aw = "presetwf_reload_sw";

        /* JADX INFO: renamed from: ax */
        public static final String f18708ax = "wf2_nf_sw";

        /* JADX INFO: renamed from: ay */
        public static final String f18709ay = "ps_ct_max";

        /* JADX INFO: renamed from: az */
        public static final String f18710az = "adx_dsp";

        /* JADX INFO: renamed from: b */
        public static final String f18711b = "addr_bid";

        /* JADX INFO: renamed from: bA */
        private static final String f18712bA = "p_m_o";

        /* JADX INFO: renamed from: bB */
        private static final String f18713bB = "callback";

        /* JADX INFO: renamed from: bC */
        private static final String f18714bC = "sc_list";

        /* JADX INFO: renamed from: bD */
        private static final String f18715bD = "rw_n";

        /* JADX INFO: renamed from: bE */
        private static final String f18716bE = "rw_num";

        /* JADX INFO: renamed from: bF */
        private static final String f18717bF = "reward";

        /* JADX INFO: renamed from: bG */
        private static final String f18718bG = "currency";

        /* JADX INFO: renamed from: bH */
        private static final String f18719bH = "cc";

        /* JADX INFO: renamed from: bI */
        private static final String f18720bI = "exch_r";

        /* JADX INFO: renamed from: bJ */
        private static final String f18721bJ = "acct_cy";

        /* JADX INFO: renamed from: bK */
        private static final String f18722bK = "req_ug_type_v2";

        /* JADX INFO: renamed from: bL */
        private static final String f18723bL = "device_perf_sw";

        /* JADX INFO: renamed from: bM */
        private static final String f18724bM = "max_cached_num";

        /* JADX INFO: renamed from: bN */
        private static final String f18725bN = "wf_req_wait_t";

        /* JADX INFO: renamed from: bO */
        private static final String f18726bO = "c2s_req_wait_t";

        /* JADX INFO: renamed from: bP */
        private static final String f18727bP = "s2s_req_wait_t";

        /* JADX INFO: renamed from: bQ */
        private static final String f18728bQ = "auto_req_type";

        /* JADX INFO: renamed from: bR */
        private static final String f18729bR = "auto_refresh_type_v2";

        /* JADX INFO: renamed from: bS */
        private static final String f18730bS = "pl_refresh_timeout";

        /* JADX INFO: renamed from: bT */
        private static final String f18731bT = "wait_bid_load_sw";

        /* JADX INFO: renamed from: bU */
        private static final String f18732bU = "wait_bid_cb_t";

        /* JADX INFO: renamed from: ba */
        private static final String f18733ba = "req_ug_num";

        /* JADX INFO: renamed from: bb */
        private static final String f18734bb = "unit_caps_d";

        /* JADX INFO: renamed from: bc */
        private static final String f18735bc = "unit_caps_h";

        /* JADX INFO: renamed from: bd */
        private static final String f18736bd = "unit_pacing";

        /* JADX INFO: renamed from: be */
        private static final String f18737be = "wifi_auto_sw";

        /* JADX INFO: renamed from: bf */
        private static final String f18738bf = "show_type";

        /* JADX INFO: renamed from: bg */
        private static final String f18739bg = "refresh";

        /* JADX INFO: renamed from: bh */
        private static final String f18740bh = "ug_list";

        /* JADX INFO: renamed from: bi */
        private static final String f18741bi = "ol_list";

        /* JADX INFO: renamed from: bj */
        private static final String f18742bj = "gro_id";

        /* JADX INFO: renamed from: bk */
        private static final String f18743bk = "hb_list";

        /* JADX INFO: renamed from: bl */
        private static final String f18744bl = "s2shb_list";

        /* JADX INFO: renamed from: bm */
        private static final String f18745bm = "format";

        /* JADX INFO: renamed from: bn */
        private static final String f18746bn = "auto_refresh";

        /* JADX INFO: renamed from: bo */
        private static final String f18747bo = "auto_refresh_time";

        /* JADX INFO: renamed from: bp */
        private static final String f18748bp = "s_t";

        /* JADX INFO: renamed from: bq */
        private static final String f18749bq = "l_s_t";

        /* JADX INFO: renamed from: br */
        private static final String f18750br = "ra";

        /* JADX INFO: renamed from: bs */
        private static final String f18751bs = "asid";

        /* JADX INFO: renamed from: bt */
        private static final String f18752bt = "tp_ps";

        /* JADX INFO: renamed from: bu */
        private static final String f18753bu = "t_g_id";

        /* JADX INFO: renamed from: bv */
        private static final String f18754bv = "s_id";

        /* JADX INFO: renamed from: bw */
        private static final String f18755bw = "u_n_f_sw";

        /* JADX INFO: renamed from: bx */
        private static final String f18756bx = "m_o";

        /* JADX INFO: renamed from: by */
        private static final String f18757by = "m_o_s";

        /* JADX INFO: renamed from: bz */
        private static final String f18758bz = "m_o_ks";

        /* JADX INFO: renamed from: c */
        public static final String f18759c = "load_fail_wtime";

        /* JADX INFO: renamed from: d */
        public static final String f18760d = "load_cap";

        /* JADX INFO: renamed from: e */
        public static final String f18761e = "load_cap_time";

        /* JADX INFO: renamed from: f */
        public static final String f18762f = "cached_offers_num";

        /* JADX INFO: renamed from: g */
        public static final String f18763g = "adx_list";

        /* JADX INFO: renamed from: h */
        public static final String f18764h = "adx_st";

        /* JADX INFO: renamed from: i */
        public static final String f18765i = "ilrd";

        /* JADX INFO: renamed from: j */
        public static final String f18766j = "hb_list";

        /* JADX INFO: renamed from: k */
        public static final String f18767k = "inh_list";

        /* JADX INFO: renamed from: l */
        public static final String f18768l = "fbhb_bid_wtime";

        /* JADX INFO: renamed from: m */
        public static final String f18769m = "burl_nt_firm";

        /* JADX INFO: renamed from: n */
        public static final String f18770n = "wf_bid_addr";

        /* JADX INFO: renamed from: o */
        public static final String f18771o = "ss_data";

        /* JADX INFO: renamed from: p */
        public static final String f18772p = "cn_addr_bid";

        /* JADX INFO: renamed from: q */
        public static final String f18773q = "cn_wf_bid_addr";

        /* JADX INFO: renamed from: r */
        public static final String f18774r = "byuid_wt";

        /* JADX INFO: renamed from: s */
        public static final String f18775s = "addr_bks";

        /* JADX INFO: renamed from: t */
        public static final String f18776t = "addr_subbks";

        /* JADX INFO: renamed from: u */
        public static final String f18777u = "s2sbks_list";

        /* JADX INFO: renamed from: v */
        public static final String f18778v = "exch_rate_c2u";

        /* JADX INFO: renamed from: w */
        public static final String f18779w = "doffer_list";

        /* JADX INFO: renamed from: x */
        public static final String f18780x = "bottom_list";

        /* JADX INFO: renamed from: y */
        public static final String f18781y = "bottom_reqts";

        /* JADX INFO: renamed from: z */
        public static final String f18782z = "cb_w_time";
    }

    /* JADX INFO: renamed from: a */
    public final int m15625a() {
        return this.f18523aN;
    }

    /* JADX INFO: renamed from: c */
    private void m15507c(int i) {
        this.f18523aN = i;
    }

    /* JADX INFO: renamed from: b */
    public final int m15680b() {
        return this.f18524aO;
    }

    /* JADX INFO: renamed from: d */
    private void m15522d(int i) {
        this.f18524aO = i;
    }

    /* JADX INFO: renamed from: c */
    public final int m15719c() {
        return this.f18525aP;
    }

    /* JADX INFO: renamed from: g */
    private void m15537g(int i) {
        this.f18525aP = i;
    }

    /* JADX INFO: renamed from: d */
    public final long m15720d() {
        return this.f18526aQ;
    }

    /* JADX INFO: renamed from: a */
    private void m15462a(long j) {
        this.f18526aQ = j;
    }

    /* JADX INFO: renamed from: e */
    public final long m15721e() {
        return this.f18527aR;
    }

    /* JADX INFO: renamed from: b */
    private void m15488b(long j) {
        this.f18527aR = j;
    }

    /* JADX INFO: renamed from: f */
    public final long m15722f() {
        return this.f18528aS;
    }

    /* JADX INFO: renamed from: c */
    private void m15508c(long j) {
        this.f18528aS = j;
    }

    /* JADX INFO: renamed from: g */
    public final int m15723g() {
        return this.f18529aT;
    }

    /* JADX INFO: renamed from: h */
    private void m15543h(int i) {
        this.f18529aT = i;
    }

    /* JADX INFO: renamed from: h */
    public final int m15724h() {
        return this.f18530aU;
    }

    /* JADX INFO: renamed from: i */
    private void m15548i(int i) {
        this.f18530aU = i;
    }

    private C5273l(String str) {
        this.f18615j = str;
    }

    /* JADX INFO: renamed from: i */
    public final String m15725i() {
        return this.f18615j;
    }

    /* JADX INFO: renamed from: j */
    public final C5267f m15726j() {
        return this.f18520aK;
    }

    /* JADX INFO: renamed from: a */
    private void m15468a(C5267f c5267f) {
        this.f18520aK = c5267f;
    }

    /* JADX INFO: renamed from: k */
    public final int m15727k() {
        return this.f18519aJ;
    }

    /* JADX INFO: renamed from: j */
    private void m15552j(int i) {
        this.f18519aJ = i;
    }

    /* JADX INFO: renamed from: l */
    public final int m15728l() {
        return this.f18511aB;
    }

    /* JADX INFO: renamed from: k */
    private void m15556k(int i) {
        this.f18511aB = i;
    }

    /* JADX INFO: renamed from: m */
    public final List<Integer> m15729m() {
        return this.f18599bl;
    }

    /* JADX INFO: renamed from: a */
    private void m15469a(List<Integer> list) {
        this.f18599bl = list;
    }

    /* JADX INFO: renamed from: n */
    public final int m15730n() {
        return this.f18597bj;
    }

    /* JADX INFO: renamed from: l */
    private void m15560l(int i) {
        this.f18597bj = i;
    }

    /* JADX INFO: renamed from: o */
    public final int m15731o() {
        return this.f18598bk;
    }

    /* JADX INFO: renamed from: m */
    private void m15564m(int i) {
        this.f18598bk = i;
    }

    /* JADX INFO: renamed from: p */
    public final int m15732p() {
        return this.f18596bi;
    }

    /* JADX INFO: renamed from: n */
    private void m15567n(int i) {
        this.f18596bi = i;
    }

    /* JADX INFO: renamed from: r */
    public final long m15734r() {
        return this.f18595bh;
    }

    /* JADX INFO: renamed from: d */
    private void m15523d(long j) {
        this.f18595bh = j;
    }

    /* JADX INFO: renamed from: s */
    public final ATAdRequest m15735s() {
        return this.f18614i;
    }

    /* JADX INFO: renamed from: a */
    public final void m15629a(ATAdRequest aTAdRequest) {
        this.f18614i = aTAdRequest;
    }

    /* JADX INFO: renamed from: b */
    private static C5273l m15486b(String str, JSONObject jSONObject) {
        long jOptLong;
        C5273l c5273l;
        JSONArray jSONArrayOptJSONArray;
        int length;
        C5273l c5273l2 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            C5273l c5273l3 = new C5273l(str);
            c5273l3.f18571bJ = System.currentTimeMillis();
            c5273l3.m15385b(jSONObject);
            c5273l3.m15388c(jSONObject);
            c5273l3.m15389d(jSONObject);
            if (jSONObject.isNull("ps_ct")) {
                c5273l3.f18616k = 0L;
            } else {
                c5273l3.f18616k = jSONObject.optLong("ps_ct");
            }
            if (jSONObject.isNull("ps_ct_out")) {
                c5273l3.f18617l = 0L;
            } else {
                c5273l3.f18617l = jSONObject.optLong("ps_ct_out");
            }
            if (jSONObject.isNull("pucs")) {
                c5273l3.f18618m = 1;
            } else {
                c5273l3.f18618m = jSONObject.optInt("pucs");
            }
            if (jSONObject.isNull("ad_delivery_sw")) {
                c5273l3.f18619n = 1;
            } else {
                c5273l3.f18619n = jSONObject.optInt("ad_delivery_sw");
            }
            if (!jSONObject.isNull("req_ug_num")) {
                int iOptInt = jSONObject.optInt("req_ug_num", 1);
                if (iOptInt <= 0) {
                    iOptInt = 1;
                }
                c5273l3.f18620o = iOptInt;
            } else {
                c5273l3.f18620o = 1;
            }
            if (jSONObject.isNull("unit_caps_d")) {
                c5273l3.f18621p = -1L;
            } else {
                c5273l3.f18621p = jSONObject.optLong("unit_caps_d");
            }
            if (jSONObject.isNull("unit_caps_h")) {
                c5273l3.f18622q = -1L;
            } else {
                c5273l3.f18622q = jSONObject.optLong("unit_caps_h");
            }
            if (jSONObject.isNull("unit_pacing")) {
                c5273l3.f18623r = -1L;
            } else {
                c5273l3.f18623r = jSONObject.optLong("unit_pacing");
            }
            if (jSONObject.isNull("wifi_auto_sw")) {
                c5273l3.f18624s = 0;
            } else {
                c5273l3.f18624s = jSONObject.optInt("wifi_auto_sw");
            }
            if (jSONObject.isNull("show_type")) {
                c5273l3.f18625t = 0;
            } else {
                c5273l3.f18625t = jSONObject.optInt("show_type");
            }
            if (jSONObject.isNull("refresh")) {
                c5273l3.f18626u = 0;
            } else {
                c5273l3.f18626u = jSONObject.optInt("refresh");
            }
            if (jSONObject.isNull("gro_id")) {
                c5273l3.f18627v = 0;
            } else {
                c5273l3.f18627v = jSONObject.optInt("gro_id");
            }
            if (jSONObject.isNull("format")) {
                c5273l3.f18630y = 0;
            } else {
                c5273l3.f18630y = jSONObject.optInt("format");
            }
            if (jSONObject.isNull("auto_refresh")) {
                c5273l3.f18631z = 0;
            } else {
                c5273l3.f18631z = jSONObject.optInt("auto_refresh");
            }
            if (jSONObject.isNull("auto_refresh_time")) {
                c5273l3.f18484A = 0L;
            } else {
                c5273l3.f18484A = jSONObject.optLong("auto_refresh_time");
            }
            if (jSONObject.isNull("s_t")) {
                c5273l3.f18485B = QrCodeData.QR_CODE_VALID_PERIOD;
            } else {
                c5273l3.f18485B = jSONObject.optLong("s_t");
            }
            if (jSONObject.isNull(C4813k.f14632N)) {
                c5273l3.f18486C = C4598c.f12292a;
            } else {
                c5273l3.f18486C = jSONObject.optLong(C4813k.f14632N);
            }
            if (jSONObject.isNull("ra")) {
                c5273l3.f18487D = -1;
            } else {
                c5273l3.f18487D = jSONObject.optInt("ra");
            }
            if (jSONObject.isNull("asid")) {
                c5273l3.f18488E = "";
            } else {
                c5273l3.f18488E = jSONObject.optString("asid");
            }
            if (!jSONObject.isNull("tp_ps")) {
                try {
                    C4649bu c4649bu = new C4649bu();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tp_ps");
                    c4649bu.f12882a = jSONObjectOptJSONObject.optInt("pucs") == 1;
                    c4649bu.f12883b = jSONObjectOptJSONObject.optLong("apdt");
                    c4649bu.f12884c = jSONObjectOptJSONObject.optInt("aprn");
                    c4649bu.f12885d = jSONObjectOptJSONObject.optInt("puas") == 1;
                    c4649bu.f12886e = jSONObjectOptJSONObject.optLong("cdt");
                    c4649bu.f12887f = jSONObjectOptJSONObject.optInt("ski_swt") == 1;
                    c4649bu.f12888g = jSONObjectOptJSONObject.optInt("aut_swt") == 1;
                    c5273l3.f18489F = c4649bu;
                } catch (Exception unused) {
                }
            } else {
                c5273l3.f18489F = null;
            }
            if (jSONObject.isNull("ug_list")) {
                c5273l3.f18531aV = new JSONArray();
            } else {
                c5273l3.f18531aV = jSONObject.optJSONArray("ug_list");
            }
            if (jSONObject.isNull("ol_list")) {
                c5273l3.f18532aW = new JSONArray();
            } else {
                c5273l3.f18532aW = jSONObject.optJSONArray("ol_list");
            }
            if (jSONObject.isNull("s2shb_list")) {
                c5273l3.f18533aX = new JSONArray();
            } else {
                c5273l3.f18533aX = jSONObject.optJSONArray("s2shb_list");
            }
            if (jSONObject.isNull(a.f18763g)) {
                c5273l3.f18534aY = new JSONArray();
            } else {
                c5273l3.f18534aY = jSONObject.optJSONArray(a.f18763g);
            }
            if (jSONObject.isNull(a.f18766j)) {
                c5273l3.f18535aZ = new JSONArray();
            } else {
                c5273l3.f18535aZ = jSONObject.optJSONArray(a.f18766j);
            }
            if (jSONObject.isNull(a.f18767k)) {
                c5273l3.f18588ba = new JSONArray();
            } else {
                c5273l3.f18588ba = jSONObject.optJSONArray(a.f18767k);
            }
            if (jSONObject.isNull(a.f18777u)) {
                c5273l3.f18589bb = new JSONArray();
            } else {
                c5273l3.f18589bb = jSONObject.optJSONArray(a.f18777u);
            }
            if (jSONObject.isNull(a.f18779w)) {
                c5273l3.f18590bc = new JSONArray();
            } else {
                c5273l3.f18590bc = jSONObject.optJSONArray(a.f18779w);
            }
            if (!jSONObject.isNull(a.f18687ac)) {
                jOptLong = jSONObject.optLong(a.f18687ac);
                c5273l3.f18579bR = jOptLong;
            } else {
                c5273l3.f18579bR = 0L;
                jOptLong = 0;
            }
            if (jSONObject.isNull("t_g_id")) {
                c5273l3.f18490G = -1;
            } else {
                c5273l3.f18490G = jSONObject.optInt("t_g_id");
            }
            if (jSONObject.isNull(a.f18662aD)) {
                c5273l3.f18491H = "";
            } else {
                c5273l3.f18491H = jSONObject.optString(a.f18662aD);
            }
            if (jSONObject.isNull("u_n_f_sw")) {
                c5273l3.f18492I = 0;
            } else {
                c5273l3.f18492I = jSONObject.optInt("u_n_f_sw");
            }
            if (!jSONObject.isNull("m_o_s")) {
                c5273l3.f18507X = C4630bb.m9219u(jSONObject.optString("m_o_s"));
            }
            if (jSONObject.isNull("m_o")) {
                c5273l3.f18506W = null;
            } else {
                c5273l3.f18506W = m15460a(jSONObject.optString("m_o"), jSONObject.optString("m_o_ks"), jOptLong, c5273l3.f18507X);
            }
            if (jSONObject.isNull("p_m_o")) {
                c5273l3.f18493J = 0;
            } else {
                c5273l3.f18493J = jSONObject.optInt("p_m_o");
            }
            if (!jSONObject.isNull(C4917u.f15317b)) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString(C4917u.f15317b));
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.opt(next));
                }
                c5273l3.f18495L = map;
            } else {
                c5273l3.f18495L = null;
            }
            if (!jSONObject.isNull("callback")) {
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString("callback"));
                if (!jSONObject3.isNull("sc_list")) {
                    JSONObject jSONObject4 = new JSONObject(jSONObject3.optString("sc_list"));
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys2 = jSONObject4.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        JSONObject jSONObject5 = new JSONObject(jSONObject4.optString(next2));
                        ATRewardInfo aTRewardInfo = new ATRewardInfo();
                        try {
                            aTRewardInfo.rewardName = jSONObject5.optString("rw_n");
                            aTRewardInfo.rewardNumber = jSONObject5.optInt("rw_num");
                            map2.put(next2, aTRewardInfo);
                            c5273l2 = null;
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                    c5273l3.f18496M = map2;
                }
                if (!jSONObject3.isNull("reward")) {
                    JSONObject jSONObject6 = new JSONObject(jSONObject3.optString("reward"));
                    ATRewardInfo aTRewardInfo2 = new ATRewardInfo();
                    if (!jSONObject6.isNull("rw_n")) {
                        aTRewardInfo2.rewardName = jSONObject6.optString("rw_n");
                    }
                    if (!jSONObject6.isNull("rw_num")) {
                        aTRewardInfo2.rewardNumber = jSONObject6.optInt("rw_num");
                    }
                    c5273l3.f18497N = aTRewardInfo2;
                }
                if (!jSONObject3.isNull("currency")) {
                    c5273l3.f18498O = jSONObject3.optString("currency");
                }
                if (!jSONObject3.isNull("cc")) {
                    c5273l3.f18499P = jSONObject3.optString("cc");
                }
                if (!jSONObject3.isNull("exch_r")) {
                    c5273l3.f18509Z = jSONObject3.optDouble("exch_r", 0.0d);
                }
                if (!jSONObject3.isNull("acct_cy")) {
                    c5273l3.f18536aa = jSONObject3.optString("acct_cy");
                }
            }
            if (jSONObject.isNull(a.f18658a)) {
                c5273l3.f18500Q = 10000L;
            } else {
                c5273l3.f18500Q = jSONObject.optLong(a.f18658a);
            }
            if (jSONObject.isNull(a.f18711b)) {
                c5273l3.f18501R = "";
            } else {
                c5273l3.f18501R = jSONObject.optString(a.f18711b);
            }
            if (jSONObject.isNull(a.f18759c)) {
                c5273l3.f18502S = 10000L;
            } else {
                c5273l3.f18502S = jSONObject.optLong(a.f18759c);
            }
            if (jSONObject.isNull(a.f18760d)) {
                c5273l3.f18503T = -1;
            } else {
                c5273l3.f18503T = jSONObject.optInt(a.f18760d);
            }
            if (jSONObject.isNull(a.f18761e)) {
                c5273l3.f18504U = QrCodeData.QR_CODE_VALID_PERIOD;
            } else {
                c5273l3.f18504U = jSONObject.optLong(a.f18761e);
            }
            if (!jSONObject.isNull(a.f18762f)) {
                int iOptInt2 = jSONObject.optInt(a.f18762f, 1);
                if (iOptInt2 <= 0) {
                    iOptInt2 = 1;
                }
                c5273l3.f18505V = iOptInt2;
            } else {
                c5273l3.f18505V = 2;
            }
            if (jSONObject.isNull(a.f18765i)) {
                c5273l = null;
                try {
                    c5273l3.f18577bP = null;
                } catch (Exception unused3) {
                    return c5273l;
                }
            } else {
                c5273l3.f18577bP = jSONObject.optString(a.f18765i);
            }
            if (jSONObject.isNull(a.f18764h)) {
                c5273l3.f18578bQ = "";
            } else {
                c5273l3.f18578bQ = jSONObject.optString(a.f18764h);
            }
            if (jSONObject.isNull(a.f18768l)) {
                c5273l3.f18508Y = 4000L;
            } else {
                c5273l3.f18508Y = jSONObject.optLong(a.f18768l);
            }
            if (!jSONObject.isNull(a.f18769m)) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(a.f18769m);
                ArrayList arrayList = new ArrayList(3);
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray2.optString(i));
                }
                c5273l3.f18537ab = arrayList;
            } else {
                c5273l3.f18537ab = null;
            }
            if (jSONObject.isNull(a.f18770n)) {
                c5273l3.f18538ac = "";
            } else {
                c5273l3.f18538ac = jSONObject.optString(a.f18770n);
            }
            if (jSONObject.isNull(a.f18771o)) {
                c5273l3.f18539ad = "";
            } else {
                c5273l3.f18539ad = jSONObject.optString(a.f18771o);
            }
            if (jSONObject.isNull(a.f18772p)) {
                c5273l3.f18540ae = "";
            } else {
                c5273l3.f18540ae = jSONObject.optString(a.f18772p);
            }
            if (jSONObject.isNull(a.f18773q)) {
                c5273l3.f18541af = "";
            } else {
                c5273l3.f18541af = jSONObject.optString(a.f18773q);
            }
            if (jSONObject.isNull(a.f18774r)) {
                c5273l3.f18542ag = 500L;
            } else {
                c5273l3.f18542ag = jSONObject.optLong(a.f18774r);
            }
            if (jSONObject.isNull(a.f18775s)) {
                c5273l3.f18543ah = "";
            } else {
                c5273l3.f18543ah = jSONObject.optString(a.f18775s);
            }
            if (jSONObject.isNull(a.f18776t)) {
                c5273l3.f18544ai = "";
            } else {
                c5273l3.f18544ai = jSONObject.optString(a.f18776t);
            }
            if (jSONObject.isNull(a.f18778v)) {
                c5273l3.f18545aj = 0.1614d;
            } else {
                c5273l3.f18545aj = jSONObject.optDouble(a.f18778v);
            }
            if (jSONObject.isNull(a.f18780x)) {
                c5273l3.f18592be = new JSONArray();
            } else {
                c5273l3.f18592be = jSONObject.optJSONArray(a.f18780x);
            }
            if (jSONObject.isNull(a.f18781y)) {
                c5273l3.f18546ak = 1000L;
            } else {
                c5273l3.f18546ak = jSONObject.optLong(a.f18781y);
            }
            if (jSONObject.isNull(a.f18782z)) {
                c5273l3.f18547al = 0L;
            } else {
                c5273l3.f18547al = jSONObject.optLong(a.f18782z);
            }
            if (jSONObject.isNull(a.f18632A)) {
                c5273l3.f18548am = 2000L;
            } else {
                c5273l3.f18548am = jSONObject.optLong(a.f18632A);
            }
            if (jSONObject.isNull(a.f18633B)) {
                c5273l3.f18549an = -1L;
            } else {
                c5273l3.f18549an = jSONObject.optLong(a.f18633B);
            }
            if (!jSONObject.isNull(a.f18634C)) {
                int iOptInt3 = jSONObject.optInt(a.f18634C);
                if (iOptInt3 != 1 && iOptInt3 != 2) {
                    iOptInt3 = 1;
                }
                c5273l3.f18550ao = iOptInt3;
            } else {
                c5273l3.f18550ao = 1;
            }
            if (jSONObject.isNull(a.f18635D)) {
                c5273l3.f18551ap = 1;
            } else {
                c5273l3.f18551ap = jSONObject.optInt(a.f18635D);
            }
            if (jSONObject.isNull(a.f18636E)) {
                c5273l3.f18552aq = 2;
            } else {
                c5273l3.f18552aq = jSONObject.optInt(a.f18636E);
            }
            if (jSONObject.isNull(a.f18637F)) {
                c5273l3.f18553ar = 2000L;
            } else {
                c5273l3.f18553ar = jSONObject.optLong(a.f18637F);
            }
            if (jSONObject.isNull(a.f18638G)) {
                c5273l3.f18591bd = new JSONArray();
            } else {
                c5273l3.f18591bd = jSONObject.optJSONArray(a.f18638G);
            }
            if (jSONObject.isNull("bid_floor")) {
                c5273l3.f18580bS = 0.0d;
            } else {
                c5273l3.f18580bS = jSONObject.optDouble("bid_floor");
            }
            if (jSONObject.isNull(a.f18640I)) {
                c5273l3.f18554as = null;
            } else {
                c5273l3.f18554as = jSONObject.optJSONObject(a.f18640I);
            }
            if (jSONObject.isNull(a.f18642K)) {
                c5273l3.f18581bT = 0;
            } else {
                c5273l3.f18581bT = jSONObject.optInt(a.f18642K);
            }
            if (jSONObject.isNull(a.f18643L)) {
                c5273l3.f18582bU = 2;
            } else {
                c5273l3.f18582bU = jSONObject.optInt(a.f18643L);
            }
            if (jSONObject.isNull(a.f18644M)) {
                c5273l3.f18584bW = 0;
            } else {
                c5273l3.f18584bW = jSONObject.optInt(a.f18644M);
            }
            if (jSONObject.isNull(a.f18645N)) {
                c5273l3.f18583bV = 0;
            } else {
                c5273l3.f18583bV = jSONObject.optInt(a.f18645N);
            }
            if (jSONObject.isNull("is_test")) {
                c5273l3.f18576bO = 2;
            } else {
                c5273l3.f18576bO = jSONObject.optInt("is_test");
            }
            c5273l3.f18555at = jSONObject.optJSONObject(a.f18649R);
            if (jSONObject.isNull(a.f18650S)) {
                c5273l3.f18556au = "";
            } else {
                c5273l3.f18556au = jSONObject.optString(a.f18650S);
            }
            if (jSONObject.isNull(a.f18651T)) {
                c5273l3.f18557av = "";
            } else {
                c5273l3.f18557av = jSONObject.optString(a.f18651T);
            }
            if (!jSONObject.isNull(a.f18652U)) {
                c5273l3.f18558aw = jSONObject.optInt(a.f18652U);
            } else {
                c5273l3.f18558aw = 2;
            }
            if (!jSONObject.isNull(a.f18653V)) {
                c5273l3.f18559ax = jSONObject.optInt(a.f18653V);
            } else {
                c5273l3.f18559ax = 1;
            }
            if (!jSONObject.isNull(a.f18654W)) {
                ArrayList arrayList2 = new ArrayList(3);
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(a.f18654W);
                if (jSONArrayOptJSONArray3 != null) {
                    int length2 = jSONArrayOptJSONArray3.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray3.optInt(i2)));
                    }
                }
                c5273l3.f18560ay = arrayList2;
            } else {
                c5273l3.f18560ay = new ArrayList(1);
            }
            if (jSONObject.isNull(a.f18655X)) {
                c5273l3.f18561az = 2;
            } else {
                c5273l3.f18561az = jSONObject.optInt(a.f18655X);
            }
            if (!jSONObject.isNull(a.f18656Y)) {
                c5273l3.f18510aA = jSONObject.optInt(a.f18656Y);
            } else {
                c5273l3.f18510aA = 1;
            }
            if (jSONObject.isNull(a.f18657Z)) {
                c5273l3.f18511aB = 2;
            } else {
                c5273l3.f18511aB = jSONObject.optInt(a.f18657Z);
            }
            if (!jSONObject.isNull(a.f18685aa)) {
                c5273l3.f18585bX = jSONObject.optJSONObject(a.f18685aa);
            }
            if (!jSONObject.isNull(a.f18686ab)) {
                c5273l3.f18513aD = jSONObject.optInt(a.f18686ab);
            }
            if (!jSONObject.isNull(a.f18690af)) {
                c5273l3.f18514aE = jSONObject.optInt(a.f18690af);
            }
            if (!jSONObject.isNull(a.f18691ag)) {
                c5273l3.f18515aF = jSONObject.optInt(a.f18691ag);
            }
            if (!jSONObject.isNull(a.f18688ad)) {
                c5273l3.f18516aG = jSONObject.optInt(a.f18688ad);
            }
            if (!jSONObject.isNull(a.f18689ae)) {
                try {
                    JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(a.f18689ae);
                    if (jSONArrayOptJSONArray4 != null) {
                        double[][] dArr = new double[jSONArrayOptJSONArray4.length()][];
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray4.length(); i3++) {
                            Object obj = jSONArrayOptJSONArray4.get(i3);
                            if (obj instanceof JSONArray) {
                                JSONArray jSONArray = (JSONArray) obj;
                                dArr[i3] = new double[]{Double.parseDouble(String.valueOf(jSONArray.get(0))), Double.parseDouble(String.valueOf(jSONArray.get(1)))};
                            }
                        }
                        c5273l3.f18517aH = dArr;
                    }
                } catch (Exception unused4) {
                }
            }
            if (!jSONObject.isNull(a.f18692ah)) {
                c5273l3.f18518aI = jSONObject.optInt(a.f18692ah);
            }
            c5273l3.f18595bh = jSONObject.optLong(a.f18693ai, 2000L);
            c5273l3.f18596bi = jSONObject.optInt(a.f18694aj, 2);
            int iOptInt4 = jSONObject.optInt(a.f18695ak, 1);
            if (iOptInt4 != 1 && iOptInt4 != 2) {
                iOptInt4 = 1;
            }
            c5273l3.f18597bj = iOptInt4;
            int iOptInt5 = jSONObject.optInt(a.f18696al, 1);
            if (iOptInt5 <= 0) {
                iOptInt5 = 1;
            }
            c5273l3.f18598bk = iOptInt5;
            c5273l3.f18601bn = jSONObject.optInt(a.f18697am, 0);
            c5273l3.f18602bo = jSONObject.optString(a.f18698an, "");
            c5273l3.f18603bp = jSONObject.optInt("s2s_sw", 2);
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray(a.f18700ap);
            if (jSONArrayOptJSONArray5 != null && (length = jSONArrayOptJSONArray5.length()) > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (int i4 = 0; i4 < length; i4++) {
                    Object obj2 = jSONArrayOptJSONArray5.get(i4);
                    if (obj2 instanceof Integer) {
                        arrayList3.add((Integer) obj2);
                    }
                }
                c5273l3.f18599bl = arrayList3;
            }
            c5273l3.f18604bq = jSONObject.optInt(a.f18701aq, 1);
            int[] iArr = {1, 2, 3, 4, 5};
            if (!jSONObject.isNull(a.f18702ar) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(a.f18702ar)) != null && jSONArrayOptJSONArray.length() > 0) {
                try {
                    iArr = new int[jSONArrayOptJSONArray.length()];
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                        iArr[i5] = jSONArrayOptJSONArray.getInt(i5);
                    }
                } catch (Exception unused5) {
                    iArr = new int[]{1, 2, 3, 4, 5};
                }
            }
            c5273l3.f18605br = iArr;
            c5273l3.f18519aJ = jSONObject.optInt(a.f18703as, 1);
            if (jSONObject.optInt(a.f18704at, 2) == 1) {
                c5273l3.f18520aK = C5267f.m15392a(jSONObject.optString(a.f18705au));
            } else {
                c5273l = null;
                c5273l3.f18520aK = null;
            }
            c5273l3.f18512aC = jSONObject.optInt(a.f18706av, 0);
            c5273l3.f18606bs = jSONObject.optInt(a.f18707aw, 2);
            c5273l3.f18600bm = jSONObject.optInt(a.f18708ax);
            c5273l3.f18608bu = jSONObject.optInt(a.f18709ay, BaseConstants.Time.WEEK);
            c5273l3.f18609bv = jSONObject.optString(a.f18710az);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(a.f18660aB);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                C4617ap c4617ap = new C4617ap();
                c4617ap.m9058a(jSONObject.optString("unique_id"));
                c4617ap.m9063c(jSONObjectOptJSONObject2.optString(a.f18661aC));
                c4617ap.m9057a(jSONObjectOptJSONObject2.optInt(a.f18662aD));
                c4617ap.m9060b(jSONObjectOptJSONObject2.optInt("c_id"));
                c5273l3.f18610bw = c4617ap;
            }
            C5205s.m14711a(c5273l3.f18545aj);
            c5273l3.f18611bx = jSONObject.optInt(a.f18664aF, -1);
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray(a.f18665aG);
            if (jSONArrayOptJSONArray6 == null) {
                jSONArrayOptJSONArray6 = new JSONArray();
            }
            c5273l3.f18593bf = jSONArrayOptJSONArray6;
            JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray(a.f18666aH);
            if (jSONArrayOptJSONArray7 == null) {
                jSONArrayOptJSONArray7 = new JSONArray();
            }
            c5273l3.f18594bg = jSONArrayOptJSONArray7;
            c5273l3.f18612by = jSONObject.optInt(a.f18667aI, -1);
            c5273l3.f18613bz = jSONObject.optInt(a.f18668aJ, -1);
            c5273l3.f18562bA = jSONObject.optInt(a.f18669aK, 2000);
            c5273l3.f18563bB = C4610ai.m8977a(jSONObject);
            c5273l3.f18564bC = C5202p.m14664b(jSONObject.optJSONArray(a.f18670aL));
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(a.f18671aM);
            if (jSONObjectOptJSONObject3 != null) {
                c5273l3.f18565bD = jSONObjectOptJSONObject3;
            }
            c5273l3.f18566bE = jSONObject.optInt(a.f18672aN, 1);
            c5273l3.f18567bF = jSONObject.optInt(a.f18673aO, 10000);
            c5273l3.f18568bG = jSONObject.optInt(a.f18674aP, 3000);
            c5273l3.f18573bL = jSONObject.optInt(a.f18675aQ, 2);
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(a.f18676aR);
            if (jSONObjectOptJSONObject4 != null) {
                c5273l3.f18569bH = jSONObjectOptJSONObject4;
            }
            c5273l3.f18570bI = jSONObject.optInt(a.f18677aS, 2);
            c5273l3.f18523aN = jSONObject.optInt("req_ug_type_v2", -1);
            c5273l3.f18524aO = jSONObject.optInt("device_perf_sw", 0);
            c5273l3.f18525aP = jSONObject.optInt("max_cached_num", -1);
            c5273l3.f18526aQ = jSONObject.optLong("wf_req_wait_t", 0L);
            c5273l3.f18527aR = jSONObject.optLong("c2s_req_wait_t", 0L);
            c5273l3.f18528aS = jSONObject.optLong("s2s_req_wait_t", 0L);
            c5273l3.f18529aT = jSONObject.optInt("auto_req_type", -1);
            c5273l3.f18530aU = jSONObject.optInt("auto_refresh_type_v2", -1);
            c5273l3.f18574bM = jSONObject.optLong("pl_refresh_timeout", 5000L);
            c5273l3.m15391f(jSONObject.optInt("strategy_domain_type_key", 0));
            c5273l3.f18586bY = jSONObject.optInt("wait_bid_load_sw", 2);
            c5273l3.f18587bZ = jSONObject.optLong("wait_bid_cb_t", 5000L);
            JSONArray jSONArrayOptJSONArray8 = jSONObject.optJSONArray("anr_dyna_st");
            if (jSONArrayOptJSONArray8 != null && jSONArrayOptJSONArray8.length() > 0) {
                ArrayList arrayList4 = new ArrayList();
                for (int i6 = 0; i6 < jSONArrayOptJSONArray8.length(); i6++) {
                    C4540d c4540dM7968a = C4540d.m7968a(jSONArrayOptJSONArray8.optJSONObject(i6));
                    if (c4540dM7968a != null) {
                        arrayList4.add(c4540dM7968a);
                    }
                }
                c5273l3.f18575bN = arrayList4;
            }
            return c5273l3;
        } catch (Exception unused6) {
            return c5273l2;
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m15736t() {
        return this.f18601bn;
    }

    /* JADX INFO: renamed from: o */
    private void m15570o(int i) {
        this.f18601bn = i;
    }

    /* JADX INFO: renamed from: u */
    public final String m15737u() {
        return this.f18602bo;
    }

    /* JADX INFO: renamed from: c */
    private void m15509c(String str) {
        this.f18602bo = str;
    }

    /* JADX INFO: renamed from: v */
    public final int m15738v() {
        return this.f18603bp;
    }

    /* JADX INFO: renamed from: p */
    private void m15573p(int i) {
        this.f18603bp = i;
    }

    /* JADX INFO: renamed from: a */
    private void m15470a(Map<String, C4652bx> map) {
        this.f18629x = map;
    }

    /* JADX INFO: renamed from: w */
    public final Map<String, C4652bx> m15739w() {
        return this.f18629x;
    }

    /* JADX INFO: renamed from: a */
    public final C4652bx m15626a(String str) {
        Map<String, C4652bx> map = this.f18629x;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final List<C4652bx> m15740x() {
        return this.f18628w;
    }

    /* JADX INFO: renamed from: b */
    private void m15489b(List<C4652bx> list) {
        this.f18628w = list;
    }

    /* JADX INFO: renamed from: y */
    public final int m15741y() {
        return this.f18561az;
    }

    /* JADX INFO: renamed from: q */
    private void m15576q(int i) {
        this.f18561az = i;
    }

    /* JADX INFO: renamed from: z */
    public final List<Integer> m15742z() {
        return this.f18560ay;
    }

    /* JADX INFO: renamed from: c */
    private void m15510c(List<Integer> list) {
        this.f18560ay = list;
    }

    /* JADX INFO: renamed from: A */
    public final String m15599A() {
        return this.f18557av;
    }

    /* JADX INFO: renamed from: d */
    private void m15524d(String str) {
        this.f18557av = str;
    }

    /* JADX INFO: renamed from: B */
    public final String m15600B() {
        return this.f18556au;
    }

    /* JADX INFO: renamed from: e */
    private void m15528e(String str) {
        this.f18556au = str;
    }

    /* JADX INFO: renamed from: C */
    public final JSONObject m15601C() {
        return this.f18555at;
    }

    /* JADX INFO: renamed from: a */
    private void m15472a(JSONObject jSONObject) {
        this.f18555at = jSONObject;
    }

    /* JADX INFO: renamed from: bM */
    private JSONObject m15492bM() {
        return this.f18554as;
    }

    /* JADX INFO: renamed from: e */
    private void m15531e(JSONObject jSONObject) {
        this.f18554as = jSONObject;
    }

    /* JADX INFO: renamed from: D */
    public final int m15602D() {
        return this.f18576bO;
    }

    /* JADX INFO: renamed from: r */
    private void m15579r(int i) {
        this.f18576bO = i;
    }

    /* JADX INFO: renamed from: E */
    public final long m15603E() {
        return this.f18553ar;
    }

    /* JADX INFO: renamed from: e */
    private void m15527e(long j) {
        this.f18553ar = j;
    }

    /* JADX INFO: renamed from: F */
    public final int m15604F() {
        return this.f18552aq;
    }

    /* JADX INFO: renamed from: s */
    private void m15582s(int i) {
        this.f18552aq = i;
    }

    /* JADX INFO: renamed from: t */
    private void m15585t(int i) {
        this.f18550ao = i;
    }

    /* JADX INFO: renamed from: u */
    private void m15588u(int i) {
        this.f18551ap = i;
    }

    /* JADX INFO: renamed from: H */
    public final int m15606H() {
        int i = this.f18550ao;
        if (i == 1) {
            return this.f18620o;
        }
        if (i != 2) {
            return 1;
        }
        return this.f18551ap;
    }

    /* JADX INFO: renamed from: I */
    public final long m15607I() {
        return this.f18549an;
    }

    /* JADX INFO: renamed from: f */
    private void m15532f(long j) {
        this.f18549an = j;
    }

    /* JADX INFO: renamed from: J */
    public final JSONArray m15608J() {
        return this.f18592be;
    }

    /* JADX INFO: renamed from: a */
    private void m15471a(JSONArray jSONArray) {
        this.f18592be = jSONArray;
    }

    /* JADX INFO: renamed from: K */
    public final long m15609K() {
        return this.f18546ak;
    }

    /* JADX INFO: renamed from: g */
    private void m15538g(long j) {
        this.f18546ak = j;
    }

    /* JADX INFO: renamed from: L */
    public final double m15610L() {
        return this.f18545aj;
    }

    /* JADX INFO: renamed from: a */
    private void m15461a(double d) {
        this.f18545aj = d;
    }

    /* JADX INFO: renamed from: M */
    public final String m15611M() {
        return this.f18543ah;
    }

    /* JADX INFO: renamed from: f */
    private void m15533f(String str) {
        this.f18543ah = str;
    }

    /* JADX INFO: renamed from: N */
    public final String m15612N() {
        return this.f18544ai;
    }

    /* JADX INFO: renamed from: g */
    private void m15539g(String str) {
        this.f18544ai = str;
    }

    /* JADX INFO: renamed from: O */
    public final JSONArray m15613O() {
        return this.f18589bb;
    }

    /* JADX INFO: renamed from: b */
    private void m15491b(JSONArray jSONArray) {
        this.f18589bb = jSONArray;
    }

    /* JADX INFO: renamed from: P */
    public final long m15614P() {
        return this.f18542ag;
    }

    /* JADX INFO: renamed from: h */
    private void m15544h(long j) {
        this.f18542ag = j;
    }

    /* JADX INFO: renamed from: Q */
    public final String m15615Q() {
        return this.f18539ad;
    }

    /* JADX INFO: renamed from: h */
    private void m15545h(String str) {
        this.f18539ad = str;
    }

    /* JADX INFO: renamed from: R */
    public final String m15616R() {
        return this.f18538ac;
    }

    /* JADX INFO: renamed from: i */
    private void m15550i(String str) {
        this.f18538ac = str;
    }

    /* JADX INFO: renamed from: S */
    public final List<String> m15617S() {
        return this.f18537ab;
    }

    /* JADX INFO: renamed from: d */
    private void m15525d(List<String> list) {
        this.f18537ab = list;
    }

    /* JADX INFO: renamed from: T */
    public final double m15618T() {
        return this.f18509Z;
    }

    /* JADX INFO: renamed from: b */
    private void m15487b(double d) {
        this.f18509Z = d;
    }

    /* JADX INFO: renamed from: U */
    public final String m15619U() {
        return this.f18536aa;
    }

    /* JADX INFO: renamed from: j */
    private void m15554j(String str) {
        this.f18536aa = str;
    }

    /* JADX INFO: renamed from: V */
    public final long m15620V() {
        return this.f18508Y;
    }

    /* JADX INFO: renamed from: i */
    private void m15549i(long j) {
        this.f18508Y = j;
    }

    /* JADX INFO: renamed from: W */
    public final JSONArray m15621W() {
        return this.f18588ba;
    }

    /* JADX INFO: renamed from: c */
    private void m15512c(JSONArray jSONArray) {
        this.f18588ba = jSONArray;
    }

    /* JADX INFO: renamed from: X */
    public final String m15622X() {
        return this.f18577bP;
    }

    /* JADX INFO: renamed from: k */
    private void m15558k(String str) {
        this.f18577bP = str;
    }

    /* JADX INFO: renamed from: bN */
    private String m15493bN() {
        return this.f18578bQ;
    }

    /* JADX INFO: renamed from: l */
    private void m15562l(String str) {
        this.f18578bQ = str;
    }

    /* JADX INFO: renamed from: Y */
    public final JSONArray m15623Y() {
        return this.f18534aY;
    }

    /* JADX INFO: renamed from: d */
    private void m15526d(JSONArray jSONArray) {
        this.f18534aY = jSONArray;
    }

    /* JADX INFO: renamed from: a */
    private void m15466a(C4630bb c4630bb) {
        this.f18507X = c4630bb;
    }

    /* JADX INFO: renamed from: bO */
    private C4630bb m15494bO() {
        return this.f18507X;
    }

    /* JADX INFO: renamed from: bP */
    private List<C4627az> m15495bP() {
        return this.f18506W;
    }

    /* JADX INFO: renamed from: e */
    private void m15529e(List<C4627az> list) {
        this.f18506W = list;
    }

    /* JADX INFO: renamed from: bQ */
    private String m15496bQ() {
        return this.f18501R;
    }

    /* JADX INFO: renamed from: m */
    private void m15566m(String str) {
        this.f18501R = str;
    }

    /* JADX INFO: renamed from: Z */
    public final long m15624Z() {
        return this.f18500Q;
    }

    /* JADX INFO: renamed from: j */
    private void m15553j(long j) {
        this.f18500Q = j;
    }

    /* JADX INFO: renamed from: aa */
    public final Map<String, ATRewardInfo> m15654aa() {
        return this.f18496M;
    }

    /* JADX INFO: renamed from: ab */
    public final String m15655ab() {
        return this.f18498O;
    }

    /* JADX INFO: renamed from: n */
    private void m15569n(String str) {
        this.f18498O = str;
    }

    /* JADX INFO: renamed from: ac */
    public final String m15656ac() {
        return this.f18499P;
    }

    /* JADX INFO: renamed from: o */
    private void m15572o(String str) {
        this.f18499P = str;
    }

    /* JADX INFO: renamed from: b */
    private void m15490b(Map<String, ATRewardInfo> map) {
        this.f18496M = map;
    }

    /* JADX INFO: renamed from: ad */
    public final ATRewardInfo m15657ad() {
        return this.f18497N;
    }

    /* JADX INFO: renamed from: a */
    private void m15463a(ATRewardInfo aTRewardInfo) {
        this.f18497N = aTRewardInfo;
    }

    /* JADX INFO: renamed from: ae */
    public final Map<String, Object> m15658ae() {
        return this.f18495L;
    }

    /* JADX INFO: renamed from: c */
    private void m15511c(Map<String, Object> map) {
        this.f18495L = map;
    }

    /* JADX INFO: renamed from: af */
    public final int m15659af() {
        return this.f18493J;
    }

    /* JADX INFO: renamed from: v */
    private void m15590v(int i) {
        this.f18493J = i;
    }

    /* JADX INFO: renamed from: ag */
    public final int m15660ag() {
        return this.f18490G;
    }

    /* JADX INFO: renamed from: w */
    private void m15592w(int i) {
        this.f18490G = i;
    }

    /* JADX INFO: renamed from: ah */
    public final String m15661ah() {
        return this.f18491H;
    }

    /* JADX INFO: renamed from: p */
    private void m15575p(String str) {
        this.f18491H = str;
    }

    /* JADX INFO: renamed from: ai */
    public final int m15662ai() {
        return this.f18492I;
    }

    /* JADX INFO: renamed from: x */
    private void m15594x(int i) {
        this.f18492I = i;
    }

    /* JADX INFO: renamed from: aj */
    public final long m15663aj() {
        return this.f18485B;
    }

    /* JADX INFO: renamed from: k */
    private void m15557k(long j) {
        this.f18485B = j;
    }

    /* JADX INFO: renamed from: ak */
    public final long m15664ak() {
        return this.f18486C;
    }

    /* JADX INFO: renamed from: l */
    private void m15561l(long j) {
        this.f18486C = j;
    }

    /* JADX INFO: renamed from: bR */
    private int m15497bR() {
        return this.f18487D;
    }

    /* JADX INFO: renamed from: y */
    private void m15596y(int i) {
        this.f18487D = i;
    }

    /* JADX INFO: renamed from: al */
    public final String m15665al() {
        return this.f18488E;
    }

    /* JADX INFO: renamed from: q */
    private void m15578q(String str) {
        this.f18488E = str;
    }

    /* JADX INFO: renamed from: am */
    public final int m15666am() {
        return this.f18631z;
    }

    /* JADX INFO: renamed from: z */
    private void m15598z(int i) {
        this.f18631z = i;
    }

    /* JADX INFO: renamed from: an */
    public final long m15667an() {
        return this.f18484A;
    }

    /* JADX INFO: renamed from: m */
    private void m15565m(long j) {
        this.f18484A = j;
    }

    /* JADX INFO: renamed from: ao */
    public final int m15668ao() {
        return this.f18630y;
    }

    /* JADX INFO: renamed from: A */
    private void m15433A(int i) {
        this.f18630y = i;
    }

    /* JADX INFO: renamed from: ap */
    public final long m15669ap() {
        return this.f18616k;
    }

    /* JADX INFO: renamed from: n */
    private void m15568n(long j) {
        this.f18616k = j;
    }

    /* JADX INFO: renamed from: aq */
    public final long m15670aq() {
        return this.f18617l;
    }

    /* JADX INFO: renamed from: o */
    private void m15571o(long j) {
        this.f18617l = j;
    }

    /* JADX INFO: renamed from: ar */
    public final int m15671ar() {
        return this.f18618m;
    }

    /* JADX INFO: renamed from: B */
    private void m15434B(int i) {
        this.f18618m = i;
    }

    /* JADX INFO: renamed from: bS */
    private int m15498bS() {
        return this.f18619n;
    }

    /* JADX INFO: renamed from: C */
    private void m15435C(int i) {
        this.f18619n = i;
    }

    /* JADX INFO: renamed from: as */
    public final int m15672as() {
        return this.f18620o;
    }

    /* JADX INFO: renamed from: D */
    private void m15436D(int i) {
        this.f18620o = i;
    }

    /* JADX INFO: renamed from: at */
    public final long m15673at() {
        return this.f18621p;
    }

    /* JADX INFO: renamed from: p */
    private void m15574p(long j) {
        this.f18621p = j;
    }

    /* JADX INFO: renamed from: au */
    public final long m15674au() {
        return this.f18622q;
    }

    /* JADX INFO: renamed from: q */
    private void m15577q(long j) {
        this.f18622q = j;
    }

    /* JADX INFO: renamed from: av */
    public final long m15675av() {
        return this.f18623r;
    }

    /* JADX INFO: renamed from: r */
    private void m15580r(long j) {
        this.f18623r = j;
    }

    /* JADX INFO: renamed from: bT */
    private int m15499bT() {
        return this.f18624s;
    }

    /* JADX INFO: renamed from: E */
    private void m15437E(int i) {
        this.f18624s = i;
    }

    /* JADX INFO: renamed from: bU */
    private int m15500bU() {
        return this.f18625t;
    }

    /* JADX INFO: renamed from: F */
    private void m15438F(int i) {
        this.f18625t = i;
    }

    /* JADX INFO: renamed from: bV */
    private int m15501bV() {
        return this.f18626u;
    }

    /* JADX INFO: renamed from: G */
    private void m15439G(int i) {
        this.f18626u = i;
    }

    /* JADX INFO: renamed from: aw */
    public final int m15676aw() {
        return this.f18627v;
    }

    /* JADX INFO: renamed from: H */
    private void m15440H(int i) {
        this.f18627v = i;
    }

    /* JADX INFO: renamed from: bW */
    private C4649bu m15502bW() {
        return this.f18489F;
    }

    /* JADX INFO: renamed from: a */
    private void m15467a(C4649bu c4649bu) {
        this.f18489F = c4649bu;
    }

    /* JADX INFO: renamed from: ax */
    public final JSONArray m15677ax() {
        return this.f18531aV;
    }

    /* JADX INFO: renamed from: e */
    private void m15530e(JSONArray jSONArray) {
        this.f18531aV = jSONArray;
    }

    /* JADX INFO: renamed from: ay */
    public final JSONArray m15678ay() {
        return this.f18532aW;
    }

    /* JADX INFO: renamed from: f */
    private void m15535f(JSONArray jSONArray) {
        this.f18532aW = jSONArray;
    }

    /* JADX INFO: renamed from: az */
    public final JSONArray m15679az() {
        return this.f18533aX;
    }

    /* JADX INFO: renamed from: g */
    private void m15541g(JSONArray jSONArray) {
        this.f18533aX = jSONArray;
    }

    /* JADX INFO: renamed from: aA */
    public final JSONArray m15631aA() {
        return this.f18535aZ;
    }

    /* JADX INFO: renamed from: h */
    private void m15546h(JSONArray jSONArray) {
        this.f18535aZ = jSONArray;
    }

    /* JADX INFO: renamed from: bX */
    private long m15503bX() {
        return this.f18579bR;
    }

    /* JADX INFO: renamed from: s */
    private void m15583s(long j) {
        this.f18579bR = j;
    }

    /* JADX INFO: renamed from: aB */
    public final long m15632aB() {
        return this.f18502S;
    }

    /* JADX INFO: renamed from: t */
    private void m15586t(long j) {
        this.f18502S = j;
    }

    /* JADX INFO: renamed from: aC */
    public final int m15633aC() {
        return this.f18503T;
    }

    /* JADX INFO: renamed from: I */
    private void m15441I(int i) {
        this.f18503T = i;
    }

    /* JADX INFO: renamed from: aD */
    public final long m15634aD() {
        return this.f18504U;
    }

    /* JADX INFO: renamed from: u */
    private void m15589u(long j) {
        this.f18504U = j;
    }

    /* JADX INFO: renamed from: aE */
    public final int m15635aE() {
        return this.f18505V;
    }

    /* JADX INFO: renamed from: J */
    private void m15442J(int i) {
        this.f18505V = i;
    }

    /* JADX INFO: renamed from: bY */
    private String m15504bY() {
        return this.f18540ae;
    }

    /* JADX INFO: renamed from: r */
    private void m15581r(String str) {
        this.f18540ae = str;
    }

    /* JADX INFO: renamed from: aF */
    public final String m15636aF() {
        return this.f18541af;
    }

    /* JADX INFO: renamed from: s */
    private void m15584s(String str) {
        this.f18541af = str;
    }

    /* JADX INFO: renamed from: aG */
    public final JSONArray m15637aG() {
        return this.f18590bc;
    }

    /* JADX INFO: renamed from: i */
    private void m15551i(JSONArray jSONArray) {
        this.f18590bc = jSONArray;
    }

    /* JADX INFO: renamed from: bZ */
    private long m15505bZ() {
        return this.f18547al;
    }

    /* JADX INFO: renamed from: v */
    private void m15591v(long j) {
        this.f18547al = j;
    }

    /* JADX INFO: renamed from: ca */
    private long m15513ca() {
        return this.f18548am;
    }

    /* JADX INFO: renamed from: w */
    private void m15593w(long j) {
        this.f18548am = j;
    }

    /* JADX INFO: renamed from: aH */
    public final JSONArray m15638aH() {
        return this.f18591bd;
    }

    /* JADX INFO: renamed from: j */
    private void m15555j(JSONArray jSONArray) {
        this.f18591bd = jSONArray;
    }

    /* JADX INFO: renamed from: aI */
    public final int m15639aI() {
        return this.f18582bU;
    }

    /* JADX INFO: renamed from: K */
    private void m15443K(int i) {
        this.f18582bU = i;
    }

    /* JADX INFO: renamed from: aJ */
    public final int m15640aJ() {
        return this.f18581bT;
    }

    /* JADX INFO: renamed from: L */
    private void m15444L(int i) {
        this.f18581bT = i;
    }

    /* JADX INFO: renamed from: aK */
    public final double m15641aK() {
        return this.f18580bS;
    }

    /* JADX INFO: renamed from: c */
    private void m15506c(double d) {
        this.f18580bS = d;
    }

    /* JADX INFO: renamed from: cb */
    private int m15514cb() {
        return this.f18583bV;
    }

    /* JADX INFO: renamed from: M */
    private void m15445M(int i) {
        this.f18583bV = i;
    }

    /* JADX INFO: renamed from: cc */
    private int m15515cc() {
        return this.f18584bW;
    }

    /* JADX INFO: renamed from: N */
    private void m15446N(int i) {
        this.f18584bW = i;
    }

    /* JADX INFO: renamed from: aL */
    public final int m15642aL() {
        return this.f18558aw;
    }

    /* JADX INFO: renamed from: O */
    private void m15447O(int i) {
        this.f18558aw = i;
    }

    /* JADX INFO: renamed from: cd */
    private int m15516cd() {
        return this.f18559ax;
    }

    /* JADX INFO: renamed from: P */
    private void m15448P(int i) {
        this.f18559ax = i;
    }

    /* JADX INFO: renamed from: ce */
    private int m15517ce() {
        return this.f18510aA;
    }

    /* JADX INFO: renamed from: Q */
    private void m15449Q(int i) {
        this.f18510aA = i;
    }

    /* JADX INFO: renamed from: aM */
    public final JSONObject m15643aM() {
        return this.f18585bX;
    }

    /* JADX INFO: renamed from: f */
    private void m15536f(JSONObject jSONObject) {
        this.f18585bX = jSONObject;
    }

    /* JADX INFO: renamed from: aN */
    public final boolean m15644aN() {
        return this.f18512aC == 1;
    }

    /* JADX INFO: renamed from: aO */
    public final boolean m15645aO() {
        return this.f18513aD == 1;
    }

    /* JADX INFO: renamed from: R */
    private void m15450R(int i) {
        this.f18513aD = i;
    }

    /* JADX INFO: renamed from: aP */
    public final boolean m15646aP() {
        return this.f18512aC == 2;
    }

    /* JADX INFO: renamed from: aQ */
    public final boolean m15647aQ() {
        return this.f18512aC == 0;
    }

    /* JADX INFO: renamed from: aR */
    public final int m15648aR() {
        return this.f18514aE;
    }

    /* JADX INFO: renamed from: S */
    private void m15451S(int i) {
        this.f18514aE = i;
    }

    /* JADX INFO: renamed from: aS */
    public final int m15649aS() {
        return this.f18515aF;
    }

    /* JADX INFO: renamed from: T */
    private void m15452T(int i) {
        this.f18515aF = i;
    }

    /* JADX INFO: renamed from: aT */
    public final int m15650aT() {
        return this.f18516aG;
    }

    /* JADX INFO: renamed from: U */
    private void m15453U(int i) {
        this.f18516aG = i;
    }

    /* JADX INFO: renamed from: a */
    private void m15474a(double[][] dArr) {
        this.f18517aH = dArr;
    }

    /* JADX INFO: renamed from: aU */
    public final double[][] m15651aU() {
        return this.f18517aH;
    }

    /* JADX INFO: renamed from: aV */
    public final int m15652aV() {
        return this.f18512aC;
    }

    /* JADX INFO: renamed from: a */
    public final void m15628a(int i) {
        this.f18512aC = i;
    }

    /* JADX INFO: renamed from: aW */
    public final int m15653aW() {
        return this.f18518aI;
    }

    /* JADX INFO: renamed from: V */
    private void m15454V(int i) {
        this.f18518aI = i;
    }

    /* JADX INFO: renamed from: bc */
    public final int m15695bc() {
        return this.f18604bq;
    }

    /* JADX INFO: renamed from: W */
    private void m15455W(int i) {
        this.f18604bq = i;
    }

    /* JADX INFO: renamed from: cf */
    private int[] m15518cf() {
        return this.f18605br;
    }

    /* JADX INFO: renamed from: a */
    private void m15473a(int[] iArr) {
        this.f18605br = iArr;
    }

    /* JADX INFO: renamed from: X */
    private void m15456X(int i) {
        this.f18606bs = i;
    }

    /* JADX INFO: renamed from: bd */
    public final boolean m15696bd() {
        return this.f18606bs == 1;
    }

    /* JADX INFO: renamed from: be */
    public final C4675q m15697be() {
        return this.f18521aL;
    }

    /* JADX INFO: renamed from: bf */
    public final boolean m15698bf() {
        return this.f18596bi == 1;
    }

    /* JADX INFO: renamed from: cg */
    private int m15519cg() {
        return this.f18600bm;
    }

    /* JADX INFO: renamed from: Y */
    private void m15457Y(int i) {
        this.f18600bm = i;
    }

    /* JADX INFO: renamed from: bg */
    public final boolean m15699bg() {
        return this.f18600bm == 1;
    }

    /* JADX INFO: renamed from: bh */
    public final List<C4540d> m15700bh() {
        return this.f18575bN;
    }

    /* JADX INFO: renamed from: f */
    private void m15534f(List<C4540d> list) {
        this.f18575bN = list;
    }

    /* JADX INFO: renamed from: a */
    public static C5273l m15459a(String str, JSONObject jSONObject) {
        C5273l c5273lM15486b = m15486b(str, jSONObject);
        if (c5273lM15486b != null) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayList = new ArrayList();
            C5282u.m15800a(c5273lM15486b, concurrentHashMap, arrayList);
            c5273lM15486b.f18628w = arrayList;
            c5273lM15486b.f18629x = concurrentHashMap;
            C5206t.m14718a();
        }
        return c5273lM15486b;
    }

    /* JADX INFO: renamed from: bi */
    public final C4617ap m15701bi() {
        return this.f18610bw;
    }

    /* JADX INFO: renamed from: bj */
    public final boolean m15702bj() {
        return this.f18619n == 1;
    }

    /* JADX INFO: renamed from: a */
    private static List<C4627az> m15460a(String str, String str2, long j, C4630bb c4630bb) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                C4627az c4627az = new C4627az();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                c4627az.m10500j(jSONObjectOptJSONObject.optString("o_id"));
                c4627az.m10503k(jSONObjectOptJSONObject.optString("c_id"));
                c4627az.m10506l(jSONObjectOptJSONObject.optString("t"));
                c4627az.m10531w(jSONObjectOptJSONObject.optString("p_g"));
                c4627az.m10509m(jSONObjectOptJSONObject.optString("d"));
                c4627az.m10512n(jSONObjectOptJSONObject.optString("ic_u"));
                c4627az.m10515o(jSONObjectOptJSONObject.optString("im_u"));
                c4627az.m10518p(jSONObjectOptJSONObject.optString("f_i_u"));
                c4627az.m10520q(jSONObjectOptJSONObject.optString("a_c_u"));
                c4627az.m10522r(jSONObjectOptJSONObject.optString("c_t"));
                c4627az.m10524s(jSONObjectOptJSONObject.optString("v_u"));
                c4627az.m10493h(jSONObjectOptJSONObject.optInt("l_t"));
                c4627az.m10526t(jSONObjectOptJSONObject.optString("p_u"));
                c4627az.m10528u(jSONObjectOptJSONObject.optString("dl"));
                c4627az.m10530v(jSONObjectOptJSONObject.optString("c_u"));
                c4627az.m9196V(jSONObjectOptJSONObject.optString("ip_u"));
                c4627az.m9197W(jSONObjectOptJSONObject.optString("t_u"));
                c4627az.m9198X(jSONObjectOptJSONObject.optString("t_u_25"));
                c4627az.m9199Y(jSONObjectOptJSONObject.optString("t_u_50"));
                c4627az.m9200Z(jSONObjectOptJSONObject.optString("t_u_75"));
                c4627az.m9206aa(jSONObjectOptJSONObject.optString("t_u_100"));
                c4627az.m9207ab(jSONObjectOptJSONObject.optString("s_e_c_t_u"));
                c4627az.m9208ac(jSONObjectOptJSONObject.optString("c_t_u"));
                c4627az.m9209ad(jSONObjectOptJSONObject.optString("ip_n_u"));
                c4627az.m9210ae(jSONObjectOptJSONObject.optString("c_n_u"));
                c4627az.f12675c = jSONObjectOptJSONObject.optInt("o_a_d_c");
                c4627az.f12676d = jSONObjectOptJSONObject.optLong("o_a_p");
                c4627az.m9203a(j);
                c4627az.m10491g(jSONObjectOptJSONObject.optInt("unit_type"));
                c4627az.m9202a(jSONObjectOptJSONObject.optInt("c_m"));
                c4627az.m9212b(jSONObjectOptJSONObject.optString("ext_h_pic"));
                c4627az.m9193S(jSONObjectOptJSONObject.optString("ext_big_h_pic"));
                c4627az.m9194T(jSONObjectOptJSONObject.optString("ext_rect_h_pic"));
                c4627az.m9195U(jSONObjectOptJSONObject.optString("ext_home_h_pic"));
                c4627az.m9204a(str2);
                c4627az.m10534x(jSONObjectOptJSONObject.optString("pub"));
                c4627az.m10536y(jSONObjectOptJSONObject.optString("app_vc"));
                c4627az.m10538z(jSONObjectOptJSONObject.optString("pvc"));
                c4627az.m10443A(jSONObjectOptJSONObject.optString("pms"));
                c4627az.m10476a((AbstractC4683y) c4630bb);
                arrayList.add(c4627az);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final C4627az m15681b(String str) {
        List<C4627az> list = this.f18506W;
        if (list == null) {
            return null;
        }
        for (C4627az c4627az : list) {
            if (c4627az.m10490g() == null) {
                c4627az.m10476a((AbstractC4683y) this.f18507X);
            }
            if (TextUtils.equals(str, c4627az.m10495i()) && !c4627az.m9205a(this.f18507X)) {
                return c4627az;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bk */
    public final boolean m15703bk() {
        return System.currentTimeMillis() - this.f18579bR > this.f18616k;
    }

    /* JADX INFO: renamed from: bl */
    public final boolean m15704bl() {
        System.currentTimeMillis();
        return System.currentTimeMillis() - this.f18579bR > ((long) this.f18608bu);
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m15627a(String str, String str2, C4652bx c4652bx, ATAdRequest aTAdRequest) {
        C4675q c4675q;
        C4605ad c4605adM9612Y;
        int iM8854a;
        Map<String, Object> mapM9814s = c4652bx.m9814s();
        boolean zM14623b = C5201o.m14623b();
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (!TextUtils.isEmpty(c4652bx.m9586L())) {
            mapM9814s.put("payload", c4652bx.m9586L());
            if (c4652bx.m9612Y() != null && !TextUtils.isEmpty(c4652bx.m9612Y().m8876q())) {
                mapM9814s.put("bidtoken", c4652bx.m9612Y().m8876q());
            }
        }
        if (!TextUtils.isEmpty(c4652bx.m9667ad())) {
            mapM9814s.put("custom_inhouse_bid_result", c4652bx.m9667ad());
        }
        boolean z = false;
        mapM9814s.put("app_ccpa_switch", Boolean.valueOf(c5263bM15374b.m15280s() == 3));
        if (c5263bM15374b.m15281t() == 2 && zM14623b) {
            z = true;
        }
        mapM9814s.put("app_coppa_switch", Boolean.valueOf(z));
        mapM9814s.put("gdpr_consent", Boolean.valueOf(C4571u.m8354a(C4569s.m8182b().m8317g()).m8363b(c4652bx.m9795n())));
        if (c4652bx.m9795n() == 66 && c4652bx.m9612Y() != null && (iM8854a = c4652bx.m9612Y().m8854a(this.f18630y)) >= 0) {
            mapM9814s.put("ad_type", Integer.valueOf(iM8854a));
        } else {
            mapM9814s.put("ad_type", Integer.valueOf(c4652bx.m9680ak()));
        }
        if (this.f18559ax == 1) {
            mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.MEDIATION_WF_ID, str + "_" + this.f18490G + "_" + this.f18627v + "_" + str2);
        }
        mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.STACK_INFO, C5125t.m13864a().m13885f(str));
        if (c4652bx.m9795n() == 28 && (c4605adM9612Y = c4652bx.m9612Y()) != null) {
            mapM9814s.put("anythink_gsp", Double.valueOf(C5201o.m14603a(c4652bx) * c4605adM9612Y.f12462l));
        }
        String strM14554n = C5198l.m14554n();
        if (!TextUtils.isEmpty(strM14554n)) {
            mapM9814s.put(ATAdConst.KEY.WECHAT_APPID, strM14554n);
        }
        if (c4652bx.m9795n() == 35 || c4652bx.m9830y() == 3 || c4652bx.m9830y() == 4 || c4652bx.m9830y() == 7) {
            C4682x c4682x = new C4682x();
            c4682x.f13650i = c4652bx.m9586L();
            c4682x.f13651j = c4652bx.m9795n();
            c4682x.f13646e = c4652bx.m9576G();
            c4682x.f13647f = str2;
            c4682x.f13642a = str;
            c4682x.f13644c = this.f18490G;
            c4682x.f13645d = this.f18627v;
            c4682x.f13643b = this.f18630y;
            c4682x.f13652k = c4652bx.m9799o();
            if (aTAdRequest != null) {
                c4682x.f13654m = aTAdRequest.getChannelSource();
            }
            c4682x.f13656o = c4652bx.m9811r();
            C4605ad c4605adM9612Y2 = c4652bx.m9612Y();
            if (c4605adM9612Y2 != null) {
                c4682x.f13655n = c4605adM9612Y2.m8854a(this.f18630y);
                c4682x.f13649h = c4605adM9612Y2.m8882w();
                c4682x.f13648g = c4605adM9612Y2.getOriginRequestId();
            } else {
                c4682x.f13655n = -1;
            }
            String str3 = "";
            c4682x.f13653l = c4605adM9612Y2 != null ? c4605adM9612Y2.f12457g : "";
            if (c4605adM9612Y2 != null) {
                str3 = c4605adM9612Y2.f12458h;
            }
            c4682x.f13658q = str3;
            if (c4652bx.m9795n() == 35) {
                c4682x.f13661t = this.f18507X;
            } else {
                c4682x.f13661t = C4640bl.m9303u(this.f18578bQ);
            }
            AbstractC4683y abstractC4683y = c4682x.f13661t;
            if (abstractC4683y != null) {
                abstractC4683y.m10798r(this.f18630y);
            }
            c4682x.f13657p = c4605adM9612Y2 != null ? c4605adM9612Y2.f12456f : 0L;
            c4682x.f13659r = this.f18583bV;
            c4682x.f13660s = this.f18584bW;
            try {
                mapM9814s.put(C4489a.a.f10529d, m15382aX());
                C4569s c4569sM8182b = C4569s.m8182b();
                C4498e c4498e = new C4498e();
                C4500g c4500g = new C4500g(c4682x);
                C4499f c4499f = new C4499f();
                C4496c c4496c = new C4496c();
                if (c4652bx.m9612Y() != null) {
                    c4496c = c4652bx.m9612Y().m8885z();
                }
                c4498e.m7567a(c4500g);
                c4498e.m7566a(c4499f);
                c4498e.m7565a(c4496c);
                mapM9814s.put(C4489a.a.f10528c, C4493c.m7545a(c4498e));
                C4497d c4497d = new C4497d();
                c4497d.m7558e(C5198l.m14542i());
                c4497d.m7555b(C5198l.m14496H());
                mapM9814s.put(C4489a.a.f10526a, C4493c.m7545a(c4497d));
                C4494a c4494a = new C4494a();
                c4494a.m7550a();
                c4494a.m7551a(C5201o.m14605a());
                c4494a.m7552b(C4569s.m8182b().m8334p());
                c4494a.m7553c(C4569s.m8182b().m8337q());
                mapM9814s.put(C4489a.a.f10527b, C4493c.m7545a(c4494a));
                ATUserDeviceInfo aTUserDeviceInfoM8241S = c4569sM8182b.m8241S();
                if (aTUserDeviceInfoM8241S != null) {
                    mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_USER_DEVICE_INFO, aTUserDeviceInfoM8241S);
                }
                String[] strArrM8316f = c4569sM8182b.m8316f();
                if (strArrM8316f != null && strArrM8316f.length > 0) {
                    mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DENNY_DEVICE_INFO, strArrM8316f);
                }
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_ID, c4569sM8182b.m8334p());
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_APP_KEY, c4569sM8182b.m8337q());
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID, c4682x.f13642a);
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_SYSTEM_DEV_FRAMEWORK_TYPE, C5198l.m14550l());
                Location locationM8342t = c4569sM8182b.m8342t();
                if (locationM8342t != null) {
                    mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_LOCATION, locationM8342t);
                }
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_WX_INSTALL_STATUS, Boolean.valueOf(c4569sM8182b.m8341s()));
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_DELAY_INSPECT_TIME, Long.valueOf(ATSDKGlobalSetting.mDelayInspectTime));
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_INSPECT_INTERVAL, Long.valueOf(ATSDKGlobalSetting.mInspectInterval));
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_RUNNING_APP_PROCESSES, Boolean.valueOf(!ATSDKGlobalSetting.isDenyApi_getRunningAppProcesses()));
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_ENABLE_GET_DEVICE_INFO_IN_BG, Boolean.valueOf(ATSDKGlobalSetting.enableGetDeviceInfoInBg));
                mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_EXCLUDE_PKG_LIST, C4569s.m8182b().m8324k());
            } catch (Throwable unused) {
            }
        }
        if (c4652bx.m9795n() == 50 && this.f18510aA == 1) {
            mapM9814s.put("pangle_request_id", str2);
        }
        ATAdConst.CURRENCY currency = ATAdConst.CURRENCY.RMB;
        if (TextUtils.equals(c4652bx.m9637aC(), C4559i.k.f11437a)) {
            currency = ATAdConst.CURRENCY.USD;
        }
        mapM9814s.put("gm_currency", currency);
        if (c4652bx.m9795n() == 2) {
            mapM9814s.put("anythink_g_ra_label", c4652bx.m9646aL());
            mapM9814s.put("admob_init_mode", Integer.valueOf(c5263bM15374b.m15245aq()));
            mapM9814s.put("admob_adsource_id", c4652bx.m9576G());
            if (c4652bx.m9656aV() == 1 && (c4675q = this.f18521aL) != null) {
                mapM9814s.put("admob_hybrid_status", Boolean.valueOf(c4675q.m10364a()));
                if (this.f18521aL.m10364a() || this.f18521aL.f13483b) {
                    mapM9814s.put("mediation_request_id", str2);
                }
            }
        }
        if (c4652bx.m9680ak() == 0) {
            mapM9814s.put(a.f18701aq, Integer.valueOf(this.f18604bq));
            if (c4652bx.m9648aN() == null) {
                mapM9814s.put(a.f18702ar, this.f18605br);
            } else {
                mapM9814s.put(a.f18702ar, c4652bx.m9648aN());
            }
            mapM9814s.put("nw_firm_id", Integer.valueOf(c4652bx.m9795n()));
        }
        JSONObject jSONObjectM15191R = c5263bM15374b.m15191R();
        if (jSONObjectM15191R != null) {
            try {
                String string = jSONObjectM15191R.getString(String.valueOf(c4652bx.m9795n()));
                if (!TextUtils.isEmpty(string)) {
                    mapM9814s.put("network_ext", string);
                }
            } catch (Exception unused2) {
            }
        }
        JSONArray jSONArrayM9651aQ = c4652bx.m9651aQ();
        if (jSONArrayM9651aQ != null && jSONArrayM9651aQ.length() > 0) {
            mapM9814s.put("web_content_urls", jSONArrayM9651aQ);
        }
        int iM9652aR = c4652bx.m9652aR();
        if (iM9652aR > 0) {
            mapM9814s.put(C4813k.f14697az, Integer.valueOf(iM9652aR));
        }
        mapM9814s.put("ad_s_reqf_mode", Integer.valueOf(c4652bx.m9653aS()));
        mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, Integer.valueOf(this.f18630y));
        mapM9814s.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GM_REFRESH_KEY, Boolean.valueOf(c5263bM15374b.m15243ao()));
        if (c4652bx.m9795n() == 8) {
            mapM9814s.put("load_params_switch", Integer.valueOf(c4652bx.m9714bb()));
        }
        if (c4652bx.m9795n() == 39) {
            mapM9814s.put("bid_max_time", Long.valueOf(c4652bx.m9721bi()));
            mapM9814s.put("splash_type", Integer.valueOf(c4652bx.m9724bl()));
        }
        if (c4652bx.m9795n() == 77) {
            mapM9814s.put("mediation_request_id", str2);
        }
        if (c4652bx.m9795n() == 22) {
            mapM9814s.put("bd_imp_type", Integer.valueOf(c4652bx.m9687ar()));
        }
        mapM9814s.put("c_b_i_r", Integer.valueOf(c4652bx.m9751e()));
        return mapM9814s;
    }

    /* JADX INFO: renamed from: bm */
    public final boolean m15705bm() {
        return !TextUtils.isEmpty(this.f18602bo);
    }

    /* JADX INFO: renamed from: bn */
    public final Boolean m15706bn() {
        return this.f18607bt;
    }

    /* JADX INFO: renamed from: a */
    public final void m15630a(Boolean bool) {
        this.f18607bt = bool;
    }

    /* JADX INFO: renamed from: bo */
    public final int m15707bo() {
        return this.f18608bu;
    }

    /* JADX INFO: renamed from: Z */
    private void m15458Z(int i) {
        this.f18608bu = i;
    }

    /* JADX INFO: renamed from: ci */
    private String m15521ci() {
        return this.f18609bv;
    }

    /* JADX INFO: renamed from: t */
    private void m15587t(String str) {
        this.f18609bv = str;
    }

    /* JADX INFO: renamed from: a */
    private void m15465a(C4617ap c4617ap) {
        this.f18610bw = c4617ap;
    }

    /* JADX INFO: renamed from: bp */
    public final int m15708bp() {
        return this.f18611bx;
    }

    /* JADX INFO: renamed from: aa */
    private void m15476aa(int i) {
        this.f18611bx = i;
    }

    /* JADX INFO: renamed from: bq */
    public final boolean m15709bq() {
        return this.f18522aM;
    }

    /* JADX INFO: renamed from: br */
    public final void m15710br() {
        this.f18522aM = true;
    }

    /* JADX INFO: renamed from: bs */
    public final JSONArray m15711bs() {
        return this.f18593bf;
    }

    /* JADX INFO: renamed from: k */
    private void m15559k(JSONArray jSONArray) {
        this.f18593bf = jSONArray;
    }

    /* JADX INFO: renamed from: bt */
    public final JSONArray m15712bt() {
        return this.f18594bg;
    }

    /* JADX INFO: renamed from: l */
    private void m15563l(JSONArray jSONArray) {
        this.f18594bg = jSONArray;
    }

    /* JADX INFO: renamed from: bu */
    public final int m15713bu() {
        return this.f18612by;
    }

    /* JADX INFO: renamed from: ab */
    private void m15477ab(int i) {
        this.f18612by = i;
    }

    /* JADX INFO: renamed from: bv */
    public final int m15714bv() {
        return this.f18613bz;
    }

    /* JADX INFO: renamed from: ac */
    private void m15478ac(int i) {
        this.f18613bz = i;
    }

    /* JADX INFO: renamed from: bw */
    public final int m15715bw() {
        return this.f18562bA;
    }

    /* JADX INFO: renamed from: ad */
    private void m15479ad(int i) {
        this.f18562bA = i;
    }

    /* JADX INFO: renamed from: bx */
    public final C4610ai m15716bx() {
        return this.f18563bB;
    }

    /* JADX INFO: renamed from: a */
    private void m15464a(C4610ai c4610ai) {
        this.f18563bB = c4610ai;
    }

    /* JADX INFO: renamed from: by */
    public final List<String> m15717by() {
        return this.f18564bC;
    }

    /* JADX INFO: renamed from: g */
    private void m15540g(List<String> list) {
        this.f18564bC = list;
    }

    /* JADX INFO: renamed from: bz */
    public final JSONObject m15718bz() {
        return this.f18565bD;
    }

    /* JADX INFO: renamed from: g */
    private void m15542g(JSONObject jSONObject) {
        this.f18565bD = jSONObject;
    }

    /* JADX INFO: renamed from: bA */
    public final int m15683bA() {
        return this.f18566bE;
    }

    /* JADX INFO: renamed from: ae */
    private void m15480ae(int i) {
        this.f18566bE = i;
    }

    /* JADX INFO: renamed from: bB */
    public final int m15684bB() {
        return this.f18567bF;
    }

    /* JADX INFO: renamed from: af */
    private void m15481af(int i) {
        this.f18567bF = i;
    }

    /* JADX INFO: renamed from: bC */
    public final int m15685bC() {
        return this.f18568bG;
    }

    /* JADX INFO: renamed from: ag */
    private void m15482ag(int i) {
        this.f18568bG = i;
    }

    /* JADX INFO: renamed from: bD */
    public final int m15686bD() {
        return this.f18573bL;
    }

    /* JADX INFO: renamed from: ah */
    private void m15483ah(int i) {
        this.f18573bL = i;
    }

    /* JADX INFO: renamed from: bE */
    public final JSONObject m15687bE() {
        return this.f18569bH;
    }

    /* JADX INFO: renamed from: h */
    private void m15547h(JSONObject jSONObject) {
        this.f18569bH = jSONObject;
    }

    /* JADX INFO: renamed from: bF */
    public final int m15688bF() {
        return this.f18570bI;
    }

    /* JADX INFO: renamed from: ai */
    private void m15484ai(int i) {
        this.f18570bI = i;
    }

    /* JADX INFO: renamed from: bG */
    public final long m15689bG() {
        return this.f18571bJ;
    }

    /* JADX INFO: renamed from: bH */
    public final int m15690bH() {
        return this.f18572bK;
    }

    /* JADX INFO: renamed from: b */
    public final void m15682b(int i) {
        this.f18572bK = i;
    }

    /* JADX INFO: renamed from: bI */
    public final boolean m15691bI() {
        int i = this.f18572bK;
        return i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: bJ */
    public final long m15692bJ() {
        return this.f18574bM;
    }

    /* JADX INFO: renamed from: x */
    private void m15595x(long j) {
        this.f18574bM = j;
    }

    /* JADX INFO: renamed from: aj */
    private void m15485aj(int i) {
        this.f18586bY = i;
    }

    /* JADX INFO: renamed from: y */
    private void m15597y(long j) {
        this.f18587bZ = j;
    }

    /* JADX INFO: renamed from: bK */
    public final boolean m15693bK() {
        return this.f18586bY == 1;
    }

    /* JADX INFO: renamed from: bL */
    public final long m15694bL() {
        return this.f18587bZ;
    }

    /* JADX INFO: renamed from: q */
    public final int m15733q() {
        return this.f18596bi == 1 ? 2 : 1;
    }

    /* JADX INFO: renamed from: G */
    public final int m15605G() {
        int i = this.f18523aN;
        if (i != -1 && this.f18524aO == 1) {
            this.f18550ao = i;
        }
        return this.f18550ao;
    }

    /* JADX INFO: renamed from: ch */
    private C4652bx m15520ch() {
        List<C4652bx> listM15797a = C5282u.m15797a(this, this.f18534aY);
        if (listM15797a.size() > 0) {
            return listM15797a.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15475a(C5273l c5273l) {
        if (c5273l == null) {
            return true;
        }
        return (TextUtils.equals(this.f18488E, c5273l.f18488E) || m15383aY()) ? false : true;
    }
}
