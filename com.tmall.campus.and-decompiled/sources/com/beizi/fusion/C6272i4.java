package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.i4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6272i4 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    private Context f24527U;

    /* JADX INFO: renamed from: V */
    private String f24528V;

    /* JADX INFO: renamed from: W */
    private long f24529W;

    /* JADX INFO: renamed from: X */
    private long f24530X;

    /* JADX INFO: renamed from: Y */
    private C6119cj f24531Y;

    /* JADX INFO: renamed from: a0 */
    private AdSpacesBean.UniteControlBean f24533a0;

    /* JADX INFO: renamed from: b0 */
    private int f24534b0;

    /* JADX INFO: renamed from: e0 */
    private boolean f24537e0;

    /* JADX INFO: renamed from: f0 */
    private long f24538f0;

    /* JADX INFO: renamed from: g0 */
    private String f24539g0;

    /* JADX INFO: renamed from: h0 */
    private String f24540h0;

    /* JADX INFO: renamed from: Z */
    protected String f24532Z = null;

    /* JADX INFO: renamed from: c0 */
    private boolean f24535c0 = false;

    /* JADX INFO: renamed from: d0 */
    private boolean f24536d0 = false;

    public C6272i4(Context context, String str, long j, long j2, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, String str2, String str3, AbstractC6426n3 abstractC6426n3) {
        this.f24527U = context;
        this.f24528V = str;
        this.f24529W = j;
        this.f24530X = j2;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23741f = forwardBean;
        this.f24539g0 = str2;
        this.f24540h0 = str3;
        m20810C();
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m22009N0() {
        try {
            AdSpacesBean.UniteControlBean uniteControlBean = this.f24533a0;
            if (uniteControlBean == null) {
                return true;
            }
            int random = uniteControlBean.getRandom();
            long duration = this.f24533a0.getDuration();
            long jLongValue = ((Long) AbstractC6236go.m21583a(this.f24527U, "uniteTime", (Object) 0L)).longValue();
            if (jLongValue > 0 && duration > 0 && System.currentTimeMillis() - jLongValue < duration) {
                if (random < this.f24534b0 && random != 100) {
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
    public void m22011O0() {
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
    private void m22013P0() {
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule = this.f23740e.getEulerAngleRule();
        if (eulerAngleRule == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean orderDataEulerAngleViewBeanM22030a = m22030a(eulerAngleRule.getOrderData(), this.f24531Y.m22501c());
        AdSpacesBean.BuyerBean.EulerAngleViewBean eulerAngleRule2 = (orderDataEulerAngleViewBeanM22030a == null || orderDataEulerAngleViewBeanM22030a.getEulerAngleRule() == null) ? null : orderDataEulerAngleViewBeanM22030a.getEulerAngleRule();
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
    private void m22015Q0() {
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick = this.f23740e.getFullScreenClick();
        if (fullScreenClick == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean orderDataFullScreenClickBeanM22035b = m22035b(fullScreenClick.getOrderData(), this.f24531Y.m22501c());
        AdSpacesBean.BuyerBean.FullScreenClickBean fullScreenClick2 = (orderDataFullScreenClickBeanM22035b == null || orderDataFullScreenClickBeanM22035b.getFullScreenClick() == null) ? null : orderDataFullScreenClickBeanM22035b.getFullScreenClick();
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
    public void m22017R0() {
        m22019S0();
        m22015Q0();
        m22023U0();
        m22021T0();
        m22013P0();
    }

    /* JADX INFO: renamed from: S0 */
    private void m22019S0() {
        AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView = this.f23740e.getRegionalClickView();
        if (regionalClickView == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBeanM22037c = m22037c(regionalClickView.getOrderData(), this.f24531Y.m22501c());
        AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickView2 = (orderDataRegionalClickViewBeanM22037c == null || orderDataRegionalClickViewBeanM22037c.getRegionalClickView() == null) ? null : orderDataRegionalClickViewBeanM22037c.getRegionalClickView();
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
    private void m22021T0() {
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClick = this.f23740e.getScrollClick();
        if (scrollClick == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBeanM22039d = m22039d(scrollClick.getOrderData(), this.f24531Y.m22501c());
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClick2 = (orderDataScrollViewOrderBeanM22039d == null || orderDataScrollViewOrderBeanM22039d.getScrollClick() == null) ? null : orderDataScrollViewOrderBeanM22039d.getScrollClick();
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
    private void m22023U0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView = this.f23740e.getShakeView();
        if (shakeView == null) {
            return;
        }
        AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM22041e = m22041e(shakeView.getOrderData(), this.f24531Y.m22501c());
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView2 = (orderDataShakeViewBeanM22041e == null || orderDataShakeViewBeanM22041e.getShakeView() == null) ? null : orderDataShakeViewBeanM22041e.getShakeView();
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
        C6119cj c6119cj = new C6119cj(this.f24527U);
        this.f24531Y = c6119cj;
        c6119cj.m22494a(this.f23744i);
        this.f24531Y.m22493a(this.f23740e);
        this.f24531Y.m22494a(this.f23744i);
        this.f24531Y.m20457a(new a());
        this.f24531Y.m22500b(true);
        try {
            this.f24531Y.m22492a(this.f23737b.m86984clone());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f24531Y.m22490a((int) this.f24529W);
        this.f24531Y.m22493a(this.f23740e);
        if ("S2S".equals(m20879l())) {
            this.f24531Y.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f24531Y.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            Map mapM23276y = abstractC6426n32.m23276y();
            if (!TextUtils.isEmpty(this.f24539g0) || !TextUtils.isEmpty(this.f24540h0)) {
                if (mapM23276y == null) {
                    mapM23276y = new HashMap();
                }
                mapM23276y.put("bz_user_id", this.f24539g0);
                if (!TextUtils.isEmpty(this.f24540h0)) {
                    mapM23276y.put("bz_user_custom_data", AbstractC6243h3.m21598b(this.f24540h0));
                }
            }
            this.f24531Y.m22503c(mapM23276y);
            this.f24531Y.m22505d(this.f23739d.m23274v());
        }
        this.f24531Y.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        r6.f24536d0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r3.getRate()));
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
        this.f24532Z = "complain_config_" + this.f23744i;
        AdSpacesBean.FilterBean filter = this.f23740e.getFilter();
        if (filter != null) {
            this.f24533a0 = filter.getUniteControl();
        }
        this.f24534b0 = AbstractC6555rl.m24189b(100);
        if (!m22009N0()) {
            m20854a(String.valueOf(10170), 10170);
            return;
        }
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f24535c0 = true;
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
                AbstractC6801yq.m26191b(this.f24527U, this.f23743h);
                m20898w0();
            }
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f24530X);
        long j = this.f24530X;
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

    /* JADX INFO: renamed from: com.beizi.fusion.i4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6174ej {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        /* JADX INFO: renamed from: a */
        public void mo21077a() {
            if (C6272i4.this.f23739d != null) {
                C6272i4.this.f23739d.m23225N();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        /* JADX INFO: renamed from: b */
        public void mo21080b() {
            if (C6272i4.this.f23739d != null) {
                C6272i4.this.f23739d.m23226O();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        /* JADX INFO: renamed from: d */
        public void mo21081d() {
            if (C6272i4.this.f23739d != null) {
                C6272i4.this.f23739d.m23227P();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        public void onAdClicked() {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdClick()");
            if (C6272i4.this.f24535c0 && C6272i4.this.f23740e != null) {
                C6272i4.this.f23737b.setCallBackStrategyUuid(C6272i4.this.f23740e.getCallBackStrategyUuid());
                C6272i4.this.m20822I0();
            }
            C6272i4.this.m20856a0();
            if (!C6272i4.this.f24535c0 || C6272i4.this.f24536d0) {
                if (C6272i4.this.f23739d != null && C6272i4.this.f23739d.m23277z() != 2) {
                    C6272i4.this.f23739d.m23250b(C6272i4.this.mo20402x());
                }
                C6272i4.this.m20839Z();
                C6272i4.this.m20824J0();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        public void onAdClosed() {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdClosed()");
            if (C6272i4.this.f23739d != null && C6272i4.this.f23739d.m23277z() != 2) {
                C6272i4.this.f23739d.m23254c(C6272i4.this.mo20402x());
            }
            C6272i4.this.m20863c0();
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        public void onAdFailedToLoad(int i) {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdFailedToLoad: " + i);
            C6272i4.this.m20854a(String.valueOf(i), i);
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        public void onAdLoaded() {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdLoaded()");
            C6272i4.this.f23745j = EnumC6102c2.ADLOAD;
            if (C6272i4.this.f24531Y.m22518q() != null) {
                try {
                    C6272i4 c6272i4 = C6272i4.this;
                    c6272i4.m20841a(Double.parseDouble(c6272i4.f24531Y.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6272i4 c6272i42 = C6272i4.this;
            c6272i42.f24537e0 = c6272i42.f24531Y.m22522u();
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdLoaded isUseCacheAd:" + C6272i4.this.f24537e0);
            if (C6272i4.this.f24537e0) {
                C6272i4 c6272i43 = C6272i4.this;
                c6272i43.f24538f0 = c6272i43.f24531Y.m22507f();
                C6272i4.this.f23737b.setIsCacheAd("1");
                if (C6272i4.this.f24538f0 > 0) {
                    C6272i4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6272i4.this.f24538f0));
                }
                C6272i4.this.m20822I0();
            }
            C6272i4.this.m20871g0();
            if (C6272i4.this.m20837W()) {
                C6272i4.this.m22011O0();
            } else {
                C6272i4.this.m20808A();
            }
            C6272i4.this.m22017R0();
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        public void onAdShown() {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onAdShown()");
            C6272i4.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6272i4.this.f24537e0) {
                C6272i4.this.f23737b.setIsCacheAd("1");
                if (C6272i4.this.f24538f0 > 0) {
                    C6272i4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6272i4.this.f24538f0));
                }
                C6272i4.this.m20822I0();
            }
            if (C6272i4.this.f23739d != null && C6272i4.this.f23739d.m23277z() != 2) {
                C6272i4.this.f23739d.m23256d(C6272i4.this.mo20402x());
                C6272i4.this.m20829M0();
            }
            C6272i4.this.m20876j0();
            C6272i4.this.m20902z0();
            C6272i4.this.m20868e0();
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        /* JADX INFO: renamed from: a */
        public void mo21079a(Map map) {
            Log.d("BeiZis", "showBeiZiRewardedVideoAd onReward()");
            C6272i4.this.m20874i0();
            if (C6272i4.this.f23739d != null) {
                C6272i4.this.f23739d.m23224M();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6174ej
        /* JADX INFO: renamed from: a */
        public void mo21078a(String str) {
            try {
                AbstractC6236go.m21587b(C6272i4.this.f24527U, C6272i4.this.f24532Z, Long.valueOf(System.currentTimeMillis()));
                C6272i4.this.f23737b.setComplain(str);
                C6272i4.this.m20822I0();
                C6272i4.this.m20866d0();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean m22037c(List list, String str) {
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
    private AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean m22039d(List list, String str) {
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
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m22041e(List list, String str) {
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
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6119cj c6119cj = this.f24531Y;
        if (c6119cj == null) {
            return false;
        }
        return c6119cj.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        C6119cj c6119cj = this.f24531Y;
        if (c6119cj != null) {
            c6119cj.m22489a();
        }
        this.f24527U = null;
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
        C6119cj c6119cj = this.f24531Y;
        if (c6119cj == null) {
            return null;
        }
        return c6119cj.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6119cj c6119cj = this.f24531Y;
        if (c6119cj == null) {
            return null;
        }
        return c6119cj.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        C6119cj c6119cj = this.f24531Y;
        if (c6119cj == null) {
            return null;
        }
        return c6119cj.m22518q();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        C6119cj c6119cj;
        if (m20826L() && (c6119cj = this.f24531Y) != null && c6119cj.m22521t()) {
            m20819G0();
        }
    }

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.OrderDataFullScreenClickBean m22035b(List list, String str) {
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
            C6119cj c6119cj = this.f24531Y;
            if (c6119cj == null) {
                return;
            }
            c6119cj.m22495a(map);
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
            C6119cj c6119cj = this.f24531Y;
            if (c6119cj == null) {
                return;
            }
            c6119cj.m22499b(map);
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
            if (!m22009N0()) {
                m20854a(String.valueOf(10170), 10170);
                return;
            }
            C6119cj c6119cj = this.f24531Y;
            if (c6119cj == null || !c6119cj.m22521t()) {
                return;
            }
            this.f24531Y.m20456a(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataEulerAngleViewBean m22030a(List list, String str) {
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
