package com.byazt.p457je;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.anythink.core.api.ATAdConst;
import com.byazt.evl.C7715vf;
import com.byazt.hpr.C8149vf;
import com.byazt.p332dr.C7547dt;
import com.byazt.p332dr.C7548t;
import com.byazt.p380fy.C7916a;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p517md.C8908t;
import com.byazt.p551nt.C9250yz;
import com.byazt.p567om.C9318vf;
import com.byazt.p622rc.C9712g;
import com.byazt.p622rc.C9716vf;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p740wg.C10442vf;
import com.byazt.vog.C10350t;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.je.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 15})
public class C8512t {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC8873vf m39011vf(C9885a c9885a, C10105a c10105a, InterfaceC8867a interfaceC8867a) {
        C9716vf c9716vfM50569vf;
        C10442vf c10442vfM50974vf;
        if (c9885a == null || c10105a == null) {
            return null;
        }
        c9885a.m47783vf(m39012vf(c10105a, c9885a));
        c9885a.m47748a(c10105a.mo49178c());
        if (!c9885a.m47757fo()) {
            if (c9885a.m47792z()) {
                return C7547dt.m32227vf(c9885a, interfaceC8867a);
            }
            if (C8908t.m41603vf(c9885a.m47790y())) {
                return new C7548t(interfaceC8867a);
            }
            return null;
        }
        C7916a.m35058vf(C8155a.getContext(), c9885a.m47763ju());
        if (C9318vf.m44026vf(c9885a.m47763ju()) == null || (c9716vfM50569vf = C10350t.m50560vf().m50569vf(c9885a.m47763ju())) == null || c9716vfM50569vf.m46778dt() == null || (c10442vfM50974vf = c9716vfM50569vf.m46778dt().m50974vf(c9885a.m47788ww(), c9885a.m47765lg())) == null || !m39015vf(c10442vfM50974vf)) {
            return null;
        }
        return C7547dt.m32228vf(c10442vfM50974vf.m50977vf(), c9885a, interfaceC8867a);
    }

