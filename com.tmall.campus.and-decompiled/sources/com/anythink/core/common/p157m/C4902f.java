package com.anythink.core.common.p157m;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.anythink.core.api.ATCustomRuleKeys;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATUserDeviceInfo;
import com.anythink.core.bridge.p108a.C4491b;
import com.anythink.core.common.p115b.C4542f;
import com.anythink.core.common.p116c.C4545b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p121h.C4656ca;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.varbto.utils.api.MediationUtilsManager;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4902f {

    /* JADX INFO: renamed from: A */
    public static final String f15098A = "ps_id";

    /* JADX INFO: renamed from: B */
    public static final String f15099B = "it_src";

    /* JADX INFO: renamed from: C */
    public static final String f15100C = "lat";

    /* JADX INFO: renamed from: D */
    public static final String f15101D = "lon";

    /* JADX INFO: renamed from: E */
    public static final String f15102E = "inst_wx";

    /* JADX INFO: renamed from: F */
    public static final String f15103F = "mini_sdk";

    /* JADX INFO: renamed from: G */
    public static final String f15104G = "ms_type";

    /* JADX INFO: renamed from: H */
    public static final String f15105H = "device_set";

    /* JADX INFO: renamed from: I */
    public static final String f15106I = "gdpr_cs";

    /* JADX INFO: renamed from: J */
    public static final String f15107J = "abtest_id";

    /* JADX INFO: renamed from: K */
    public static final String f15108K = "first_init_time";

    /* JADX INFO: renamed from: L */
    public static final String f15109L = "days_from_first_init";

    /* JADX INFO: renamed from: M */
    public static final String f15110M = "cs_cl";

    /* JADX INFO: renamed from: N */
    public static final String f15111N = "is_ofm";

    /* JADX INFO: renamed from: O */
    public static final String f15112O = "app_id";

    /* JADX INFO: renamed from: P */
    public static final String f15113P = "api_ver";

    /* JADX INFO: renamed from: Q */
    public static final String f15114Q = "custom";

    /* JADX INFO: renamed from: R */
    public static final String f15115R = "data";

    /* JADX INFO: renamed from: S */
    public static final String f15116S = "tcp_tk_da_type";

    /* JADX INFO: renamed from: T */
    public static final String f15117T = "ofl";

    /* JADX INFO: renamed from: U */
    public static final String f15118U = "tcp_rate";

    /* JADX INFO: renamed from: V */
    public static final String f15119V = "sample_rate";

    /* JADX INFO: renamed from: W */
    public static final String f15120W = "p";

    /* JADX INFO: renamed from: X */
    public static final String f15121X = "p2";

    /* JADX INFO: renamed from: Y */
    public static final String f15122Y = "sign";

    /* JADX INFO: renamed from: Z */
    public static final String f15123Z = "common";

    /* JADX INFO: renamed from: a */
    public static final String f15124a = "platform";

    /* JADX INFO: renamed from: aA */
    public static final String f15125aA = "u_a";

    /* JADX INFO: renamed from: aB */
    public static final String f15126aB = "b_p";

    /* JADX INFO: renamed from: aC */
    public static final String f15127aC = "d_s";

    /* JADX INFO: renamed from: aD */
    public static final String f15128aD = "s_d";

    /* JADX INFO: renamed from: aE */
    public static final String f15129aE = "a_cl";

    /* JADX INFO: renamed from: aF */
    public static final String f15130aF = "http_type";

    /* JADX INFO: renamed from: aG */
    public static final String f15131aG = "ip_v4";

    /* JADX INFO: renamed from: aH */
    public static final String f15132aH = "ip_v6";

    /* JADX INFO: renamed from: aI */
    public static final String f15133aI = "test_mode";

    /* JADX INFO: renamed from: aJ */
    public static final String f15134aJ = "cpu";

    /* JADX INFO: renamed from: aK */
    public static final String f15135aK = "isroot";

    /* JADX INFO: renamed from: aL */
    public static final String f15136aL = "isagent";

    /* JADX INFO: renamed from: aM */
    public static final String f15137aM = "is_sim";

    /* JADX INFO: renamed from: aN */
    public static final String f15138aN = "is_mul";

    /* JADX INFO: renamed from: aO */
    public static final String f15139aO = "is_vpn";

    /* JADX INFO: renamed from: aP */
    public static final String f15140aP = "is_charge";

    /* JADX INFO: renamed from: aQ */
    public static final String f15141aQ = "battery";

    /* JADX INFO: renamed from: aR */
    public static final String f15142aR = "http_able";

    /* JADX INFO: renamed from: aS */
    public static final String f15143aS = "bld_type";

    /* JADX INFO: renamed from: aT */
    public static final String f15144aT = "bld_tags";

    /* JADX INFO: renamed from: aU */
    public static final String f15145aU = "bld_user";

    /* JADX INFO: renamed from: aV */
    public static final String f15146aV = "bld_radio";

    /* JADX INFO: renamed from: aW */
    public static final String f15147aW = "bld_bootloader";

    /* JADX INFO: renamed from: aX */
    public static final String f15148aX = "bld_hardware";

    /* JADX INFO: renamed from: aY */
    public static final String f15149aY = "bld_host";

    /* JADX INFO: renamed from: aZ */
    public static final String f15150aZ = "bld_codename";

    /* JADX INFO: renamed from: aa */
    public static final int f15151aa = 1;

    /* JADX INFO: renamed from: ab */
    public static final int f15152ab = 2;

    /* JADX INFO: renamed from: ac */
    public static final int f15153ac = 3;

    /* JADX INFO: renamed from: ad */
    public static final String f15154ad = "area_type";

    /* JADX INFO: renamed from: ae */
    public static final String f15155ae = "sp_http";

    /* JADX INFO: renamed from: af */
    public static final String f15156af = "os_fw";

    /* JADX INFO: renamed from: ag */
    public static final String f15157ag = "is_test";

    /* JADX INFO: renamed from: ah */
    public static final String f15158ah = "user_num";

    /* JADX INFO: renamed from: ai */
    public static final String f15159ai = "cp_device_id";

    /* JADX INFO: renamed from: aj */
    public static final String f15160aj = "cp_pl_id";

    /* JADX INFO: renamed from: ak */
    public static int f15161ak = -1;

    /* JADX INFO: renamed from: al */
    public static int f15162al = -1;

    /* JADX INFO: renamed from: am */
    public static final String f15163am = "al_it_apil";

    /* JADX INFO: renamed from: an */
    public static final String f15164an = "wx_data";

    /* JADX INFO: renamed from: ao */
    public static final String f15165ao = "cached";

    /* JADX INFO: renamed from: ap */
    public static final String f15166ap = "cached";

    /* JADX INFO: renamed from: aq */
    public static final String f15167aq = "n_cache";

    /* JADX INFO: renamed from: ar */
    public static final String f15168ar = "get_1st_rl";

    /* JADX INFO: renamed from: as */
    public static final String f15169as = "value_d";

    /* JADX INFO: renamed from: at */
    public static final String f15170at = "pl_type";

    /* JADX INFO: renamed from: au */
    public static final String f15171au = "amazon_id";

    /* JADX INFO: renamed from: av */
    public static final String f15172av = "amazon_lat";

    /* JADX INFO: renamed from: aw */
    public static final String f15173aw = "t_mem";

    /* JADX INFO: renamed from: ax */
    public static final String f15174ax = "c_num";

    /* JADX INFO: renamed from: ay */
    public static final String f15175ay = "t_store";

    /* JADX INFO: renamed from: az */
    public static final String f15176az = "s_c";

    /* JADX INFO: renamed from: b */
    public static final String f15177b = "os_vn";

    /* JADX INFO: renamed from: bA */
    public static final String f15178bA = "u_t";

    /* JADX INFO: renamed from: bB */
    public static final String f15179bB = "channel_from";

    /* JADX INFO: renamed from: bC */
    public static final String f15180bC = "is_fdevice";

    /* JADX INFO: renamed from: bD */
    public static final String f15181bD = "d_r_ls";

    /* JADX INFO: renamed from: bE */
    public static final String f15182bE = "sensor_deny";

    /* JADX INFO: renamed from: bF */
    public static final String f15183bF = "device_minor_data_deny";

    /* JADX INFO: renamed from: bG */
    public static final String f15184bG = "ail_deny";

    /* JADX INFO: renamed from: bH */
    public static final String f15185bH = "bil_deny";

    /* JADX INFO: renamed from: bI */
    public static final String f15186bI = "app_info";

    /* JADX INFO: renamed from: bJ */
    public static final String f15187bJ = "accessibility_status";

    /* JADX INFO: renamed from: bK */
    public static final String f15188bK = "volume_status";

    /* JADX INFO: renamed from: bL */
    public static final String f15189bL = "build_info";

    /* JADX INFO: renamed from: bM */
    public static final String f15190bM = "properties_info";

    /* JADX INFO: renamed from: bN */
    public static final String f15191bN = "sys_ua";

    /* JADX INFO: renamed from: bO */
    public static final String f15192bO = "sp_nw";

    /* JADX INFO: renamed from: bP */
    public static final String f15193bP = "anr_sw";

    /* JADX INFO: renamed from: bQ */
    public static final String f15194bQ = "new_upid";

    /* JADX INFO: renamed from: bR */
    public static final String f15195bR = "open_ns";

    /* JADX INFO: renamed from: bS */
    public static final String f15196bS = "mb_track_id";

    /* JADX INFO: renamed from: bT */
    public static final String f15197bT = "req_rsn";

    /* JADX INFO: renamed from: bU */
    public static final String f15198bU = "host";

    /* JADX INFO: renamed from: bV */
    public static final String f15199bV = "anr_num";

    /* JADX INFO: renamed from: bW */
    public static final String f15200bW = "dyn_score";

    /* JADX INFO: renamed from: bX */
    public static final String f15201bX = "static_score";

    /* JADX INFO: renamed from: bY */
    public static final String f15202bY = "mmed_m_a_c";

    /* JADX INFO: renamed from: bZ */
    public static final String f15203bZ = "pg_ctm";

    /* JADX INFO: renamed from: ba */
    public static final String f15204ba = "bld_incremental";

    /* JADX INFO: renamed from: bb */
    public static final String f15205bb = "bld_serial";

    /* JADX INFO: renamed from: bc */
    public static final String f15206bc = "bld_display";

    /* JADX INFO: renamed from: bd */
    public static final String f15207bd = "bld_version_codes";

    /* JADX INFO: renamed from: be */
    public static final String f15208be = "bld_board";

    /* JADX INFO: renamed from: bf */
    public static final String f15209bf = "ps";

    /* JADX INFO: renamed from: bg */
    public static final String f15210bg = "pm";

    /* JADX INFO: renamed from: bh */
    public static final String f15211bh = "is_s";

    /* JADX INFO: renamed from: bi */
    public static final String f15212bi = "m_data";

    /* JADX INFO: renamed from: bj */
    public static final String f15213bj = "sdk_ext";

    /* JADX INFO: renamed from: bk */
    public static final String f15214bk = "pil_s_fu";

    /* JADX INFO: renamed from: bl */
    public static final String f15215bl = "al_it_apil_t";

    /* JADX INFO: renamed from: bm */
    public static final String f15216bm = "demand_ids";

    /* JADX INFO: renamed from: bn */
    public static final String f15217bn = "pl_id";

    /* JADX INFO: renamed from: bo */
    public static final String f15218bo = "session_id";

    /* JADX INFO: renamed from: bp */
    public static final String f15219bp = "debug_key";

    /* JADX INFO: renamed from: bq */
    public static final String f15220bq = "wf";

    /* JADX INFO: renamed from: br */
    public static final String f15221br = "sdk_time";

    /* JADX INFO: renamed from: bs */
    public static final String f15222bs = "sdk_start_time";

    /* JADX INFO: renamed from: bt */
    public static final String f15223bt = "cpu_d";

    /* JADX INFO: renamed from: bu */
    public static final String f15224bu = "mem_d";

    /* JADX INFO: renamed from: bv */
    public static final String f15225bv = "stack_d";

    /* JADX INFO: renamed from: bw */
    public static final String f15226bw = "stack_s";

    /* JADX INFO: renamed from: bx */
    public static final String f15227bx = "cpu_info_s";

    /* JADX INFO: renamed from: by */
    public static final String f15228by = "cpu_core_c";

    /* JADX INFO: renamed from: bz */
    public static final String f15229bz = "mem_t_s";

    /* JADX INFO: renamed from: c */
    public static final String f15230c = "os_vc";

    /* JADX INFO: renamed from: d */
    public static final String f15231d = "package_name";

    /* JADX INFO: renamed from: e */
    public static final String f15232e = "app_vn";

    /* JADX INFO: renamed from: f */
    public static final String f15233f = "app_vc";

    /* JADX INFO: renamed from: g */
    public static final String f15234g = "brand";

    /* JADX INFO: renamed from: h */
    public static final String f15235h = "model";

    /* JADX INFO: renamed from: i */
    public static final String f15236i = "screen";

    /* JADX INFO: renamed from: j */
    public static final String f15237j = "network_type";

    /* JADX INFO: renamed from: k */
    public static final String f15238k = "mnc";

    /* JADX INFO: renamed from: l */
    public static final String f15239l = "mcc";

    /* JADX INFO: renamed from: m */
    public static final String f15240m = "language";

    /* JADX INFO: renamed from: n */
    public static final String f15241n = "timezone";

    /* JADX INFO: renamed from: o */
    public static final String f15242o = "sdk_ver";

    /* JADX INFO: renamed from: p */
    public static final String f15243p = "gp_ver";

    /* JADX INFO: renamed from: q */
    public static final String f15244q = "nw_ver";

    /* JADX INFO: renamed from: r */
    public static final String f15245r = "ua";

    /* JADX INFO: renamed from: s */
    public static final String f15246s = "orient";

    /* JADX INFO: renamed from: t */
    public static final String f15247t = "system";

    /* JADX INFO: renamed from: u */
    public static final String f15248u = "oaid";

    /* JADX INFO: renamed from: v */
    public static final String f15249v = "android_id";

    /* JADX INFO: renamed from: w */
    public static final String f15250w = "gaid";

    /* JADX INFO: renamed from: x */
    public static final String f15251x = "channel";

    /* JADX INFO: renamed from: y */
    public static final String f15252y = "sub_channel";

    /* JADX INFO: renamed from: z */
    public static final String f15253z = "upid";

    /* JADX INFO: renamed from: a */
    public static JSONObject m11770a(int i) {
        return m11771a(i, (List<String>) null);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m11771a(int i, List<String> list) {
        String str;
        JSONArray[] jSONArrayArrM8049b;
        Map<String, String> mapM8050c;
        JSONObject jSONObjectM15221aO;
        C5198l.m14557o(C4569s.m8182b().m8317g());
        JSONObject jSONObject = new JSONObject();
        Context contextM8317g = C4569s.m8182b().m8317g();
        try {
            jSONObject.put("cpu", C5198l.m14562r());
            jSONObject.put("platform", 1);
            jSONObject.put("os_vn", C5198l.m14530e());
            jSONObject.put("os_vc", C5198l.m14526d());
            jSONObject.put("package_name", C5198l.m14546j(contextM8317g));
            jSONObject.put("app_vn", C5198l.m14539h(contextM8317g));
            jSONObject.put("app_vc", C5198l.m14537g(contextM8317g));
            jSONObject.put("brand", C5198l.m14519b());
            jSONObject.put("model", C5198l.m14514a());
            jSONObject.put("screen", C5198l.m14543i(contextM8317g));
            jSONObject.put("network_type", C5198l.m14551l(contextM8317g));
            jSONObject.put("mnc", C5198l.m14524c(contextM8317g));
            jSONObject.put("mcc", C5198l.m14520b(contextM8317g));
            jSONObject.put("language", C5198l.m14531e(contextM8317g));
            jSONObject.put("timezone", C5198l.m14523c());
            jSONObject.put("sdk_ver", C5201o.m14605a());
            jSONObject.put("gp_ver", C5198l.m14536g());
            jSONObject.put("ua", C5198l.m14542i());
            jSONObject.put("orient", C5198l.m14533f(contextM8317g));
            jSONObject.put("system", 1);
            if (!TextUtils.isEmpty(C4569s.m8182b().m8330n())) {
                jSONObject.put("channel", C4569s.m8182b().m8330n());
            }
            if (!TextUtils.isEmpty(C4569s.m8182b().m8332o())) {
                jSONObject.put("sub_channel", C4569s.m8182b().m8332o());
            }
            String strM15177D = "";
            jSONObject.put("upid", C4571u.m8354a(contextM8317g).m8362b() ? C4569s.m8182b().m8227D() : "");
            jSONObject.put("ps_id", C4569s.m8182b().m8338r());
            C5263b c5263bM15374b = C5265d.m15352a(contextM8317g).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                if (!TextUtils.isEmpty(c5263bM15374b.m15177D())) {
                    strM15177D = c5263bM15374b.m15177D();
                }
                jSONObject.put(f15107J, strM15177D);
            }
            jSONObject.put(f15108K, C4569s.m8182b().m8319h());
            jSONObject.put(f15109L, C4569s.m8182b().m8321i());
            StringBuilder sb = new StringBuilder();
            sb.append(C4569s.m8182b().m8311e());
            sb.append(C4571u.m8354a(contextM8317g).m8357a());
            jSONObject.put(f15106I, sb.toString());
            if (C4569s.m8182b().m8322j() == 1) {
                jSONObject.put(f15111N, 1);
            }
            jSONObject.put(f15192bO, 1);
            if (C4569s.m8182b().m8235M()) {
                if (C4569s.m8182b().m8236N()) {
                    str = "1";
                } else {
                    str = "3";
                }
            } else if (C4569s.m8182b().m8236N()) {
                str = "2";
            } else {
                str = "4";
            }
            jSONObject.put(f15155ae, str);
            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
            if (c4568rM8298c != null) {
                c4568rM8298c.fillRequestDeviceData(jSONObject, i);
            }
            String strM14550l = C5198l.m14550l();
            if (!TextUtils.isEmpty(strM14550l)) {
                jSONObject.put(f15156af, Integer.parseInt(strM14550l));
            }
            if ((i & 4) == 4) {
                try {
                    C5263b c5263bM15374b2 = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                    if (c5263bM15374b2 != null && (jSONObjectM15221aO = c5263bM15374b2.m15221aO()) != null) {
                        jSONObject.put("a_c", jSONObjectM15221aO);
                    }
                } catch (Exception unused) {
                }
            }
            if ((i & 16) == 16 && (mapM8050c = C4545b.m8025a().m8050c()) != null && !mapM8050c.isEmpty()) {
                for (Map.Entry<String, String> entry : mapM8050c.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        jSONObject.put(key, value);
                    }
                }
            }
            if ((i & 64) == 64) {
                jSONObject.put("isroot", C5198l.m14564s());
                jSONObject.put("isagent", C5198l.m14563r(contextM8317g));
                jSONObject.put(f15137aM, C5198l.m14567t(contextM8317g));
                jSONObject.put(f15138aN, C5198l.m14569u(contextM8317g));
                jSONObject.put(f15139aO, C5198l.m14565s(contextM8317g));
                jSONObject.put(f15140aP, C5198l.m14571v(contextM8317g));
                jSONObject.put("battery", C5198l.m14573w(contextM8317g));
                jSONObject.put(f15142aR, C5198l.m14566t());
            }
            if ((i & 128) == 128 && (jSONArrayArrM8049b = C4545b.m8025a().m8049b()) != null && jSONArrayArrM8049b.length == 2) {
                JSONArray jSONArray = jSONArrayArrM8049b[0];
                if (jSONArray != null && jSONArray.length() > 0) {
                    jSONObject.put(f15163am, jSONArray);
                }
                JSONArray jSONArray2 = jSONArrayArrM8049b[1];
                if (jSONArray2 != null && jSONArray2.length() > 0) {
                    jSONObject.put(f15215bl, jSONArray2);
                }
            }
            jSONObject.put(f15209bf, C5200n.m14599b(C5198l.m14521b(contextM8317g, f15209bf)));
            jSONObject.put(f15210bg, C5200n.m14599b(C5198l.m14525c(contextM8317g, f15210bg)));
            if (c5263bM15374b != null && list != null && list.contains("http_type") && c5263bM15374b.m15207aA() == 2) {
                jSONObject.put("http_type", 1);
            }
            if (ATSDK.isCnSDK()) {
                jSONObject.put("app_id", C4569s.m8182b().m8334p());
                C4491b.m7534a().m7542a(C4569s.m8182b().m8317g(), jSONObject);
            }
            try {
                Map<String, Object> staticPerformanceDataMap = MediationUtilsManager.getInstance(contextM8317g).getStaticPerformanceDataMap();
                if (staticPerformanceDataMap != null) {
                    for (Map.Entry<String, Object> entry2 : staticPerformanceDataMap.entrySet()) {
                        jSONObject.put(entry2.getKey(), entry2.getValue());
                    }
                }
            } catch (Throwable unused2) {
            }
            m11779b(jSONObject);
            JSONObject jSONObjectM8287aj = C4569s.m8182b().m8287aj();
            if (jSONObjectM8287aj != null) {
                jSONObject.put("mmed_m_a_c", jSONObjectM8287aj);
            }
            String strM8347w = C4569s.m8182b().m8347w();
            if (!TextUtils.isEmpty(strM8347w)) {
                jSONObject.put(f15203bZ, strM8347w);
            }
        } catch (Exception unused3) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m11776b(int i) {
        return m11777b(i, (List<String>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.anythink.core.common.d.r] */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.anythink.core.bridge.a.b] */
    /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m11777b(int i, List<String> list) {
        String strM15182I;
        JSONObject jSONObject;
        Context contextM8317g = C4569s.m8182b().m8317g();
        ?? jSONObject2 = new JSONObject();
        C5263b c5263bM15374b = C5265d.m15352a(contextM8317g).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            try {
                strM15182I = c5263bM15374b.m15182I();
            } catch (Throwable unused) {
            }
        } else {
            strM15182I = "";
        }
        if (!TextUtils.isEmpty(strM15182I)) {
            try {
                jSONObject = new JSONObject(strM15182I);
            } catch (Exception unused2) {
            }
            if (!jSONObject.isNull("a")) {
                boolean z = jSONObject.optInt("a") == 1;
                jSONObject2.put("android_id", z ? C5198l.m14527d(contextM8317g) : "");
                jSONObject2.put("gaid", C5198l.m14534f());
                ?? M8298c = C4569s.m8182b().m8298c();
                if (M8298c != 0) {
                    M8298c.fillRequestData(jSONObject2, c5263bM15374b, i);
                }
                if (ATSDK.isCnSDK()) {
                    jSONObject2.put("is_cn_sdk", "1");
                } else {
                    jSONObject2.put("is_cn_sdk", "0");
                }
                String strM14549k = C5198l.m14549k(contextM8317g);
                Location locationM8342t = C4569s.m8182b().m8342t();
                if (locationM8342t != null) {
                    jSONObject2.put("lat", locationM8342t.getLatitude());
                    jSONObject2.put(f15101D, locationM8342t.getLongitude());
                }
                String strM8345u = C4569s.m8182b().m8345u();
                if (!TextUtils.isEmpty(strM8345u)) {
                    jSONObject2.put(f15102E, Integer.parseInt(strM8345u));
                }
                jSONObject2.put("it_src", TextUtils.isEmpty(strM14549k) ? "" : strM14549k);
                jSONObject2.put(f15154ad, C4559i.f.f11406a);
                int i2 = f15161ak;
                if (i2 == -1) {
                    boolean zM14631c = C5201o.m14631c(contextM8317g);
                    boolean zM14625b = C5201o.m14625b(contextM8317g);
                    ?? r6 = zM14625b ? 2 : zM14631c;
                    if (zM14631c && zM14625b) {
                        r6 = 3;
                    }
                    if (r6 > 0) {
                        jSONObject2.put(f15104G, r6);
                    }
                    f15161ak = r6;
                } else if (i2 > 0) {
                    jSONObject2.put(f15104G, i2);
                }
                int i3 = f15162al;
                if (i3 == -1) {
                    boolean zM14629c = C5201o.m14629c();
                    if (zM14629c) {
                        jSONObject2.put(f15103F, 1);
                    }
                    f15162al = zM14629c ? 1 : 0;
                } else if (i3 == 1) {
                    jSONObject2.put(f15103F, i3);
                }
                ATUserDeviceInfo aTUserDeviceInfoM8241S = C4569s.m8182b().m8241S();
                if (aTUserDeviceInfoM8241S != null) {
                    String devGaid = aTUserDeviceInfoM8241S.getDevGaid();
                    String devImei = aTUserDeviceInfoM8241S.getDevImei();
                    String devOaid = aTUserDeviceInfoM8241S.getDevOaid();
                    JSONObject jSONObject3 = new JSONObject();
                    if (!TextUtils.isEmpty(devGaid)) {
                        jSONObject3.put("set_gaid", devGaid);
                    }
                    if (!TextUtils.isEmpty(devImei)) {
                        jSONObject3.put("set_imei", devImei);
                    }
                    if (!TextUtils.isEmpty(devOaid)) {
                        jSONObject3.put("set_oaid", devOaid);
                    }
                    jSONObject2.put(f15105H, jSONObject3);
                    String devUID2Token = aTUserDeviceInfoM8241S.getDevUID2Token();
                    if (!TextUtils.isEmpty(devUID2Token)) {
                        jSONObject2.put(f15178bA, devUID2Token);
                    }
                }
                Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
                try {
                    Object obj = mapM8329m.get(ATCustomRuleKeys.USER_NUMBER);
                    if (obj != null) {
                        jSONObject2.put(f15158ah, Long.parseLong(obj.toString()));
                    }
                } catch (Throwable unused3) {
                }
                try {
                    Object obj2 = mapM8329m.get(ATCustomRuleKeys.USER_DEVICE_ID);
                    if (obj2 != null) {
                        jSONObject2.put(f15159ai, obj2.toString());
                    }
                } catch (Throwable unused4) {
                }
                String strM14558p = C5198l.m14558p();
                if (!TextUtils.isEmpty(strM14558p)) {
                    jSONObject2.put("amazon_id", strM14558p);
                }
                int iM14560q = C5198l.m14560q();
                if (iM14560q > 0) {
                    jSONObject2.put(f15172av, iM14560q);
                }
                if ((i & 32) == 32) {
                    if (C5065e.m13304a().m13314f() > 0) {
                        jSONObject2.put("t_mem", C5065e.m13304a().m13314f());
                    }
                    if (C5065e.m13304a().m13315g() > 0) {
                        jSONObject2.put("c_num", C5065e.m13304a().m13315g());
                    }
                    if (C5065e.m13304a().m13316h() > 0) {
                        jSONObject2.put("t_store", C5065e.m13304a().m13316h());
                    }
                }
                if ((i & 64) == 64) {
                    String strM14568u = C5198l.m14568u();
                    if (!TextUtils.isEmpty(strM14568u)) {
                        jSONObject2.put("bld_type", strM14568u);
                    }
                    String strM14570v = C5198l.m14570v();
                    if (!TextUtils.isEmpty(strM14570v)) {
                        jSONObject2.put("bld_tags", strM14570v);
                    }
                    String strM14572w = C5198l.m14572w();
                    if (!TextUtils.isEmpty(strM14572w)) {
                        jSONObject2.put("bld_user", strM14572w);
                    }
                    String strM14575x = C5198l.m14575x();
                    if (!TextUtils.isEmpty(strM14575x)) {
                        jSONObject2.put("bld_radio", strM14575x);
                    }
                    String strM14577y = C5198l.m14577y();
                    if (!TextUtils.isEmpty(strM14577y)) {
                        jSONObject2.put("bld_bootloader", strM14577y);
                    }
                    String strM14579z = C5198l.m14579z();
                    if (!TextUtils.isEmpty(strM14579z)) {
                        jSONObject2.put("bld_hardware", strM14579z);
                    }
                    String strM14483A = C5198l.m14483A();
                    if (!TextUtils.isEmpty(strM14483A)) {
                        jSONObject2.put("bld_host", strM14483A);
                    }
                    String strM14485B = C5198l.m14485B();
                    if (!TextUtils.isEmpty(strM14485B)) {
                        jSONObject2.put("bld_codename", strM14485B);
                    }
                    String strM14486C = C5198l.m14486C();
                    if (!TextUtils.isEmpty(strM14486C)) {
                        jSONObject2.put("bld_incremental", strM14486C);
                    }
                    String strM14488D = C5198l.m14488D();
                    if (!TextUtils.isEmpty(strM14488D)) {
                        jSONObject2.put("bld_serial", strM14488D);
                    }
                    String strM14491E = C5198l.m14491E();
                    if (!TextUtils.isEmpty(strM14491E)) {
                        jSONObject2.put("bld_display", strM14491E);
                    }
                    String strM14493F = C5198l.m14493F();
                    if (!TextUtils.isEmpty(strM14493F)) {
                        jSONObject2.put("bld_version_codes", strM14493F);
                    }
                    String strM14495G = C5198l.m14495G();
                    if (!TextUtils.isEmpty(strM14495G)) {
                        jSONObject2.put("bld_board", strM14495G);
                    }
                }
                if (list != null && list.contains(C4559i.ab.f11308a)) {
                    jSONObject2.put("s_c", C5198l.m14576y(contextM8317g));
                    jSONObject2.put("u_a", C5198l.m14578z(contextM8317g));
                    jSONObject2.put(f15126aB, C5198l.m14482A(contextM8317g));
                    jSONObject2.put("d_s", C5198l.m14484B(contextM8317g));
                    try {
                        jSONObject2.put(f15128aD, Integer.parseInt(C5198l.m14567t(contextM8317g)));
                        jSONObject2.put(f15129aE, Integer.parseInt(C5198l.m14569u(contextM8317g)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                jSONObject2.put("ip_v4", C5198l.m14498I());
                jSONObject2.put("ip_v6", C5198l.m14501J());
                C4542f.m7982a();
                jSONObject2.put("anr_sw", C4542f.m7987c());
                if (ATSDK.isCnSDK()) {
                    jSONObject2.put("app_id", C4569s.m8182b().m8334p());
                    C4491b.m7534a().m7543b(C4569s.m8182b().m8317g(), jSONObject2);
                }
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: b */
    private static void m11778b(Context context, JSONObject jSONObject) {
        int i = f15161ak;
        if (i == -1) {
            boolean zM14631c = C5201o.m14631c(context);
            boolean zM14625b = C5201o.m14625b(context);
            ?? r3 = zM14625b ? 2 : zM14631c;
            if (zM14631c && zM14625b) {
                r3 = 3;
            }
            if (r3 > 0) {
                jSONObject.put(f15104G, r3);
            }
            f15161ak = r3;
        } else if (i > 0) {
            jSONObject.put(f15104G, i);
        }
        int i2 = f15162al;
        if (i2 != -1) {
            if (i2 == 1) {
                jSONObject.put(f15103F, i2);
            }
        } else {
            boolean zM14629c = C5201o.m14629c();
            if (zM14629c) {
                jSONObject.put(f15103F, 1);
            }
            f15162al = zM14629c ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m11780c(JSONObject jSONObject) {
        ATUserDeviceInfo aTUserDeviceInfoM8241S = C4569s.m8182b().m8241S();
        if (aTUserDeviceInfoM8241S != null) {
            String devGaid = aTUserDeviceInfoM8241S.getDevGaid();
            String devImei = aTUserDeviceInfoM8241S.getDevImei();
            String devOaid = aTUserDeviceInfoM8241S.getDevOaid();
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(devGaid)) {
                jSONObject2.put("set_gaid", devGaid);
            }
            if (!TextUtils.isEmpty(devImei)) {
                jSONObject2.put("set_imei", devImei);
            }
            if (!TextUtils.isEmpty(devOaid)) {
                jSONObject2.put("set_oaid", devOaid);
            }
            jSONObject.put(f15105H, jSONObject2);
            String devUID2Token = aTUserDeviceInfoM8241S.getDevUID2Token();
            if (TextUtils.isEmpty(devUID2Token)) {
                return;
            }
            jSONObject.put(f15178bA, devUID2Token);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m11775a(JSONObject jSONObject) {
        try {
            C4656ca c4656caM8242T = C4569s.m8182b().m8242T();
            JSONObject jSONObject2 = new JSONObject();
            int i = 1;
            if (c4656caM8242T.m9874b() != 1) {
                i = 0;
            }
            jSONObject2.put("has_sdk", i);
            jSONObject2.put("sdk_ver", String.valueOf(c4656caM8242T.m9876c()));
            jSONObject2.put("sdk_api_ver", String.valueOf(c4656caM8242T.m9878d()));
            jSONObject2.put("open_app_id", C5198l.m14554n());
            jSONObject.put(f15164an, jSONObject2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m11769a() {
        return m11773a(C4569s.m8182b().m8329m());
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m11772a(String str) {
        return m11773a(C4569s.m8182b().m8305d(str));
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m11773a(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        try {
                            jSONObject.put(str, obj.toString());
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m11774a(Context context, JSONObject jSONObject) {
        jSONObject.put("app_id", C4569s.m8182b().m8334p());
        boolean z = true;
        jSONObject.put("platform", 1);
        jSONObject.put("sdk_ver", C5201o.m14605a());
        jSONObject.put("upid", C4571u.m8354a(context).m8362b() ? C4569s.m8182b().m8227D() : "");
        C5263b c5263bM15374b = C5265d.m15352a(context).m15374b(C4569s.m8182b().m8334p());
        String strM15182I = c5263bM15374b != null ? c5263bM15374b.m15182I() : "";
        if (!TextUtils.isEmpty(strM15182I)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strM15182I);
                if (!jSONObject2.isNull("a")) {
                    if (jSONObject2.optInt("a") != 1) {
                        z = false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        jSONObject.put("android_id", z ? C5198l.m14527d(context) : "");
        jSONObject.put("gaid", C5198l.m14534f());
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c != null) {
            c4568rM8298c.fillRequestData(jSONObject, c5263bM15374b, -1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m11779b(JSONObject jSONObject) {
        C4542f.m7982a();
        jSONObject.put(f15199bV, C4542f.m7992g());
        C4542f.m7982a();
        jSONObject.put(f15200bW, C4542f.m7993h());
        C4542f.m7982a();
        jSONObject.put(f15201bX, C4542f.m7994i());
    }
}
