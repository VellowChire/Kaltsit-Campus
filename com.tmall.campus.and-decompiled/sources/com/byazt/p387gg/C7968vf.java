package com.byazt.p387gg;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p157m.C4913q;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7341a;
import com.byazt.p300cg.C7342t;
import com.byazt.p300cg.C7343vf;
import com.byazt.p330dp.C7544vf;
import com.byazt.p362fc.C7749a;
import com.byazt.p380fy.C7918t;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p478ke.C8601vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9244td;
import com.byazt.p559ob.C9273t;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10916dt;
import com.byazt.p791yk.C10921t;
import com.byazt.p791yk.C10922vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p791yk.C10924y;
import com.byazt.p822zs.C11182dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.gg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1765, 16})
public class C7968vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C7968vf f34345vf;

    /* JADX INFO: renamed from: vf */
    public static C7968vf m35522vf() {
        if (f34345vf == null) {
            synchronized (C7968vf.class) {
                try {
                    if (f34345vf == null) {
                        f34345vf = new C7968vf();
                    }
                } finally {
                }
            }
        }
        return f34345vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m35535vf(C10916dt c10916dt, C10105a c10105a, String str, boolean z, String str2, int i, Map<String, Object> map) {
        String strM30599vf;
        if (i <= 0) {
            strM30599vf = "";
            i = 0;
        } else {
            strM30599vf = C7303vf.m30599vf(i);
        }
        c10916dt.m53255vf("mediation_request").m53256vf("server_bidding_extra", str2).m53256vf("mediation_req_type", Integer.valueOf(i != 0 ? z ? 2 : 3 : !z ? 1 : 0)).m53256vf("ad_count", Integer.valueOf(c10105a != null ? c10105a.mo49184e() : 0)).m53238a(i).m53261z(strM30599vf);
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        if (c10105a != null && c10105a.mo49217t() == 5) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("parallel_num", C11182dt.m54866vf().m54882t());
                jSONObject.put("interval", C11182dt.m54866vf().m54880dt());
                jSONObject.put("primerit_list", (Object) C11182dt.m54866vf().m54878a());
                map2.put("preload_info", jSONObject);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        if (c10105a != null && c10105a.mo49221tn() == 3 && (C8601vf.m39800vf().m39813z() || C8601vf.m39800vf().m39806l())) {
            map2.put("init_splash_request_duration", Long.valueOf(C8601vf.m39800vf().m39804g()));
        }
        if (c10105a != null && c10105a.mo49211po() != null && !c10105a.mo49211po().isEmpty()) {
            map2.putAll(c10105a.mo49211po());
        }
        map2.put("csj_plugin_version", C7918t.m35088dt());
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, (AbstractC10288t) null, map2);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map2);
    }

    /* JADX INFO: renamed from: vf */
    public void m35540vf(C10916dt c10916dt, AbstractC10288t abstractC10288t, C10105a c10105a, C9709a c9709a, long j, String str, boolean z, int i, boolean z2, boolean z3) {
        c10916dt.m53255vf("mediation_fill").m53254vf(j).m53256vf("server_bidding_extra", str).m53256vf("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).m53256vf("ad_count", Integer.valueOf(i)).m53238a(0).m53261z("");
        HashMap map = new HashMap();
        if (c10105a != null && c10105a.mo49221tn() == 3) {
            if (C8601vf.m39800vf().m39813z()) {
                C8601vf.m39800vf().m39810vf(C10922vf.f49563t);
                map.put("init_splash_fill_duration", Long.valueOf(C8601vf.m39800vf().m39803fo()));
            } else if (C8601vf.m39800vf().m39806l()) {
                map.put("init_splash_fill_duration", Long.valueOf(C8601vf.m39800vf().m39803fo()));
            }
        }
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
        map.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        map.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        if (c10105a != null && c10105a.mo49211po() != null && !c10105a.mo49211po().isEmpty()) {
            map.putAll(c10105a.mo49211po());
        }
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35533vf(C10916dt c10916dt, C10105a c10105a, AbstractC10288t abstractC10288t, long j, int i, int i2, int i3, String str, int i4, int i5, C9709a c9709a, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectMo49189g;
        c10916dt.m53255vf("mediation_request_end").m53254vf(j).m53256vf("ad_count", Integer.valueOf(i4)).m53256vf("reason", Integer.valueOf(i5)).m53238a(i3);
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
        map.put("requested_adn_count", Integer.valueOf(i));
        map.put("requested_level_count", Integer.valueOf(i2));
        if (jSONObject != null) {
            map.put("auto_detail", jSONObject);
        }
        if (jSONObject2 != null) {
            map.put("req_time", jSONObject2);
        }
        if (c9709a != null) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("layer_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(c9709a.m46602i())));
                jSONObject3.putOpt("req_interval", Long.valueOf(c9709a.m46620mj()));
                jSONObject3.putOpt("total_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(c9709a.m46654w())));
                map.put("preload_req", jSONObject3);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        if (c10105a != null && (jSONObjectMo49189g = c10105a.mo49189g()) != null) {
            map.put("behavior", jSONObjectMo49189g);
        }
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35530vf(C10916dt c10916dt, @Nullable C10105a c10105a, C7303vf c7303vf, String str) {
        JSONObject jSONObjectMo49189g;
        c10916dt.m53255vf("total_load_fail").m53256vf("server_bidding_extra", str);
        int i = c7303vf.f30746vf;
        if (i == 10003) {
            c10916dt.m53238a(10010).m53261z("延长瀑布流总超时时长或者缩短层超时并添加兜底代码位");
            m35524vf(c10916dt);
        } else if (i == 810085) {
            c10916dt.m53238a(i).m53261z(c7303vf.f30742a);
            m35524vf(c10916dt);
        } else if (c7303vf instanceof C7342t) {
            C7342t c7342t = (C7342t) c7303vf;
            c10916dt.m53238a(i).m53261z(c7303vf.f30742a);
            c10916dt.m53256vf("block_pacing", c7342t.m31007vf());
            c10916dt.m53256vf("waterfall_show_rule_id", c7342t.m31006a());
        } else if (c7303vf instanceof C7341a) {
            C7341a c7341a = (C7341a) c7303vf;
            c10916dt.m53238a(i).m53261z(c7303vf.f30742a);
            c10916dt.m53256vf("block_show_count", c7341a.m31005vf());
            c10916dt.m53256vf("waterfall_show_rule_id", c7341a.m31004a());
        } else if (c7303vf instanceof C7343vf) {
            c10916dt.m53238a(i).m53261z(c7303vf.f30742a);
            m35524vf(c10916dt);
        } else {
            c10916dt.m53238a(10086).m53261z("Ad load fail all loadsorts! ");
            m35524vf(c10916dt);
        }
        HashMap map = new HashMap();
        if (c10105a != null && (jSONObjectMo49189g = c10105a.mo49189g()) != null) {
            map.put("behavior", jSONObjectMo49189g);
        }
        if (c10105a != null && c10105a.mo49211po() != null && !c10105a.mo49211po().isEmpty()) {
            map.putAll(c10105a.mo49211po());
        }
        c10916dt.m53256vf("ad_count", Integer.valueOf(c10105a != null ? c10105a.mo49184e() : 0));
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35528vf(C10916dt c10916dt, C9711fo c9711fo, C10105a c10105a, String str, boolean z, int i, int i2, int i3, int i4, C7303vf c7303vf, long j, boolean z2, boolean z3, String str2, long j2) {
        int iM46586dt;
        if ((c7303vf instanceof C7342t) || (c7303vf instanceof C7341a) || (c7303vf instanceof C7343vf)) {
            c10916dt.m53238a(c7303vf.f30746vf).m53261z(c7303vf.f30742a);
        }
        c10916dt.m53255vf("media_request").m53259w(str).m53254vf(j2).m53256vf("ad_count", Integer.valueOf(c10105a != null ? c10105a.mo49184e() : 0)).m53256vf("adn_count", Integer.valueOf(i2)).m53256vf("mediationrit_req_type", Integer.valueOf(i3)).m53256vf("mediationrit_req_type_src", Integer.valueOf(i4)).m53256vf("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).m53256vf("media_req_type", Integer.valueOf(i));
        HashMap map = new HashMap();
        map.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        map.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        if (c10105a != null && c10105a.m49207o() && !TextUtils.isEmpty(str2)) {
            map.put("origin_link_id", str2);
        }
        if (c10105a != null && c10105a.m49175ab() != null && c9711fo != null && MediationConstant.ADN_PANGLE.equals(c9711fo.m46702lg()) && c9711fo.m46699ju() == 5 && (iM46586dt = c10105a.m49175ab().m46586dt()) == 1) {
            map.put("support_render_control", Integer.valueOf(iM46586dt));
        }
        if (j != -1) {
            map.put(C4556f.f11233a, Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35537vf(C10916dt c10916dt, AbstractC10288t abstractC10288t, int i, String str, long j, C10105a c10105a, int i2, int i3, int i4, String str2, long j2, long j3) {
        c10916dt.m53255vf("media_fill").m53254vf(j).m53238a(i).m53261z(str).m53256vf("adn_count", Integer.valueOf(i2)).m53256vf("adn_preload", Integer.valueOf((abstractC10288t == null || !abstractC10288t.isAdnPreload()) ? 0 : 1)).m53256vf("ad_count", Integer.valueOf(i3));
        c10916dt.m53256vf("fill_type", Integer.valueOf(i4));
        if (str2 != null) {
            c10916dt.m53256vf("sub_adn_name", str2);
        }
        HashMap map = new HashMap();
        boolean z = j2 >= 0;
        if (abstractC10288t != null && abstractC10288t.isCustomAd()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        if (j3 != -1) {
            map.put(C4556f.f11234b, Long.valueOf(j3));
        }
        if (abstractC10288t != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName()) && abstractC10288t.getAdType() == 5 && abstractC10288t.getSupportRender() == 1) {
            map.put("if_to_express", Integer.valueOf(abstractC10288t.getSupportRender()));
        }
        if (C8155a.m36855a().m41461au() && abstractC10288t != null && 5 == abstractC10288t.getAdType()) {
            c10916dt.m53256vf("ex_info", C10924y.m53341vf().m53342vf(abstractC10288t));
        }
        Long lM35523vf = m35523vf(abstractC10288t);
        if (lM35523vf != null) {
            c10916dt.m53256vf(InnoMain.INNO_KEY_CID, String.valueOf(lM35523vf));
        }
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    private Long m35523vf(AbstractC10288t abstractC10288t) {
        Map<String, Object> extraMsg;
        if (abstractC10288t == null || (extraMsg = abstractC10288t.getExtraMsg()) == null || !(extraMsg.get("creative_id") instanceof Long)) {
            return null;
        }
        return (Long) extraMsg.get("creative_id");
    }

    /* JADX INFO: renamed from: vf */
    public void m35525vf(C10916dt c10916dt, C7303vf c7303vf, C10105a c10105a, C9711fo c9711fo, int i, int i2, int i3, String str, long j, String str2, String str3, String str4, long j2) {
        if (c7303vf instanceof C7342t) {
            C7342t c7342t = (C7342t) c7303vf;
            c10916dt.m53238a(c7303vf.f30746vf).m53261z(c7303vf.f30742a);
            c10916dt.m53256vf("block_pacing", c7342t.m31007vf());
            c10916dt.m53256vf("adn_rit_show_rule_id", c7342t.m31006a());
        } else if (c7303vf instanceof C7341a) {
            C7341a c7341a = (C7341a) c7303vf;
            c10916dt.m53238a(c7303vf.f30746vf).m53261z(c7303vf.f30742a);
            c10916dt.m53256vf("block_show_count", c7341a.m31005vf());
            c10916dt.m53256vf("adn_rit_show_rule_id", c7341a.m31004a());
        } else if (c7303vf instanceof C7343vf) {
            c10916dt.m53238a(c7303vf.f30746vf);
            c10916dt.m53261z(c7303vf.f30742a);
            m35521a(c10916dt);
        } else {
            c10916dt.m53238a(c7303vf != null ? c7303vf.f30745t : -1).m53261z(c7303vf != null ? c7303vf.f30743dt : "unknown error");
            m35521a(c10916dt);
        }
        c10916dt.m53255vf("media_fill_fail").m53254vf(j).m53259w(str).m53256vf("adn_count", Integer.valueOf(i)).m53256vf("adn_preload", 0).m53256vf("mediationrit_req_type", Integer.valueOf(i2)).m53256vf("mediationrit_req_type_src", Integer.valueOf(i3));
        HashMap map = new HashMap();
        Object objM30600vf = c7303vf.m30600vf("is_dex_adapter");
        if (objM30600vf != null) {
            map.put("is_dex_adapter", objM30600vf);
        }
        boolean z = j2 >= 0;
        if (c9711fo != null && c9711fo.m46685f()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, (AbstractC10288t) null, map);
        if (!TextUtils.isEmpty(str2)) {
            c10916dt.m53244g(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            c10916dt.m53256vf("level_tag", str3);
        }
        if (str4 != null) {
            c10916dt.m53256vf("sub_adn_name", str4);
        }
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35526vf(C10916dt c10916dt, C9711fo c9711fo, C10105a c10105a, int i, int i2) {
        c10916dt.m53255vf("adapter_request_fail").m53254vf(0L).m53259w((String) null).m53238a(C4913q.f15309o).m53261z("adapter create fail !").m53256vf("mediationrit_req_type", Integer.valueOf(i)).m53256vf("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35529vf(C10916dt c10916dt, C10105a c10105a, int i) {
        c10916dt.m53255vf("get_config_error").m53238a(i);
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35543vf(C10916dt c10916dt, AbstractC10288t abstractC10288t, C10105a c10105a, List<AbstractC10288t> list, List<AbstractC10288t> list2) {
        Iterator<AbstractC10288t> it;
        HashMap map;
        Iterator<AbstractC10288t> it2;
        c10916dt.m53255vf("bidding_win_event");
        HashMap map2 = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map2);
        JSONArray jSONArray = new JSONArray();
        if (!C9244td.m43603vf(list)) {
            Iterator<AbstractC10288t> it3 = list.iterator();
            while (it3.hasNext()) {
                AbstractC10288t next = it3.next();
                if (next != null) {
                    it2 = it3;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        map = map2;
                        try {
                            jSONObject.putOpt("mediation_rit", next.getAdNetworkSlotId());
                            jSONObject.putOpt(MediationConstant.EXTRA_ADN_NAME, next.getAdNetWorkName());
                            jSONObject.putOpt("load_sort", Integer.valueOf(next.getLoadSort()));
                            jSONObject.putOpt("show_sort", Integer.valueOf(next.getShowSort()));
                            jSONObject.putOpt("exchange_rate", next.getExchangeRate());
                            jSONObject.putOpt("rit_cpm", Double.valueOf(next.getCpm()));
                            jSONObject.putOpt("m_aid", next.getAid());
                            jSONObject.putOpt("req_bidding_type", Integer.valueOf(next.getAdNetworkSlotType()));
                            jSONObject.putOpt("win_state", 1);
                            jSONObject.putOpt("ad_extra", next.getAdExtra());
                            jSONObject.putOpt("win_callback", next.getWinCallback());
                            jSONObject.putOpt("loss_callback", next.getFailCallback());
                            if (next.isServerBiddingAd()) {
                                jSONObject.putOpt("pricing_type", Integer.valueOf(next.getPricingType()));
                            }
                            jSONArray.put(jSONObject);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        map = map2;
                    }
                } else {
                    map = map2;
                    it2 = it3;
                }
                it3 = it2;
                map2 = map;
            }
        }
        HashMap map3 = map2;
        if (!C9244td.m43603vf(list2)) {
            Iterator<AbstractC10288t> it4 = list2.iterator();
            while (it4.hasNext()) {
                AbstractC10288t next2 = it4.next();
                if (next2 != null) {
                    it = it4;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = jSONArray;
                        try {
                            jSONObject2.putOpt("mediation_rit", next2.getAdNetworkSlotId());
                            jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, next2.getAdNetWorkName());
                            jSONObject2.putOpt("load_sort", Integer.valueOf(next2.getLoadSort()));
                            jSONObject2.putOpt("show_sort", Integer.valueOf(next2.getShowSort()));
                            jSONObject2.putOpt("exchange_rate", next2.getExchangeRate());
                            jSONObject2.putOpt("rit_cpm", Double.valueOf(next2.getCpm()));
                            jSONObject2.putOpt("m_aid", next2.getAid());
                            jSONObject2.putOpt("req_bidding_type", Integer.valueOf(next2.getAdNetworkSlotType()));
                            jSONObject2.putOpt("win_state", 0);
                            jSONObject2.putOpt("ad_extra", next2.getAdExtra());
                            jSONObject2.putOpt("win_callback", next2.getWinCallback());
                            jSONObject2.putOpt("loss_callback", next2.getFailCallback());
                            if (next2.isServerBiddingAd()) {
                                jSONObject2.putOpt("pricing_type", Integer.valueOf(next2.getPricingType()));
                            }
                            jSONArray = jSONArray2;
                            jSONArray.put(jSONObject2);
                        } catch (Exception unused3) {
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused4) {
                    }
                } else {
                    it = it4;
                }
                it4 = it;
            }
        }
        map3.put("others", jSONArray);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map3);
    }

    /* JADX INFO: renamed from: vf */
    public void m35536vf(C10916dt c10916dt, C10105a c10105a, JSONObject jSONObject) {
        c10916dt.m53255vf("start_bidding_request").m53253vf(2).m53256vf("ad_count", Integer.valueOf(c10105a != null ? c10105a.mo49184e() : 0));
        HashMap map = new HashMap();
        if (jSONObject != null) {
            map.put("exchange_time", jSONObject);
        }
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35531vf(C10916dt c10916dt, C10105a c10105a, C7749a c7749a, int i) {
        if (c7749a == null) {
            return;
        }
        C10916dt result = c10916dt.m53255vf("return_bidding_result").m53254vf(c7749a.f33111mj).setResult(c7749a.f33114w);
        C7303vf c7303vf = c7749a.f33115y;
        C10916dt c10916dtM53238a = result.m53238a(c7303vf == null ? 0 : c7303vf.f30746vf);
        C7303vf c7303vf2 = c7749a.f33115y;
        c10916dtM53238a.m53261z(c7303vf2 == null ? "" : c7303vf2.f30742a).m53253vf(2).m53256vf("fill_type", Integer.valueOf(i)).m53256vf("server_bidding_extra", c7749a.f33104dt).m53256vf("ad_count", Integer.valueOf(c7749a.f33106g));
        HashMap map = new HashMap();
        C9424dt.m44996vf(c7749a.f33105fo, c7749a.f33113vf, map);
        JSONObject jSONObject = c7749a.f33116z;
        if (jSONObject != null) {
            map.put("exchange_time", jSONObject);
        }
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35527vf(C10916dt c10916dt, C9711fo c9711fo, C10105a c10105a, String str) {
        c10916dt.m53255vf("get_bidding_adm_to_adn").m53259w(str);
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35542vf(C10916dt c10916dt, AbstractC10288t abstractC10288t, C10105a c10105a, C9711fo c9711fo, long j) {
        c10916dt.m53255vf("bidding_adm_load").m53254vf(j);
        HashMap map = new HashMap();
        if (C8155a.m36855a().m41461au() && abstractC10288t != null && 5 == abstractC10288t.getAdType()) {
            c10916dt.m53256vf("ex_info", C10924y.m53341vf().m53342vf(abstractC10288t));
        }
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35541vf(C10916dt c10916dt, AbstractC10288t abstractC10288t, C10105a c10105a, C9711fo c9711fo) {
        c10916dt.m53255vf("bidding_adm_cache");
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35534vf(C10916dt c10916dt, C10105a c10105a, AbstractC10288t abstractC10288t, C9711fo c9711fo) {
        c10916dt.m53255vf("media_cache_success");
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, c9711fo, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35532vf(C10916dt c10916dt, C10105a c10105a, AbstractC10288t abstractC10288t, long j) {
        c10916dt.m53255vf("mediation_video_cached").m53254vf(j);
        HashMap map = new HashMap();
        C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m35539vf(final C10916dt c10916dt, final AbstractC10288t abstractC10288t, final C10105a c10105a, final int i, final String str, final long j, final String str2, final boolean z, final int i2) {
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.gg.vf.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10288t abstractC10288t2;
                AbstractC10288t abstractC10288t3 = abstractC10288t;
                c10916dt.m53255vf("media_show_listen").m53256vf("adn_preload", Integer.valueOf((abstractC10288t3 == null || !abstractC10288t3.isAdnPreload()) ? 0 : 1)).m53256vf("play_again", Integer.valueOf(i)).m53256vf("is_repeat", Integer.valueOf(z ? 1 : 0));
                String str3 = str;
                if (str3 != null) {
                    c10916dt.m53256vf("sub_adn_name", str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    c10916dt.m53256vf("callstack_message", str2);
                }
                HashMap map = new HashMap();
                map.put("enable_label_return", Integer.valueOf(C8155a.m36855a().m41509sh() ? 1 : 0));
                map.put("if_labelapi_call", Integer.valueOf(C8157vf.m36867l().m36926vf() ? 1 : 0));
                map.put("is_fill_quick_ad", Integer.valueOf(i2));
                C9273t.m43812vf(abstractC10288t, c10105a, map);
                boolean z2 = j >= 0;
                AbstractC10288t abstractC10288t4 = abstractC10288t;
                if (abstractC10288t4 != null && abstractC10288t4.isCustomAd()) {
                    map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
                    map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
                    if (z2) {
                        map.put("custom_adn_rec_time", Long.valueOf(j));
                    }
                }
                AbstractC10288t abstractC10288t5 = abstractC10288t;
                if (abstractC10288t5 != null && !TextUtils.isEmpty(abstractC10288t5.getAdLifecycleId())) {
                    C7544vf.m32223vf(map, abstractC10288t.getAdLifecycleId());
                }
                C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
                C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
                if (C8155a.m36855a().m41478fo() && (abstractC10288t2 = abstractC10288t) != null && MediationConstant.ADN_PANGLE.equals(abstractC10288t2.getAdNetWorkName())) {
                    C10921t.m53272dt();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m35538vf(final C10916dt c10916dt, final AbstractC10288t abstractC10288t, final C10105a c10105a, final int i, final String str, final long j, final String str2, final boolean z) {
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.gg.vf.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                c10916dt.m53255vf("media_click_listen").m53256vf("adn_preload", Integer.valueOf((abstractC10288t2 == null || !abstractC10288t2.isAdnPreload()) ? 0 : 1)).m53256vf("play_again", Integer.valueOf(i)).m53256vf("is_repeat", Integer.valueOf(z ? 1 : 0));
                String str3 = str;
                if (str3 != null) {
                    c10916dt.m53256vf("sub_adn_name", str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    c10916dt.m53256vf("callstack_message", str2);
                }
                HashMap map = new HashMap();
                boolean z2 = j >= 0;
                AbstractC10288t abstractC10288t3 = abstractC10288t;
                if (abstractC10288t3 != null && abstractC10288t3.isCustomAd()) {
                    map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
                    map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
                    if (z2) {
                        map.put("custom_adn_rec_time", Long.valueOf(j));
                    }
                }
                AbstractC10288t abstractC10288t4 = abstractC10288t;
                if (abstractC10288t4 != null && !TextUtils.isEmpty(abstractC10288t4.getAdLifecycleId())) {
                    C7544vf.m32223vf(map, abstractC10288t.getAdLifecycleId());
                }
                C10923w.m53333vf(c10916dt, c10105a, (C9711fo) null, abstractC10288t, map);
                C10921t.m53277vf(C8155a.getContext(), c10916dt, map);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static void m35524vf(C10916dt c10916dt) {
        c10916dt.m53256vf("block_pacing", BiddingConst.ADN_ID.OTHER);
        c10916dt.m53256vf("waterfall_show_rule_id", BiddingConst.ADN_ID.OTHER);
        c10916dt.m53256vf("block_show_count", BiddingConst.ADN_ID.OTHER);
    }

    /* JADX INFO: renamed from: a */
    private static void m35521a(C10916dt c10916dt) {
        c10916dt.m53256vf("block_pacing", BiddingConst.ADN_ID.OTHER);
        c10916dt.m53256vf("rit_adn_show_rule_id", BiddingConst.ADN_ID.OTHER);
        c10916dt.m53256vf("block_show_count", BiddingConst.ADN_ID.OTHER);
    }
}
