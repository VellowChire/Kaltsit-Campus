package com.byazt.p446is;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p737wd.ViewOnTouchListenerC10410a;
import com.byazt.p737wd.ViewOnTouchListenerC10411dt;
import com.byazt.p737wd.ViewOnTouchListenerC10412i;
import com.byazt.p737wd.ViewOnTouchListenerC10413mj;
import com.byazt.p737wd.ViewOnTouchListenerC10414t;
import com.byazt.p737wd.ViewOnTouchListenerC10415vf;
import com.byazt.p737wd.ViewOnTouchListenerC10416w;
import com.byazt.p737wd.ViewOnTouchListenerC10417y;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p762xc.C10653ju;
import com.byazt.p797yu.CircleLongPressView;
import com.byazt.p797yu.ClickSlideUpShakeView;
import com.byazt.p797yu.RippleView;
import com.byazt.p797yu.ShakeAnimationView;
import com.byazt.p797yu.WriggleGuideAnimationView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 2259})
public class InteractViewContainer extends FrameLayout implements InterfaceC8421y {

    /* JADX INFO: renamed from: a */
    public DynamicBaseWidget f36999a;

    /* JADX INFO: renamed from: dt */
    public View f37000dt;

    /* JADX INFO: renamed from: fo */
    public boolean f37001fo;

    /* JADX INFO: renamed from: g */
    public int f37002g;

    /* JADX INFO: renamed from: i */
    public InterfaceC8415mj f37003i;

    /* JADX INFO: renamed from: l */
    public C10653ju f37004l;

    /* JADX INFO: renamed from: mj */
    public RippleView f37005mj;

    /* JADX INFO: renamed from: t */
    public C7043mj f37006t;

    /* JADX INFO: renamed from: vf */
    public Context f37007vf;

    /* JADX INFO: renamed from: w */
    public String f37008w;

    /* JADX INFO: renamed from: y */
    public View.OnTouchListener f37009y;

