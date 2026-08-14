package com.byazt.p791yk;

import android.text.TextUtils;
import com.amap.api.services.district.DistrictSearchQuery;
import com.byazt.hpr.C8149vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p515mb.C8894a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9239ot;
import com.byazt.p576oz.C9424dt;
import com.byazt.p616qu.InterfaceC9668a;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p709ux.C10287a;
import com.byazt.xjb.C10735vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.ubixnow.ooooo.o0O0o;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 16})
public class C10922vf implements InterfaceC9668a {

    /* JADX INFO: renamed from: t */
    public static final String f49563t = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: a */
    public final JSONObject f49564a;

    /* JADX INFO: renamed from: vf */
    public final String f49565vf;

    public C10922vf(String str, JSONObject jSONObject) {
        this.f49565vf = str;
        this.f49564a = jSONObject;
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: vf */
    public JSONObject mo39608vf(String str) {
        return this.f49564a;
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: vf */
    public long mo39607vf() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.f49564a;
        if (jSONObject != null) {
            if (jSONObject.has("params")) {
                jSONObjectOptJSONObject = this.f49564a.optJSONObject("params");
            } else {
                jSONObjectOptJSONObject = this.f49564a;
            }
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optLong("timestamp");
            }
        }
        return 0L;
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: a */
    public long mo39603a() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.f49564a;
        if (jSONObject != null) {
            if (jSONObject.has("params")) {
                jSONObjectOptJSONObject = this.f49564a.optJSONObject("params");
            } else {
                jSONObjectOptJSONObject = this.f49564a;
            }
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("event_extra");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        return new JSONObject(strOptString).optLong("eventIndex");
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m53283vf(C10916dt c10916dt, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("device_info", C9239ot.m43565vf());
            if (c10916dt != null) {
                jSONObject2.putOpt("type", c10916dt.f49544vf);
                jSONObject2.putOpt("link_id", c10916dt.f49524a);
                jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, c10916dt.f49542t);
                jSONObject2.putOpt("ad_sdk_version", c10916dt.f49528dt);
                jSONObject2.putOpt("rit_cpm", c10916dt.f49538mj);
                if (!TextUtils.isEmpty(c10916dt.f49546y)) {
                    jSONObject2.putOpt("discount", c10916dt.f49546y);
                }
                jSONObject2.putOpt("mediation_rit", c10916dt.f49545w);
                jSONObject2.putOpt("adtype", Integer.valueOf(c10916dt.f49534jq));
                jSONObject2.putOpt(MUSAppMonitor.ERROR_MSG, c10916dt.f49536l);
                jSONObject2.putOpt("error_code", Integer.valueOf(c10916dt.f49537lg));
                jSONObject2.putOpt("creative_id", c10916dt.f49535ju);
                jSONObject2.putOpt("exchange_rate", c10916dt.f49526cp);
                jSONObject2.putOpt("msdk_session_id", f49563t);
                jSONObject2.putOpt("is_trusteeship_monetize", Integer.valueOf(C8155a.m36855a().m41456a()));
                String strM36817a = C8149vf.m36815vf().m36817a(C8155a.m36855a().m41466cz());
                if (strM36817a != null) {
                    jSONObject2.putOpt("app_abtest", strM36817a);
                }
                m53284vf(jSONObject2, c10916dt);
                m53282t(jSONObject2, c10916dt);
                m53280a(c10916dt, jSONObject);
                if (!"total_load_fail".equalsIgnoreCase(c10916dt.f49544vf) && !"adapter_request_fail".equalsIgnoreCase(c10916dt.f49544vf)) {
                    jSONObject2.putOpt("req_id", TextUtils.isEmpty(c10916dt.f49533i) ? c10916dt.f49524a + "_" + c10916dt.f49545w : c10916dt.f49533i);
                }
                jSONObject2.putOpt(DistrictSearchQuery.KEYWORDS_COUNTRY, C8155a.m36855a().m41491l());
                C9716vf c9716vfM41519vf = C8155a.m36855a().m41519vf(MediationConstant.ADN_PANGLE);
                if (c9716vfM41519vf != null) {
                    jSONObject2.putOpt("app_id", c9716vfM41519vf.m46777a());
                } else {
                    jSONObject2.putOpt("app_id", C8157vf.m36867l().m36892ju());
                }
                long j = c10916dt.f49530fo;
                if (j != 0) {
                    jSONObject2.putOpt("waterfall_id", Long.valueOf(j));
                }
                if (!TextUtils.isEmpty(c10916dt.f49547z)) {
                    jSONObject2.putOpt("version", c10916dt.f49547z);
                }
                Map<String, Object> map = c10916dt.f49540p;
                if (map != null && map.size() > 0) {
                    for (String str : c10916dt.f49540p.keySet()) {
                        Object obj = c10916dt.f49540p.get(str);
                        if (!TextUtils.isEmpty(str) && obj != null) {
                            jSONObject2.putOpt(str, obj);
                        }
                    }
                }
            }
            if (jSONObject != null) {
                String strM36817a2 = C8149vf.m36815vf().m36817a(C8155a.m36855a().m41486jq());
                if (strM36817a2 != null) {
                    jSONObject.putOpt("simple_app_abtest", strM36817a2);
                }
                jSONObject.putOpt("has_server_cache_config", Boolean.valueOf(C8155a.m36855a().m41515tn()));
            }
            jSONObject2.putOpt("event_extra", jSONObject != null ? jSONObject.toString() : null);
            jSONObject2.putOpt("app_version", C9238n.m43553t());
            jSONObject2.putOpt(Constants.KEY_CONN_TYPE, Integer.valueOf(C9223cp.m43484a()));
            m53281a(jSONObject2, c10916dt);
            jSONObject2.putOpt("mediation_sdk_version", C10287a.m50322a());
            jSONObject2.putOpt(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            try {
                jSONObject2.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt())));
            } catch (NumberFormatException unused) {
                jSONObject2.put("device_score", -1);
            }
        } catch (Throwable th) {
            try {
                m53285vf(jSONObject2, th, c10916dt);
            } catch (Throwable unused2) {
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: vf */
    private static void m53284vf(JSONObject jSONObject, C10916dt c10916dt) throws JSONException {
        if (jSONObject == null || c10916dt == null) {
            return;
        }
        int i = c10916dt.f49525c;
        if (i != -1) {
            jSONObject.putOpt("result", Integer.valueOf(i));
        }
        int i2 = c10916dt.f49539ot;
        if (i2 != -1) {
            jSONObject.putOpt(o0O0o.o000o000, Integer.valueOf(i2));
        }
        String str = c10916dt.f49527cz;
        if (str != null) {
            jSONObject.putOpt("show_sort", str);
        }
        String str2 = c10916dt.f49541qa;
        if (str2 != null) {
            jSONObject.putOpt("load_sort", str2);
        }
        String str3 = c10916dt.f49532h;
        if (str3 != null) {
            jSONObject.putOpt("req_bidding_type", str3);
        }
        jSONObject.putOpt(MediationConstant.KEY_GM_PRIME_RIT, c10916dt.f49531g);
    }

    /* JADX INFO: renamed from: a */
    private static void m53281a(JSONObject jSONObject, C10916dt c10916dt) throws JSONException {
        if (jSONObject == null || c10916dt == null) {
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (TextUtils.equals(c10916dt.f49544vf, "sdk_init")) {
            jSONObject.putOpt("timestamp", Long.valueOf(C10161fo.m49518a()));
            return;
        }
        if (TextUtils.equals(c10916dt.f49544vf, "start_up")) {
            jSONObject.putOpt("timestamp", Long.valueOf(C10161fo.m49531t()));
        } else if (c10916dt.m53252vf() != -1) {
            jSONObject.putOpt("timestamp", Long.valueOf(c10916dt.m53252vf()));
        } else {
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m53280a(C10916dt c10916dt, JSONObject jSONObject) {
        if (c10916dt != null) {
            if ("media_request".equals(c10916dt.f49544vf) || "media_fill".equals(c10916dt.f49544vf) || "media_fill_fail".equals(c10916dt.f49544vf) || "get_bidding_adm_to_adn".equals(c10916dt.f49544vf) || "bidding_adm_load".equals(c10916dt.f49544vf) || "bidding_adm_load_fail".equals(c10916dt.f49544vf) || "bidding_win_event".equals(c10916dt.f49544vf) || "media_show_is_ready".equals(c10916dt.f49544vf) || "media_will_show".equals(c10916dt.f49544vf) || "media_show".equals(c10916dt.f49544vf) || "media_show_fail".equals(c10916dt.f49544vf) || "media_show_listen".equals(c10916dt.f49544vf) || "media_show_fail_listen".equals(c10916dt.f49544vf) || "media_click_listen".equals(c10916dt.f49544vf) || "sdk_init".equals(c10916dt.f49544vf) || "sdk_init_end".equals(c10916dt.f49544vf) || "get_config_start".equals(c10916dt.f49544vf) || "get_config_final".equals(c10916dt.f49544vf) || "mediation_request".equals(c10916dt.f49544vf) || "mediation_fill".equals(c10916dt.f49544vf) || "mediation_request_end".equals(c10916dt.f49544vf) || "total_load_fail".equals(c10916dt.f49544vf)) {
                c10916dt.m53256vf("grouping_params", C8894a.m41374vf(C8157vf.m36867l().m36899ot()));
                JSONObject jSONObjectM41360a = C8894a.m41360a(C8157vf.m36867l().m36899ot());
                if (jSONObjectM41360a != null) {
                    c10916dt.m53256vf("user_defined_grouping_params", jSONObjectM41360a.toString());
                } else {
                    c10916dt.m53256vf("user_defined_grouping_params", null);
                }
                C9424dt.m44998vf(c10916dt.f49531g, c10916dt.f49544vf, c10916dt.f49534jq, jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m53282t(JSONObject jSONObject, C10916dt c10916dt) throws JSONException {
        if (jSONObject == null || c10916dt == null) {
            return;
        }
        if ("media_fill_fail".equals(c10916dt.f49544vf) || "media_fill".equals(c10916dt.f49544vf) || "bidding_adm_load".equals(c10916dt.f49544vf) || "bidding_adm_load_fail".equals(c10916dt.f49544vf) || "mediation_fill".equals(c10916dt.f49544vf) || "mediation_request_end".equals(c10916dt.f49544vf) || "mediation_video_cached".equals(c10916dt.f49544vf) || "get_config_final".equals(c10916dt.f49544vf) || "sdk_init_end".equals(c10916dt.f49544vf) || "sdk_backstage".equals(c10916dt.f49544vf) || "mediation_request".equals(c10916dt.f49544vf) || "rit_map_query".equals(c10916dt.f49544vf) || "return_bidding_result".equals(c10916dt.f49544vf)) {
            jSONObject.putOpt("duration", Long.valueOf(c10916dt.f49543tn));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53285vf(JSONObject jSONObject, Throwable th, C10916dt c10916dt) throws JSONException {
        if (jSONObject != null && th != null) {
            String strOptString = jSONObject.optString("event_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                jSONObject2.putOpt("err_msg_comm", th.toString());
                jSONObject.putOpt("event_extra", jSONObject2.toString());
            }
        }
        if (c10916dt == null || th == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.putOpt("comm_eventId", c10916dt.f49540p.get(UTDataCollectorNodeColumn.EVENT_ID));
        jSONObject3.putOpt("err_msg_comm", th.toString());
    }

    /* JADX INFO: renamed from: t */
    public String m53286t() {
        if (TextUtils.isEmpty(this.f49565vf) || this.f49564a == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("localId", this.f49565vf);
            jSONObject.putOpt("event", this.f49564a);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "AdEvent{localId='" + this.f49565vf + DinamicTokenizer.TokenSQ + ", event=" + this.f49564a + DinamicTokenizer.TokenRBR;
    }
}
