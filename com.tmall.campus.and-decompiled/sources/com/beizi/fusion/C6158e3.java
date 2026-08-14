package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.C6742wn;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.unified.BZUnifiedAdActionData;
import com.beizi.fusion.unified.BZUnifiedAdResponse;
import com.beizi.fusion.update.ShakeArcView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.e3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6158e3 extends AbstractC6157e2 {

    /* JADX INFO: renamed from: U */
    private Context f23765U;

    /* JADX INFO: renamed from: V */
    private C6314jj f23766V;

    /* JADX INFO: renamed from: W */
    private BZUnifiedAdResponse f23767W;

    /* JADX INFO: renamed from: X */
    private ViewGroup f23768X;

    /* JADX INFO: renamed from: Y */
    private long f23769Y;

    /* JADX INFO: renamed from: Z */
    private boolean f23770Z;

    /* JADX INFO: renamed from: a0 */
    private long f23771a0;

    /* JADX INFO: renamed from: b0 */
    private int f23772b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f23773c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f23774d0;

    /* JADX INFO: renamed from: g0 */
    private C6742wn f23777g0;

    /* JADX INFO: renamed from: k0 */
    private View f23781k0;

    /* JADX INFO: renamed from: e0 */
    private boolean f23775e0 = false;

    /* JADX INFO: renamed from: f0 */
    private boolean f23776f0 = false;

    /* JADX INFO: renamed from: h0 */
    private String f23778h0 = null;

    /* JADX INFO: renamed from: i0 */
    private boolean f23779i0 = false;

    /* JADX INFO: renamed from: j0 */
    private int f23780j0 = -1;

    /* JADX INFO: renamed from: com.beizi.fusion.e3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6370lj {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6370lj
        public void onAdClick() {
            Log.d("BeiZis", "showBZUnifiedAd onAdClicked()");
            C6158e3.this.m20856a0();
            C6158e3.this.m20907N0();
        }

        @Override // com.beizi.fusion.InterfaceC6370lj
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBZUnifiedAd onAdFailedToLoad:" + i);
            C6158e3.this.m20854a(String.valueOf(i), i);
        }

        @Override // com.beizi.fusion.InterfaceC6370lj
        public void onAdLoaded(BZUnifiedAdResponse bZUnifiedAdResponse) {
            if (bZUnifiedAdResponse == null) {
                Log.d("BeiZis", "showBZUnifiedAd onAdFailedToLoad splashUnifiedAdResponse is null:");
                C6158e3.this.m20854a(String.valueOf(3), 3);
                return;
            }
            Log.d("BeiZis", "showBZUnifiedAd onAdLoaded:" + System.currentTimeMillis());
            C6158e3.this.f23767W = bZUnifiedAdResponse;
            C6158e3.this.f23745j = EnumC6102c2.ADLOAD;
            if (bZUnifiedAdResponse.getEcpm() != 0) {
                try {
                    C6158e3.this.m20841a(bZUnifiedAdResponse.getEcpm());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C6158e3 c6158e3 = C6158e3.this;
            c6158e3.f23770Z = c6158e3.f23766V.m22522u();
            if (C6158e3.this.f23770Z) {
                C6158e3 c6158e32 = C6158e3.this;
                c6158e32.f23771a0 = c6158e32.f23766V.m22507f();
                C6158e3.this.f23737b.setIsCacheAd("1");
                if (C6158e3.this.f23771a0 > 0) {
                    C6158e3.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6158e3.this.f23771a0));
                }
                C6158e3.this.m20822I0();
            }
            C6158e3.this.m20871g0();
            if (C6158e3.this.m20837W()) {
                C6158e3.this.m20909P0();
            } else {
                C6158e3.this.m20808A();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6370lj
        public void onAdShown() {
            Log.d("BeiZis", "showBZUnifiedAd onAdShown()");
            C6158e3.this.f23745j = EnumC6102c2.ADSHOW;
            if (C6158e3.this.f23770Z) {
                C6158e3.this.f23737b.setIsCacheAd("1");
                if (C6158e3.this.f23771a0 > 0) {
                    C6158e3.this.f23737b.setCacheTime(String.valueOf(System.currentTimeMillis() - C6158e3.this.f23771a0));
                }
                C6158e3.this.m20822I0();
            }
            if (C6158e3.this.f23739d != null) {
                if (C6158e3.this.f23739d.m23277z() != 2) {
                    C6158e3.this.f23739d.m23256d(C6158e3.this.mo20402x());
                }
                C6158e3.this.m20829M0();
            }
            C6158e3.this.m20876j0();
            C6158e3.this.m20902z0();
            C6158e3.this.m20868e0();
            C6158e3.this.m20908O0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String[] f23783a;

        public b(String[] strArr) {
            this.f23783a = strArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6158e3.this.f23766V != null) {
                C6342kj c6342kj = new C6342kj();
                c6342kj.m22578a(0);
                c6342kj.m22583c(this.f23783a[0]);
                c6342kj.m22585d(this.f23783a[1]);
                c6342kj.m22579a(this.f23783a[2]);
                c6342kj.m22581b(this.f23783a[3]);
                c6342kj.m22591g(this.f23783a[0]);
                c6342kj.m22593h(this.f23783a[1]);
                c6342kj.m22587e(this.f23783a[2]);
                c6342kj.m22589f(this.f23783a[3]);
                C6158e3.this.m20915a(0, c6342kj);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String[] f23785a;

        public c(String[] strArr) {
            this.f23785a = strArr;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    this.f23785a[0] = String.valueOf(motionEvent.getX());
                    this.f23785a[1] = String.valueOf(motionEvent.getY());
                    this.f23785a[2] = String.valueOf(motionEvent.getRawX());
                    this.f23785a[3] = String.valueOf(motionEvent.getRawY());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e3$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements C6742wn.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f23787a;

        public d(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f23787a = shakeViewBean;
        }

        @Override // com.beizi.fusion.C6742wn.c
        /* JADX INFO: renamed from: a */
        public void mo20956a() {
            try {
                if (C6158e3.this.f23773c0) {
                    return;
                }
                if (C6158e3.this.f23779i0 && this.f23787a.getCoolShakeView() != null) {
                    AbstractC6236go.m21587b(C6158e3.this.f23765U, C6158e3.this.f23778h0, Long.valueOf(System.currentTimeMillis()));
                }
                C6158e3.this.f23737b.setClickType("shake");
                C6158e3.this.m20822I0();
                C6342kj c6342kj = new C6342kj();
                c6342kj.m22578a(2);
                C6158e3.this.m20915a(1, c6342kj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e3$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f23789a;

        public e(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f23789a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6158e3.this.f23779i0 = true;
            C6158e3.this.f23777g0.m25522a(this.f23789a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.e3$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdSpacesBean.BuyerBean.ShakeViewBean f23791a;

        public f(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
            this.f23791a = shakeViewBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6158e3.this.f23779i0 = true;
            if (C6158e3.this.f23777g0 != null) {
                C6158e3.this.f23777g0.m25522a(this.f23791a);
            }
        }
    }

    public C6158e3(Context context, long j, int i, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3) {
        this.f23765U = context;
        this.f23769Y = j;
        this.f23772b0 = i;
        this.f23740e = buyerBean;
        this.f23741f = forwardBean;
        this.f23739d = abstractC6426n3;
        m20810C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public synchronized void m20907N0() {
        try {
            if (this.f23774d0 || !this.f23775e0 || this.f23776f0) {
                m20839Z();
                AbstractC6426n3 abstractC6426n3 = this.f23739d;
                if (abstractC6426n3 != null) {
                    abstractC6426n3.m23250b(mo20402x());
                    m20824J0();
                }
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public void m20908O0() {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView;
        AdSpacesBean.BuyerBean.ShakeViewBean shakeView2;
        try {
            C6823zk c6823zkM22517p = this.f23766V.m22517p();
            if (c6823zkM22517p != null && c6823zkM22517p.m26347b() == 1) {
                int iM26349c = c6823zkM22517p.m26349c();
                AdSpacesBean.BuyerBean buyerBean = this.f23740e;
                if (buyerBean == null || this.f23768X == null || (shakeView = buyerBean.getShakeView()) == null || shakeView.getPosition() == null) {
                    return;
                }
                if (this.f23777g0 == null) {
                    this.f23777g0 = new C6742wn(this.f23765U);
                }
                String shakeViewUuid = shakeView.getShakeViewUuid();
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM20913a = m20913a(shakeView.getOrderData(), this.f23766V.m22501c());
                if (orderDataShakeViewBeanM20913a == null || orderDataShakeViewBeanM20913a.getShakeView() == null) {
                    shakeView2 = null;
                } else {
                    shakeView2 = orderDataShakeViewBeanM20913a.getShakeView();
                    if (shakeView2 != null) {
                        shakeViewUuid = shakeView2.getShakeViewUuid();
                    }
                }
                EventBean eventBean = this.f23737b;
                if (eventBean != null) {
                    eventBean.setShakeViewUuid(shakeViewUuid);
                    m20822I0();
                }
                C6314jj c6314jj = this.f23766V;
                if (c6314jj != null) {
                    this.f23777g0.m25526a(Boolean.valueOf(c6314jj.m22520s()));
                }
                View viewM25516a = this.f23777g0.m25516a(AbstractC6670vo.m25103b(this.f23765U, this.f23768X.getWidth()), AbstractC6670vo.m25103b(this.f23765U, this.f23768X.getHeight()), shakeView.getPosition());
                this.f23781k0 = viewM25516a;
                if (viewM25516a != null) {
                    ViewGroup.LayoutParams layoutParams = viewM25516a.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                        layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                        layoutParams2.topMargin = marginLayoutParams.topMargin;
                        if (iM26349c == 0) {
                            this.f23781k0.setVisibility(4);
                        } else {
                            this.f23781k0.setVisibility(0);
                        }
                        this.f23768X.addView(this.f23781k0, layoutParams2);
                    }
                }
                m20921a(shakeView);
                m20927b(shakeView2, shakeView);
                this.f23777g0.m25525a(new d(shakeView));
                m20922a(shakeView2, shakeView, this.f23781k0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m20909P0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", "splashWorkers:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            this.f23739d.m23246a(mo20402x(), this.f23767W);
            return;
        }
        if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private void m20910Q0() {
        try {
            C6742wn c6742wn = this.f23777g0;
            if (c6742wn != null) {
                c6742wn.m25543q();
            }
            this.f23777g0 = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        C6314jj c6314jj = new C6314jj(this.f23765U, this.f23744i, this.f23772b0);
        this.f23766V = c6314jj;
        c6314jj.m22434a(new a());
        this.f23766V.m22490a((int) this.f23769Y);
        this.f23766V.m22493a(this.f23740e);
        try {
            this.f23766V.m22492a(this.f23737b.m86984clone());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if ("S2S".equals(m20879l())) {
            this.f23766V.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f23766V.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f23766V.m22503c(abstractC6426n32.m23276y());
            this.f23766V.m22505d(this.f23739d.m23274v());
        }
        this.f23766V.mo20142w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        r7.f23776f0 = com.beizi.fusion.AbstractC6555rl.m24188a(java.lang.Integer.parseInt(r4.getRate()));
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
        this.f23778h0 = "splash_cool_" + this.f23744i;
        AbstractC6396mh.m23010c("BeiZis", "AdWorker chanel = " + this.f23738c);
        try {
            List<AdSpacesBean.CallBackStrategyBean> callBackStrategy = this.f23740e.getCallBackStrategy();
            if (callBackStrategy != null && callBackStrategy.size() > 0) {
                this.f23775e0 = true;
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                m20896v0();
                AbstractC6801yq.m26191b(this.f23765U, this.f23743h);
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
        C6314jj c6314jj = this.f23766V;
        if (c6314jj == null) {
            return false;
        }
        return c6314jj.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6314jj c6314jj = this.f23766V;
            if (c6314jj == null) {
                return;
            }
            c6314jj.m22495a(map);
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
            C6314jj c6314jj = this.f23766V;
            if (c6314jj == null) {
                return;
            }
            c6314jj.m22499b(map);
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
            C6314jj c6314jj = this.f23766V;
            if (c6314jj != null) {
                c6314jj.m22489a();
                this.f23766V = null;
            }
            m20910Q0();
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
        C6314jj c6314jj = this.f23766V;
        if (c6314jj == null) {
            return null;
        }
        return c6314jj.m22504d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: s */
    public String mo20401s() {
        if (this.f23767W == null) {
            return null;
        }
        return this.f23767W.getEcpm() + "";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f23766V == null) {
            return;
        }
        m20819G0();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: b */
    public void mo20858b(int i) {
        C6314jj c6314jj = this.f23766V;
        if (c6314jj == null) {
            return;
        }
        c6314jj.m22491a(this.f23768X, i);
    }

    /* JADX INFO: renamed from: b */
    private void m20927b(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2) {
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean3 = shakeViewBean != null ? shakeViewBean : shakeViewBean2;
        int regulatoryAngle = shakeViewBean3.getRegulatoryAngle();
        C6742wn c6742wn = this.f23777g0;
        if (c6742wn != null) {
            c6742wn.m25537g(regulatoryAngle);
            C6217g5 c6217g5 = this.f23720E;
            if (c6217g5 != null) {
                this.f23777g0.m25517a(c6217g5.m21442b());
            }
        }
        AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeView = shakeViewBean2.getCoolShakeView();
        if (coolShakeView == null) {
            if (m20924a(shakeViewBean, shakeViewBean2)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView = shakeViewBean3.getAliaseShakeView();
                if (aliaseShakeView != null) {
                    this.f23777g0.m25520a(aliaseShakeView);
                    new Handler().postDelayed(new e(shakeViewBean3), AbstractC6555rl.m24189b(aliaseShakeView.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f23779i0 = true;
            this.f23777g0.m25522a(shakeViewBean3);
            return;
        }
        if (m20928b(coolShakeView.getCoolTime())) {
            this.f23780j0 = coolShakeView.getFeedback();
            this.f23777g0.m25521a(coolShakeView);
            return;
        }
        if (m20932c(coolShakeView.getUserProtectTime())) {
            this.f23780j0 = coolShakeView.getFeedback();
            this.f23777g0.m25521a(coolShakeView);
        } else {
            if (m20924a(shakeViewBean, shakeViewBean2)) {
                AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeView2 = shakeViewBean3.getAliaseShakeView();
                if (aliaseShakeView2 != null) {
                    this.f23777g0.m25520a(aliaseShakeView2);
                    new Handler().postDelayed(new f(shakeViewBean3), AbstractC6555rl.m24189b(aliaseShakeView2.getPassivationTime()));
                    return;
                }
                return;
            }
            this.f23779i0 = true;
            this.f23777g0.m25522a(shakeViewBean3);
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
    public void mo20848a(ViewGroup viewGroup, List list) {
        this.f23768X = viewGroup;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m20916a((View) it.next());
            }
        }
        C6314jj c6314jj = this.f23766V;
        if (c6314jj == null) {
            return;
        }
        c6314jj.m22432a(this.f23768X);
    }

    /* JADX INFO: renamed from: a */
    private void m20916a(View view) {
        if (view == null) {
            return;
        }
        String[] strArr = new String[4];
        view.setOnClickListener(new b(strArr));
        view.setOnTouchListener(new c(strArr));
    }

    /* JADX INFO: renamed from: c */
    private boolean m20932c(long j) {
        try {
            return System.currentTimeMillis() - AbstractC6670vo.m25099a(this.f23765U).longValue() < j;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20853a(BZUnifiedAdActionData bZUnifiedAdActionData) {
        try {
            if (this.f23766V != null && this.f23768X != null && bZUnifiedAdActionData != null) {
                C6342kj c6342kj = new C6342kj();
                c6342kj.m22578a(bZUnifiedAdActionData.getType());
                int downX = bZUnifiedAdActionData.getDownX();
                int downY = bZUnifiedAdActionData.getDownY();
                int upX = bZUnifiedAdActionData.getUpX();
                int upY = bZUnifiedAdActionData.getUpY();
                int[] iArr = new int[2];
                this.f23768X.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = downY + i2;
                c6342kj.m22583c(String.valueOf(downX));
                c6342kj.m22585d(String.valueOf(downY));
                c6342kj.m22579a(String.valueOf(downX + i));
                c6342kj.m22581b(String.valueOf(i3));
                c6342kj.m22591g(String.valueOf(upX));
                c6342kj.m22593h(String.valueOf(upY));
                c6342kj.m22587e(String.valueOf(i + upX));
                c6342kj.m22589f(String.valueOf(i2 + upY));
                m20915a(0, c6342kj);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m20915a(int i, C6342kj c6342kj) {
        try {
            try {
                View view = this.f23781k0;
                if (view != null) {
                    view.setVisibility(4);
                }
                if (i == 0) {
                    this.f23774d0 = true;
                }
                this.f23773c0 = true;
                this.f23766V.m22433a(this.f23768X, c6342kj);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m20913a(List list, String str) {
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
    private boolean m20924a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2) {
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

    /* JADX INFO: renamed from: b */
    private boolean m20928b(long j) {
        long jLongValue = ((Long) AbstractC6236go.m21583a(this.f23765U, this.f23778h0, (Object) 0L)).longValue();
        return jLongValue != 0 && System.currentTimeMillis() - jLongValue < j;
    }

    /* JADX INFO: renamed from: a */
    private void m20922a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2, View view) {
        if (this.f23780j0 == -1) {
            this.f23780j0 = shakeViewBean2.getFeedback();
            if (shakeViewBean != null) {
                this.f23780j0 = shakeViewBean.getFeedback();
            }
        }
        if (this.f23780j0 == 0 || view == null || this.f23777g0 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ShakeArcView shakeArcView = new ShakeArcView(this.f23765U);
            shakeArcView.setLineRadius(5);
            int i = (int) (((double) marginLayoutParams.width) * 0.5d);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i);
            layoutParams2.leftMargin = marginLayoutParams.leftMargin + (((marginLayoutParams.width - i) - 12) / 2);
            layoutParams2.topMargin = (int) (((double) marginLayoutParams.topMargin) + (((double) marginLayoutParams.height) * 0.08d));
            this.f23768X.addView(shakeArcView, layoutParams2);
            this.f23777g0.m25524a(shakeArcView, this.f23780j0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20921a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        if (shakeViewBean == null) {
            return;
        }
        int sensorParam = shakeViewBean.getSensorParam();
        int compliantAngle = shakeViewBean.getCompliantAngle();
        int isUnidirection = shakeViewBean.getIsUnidirection();
        boolean zIsReturnAngle = shakeViewBean.isReturnAngle();
        C6314jj c6314jj = this.f23766V;
        Map mapM22519r = c6314jj != null ? c6314jj.m22519r() : null;
        C6742wn c6742wn = this.f23777g0;
        if (c6742wn == null) {
            return;
        }
        c6742wn.m25519a(sensorParam, compliantAngle, zIsReturnAngle, isUnidirection, mapM22519r);
    }
}
