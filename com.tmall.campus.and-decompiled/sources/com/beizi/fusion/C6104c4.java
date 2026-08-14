package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.c4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6104c4 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f23341U;

    /* JADX INFO: renamed from: V */
    private String f23342V;

    /* JADX INFO: renamed from: W */
    private long f23343W;

    /* JADX INFO: renamed from: X */
    private long f23344X;

    /* JADX INFO: renamed from: Y */
    private C6088bg f23345Y;

    /* JADX INFO: renamed from: Z */
    protected String f23346Z = null;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f23347a0;

    /* JADX INFO: renamed from: b0 */
    private int f23348b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f23349c0;

    /* JADX INFO: renamed from: d0 */
    private long f23350d0;

    public C6104c4(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f23341U = context;
        this.f23342V = str;
        this.f23343W = j;
        this.f23344X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m20336N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f23347a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f23347a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f23341U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f23348b0 && random != 100) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m20338O0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            this.f23739d.m23251b(mo20402x(), (View) null);
            return;
        }
        if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m20340P0() {
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule = this.f23740e.getEulerAngleRule();
        if (eulerAngleRule == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBeanM20352a = m20352a(eulerAngleRule.getOrderData(), this.f23345Y.m22501c());
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule2 = (orderDataEulerAngleViewBeanM20352a == null || orderDataEulerAngleViewBeanM20352a.getEulerAngleRule() == null) ? null : orderDataEulerAngleViewBeanM20352a.getEulerAngleRule();
        if (eulerAngleRule2 != null) {
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setEulerAngleUuid(eulerAngleRule2.getEulerAngleUuid());
                m20822I0();
                return;
            }
            return;
        }
        EventBean eventBean2 = this.f23737b;
        if (eventBean2 != null) {
            eventBean2.setEulerAngleUuid(eulerAngleRule.getEulerAngleUuid());
            m20822I0();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m20342Q0() {
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick = this.f23740e.getFullScreenClick();
        if (fullScreenClick == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBeanM20360b = m20360b(fullScreenClick.getOrderData(), this.f23345Y.m22501c());
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick2 = (orderDataFullScreenClickBeanM20360b == null || orderDataFullScreenClickBeanM20360b.getFullScreenClick() == null) ? null : orderDataFullScreenClickBeanM20360b.getFullScreenClick();
        if (fullScreenClick2 != null) {
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setFullScreenClickUuid(fullScreenClick2.getFullScreenClickUuid());
                m20822I0();
                return;
            }
            return;
        }
        EventBean eventBean2 = this.f23737b;
        if (eventBean2 != null) {
            eventBean2.setFullScreenClickUuid(fullScreenClick.getFullScreenClickUuid());
            m20822I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public void m20344R0() {
        m20345S0();
        m20342Q0();
        m20347U0();
        m20346T0();
        m20340P0();
    }

    /* JADX INFO: renamed from: S0 */
    private void m20345S0() {
        AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView = this.f23740e.getRegionalClickView();
        if (regionalClickView == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBeanM20363c = m20363c(regionalClickView.getOrderData(), this.f23345Y.m22501c());
        AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView2 = (orderDataRegionalClickViewBeanM20363c == null || orderDataRegionalClickViewBeanM20363c.getRegionalClickView() == null) ? null : orderDataRegionalClickViewBeanM20363c.getRegionalClickView();
        if (regionalClickView2 != null) {
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setRegionalClickUuid(regionalClickView2.getRegionalClickUuid());
                m20822I0();
                return;
            }
            return;
        }
        EventBean eventBean2 = this.f23737b;
        if (eventBean2 != null) {
            eventBean2.setRegionalClickUuid(regionalClickView.getRegionalClickUuid());
            m20822I0();
        }
    }

    /* JADX INFO: renamed from: T0 */
    private void m20346T0() {
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClick = this.f23740e.getScrollClick();
        if (scrollClick == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBeanM20364d = m20364d(scrollClick.getOrderData(), this.f23345Y.m22501c());
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClick2 = (orderDataScrollViewOrderBeanM20364d == null || orderDataScrollViewOrderBeanM20364d.getScrollClick() == null) ? null : orderDataScrollViewOrderBeanM20364d.getScrollClick();
        if (scrollClick2 != null) {
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setScrollClickUuid(scrollClick2.getScrollClickUuid());
                m20822I0();
                return;
            }
            return;
        }
        EventBean eventBean2 = this.f23737b;
        if (eventBean2 != null) {
            eventBean2.setScrollClickUuid(scrollClick.getScrollClickUuid());
            m20822I0();
        }
    }

    /* JADX INFO: renamed from: U0 */
    private void m20347U0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        if (shakeView == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM20366e = m20366e(shakeView.getOrderData(), this.f23345Y.m22501c());
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView2 = (orderDataShakeViewBeanM20366e == null || orderDataShakeViewBeanM20366e.getShakeView() == null) ? null : orderDataShakeViewBeanM20366e.getShakeView();
        if (shakeView2 != null) {
            EventBean eventBean = this.f23737b;
            if (eventBean != null) {
                eventBean.setShakeViewUuid(shakeView2.getShakeViewUuid());
                m20822I0();
                return;
            }
            return;
        }
        EventBean eventBean2 = this.f23737b;
        if (eventBean2 != null) {
            eventBean2.setShakeViewUuid(shakeView.getShakeViewUuid());
            m20822I0();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6088bg c6088bg = new C6088bg(this.f23341U, false);
        this.f23345Y = c6088bg;
        c6088bg.m22494a(this.f23744i);
        this.f23345Y.m22493a(this.f23740e);
        this.f23345Y.m20141a(new a());
        this.f23345Y.m22500b(true);
        try {
            this.f23345Y.m22492a(this.f23737b.m86984clone());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f23345Y.m22490a((int) this.f23343W);
        this.f23345Y.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f23345Y.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f23345Y.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f23345Y.m22503c(abstractC6426n32.m23276y());
            this.f23345Y.m22505d(this.f23739d.m23274v());
        }
        this.f23345Y.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f23725J = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
     */
    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo20390B0() {
        if (this.f23739d == null) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        this.f23346Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f23347a0 = filter.getUniteControl();
        }
        this.f23348b0 = AbstractC6555rl.m24189b(100);
        if (!m20336N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f23724I = true;
                int i = 0;
                while (true) {
                    if (i >= callBackStrategy.size()) {
                        break;
                    }
                    AdSpacesBean.CallBackStrategyBean callBackStrategyBean = callBackStrategy.get(i);
                    if ("290.300".equalsIgnoreCase(callBackStrategyBean.getEventCode())) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f23341U, this.f23743h);
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f23344X);
        long j = this.f23344X;
        if (j > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, j);
            return;
        }
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null || abstractC6426n3.m23266n() >= 1 || this.f23739d.m23277z() == 2) {
            return;
        }
        mo20389A0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6088bg c6088bg = this.f23345Y;
        if (c6088bg == null) {
            return false;
        }
        return c6088bg.m22523v();
    }

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean m20363c(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBean = (AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean) it.next();
                List<String> orderList = orderDataRegionalClickViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataRegionalClickViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean m20364d(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBean = (AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean) it.next();
                List<String> orderList = orderDataScrollViewOrderBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataScrollViewOrderBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m20366e(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBean = (AdSpacesBean.BuyerBean.OrderDataShakeViewBean) it.next();
                List<String> orderList = orderDataShakeViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataShakeViewBean;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        C6088bg c6088bg = this.f23345Y;
        if (c6088bg != null) {
            c6088bg.m22489a();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6088bg c6088bg = this.f23345Y;
        if (c6088bg == null) {
            return null;
        }
        return c6088bg.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6088bg c6088bg = this.f23345Y;
        if (c6088bg == null) {
            return null;
        }
        return c6088bg.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6088bg c6088bg = this.f23345Y;
        if (c6088bg == null) {
            return null;
        }
        return c6088bg.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        C6088bg c6088bg;
        if (m20826L() && (c6088bg = this.f23345Y) != null && c6088bg.m22521t()) {
            m20819G0();
        }
    }

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean m20360b(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBean = (AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean) it.next();
                List<String> orderList = orderDataFullScreenClickBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataFullScreenClickBean;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6088bg c6088bg = this.f23345Y;
            if (c6088bg == null) {
                return;
            }
            c6088bg.m22495a(map);
            if (map.containsKey("winPrice") && (obj3 = map.get("winPrice")) != null && (obj3 instanceof String)) {
                String str = (String) obj3;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setWinPrice(str);
                }
            }
            if (map.containsKey("adnId") && (obj2 = map.get("adnId")) != null && (obj2 instanceof String)) {
                String str2 = (String) obj2;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setAdnId(str2);
                }
            }
            if (map.containsKey("lossReason") && (obj = map.get("lossReason")) != null && (obj instanceof String)) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setLossReason(str3);
                }
            }
            m20822I0();
            m20890s0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: d */
    public void mo20395d(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        try {
            C6088bg c6088bg = this.f23345Y;
            if (c6088bg == null) {
                return;
            }
            c6088bg.m22499b(map);
            if (map.containsKey("winPrice") && (obj4 = map.get("winPrice")) != null && (obj4 instanceof String)) {
                String str = (String) obj4;
                if (!TextUtils.isEmpty(str)) {
                    this.f23737b.setWinPrice(str);
                }
            }
            if (map.containsKey("adnId") && (obj3 = map.get("adnId")) != null && (obj3 instanceof String)) {
                String str2 = (String) obj3;
                if (!TextUtils.isEmpty(str2)) {
                    this.f23737b.setAdnId(str2);
                }
            }
            if (map.containsKey("highestLossPrice") && (obj2 = map.get("highestLossPrice")) != null && (obj2 instanceof String)) {
                String str3 = (String) obj2;
                if (!TextUtils.isEmpty(str3)) {
                    this.f23737b.setHighestLossPrice(str3);
                }
            }
            if (map.containsKey("auctionExt") && (obj = map.get("auctionExt")) != null && (obj instanceof String)) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    this.f23737b.setSecondPrice(str4);
                }
            }
            m20822I0();
            m20892t0();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20393a(Activity activity) {
        Log.d("BeiZis", mo20402x() + " out make show ad");
        try {
            if (!m20336N0()) {
                m20854a(String.valueOf(10170), 10170);
                return;
            }
            C6088bg c6088bg = this.f23345Y;
            if (c6088bg == null || !c6088bg.m22521t()) {
                return;
            }
            this.f23345Y.m20140a(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.c4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6480p1 {
        public a() {
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo20404a() {
            super.mo20404a();
            Log.d("BeiZis", "showBeiZiInterstitialAd onAdClick()");
            if (C6104c4.this.f23724I && C6104c4.this.f23740e != null) {
                C6104c4.this.f23737b.setCallBackStrategyUuid(C6104c4.this.f23740e.getCallBackStrategyUuid());
                C6104c4.this.m20822I0();
            }
            C6104c4.this.m20856a0();
            if (C6104c4.this.m20831O()) {
                if (C6104c4.this.f23345Y == null || C6104c4.this.f23345Y.m22508g() != 2) {
                    if (C6104c4.this.f23739d != null && C6104c4.this.f23739d.m23277z() != 2) {
                        C6104c4.this.f23739d.m23250b(C6104c4.this.mo20402x());
                    }
                    C6104c4.this.m20839Z();
                    C6104c4.this.m20824J0();
                }
            }
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: b */
        public void mo20407b() {
            Log.d("BeiZis", "showBeiZiInterstitialAd onAdClosed()");
            if (C6104c4.this.f23739d != null && C6104c4.this.f23739d.m23277z() != 2) {
                C6104c4.this.f23739d.m23254c(C6104c4.this.mo20402x());
            }
            C6104c4.this.m20863c0();
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: c */
        public void mo20408c() {
            super.mo20408c();
            Log.d("BeiZis", "showBeiZiInterstitialAd onAdLoaded()");
            C6104c4.this.f23745j = EnumC6102c2.ADLOAD;
            if (C6104c4.this.f23345Y.m22518q() != null) {
                try {
                    C6104c4 c6104c4 = C6104c4.this;
                    c6104c4.m20841a(Double.parseDouble(c6104c4.f23345Y.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6104c4 c6104c42 = C6104c4.this;
            c6104c42.f23349c0 = c6104c42.f23345Y.m22522u();
            if (C6104c4.this.f23345Y != null) {
                C6104c4 c6104c43 = C6104c4.this;
                c6104c43.f23720E = c6104c43.f23345Y.m22510i();
                if (C6104c4.this.f23720E != null) {
                    C6104c4 c6104c44 = C6104c4.this;
                    c6104c44.f23721F = c6104c44.f23720E.m21445c();
                    if (C6104c4.this.f23721F != 0) {
                        C6104c4 c6104c45 = C6104c4.this;
                        c6104c45.f23722G = c6104c45.f23720E.m21449f() + 1;
                    }
                }
                C6104c4 c6104c46 = C6104c4.this;
                c6104c46.f23723H = c6104c46.f23345Y.m22514m();
            }
            if (C6104c4.this.f23349c0) {
                C6104c4 c6104c47 = C6104c4.this;
                c6104c47.f23350d0 = c6104c47.f23345Y.m22507f();
                C6104c4.this.f23737b.setIsCacheAd("1");
                if (C6104c4.this.f23350d0 > 0) {
                    C6104c4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6104c4.this.f23350d0));
                }
                C6104c4.this.m20822I0();
            }
            C6104c4.this.m20871g0();
            if (C6104c4.this.m20837W()) {
                C6104c4.this.m20338O0();
            } else {
                C6104c4.this.m20808A();
            }
            C6104c4.this.m20344R0();
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: d */
        public void mo20409d() {
            super.mo20409d();
            Log.d("BeiZis", "showBeiZiInterstitialAd onAdShown()");
            C6104c4.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6104c4.this.f23349c0) {
                C6104c4.this.f23737b.setIsCacheAd("1");
                if (C6104c4.this.f23350d0 > 0) {
                    C6104c4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6104c4.this.f23350d0));
                }
                C6104c4.this.m20822I0();
            }
            if (C6104c4.this.f23739d != null && C6104c4.this.f23739d.m23277z() != 2) {
                C6104c4.this.f23739d.m23256d(C6104c4.this.mo20402x());
                C6104c4.this.m20829M0();
            }
            C6104c4.this.m20876j0();
            C6104c4.this.m20902z0();
            C6104c4.this.m20868e0();
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo20405a(int i) {
            super.mo20405a(i);
            Log.d("BeiZis", "showBeiZiInterstitialAd onAdFailedToLoad: " + i);
            C6104c4.this.m20854a(String.valueOf(i), i);
        }

        @Override // com.beizi.fusion.AbstractC6480p1
        /* JADX INFO: renamed from: a */
        public void mo20406a(String str) {
            super.mo20406a(str);
            try {
                AbstractC6236go.m21587b(C6104c4.this.f23341U, C6104c4.this.f23346Z, Long.valueOf(System.currentTimeMillis()));
                C6104c4.this.f23737b.setComplain(str);
                C6104c4.this.m20822I0();
                C6104c4.this.m20866d0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean m20352a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBean = (AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean) it.next();
                List<String> orderList = orderDataEulerAngleViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataEulerAngleViewBean;
                }
            }
        }
        return null;
    }
}
