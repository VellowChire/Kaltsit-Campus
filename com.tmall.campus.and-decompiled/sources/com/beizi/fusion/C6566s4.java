package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.C6742wn;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.update.ShakeArcView;
import com.beizi.p235ad.internal.splash.SplashUnifiedActionData;
import com.beizi.p235ad.internal.splash.SplashUnifiedAdResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.s4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6566s4 extends AbstractC6157e2 {

    /* JADX INFO: renamed from: U */
    private Context f26268U;

    /* JADX INFO: renamed from: V */
    private C6259hj f26269V;

    /* JADX INFO: renamed from: W */
    private SplashUnifiedAdResponse f26270W;

    /* JADX INFO: renamed from: X */
    private List f26271X;

    /* JADX INFO: renamed from: Y */
    private ViewGroup f26272Y;

    /* JADX INFO: renamed from: Z */
    private long f26273Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f26274a0;

    /* JADX INFO: renamed from: b0 */
    private long f26275b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f26276c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f26277d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f26278e0;

    /* JADX INFO: renamed from: f0 */
    private C6742wn f26279f0;

    /* JADX INFO: renamed from: g0 */
    private String f26280g0 = null;

    /* JADX INFO: renamed from: h0 */
    private boolean f26281h0 = false;

    /* JADX INFO: renamed from: i0 */
    private int f26282i0 = -1;

    /* JADX INFO: renamed from: com.beizi.fusion.s4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6319jo {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6319jo
        /* JADX INFO: renamed from: a */
        public void mo22452a(SplashUnifiedAdResponse splashUnifiedAdResponse) {
            if (splashUnifiedAdResponse == null) {
                Log.d("BeiZis", "showBeiZiSplash onAdFailedToLoad splashUnifiedAdResponse is null:");
                C6566s4.this.m20854a(String.valueOf(3), 3);
                return;
            }
            Log.d("BeiZis", "showBeiZiUnifiedSplash onAdLoaded:" + System.currentTimeMillis());
            C6566s4.this.f26270W = splashUnifiedAdResponse;
            C6566s4.this.f23745j = EnumC6102c2.ADLOAD;
            if (C6566s4.this.f26269V.m22518q() != null) {
                try {
                    C6566s4 c6566s4 = C6566s4.this;
                    c6566s4.m20841a(Double.parseDouble(c6566s4.f26269V.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6566s4 c6566s42 = C6566s4.this;
            c6566s42.f26274a0 = c6566s42.f26269V.m22522u();
            if (C6566s4.this.f26274a0) {
                C6566s4 c6566s43 = C6566s4.this;
                c6566s43.f26275b0 = c6566s43.f26269V.m22507f();
                C6566s4.this.f23737b.setIsCacheAd("1");
                if (C6566s4.this.f26275b0 > 0) {
                    C6566s4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6566s4.this.f26275b0));
                }
                C6566s4.this.m20822I0();
            }
            C6566s4.this.m20871g0();
            if (C6566s4.this.m20837W()) {
                C6566s4.this.m24374P0();
            } else {
                C6566s4.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6319jo
        public void onAdClick() {
            Log.d("BeiZis", "showBeiZiUnifiedSplash onAdClicked()");
            C6566s4.this.m20856a0();
            C6566s4.this.m24372N0();
        }

        @Override // com.beizi.fusion.InterfaceC6319jo
        public void onAdClosed() {
            Log.d("BeiZis", "showBeiZiUnifiedSplash onAdClosed()");
            if (C6566s4.this.f23739d != null) {
                C6566s4.this.f23739d.m23254c(C6566s4.this.mo20402x());
            }
            C6566s4.this.m20863c0();
        }

        @Override // com.beizi.fusion.InterfaceC6319jo
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiSplash onAdFailedToLoad:" + i);
            C6566s4.this.m20854a(String.valueOf(i), i);
        }

        @Override // com.beizi.fusion.InterfaceC6319jo
        public void onAdShown() {
            Log.d("BeiZis", "showBeiZiUnifiedSplash onAdShown()");
            C6566s4.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6566s4.this.f26274a0) {
                C6566s4.this.f23737b.setIsCacheAd("1");
                if (C6566s4.this.f26275b0 > 0) {
                    C6566s4.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6566s4.this.f26275b0));
                }
                C6566s4.this.m20822I0();
            }
            if (C6566s4.this.f23739d != null) {
                if (C6566s4.this.f23739d.m23277z() != 2) {
                    C6566s4.this.f23739d.m23256d(C6566s4.this.mo20402x());
                }
                C6566s4.this.m20829M0();
            }
            C6566s4.this.m20876j0();
            C6566s4.this.m20902z0();
            C6566s4.this.m20868e0();
            C6566s4.this.m24373O0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements UnifiedSplashAdResponse {
        public b() {
        }

        @Override // com.beizi.fusion.UnifiedSplashAdResponse
        public String getElements() {
            if (C6566s4.this.f26270W == null) {
                return null;
            }
            return C6566s4.this.f26270W.getElements();
        }

        @Override // com.beizi.fusion.UnifiedSplashAdResponse
        public String getIconUrl() {
            if (C6566s4.this.f26270W == null) {
                return null;
            }
            return C6566s4.this.f26270W.getIconUrl();
        }

        @Override // com.beizi.fusion.UnifiedSplashAdResponse
        public String getImageUrl() {
            if (C6566s4.this.f26270W == null) {
                return null;
            }
            return C6566s4.this.f26270W.getImageUrl();
        }

        @Override // com.beizi.fusion.UnifiedSplashAdResponse
        public String getTextUrl() {
            if (C6566s4.this.f26270W == null) {
                return null;
            }
            return C6566s4.this.f26270W.getTextUrl();
        }

        @Override // com.beizi.fusion.UnifiedSplashAdResponse
        public boolean isDownloadApp() {
            if (C6566s4.this.f26270W == null) {
                return false;
            }
            return C6566s4.this.f26270W.isDownloadApp();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements C6742wn.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f26285a;

        public c(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f26285a = shakeViewBean;
        }

        @Override // com.beizi.fusion.C6742wn.c
        /* JADX INFO: renamed from: a */
        public void mo20956a() {
            if (C6566s4.this.f26276c0) {
                return;
            }
            if (C6566s4.this.f26281h0 && this.f26285a.getCoolShakeView() != null) {
                AbstractC6236go.m21587b(C6566s4.this.f26268U, C6566s4.this.f26280g0, Long.valueOf(System.currentTimeMillis()));
            }
            C6566s4.this.f23737b.setClickType("shake");
            C6566s4.this.m20822I0();
            SplashUnifiedActionData splashUnifiedActionData = new SplashUnifiedActionData();
            splashUnifiedActionData.setClickType(2);
            C6566s4.this.m24381a(1, splashUnifiedActionData);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f26287a;

        public d(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f26287a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6566s4.this.f26281h0 = true;
            C6566s4.this.f26279f0.m25522a(this.f26287a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.s4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f26289a;

        public e(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f26289a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6566s4.this.f26281h0 = true;
            if (C6566s4.this.f26279f0 != null) {
                C6566s4.this.f26279f0.m25522a(this.f26289a);
            }
        }
    }

    public C6566s4(Context context, long j, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f26268U = context;
        this.f26273Z = j;
        this.f23740e = buyerBean;
        this.f23741f = forwardBean;
        this.f23739d = abstractC6426n3;
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public synchronized void m24372N0() {
        if (this.f26277d0 && !this.f26278e0) {
            this.f26278e0 = true;
            m20839Z();
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                abstractC6426n3.m23250b(mo20402x());
                m20824J0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m24373O0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView2;
        try {
            C6823zk c6823zkM22517p = this.f26269V.m22517p();
            if (c6823zkM22517p != null && c6823zkM22517p.m26347b() == 1) {
                int iM26349c = c6823zkM22517p.m26349c();
                AdSpacesBean.BuyerBean buyerBean = this.f23740e;
                if (buyerBean == null || this.f26272Y == null || (shakeView = buyerBean.getShakeView()) == null || shakeView.getPosition() == null) {
                    return;
                }
                if (this.f26279f0 == null) {
                    this.f26279f0 = new C6742wn(this.f26268U);
                }
                String shakeViewUuid = shakeView.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM24380a = m24380a(shakeView.getOrderData(), this.f26269V.m22501c());
                if (orderDataShakeViewBeanM24380a == null || orderDataShakeViewBeanM24380a.getShakeView() == null) {
                    shakeView2 = null;
                } else {
                    shakeView2 = orderDataShakeViewBeanM24380a.getShakeView();
                    if (shakeView2 != null) {
                        shakeViewUuid = shakeView2.getShakeViewUuid();
                    }
                }
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setShakeViewUuid(shakeViewUuid);
                    m20822I0();
                }
                C6259hj c6259hj = this.f26269V;
                if (c6259hj != null) {
                    this.f26279f0.m25526a(Boolean.valueOf(c6259hj.m22520s()));
                }
                View viewM25516a = this.f26279f0.m25516a(AbstractC6670vo.m25103b(this.f26268U, this.f26272Y.getWidth()), AbstractC6670vo.m25103b(this.f26268U, this.f26272Y.getHeight()), shakeView.getPosition());
                if (viewM25516a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM25516a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        layoutParams2.topMargin = marginLayoutParams.topMargin;
                        if (iM26349c == 0) {
                            viewM25516a.setVisibility(4);
                        } else {
                            viewM25516a.setVisibility(0);
                        }
                        this.f26272Y.addView(viewM25516a, layoutParams2);
                    }
                }
                m24382a(shakeView);
                m24390b(shakeView2, shakeView);
                this.f26279f0.m25525a(new c(shakeView));
                m24383a(shakeView2, shakeView, viewM25516a);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m24374P0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            this.f23739d.m23244a(mo20402x(), new b());
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m24375Q0() {
        try {
            C6742wn c6742wn = this.f26279f0;
            if (c6742wn != null) {
                c6742wn.m25543q();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        this.f26271X = this.f23740e.getScreenConfigVo();
        C6259hj c6259hj = new C6259hj(this.f26268U, this.f23744i);
        this.f26269V = c6259hj;
        c6259hj.m21846a(new a());
        this.f26269V.m22490a((int) this.f26273Z);
        this.f26269V.m22493a(this.f23740e);
        try {
            this.f26269V.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if ("S2S".equals(m20879l())) {
            this.f26269V.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f26269V.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f26269V.m22503c(abstractC6426n32.m23276y());
            this.f26269V.m22505d(this.f23739d.m23274v());
        }
        this.f26269V.mo20142w();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    public void mo20390B0() {
        if (this.f23739d == null) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        this.f26280g0 = "splash_cool_" + this.f23744i;
        AbstractC6396mh.m23010c("BeiZis", "AdWorker chanel = " + this.f23738c);
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f26268U, this.f23743h);
                m20898w0();
            }
        }
        long sleepTime = this.f23741f.getSleepTime();
        if (this.f23739d.m23222I()) {
            sleepTime = Math.max(sleepTime, this.f23741f.getHotRequestDelay());
        }
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + sleepTime);
        if (sleepTime > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, sleepTime);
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
        C6259hj c6259hj = this.f26269V;
        if (c6259hj == null) {
            return false;
        }
        return c6259hj.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6259hj c6259hj = this.f26269V;
            if (c6259hj == null) {
                return;
            }
            c6259hj.m22495a(map);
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
        } catch (Exception e2) {
            e2.printStackTrace();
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
            C6259hj c6259hj = this.f26269V;
            if (c6259hj == null) {
                return;
            }
            c6259hj.m22499b(map);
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        try {
            super.mo20396g();
            C6259hj c6259hj = this.f26269V;
            if (c6259hj != null) {
                c6259hj.m22489a();
                this.f26269V = null;
            }
            m24375Q0();
        } catch (Exception e2) {
            e2.printStackTrace();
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
        C6259hj c6259hj = this.f26269V;
        if (c6259hj == null) {
            return null;
        }
        return c6259hj.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6259hj c6259hj = this.f26269V;
        if (c6259hj == null) {
            return null;
        }
        return c6259hj.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        SplashUnifiedAdResponse splashUnifiedAdResponse = this.f26270W;
        if (splashUnifiedAdResponse == null) {
            return null;
        }
        return splashUnifiedAdResponse.getPrice();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f26269V == null) {
            return;
        }
        m20819G0();
    }

    /* JADX INFO: renamed from: b */
    private void m24390b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean3 = shakeViewBean != null ? shakeViewBean : shakeViewBean2;
        int regulatoryAngle = shakeViewBean3.getRegulatoryAngle();
        C6742wn c6742wn = this.f26279f0;
        if (c6742wn != null) {
            c6742wn.m25537g(regulatoryAngle);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f26279f0.m25517a(c6217g5.m21442b());
            }
        }
        AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeView = shakeViewBean2.getCoolShakeView();
        if (coolShakeView == null) {
            if (m24387a(shakeViewBean, shakeViewBean2)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView = shakeViewBean3.getAliaseShakeView();
                if (aliaseShakeView != null) {
                    this.f26279f0.m25520a(aliaseShakeView);
                    new Handler().postDelayed(new d(shakeViewBean3), AbstractC6555rl.m24189b(aliaseShakeView.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f26281h0 = true;
            this.f26279f0.m25522a(shakeViewBean3);
            return;
        }
        if (m24393b(coolShakeView.getCoolTime())) {
            this.f26282i0 = coolShakeView.getFeedback();
            this.f26279f0.m25521a(coolShakeView);
            return;
        }
        if (m24395c(coolShakeView.getUserProtectTime())) {
            this.f26282i0 = coolShakeView.getFeedback();
            this.f26279f0.m25521a(coolShakeView);
        } else {
            if (m24387a(shakeViewBean, shakeViewBean2)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView2 = shakeViewBean3.getAliaseShakeView();
                if (aliaseShakeView2 != null) {
                    this.f26279f0.m25520a(aliaseShakeView2);
                    new Handler().postDelayed(new e(shakeViewBean3), AbstractC6555rl.m24189b(aliaseShakeView2.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f26281h0 = true;
            this.f26279f0.m25522a(shakeViewBean3);
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20846a(Message message) {
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setError(String.valueOf(message.obj));
            this.f23737b.setErrorCode(String.valueOf(message.obj));
            m20822I0();
            m20870f0();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20847a(ViewGroup viewGroup) {
        C6259hj c6259hj;
        try {
            Log.d("BeiZis", mo20402x() + " out make show ad");
            if (viewGroup != null && (c6259hj = this.f26269V) != null) {
                this.f26272Y = viewGroup;
                c6259hj.m21844a(viewGroup);
                return;
            }
            m20809B();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20849a(UnifiedSplashActionData unifiedSplashActionData) {
        try {
            if (this.f26269V != null && this.f26272Y != null) {
                SplashUnifiedActionData splashUnifiedActionData = new SplashUnifiedActionData();
                int type = unifiedSplashActionData.getType();
                splashUnifiedActionData.setClickType(type);
                if (type != 10 && type != 20) {
                    int downX = unifiedSplashActionData.getDownX();
                    int downY = unifiedSplashActionData.getDownY();
                    int upX = unifiedSplashActionData.getUpX();
                    int upY = unifiedSplashActionData.getUpY();
                    int[] iArr = new int[2];
                    this.f26272Y.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    int i3 = downY + i2;
                    splashUnifiedActionData.setDownX(String.valueOf(downX));
                    splashUnifiedActionData.setDownY(String.valueOf(downY));
                    splashUnifiedActionData.setDownRawX(String.valueOf(downX + i));
                    splashUnifiedActionData.setDownRawY(String.valueOf(i3));
                    splashUnifiedActionData.setUpX(String.valueOf(upX));
                    splashUnifiedActionData.setUpY(String.valueOf(upY));
                    splashUnifiedActionData.setUpRawX(String.valueOf(i + upX));
                    splashUnifiedActionData.setUpRawY(String.valueOf(i2 + upY));
                    m24381a(0, splashUnifiedActionData);
                    return;
                }
                this.f26269V.m21845a(splashUnifiedActionData);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m24395c(long j) {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f26268U).longValue() < j;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m24381a(int i, SplashUnifiedActionData splashUnifiedActionData) {
        if (i == 0) {
            try {
                this.f26277d0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f26276c0) {
            if (i == 0) {
                m24372N0();
            }
        } else {
            this.f26276c0 = true;
            m24375Q0();
            this.f26269V.m21845a(splashUnifiedActionData);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m24393b(long j) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f26268U, this.f26280g0, (Object) 0L)).longValue();
        return jLongValue != 0 && System.currentTimeMillis() - jLongValue < j;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m24380a(List list, String str) {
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

    /* JADX INFO: renamed from: a */
    private boolean m24387a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2) {
        if (shakeViewBean != null) {
            AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView = shakeViewBean.getAliaseShakeView();
            if (aliaseShakeView == null || aliaseShakeView.getPassivationTime() <= 0) {
                return false;
            }
            return aliaseShakeView.getShakeCount() > 0 || aliaseShakeView.getRotatCount() > 0;
        }
        AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView2 = shakeViewBean2.getAliaseShakeView();
        if (shakeViewBean2.getAliaseShakeView() == null || aliaseShakeView2.getPassivationTime() <= 0) {
            return false;
        }
        return aliaseShakeView2.getShakeCount() > 0 || aliaseShakeView2.getRotatCount() > 0;
    }

    /* JADX INFO: renamed from: a */
    private void m24383a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2, View view) {
        if (this.f26282i0 == -1) {
            this.f26282i0 = shakeViewBean2.getFeedback();
            if (shakeViewBean != null) {
                this.f26282i0 = shakeViewBean.getFeedback();
            }
        }
        if (this.f26282i0 == 0 || view == null || this.f26279f0 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ShakeArcView shakeArcView = new ShakeArcView(this.f26268U);
            shakeArcView.setLineRadius(5);
            int i = (int) (((double) marginLayoutParams.width) * 0.5d);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i);
            layoutParams2.leftMargin = marginLayoutParams.leftMargin + (((marginLayoutParams.width - i) - 12) / 2);
            layoutParams2.topMargin = (int) (((double) marginLayoutParams.topMargin) + (((double) marginLayoutParams.height) * 0.08d));
            this.f26272Y.addView(shakeArcView, layoutParams2);
            this.f26279f0.m25524a(shakeArcView, this.f26282i0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24382a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            return;
        }
        int sensorParam = shakeViewBean.getSensorParam();
        int compliantAngle = shakeViewBean.getCompliantAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        boolean zIsReturnAngle = shakeViewBean.isReturnAngle();
        C6259hj c6259hj = this.f26269V;
        Map mapM22519r = c6259hj != null ? c6259hj.m22519r() : null;
        C6742wn c6742wn = this.f26279f0;
        if (c6742wn == null) {
            return;
        }
        c6742wn.m25519a(sensorParam, compliantAngle, zIsReturnAngle, isUnidirection, mapM22519r);
    }
}
