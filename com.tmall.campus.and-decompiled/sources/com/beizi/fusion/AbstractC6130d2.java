package com.beizi.fusion;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.d2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6130d2 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: a */
    public static List m20518a(AdSpacesBean.ComponentBean componentBean, List list, String str) {
        String content;
        ArrayList arrayList = new ArrayList();
        if (componentBean != null && list != null && list.size() != 0 && (content = componentBean.getContent()) != null) {
            switch (content) {
                case "random":
                    m20520a(componentBean, arrayList);
                    break;
                case "fail":
                    m20521a(componentBean, list, str, arrayList, "280.500");
                    return arrayList;
                case "show":
                    m20521a(componentBean, list, str, arrayList, "280.300");
                    return arrayList;
                case "click":
                    m20521a(componentBean, list, str, arrayList, "290.300");
                    return arrayList;
                case "request":
                    m20521a(componentBean, list, str, arrayList, "200.000");
                    return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m20525b(List list, int i) {
        boolean z;
        if (list == null) {
            return false;
        }
        if (list.size() == 0) {
            AbstractC6396mh.m23009b("BeiZis", "enter rulesBeanList.size() == 0");
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (m20523a((AdSpacesBean.RulesBean) list.get(i2), i)) {
                return true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public static int m20526c(String str) {
        String strM20524b;
        if (str == null || (strM20524b = m20524b(str)) == null) {
            return -1;
        }
        return Integer.parseInt(strM20524b);
    }

    /* JADX INFO: renamed from: b */
    public static String m20524b(String str) {
        if (str == null) {
            return null;
        }
        if (!AbstractC6558ro.m24331b().equalsIgnoreCase(str) && !"BEIZI".equalsIgnoreCase(str)) {
            if (str.equals("ADSCOPE")) {
                return "8888";
            }
            return null;
        }
        return BeiZiBiddingConstant.Adn.ADN_BZ;
    }

    /* JADX INFO: renamed from: a */
    private static void m20521a(AdSpacesBean.ComponentBean componentBean, List list, String str, List list2, String str2) {
        AbstractC6396mh.m23009b("BeiZis", "enter handleSpaceStrategyByEvent eventCode = " + str2);
        List<AdSpacesBean.ForwardBean> forward = componentBean.getForward();
        if (forward == null || forward.size() <= 0) {
            return;
        }
        int iM22700a = AbstractC6359l8.m22700a(str, str2);
        if (!str2.equalsIgnoreCase("200.000")) {
            iM22700a++;
        }
        for (int i = 0; i < forward.size(); i++) {
            AdSpacesBean.ForwardBean forwardBean = forward.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                AdSpacesBean.BuyerBean buyerBean = (AdSpacesBean.BuyerBean) list.get(i2);
                if (buyerBean.getId() != null && buyerBean.getId().equalsIgnoreCase(forwardBean.getBuyerId()) && buyerBean.getBuyerSpaceUuId() != null && buyerBean.getBuyerSpaceUuId().equalsIgnoreCase(forwardBean.getBuyerSpaceUuId())) {
                    AbstractC6396mh.m23009b("BeiZis", forwardBean.getBuyerId() + " handleSpaceRequestStrategy buyerBean match");
                    if (m20525b(forwardBean.getRules(), iM22700a)) {
                        AbstractC6396mh.m23009b("BeiZis", forwardBean.getBuyerId() + " enter rulesMatch");
                        list2.add(forwardBean);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20520a(AdSpacesBean.ComponentBean componentBean, List list) {
        List<AdSpacesBean.ForwardBean> forward = componentBean.getForward();
        int iRandom = (int) ((Math.random() * 100.0d) + 1.0d);
        AbstractC6396mh.m23008a("BeiZis", "AdForward random:" + iRandom);
        if (forward == null || forward.size() <= 0) {
            return;
        }
        int size = forward.size();
        for (int i = 0; i < size; i++) {
            AdSpacesBean.ForwardBean forwardBean = forward.get(i);
            List<AdSpacesBean.RulesBean> rules = forwardBean.getRules();
            if (rules != null && rules.size() > 0) {
                int size2 = rules.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Integer[] results = rules.get(i2).getResults();
                    if (results != null && results.length >= 2) {
                        int iIntValue = results[0].intValue();
                        int iIntValue2 = results[1].intValue();
                        if (iIntValue <= iRandom && iRandom <= iIntValue2) {
                            list.add(forwardBean);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m20523a(AdSpacesBean.RulesBean rulesBean, int i) {
        boolean z = false;
        if (rulesBean == null) {
            return false;
        }
        try {
            String strReplace = rulesBean.getFormula().replace("x", i + "");
            int iM21085a = AbstractC6176el.m21085a(strReplace);
            Integer[] results = rulesBean.getResults();
            AbstractC6396mh.m23009b("BeiZis", "formulaOrig = " + strReplace + ",isOneRuleMatch holderNum = " + i);
            if (results != null && results.length >= 2) {
                AbstractC6396mh.m23009b("BeiZis", "formulaResult = " + iM21085a + ",results[0] = " + results[0] + ",results[1] = " + results[1]);
                if (iM21085a >= results[0].intValue() && iM21085a <= results[1].intValue()) {
                    z = true;
                }
            }
            return rulesBean.getRules() != null ? m20525b(rulesBean.getRules(), i) & z : z;
        } catch (Exception unused) {
            AbstractC6396mh.m23009b("BeiZis", "execute formula error!");
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20519a(Context context, long j, AdSpacesBean.FilterBean filterBean, C6371lk c6371lk, String str, String str2, String str3, InterfaceC6452o1 interfaceC6452o1) {
        boolean z;
        boolean z2;
        boolean z3;
        if (c6371lk != null) {
            AbstractC6396mh.m23008a("BeiZis", "channel = " + str2 + ",observer.mPlatformFilterStatus.getStatus() = " + c6371lk.f25005d.m24359a() + ",observer.mChannelFilterStatus.getStatus(channelId) = " + c6371lk.f25007f.m24360a(str2));
        }
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (c6371lk != null) {
            boolean zM22708a = true;
            if (c6371lk.f25005d.m24359a() == 1 || c6371lk.f25007f.m24360a(str2) == 2) {
                if (filterBean != null) {
                    List<String> privilege = filterBean.getPrivilege();
                    boolean zM20522a = (privilege == null || privilege.size() <= 0) ? true : m20522a(context, privilege);
                    z3 = false;
                    z2 = j > ((long) filterBean.getMinAdLoadTime());
                    try {
                        zM22708a = AbstractC6359l8.m22708a(filterBean.getFrequency(), str, m20516a(str2), str3);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    boolean z4 = zM22708a;
                    zM22708a = zM20522a;
                    z = z4;
                } else {
                    if (!zIsEmpty) {
                        c6371lk.f25007f.m24362a(str2, 3);
                    } else {
                        c6371lk.f25005d.m24361a(2);
                    }
                    z = true;
                    z2 = true;
                    z3 = true;
                }
                if (!zM22708a) {
                    if (!zIsEmpty) {
                        c6371lk.f25007f.m24362a(str2, 5);
                    } else {
                        c6371lk.f25005d.m24361a(4);
                    }
                }
                if (!z2) {
                    if (!zIsEmpty) {
                        c6371lk.f25007f.m24362a(str2, 6);
                    } else {
                        c6371lk.f25005d.m24361a(5);
                    }
                }
                if (!z) {
                    if (!zIsEmpty) {
                        c6371lk.f25007f.m24362a(str2, 7);
                    } else {
                        c6371lk.f25005d.m24361a(6);
                    }
                }
                if (!z3 && zM22708a && z2 && z) {
                    if (!zIsEmpty) {
                        c6371lk.f25007f.m24362a(str2, 3);
                        return;
                    } else {
                        c6371lk.f25005d.m24361a(2);
                        return;
                    }
                }
                return;
            }
        }
        if (c6371lk != null) {
            if (!zIsEmpty) {
                c6371lk.f25007f.m24362a(str2, -2);
                return;
            } else {
                c6371lk.f25005d.m24361a(-2);
                return;
            }
        }
        if (interfaceC6452o1 == null || !zIsEmpty) {
            return;
        }
        interfaceC6452o1.mo23241a("status not PlatformFilterStatus.kPlatformFilterStatusBegin");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m20522a(Context context, List list) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (-1 == packageManager.checkPermission(str, packageName)) {
                Log.d("lance", "required permission not granted . permission = " + str);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static AdSpacesBean.BuyerBean m20515a(String str, List list, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("buyerBeans != null ? ");
        sb.append(list != null);
        AbstractC6396mh.m23009b("BeiZis", sb.toString());
        if (list != null) {
            AbstractC6396mh.m23009b("BeiZis", "buyerBeans.size() = " + list.size());
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            AdSpacesBean.BuyerBean buyerBean = (AdSpacesBean.BuyerBean) list.get(i);
            AbstractC6396mh.m23009b("BeiZis", "AdBuyer buyerBean.getUuid() = " + buyerBean.getBuyerSpaceUuId());
            if (buyerBean.getId() != null && buyerBean.getId().equals(str) && str2 != null && str2.equalsIgnoreCase(buyerBean.getBuyerSpaceUuId())) {
                return buyerBean;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m20517a(List list, int i) {
        Integer[] results;
        if (list == null) {
            return null;
        }
        try {
            if (list.size() == 0) {
                return null;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                AdSpacesBean.BuyerBean.RenderRulesBean renderRulesBean = (AdSpacesBean.BuyerBean.RenderRulesBean) list.get(i2);
                if (renderRulesBean != null && (results = renderRulesBean.getResults()) != null && results.length >= 2 && i >= results[0].intValue() && i <= results[1].intValue()) {
                    String type = renderRulesBean.getType();
                    AbstractC6396mh.m23009b("BeiZis", "type = " + type + ";holderNum:" + i);
                    return type;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m20516a(String str) {
        AbstractC6396mh.m23008a("BeiZis", "enter convertSelfChannel buyerId = " + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AbstractC6558ro.m24331b().equals(str) ? "BEIZI" : str;
    }
}
