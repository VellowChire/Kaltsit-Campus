package com.byazt.p791yk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4576a;
import com.anythink.core.p212d.p214b.C5255e;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p362fc.C7749a;
import com.byazt.p380fy.C7918t;
import com.byazt.p387gg.C7968vf;
import com.byazt.p399gv.C8069ju;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p472jy.C8581vf;
import com.byazt.p478ke.C8601vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p515mb.C8895t;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9242qa;
import com.byazt.p551nt.C9248ww;
import com.byazt.p567om.C9314dt;
import com.byazt.p567om.C9315i;
import com.byazt.p576oz.C9424dt;
import com.byazt.p610qo.C9619dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p668sz.C10077vf;
import com.byazt.p670ta.C10096vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p750wq.C10501i;
import com.byazt.wbk.C10407i;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 80})
public class C10923w {

    /* JADX INFO: renamed from: a */
    public static int f49566a;

    /* JADX INFO: renamed from: t */
    public static int f49567t;

    /* JADX INFO: renamed from: vf */
    public static int f49568vf;

    /* JADX INFO: renamed from: vf */
    public static void m53317vf(AbstractC10288t abstractC10288t, C10105a c10105a, int i, String str, long j, int i2, int i3, String str2) {
        C8895t c8895tM36855a;
        C9709a c9709aM41518vf;
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_reward_verify").m53256vf("adn_preload", Integer.valueOf((abstractC10288t == null || !abstractC10288t.isAdnPreload()) ? 0 : 1)).m53256vf("reason", Integer.valueOf(i2)).m53256vf("play_again", Integer.valueOf(i));
        if (i3 != 0 && i3 != 20000) {
            c10916dtM53236a.m53238a(i3).m53261z(str2);
        }
        HashMap map = new HashMap();
        boolean z = j >= 0;
        if (abstractC10288t != null && abstractC10288t.isCustomAd()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j));
            }
        }
        if (c10105a != null && (c8895tM36855a = C8155a.m36855a()) != null && (c9709aM41518vf = c8895tM36855a.m41518vf(c10105a.mo49178c(), c10105a.mo49221tn(), 101)) != null) {
            map.put("reward_callback_type", Integer.valueOf(c9709aM41518vf.m46625oi()));
            map.put("reward_start_time", Integer.valueOf(c9709aM41518vf.m46579bp()));
        }
        if (str != null) {
            c10916dtM53236a.m53256vf("sub_adn_name", str);
        }
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53321vf(AbstractC10288t abstractC10288t, C10105a c10105a, int i, String str, long j, boolean z, int i2) {
        m53319vf(abstractC10288t, c10105a, i, str, j, (String) null, z, i2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53292vf() {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("mediation_sdk_init");
        try {
            m53333vf(c10916dtM53236a, (C10105a) null, (C9711fo) null, (AbstractC10288t) null, (Map<String, Object>) null);
            C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, (Map<String, Object>) null);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53319vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final int i, final String str, final long j, final String str2, final boolean z, final int i2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.yk.w.1
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35539vf(c10916dtM53237t, abstractC10288t, c10105a, i, str, j, str2, z, i2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53327vf(AbstractC10288t abstractC10288t, C10105a c10105a, String str) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_show_dislike").m53261z(str);
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53320vf(AbstractC10288t abstractC10288t, C10105a c10105a, int i, String str, long j, boolean z) {
        m53318vf(abstractC10288t, c10105a, i, str, j, (String) null, z);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53318vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final int i, final String str, final long j, final String str2, final boolean z) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.yk.w.12
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35538vf(c10916dtM53237t, abstractC10288t, c10105a, i, str, j, str2, z);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53330vf(AbstractC10288t abstractC10288t, C10105a c10105a, boolean z, int i) {
        m53331vf(abstractC10288t, c10105a, z, i, (Map<String, Object>) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53331vf(AbstractC10288t abstractC10288t, C10105a c10105a, boolean z, int i, Map<String, Object> map) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_show").m53256vf("adn_preload", Integer.valueOf((abstractC10288t == null || !abstractC10288t.isAdnPreload()) ? 0 : 1)).m53256vf("play_again", Integer.valueOf(i)).m53256vf("is_repeat", Integer.valueOf(z ? 1 : 0));
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map2);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53338vf(List<AbstractC10288t> list, List<AbstractC10288t> list2, List<AbstractC10288t> list3, C10105a c10105a, int i) {
        boolean zIsReady;
        ArrayList<AbstractC10288t> arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && list2.size() > 0) {
            arrayList.addAll(list2);
        }
        if (list3 != null && list3.size() > 0) {
            arrayList.addAll(list3);
        }
        int i2 = 0;
        AbstractC10288t abstractC10288t = arrayList.size() > 0 ? (AbstractC10288t) arrayList.get(0) : null;
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_show_is_ready");
        if (i == 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                loop0: while (true) {
                    zIsReady = false;
                    for (AbstractC10288t abstractC10288t2 : arrayList) {
                        if (abstractC10288t2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(SplashAd.KEY_BIDFAIL_ADN, abstractC10288t2.getAdNetWorkName());
                            jSONObject.put("type", C10289vf.m50331vf(abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType()));
                            jSONObject.put("adnSlotId", abstractC10288t2.getAdNetworkSlotId());
                            jSONObject.put("loadSort", abstractC10288t2.getLoadSort());
                            jSONObject.put("showSort", abstractC10288t2.getShowSort());
                            if (c10105a != null) {
                                jSONObject.put("isReady", abstractC10288t2.isReady(c10105a.mo49178c()) ? 1 : 0);
                            }
                            jSONObject.put("hasShown", abstractC10288t2.isHasShown() ? 1 : 0);
                            if (abstractC10288t2.adnHasAdVideoCachedApi()) {
                                jSONObject.put("is_video_cache_success", abstractC10288t2.isCacheSuccess() ? 1 : 0);
                            }
                            jSONObject.put("mediationrit_req_type", abstractC10288t2.getMediationRitReqType(c10105a != null ? c10105a.mo49223vf() : null));
                            jSONObject.put("mediationrit_req_type_src", abstractC10288t2.getMediationRitReqTypeSrc(c10105a != null ? c10105a.mo49223vf() : null));
                            jSONArray.put(jSONObject);
                            if (!zIsReady && c10105a != null) {
                                if (c10105a.mo49221tn() == 5) {
                                    zIsReady = abstractC10288t2.isReady(c10105a.mo49178c());
                                } else if (!abstractC10288t2.isReady(c10105a.mo49178c()) || abstractC10288t2.isHasShown()) {
                                    break;
                                } else {
                                    zIsReady = true;
                                }
                            }
                        }
                    }
                }
                if (!zIsReady) {
                    i2 = -1;
                }
                c10916dtM53236a.m53238a(i2);
                c10916dtM53236a.m53261z(jSONArray.toString());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        } else {
            c10916dtM53236a.m53238a(2);
            c10916dtM53236a.m53261z(C7303vf.m30599vf(i));
        }
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53337vf(List<AbstractC10288t> list, C10105a c10105a, int i) {
        AbstractC10288t abstractC10288t = (list == null || list.size() <= 0) ? null : list.get(0);
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_show_fail");
        if (i == 0) {
            c10916dtM53236a.m53238a(40052);
            if (abstractC10288t != null) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (AbstractC10288t abstractC10288t2 : list) {
                        if (abstractC10288t2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(SplashAd.KEY_BIDFAIL_ADN, abstractC10288t2.getAdNetWorkName());
                            jSONObject.put("type", C10289vf.m50331vf(abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType()));
                            jSONObject.put("adnSlotId", abstractC10288t2.getAdNetworkSlotId());
                            jSONObject.put("loadSort", abstractC10288t2.getLoadSort());
                            jSONObject.put("showSort", abstractC10288t2.getShowSort());
                            if (c10105a != null) {
                                jSONObject.put("isReady", abstractC10288t2.isReady(c10105a.mo49178c()) ? 1 : 0);
                            }
                            jSONObject.put("hasShown", abstractC10288t2.isHasShown() ? 1 : 0);
                            jSONArray.put(jSONObject);
                        }
                    }
                    c10916dtM53236a.m53261z(jSONArray.toString());
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        } else {
            c10916dtM53236a.m53238a(i);
            c10916dtM53236a.m53261z(C7303vf.m30599vf(i));
        }
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        c10916dtM53236a.m53256vf("is_video_cache_success", 0);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53306vf(C10105a c10105a, int i) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_carousel_fail").m53238a(i).m53261z(C7303vf.m30599vf(i));
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        c10916dtM53236a.m53256vf("is_video_cache_success", 0);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53293vf(final int i, final int i2, final long j, final String str, final String str2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.18
            @Override // java.lang.Runnable
            public void run() {
                c10916dtM53237t.m53255vf("rit_map_query").setResult(i2).m53254vf(j).m53245i(i);
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(str)) {
                    c10916dtM53237t.m53260y(str);
                    map.put("origin_rit", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    c10916dtM53237t.m53240a(str2);
                    map.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
                }
                C10921t.m53277vf(C8155a.getContext(), c10916dtM53237t, map);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53303vf(final C9711fo c9711fo, final C10105a c10105a, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final C7303vf c7303vf, final long j, final boolean z2, final boolean z3, final long j2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.19
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35528vf(c10916dtM53237t, c9711fo, c10105a, str, z, i, i2, i3, i4, c7303vf, j, z2, z3, null, j2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53304vf(final C9711fo c9711fo, final C10105a c10105a, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final C7303vf c7303vf, final long j, final boolean z2, final boolean z3, final String str2, final long j2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.20
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35528vf(c10916dtM53237t, c9711fo, c10105a, str, z, i, i2, i3, i4, c7303vf, j, z2, z3, str2, j2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53301vf(C9711fo c9711fo, C10105a c10105a, AbstractC10288t abstractC10288t, int i, String str) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        C10916dt c10916dtM53256vf = c10916dtM53236a.m53255vf("bidding_info_invalid").m53238a(i).m53261z(str).m53256vf("ad_count", Integer.valueOf(c10105a != null ? c10105a.mo49184e() : 0));
        C8894a.m41370vf(C8155a.m36855a());
        c10916dtM53256vf.m53256vf("grouping_params", C8894a.m41374vf(C8157vf.m36867l().m36899ot())).m53256vf("log_source", 2);
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, c9711fo, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53315vf(final AbstractC10288t abstractC10288t, final int i, final String str, final long j, final C10105a c10105a, final int i2, final int i3, final int i4, final String str2, final long j2, final long j3) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.21
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35537vf(c10916dtM53237t, abstractC10288t, i, str, j, c10105a, i2, i3, i4, str2, j2, j3);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53299vf(final C7303vf c7303vf, final C10105a c10105a, final C9711fo c9711fo, final int i, final int i2, final int i3, final String str, final long j, final String str2, final String str3, final String str4, final long j2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.22
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35525vf(c10916dtM53237t, c7303vf, c10105a, c9711fo, i, i2, i3, str, j, str2, str3, str4, j2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53298vf(C7303vf c7303vf, C10105a c10105a, C9711fo c9711fo, int i, int i2, int i3, String str, long j) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("bidding_adm_load_fail").m53254vf(j).m53259w(str).m53238a(c7303vf != null ? c7303vf.f30745t : -1).m53261z(c7303vf != null ? c7303vf.f30743dt : "unknown error").m53256vf("adn_count", Integer.valueOf(i)).m53256vf("adn_preload", 0).m53256vf("mediationrit_req_type", Integer.valueOf(i2)).m53256vf("mediationrit_req_type_src", Integer.valueOf(i3));
        if (c7303vf instanceof C7343vf) {
            c10916dtM53236a.f49537lg = c7303vf.f30746vf;
            c10916dtM53236a.f49536l = c7303vf.f30742a;
        }
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, c9711fo, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53307vf(@Nullable final C10105a c10105a, final C7303vf c7303vf, final String str) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.23
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35530vf(c10916dtM53237t, c10105a, c7303vf, str);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53300vf(final C9711fo c9711fo, final C10105a c10105a, final int i, final int i2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.24
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35526vf(c10916dtM53237t, c9711fo, c10105a, i, i2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53313vf(final C10105a c10105a, final String str, final boolean z, final String str2, final int i, final Map<String, Object> map) {
        if (c10105a != null) {
            C10077vf.getInstance().startRequestRit(c10105a.mo49223vf(), C10922vf.f49563t);
        }
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.2
            @Override // java.lang.Runnable
            public void run() {
                c10916dtM53237t.m53254vf(System.currentTimeMillis() - jCurrentTimeMillis);
                C7968vf.m35522vf().m35535vf(c10916dtM53237t, c10105a, str, z, str2, i, map);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53339vf(Map<String, Object> map, final C10105a c10105a, final AbstractC10288t abstractC10288t, final long j, final int i, final int i2, final int i3, final String str, final int i4, final int i5, final C9709a c9709a, final JSONObject jSONObject) {
        final JSONObject jSONObject2;
        int i6;
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        if (map != null) {
            int iIntValue = map.get("group_type") instanceof Integer ? ((Integer) map.get("group_type")).intValue() : 0;
            double dDoubleValue = map.get("ecpm") instanceof Double ? ((Double) map.get("ecpm")).doubleValue() : 0.0d;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("price_from", map.get("price_from"));
                jSONObject3.put("grout_type", iIntValue);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("target_ecpm_origin", dDoubleValue);
                jSONObject4.put("target_ecpm_upper", map.get("upper_cpm_x"));
                jSONObject3.put(C5255e.a.f18114h, jSONObject4);
                if (map.get("price_source") != null) {
                    jSONObject3.put("price_source", map.get("price_source"));
                }
                int iIntValue2 = map.get("rule_in_use") instanceof Integer ? ((Integer) map.get("rule_in_use")).intValue() : 0;
                boolean zBooleanValue = map.get("has_serverBidding") instanceof Boolean ? ((Boolean) map.get("has_serverBidding")).booleanValue() : false;
                if (iIntValue != 3 && iIntValue != 4) {
                    i6 = 0;
                } else if (!zBooleanValue) {
                    i6 = 1;
                } else if (dDoubleValue == 0.0d) {
                    i6 = 2;
                } else if (iIntValue2 == 0) {
                    i6 = 5;
                } else {
                    i6 = (iIntValue != 4 || (map.get("serverBidding_timeout") instanceof Boolean ? ((Boolean) map.get("serverBidding_timeout")).booleanValue() : false)) ? 4 : 3;
                }
                jSONObject3.put("pos_state", i6);
                jSONObject3.put(C4576a.a.f12003o, map.get(C4576a.a.f12003o));
                jSONObject3.put("rule_inuse", iIntValue2);
            } catch (JSONException unused) {
            }
            jSONObject2 = jSONObject3;
        } else {
            jSONObject2 = null;
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.3
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35533vf(c10916dtM53237t, c10105a, abstractC10288t, j, i, i2, i3, str, i4, i5, c9709a, jSONObject2, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53309vf(final C10105a c10105a, final AbstractC10288t abstractC10288t, final long j) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.4
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35532vf(c10916dtM53237t, c10105a, abstractC10288t, j);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53310vf(final C10105a c10105a, final AbstractC10288t abstractC10288t, final C9711fo c9711fo) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.5
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35534vf(c10916dtM53237t, c10105a, abstractC10288t, c9711fo);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53324vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final C9709a c9709a, final long j, final String str, final boolean z, final int i, final boolean z2, final boolean z3) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.6
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35540vf(c10916dtM53237t, abstractC10288t, c10105a, c9709a, j, str, z, i, z2, z3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m53289a(final C10105a c10105a, final int i) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.7
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35529vf(c10916dtM53237t, c10105a, i);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53340vf(final boolean z) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.8
            @Override // java.lang.Runnable
            public void run() {
                c10916dtM53237t.m53255vf("get_config_start").m53256vf("reason", Integer.valueOf(z ? C8581vf.m39682vf().getBoolean("is_config_from_assert", false) ? 2 : 1 : 0));
                C10921t.m53277vf(C8155a.getContext(), c10916dtM53237t, (Map<String, Object>) null);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m53287a() {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C10923w.m53332vf(c10916dtM53237t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public static /* synthetic */ void m53332vf(C10916dt c10916dt) {
        c10916dt.m53255vf("init_adn_splash_info_request");
        C10921t.m53277vf(C8155a.getContext(), c10916dt, (Map<String, Object>) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53297vf(final long j, final boolean z, final String str, final int i) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C10923w.m53334vf(c10916dtM53237t, z, j, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public static /* synthetic */ void m53334vf(C10916dt c10916dt, boolean z, long j, int i, String str) {
        c10916dt.m53255vf("init_adn_splash_info_result").m53256vf("result", Integer.valueOf(z ? 1 : 0)).m53256vf("duration", Long.valueOf(j));
        if (!z) {
            c10916dt.m53256vf("error_code", Integer.valueOf(i)).m53256vf(MUSAppMonitor.ERROR_MSG, str);
        }
        C10921t.m53277vf(C8155a.getContext(), c10916dt, (Map<String, Object>) null);
    }

    /* JADX INFO: renamed from: t */
    public static void m53291t() {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("start_up");
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, (Map<String, Object>) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53295vf(long j) {
        String str;
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("sdk_init").m53250t(j);
        InterfaceC10751t interfaceC10751tM39684w = C8581vf.m39684w();
        boolean z = interfaceC10751tM39684w.getBoolean("check_unity3d", false);
        long j2 = interfaceC10751tM39684w.getLong("check_unity3d_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z && jCurrentTimeMillis - j2 > 2592000000L) {
            try {
                Class.forName("com.unity3d.player.UnityPlayer");
                str = "unity_pure";
                try {
                    Class.forName("com.bytedance.android.NativeAdManager");
                    str = MediationConstant.ADN_UNITY;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str = null;
            }
            if (str != null) {
                c10916dtM53236a.m53256vf("develop_type", str);
            }
            interfaceC10751tM39684w.put("check_unity3d", true);
            interfaceC10751tM39684w.put("check_unity3d_time", jCurrentTimeMillis);
        }
        HashMap map = new HashMap();
        int iM39802dt = C8601vf.m39800vf().m39802dt();
        if (iM39802dt > 0) {
            C8601vf.m39800vf().m39805i();
            map.put("discard_num", Integer.valueOf(iM39802dt));
        }
        map.put("csj_plugin_version", C7918t.m35088dt());
        map.put("init_count", Integer.valueOf(C9248ww.m43627a()));
        JSONObject jSONObjectM43630vf = C9248ww.m43630vf();
        if (jSONObjectM43630vf != null) {
            map.put(C5781d.f21544a, jSONObjectM43630vf);
        }
        C9248ww.m43636vf(map);
        C9248ww.m43628a(map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m53288a(long j) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("sdk_backstage").m53254vf(j);
        HashMap map = new HashMap();
        if (C8601vf.m39800vf().m39813z()) {
            if (C8601vf.m39800vf().m39812y() > 0) {
                C8601vf.m39800vf().m39810vf(C10922vf.f49563t);
                map.put("call_init_method_duration", Long.valueOf(C8601vf.m39800vf().m39812y()));
            }
        } else if (C8601vf.m39800vf().m39806l()) {
            map.put("call_init_method_duration", Long.valueOf(C8601vf.m39800vf().m39812y()));
        }
        map.put("v2Enc_config", C9248ww.m43631vf("v2Enc_config"));
        map.put("v4Enc_config", C9248ww.m43631vf("v4Enc_config"));
        map.put("v2Enc_exchange", C9248ww.m43631vf("v2Enc_exchange"));
        map.put("v4Enc_exchange", C9248ww.m43631vf("v4Enc_exchange"));
        map.put("v2Enc_reward", C9248ww.m43631vf("v2Enc_reward"));
        map.put("v4Enc_reward", C9248ww.m43631vf("v4Enc_reward"));
        map.put("enable_label_return", Integer.valueOf(C8155a.m36855a().m41509sh() ? 1 : 0));
        map.put("if_labelapi_call", Integer.valueOf(C8157vf.m36867l().m36926vf() ? 1 : 0));
        map.put("adn_init_duration", C9315i.m44009a());
        map.put("sdk_boost_type", Integer.valueOf(C10096vf.m49112i()));
        map.put("layer_init_type", Integer.valueOf(m53290dt()));
        C10501i.m51423vf(map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: dt */
    private static int m53290dt() {
        InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
        if (interfaceC9818p != null) {
            Object data = interfaceC9818p.getData(3);
            if (data instanceof Integer) {
                return ((Integer) data).intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53335vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.9
            @Override // java.lang.Runnable
            public void run() {
                c10916dtM53237t.m53255vf("callstack_dynamic");
                c10916dtM53237t.m53256vf("callstack_message", str);
                c10916dtM53237t.m53256vf("callstack_report_time", 1);
                C10921t.m53277vf(C8155a.getContext(), c10916dtM53237t, (Map<String, Object>) null);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53328vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.10
            @Override // java.lang.Runnable
            public void run() {
                c10916dtM53237t.m53255vf("callstack_static").m53256vf("callstack_message", str).m53256vf("callstack_report_time", Integer.valueOf(i));
                HashMap map = new HashMap();
                C10923w.m53333vf(c10916dtM53237t, c10105a, (C9711fo) null, abstractC10288t, map);
                C10921t.m53277vf(C8155a.getContext(), c10916dtM53237t, map);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53296vf(long j, int i, int i2, long j2, JSONObject jSONObject, Map<String, Object> map) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("sdk_init_end");
        c10916dtM53236a.m53254vf(j);
        c10916dtM53236a.m53250t(j2);
        c10916dtM53236a.m53256vf("adn_count", Integer.valueOf(i));
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        map2.put("is_from_local_config", Integer.valueOf(i2));
        JSONObject adnAdapterVersion = C9314dt.getAdnAdapterVersion();
        if (adnAdapterVersion != null) {
            map2.put("adapter_version_list", adnAdapterVersion);
        }
        if (jSONObject != null) {
            map2.put("init_stage_time", jSONObject);
        }
        map2.put("init_count", Integer.valueOf(C9248ww.m43627a()));
        map2.put("sdk_boost_type", Integer.valueOf(C10096vf.m49112i()));
        map2.put("layer_init_type", Integer.valueOf(m53290dt()));
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53294vf(int i, int i2, long j, boolean z, boolean z2, JSONObject jSONObject, long j2, JSONObject jSONObject2) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        boolean z3 = C8581vf.m39682vf().getBoolean("is_config_from_assert", false);
        if (i != 1) {
            i = (z || (i == 0 && z3)) ? 2 : 0;
        }
        c10916dtM53236a.setResult(i).m53254vf(j).m53255vf("get_config_final").m53258w(i2).m53238a(i2).m53256vf("transparent_params", C8155a.m36855a().m41488ju());
        HashMap map = new HashMap();
        C9424dt.m45000vf(z2, c10916dtM53236a, jSONObject, map);
        if (jSONObject2 != null) {
            map.put("cfg_handle_time", jSONObject2);
        }
        map.put("config_size", Long.valueOf(j2));
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53314vf(final C10105a c10105a, final JSONObject jSONObject) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.11
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35536vf(c10916dtM53237t, c10105a, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53308vf(final C10105a c10105a, final C7749a c7749a, final int i) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.13
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35531vf(c10916dtM53237t, c10105a, c7749a, i);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53329vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final List<AbstractC10288t> list, final List<AbstractC10288t> list2) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.14
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35543vf(c10916dtM53237t, abstractC10288t, c10105a, list, list2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53302vf(final C9711fo c9711fo, final C10105a c10105a, final String str) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.15
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35527vf(c10916dtM53237t, c9711fo, c10105a, str);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53326vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final C9711fo c9711fo, final long j) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.16
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35542vf(c10916dtM53237t, abstractC10288t, c10105a, c9711fo, j);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53325vf(final AbstractC10288t abstractC10288t, final C10105a c10105a, final C9711fo c9711fo) {
        final C10916dt c10916dtM53237t = C10916dt.m53237t();
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.yk.w.17
            @Override // java.lang.Runnable
            public void run() {
                C7968vf.m35522vf().m35541vf(c10916dtM53237t, abstractC10288t, c10105a, c9711fo);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m53312vf(C10105a c10105a, String str) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("cache_cannot_use").m53256vf("cache_invalid_info", str);
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53311vf(C10105a c10105a, AbstractC10288t abstractC10288t, String str) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("rit_cache_cannot_use").m53256vf("cache_invalid_info", str);
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        c10916dtM53236a.m53256vf("mediationrit_req_type", 2);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53305vf(C10105a c10105a) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.m53255vf("media_will_show");
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, (AbstractC10288t) null, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53322vf(AbstractC10288t abstractC10288t, C10105a c10105a, C7303vf c7303vf, int i, int i2, String str, long j) {
        m53323vf(abstractC10288t, c10105a, c7303vf, i, i2, str, j, (String) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53323vf(AbstractC10288t abstractC10288t, C10105a c10105a, C7303vf c7303vf, int i, int i2, String str, long j, String str2) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.setResult(i).m53238a(c7303vf != null ? c7303vf.f30745t : 0).m53261z(c7303vf != null ? c7303vf.f30743dt : null).m53255vf("media_show_fail_listen").m53256vf("play_again", Integer.valueOf(i2));
        if (str != null) {
            c10916dtM53236a.m53256vf("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            c10916dtM53236a.m53256vf("callstack_message", str2);
        }
        HashMap map = new HashMap();
        boolean z = j >= 0;
        if (abstractC10288t != null && abstractC10288t.isCustomAd()) {
            map.put("custom_adn_sample_ratio", Double.valueOf(C9224cz.m43494t()));
            map.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                map.put("custom_adn_rec_time", Long.valueOf(j));
            }
        }
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53316vf(AbstractC10288t abstractC10288t, C10105a c10105a, int i, int i2, int i3, String str) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        c10916dtM53236a.setResult(i2).m53255vf("media_show_after").m53256vf("play_again", Integer.valueOf(i3)).m53256vf("reason", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            c10916dtM53236a.m53256vf("callstack_message", str);
        }
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, (C9711fo) null, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m53336vf(String str, AbstractC10288t abstractC10288t, C10105a c10105a, C9711fo c9711fo, C7303vf c7303vf) {
        C10916dt c10916dtM53236a = C10916dt.m53236a();
        C10916dt c10916dtM53261z = c10916dtM53236a.m53238a(c7303vf != null ? c7303vf.f30746vf : 0).m53261z(c7303vf != null ? c7303vf.f30742a : null);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        c10916dtM53261z.m53246i(str).m53255vf("custom_adn_init_fail");
        HashMap map = new HashMap();
        m53333vf(c10916dtM53236a, c10105a, c9711fo, abstractC10288t, map);
        C10921t.m53277vf(C8155a.getContext(), c10916dtM53236a, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.Object>] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m53333vf(C10916dt c10916dt, C10105a c10105a, C9711fo c9711fo, AbstractC10288t abstractC10288t, Map<String, Object> map) {
        ?? map2;
        Throwable th;
        int[] iArr;
        if (c10916dt != null) {
            if (c10105a != null) {
                C10916dt c10916dtM53256vf = c10916dt.m53240a(c10105a.mo49178c()).m53242dt(c10105a.mo49223vf()).m53251t(c10105a.m49198k()).m53239a(c10105a.m49201m()).m53245i(c10105a.mo49221tn()).m53256vf("waterfall_abtest", C8149vf.m36815vf().m36822t(c10105a.m49235yq())).m53256vf("if_test", Integer.valueOf(c10105a.mo49192i() != 1 ? 0 : c10105a.mo49192i())).m53256vf("segment_id", Integer.valueOf(c10105a.m49185em())).m53256vf("segment_version", c10105a.m49194if()).m53256vf("waterfall_extra", c10105a.m49196jr()).m53256vf("transparent_params", c10105a.mo49230w());
                StringBuilder sb = new StringBuilder();
                sb.append(c10105a.mo49217t());
                c10916dtM53256vf.m53256vf("primerit_req_type", sb.toString()).m53256vf("req_type", Integer.valueOf(c10105a.mo49181dt())).m53256vf("parallel_type", Integer.valueOf(c10105a.m49208oi())).m53256vf("req_parallel_num", Integer.valueOf(c10105a.m49216sh()));
                if (c10105a.m49177bp() > 0.0d) {
                    c10916dt.m53256vf("waterfall_bidfloor", Double.valueOf(c10105a.m49177bp()));
                }
                if (c10105a.mo49209ot() != null) {
                    c10916dt.m53256vf("scenario_id", c10105a.mo49209ot());
                }
                Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
                if (mapMo49233xj != null) {
                    try {
                        Object obj = mapMo49233xj.get(MediationConstant.PANGLE_VID);
                        if (obj instanceof int[]) {
                            iArr = (int[]) obj;
                        } else if (obj instanceof Integer[]) {
                            Integer[] numArr = (Integer[]) obj;
                            int[] iArr2 = new int[numArr.length];
                            for (int i = 0; i < numArr.length; i++) {
                                try {
                                    iArr2[i] = numArr[i].intValue();
                                } catch (Throwable th2) {
                                    th = th2;
                                    iArr = iArr2;
                                    C8826qa.m41139vf(th);
                                }
                            }
                            iArr = iArr2;
                        } else {
                            iArr = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        iArr = null;
                    }
                    if (iArr != null && iArr.length > 0 && map != 0) {
                        String strM43595vf = C9242qa.m43595vf(iArr);
                        if (!TextUtils.isEmpty(strM43595vf)) {
                            map.put("external_vid", strM43595vf);
                        }
                    }
                    ?? map3 = map == 0 ? new HashMap() : map;
                    map3.put("ad_req_optmize", Integer.valueOf(c10105a.mo49204mj() ? 1 : 0));
                    map3.put("fill_strategy", Integer.valueOf(c10105a.m49176b()));
                    if (!TextUtils.isEmpty(c10105a.mo49205mp())) {
                        map3.put("mediation_map_request", 1);
                    }
                    if (c10105a.m49207o()) {
                        c10916dt.m53256vf("share_cache", 1);
                    }
                    map2 = map3;
                    if (c10105a.m49222u()) {
                        map2 = map3;
                        if (TextUtils.equals(c10916dt.f49544vf, "mediation_request")) {
                            map3.put("width_equal", Boolean.TRUE);
                            map3.put("accepted_width", Integer.valueOf(c10105a.mo49179cp()));
                            map2 = map3;
                        }
                    }
                }
            } else {
                map2 = map;
            }
            ?? map4 = map2;
            if (c9711fo != null) {
                c10916dt.m53246i(c9711fo.m46702lg()).m53260y(c9711fo.m46698jq()).m53249t(c9711fo.m46732ww()).m53241dt(c9711fo.m46719td()).m53253vf(c9711fo.m46720tn()).m53244g(String.valueOf(c9711fo.m46684e())).m53247l(c9711fo.m46694h()).m53256vf("server_bidding_extra", c9711fo.m46703mg()).m53256vf("origin_type", Integer.valueOf(c9711fo.m46687fo())).m53256vf("sub_adtype", Integer.valueOf(c9711fo.m46729w()));
                if (!TextUtils.isEmpty(c9711fo.m46710p())) {
                    c10916dt.m53243fo(c9711fo.m46710p());
                }
                if (c9711fo.m46693gn() != null) {
                    String strM46802t = c9711fo.m46693gn().m46802t();
                    String strM46792dt = c9711fo.m46693gn().m46792dt();
                    c10916dt.m53256vf("pricing_type", Integer.valueOf(c9711fo.m46693gn().m46804vf()));
                    if (!TextUtils.isEmpty(strM46802t)) {
                        c10916dt.m53256vf("m_aid", strM46802t);
                    }
                    if (!TextUtils.isEmpty(strM46792dt) && map2 != 0) {
                        map2.put("ad_extra", strM46792dt);
                    }
                }
                if (map2 == 0) {
                    map2 = new HashMap();
                }
                map2.put("if_reuse", Integer.valueOf(c9711fo.m46690g()));
                map4 = map2;
            }
            if (abstractC10288t != null) {
                c10916dt.m53246i(abstractC10288t.getAdNetWorkName()).m53260y(abstractC10288t.getAdNetworkSlotId()).m53245i(abstractC10288t.getAdType()).m53253vf(abstractC10288t.getAdNetworkSlotType()).m53247l(abstractC10288t.getExchangeRate()).m53248mj(abstractC10288t.getReqId()).m53259w(abstractC10288t.getSdkVersion()).m53249t(abstractC10288t.getLoadSort()).m53241dt(abstractC10288t.getShowSort()).m53244g(String.valueOf(abstractC10288t.getCpm())).m53243fo(abstractC10288t.getDiscount()).m53257vf(abstractC10288t.getEventMap()).m53256vf("mediationrit_req_type", Integer.valueOf(abstractC10288t.getMediationRitReqType(c10105a != null ? c10105a.mo49223vf() : null))).m53256vf("mediationrit_req_type_src", Integer.valueOf(abstractC10288t.getMediationRitReqTypeSrc(c10105a != null ? c10105a.mo49223vf() : null))).m53256vf("origin_type", Integer.valueOf(abstractC10288t.getOriginType())).m53256vf("sub_adtype", Integer.valueOf(abstractC10288t.getSubAdType()));
                if (abstractC10288t.getAdType() == 8 || abstractC10288t.getAdType() == 7) {
                    c10916dt.m53256vf("is_video_cache_success", Integer.valueOf(abstractC10288t.isCacheSuccess() ? 1 : 0)).m53256vf("is_mock_video_cache_api", Integer.valueOf(!abstractC10288t.adnHasAdVideoCachedApi() ? 1 : 0));
                }
                if (!TextUtils.isEmpty(abstractC10288t.getDiscount())) {
                    c10916dt.m53243fo(abstractC10288t.getDiscount());
                }
                if (!TextUtils.isEmpty(abstractC10288t.getLevelTag())) {
                    c10916dt.m53256vf("level_tag", abstractC10288t.getLevelTag());
                }
                String aid = abstractC10288t.getAid();
                String adExtra = abstractC10288t.getAdExtra();
                if (!TextUtils.isEmpty(aid) && !TextUtils.equals(c10916dt.f49544vf, "media_show_fail")) {
                    c10916dt.m53256vf("m_aid", aid);
                }
                if (!TextUtils.isEmpty(adExtra) && map4 != 0) {
                    map4.put("ad_extra", adExtra);
                }
                if (TextUtils.equals(c10916dt.f49544vf, "bidding_win_event")) {
                    if (!TextUtils.isEmpty(abstractC10288t.getWinCallback())) {
                        c10916dt.m53256vf("win_callback", abstractC10288t.getWinCallback());
                    }
                    if (!TextUtils.isEmpty(abstractC10288t.getFailCallback())) {
                        c10916dt.m53256vf("fail_callback", abstractC10288t.getFailCallback());
                    }
                }
                if (abstractC10288t.isServerBiddingAd()) {
                    c10916dt.m53256vf("pricing_type", Integer.valueOf(abstractC10288t.getPricingType()));
                }
                if (map4 == 0) {
                    map4 = new HashMap();
                }
                map4.put("if_reuse", Integer.valueOf(abstractC10288t.getIfReuseAds()));
                map4.put("timeout_req", Integer.valueOf(abstractC10288t.isTimeoutFill() ? 1 : 0));
                map4.put("is_callback", Integer.valueOf(abstractC10288t.isIsCallback() ? 1 : 0));
            }
            if (c10105a != null && c10105a.m49207o()) {
                if (abstractC10288t != null && !TextUtils.isEmpty(abstractC10288t.getOriginLinkId())) {
                    map4.put("origin_link_id", abstractC10288t.getOriginLinkId());
                }
                if (!TextUtils.isEmpty(c10105a.mo49188fo())) {
                    map4.put("cur_prime_rit", c10105a.mo49188fo());
                }
            }
            if (c10105a != null && c10105a.m49207o() && abstractC10288t != null && !TextUtils.isEmpty(abstractC10288t.getOriginPrimeRit())) {
                c10916dt.m53240a(abstractC10288t.getOriginPrimeRit());
            }
            if (c10105a != null) {
                String str = c10105a.mo49223vf() + "_";
                if (c9711fo != null) {
                    c10916dt.m53256vf("client_req_id", str + c9711fo.m46698jq());
                } else if (abstractC10288t != null) {
                    c10916dt.m53256vf("client_req_id", str + abstractC10288t.getAdNetworkSlotId());
                }
            }
            if (C10501i.m51414i(c10916dt.f49542t)) {
                if (TextUtils.equals(c10916dt.f49544vf, "media_request")) {
                    if (C10501i.m51424vf(c10916dt.f49542t)) {
                        map4.put("is_dex_adapter", 1);
                        map4.put("dex_adapter_version", Integer.valueOf(C8069ju.m36168t("com.byted.mixed")));
                    } else {
                        map4.put("is_dex_adapter", 0);
                    }
                } else if (abstractC10288t != null) {
                    boolean zIsLoadByDexPl = abstractC10288t.isLoadByDexPl();
                    map4.put("is_dex_adapter", Integer.valueOf(zIsLoadByDexPl ? 1 : 0));
                    if (zIsLoadByDexPl) {
                        map4.put("dex_adapter_version", Integer.valueOf(C8069ju.m36168t("com.byted.mixed")));
                    }
                } else if (map4.containsKey("is_dex_adapter")) {
                    map4.put("is_dex_adapter", 2);
                }
                map4.put("dex_status", Integer.valueOf(C10407i.m50857a(c10916dt.f49542t)));
                C8826qa.m41136vf("AdapterPl", c10916dt.f49542t + ",  " + c10916dt.f49544vf + ", is_dex_adapter: " + map4.get("is_dex_adapter") + ", dex_adapter_version: " + map4.get("dex_adapter_version") + ", dex_status: " + map4.get("dex_status"));
            }
            c10916dt.m53256vf("isFusion", Boolean.TRUE);
        }
    }
}