    /* JADX INFO: renamed from: z */
    public C7040fo f37010z;

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        super(context);
        this.f37007vf = context;
        this.f36999a = dynamicBaseWidget;
        this.f37006t = c7043mj;
        m38478mj();
    }

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, C7040fo c7040fo, C10653ju c10653ju) {
        super(context);
        this.f37007vf = context;
        this.f36999a = dynamicBaseWidget;
        this.f37006t = c7043mj;
        this.f37010z = c7040fo;
        this.f37004l = c10653ju;
        m38478mj();
    }

    /* JADX INFO: renamed from: mj */
    private void m38478mj() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.f37008w = this.f37006t.m27158m();
        this.f37002g = this.f37006t.m27166oi();
        this.f37001fo = this.f37006t.m27180u();
        InterfaceC8415mj interfaceC8415mjM38497vf = C8408g.m38497vf(this.f37007vf, this.f36999a, this.f37006t, this.f37010z, this.f37004l);
        this.f37003i = interfaceC8415mjM38497vf;
        if (interfaceC8415mjM38497vf != null) {
            this.f37000dt = interfaceC8415mjM38497vf.mo38491t();
            if (this.f37006t.m27153k()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.f37008w, "6")) {
                if (this.f37006t.m27126au() && !TextUtils.isEmpty(this.f37006t.m27133dd())) {
                    this.f37005mj = new RippleView(this.f37007vf, C7043mj.m27123vf(this.f37006t.m27133dd()));
                } else {
                    this.f37005mj = new RippleView(this.f37007vf, Color.parseColor("#99000000"));
                }
                FrameLayout frameLayout = new FrameLayout(this.f37007vf);
                frameLayout.addView(this.f37005mj, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.byazt.is.InteractViewContainer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.f37005mj.m53681a();
                    }
                });
            }
            if (m38481vf(this.f37008w) && C8046dt.m36050vf()) {
                int color = Color.parseColor("#99000000");
                if (this.f37006t.m27126au() && !TextUtils.isEmpty(this.f37006t.m27133dd())) {
                    try {
                        color = C7043mj.m27123vf(this.f37006t.m27133dd());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.f37007vf);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.f37003i.mo38491t());
            m38480vf(this.f37003i.mo38491t());
            setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m38481vf(String str) {
        return TextUtils.equals(str, AgooConstants.REPORT_NOT_ENCRYPT) || TextUtils.equals(str, AgooConstants.REPORT_DUPLICATE_FAIL) || TextUtils.equals(str, "25") || TextUtils.equals(str, AgooConstants.REPORT_ENCRYPT_FAIL) || TextUtils.equals(str, "1");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f37009y instanceof ViewOnTouchListenerC10414t) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private void m38480vf(ViewGroup viewGroup) {
        if (this.f37000dt == null) {
            return;
        }
        String str = this.f37008w;
        str.hashCode();
        switch (str) {
            case "0":
                this.f37009y = new ViewOnTouchListenerC10412i(this, this.f37002g, this.f37004l.m52005mg());
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "1":
            case "6":
                if (!this.f37006t.m27126au() || TextUtils.isEmpty(this.f37006t.m27133dd())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.f37009y = new ViewOnTouchListenerC10416w(this);
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.f37009y = new ViewOnTouchListenerC10410a(this, this);
                break;
            case "5":
                if (this.f37006t.m27126au() && !TextUtils.isEmpty(this.f37006t.m27133dd())) {
                    setBackgroundColor(C7043mj.m27123vf(this.f37006t.m27133dd()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.f37009y = new ViewOnTouchListenerC10414t(this);
                this.f37000dt.setTag(2);
                break;
            case "8":
            case "11":
                this.f36999a.setClipChildren(false);
                this.f36999a.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.f36999a.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.f37009y = new ViewOnTouchListenerC10416w(this);
                break;
            case "9":
            case "17":
                this.f37000dt.setTag(2);
                break;
            case "10":
                this.f37009y = new ViewOnTouchListenerC10411dt(this, this.f37002g, this.f37001fo);
                break;
            case "12":
                this.f37009y = new ViewOnTouchListenerC10414t(this);
                this.f37000dt.setTag(2);
                break;
            case "13":
            case "24":
                if (this.f37008w.equals(AgooConstants.REPORT_NOT_ENCRYPT) && C8046dt.m36050vf()) {
                    this.f36999a.setClipChildren(false);
                    this.f37009y = new ViewOnTouchListenerC10416w(this);
                    break;
                } else {
                    this.f37009y = new ViewOnTouchListenerC10412i(this, this.f37002g, this.f37004l.m52005mg());
                    break;
                }
                break;
            case "14":
                this.f37009y = new ViewOnTouchListenerC10410a(this, this);
                break;
            case "16":
                View view = this.f37000dt;
                if (view != null && (view instanceof ShakeAnimationView) && ((ShakeAnimationView) view).getShakeLayout() != null) {
                    ((ShakeAnimationView) this.f37000dt).getShakeLayout().setTag(2);
                }
                this.f37000dt.setTag(2);
                break;
            case "18":
                View view2 = this.f37000dt;
                if (view2 != null && (view2 instanceof WriggleGuideAnimationView) && ((WriggleGuideAnimationView) view2).getWriggleLayout() != null) {
                    ((WriggleGuideAnimationView) this.f37000dt).getWriggleLayout().setTag(2);
                }
                this.f37000dt.setTag(2);
                break;
            case "20":
                this.f37009y = new ViewOnTouchListenerC10415vf(this, this.f37002g, viewGroup);
                break;
            case "22":
                if (C8046dt.m36050vf()) {
                    this.f37009y = new ViewOnTouchListenerC10417y(this, this.f37001fo);
                    break;
                } else {
                    this.f37009y = new ViewOnTouchListenerC10413mj(this, this.f37002g, viewGroup);
                    break;
                }
                break;
            case "23":
                if (C8046dt.m36050vf()) {
                    this.f37009y = new ViewOnTouchListenerC10416w(this);
                    break;
                }
                break;
            case "25":
                if (C8046dt.m36050vf()) {
                    this.f37009y = new ViewOnTouchListenerC10417y(this, this.f37001fo);
                    break;
                }
                break;
            case "29":
                View view3 = this.f37000dt;
                if (view3 != null && (view3 instanceof ClickSlideUpShakeView) && ((ClickSlideUpShakeView) view3).getShakeView() != null) {
                    ((ClickSlideUpShakeView) this.f37000dt).getShakeView().setTag(2);
                }
                this.f37009y = new ViewOnTouchListenerC10412i(this, this.f37002g, this.f37004l.m52005mg());
                break;
        }
        View.OnTouchListener onTouchListener = this.f37009y;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (m38482y()) {
            this.f37000dt.setTag(2);
            setOnClickListener((View.OnClickListener) this.f36999a.getDynamicClickListener());
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m38482y() {
        return (this.f37006t.m27180u() || TextUtils.equals("9", this.f37008w) || TextUtils.equals("16", this.f37008w) || TextUtils.equals("17", this.f37008w) || TextUtils.equals("18", this.f37008w) || TextUtils.equals("20", this.f37008w) || TextUtils.equals("29", this.f37008w) || TextUtils.equals("10", this.f37008w)) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public void m38486t() {
        InterfaceC8415mj interfaceC8415mj = this.f37003i;
        if (interfaceC8415mj != null) {
            interfaceC8415mj.mo38492vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m38484dt() {
        InterfaceC8415mj interfaceC8415mj = this.f37003i;
        if (interfaceC8415mj != null) {
            interfaceC8415mj.mo38489a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            InterfaceC8415mj interfaceC8415mj = this.f37003i;
            if (interfaceC8415mj != null) {
                interfaceC8415mj.mo38489a();
            }
        } catch (Exception e) {
            C8826qa.m41126t(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m38485i() {
        if (this.f37000dt != null && TextUtils.equals(this.f37008w, "2")) {
            View view = this.f37000dt;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).m53585t();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m38488w() {
        if (this.f37000dt != null && TextUtils.equals(this.f37008w, "2")) {
            View view = this.f37000dt;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).m53584dt();
            }
        }
    }

    @Override // com.byazt.p446is.InterfaceC8421y
    /* JADX INFO: renamed from: vf */
    public void mo38487vf() {
        if (TextUtils.equals(this.f37008w, "6")) {
            RippleView rippleView = this.f37005mj;
            if (rippleView != null) {
                rippleView.m53682t();
                postDelayed(new Runnable() { // from class: com.byazt.is.InteractViewContainer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.m38477g();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.f37008w, "20")) {
            postDelayed(new Runnable() { // from class: com.byazt.is.InteractViewContainer.3
                @Override // java.lang.Runnable
                public void run() {
                    InteractViewContainer.this.m38477g();
                }
            }, 400L);
        } else {
            m38477g();
        }
    }

    @Override // com.byazt.p446is.InterfaceC8421y
    /* JADX INFO: renamed from: a */
    public void mo38483a() {
        if (m38482y()) {
            setOnClickListener((View.OnClickListener) this.f36999a.getDynamicClickListener());
            performClick();
            if (this.f37006t.m27145gt()) {
                return;
            }
            setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m38477g() {
        if (this.f37009y != null) {
            setOnClickListener((View.OnClickListener) this.f36999a.getDynamicClickListener());
            performClick();
            if (this.f37006t.m27145gt()) {
                return;
            }
            setVisibility(8);
        }
    }
}
