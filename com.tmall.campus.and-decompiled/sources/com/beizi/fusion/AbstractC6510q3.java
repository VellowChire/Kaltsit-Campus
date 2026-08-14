package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.beizi.fusion.C5991a4;
import com.beizi.fusion.C6346kn;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.CoordinateBean;
import com.beizi.fusion.widget.ScrollClickView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.beizi.fusion.q3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6510q3 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: A0 */
    protected AdSpacesBean.BuyerBean.RenderAds f25844A0;

    /* JADX INFO: renamed from: B0 */
    protected List f25845B0;

    /* JADX INFO: renamed from: C0 */
    protected List f25846C0;

    /* JADX INFO: renamed from: U */
    protected View f25847U;

    /* JADX INFO: renamed from: V */
    protected View f25848V;

    /* JADX INFO: renamed from: W */
    protected View f25849W;

    /* JADX INFO: renamed from: X */
    protected ViewGroup f25850X;

    /* JADX INFO: renamed from: Y */
    protected ViewGroup f25851Y;

    /* JADX INFO: renamed from: Z */
    protected ViewGroup f25852Z;

    /* JADX INFO: renamed from: a0 */
    protected ViewGroup f25853a0;

    /* JADX INFO: renamed from: b0 */
    protected ViewGroup f25854b0;

    /* JADX INFO: renamed from: c0 */
    protected ViewGroup f25855c0;

    /* JADX INFO: renamed from: d0 */
    protected ViewGroup f25856d0;

    /* JADX INFO: renamed from: e0 */
    protected ViewGroup f25857e0;

    /* JADX INFO: renamed from: f0 */
    protected ImageView f25858f0;

    /* JADX INFO: renamed from: g0 */
    protected ImageView f25859g0;

    /* JADX INFO: renamed from: h0 */
    protected ImageView f25860h0;

    /* JADX INFO: renamed from: i0 */
    protected ImageView f25861i0;

    /* JADX INFO: renamed from: j0 */
    protected TextView f25862j0;

    /* JADX INFO: renamed from: k0 */
    protected TextView f25863k0;

    /* JADX INFO: renamed from: l0 */
    protected TextView f25864l0;

    /* JADX INFO: renamed from: m0 */
    protected TextView f25865m0;

    /* JADX INFO: renamed from: n0 */
    protected TextView f25866n0;

    /* JADX INFO: renamed from: o0 */
    protected long f25867o0;

    /* JADX INFO: renamed from: p0 */
    protected float f25868p0;

    /* JADX INFO: renamed from: q0 */
    protected float f25869q0;

    /* JADX INFO: renamed from: r0 */
    protected boolean f25870r0 = false;

    /* JADX INFO: renamed from: s0 */
    protected boolean f25871s0 = false;

    /* JADX INFO: renamed from: t0 */
    protected boolean f25872t0 = false;

    /* JADX INFO: renamed from: u0 */
    protected Context f25873u0;

    /* JADX INFO: renamed from: v0 */
    protected Activity f25874v0;

    /* JADX INFO: renamed from: w0 */
    protected C6742wn f25875w0;

    /* JADX INFO: renamed from: x0 */
    protected C6346kn f25876x0;

    /* JADX INFO: renamed from: y0 */
    protected CountDownTimer f25877y0;

    /* JADX INFO: renamed from: z0 */
    protected AdSpacesBean.RenderViewBean f25878z0;

    /* JADX INFO: renamed from: com.beizi.fusion.q3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC6510q3.this.mo23910P0();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C5991a4.c {
        public b() {
        }

        @Override // com.beizi.fusion.C5991a4.c
        /* JADX INFO: renamed from: a */
        public void mo19457a() {
        }

        @Override // com.beizi.fusion.C5991a4.c
        /* JADX INFO: renamed from: a */
        public void mo19458a(Bitmap bitmap) {
            AbstractC6510q3.this.f25860h0.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q3$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f25881a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f25882b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f25883c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, long j2, int i, int i2, int i3) {
            super(j, j2);
            this.f25881a = i;
            this.f25882b = i2;
            this.f25883c = i3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (this.f25883c == 1) {
                AbstractC6510q3.this.m23916V0();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            AbstractC6510q3 abstractC6510q3 = AbstractC6510q3.this;
            TextView textView = abstractC6510q3.f25862j0;
            if (textView == null || abstractC6510q3.f25859g0 == null) {
                return;
            }
            int i = (int) (j / 1000.0f);
            if (this.f25881a - i < this.f25882b) {
                textView.setText(String.valueOf(i));
            } else {
                textView.setVisibility(8);
                AbstractC6510q3.this.f25859g0.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.q3$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f25885a;

        /* JADX INFO: renamed from: b */
        float f25886b;

        /* JADX INFO: renamed from: c */
        float f25887c;

        /* JADX INFO: renamed from: d */
        float f25888d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ boolean f25889e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f25890f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ String f25891g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ C6346kn.d f25892h;

        public d(boolean z, int i, String str, C6346kn.d dVar) {
            this.f25889e = z;
            this.f25890f = i;
            this.f25891g = str;
            this.f25892h = dVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C6346kn.d dVar;
            C6346kn.d dVar2;
            C6346kn.d dVar3;
            C6346kn.d dVar4;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25885a = motionEvent.getX();
                this.f25886b = motionEvent.getY();
                this.f25887c = motionEvent.getX();
                this.f25888d = motionEvent.getY();
                if (this.f25889e) {
                    AbstractC6510q3.this.f25850X.onTouchEvent(motionEvent);
                } else {
                    AbstractC6510q3.this.f25852Z.dispatchTouchEvent(motionEvent);
                }
            } else if (action == 1) {
                AbstractC6396mh.m23010c("SlideClickUtil", "mCurPosX = " + this.f25887c + ",mCurPosY = " + this.f25888d + ",mPosX = " + this.f25885a + ",mPosY = " + this.f25886b);
                float f = this.f25888d;
                float f2 = this.f25886b;
                float f3 = f - f2;
                float f4 = (float) this.f25890f;
                if (f3 > f4) {
                    if (!TextUtils.isEmpty(AbstractC6510q3.this.f25844A0.getScrollCoordinate()) && !AbstractC6510q3.this.f25844A0.getScrollCoordinate().equals("-1:-1:-1:-1:-1:-1:-1:-1:-1")) {
                        AbstractC6510q3.this.mo23923b(this.f25889e);
                    } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25891g) && (dVar4 = this.f25892h) != null) {
                        dVar4.mo22375b();
                    }
                } else if (f2 - f <= f4) {
                    float f5 = this.f25885a;
                    float f6 = this.f25887c;
                    if (f5 - f6 > f4) {
                        if ("left".equalsIgnoreCase(this.f25891g) && (dVar2 = this.f25892h) != null) {
                            dVar2.mo22375b();
                        }
                    } else if (f6 - f5 > f4) {
                        if ("right".equalsIgnoreCase(this.f25891g) && (dVar = this.f25892h) != null) {
                            dVar.mo22375b();
                        }
                    } else if (this.f25889e) {
                        AbstractC6510q3.this.f25850X.onTouchEvent(motionEvent);
                    } else {
                        AbstractC6510q3.this.f25852Z.dispatchTouchEvent(motionEvent);
                    }
                } else if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25891g) && (dVar3 = this.f25892h) != null) {
                    dVar3.mo22375b();
                }
            } else if (action == 2) {
                this.f25887c = motionEvent.getX();
                this.f25888d = motionEvent.getY();
            }
            return true;
        }
    }

    public AbstractC6510q3(Context context, long j, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, int i) {
        this.f25873u0 = context;
        this.f25867o0 = j;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23719D = i;
        this.f23741f = forwardBean;
        this.f25868p0 = AbstractC6670vo.m25114h(context);
        this.f25869q0 = AbstractC6670vo.m25111e(context);
        mo23918X0();
        m20810C();
    }

    /* JADX INFO: renamed from: Y0 */
    private void m23887Y0() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", mo20402x() + " NativeAdWorker:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            mo23930i1();
            if (this.f25849W != null) {
                this.f23739d.m23251b(mo20402x(), this.f25849W);
                return;
            } else {
                this.f23739d.m23233a(10140);
                return;
            }
        }
        if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: renamed from: a1 */
    private void m23893a1() {
        ((FrameLayout) this.f25847U).removeView(this.f25849W);
    }

    /* JADX INFO: renamed from: b */
    private void m23896b(Activity activity) {
        if (activity == null || this.f25849W == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        this.f25847U = decorView;
        if (decorView instanceof FrameLayout) {
            AbstractC6670vo.m25100a(this.f25849W);
            ((FrameLayout) this.f25847U).addView(this.f25849W);
            m23897b(this.f25851Y);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m23899c(int i, int i2) {
        m23890a(this.f25850X, this.f25844A0.getBgCoordinate(), i, i2);
        int i3 = this.f25850X.getLayoutParams().width;
        int i4 = this.f25850X.getLayoutParams().height;
        m23895b(i3, i4);
        m23906h(i3, i4);
    }

    /* JADX INFO: renamed from: d */
    private void m23901d(int i, int i2) {
        m23890a(this.f25854b0, this.f25844A0.getCloseCoordinate(), i, i2);
    }

    /* JADX INFO: renamed from: e */
    private void m23902e(int i, int i2) {
        m23890a(this.f25864l0, this.f25844A0.getDescCoordinate(), i, i2);
        if (TextUtils.isEmpty(mo23912R0())) {
            return;
        }
        this.f25864l0.setText(mo23912R0());
    }

    /* JADX INFO: renamed from: f */
    private void m23903f(int i, int i2) {
        m23890a(this.f25860h0, this.f25844A0.getIconCoordinate(), i, i2);
        if (this.f25860h0.getVisibility() != 0 || TextUtils.isEmpty(mo23913S0())) {
            return;
        }
        C5991a4.m19447a(this.f25873u0).m19454a(mo23913S0(), new b());
    }

    /* JADX INFO: renamed from: f1 */
    private void m23904f1() {
        List<String> clickView = this.f25844A0.getClickView();
        ArrayList arrayList = new ArrayList();
        if (clickView != null && clickView.size() > 0) {
            if (clickView.contains("bg")) {
                arrayList.add(this.f25850X);
                arrayList.add(this.f25852Z);
                arrayList.add(this.f25856d0);
            } else if (clickView.contains("ad")) {
                arrayList.add(this.f25852Z);
            } else {
                if (clickView.contains("image")) {
                    arrayList.add(this.f25853a0);
                }
                if (clickView.contains("title")) {
                    arrayList.add(this.f25863k0);
                }
                if (clickView.contains("desc")) {
                    arrayList.add(this.f25864l0);
                }
                if (clickView.contains(RemoteMessageConst.Notification.ICON)) {
                    arrayList.add(this.f25860h0);
                }
                if (clickView.contains("target")) {
                    arrayList.add(this.f25855c0);
                }
            }
        }
        mo23922a(arrayList);
    }

    /* JADX INFO: renamed from: g */
    private void m23905g(int i, int i2) {
        m23890a(this.f25853a0, this.f25844A0.getImageCoordinate(), i, i2);
        mo23929h1();
    }

    /* JADX INFO: renamed from: i */
    private void m23907i(int i, int i2) {
        m23890a(this.f25863k0, this.f25844A0.getTitleCoordinate(), i, i2);
        if (TextUtils.isEmpty(mo23915U0())) {
            return;
        }
        this.f25863k0.setText(mo23915U0());
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        this.f25844A0 = this.f23740e.getRenderAds();
        mo23925c1();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    public void mo20390B0() {
        if (this.f23739d == null || mo23914T0() == -1) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        List<AdSpacesBean.RenderViewBean> renderView = this.f23740e.getRenderView();
        this.f25845B0 = renderView;
        if (renderView != null && renderView.size() > 0) {
            AdSpacesBean.RenderViewBean renderViewBean = (AdSpacesBean.RenderViewBean) this.f25845B0.get(0);
            this.f25878z0 = renderViewBean;
            this.f25846C0 = AbstractC6385m6.m22988a(renderViewBean.getDpLinkUrlList());
        }
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                mo23924b1();
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    /* JADX INFO: renamed from: N0 */
    public void m23908N0() {
        Log.d("BeiZis", "showUnifiedCustomAd Callback --> onADClicked()");
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
            this.f23739d.m23250b(mo20402x());
        }
        if (this.f25871s0) {
            return;
        }
        this.f25871s0 = true;
        m20839Z();
        m20824J0();
        if (this.f23719D != 2) {
            m23916V0();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public void m23909O0() {
        Log.d("BeiZis", "showUnifiedCustomAd Callback --> onAdShow()");
        this.f23745j = EnumC6102c2.ADSHOW;
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 != null && abstractC6426n3.m23277z() != 2) {
            this.f23739d.m23256d(mo20402x());
        }
        if (this.f25870r0) {
            return;
        }
        this.f25870r0 = true;
        m23928g1();
        m20876j0();
        m20868e0();
        m20829M0();
    }

    /* JADX INFO: renamed from: P0 */
    public abstract void mo23910P0();

    /* JADX INFO: renamed from: Q0 */
    public abstract String mo23911Q0();

    /* JADX INFO: renamed from: R0 */
    public abstract String mo23912R0();

    /* JADX INFO: renamed from: S0 */
    public abstract String mo23913S0();

    /* JADX INFO: renamed from: T0 */
    public abstract int mo23914T0();

    /* JADX INFO: renamed from: U0 */
    public abstract String mo23915U0();

    /* JADX INFO: renamed from: V0 */
    public void m23916V0() {
        Log.d("BeiZis", "UnifiedCustomAd onADClosed()");
        C6742wn c6742wn = this.f25875w0;
        if (c6742wn != null) {
            c6742wn.m25543q();
        }
        C6346kn c6346kn = this.f25876x0;
        if (c6346kn != null) {
            c6346kn.m22614b();
        }
        m20900y();
        m20863c0();
        m23900c(this.f25874v0);
    }

    /* JADX INFO: renamed from: W0 */
    public void m23917W0() {
        if (this.f25844A0 != null) {
            m23899c((int) this.f25868p0, (int) this.f25869q0);
            this.f25859g0.setOnClickListener(new a());
        }
        this.f25849W = this.f25848V;
        mo23926d1();
    }

    /* JADX INFO: renamed from: X0 */
    public void mo23918X0() {
        if (mo23914T0() == -1) {
            return;
        }
        View viewInflate = LayoutInflater.from(this.f25873u0).inflate(mo23914T0(), (ViewGroup) null);
        this.f25848V = viewInflate;
        this.f25850X = (ViewGroup) viewInflate.findViewById(C5985R.id.rl_bg_container);
        this.f25851Y = (ViewGroup) this.f25848V.findViewById(C5985R.id.rl_anim_container);
        this.f25852Z = (ViewGroup) this.f25848V.findViewById(C5985R.id.rl_container);
        this.f25853a0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.fl_img_container);
        this.f25858f0 = (ImageView) this.f25848V.findViewById(C5985R.id.iv_imageview);
        this.f25854b0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.rl_close);
        this.f25862j0 = (TextView) this.f25848V.findViewById(C5985R.id.tv_close);
        this.f25859g0 = (ImageView) this.f25848V.findViewById(C5985R.id.iv_close);
        this.f25863k0 = (TextView) this.f25848V.findViewById(C5985R.id.tv_title);
        this.f25864l0 = (TextView) this.f25848V.findViewById(C5985R.id.tv_desc);
        this.f25860h0 = (ImageView) this.f25848V.findViewById(C5985R.id.iv_icon);
        this.f25855c0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.rl_action);
        this.f25865m0 = (TextView) this.f25848V.findViewById(C5985R.id.tv_action);
        this.f25856d0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.rl_slide_down_container);
        this.f25866n0 = (TextView) this.f25848V.findViewById(C5985R.id.tv_slide_down_title);
        this.f25861i0 = (ImageView) this.f25848V.findViewById(C5985R.id.iv_slide_down_arrow);
        this.f25857e0 = (ViewGroup) this.f25848V.findViewById(C5985R.id.fl_event_container);
    }

    /* JADX INFO: renamed from: Z0 */
    public void m23919Z0() {
        try {
            if (m20837W()) {
                m23887Y0();
            } else {
                m20808A();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: a */
    public void mo20393a(Activity activity) {
        try {
            if (this.f25872t0) {
                return;
            }
            this.f25872t0 = true;
            this.f25874v0 = activity;
            m23896b(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo23922a(List list);

    /* JADX INFO: renamed from: b */
    public abstract void mo23923b(boolean z);

    /* JADX INFO: renamed from: b1 */
    public abstract void mo23924b1();

    /* JADX INFO: renamed from: c1 */
    public abstract void mo23925c1();

    /* JADX INFO: renamed from: d1 */
    public abstract void mo23926d1();

    /* JADX INFO: renamed from: e1 */
    public void m23927e1() {
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: g */
    public abstract void mo20396g();

    /* JADX INFO: renamed from: g1 */
    public void m23928g1() {
        AdSpacesBean.BuyerBean.RenderAds renderAds;
        if (this.f25862j0 == null || this.f25859g0 == null || (renderAds = this.f25844A0) == null) {
            return;
        }
        if (renderAds.getAutoClose() == 0 && this.f25844A0.getMinTime() == 0) {
            this.f25862j0.setVisibility(8);
            this.f25859g0.setVisibility(0);
        } else {
            this.f25859g0.setVisibility(8);
            this.f25862j0.setVisibility(0);
            m23889a(this.f25844A0.getAutoClose(), this.f25844A0.getMinTime(), this.f25844A0.getMaxTime());
        }
        this.f25854b0.setVisibility(0);
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    /* JADX INFO: renamed from: h1 */
    public abstract void mo23929h1();

    /* JADX INFO: renamed from: i1 */
    public abstract void mo23930i1();

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: r */
    public View mo20888r() {
        return this.f25849W;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public abstract String mo20402x();

    /* JADX INFO: renamed from: h */
    private void m23906h(int i, int i2) {
        m23898b(this.f25856d0, this.f25844A0.getScrollCoordinate(), i, i2);
    }

    /* JADX INFO: renamed from: b */
    private void m23897b(View view) {
        if (view != null) {
            view.setVisibility(8);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setDuration(500L);
            view.setVisibility(0);
            view.startAnimation(translateAnimation);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m23900c(Activity activity) {
        if (activity != null) {
            if (this.f25847U == null) {
                this.f25847U = activity.getWindow().getDecorView();
            }
            if (this.f25847U instanceof FrameLayout) {
                m23893a1();
            }
        }
        mo20396g();
    }

    /* JADX INFO: renamed from: a */
    private void m23888a(int i, int i2) {
        m23890a(this.f25855c0, this.f25844A0.getActionCoordinate(), i, i2);
        if (TextUtils.isEmpty(mo23911Q0())) {
            return;
        }
        this.f25865m0.setText(mo23911Q0());
    }

    /* JADX INFO: renamed from: a */
    private void m23889a(int i, int i2, int i3) {
        CountDownTimer countDownTimer = this.f25877y0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        c cVar = new c(600 + (((long) i3) * 1000), 1000L, i3, i2, i);
        this.f25877y0 = cVar;
        cVar.start();
    }

    /* JADX INFO: renamed from: b */
    private void m23895b(int i, int i2) {
        String adCoordinate = this.f25844A0.getAdCoordinate();
        m23890a(this.f25852Z, adCoordinate, i, i2);
        m23890a(this.f25857e0, adCoordinate, i, i2);
        int i3 = this.f25852Z.getLayoutParams().width;
        int i4 = this.f25852Z.getLayoutParams().height;
        m23905g(i3, i4);
        m23907i(i3, i4);
        m23902e(i3, i4);
        m23903f(i3, i4);
        m23888a(i3, i4);
        m23901d(i3, i4);
        m23927e1();
        m23904f1();
    }

    /* JADX INFO: renamed from: b */
    private int m23894b(String str, int i) {
        if (str.contains("%")) {
            return (i * ((int) Float.parseFloat(str.substring(0, str.indexOf("%"))))) / 100;
        }
        return AbstractC6670vo.m25097a(this.f25873u0, Float.parseFloat(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0276  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23898b(View view, String str, int i, int i2) {
        int iM25097a;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        char c3;
        int i7;
        int iM23894b;
        int iM23894b2;
        if (view == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            view.setVisibility(8);
            return;
        }
        if (str.equals("-1:-1:-1:-1:-1:-1:-1:-1:-1")) {
            view.setVisibility(8);
            return;
        }
        CoordinateBean coordinate = CoordinateBean.getCoordinate(str);
        if (coordinate == null) {
            view.setVisibility(8);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (!coordinate.getScale().equals(BiddingConst.ADN_ID.OTHER)) {
            this.f25866n0.setText(coordinate.getScale());
        }
        if (!coordinate.getFontOrCorner().equals(BiddingConst.ADN_ID.OTHER)) {
            this.f25866n0.setTextSize(Float.parseFloat(coordinate.getFontOrCorner()));
        }
        if (!coordinate.getColor().equals(BiddingConst.ADN_ID.OTHER)) {
            this.f25866n0.setTextColor(Color.parseColor(coordinate.getColor()));
        }
        if (coordinate.getWidth().equals(BiddingConst.ADN_ID.OTHER)) {
            iM25097a = 0;
            i3 = 0;
        } else {
            iM25097a = AbstractC6670vo.m25097a(this.f25873u0, Float.parseFloat(coordinate.getWidth()));
            i3 = (int) (((double) iM25097a) / 0.8d);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM25097a, i3);
            layoutParams2.gravity = 1;
            this.f25861i0.setLayoutParams(layoutParams2);
            this.f25861i0.setImageDrawable(this.f25873u0.getResources().getDrawable(C5985R.drawable.beizi_slide_down_close_ad));
            ((AnimationDrawable) this.f25861i0.getDrawable()).start();
        }
        int i8 = this.f25852Z.getLayoutParams().width;
        int i9 = this.f25852Z.getLayoutParams().height;
        this.f25866n0.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredWidth = this.f25866n0.getMeasuredWidth();
        int measuredHeight = this.f25866n0.getMeasuredHeight();
        int iMax = Math.max(measuredWidth, iM25097a);
        int i10 = measuredHeight + i3;
        int iM25097a2 = AbstractC6670vo.m25097a(this.f25873u0, Float.parseFloat(coordinate.getHeight())) + i9;
        if (!coordinate.getHeight().equals(BiddingConst.ADN_ID.OTHER)) {
            layoutParams.addRule(12, -1);
            if (!coordinate.getLeft().equals(BiddingConst.ADN_ID.OTHER)) {
                if (coordinate.getLeft().contains("%")) {
                    iM23894b = m23894b(coordinate.getLeft(), i8) - (iMax / 2);
                } else {
                    iM23894b = m23894b(coordinate.getLeft(), i8);
                }
                if (iM23894b <= 0) {
                }
                if (!coordinate.getRight().equals(BiddingConst.ADN_ID.OTHER)) {
                }
            } else {
                iM23894b = 0;
                if (!coordinate.getRight().equals(BiddingConst.ADN_ID.OTHER)) {
                    if (coordinate.getRight().contains("%")) {
                        iM23894b2 = m23894b(coordinate.getRight(), i8) - (iMax / 2);
                    } else {
                        iM23894b2 = m23894b(coordinate.getRight(), i8);
                    }
                    if (iM23894b2 <= 0) {
                    }
                    if (iM23894b > 0) {
                        if (iM23894b <= 0) {
                        }
                        layoutParams.setMargins(iM23894b, 0, iM23894b2, iM25097a2);
                        i6 = 0;
                    }
                } else {
                    iM23894b2 = 0;
                    if (iM23894b > 0 && iM23894b2 <= 0) {
                        layoutParams.addRule(14, -1);
                    } else if (iM23894b <= 0) {
                        layoutParams.addRule(9, -1);
                    } else {
                        layoutParams.addRule(11, -1);
                    }
                    layoutParams.setMargins(iM23894b, 0, iM23894b2, iM25097a2);
                    i6 = 0;
                }
            }
        } else {
            int[] iArr = {0, 0, 0, 0};
            if (!coordinate.getLeft().equals(BiddingConst.ADN_ID.OTHER)) {
                if (coordinate.getLeft().contains("%")) {
                    i7 = 0;
                    iArr[0] = m23894b(coordinate.getLeft(), i) - (iMax / 2);
                } else {
                    i7 = 0;
                    iArr[0] = m23894b(coordinate.getLeft(), i);
                }
                if (iArr[i7] <= 0) {
                    iArr[i7] = i7;
                }
            }
            if (!coordinate.getTop().equals(BiddingConst.ADN_ID.OTHER)) {
                if (coordinate.getTop().contains("%")) {
                    c3 = 1;
                    iArr[1] = m23894b(coordinate.getTop(), i2) - (i10 / 2);
                } else {
                    c3 = 1;
                    iArr[1] = m23894b(coordinate.getTop(), i2);
                }
                if (iArr[c3] <= 0) {
                    iArr[c3] = 0;
                }
            }
            if (!coordinate.getRight().equals(BiddingConst.ADN_ID.OTHER)) {
                if (coordinate.getRight().contains("%")) {
                    iArr[2] = m23894b(coordinate.getRight(), i) - (iMax / 2);
                } else {
                    iArr[2] = m23894b(coordinate.getRight(), i);
                }
                if (iArr[2] <= 0) {
                    iArr[2] = 0;
                }
            }
            if (!coordinate.getBottom().equals(BiddingConst.ADN_ID.OTHER)) {
                if (coordinate.getBottom().contains("%")) {
                    iArr[3] = m23894b(coordinate.getBottom(), i2) - (i10 / 2);
                } else {
                    iArr[3] = m23894b(coordinate.getBottom(), i2);
                }
                if (iArr[3] <= 0) {
                    c2 = 0;
                    iArr[3] = 0;
                }
                i4 = iArr[c2];
                if (i4 > 0) {
                    if (i4 <= 0) {
                    }
                    i5 = iArr[1];
                    if (i5 > 0) {
                        if (i5 <= 0) {
                        }
                        i6 = 0;
                        layoutParams.setMargins(iArr[0], iArr[1], iArr[2], iArr[3]);
                    }
                }
            } else {
                c2 = 0;
                i4 = iArr[c2];
                if (i4 > 0 && iArr[2] <= 0) {
                    layoutParams.addRule(14, -1);
                } else if (i4 <= 0) {
                    layoutParams.addRule(9, -1);
                } else {
                    layoutParams.addRule(11, -1);
                }
                i5 = iArr[1];
                if (i5 > 0 && iArr[3] <= 0) {
                    layoutParams.addRule(15, -1);
                } else if (i5 <= 0) {
                    layoutParams.addRule(10, -1);
                } else {
                    layoutParams.addRule(12, -1);
                }
                i6 = 0;
                layoutParams.setMargins(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
        }
        view.setLayoutParams(layoutParams);
        view.setVisibility(i6);
        if (TextUtils.isEmpty(this.f25844A0.getScrollCoordinate()) || this.f25844A0.getScrollCoordinate().equals("-1:-1:-1:-1:-1:-1:-1:-1:-1")) {
            return;
        }
        m23920a((View) this.f25850X);
        m23920a((View) this.f25857e0);
    }

    /* JADX INFO: renamed from: a */
    private void m23890a(View view, String str, int i, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        boolean z;
        if (view == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            view.setVisibility(8);
            return;
        }
        if (str.equals("-1:-1:-1:-1:-1:-1:-1:-1:-1")) {
            view.setVisibility(8);
            return;
        }
        CoordinateBean coordinate = CoordinateBean.getCoordinate(str);
        if (coordinate == null) {
            view.setVisibility(8);
            return;
        }
        int[] iArrM23891a = m23891a(coordinate, i, i2);
        int[] iArrM23892a = m23892a(coordinate, i, i2, iArrM23891a);
        boolean z2 = view instanceof TextView;
        if (z2) {
            layoutParams = new RelativeLayout.LayoutParams(iArrM23892a[0], -2);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(iArrM23892a[0], iArrM23892a[1]);
        }
        layoutParams.setMargins(iArrM23891a[0], iArrM23891a[1], iArrM23891a[2], iArrM23891a[3]);
        if (!coordinate.getTop().equals(BiddingConst.ADN_ID.OTHER) || coordinate.getBottom().equals(BiddingConst.ADN_ID.OTHER)) {
            z = false;
        } else {
            layoutParams.addRule(12, -1);
            z = true;
        }
        if (coordinate.getLeft().equals(BiddingConst.ADN_ID.OTHER) && !coordinate.getRight().equals(BiddingConst.ADN_ID.OTHER)) {
            layoutParams.addRule(11, -1);
        }
        view.setLayoutParams(layoutParams);
        if (!coordinate.getFontOrCorner().equals(BiddingConst.ADN_ID.OTHER)) {
            if (z2) {
                ((TextView) view).setTextSize(Float.parseFloat(coordinate.getFontOrCorner()));
            } else if (view.getBackground() instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                if (view != this.f25854b0 && view != this.f25855c0) {
                    int iM25097a = AbstractC6670vo.m25097a(this.f25873u0, Float.parseFloat(coordinate.getFontOrCorner()));
                    if (z) {
                        float f = iM25097a;
                        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
                    } else {
                        gradientDrawable.setCornerRadius(iM25097a);
                    }
                } else {
                    gradientDrawable.setCornerRadius(iArrM23892a[1]);
                }
            }
        }
        if (coordinate.getColor().equals(BiddingConst.ADN_ID.OTHER)) {
            return;
        }
        if (z2) {
            ((TextView) view).setTextColor(Color.parseColor(coordinate.getColor()));
        } else if (view != this.f25857e0) {
            if (view.getBackground() instanceof GradientDrawable) {
                ((GradientDrawable) view.getBackground()).setColor(Color.parseColor(coordinate.getColor()));
            } else {
                view.setBackgroundColor(Color.parseColor(coordinate.getColor()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int[] m23892a(CoordinateBean coordinateBean, int i, int i2, int[] iArr) {
        int iM23894b;
        int iM23894b2;
        if (coordinateBean.getWidth().equals(BiddingConst.ADN_ID.OTHER)) {
            iM23894b = (i - iArr[0]) - iArr[2];
        } else {
            iM23894b = m23894b(coordinateBean.getWidth(), i);
        }
        if (!coordinateBean.getScale().equals(BiddingConst.ADN_ID.OTHER) && !coordinateBean.getScale().equals("0")) {
            iM23894b2 = (int) (iM23894b / Float.parseFloat(coordinateBean.getScale()));
        } else if (coordinateBean.getHeight().equals(BiddingConst.ADN_ID.OTHER)) {
            iM23894b2 = (i2 - iArr[1]) - iArr[3];
        } else {
            iM23894b2 = m23894b(coordinateBean.getHeight(), i2);
        }
        return new int[]{iM23894b, iM23894b2};
    }

    /* JADX INFO: renamed from: a */
    private int[] m23891a(CoordinateBean coordinateBean, int i, int i2) {
        String left = coordinateBean.getLeft();
        int iM23894b = 0;
        int iM23894b2 = (left.equals("0%") || left.equals("0") || left.equals(BiddingConst.ADN_ID.OTHER)) ? 0 : m23894b(left, i);
        String top2 = coordinateBean.getTop();
        int iM23894b3 = (top2.equals("0%") || top2.equals("0") || top2.equals(BiddingConst.ADN_ID.OTHER)) ? 0 : m23894b(top2, i2);
        String right = coordinateBean.getRight();
        int iM23894b4 = (right.equals("0%") || right.equals("0") || right.equals(BiddingConst.ADN_ID.OTHER)) ? 0 : m23894b(right, i);
        String bottom = coordinateBean.getBottom();
        if (!bottom.equals("0%") && !bottom.equals("0") && !bottom.equals(BiddingConst.ADN_ID.OTHER)) {
            iM23894b = m23894b(bottom, i2);
        }
        return new int[]{iM23894b2, iM23894b3, iM23894b4, iM23894b};
    }

    /* JADX INFO: renamed from: a */
    public void m23920a(View view) {
        m23921a(view, "", 30, (C6346kn.d) null);
    }

    /* JADX INFO: renamed from: a */
    public void m23921a(View view, String str, int i, C6346kn.d dVar) {
        view.setOnTouchListener(new d(view == this.f25850X, AbstractC6670vo.m25097a(this.f25873u0, i), str, dVar));
    }
}
