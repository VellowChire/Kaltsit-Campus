package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7447a;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10172w;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.vog.C10348a;
import com.byazt.vog.C10349dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9234l {
    /* JADX INFO: renamed from: vf */
    public static C7302t m43532vf(C10105a c10105a, AbstractC10288t abstractC10288t, boolean z) {
        if (abstractC10288t == null || c10105a == null) {
            return null;
        }
        C7302t c7302t = new C7302t();
        c7302t.m30590vf(abstractC10288t.getAdNetworkPlatformId());
        c7302t.m30596y(abstractC10288t.getAdNetWorkName());
        c7302t.m30572g(abstractC10288t.getCustomAdNetWorkName());
        c7302t.m30570fo(abstractC10288t.getAdNetworkSlotId());
        c7302t.m30579ju(abstractC10288t.getLevelTag());
        if (z) {
            if (!m43536vf() && (abstractC10288t.isServerBiddingAd() || abstractC10288t.isClientBiddingAd() || abstractC10288t.isMultiBiddingAd())) {
                c7302t.m30598z("-3");
            } else {
                c7302t.m30598z(abstractC10288t.getNetWorkPlatFormCpm());
            }
        } else if (!m43531a() && abstractC10288t.isServerBiddingAd()) {
            c7302t.m30598z("-3");
        } else {
            c7302t.m30598z(abstractC10288t.getMultiCpm());
        }
        c7302t.m30583lg(abstractC10288t.getReqId());
        c7302t.m30564a(abstractC10288t.getAdNetworkSlotType());
        c7302t.m30574h(abstractC10288t.getErrorMsg());
        c7302t.m30591vf(m43530a(c10105a));
        c7302t.m30565a(m43535vf(abstractC10288t));
        c7302t.m30585mj(c10105a.mo49209ot());
        c7302t.m30594w(m43534vf(c10105a));
        StringBuilder sb = new StringBuilder();
        sb.append(c10105a.m49185em());
        c7302t.m30588t(sb.toString());
        C10172w c10172wM36899ot = C8157vf.m36867l().m36899ot();
        c7302t.m30568dt(c10172wM36899ot != null ? c10172wM36899ot.m49641t() : null);
        c7302t.m30576i(c10172wM36899ot != null ? c10172wM36899ot.m49636dt() : null);
        Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
        if (mapMo49233xj != null && !mapMo49233xj.isEmpty()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, Object> entry : mapMo49233xj.entrySet()) {
                Object value = entry.getValue();
                map.put(entry.getKey(), value == null ? null : value.toString());
            }
            c7302t.m30592vf(map);
        }
        c7302t.m30581l(abstractC10288t.getDiscount());
        return c7302t;
    }

    /* JADX INFO: renamed from: vf */
    private static String m43534vf(C10105a c10105a) {
        C9709a c9709aM50554vf;
        if (c10105a == null || C10348a.m50529vf().m50538y() != 1 || (c9709aM50554vf = C10349dt.m50545vf().m50554vf(c10105a.mo49178c(), c10105a.mo49221tn(), 102)) == null || c9709aM50554vf.m46636t() == 1) {
            return null;
        }
        String strM49235yq = c10105a.m49235yq();
        if (TextUtils.isEmpty(strM49235yq)) {
            return null;
        }
        try {
            return new JSONObject(strM49235yq).optString("experiment_detail_id");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m43530a(C10105a c10105a) {
        if (c10105a == null) {
            return null;
        }
        switch (c10105a.mo49221tn()) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static String m43535vf(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null) {
            return null;
        }
        switch (abstractC10288t.getSubAdType()) {
            case 1:
            case 8:
                break;
            case 2:
            case 7:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                int adType = abstractC10288t.getAdType();
                if (adType != 1) {
                    if (adType != 5) {
                        if (adType != 7) {
                        }
                    }
                }
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43536vf() {
        return C8155a.m36855a().m41507r();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m43531a() {
        return C8155a.m36855a().m41538xj();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43537vf(List<AbstractC10288t> list, List<AbstractC10288t> list2, List<AbstractC10288t> list3, C10105a c10105a, boolean z, String str, int i, List<C9711fo> list4) {
        int iM31380a = AbstractC7447a.m31380a(str);
        C10923w.m53338vf(list, list2, list3, c10105a, iM31380a);
        if (z || iM31380a != 0) {
            return false;
        }
        if (list.size() > 0) {
            for (AbstractC10288t abstractC10288t : list) {
                if (abstractC10288t != null) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(str, abstractC10288t.getAdNetworkSlotId()) + "isReady-》广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",是否已准备好？isReady()：" + abstractC10288t.isReady(str));
                    if (abstractC10288t.isReady(str) && !abstractC10288t.isHasShown()) {
                        return true;
                    }
                }
            }
        }
        if (list3 != null && list3.size() > 0) {
            for (AbstractC10288t abstractC10288t2 : list3) {
                if (abstractC10288t2 != null) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(str, abstractC10288t2.getAdNetworkSlotId()) + "isReady-》广告类型：" + C10289vf.m50330vf(abstractC10288t2.getAdNetworkPlatformId()) + ",是否已准备好？isReady()：" + abstractC10288t2.isReady(str));
                    if (abstractC10288t2.isReady(str) && !abstractC10288t2.isHasShown()) {
                        return true;
                    }
                }
            }
        }
        if (list2 != null && list2.size() > 0) {
            for (AbstractC10288t abstractC10288t3 : list2) {
                if (abstractC10288t3 != null) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(str, abstractC10288t3.getAdNetworkSlotId()) + "isReady--->biding-->广告类型：" + C10289vf.m50330vf(abstractC10288t3.getAdNetworkPlatformId()) + ",是否已准备好？isReady()：" + abstractC10288t3.isReady(str));
                    if (abstractC10288t3.isReady(str) && !abstractC10288t3.isHasShown()) {
                        return true;
                    }
                }
            }
        }
        if (list4 != null && list4.size() > 0) {
            for (C9711fo c9711fo : list4) {
                String strM46698jq = c9711fo.m46698jq();
                if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(str, strM46698jq, i) && C10954vf.m53508vf().m53524vf(strM46698jq, c10105a, false) == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43538vf(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("show_adn_load_error_detail");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static C7303vf m43533vf(C10105a c10105a, C7303vf c7303vf, List<C7299a> list) {
        if (c7303vf == null || c10105a == null || list == null || list.size() == 0 || !m43538vf(c10105a.mo49233xj())) {
            return c7303vf;
        }
        JSONArray jSONArray = new JSONArray();
        for (C7299a c7299a : list) {
            if (c7299a != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MediationConstant.EXTRA_ADN_NAME, TextUtils.isEmpty(c7299a.m30551t()) ? c7299a.m30547dt() : c7299a.m30551t());
                    jSONObject.put("mediation_rit", c7299a.m30545a());
                    jSONObject.put("ad_type", c7299a.m30554vf());
                    jSONObject.put("error_code", c7299a.m30548i());
                    jSONObject.put(MUSAppMonitor.ERROR_MSG, c7299a.m30555w());
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        c7303vf.f30742a = jSONArray.toString();
        return c7303vf;
    }
}
