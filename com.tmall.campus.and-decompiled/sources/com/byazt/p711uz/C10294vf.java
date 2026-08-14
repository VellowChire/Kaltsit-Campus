package com.byazt.p711uz;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p822zs.C11184mj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.uz.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2105, 16})
public class C10294vf {

    /* JADX INFO: renamed from: t */
    public static final List<String> f46825t;

    /* JADX INFO: renamed from: vf */
    public final Map<String, Integer> f46827vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> f46826a = new HashMap();

    static {
        ArrayList arrayList = new ArrayList();
        f46825t = arrayList;
        arrayList.add("gdt");
        arrayList.add("baidu");
        arrayList.add("ks");
        arrayList.add(MediationConstant.ADN_PANGLE);
        arrayList.add("sigmob");
        arrayList.add("gromoreExtra");
    }

    /* JADX INFO: renamed from: vf */
    public void m50342vf(String str, String str2, int i) {
        this.f46827vf.put(str + "_" + str2, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: vf */
    public int m50341vf(String str, String str2) {
        Integer num = this.f46827vf.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1800000;
    }

    /* JADX INFO: renamed from: a */
    public void m50339a(String str, String str2, int i) {
        this.f46826a.put(str + "_" + str2, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public int m50338a(String str, String str2) {
        Integer num = this.f46826a.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public int m50340vf(C11184mj c11184mj, C10105a c10105a, C10105a c10105a2, String str) {
        if (c11184mj == null || c11184mj.f51292vf == null) {
            return 4;
        }
        String strMo49178c = c10105a2 != null ? c10105a2.mo49178c() : "";
        String adNetWorkName = c11184mj.f51292vf.getAdNetWorkName();
        String adNetworkSlotId = c11184mj.f51292vf.getAdNetworkSlotId();
        Integer numIsReadyStatus = c11184mj.f51292vf.isReadyStatus();
        if (numIsReadyStatus.intValue() == 1) {
            if (c11184mj.f51292vf.isHasShown()) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":广告已show过 ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
                return 7;
            }
            if (m50343vf(strMo49178c, c11184mj.f51292vf)) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":广告过期了(M配置) ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
                return 2;
            }
            if (!m50336vf(c10105a, c10105a2, c11184mj.f51292vf)) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":AdSlot不符合 ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
                return 6;
            }
            C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":复用成功：---" + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
            return -1;
        }
        if (c11184mj.f51292vf.isHasShown()) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":广告已show过 ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
            return 7;
        }
        if (numIsReadyStatus.intValue() == 3) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":广告过期了(adn api) ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
            return 1;
        }
        if (numIsReadyStatus.intValue() == 4) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":isReady是false ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
            return 5;
        }
        if (!m50336vf(c10105a, c10105a2, c11184mj.f51292vf)) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":AdSlot不符合 ---: " + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
            return 6;
        }
        C8651a.m40009vf(MediationConstant.TAG, "--==-- " + str + ":复用成功：---" + adNetWorkName + ", adSlotId: " + adNetworkSlotId);
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public final boolean m50343vf(String str, AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null || abstractC10288t.hasDestroyed()) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告已经destroy了，视为过期 ------");
            return true;
        }
        boolean z = SystemClock.elapsedRealtime() > abstractC10288t.getFillTime() + ((long) m50341vf(str, abstractC10288t.getAdNetworkSlotId()));
        C8651a.m40009vf(MediationConstant.TAG, "--==-- 使用了配置的过期时间进行判断 ------");
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50336vf(C10105a c10105a, C10105a c10105a2, AbstractC10288t abstractC10288t) {
        if (c10105a == null || c10105a2 == null) {
            C8651a.m40009vf("TMe", "--==-- adSlot = null, a1: " + c10105a + ", a2: " + c10105a2);
            return false;
        }
        if (c10105a.mo49190gn() != c10105a2.mo49190gn()) {
            C8651a.m40009vf("TMe", "--==-- orientation, a1: " + c10105a.mo49190gn() + ", a2: " + c10105a2.mo49190gn());
            return false;
        }
        if (c10105a.mo49206n() != c10105a2.mo49206n()) {
            C8651a.m40009vf("TMe", "--==-- isMuted, a1: " + c10105a.mo49206n() + ", a2: " + c10105a2.mo49206n());
            return false;
        }
        if (c10105a.mo49179cp() != c10105a2.mo49179cp()) {
            C8651a.m40009vf("TMe", "--==-- ImgWidth, a1: " + c10105a.mo49179cp() + ", a2: " + c10105a2.mo49179cp());
            return false;
        }
        if (c10105a.mo49210p() != c10105a2.mo49210p()) {
            C8651a.m40009vf("TMe", "--==-- ImgHeight, a1: " + c10105a.mo49210p() + ", a2: " + c10105a2.mo49210p());
            return false;
        }
        if (c10105a.mo49232ww() != null && c10105a2.mo49232ww() != null) {
            if (!c10105a.mo49232ww().equals(c10105a2.mo49232ww())) {
                C8651a.m40009vf("TMe", "--==-- rewardName, a1: " + c10105a.mo49232ww() + ", a2: " + c10105a2.mo49232ww());
                return false;
            }
        } else if (c10105a.mo49232ww() != null || c10105a2.mo49232ww() != null) {
            C8651a.m40009vf("TMe", "--==-- rewardName=null, a1: " + c10105a.mo49232ww() + ", a2: " + c10105a2.mo49232ww());
            return false;
        }
        if (c10105a.mo49220td() != c10105a2.mo49220td()) {
            C8651a.m40009vf("TMe", "--==-- rewardAmount, a1: " + c10105a.mo49220td() + ", a2: " + c10105a2.mo49220td());
            return false;
        }
        if (c10105a.mo49202mg() != null && c10105a2.mo49202mg() != null) {
            if (!c10105a.mo49202mg().equals(c10105a2.mo49202mg())) {
                C8651a.m40009vf("TMe", "--==-- reward, userId, a1: " + c10105a.mo49202mg() + ", a2: " + c10105a2.mo49202mg());
                return false;
            }
        } else if (c10105a.mo49202mg() != null || c10105a2.mo49202mg() != null) {
            C8651a.m40009vf("TMe", "--==-- reward, userId=null, a1: " + c10105a.mo49202mg() + ", a2: " + c10105a2.mo49202mg());
            return false;
        }
        if (c10105a.mo49233xj() != null && c10105a2.mo49233xj() != null) {
            if (m50337vf(c10105a.mo49233xj(), c10105a2.mo49233xj())) {
                return true;
            }
            C8651a.m40009vf("TMe", "--==-- customData, a1: " + c10105a.mo49233xj().toString() + ", a2: " + c10105a2.mo49233xj().toString());
            return false;
        }
        if (c10105a.mo49233xj() == null && c10105a2.mo49233xj() == null) {
            return true;
        }
        C8651a.m40009vf("TMe", "--==-- customData=null, a1: " + c10105a.mo49233xj() + ", a2: " + c10105a2.mo49233xj());
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50337vf(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null) {
            return false;
        }
        for (String str : f46825t) {
            if (!TextUtils.isEmpty(str)) {
                Object obj = map.get(str);
                String str2 = obj instanceof String ? (String) obj : null;
                Object obj2 = map2.get(str);
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null || str3 != null) {
                    if (!TextUtils.equals(str2, str3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
