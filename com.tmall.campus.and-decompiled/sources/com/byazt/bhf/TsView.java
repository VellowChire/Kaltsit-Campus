package com.byazt.bhf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ckr.C7385dt;
import com.byazt.p271az.C7070dh;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7126yf;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8830tn;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p817zn.C11112ab;
import com.byazt.qhs.InterfaceC9585dt;
import com.byazt.qhs.TTCountdownViewForBtn;
import com.byazt.qhs.TTCountdownViewForCircle;
import com.byazt.sto.C10012vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_REQ_FINSIH_TIME})
public class TsView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public InterfaceC9585dt f30121a;

    /* JADX INFO: renamed from: dt */
    public FrameLayout f30122dt;

    /* JADX INFO: renamed from: fo */
    public FrameLayout f30123fo;

    /* JADX INFO: renamed from: g */
    public TextView f30124g;

    /* JADX INFO: renamed from: h */
    public boolean f30125h;

    /* JADX INFO: renamed from: i */
    public TextView f30126i;

    /* JADX INFO: renamed from: ju */
    public InterfaceC7222vf f30127ju;

    /* JADX INFO: renamed from: l */
    public boolean f30128l;

    /* JADX INFO: renamed from: lg */
    public FrameLayout f30129lg;

    /* JADX INFO: renamed from: mj */
    public NativeExpressView f30130mj;

    /* JADX INFO: renamed from: qa */
    public int f30131qa;

    /* JADX INFO: renamed from: t */
    public ImageView f30132t;

    /* JADX INFO: renamed from: vf */
    public final Context f30133vf;

    /* JADX INFO: renamed from: w */
    public SplashClickBar f30134w;

    /* JADX INFO: renamed from: y */
    public String f30135y;

    /* JADX INFO: renamed from: z */
    public C7088k f30136z;

    /* JADX INFO: renamed from: com.byazt.bhf.TsView$vf */
    public interface InterfaceC7222vf {
        void onAttachedToWindow();

        void onDetachedFromWindow();

        void onWindowFocusChanged(boolean z);
    }

    public TsView(Context context, String str, C7088k c7088k) {
        super(context);
        this.f30128l = false;
        this.f30125h = false;
        this.f30133vf = context;
        this.f30135y = str;
        this.f30136z = c7088k;
        m29578t();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7222vf interfaceC7222vf = this.f30127ju;
        if (interfaceC7222vf != null) {
            interfaceC7222vf.onWindowFocusChanged(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    private View m29580vf(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2114387582);
        this.f30122dt = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f30122dt.setId(2114387581);
        this.f30122dt.setLayoutParams(layoutParams);
        frameLayout.addView(this.f30122dt);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.f30129lg = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.f30132t = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = BadgeDrawable.TOP_START;
        layoutParams2.topMargin = C11112ab.m54256t(this.f30133vf, 16.0f);
        layoutParams2.leftMargin = C11112ab.m54256t(this.f30133vf, 16.0f);
        this.f30132t.setId(2114387580);
        this.f30132t.setLayoutParams(layoutParams2);
        C8819lg.m41042vf(this.f30133vf, "tt_splash_mute", this.f30132t, 320);
        C11112ab.m54270vf((View) this.f30132t, 8);
        frameLayout.addView(this.f30132t);
        this.f30121a = m29582vf(frameLayout, context);
        this.f30126i = new TextView(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.f30126i.setId(2114387578);
        this.f30126i.setGravity(17);
        layoutParams3.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams3.bottomMargin = C11112ab.m54256t(this.f30133vf, 40.0f);
        layoutParams3.leftMargin = C11112ab.m54256t(this.f30133vf, 20.0f);
        C7385dt.m31130vf(this.f30133vf, 1, this.f30126i);
        this.f30126i.setLayoutParams(layoutParams3);
        frameLayout.addView(this.f30126i);
        return frameLayout;
    }

    /* JADX INFO: renamed from: t */
    private void m29578t() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        try {
            View viewM29580vf = m29580vf(this.f30133vf);
            if (viewM29580vf == null) {
                return;
            }
            addView(viewM29580vf);
            SplashClickBar splashClickBar = new SplashClickBar(getContext(), this.f30136z);
            this.f30134w = splashClickBar;
            addView(splashClickBar);
            this.f30131qa = getResources().getConfiguration().orientation;
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (C9390c.m44357a().m52418ww() == 0) {
            return;
        }
        if (C9390c.m44357a().m52418ww() != 1 || m29575dt()) {
            if ((C9390c.m44357a().m52418ww() == 2 && m29575dt()) || this.f30131qa == configuration.orientation) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            setLayoutParams(layoutParams);
            this.f30131qa = configuration.orientation;
            C11112ab.m54277vf(this, new C11112ab.vf() { // from class: com.byazt.bhf.TsView.1
                @Override // com.byazt.p817zn.C11112ab.vf
                /* JADX INFO: renamed from: vf */
                public void mo29586vf(View view) {
                    int height = TsView.this.getHeight();
                    int width = TsView.this.getWidth();
                    if (TsView.this.f30131qa == 2) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        layoutParams2.width = height;
                        layoutParams2.height = width;
                        view.setLayoutParams(layoutParams2);
                        view.setRotation(-90.0f);
                        C8826qa.m41136vf("TSView", "onConfigurationChanged: newWidth = " + height + ", newHeight = " + width);
                        return;
                    }
                    view.setRotation(0.0f);
                    C8826qa.m41136vf("TSView", "onConfigurationChanged: Width = " + TsView.this.getWidth() + ", Height = " + TsView.this.getHeight());
                }
            });
        }
    }

    public void setExpressView(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        this.f30130mj = nativeExpressView;
        if (nativeExpressView.getParent() != null) {
            ((ViewGroup) this.f30130mj.getParent()).removeView(this.f30130mj);
        }
        this.f30122dt.addView(this.f30130mj);
        setExpressViewVisibility(0);
    }

    public NativeExpressView getNativeExpressView() {
        return this.f30130mj;
    }

    public void setCountDownTime(int i) {
        InterfaceC9585dt interfaceC9585dt = this.f30121a;
        if (interfaceC9585dt != null) {
            interfaceC9585dt.setCountDownTime(i);
        }
    }

    public void setSkipIconVisibility(int i) {
        C11112ab.m54270vf(getCountDownLayout(), i);
    }

    public void setVideoViewVisibility(int i) {
        C11112ab.m54270vf((View) this.f30132t, i);
    }

    public void setVideoVoiceVisibility(int i) {
        C11112ab.m54270vf((View) this.f30132t, i);
    }

    public void setAdlogoViewVisibility(int i) {
        C11112ab.m54270vf((View) this.f30126i, i);
    }

    public void setExpressViewVisibility(int i) {
        C11112ab.m54270vf((View) this.f30122dt, i);
    }

    public void setAttachedToWindowListener(InterfaceC7222vf interfaceC7222vf) {
        this.f30127ju = interfaceC7222vf;
    }

    public InterfaceC9585dt getCountDownView() {
        return this.f30121a;
    }

    public View getDislikeView() {
        return getCountDownLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!m29576i() && !this.f30125h) {
            post(new AbstractRunnableC10183mj("splash_btn_adjust") { // from class: com.byazt.bhf.TsView.2
                @Override // java.lang.Runnable
                public void run() {
                    TsView tsView = TsView.this;
                    C11112ab.m54274vf(tsView, tsView.getCountDownLayout());
                    TsView tsView2 = TsView.this;
                    C11112ab.m54274vf(tsView2, tsView2.f30132t);
                }
            });
        }
        InterfaceC7222vf interfaceC7222vf = this.f30127ju;
        if (interfaceC7222vf != null) {
            interfaceC7222vf.onAttachedToWindow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getCountDownLayout() {
        InterfaceC9585dt interfaceC9585dt = this.f30121a;
        if (interfaceC9585dt == null) {
            return null;
        }
        return interfaceC9585dt.getView();
    }

    public void setComplianceBarVisibility(int i) {
        if (i == 8) {
            C11112ab.m54270vf((View) this.f30134w, i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29585vf(C7088k c7088k) {
        SplashClickBar splashClickBar = this.f30134w;
        if (splashClickBar == null) {
            return;
        }
        try {
            splashClickBar.m29531vf(c7088k);
            C11112ab.m54280vf(this.f30126i, c7088k);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        C8830tn.m41156vf("不允许在Splash广告中注册OnClickListener");
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        C8830tn.m41156vf("不允许在Splash广告中注册OnTouchListener");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setOnTouchListenerInternal(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
    }

    public final void setOnClickListenerInternal(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    public final void setSkipListener(View.OnClickListener onClickListener) {
        InterfaceC9585dt interfaceC9585dt = this.f30121a;
        if (interfaceC9585dt == null || interfaceC9585dt.getView() == null) {
            return;
        }
        this.f30121a.getView().setOnClickListener(onClickListener);
    }

    public final void setVoiceViewListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f30132t;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public final void setVoiceViewImageDrawable(Drawable drawable) {
        ImageView imageView = this.f30132t;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f30128l) {
            return;
        }
        SplashClickBar splashClickBar = this.f30134w;
        if (splashClickBar != null) {
            splashClickBar.setBtnLayout(!m29575dt());
        }
        this.f30128l = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m29584vf(int i, C10012vf c10012vf) {
        SplashClickBar splashClickBar = this.f30134w;
        if (splashClickBar != null) {
            splashClickBar.m29532vf(c10012vf);
        }
        if (i == 1) {
            c10012vf.m48341vf(this);
            setOnClickListenerInternal(c10012vf);
            setOnTouchListenerInternal(c10012vf);
        }
    }

    public void setSlideUpTouchListener(View.OnTouchListener onTouchListener) {
        setOnTouchListenerInternal(onTouchListener);
    }

    public void setCountDownViewPosition(C7088k c7088k) {
        InterfaceC9585dt interfaceC9585dt = this.f30121a;
        if (interfaceC9585dt == null || interfaceC9585dt.getView() == null || c7088k == null) {
            return;
        }
        View view = this.f30121a.getView();
        C7070dh c7070dhM28148ci = c7088k.m28148ci();
        if (c7070dhM28148ci == null) {
            return;
        }
        int iM27767vf = c7070dhM28148ci.m27767vf();
        int iM54256t = C11112ab.m54256t(this.f30133vf, c7070dhM28148ci.m27759a());
        int iM54256t2 = C11112ab.m54256t(this.f30133vf, c7070dhM28148ci.m27765t());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (iM27767vf == 1) {
            layoutParams.gravity = BadgeDrawable.TOP_START;
            layoutParams.leftMargin = iM54256t;
            layoutParams.topMargin = iM54256t2;
        } else if (iM27767vf == 3) {
            layoutParams.gravity = BadgeDrawable.BOTTOM_START;
            layoutParams.leftMargin = iM54256t;
            layoutParams.bottomMargin = iM54256t2;
        } else if (iM27767vf == 4) {
            layoutParams.gravity = BadgeDrawable.BOTTOM_END;
            layoutParams.rightMargin = iM54256t;
            layoutParams.bottomMargin = iM54256t2;
        } else {
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.rightMargin = iM54256t;
            layoutParams.topMargin = iM54256t2;
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private boolean m29574a(C7088k c7088k) {
        C7126yf c7126yfM28277kx;
        return (c7088k == null || c7088k.mo28209g() != 4 || c7088k.mo28259jq() == null || (c7126yfM28277kx = c7088k.m28277kx()) == null || c7126yfM28277kx.m29105vf() == 0) ? false : true;
    }

    private void setComplianceBarLayout(C7088k c7088k) {
        C7126yf c7126yfM28277kx;
        if (this.f30124g == null || !m29574a(c7088k) || (c7126yfM28277kx = c7088k.m28277kx()) == null) {
            return;
        }
        int iM29105vf = c7126yfM28277kx.m29105vf();
        int iM29101a = c7126yfM28277kx.m29101a();
        int iM29103t = c7126yfM28277kx.m29103t();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = C11112ab.m54256t(C9390c.getContext(), 25.0f);
        layoutParams.rightMargin = C11112ab.m54256t(C9390c.getContext(), 25.0f);
        this.f30124g.setPadding(20, 20, 20, 20);
        this.f30124g.setHighlightColor(0);
        if (iM29105vf == 2) {
            layoutParams.gravity = 80;
            if (m29575dt()) {
                layoutParams.bottomMargin = C11112ab.m54256t(C9390c.getContext(), iM29103t);
            } else {
                layoutParams.bottomMargin = C11112ab.m54256t(C9390c.getContext(), iM29101a);
            }
        } else {
            layoutParams.gravity = 48;
            if (m29575dt()) {
                layoutParams.topMargin = C11112ab.m54256t(C9390c.getContext(), iM29103t);
            } else {
                layoutParams.topMargin = C11112ab.m54256t(C9390c.getContext(), iM29101a);
            }
        }
        this.f30123fo.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m29575dt() {
        return getHeight() < C11112ab.m54232a(C9390c.getContext())[1];
    }

    /* JADX INFO: renamed from: i */
    private boolean m29576i() {
        C7088k c7088k = this.f30136z;
        return c7088k != null && c7088k.m28362qw() == 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7222vf interfaceC7222vf = this.f30127ju;
        if (interfaceC7222vf != null) {
            interfaceC7222vf.onDetachedFromWindow();
        }
    }

    public void setIsShowSuccess(boolean z) {
        this.f30125h = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m29583vf() {
        TextView textView = this.f30126i;
        if (textView != null) {
            C8819lg.m41041vf(this.f30133vf, "tt_ad_logo_backup", textView, 320);
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9585dt m29582vf(FrameLayout frameLayout, Context context) {
        InterfaceC9585dt tTCountdownViewForCircle;
        FrameLayout.LayoutParams layoutParams;
        Resources resources = context.getResources();
        C7088k c7088k = this.f30136z;
        C7070dh c7070dhM28148ci = c7088k == null ? null : c7088k.m28148ci();
        if (c7070dhM28148ci == null || c7070dhM28148ci.m27761dt() == 1) {
            tTCountdownViewForCircle = new TTCountdownViewForCircle(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()));
        } else {
            tTCountdownViewForCircle = new TTCountdownViewForBtn(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 76.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()));
        }
        if (tTCountdownViewForCircle.getView() != null) {
            tTCountdownViewForCircle.getView().setId(2114387579);
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.topMargin = C11112ab.m54256t(this.f30133vf, 16.0f);
            layoutParams.rightMargin = C11112ab.m54256t(this.f30133vf, 16.0f);
            tTCountdownViewForCircle.getView().setLayoutParams(layoutParams);
            frameLayout.addView(tTCountdownViewForCircle.getView());
        }
        return tTCountdownViewForCircle;
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.f30129lg;
    }

    /* JADX INFO: renamed from: a */
    public void m29581a() {
        TextView textView = this.f30126i;
        if (textView != null) {
            textView.setVisibility(8);
        }
        InterfaceC9585dt interfaceC9585dt = this.f30121a;
        if (interfaceC9585dt == null || interfaceC9585dt.getView() == null) {
            return;
        }
        this.f30121a.mo45935vf(true);
        this.f30121a.getView().setVisibility(8);
    }
}
