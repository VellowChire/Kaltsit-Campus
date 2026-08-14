package com.byazt.p416ho;

import android.os.SystemClock;
import com.byazt.aka.C7006w;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8513vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p538nc.C9112h;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9117t;
import com.byazt.p538nc.C9121z;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.ho.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2054, 16})
public class C8141vf {
    /* JADX INFO: renamed from: vf */
    public static boolean m36749vf(C9709a c9709a) {
        if (c9709a == null) {
            return false;
        }
        int iM46577ab = c9709a.m46577ab();
        Map<String, Integer> mapM41493ls = C8155a.m36855a().m41493ls();
        if (mapM41493ls == null) {
            return false;
        }
        Integer num = mapM41493ls.get(String.valueOf(iM46577ab));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = mapM41493ls.get(BiddingConst.ADN_ID.OTHER);
        return num2 != null && num2.intValue() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36746a(C9709a c9709a) {
        if (c9709a == null) {
            return false;
        }
        int iM46577ab = c9709a.m46577ab();
        Map<String, Integer> mapM41537x = C8155a.m36855a().m41537x();
        if (mapM41537x == null) {
            return false;
        }
        Integer num = mapM41537x.get(String.valueOf(iM46577ab));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = mapM41537x.get(BiddingConst.ADN_ID.OTHER);
        return num2 != null && num2.intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x012a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x004f A[SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m36750vf(C10127a c10127a, List<Integer> list, Map<Integer, List<C9711fo>> map) {
        if (c10127a != null && c10127a.m49378p() != null) {
            String strMo49178c = c10127a.m49378p().mo49178c();
            if (list != null && list.size() != 0 && map != null && map.size() != 0) {
                for (Integer num : list) {
                    num.intValue();
                    List<C9711fo> list2 = map.get(num);
                    if (list2 != null && list2.size() != 0) {
                        for (C9711fo c9711fo : list2) {
                            if (c9711fo != null) {
                                if (c9711fo.m46683dt() && !C9121z.m42840vf().m42846t(strMo49178c, c9711fo.m46698jq())) {
                                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "adn 请求触发次数拦截............");
                                } else if (c9711fo.m46683dt() && !C9115l.m42801vf().m42807t(strMo49178c, c9711fo.m46698jq())) {
                                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "adn 请求触发时间间隔拦截............");
                                } else if (C9112h.m42763vf().m42767vf(strMo49178c, c9711fo.m46680cz())) {
                                    if (C9112h.m42763vf().m42764vf(strMo49178c, c9711fo.m46702lg(), c9711fo.m46698jq()) != null) {
                                        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "adn rit_level 请求触发了错误码拦截............");
                                    } else {
                                        m36747vf(c10127a, c9711fo, list2.size());
                                        if (!c10127a.m49390tn()) {
                                            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "回溯到了满足数量的广告.......有广告回调成功");
                                            return true;
                                        }
                                    }
                                } else if (C9117t.m42817vf().m42818vf(c9711fo.m46702lg(), c9711fo.m46698jq()) != null) {
                                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "adn 请求触发了错误码拦截............");
                                } else {
                                    m36747vf(c10127a, c9711fo, list2.size());
                                    if (!c10127a.m49390tn()) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (c10127a.m49412z().size() <= 0 && c10127a.m49371l().size() <= 0 && c10127a.m49366h().size() <= 0) {
                    return false;
                }
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "回溯到了广告.......有广告回调成功");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m36747vf(C10127a c10127a, C9711fo c9711fo, int i) {
        if (c10127a == null || c10127a.m49378p() == null || c9711fo == null) {
            return;
        }
        C10105a c10105aM49378p = c10127a.m49378p();
        String strMo49178c = c10105aM49378p.mo49178c();
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "----------总超时后尝试从复用池中查找广告：id:" + c9711fo.m46698jq() + "   loadSort:" + c9711fo.m46732ww() + "  showSort:" + c9711fo.m46719td() + "   adnName:" + c9711fo.m46702lg());
        String strM46698jq = c9711fo.m46698jq();
        if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(strMo49178c, strM46698jq, c10105aM49378p.mo49192i()) && C10954vf.m53508vf().m53524vf(strM46698jq, c10105aM49378p, true) == 3) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "----------可复用：id:" + c9711fo.m46698jq() + "   loadSort:" + c9711fo.m46732ww() + "  showSort:" + c9711fo.m46719td() + "   adnName:" + c9711fo.m46702lg());
            C10954vf.m53508vf().m53528vf(strMo49178c, strM46698jq, c9711fo, i);
            List<C11184mj> listM53526vf = C10954vf.m53508vf().m53526vf(strM46698jq, c10105aM49378p, c10105aM49378p.mo49192i());
            if (listM53526vf == null || listM53526vf.size() <= 0) {
                return;
            }
            int mediationRitReqType = listM53526vf.get(0).f51292vf.getMediationRitReqType(c10105aM49378p.mo49223vf());
            C10923w.m53303vf(c9711fo, c10105aM49378p, C10954vf.m53508vf().m53525vf(strM46698jq), !c10127a.m49408ww(), 4, i, 3, mediationRitReqType, null, -1L, c10127a.m49368i(), true, SystemClock.elapsedRealtime() - c10127a.m49409xj());
            C7006w.m26946vf(c10127a.m49386t(), c10127a.m49391vf(c9711fo), c10127a.m49409xj());
            ArrayList arrayList = new ArrayList();
            for (C11184mj c11184mj : listM53526vf) {
                c11184mj.f51292vf.setMediationRitReqType(3);
                c11184mj.f51292vf.setMediationRitReqTypeSrc(mediationRitReqType);
                c11184mj.f51292vf.setTimeoutFill(c10127a.m49368i());
                c11184mj.f51292vf.setIsCallback(true);
                m36748vf(strMo49178c, c11184mj.f51292vf, strM46698jq);
                arrayList.add(c11184mj.f51292vf);
            }
            C10923w.m53315vf(listM53526vf.get(0).f51292vf, 0, "adn cache命中", 0L, c10105aM49378p, i, arrayList.size(), 4, null, 0L, -1L);
            C7006w.m26946vf(c10127a.m49386t(), c10127a.m49346a(c9711fo), c10127a.m49409xj());
            C8513vf.m39017vf(c10127a, arrayList, true);
            AbstractC10288t abstractC10288t = arrayList.get(0);
            if (abstractC10288t.isPAd()) {
                c10127a.m49350a(arrayList);
                for (AbstractC10288t abstractC10288t2 : arrayList) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "复用池回溯成功...........回溯到了P层广告_当前P层广告缓存池数量：" + c10127a.m49412z().size() + ",slotId：" + abstractC10288t2.getAdNetworkSlotId() + ",广告类型：" + abstractC10288t2.getAdNetWorkName() + ",loadSort=" + abstractC10288t2.getLoadSort() + ",showSort=" + abstractC10288t2.getShowSort() + ",CPM=" + abstractC10288t2.getCpm());
                }
                return;
            }
            if (abstractC10288t.isNormalAd()) {
                c10127a.m49350a(arrayList);
                for (AbstractC10288t abstractC10288t3 : arrayList) {
                    C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "复用池回溯成功...........回溯到了普通层广告_当前普通广告缓存池数量：" + c10127a.m49371l().size() + ",slotId：" + abstractC10288t3.getAdNetworkSlotId() + ",广告类型：" + abstractC10288t3.getAdNetWorkName() + ",loadSort=" + abstractC10288t3.getLoadSort() + ",showSort=" + abstractC10288t3.getShowSort() + ",CPM=" + abstractC10288t3.getCpm());
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m36748vf(String str, AbstractC10288t abstractC10288t, String str2) {
        C9711fo c9711foM53520i = C10954vf.m53508vf().m53520i(str, str2);
        if (abstractC10288t == null || c9711foM53520i == null) {
            return;
        }
        abstractC10288t.setLoadSort(c9711foM53520i.m46732ww());
        abstractC10288t.setShowSort(c9711foM53520i.m46719td());
        abstractC10288t.setExchangeRate(c9711foM53520i.m46694h());
        abstractC10288t.setDiscount(c9711foM53520i.m46710p());
        abstractC10288t.setAdNetworkSlotType(c9711foM53520i.m46720tn());
        abstractC10288t.setCpm(c9711foM53520i.m46684e());
        abstractC10288t.setSubAdType(c9711foM53520i.m46729w());
    }
}
