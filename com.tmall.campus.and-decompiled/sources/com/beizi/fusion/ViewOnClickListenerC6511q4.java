package com.beizi.fusion;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.beizi.fusion.C6346kn;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6742wn;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.q4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6511q4 extends AbstractC6510q3 implements C6742wn.c, C6346kn.d, View.OnClickListener {

    /* JADX INFO: renamed from: D0 */
    private ViewGroup f25894D0;

    /* JADX INFO: renamed from: E0 */
    private FrameLayout f25895E0;

    /* JADX INFO: renamed from: F0 */
    private C6420mp f25896F0;

    /* JADX INFO: renamed from: G0 */
    private InterfaceC6497pi f25897G0;

    /* JADX INFO: renamed from: H0 */
    private AdSpacesBean.BuyerBean.ShakeViewBean f25898H0;

    /* JADX INFO: renamed from: I0 */
    private AdSpacesBean.BuyerBean.ScrollClickBean f25899I0;

    /* JADX INFO: renamed from: J0 */
    private List f25900J0;

    /* JADX INFO: renamed from: K0 */
    private Boolean f25901K0;

    /* JADX INFO: renamed from: com.beizi.fusion.q4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6441ni {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        /* JADX INFO: renamed from: a */
        public void mo21436a(InterfaceC6497pi interfaceC6497pi) {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onAdLoaded()");
            ViewOnClickListenerC6511q4.this.f23745j = EnumC6102c2.ADLOAD;
            ViewOnClickListenerC6511q4 viewOnClickListenerC6511q4 = ViewOnClickListenerC6511q4.this;
            viewOnClickListenerC6511q4.f25901K0 = Boolean.valueOf(viewOnClickListenerC6511q4.f25896F0.m22520s());
            if (ViewOnClickListenerC6511q4.this.f25896F0.m22518q() != null) {
                try {
                    ViewOnClickListenerC6511q4 viewOnClickListenerC6511q42 = ViewOnClickListenerC6511q4.this;
                    viewOnClickListenerC6511q42.m20841a(Double.parseDouble(viewOnClickListenerC6511q42.f25896F0.m22518q()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            ViewOnClickListenerC6511q4.this.m20871g0();
            if (interfaceC6497pi == null) {
                ViewOnClickListenerC6511q4.this.m20842a(-991);
            } else {
                ViewOnClickListenerC6511q4.this.f25897G0 = interfaceC6497pi;
                ViewOnClickListenerC6511q4.this.m23919Z0();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6441ni
        public void onAdFailed(int i) {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onAdFailed: " + i);
            ViewOnClickListenerC6511q4.this.m20854a(String.valueOf(i), i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6397mi {
        public c() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            ViewOnClickListenerC6511q4.this.m23908N0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onAdWillLeaveApplication");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6397mi {
        public d() {
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: a */
        public void mo21434a() {
            ViewOnClickListenerC6511q4.this.m23908N0();
        }

        @Override // com.beizi.fusion.InterfaceC6397mi
        /* JADX INFO: renamed from: b */
        public void mo21435b() {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onAdWillLeaveApplication");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6552ri {
        public e() {
        }

        @Override // com.beizi.fusion.InterfaceC6552ri
        public void onAdShown() {
            ViewOnClickListenerC6511q4.this.m23909O0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6511q4.this.m23945c("optimize");
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements ViewTreeObserver.OnGlobalLayoutListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroup viewGroup = ViewOnClickListenerC6511q4.this.f25857e0;
            if (viewGroup == null) {
                return;
            }
            viewGroup.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            ViewOnClickListenerC6511q4.this.m23949k1();
            ViewOnClickListenerC6511q4.this.m23948j1();
        }
    }

    public ViewOnClickListenerC6511q4(Context context, long j, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, int i) {
        super(context, j, buyerBean, forwardBean, abstractC6426n3, i);
        this.f25900J0 = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public void m23948j1() {
        AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f25899I0;
        if (scrollClickBean == null || this.f25876x0 == null || scrollClickBean.getPosition() == null) {
            return;
        }
        String scrollClickUuid = this.f25899I0.getScrollClickUuid();
        AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBeanM23933a = m23933a(this.f25899I0.getOrderData(), this.f25896F0.m22501c());
        if (orderDataScrollViewOrderBeanM23933a != null) {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClick = orderDataScrollViewOrderBeanM23933a.getScrollClick();
            if (scrollClick != null) {
                scrollClickUuid = scrollClick.getScrollClickUuid();
            }
            this.f25876x0.m22612a(orderDataScrollViewOrderBeanM23933a.getScrollClick());
        } else {
            this.f25876x0.m22612a(this.f25899I0);
        }
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setScrollClickUuid(scrollClickUuid);
            m20822I0();
        }
        this.f25876x0.m22613a(this.f25901K0);
        View viewM22609a = this.f25876x0.m22609a(AbstractC6670vo.m25103b(this.f25873u0, this.f25857e0.getWidth()), AbstractC6670vo.m25103b(this.f25873u0, this.f25857e0.getHeight()), this.f25899I0.getPosition());
        if (viewM22609a != null) {
            ViewGroup.LayoutParams layoutParams = viewM22609a.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                layoutParams2.topMargin = marginLayoutParams.topMargin;
                try {
                    this.f25857e0.addView(viewM22609a, layoutParams2);
                    this.f25876x0.m22611a(this);
                    m23921a(this.f25857e0, this.f25899I0.getScrollDirection(), this.f25899I0.getScrollDistance(), this);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public void m23949k1() {
        if (m20832P() || C6508q1.m23854i().m23881v()) {
            return;
        }
        if (this.f25875w0 == null) {
            this.f25875w0 = new C6742wn(this.f25873u0);
        }
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f25898H0;
        if (shakeViewBean == null || this.f25875w0 == null || shakeViewBean.getPosition() == null) {
            return;
        }
        String shakeViewUuid = this.f25898H0.getShakeViewUuid();
        AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM23941b = m23941b(this.f25898H0.getOrderData(), this.f25896F0.m22501c());
        if (orderDataShakeViewBeanM23941b != null) {
            AdSpacesBean.BuyerBean.ShakeViewBean shakeView = orderDataShakeViewBeanM23941b.getShakeView();
            if (shakeView != null) {
                shakeViewUuid = shakeView.getShakeViewUuid();
            }
            this.f25875w0.m25522a(orderDataShakeViewBeanM23941b.getShakeView());
        } else {
            this.f25875w0.m25522a(this.f25898H0);
        }
        EventBean eventBean = this.f23737b;
        if (eventBean != null) {
            eventBean.setShakeViewUuid(shakeViewUuid);
            m20822I0();
        }
        this.f25875w0.m25526a(this.f25901K0);
        View viewM25516a = this.f25875w0.m25516a(AbstractC6670vo.m25103b(this.f25873u0, this.f25857e0.getWidth()), AbstractC6670vo.m25103b(this.f25873u0, this.f25857e0.getHeight()), this.f25898H0.getPosition());
        if (viewM25516a != null) {
            ViewGroup.LayoutParams layoutParams = viewM25516a.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(marginLayoutParams.width, marginLayoutParams.height);
                layoutParams2.leftMargin = marginLayoutParams.leftMargin;
                layoutParams2.topMargin = marginLayoutParams.topMargin;
                try {
                    this.f25857e0.addView(viewM25516a, layoutParams2);
                    this.f25875w0.m25525a(this);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    private void m23950l1() {
        if (this.f25896F0 == null) {
            m20809B();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("shakeViewBean != null ? ");
        sb.append(this.f25898H0 != null);
        AbstractC6396mh.m23008a("BeiZis", sb.toString());
        this.f25857e0.removeAllViews();
        this.f25857e0.getViewTreeObserver().addOnGlobalLayoutListener(new g());
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: P0 */
    public void mo23910P0() {
        if (AbstractC6555rl.m24188a(this.f25844A0.getCec())) {
            m23945c("regionalClick");
        } else {
            m23916V0();
        }
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: Q0 */
    public String mo23911Q0() {
        ArrayList arrayListMo20616l;
        String strMo20615k = this.f25897G0.mo20615k();
        return (!TextUtils.isEmpty(strMo20615k) || (arrayListMo20616l = this.f25897G0.mo20616l()) == null || arrayListMo20616l.size() < 3) ? strMo20615k : (String) arrayListMo20616l.get(2);
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: R0 */
    public String mo23912R0() {
        return this.f25897G0.mo20604d();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: S */
    public boolean mo20392S() {
        C6420mp c6420mp = this.f25896F0;
        if (c6420mp == null) {
            return false;
        }
        return c6420mp.m22523v();
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: S0 */
    public String mo23913S0() {
        return this.f25897G0.getIconUrl();
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: T0 */
    public int mo23914T0() {
        return C5985R.layout.beizi_layout_unified_view;
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: U0 */
    public String mo23915U0() {
        return this.f25897G0.mo20595b();
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: X0 */
    public void mo23918X0() {
        super.mo23918X0();
        this.f25894D0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.fl_container_mask);
    }

    @Override // com.beizi.fusion.C6346kn.d
    /* JADX INFO: renamed from: a */
    public void mo22374a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: b1 */
    public void mo23924b1() {
        m20896v0();
        AbstractC6801yq.m26191b(this.f25873u0, this.f23743h);
        m20898w0();
        Log.d("BeiZis", mo20402x() + ":requestAd:" + this.f23743h + "====" + this.f23744i + "===" + this.f25867o0);
        long j = this.f25867o0;
        if (j > 0) {
            this.f23727L.sendEmptyMessageDelayed(1, j);
        } else {
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null && abstractC6426n3.m23266n() < 1 && this.f23739d.m23277z() != 2) {
                mo20389A0();
            }
        }
        this.f25876x0 = new C6346kn(this.f25873u0);
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: c1 */
    public void mo23925c1() {
        this.f25898H0 = this.f23740e.getShakeView();
        this.f25899I0 = this.f23740e.getScrollClick();
        C6420mp c6420mp = new C6420mp(this.f25873u0, this.f23744i, new a());
        this.f25896F0 = c6420mp;
        c6420mp.m22500b(true);
        if ("S2S".equals(m20879l())) {
            this.f25896F0.m22502c(m20879l());
            AbstractC6426n3 abstractC6426n3 = this.f23739d;
            if (abstractC6426n3 != null) {
                String strM23269q = abstractC6426n3.m23269q();
                if (!TextUtils.isEmpty(strM23269q)) {
                    this.f25896F0.m22498b(strM23269q);
                }
            }
        }
        AbstractC6426n3 abstractC6426n32 = this.f23739d;
        if (abstractC6426n32 != null) {
            this.f25896F0.m22503c(abstractC6426n32.m23276y());
            this.f25896F0.m22505d(this.f23739d.m23274v());
        }
        this.f25896F0.mo20142w();
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: d1 */
    public void mo23926d1() {
        m23950l1();
        List list = this.f25900J0;
        if (list == null || list.size() <= 0) {
            AbstractC6580si.m24495a(this.f25897G0, this.f25895E0, new d());
        } else {
            AbstractC6580si.m24497a(this.f25897G0, this.f25895E0, this.f25900J0, new c());
        }
        C6420mp c6420mp = this.f25896F0;
        if (c6420mp != null) {
            c6420mp.m23143a(this.f25895E0, new e());
        }
        if (AbstractC6555rl.m24188a(this.f25844A0.getRmc())) {
            new Handler().postDelayed(new f(), (long) ((Math.random() * 1000.0d) + 1000.0d));
        }
    }

    @Override // com.beizi.fusion.AbstractC6510q3, com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public void mo20396g() {
        InterfaceC6497pi interfaceC6497pi = this.f25897G0;
        if (interfaceC6497pi != null) {
            interfaceC6497pi.destroy();
        }
        C6420mp c6420mp = this.f25896F0;
        if (c6420mp != null) {
            c6420mp.m22489a();
        }
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: h1 */
    public void mo23929h1() {
        this.f25853a0.removeAllViews();
        this.f25853a0.addView(this.f25895E0, new FrameLayout.LayoutParams(-1, -1));
        this.f25894D0.setLayoutParams(this.f25853a0.getLayoutParams());
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: i1 */
    public void mo23930i1() {
        if (this.f25897G0 == null) {
            m20842a(-991);
        } else {
            C6549rf.m24132a((Context) null).m24138a(this.f25897G0.getImageUrl(), new b());
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: n */
    public String mo20399n() {
        C6420mp c6420mp = this.f25896F0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22504d();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m23945c("regionalClick");
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: p */
    public JSONObject mo20400p() {
        C6420mp c6420mp = this.f25896F0;
        if (c6420mp == null) {
            return null;
        }
        return c6420mp.m22513l();
    }

    @Override // com.beizi.fusion.AbstractC6510q3, com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public String mo20402x() {
        return "BEIZI";
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: z */
    public void mo20403z() {
        if (!m20826L() || this.f25896F0 == null) {
            return;
        }
        m20819G0();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {
        public b() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            ViewOnClickListenerC6511q4 viewOnClickListenerC6511q4 = ViewOnClickListenerC6511q4.this;
            viewOnClickListenerC6511q4.f25895E0 = AbstractC6580si.m24493a(viewOnClickListenerC6511q4.f25873u0, bitmap, viewOnClickListenerC6511q4.f25897G0);
            ViewOnClickListenerC6511q4.this.m23917W0();
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
            Log.d("BeiZis", "showBeiZiUnifiedCustomAd onBitmapLoadFailed");
            ViewOnClickListenerC6511q4.this.m20854a("sdk custom error ".concat("onBitmapLoadFailed"), 99991);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m23945c(String str) {
        try {
            if (this.f25896F0 != null) {
                this.f23737b.setClickType(str);
                m20822I0();
                AbstractC6396mh.m23008a("BeiZis", "enter showBeiZiUnifiedCustomAd clickUnifiedAd clickEventType:" + str);
                int[] iArr = new int[2];
                this.f25895E0.getLocationOnScreen(iArr);
                this.f25895E0.measure(0, 0);
                int[] iArrM24190b = AbstractC6555rl.m24190b(this.f25895E0.getMeasuredWidth() / 2, this.f25895E0.getMeasuredHeight() / 2);
                AbstractC6580si.m24496a(this.f25897G0, this.f25895E0, String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), 2);
            }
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
            C6420mp c6420mp = this.f25896F0;
            if (c6420mp == null) {
                return;
            }
            c6420mp.m22499b(map);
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

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m23941b(List list, String str) {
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

    @Override // com.beizi.fusion.C6346kn.d
    /* JADX INFO: renamed from: b */
    public void mo22375b() {
        if (this.f25899I0 != null) {
            AbstractC6396mh.m23008a("BeiZis", "enter showBeiZiUnifiedCustomAd onScrollDistanceMeet  ");
            m23945c("scroll");
        }
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: b */
    public void mo23923b(boolean z) {
        boolean zM24188a = AbstractC6555rl.m24188a(this.f25844A0.getSlc());
        boolean zM24188a2 = AbstractC6555rl.m24188a(this.f25844A0.getSlac());
        if (z && zM24188a) {
            m23945c("regionalClick");
        } else if (!z && zM24188a2) {
            m23945c("regionalClick");
        } else {
            m23916V0();
        }
    }

    @Override // com.beizi.fusion.AbstractC6510q3
    /* JADX INFO: renamed from: a */
    public void mo23922a(List list) {
        List<String> clickView = this.f25844A0.getClickView();
        if (clickView != null && clickView.size() > 0) {
            if (!clickView.contains("bg") && !clickView.contains("ad") && !clickView.contains("image")) {
                this.f25894D0.setVisibility(0);
            } else {
                this.f25894D0.setVisibility(8);
            }
            this.f25900J0.clear();
            this.f25900J0.addAll(list);
            return;
        }
        this.f25894D0.setVisibility(0);
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: c */
    public void mo20394c(Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        try {
            C6420mp c6420mp = this.f25896F0;
            if (c6420mp == null) {
                return;
            }
            c6420mp.m22495a(map);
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

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean m23933a(List list, String str) {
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

    @Override // com.beizi.fusion.C6742wn.c
    /* JADX INFO: renamed from: a */
    public void mo20956a() {
        AbstractC6396mh.m23008a("BeiZis", "enter showBeiZiUnifiedCustomAd onShakeHappened  ");
        m23945c("shake");
    }
}
