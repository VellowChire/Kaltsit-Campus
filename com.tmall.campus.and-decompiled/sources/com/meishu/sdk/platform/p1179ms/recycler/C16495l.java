package com.meishu.sdk.platform.p1179ms.recycler;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.recycler.C15931d;
import com.meishu.sdk.core.p1175ad.recycler.DownloadStatusListener;
import com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16066b;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16083g1;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16097l0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16122t1;
import com.meishu.sdk.core.utils.DownloadUtils;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.core.view.FeedAdOverlayManager;
import com.meishu.sdk.core.view.PositionView;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPoint;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.recycler.C16503t;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l */
/* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16495l implements RecyclerAdData {

    /* JADX INFO: renamed from: p */
    public static int f61323p = 250;

    /* JADX INFO: renamed from: a */
    public final MsCustomVideo f61324a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16229b f61325b;

    /* JADX INFO: renamed from: c */
    public C16486c f61326c;

    /* JADX INFO: renamed from: d */
    public RecylcerAdInteractionListener f61327d;

    /* JADX INFO: renamed from: e */
    public boolean f61328e;

    /* JADX INFO: renamed from: f */
    public int f61329f;

    /* JADX INFO: renamed from: g */
    public boolean f61330g;

    /* JADX INFO: renamed from: h */
    public DownloadStatusListener f61331h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f61332i;

    /* JADX INFO: renamed from: j */
    public int f61333j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f61334k;

    /* JADX INFO: renamed from: m */
    public WeakReference<Activity> f61336m;

    /* JADX INFO: renamed from: n */
    public int f61337n;

    /* JADX INFO: renamed from: l */
    public boolean f61335l = false;

    /* JADX INFO: renamed from: o */
    public ViewTreeObserver.OnScrollChangedListener f61338o = new e();

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$a */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f61339a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Rect f61340b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecylcerAdInteractionListener f61341c;

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
        public class C26196a implements ShakeUtil.InterfaceC16509c {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ long f61343a;

            public C26196a(long j) {
                this.f61343a = j;
            }

            @Override // com.meishu.sdk.platform.p1179ms.splash.ShakeUtil.InterfaceC16509c
            public void onShake(int i, boolean z, int i2, ShakeResult shakeResult) {
                RecylcerAdInteractionListener recylcerAdInteractionListener;
                ShakeUtil.getInstance().m72282a(C16495l.this.f61329f);
                if (C16495l.this.f61325b.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = a.this.f61341c) != null) {
                    recylcerAdInteractionListener.onAdClicked();
                }
                if (shakeResult != null) {
                    shakeResult.setTotalTurnTime(System.currentTimeMillis() - this.f61343a);
                }
                C16495l.this.f61325b.mo72070a().setClkActType(i);
                C16495l.this.f61325b.mo72070a().setClkPower(i2);
                C16495l.this.f61325b.mo72070a().setShakeResult(shakeResult);
                C16078f.m71862a(C16495l.this.f61325b, i2 >= 50);
            }
        }

        public a(ViewGroup viewGroup, Rect rect, RecylcerAdInteractionListener recylcerAdInteractionListener) {
            this.f61339a = viewGroup;
            this.f61340b = rect;
            this.f61341c = recylcerAdInteractionListener;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!this.f61339a.getGlobalVisibleRect(this.f61340b)) {
                return true;
            }
            if (((long) this.f61340b.height()) * ((long) this.f61340b.width()) >= ((long) this.f61339a.getHeight()) * ((long) this.f61339a.getWidth()) * 0.3d) {
                C16495l c16495l = C16495l.this;
                if (!c16495l.f61328e) {
                    c16495l.f61328e = true;
                    C16495l.this.f61325b.mo72070a().setMonitorUrl(C16088i0.m71911a(C16495l.this.f61325b.mo72070a().getMonitorUrl(), this.f61339a, (View) null));
                    C16484a c16484a = C16495l.this.f61326c.f61229c;
                    if (c16484a != null) {
                        c16484a.onADExposure();
                        RecylcerAdInteractionListener recylcerAdInteractionListener = this.f61341c;
                        if (recylcerAdInteractionListener != null) {
                            recylcerAdInteractionListener.onAdExposure();
                        }
                    }
                    C16495l.this.f61325b.mo72070a().f60684B = true;
                    if (C16084h.m71897c(C16495l.this.f61325b.mo72070a().getAct_type())) {
                        int iM71896b = C16084h.m71896b(C16495l.this.f61325b.mo72070a().getAct_type());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ShakeUtil.getInstance().m72286a(C16495l.this.f61325b.mo72070a().getPosId(), C16495l.this.f61325b.mo72070a().getLoadedTime(), C16495l.this.f61325b.mo72070a().getDclk());
                        ShakeUtil shakeUtil = ShakeUtil.getInstance();
                        int power_index = C16495l.this.f61325b.mo72070a().getPower_index();
                        int power_index2 = C16495l.this.f61325b.mo72070a().getPower_index();
                        long power_delay = C16495l.this.f61325b.mo72070a().getPower_delay();
                        int power_count = C16495l.this.f61325b.mo72070a().getPower_count();
                        C16495l c16495l2 = C16495l.this;
                        shakeUtil.m72283a(power_index, power_index2, iM71896b, power_delay, power_count, c16495l2.f61329f, c16495l2.f61325b.mo72070a().getEcpm(), new C26196a(jCurrentTimeMillis));
                        ShakeUtil.getInstance().m72287a(true);
                    }
                    this.f61339a.getViewTreeObserver().removeOnPreDrawListener(this);
                    C16495l c16495l3 = C16495l.this;
                    ViewGroup viewGroup = this.f61339a;
                    c16495l3.getClass();
                    try {
                        WeakReference<Activity> weakReference = c16495l3.f61336m;
                        Activity activity = weakReference != null ? weakReference.get() : null;
                        if (activity != null && viewGroup != null) {
                            FeedAdOverlayManager.getInstance().addOverlay(activity, viewGroup, ((RecyclerMixAdLoader) c16495l3.f61326c.getAdLoader()).getPosId(), C16495l.f61323p, c16495l3.f61325b.mo72070a(), c16495l3.m72266e(), new C16496m(c16495l3, viewGroup));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$b */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class b implements TouchAdContainer.OnWindownEventListener {
        public b() {
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onAttachedToWindow() {
            ShakeUtil.getInstance().m72284a(C16495l.this.f61329f, true);
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onDetachedFromWindow() {
            ShakeUtil.getInstance().m72284a(C16495l.this.f61329f, false);
        }

        @Override // com.meishu.sdk.core.view.TouchAdContainer.OnWindownEventListener
        public void onWindowFocusChanged(boolean z) {
            if (z) {
                ShakeUtil.getInstance().m72284a(C16495l.this.f61329f, true);
            } else {
                ShakeUtil.getInstance().m72284a(C16495l.this.f61329f, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$c */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f61346a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16503t.a f61347b;

        public c(List list, C16503t.a aVar) {
            this.f61346a = list;
            this.f61347b = aVar;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 0) {
                    for (int i = 0; i < this.f61346a.size(); i++) {
                        if (C16122t1.m71985a((View) this.f61346a.get(i), motionEvent.getRawX(), motionEvent.getRawY())) {
                            C16503t.m72275a(C16495l.this.m72266e(), motionEvent, this.f61347b);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$d */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class d extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f61349a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f61350b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f61351c;

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$d$a */
        /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
        public class a implements InterfaceC16500q {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16504u f61353a;

            public a(C16504u c16504u) {
                this.f61353a = c16504u;
            }

            @Override // com.meishu.sdk.platform.p1179ms.recycler.InterfaceC16500q
            /* JADX INFO: renamed from: a */
            public void mo72257a(ViewGroup viewGroup, float f, float f2, long j, float f3, float f4, int i) {
                d dVar = d.this;
                C16495l.this.m72263a(dVar.f61349a, f, f2, j, f3, f4, i, !this.f61353a.m72276a());
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$d$b */
        /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
        public class b extends ViewOnTouchListenerC16501r {
            public b(View view, int i, List list) {
                super(view, i, list);
            }

            @Override // com.meishu.sdk.platform.p1179ms.recycler.ViewOnTouchListenerC16501r
            /* JADX INFO: renamed from: a */
            public void mo72258a(float f, float f2, long j, float f3, float f4, int i) {
                d dVar = d.this;
                C16495l.this.m72263a(dVar.f61349a, f, f2, j, f3, f4, i, true);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$d$c */
        /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
        public class c implements View.OnTouchListener {
            public c() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                try {
                    if (motionEvent.getAction() == 0) {
                        C16495l.this.m72264c();
                    } else if (motionEvent.getAction() == 1) {
                        C16495l.this.getClass();
                        float f = C16495l.this.f61334k.getContext().getResources().getDisplayMetrics().density;
                        float f2 = C16503t.f61393d;
                        float fMax = (f2 <= 0.0f || C16503t.f61394e <= 0.0f) ? 0.0f : Math.max(Math.abs(f2 - motionEvent.getRawX()), Math.abs(C16503t.f61394e - motionEvent.getRawY()));
                        if (fMax > C16495l.this.f61333j) {
                            LogUtil.dev("MeishuRecyclerAdDataAda", "use rawXY");
                        }
                        C16495l.this.f61333j = (int) Math.max(r3.f61333j, fMax);
                        TouchPoint touchPointM72272a = C16503t.m72272a(C16495l.this.m72266e(), motionEvent, f, C16495l.this.f61333j);
                        if (touchPointM72272a == null) {
                            return false;
                        }
                        d dVar = d.this;
                        C16495l c16495l = C16495l.this;
                        int i = c16495l.f61333j;
                        if (i / f > C16495l.f61323p) {
                            float f3 = touchPointM72272a.downX;
                            if (f3 > 0.0f) {
                                float f4 = touchPointM72272a.downY;
                                if (f4 > 0.0f) {
                                    c16495l.m72263a(dVar.f61349a, f3, f4, touchPointM72272a.downTime, touchPointM72272a.upX, touchPointM72272a.upY, i, true);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        }

        public d(ViewGroup viewGroup, boolean z, List list) {
            this.f61349a = viewGroup;
            this.f61350b = z;
            this.f61351c = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            View view;
            try {
                ViewGroup viewGroup = this.f61349a;
                List list = null;
                list = null;
                if (viewGroup != null) {
                    try {
                        view = (View) viewGroup.getParent();
                        for (int i = 0; view != null && i < 10; i++) {
                            if ((view instanceof RecyclerView) || (view instanceof ListView) || (view instanceof ScrollView) || (view instanceof NestedScrollView)) {
                                break;
                            }
                            if (!(view.getParent() instanceof View)) {
                                break;
                            }
                            view = (View) view.getParent();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    view = null;
                } else {
                    view = null;
                }
                C16504u c16504u = new C16504u(view);
                if (c16504u.f61398a && !C16115r0.m71976c()) {
                    new C16499p(C16495l.this.f61334k, c16504u.m72276a() ? view : null).m72268a(this.f61349a, C16495l.f61323p, new a(c16504u));
                    return;
                }
                if (view != null) {
                    view.setOnTouchListener(new c());
                    return;
                }
                try {
                    FrameLayout frameLayout = C16495l.this.f61334k;
                    View childAt = this.f61349a.getChildAt(0);
                    int i2 = C16495l.f61323p;
                    if (this.f61350b && C16495l.this.f61335l) {
                        list = this.f61351c;
                    }
                    frameLayout.setOnTouchListener(new b(childAt, i2, list));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$e */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class e implements ViewTreeObserver.OnScrollChangedListener {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (C16503t.f61391b <= 0.0f || C16503t.f61392c <= 0.0f || !C16110p1.m71952a(((RecyclerMixAdLoader) C16495l.this.f61326c.getAdLoader()).getPosId(), C16495l.this.f61325b.mo72070a().getAdp(), C16495l.this.f61325b.mo72070a().getAdg())) {
                    return;
                }
                int[] iArr = new int[2];
                C16495l.this.f61334k.getLocationOnScreen(iArr);
                if (iArr[1] > 0 && C16503t.f61395f == 0) {
                    try {
                        C16503t.m72274a(C16495l.this.m72266e(), iArr[1]);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                C16495l.this.f61333j = Math.abs(C16503t.f61395f - iArr[1]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$f */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class f extends RunnableC16036l {
        public f() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC16229b interfaceC16229b = C16495l.this.f61325b;
            if (interfaceC16229b == null || interfaceC16229b.getMediaView() == null) {
                return;
            }
            C16495l.this.f61325b.getMediaView().start();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.l$g */
    /* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
    public class g extends RunnableC16036l {
        public g() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC16229b interfaceC16229b = C16495l.this.f61325b;
            if (interfaceC16229b == null || interfaceC16229b.getMediaView() == null) {
                return;
            }
            C16495l.this.f61325b.getMediaView().replay();
        }
    }

    public C16495l(C16486c c16486c, InterfaceC16229b interfaceC16229b, int i) {
        this.f61326c = c16486c;
        this.f61325b = interfaceC16229b;
        this.f61337n = i;
        this.f61324a = new MsCustomVideo(interfaceC16229b.mo72070a());
        if (this.f61329f == 0) {
            this.f61329f = ShakeUtil.getInstance().m72289b();
        }
        try {
            AdType adType = AdType.FEED_MIX;
            adType.value();
            C16084h.m71895a();
            interfaceC16229b.mo72070a().setAct_type(C16084h.m71894a(interfaceC16229b.mo72070a().getAct_type(), adType.value()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (interfaceC16229b.mo72070a().getPower_index() > 0) {
            f61323p = interfaceC16229b.mo72070a().getPower_index() * 5;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindAdToView(Context context, ViewGroup viewGroup, List<View> list, RecylcerAdInteractionListener recylcerAdInteractionListener) {
        try {
            if (viewGroup == null) {
                LogUtil.m71802e("MeishuRecyclerAdDataAda", "adContainer is null");
                return;
            }
            C16110p1.m71953b(this.f61325b.mo72070a().getEventUrl());
            this.f61327d = recylcerAdInteractionListener;
            Rect rect = new Rect();
            Activity activity = context instanceof Activity ? (Activity) context : viewGroup.getContext() instanceof Activity ? (Activity) viewGroup.getContext() : null;
            if (activity != null) {
                try {
                    if (!this.f61330g && Build.VERSION.SDK_INT >= 29) {
                        this.f61330g = true;
                        activity.registerActivityLifecycleCallbacks(new C16497n(this));
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            this.f61336m = new WeakReference<>(activity);
            FeedAdOverlayManager.getInstance().updateAdContainer(m72266e(), viewGroup);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(new a(viewGroup, rect, recylcerAdInteractionListener));
            ViewGroup[] viewGroupArrM71658a = C15931d.m71658a(viewGroup, C16495l.class, TouchAdContainer.class);
            ViewGroup viewGroup2 = viewGroupArrM71658a[1];
            if (viewGroup2 == null) {
                viewGroup2 = viewGroupArrM71658a[0];
                ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
                if (viewGroup3 == null) {
                    try {
                        LogUtil.m71801d("", new String(C16083g1.m71890a("c2VsZiByZW5kZXIgYmluZEFkVG9WaWV3LCBUaGUgYWRDb250YWluZXIgbXVzdCBiZSBpbnNlcnRlZCBpbnRvIHRoZSBwYWdlIGxheW91dC4=")));
                    } catch (Throwable unused) {
                    }
                } else {
                    int iIndexOfChild = viewGroup3.indexOfChild(viewGroup2);
                    ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                    viewGroup3.removeView(viewGroup2);
                    TouchAdContainer touchAdContainer = new TouchAdContainer(viewGroup2.getContext());
                    touchAdContainer.setTouchPositionListener(new TouchPositionListener(this.f61325b));
                    touchAdContainer.addView(viewGroup2, layoutParams2);
                    touchAdContainer.setId(viewGroup2.getId());
                    if (AdSdk.adConfig().showFeedAdLogo()) {
                        try {
                            ImageView imageView = new ImageView(viewGroup2.getContext());
                            imageView.setAdjustViewBounds(true);
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, (int) ((viewGroup2.getContext().getResources().getDisplayMetrics().density * 13.0f) + 0.5f));
                            layoutParams3.gravity = 85;
                            imageView.setImageDrawable(context.getResources().getDrawable(C15841R.drawable.ms_ad));
                            touchAdContainer.addView(imageView, layoutParams3);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    C16110p1.m71946a(viewGroup2, this.f61325b.mo72070a().getPosId(), this.f61325b.mo72070a().getLoadedTime());
                    viewGroup3.addView(touchAdContainer, iIndexOfChild, layoutParams);
                    viewGroup2 = touchAdContainer;
                }
            } else if (viewGroup2 instanceof TouchAdContainer) {
                ((TouchAdContainer) viewGroup2).setTouchPositionListener(new TouchPositionListener(this.f61325b));
            }
            PositionView positionView = new PositionView(viewGroup.getContext());
            positionView.setTag(Integer.valueOf(this.f61329f));
            positionView.setOnWindownEventListener(new b());
            for (int i = 0; i < viewGroup2.getChildCount(); i++) {
                try {
                    View childAt = viewGroup2.getChildAt(i);
                    if (childAt instanceof PositionView) {
                        viewGroup2.removeView(childAt);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            viewGroup2.addView(positionView, 1, 1);
            m72262a(activity, viewGroup2, list);
            try {
                this.f61325b.mo72070a().getAppendInfo().getHasClicked().m71831a(new C16066b.a() { // from class: com.meishu.sdk.platform.ms.recycler.l$$ExternalSyntheticLambda0
                    @Override // com.meishu.sdk.core.utils.C16066b.a
                    /* JADX INFO: renamed from: a */
                    public final void mo71832a(Object obj, Object obj2) {
                        this.f$0.m72260a((Boolean) obj, (Boolean) obj2);
                    }
                });
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            InterfaceC16229b interfaceC16229b = this.f61325b;
            interfaceC16229b.mo72101a(context, viewGroup2, list, new C16487d(interfaceC16229b, recylcerAdInteractionListener));
            this.f61325b.setInteractionListener(recylcerAdInteractionListener);
            View viewFindViewWithTag = viewGroup2.findViewWithTag("meishu_media_view");
            if (viewFindViewWithTag == null || viewFindViewWithTag.getParent() == null || !(viewFindViewWithTag.getParent() instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
        } catch (Throwable unused2) {
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdRenderFailed();
            }
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindMediaView(ViewGroup viewGroup, RecyclerAdMediaListener recyclerAdMediaListener) {
        try {
            viewGroup.removeAllViews();
            InterfaceC16229b interfaceC16229b = this.f61325b;
            this.f61326c.getContext();
            interfaceC16229b.mo72102a(viewGroup, null, new C16485b((C16233f) this.f61326c.f61198a, recyclerAdMediaListener));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m72264c() {
        C16503t.m72273a();
        this.f61333j = 0;
    }

    /* JADX INFO: renamed from: d */
    public final List<View> m72265d() {
        Method declaredMethod;
        try {
            String str = new String(C16083g1.m71890a("Z3N3"));
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                declaredMethod = this.f61327d.getClass().getDeclaredMethod(str, new Class[0]);
            } catch (Throwable unused) {
                declaredMethod = null;
            }
            if (declaredMethod == null) {
                return null;
            }
            this.f61335l = true;
            declaredMethod.setAccessible(true);
            return (List) declaredMethod.invoke(this.f61327d, new Object[0]);
        } catch (Throwable unused2) {
            return null;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void destroy() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null) {
            return;
        }
        if (interfaceC16229b.getMediaView() != null && (this.f61325b.getMediaView() instanceof NormalMediaView)) {
            ((NormalMediaView) this.f61325b.getMediaView()).m72092d();
        }
        ShakeUtil.getInstance().m72282a(this.f61329f);
        try {
            FeedAdOverlayManager.getInstance().removeOverlay(m72266e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            String[] strArr = this.f61325b.mo72070a().getdUrl();
            String str = (strArr == null || strArr.length <= 0) ? null : strArr[0];
            InterfaceC16229b interfaceC16229b2 = this.f61325b;
            String packageName = (interfaceC16229b2 == null || interfaceC16229b2.mo72070a() == null) ? "" : this.f61325b.mo72070a().getPackageName();
            Map<Integer, C16097l0> map = DownloadUtils.f60038h;
            if (!TextUtils.isEmpty(str)) {
                DownloadUtils.f60040j.remove(str);
            }
            if (TextUtils.isEmpty(packageName)) {
                return;
            }
            DownloadUtils.f60041k.remove(packageName);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m72266e() {
        try {
            return this.f61325b.mo72070a().getReq_id() + "_" + this.f61337n;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getActionText() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().f60690d;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getAdPatternType() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b != null) {
            if (interfaceC16229b.mo72070a().getAdPatternType() == 2) {
                return 2;
            }
            switch (this.f61325b.mo72070a().f60710x) {
                case 1:
                case 2:
                case 6:
                    break;
                case 3:
                case 4:
                    return 11;
                case 5:
                    return 13;
                default:
                    return this.f61325b.getAdPatternType();
            }
        }
        return 12;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public View getAdView() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b != null) {
            return interfaceC16229b.getAdView();
        }
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppIntro() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getApp_intro();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppIntroUrl() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getApp_intor_url();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppName() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getAppName();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public List<MeishuAdInfo.PermissionBean> getAppPermissionList() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) {
            return null;
        }
        return this.f61325b.mo72070a().getApp_permission();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppPremissionUrl() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getApp_permission_url();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppSize() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getApp_size();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getAppVersion() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getApp_ver();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getContent() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().f60689c;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public MsCustomVideo getCustomVideo() {
        return this.f61324a;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        try {
            resultBean.setCid(((C16233f) this.f61326c.f61198a).getCid());
            resultBean.setCat(((C16233f) this.f61326c.f61198a).getCat());
            resultBean.setAderId(((C16233f) this.f61326c.f61198a).getAder_id());
            resultBean.setFromId(((C16233f) this.f61326c.f61198a).getFromId());
            resultBean.setDrawing(((C16233f) this.f61326c.f61198a).getDrawing());
            resultBean.setPid(((C16233f) this.f61326c.f61198a).getPosId());
            resultBean.setReqId(((C16233f) this.f61326c.f61198a).getReq_id());
            resultBean.setPrice(((C16233f) this.f61326c.f61198a).getEcpm());
            resultBean.setEcpm(((C16233f) this.f61326c.f61198a).getEcpm() + "");
            resultBean.setS_ext(((C16233f) this.f61326c.f61198a).getS_ext());
            resultBean.setS_code(((C16233f) this.f61326c.f61198a).getS_code());
            resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61326c.f61198a));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        resultBean.setSdkName("MS");
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getDesc() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return interfaceC16229b != null ? interfaceC16229b.getDesc() : "";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getDeveloper() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getDeveloper();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public long getDuration() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b != null && interfaceC16229b.getMediaView() != null && (this.f61325b.getMediaView() instanceof NormalMediaView)) {
            return ((NormalMediaView) this.f61325b.getMediaView()).getDuration();
        }
        InterfaceC16229b interfaceC16229b2 = this.f61325b;
        if (interfaceC16229b2 == null || interfaceC16229b2.mo72070a() == null) {
            return 0L;
        }
        return this.f61325b.mo72070a().f60711y * 1000;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFrom() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().f60692f;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFromId() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getFromId();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getFromLogo() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getFromLogo();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getHeight() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) {
            return 0;
        }
        return this.f61325b.mo72070a().f60688b;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getIconTitle() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().f60691e;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getIconUrl() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return interfaceC16229b != null ? interfaceC16229b.getIconUrl() : "";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String[] getImgUrls() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b != null) {
            return interfaceC16229b.getImgUrls();
        }
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getInteractionType() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b != null) {
            return interfaceC16229b.getInteractionType();
        }
        return 0;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public View getMediaView() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPackageName() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getPackageName();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPlatFormEcpm() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPlatform() {
        return "MS";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getPrivacyAgreement() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) ? "" : this.f61325b.mo72070a().getPrivacy_agreement();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getTitle() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        return interfaceC16229b != null ? interfaceC16229b.getTitle() : "";
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getVideoCover() {
        try {
            return this.f61325b.mo72070a().getVideo_cover();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public String getVideoUrl() {
        try {
            if (getAdPatternType() == 2) {
                InterfaceC16229b interfaceC16229b = this.f61325b;
                return (interfaceC16229b != null ? interfaceC16229b.getImgUrls() : null)[0];
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public int getWidth() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null || interfaceC16229b.mo72070a() == null) {
            return 0;
        }
        return this.f61325b.mo72070a().f60687a;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public boolean isAdValid() {
        try {
            int expire_timestamp = ((C16233f) this.f61326c.f61198a).getExpire_timestamp();
            return SystemClock.uptimeMillis() - ((C16233f) this.f61326c.f61198a).getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public boolean isNativeExpress() {
        return false;
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void mute() {
        InterfaceC16229b interfaceC16229b;
        if (getAdPatternType() != 2 || (interfaceC16229b = this.f61325b) == null || interfaceC16229b.getMediaView() == null) {
            return;
        }
        this.f61325b.getMediaView().mute();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void pauseVideo() {
        InterfaceC16229b interfaceC16229b;
        if (getAdPatternType() != 2 || (interfaceC16229b = this.f61325b) == null || interfaceC16229b.getMediaView() == null) {
            return;
        }
        this.f61325b.getMediaView().pause();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void replay() {
        if (getAdPatternType() == 2) {
            new Handler().postDelayed(new g(), 300L);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void resumeVideo() {
        InterfaceC16229b interfaceC16229b;
        if (getAdPatternType() != 2 || (interfaceC16229b = this.f61325b) == null || interfaceC16229b.getMediaView() == null) {
            return;
        }
        this.f61325b.getMediaView().resume();
    }

    @Override // com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(this.f61326c.getContext(), ((C16233f) this.f61326c.f61198a).getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(this.f61326c.getContext(), ((C16233f) this.f61326c.f61198a).getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void setDownloadStatusListener(DownloadStatusListener downloadStatusListener) {
        this.f61331h = downloadStatusListener;
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null || interfaceC16229b.getInteractionType() != 1) {
            return;
        }
        try {
            InterfaceC16229b interfaceC16229b2 = this.f61325b;
            String str = null;
            String[] strArr = interfaceC16229b2 != null ? interfaceC16229b2.mo72070a().getdUrl() : null;
            if (strArr != null && strArr.length > 0) {
                str = strArr[0];
            }
            InterfaceC16229b interfaceC16229b3 = this.f61325b;
            String packageName = (interfaceC16229b3 == null || interfaceC16229b3.mo72070a() == null) ? "" : this.f61325b.mo72070a().getPackageName();
            Map<Integer, C16097l0> map = DownloadUtils.f60038h;
            if (!TextUtils.isEmpty(str) && downloadStatusListener != null) {
                DownloadUtils.f60040j.put(str, downloadStatusListener);
            }
            if (TextUtils.isEmpty(packageName) || downloadStatusListener == null) {
                return;
            }
            DownloadUtils.f60041k.put(packageName, downloadStatusListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void setExpressMediaListener(ExpressMediaListener expressMediaListener) {
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void startVideo() {
        if (getAdPatternType() == 2) {
            new Handler().postDelayed(new f(), 300L);
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void stopVideo() {
        InterfaceC16229b interfaceC16229b = this.f61325b;
        if (interfaceC16229b == null || interfaceC16229b.getMediaView() == null || !(this.f61325b.getMediaView() instanceof NormalMediaView)) {
            return;
        }
        ((NormalMediaView) this.f61325b.getMediaView()).m72100l();
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void unmute() {
        InterfaceC16229b interfaceC16229b;
        if (getAdPatternType() != 2 || (interfaceC16229b = this.f61325b) == null || interfaceC16229b.getMediaView() == null) {
            return;
        }
        this.f61325b.getMediaView().unmute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m72260a(Boolean bool, Boolean bool2) {
        m72264c();
        WeakReference<Activity> weakReference = this.f61336m;
        FeedAdOverlayManager.getInstance().onAdClickedIfOverlayExists(m72266e(), ((RecyclerMixAdLoader) this.f61326c.getAdLoader()).getPosId(), weakReference != null ? weakReference.get() : null);
    }

    /* JADX INFO: renamed from: a */
    public final void m72262a(Activity activity, final ViewGroup viewGroup, List<View> list) {
        try {
            if (activity != null) {
                try {
                    if ((this.f61325b.mo72070a().getAct_type() & 512) != 512) {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                boolean z = true;
                if (this.f61325b.mo72070a().getNativeSE() == 1) {
                    z = false;
                }
                List<View> listM72265d = z ? m72265d() : null;
                if (z && this.f61335l) {
                    list = listM72265d;
                }
                if (list != null && !list.isEmpty()) {
                    if (this.f61334k == null) {
                        FrameLayout frameLayout = new FrameLayout(activity);
                        int height = -1;
                        int width = viewGroup.getWidth() <= 0 ? -1 : viewGroup.getWidth();
                        if (viewGroup.getHeight() > 0) {
                            height = viewGroup.getHeight();
                        }
                        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(width, height));
                        viewGroup.addView(frameLayout);
                        this.f61334k = frameLayout;
                    }
                    this.f61334k.setOnTouchListener(new c(list, new C16503t.a() { // from class: com.meishu.sdk.platform.ms.recycler.l$$ExternalSyntheticLambda1
                        @Override // com.meishu.sdk.platform.p1179ms.recycler.C16503t.a
                        /* JADX INFO: renamed from: a */
                        public final void mo72256a(float f2, float f3, long j, float f4, float f5, float f6, int i) {
                            this.f$0.m72259a(viewGroup, f2, f3, j, f4, f5, f6, i);
                        }
                    }));
                    viewGroup.post(new d(viewGroup, z, listM72265d));
                    this.f61334k.getViewTreeObserver().addOnScrollChangedListener(this.f61338o);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData
    public void bindMediaView(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i, int i2, RecyclerAdMediaListener recyclerAdMediaListener) {
        ImageView imageView;
        NormalMediaView normalMediaView;
        try {
            normalMediaView = (NormalMediaView) this.f61325b.getMediaView();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (normalMediaView != null) {
            normalMediaView.setDisplayMode(1);
            if (i > 0) {
                normalMediaView.setContainerWidth(i);
            }
            if (i2 > 0) {
                normalMediaView.setContainerHeight(i2);
            }
            normalMediaView.f60631S = true;
            imageView = new ImageView(normalMediaView.getContext());
            ExecutorService executorService = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new C16498o(this, imageView));
        } else {
            imageView = null;
        }
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
        if (i > 0 && i2 > 0) {
            layoutParams2.width = i;
            layoutParams2.height = i2;
        }
        RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
        viewGroup.removeAllViews();
        if (imageView != null && !(viewGroup instanceof LinearLayout)) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            viewGroup.addView(imageView, layoutParams2);
        }
        viewGroup.addView(relativeLayout, layoutParams2);
        try {
            InterfaceC16229b interfaceC16229b = this.f61325b;
            this.f61326c.getContext();
            interfaceC16229b.mo72102a(relativeLayout, layoutParams, new C16485b((C16233f) this.f61326c.f61198a, recyclerAdMediaListener));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m72259a(ViewGroup viewGroup, float f2, float f3, long j, float f4, float f5, float f6, int i) {
        if (i / f6 > f61323p) {
            m72263a(viewGroup, f2, f3, j, f4, f5, i, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m72263a(ViewGroup viewGroup, float f2, float f3, long j, float f4, float f5, int i, boolean z) {
        RecylcerAdInteractionListener recylcerAdInteractionListener;
        try {
            if (this.f61332i) {
                return;
            }
            if (z) {
                FrameLayout frameLayout = this.f61334k;
                if (frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getParent() != null && frameLayout.hasWindowFocus()) {
                    Rect rect = new Rect();
                    if (!frameLayout.getGlobalVisibleRect(rect)) {
                        return;
                    }
                    int iHeight = rect.height() * rect.width();
                    int width = (int) (((double) (frameLayout.getWidth() * frameLayout.getHeight())) * 0.8d);
                    if (width <= 0) {
                        return;
                    }
                    if (iHeight < width) {
                        return;
                    }
                }
                return;
            }
            if (this.f61328e) {
                this.f61332i = true;
                try {
                    if (this.f61325b.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = this.f61327d) != null) {
                        recylcerAdInteractionListener.onAdClicked();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C16114r.m71956a().m71963b(((RecyclerMixAdLoader) this.f61326c.getAdLoader()).getPosId() + "_adp", jCurrentTimeMillis);
                C16114r.m71956a().m71963b("adg_time", jCurrentTimeMillis);
                this.f61325b.mo72070a().setClkActType(512);
                this.f61325b.mo72070a().setClkPower(i);
                C16502s.m72271a(this.f61325b, f2, f3, j, f4, f5);
                m72264c();
                C16088i0.m71908a(this.f61325b, viewGroup);
                C16078f.m71862a((InterfaceC16465c) this.f61325b, false);
                try {
                    this.f61334k.getViewTreeObserver().removeOnScrollChangedListener(this.f61338o);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