    /* JADX INFO: renamed from: vf */
    public static String m39012vf(C10105a c10105a, C9885a c9885a) {
        if (c10105a == null || c9885a == null) {
            return null;
        }
        String strMo49223vf = TextUtils.isEmpty(c10105a.mo49223vf()) ? null : c10105a.mo49223vf();
        if (TextUtils.isEmpty(c9885a.m47764l())) {
            return strMo49223vf;
        }
        return (strMo49223vf + "_") + c9885a.m47764l();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m39015vf(C10442vf c10442vf) {
        if (c10442vf == null) {
            return false;
        }
        Function<SparseArray<Object>, Object> functionM36830w = C8149vf.m36815vf().m36830w();
        if (functionM36830w != null) {
            if (!TextUtils.isEmpty(c10442vf.m50977vf())) {
                C7715vf c7715vfM33669vf = C7715vf.m33669vf();
                c7715vfM33669vf.m33678vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, c10442vf.m50977vf());
                C8651a.m40000a("TMe", "custom className is " + c10442vf.m50977vf());
                c7715vfM33669vf.m33676vf(-99999987, 8229);
                c7715vfM33669vf.m33677vf(-99999985, Boolean.class);
                return ((Boolean) functionM36830w.apply(c7715vfM33669vf.m33673a().sparseArray())).booleanValue();
            }
            C8651a.m40000a("TMe", "custom className is empty");
        } else {
            C8651a.m40000a(MediationConstant.TAG, "load ad check custom name class loader is null ");
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> m39013vf(C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (c9885a != null && c10105a != null) {
            C9716vf c9716vfM41519vf = C8155a.m36855a().m41519vf(c9885a.m47763ju());
            if (c9716vfM41519vf != null) {
                concurrentHashMap.put("tt_ad_network_config_appid", c9716vfM41519vf.m46777a());
                concurrentHashMap.put("tt_ad_network_config_appKey", c9716vfM41519vf.m46780t());
            }
            concurrentHashMap.put("tt_ad_origin_type", Integer.valueOf(c9885a.m47760h()));
            concurrentHashMap.put("tt_ad_sub_type", Integer.valueOf(c9885a.m47765lg()));
            Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
            if (mapMo49233xj != null && mapMo49233xj.size() > 0) {
                for (Map.Entry<String, Object> entry : mapMo49233xj.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        concurrentHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            int iMo49179cp = c10105a.mo49179cp();
            int iMo49210p = c10105a.mo49210p();
            if (iMo49179cp < 0) {
                iMo49179cp = 0;
            }
            if (iMo49210p < 0) {
                iMo49210p = 0;
            }
            concurrentHashMap.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, Integer.valueOf(iMo49210p));
            concurrentHashMap.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, Integer.valueOf(iMo49179cp));
            concurrentHashMap.put("ad_type", Integer.valueOf(c10105a.mo49221tn()));
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    if (entry2.getKey() != null && entry2.getValue() != null) {
                        concurrentHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: vf */
    public static void m39014vf(AbstractC10288t abstractC10288t, C10105a c10105a, C9885a c9885a, C9712g c9712g, String str) {
        if (abstractC10288t == null || c9885a == null || c10105a == null) {
            return;
        }
        if ((c9885a.m47779tn() == 0 || c9885a.m47779tn() == 100) && c9885a.m47791yz() != 0.0d) {
            abstractC10288t.setCpm(c9885a.m47791yz());
        }
        if (c9885a.m47770p()) {
            abstractC10288t.setServerBiddingShowCpm(c9885a.m47766mg());
            abstractC10288t.setServerBiddingLoadCpm(c9885a.m47759gn());
            if (c9885a.m47768n() != null) {
                abstractC10288t.setAid(c9885a.m47768n().m46802t());
                abstractC10288t.setAdExtra(c9885a.m47768n().m46792dt());
                abstractC10288t.setWinCallback(c9885a.m47768n().m46810y());
                abstractC10288t.setFailCallback(c9885a.m47768n().m46796g());
                abstractC10288t.setPricingType(c9885a.m47768n().m46804vf());
            }
        }
        abstractC10288t.setAdNetworkSlotType(c9885a.m47779tn());
        abstractC10288t.setLoadSort(c9885a.m47751c());
        abstractC10288t.setShowSort(c9885a.m47769ot());
        if (str == null) {
            str = "";
        }
        abstractC10288t.setSdkVersion(str);
        abstractC10288t.setAdNetWorkName(c9885a.m47763ju());
        abstractC10288t.setCustomAdNetWorkName(c9885a.m47790y() != null ? c9885a.m47790y().m46713qa() : "");
        abstractC10288t.setExchangeRate(c9885a.m47774r());
        abstractC10288t.setDiscount(c9885a.m47790y() != null ? c9885a.m47790y().m46710p() : null);
        abstractC10288t.setFillTime(SystemClock.elapsedRealtime());
        abstractC10288t.setAdNetworkSlotId(c9885a.m47764l());
        abstractC10288t.setRit(c9885a.mo47746a());
        abstractC10288t.setSdkNum(C10289vf.m50328a(c9885a.m47763ju()));
        abstractC10288t.setMediationRitReqTypeFromRealReq(c9885a.m47767mj());
        abstractC10288t.setMediationRitReqTypeSrcFromRealReq(c9885a.m47787w());
        abstractC10288t.setLinkIdFromRealReq(c10105a.mo49223vf());
        abstractC10288t.setMediationRitReqType(c9885a.m47767mj());
        abstractC10288t.setMediationRitReqTypeSrc(c9885a.m47787w());
        abstractC10288t.setOriginType(c9885a.m47760h());
        abstractC10288t.setSubAdType(c9885a.m47765lg());
        abstractC10288t.setAdType(c10105a.mo49221tn());
        abstractC10288t.setIfReuseAds(c9885a.m47775s());
        abstractC10288t.setIsRefresh(c9885a.m47778td());
        C9250yz.m43640vf(abstractC10288t, c9885a.m47790y(), c10105a, false);
        if (c9712g != null) {
            int i = c9712g.f43692a;
            abstractC10288t.putEventParam("if_test", Integer.valueOf(i == 1 ? i : 0));
            abstractC10288t.putEventParam("server_bidding_extra", c9712g.f43696vf);
            int mediationRitReqType = abstractC10288t.getMediationRitReqType(c10105a.mo49223vf());
            if (mediationRitReqType == 1 || mediationRitReqType == 2) {
                abstractC10288t.setTimeoutFill(c9712g.f43694i);
            }
        }
        if (c9885a.m47768n() != null && c9885a.m47768n() != null) {
            abstractC10288t.putExtraMsg("extra_data_and_no_parse", c9885a.m47768n().m46789a());
        }
        abstractC10288t.setLoadByDexPl(c9885a.m47750ab());
    }
}
