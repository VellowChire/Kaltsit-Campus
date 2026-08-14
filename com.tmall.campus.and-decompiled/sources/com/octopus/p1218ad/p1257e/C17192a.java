package com.octopus.p1218ad.p1257e;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.widget.ScrollClickView;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.e.a */
/* JADX INFO: compiled from: ScrollClickView.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17192a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    ImageView f63158a;

    /* JADX INFO: renamed from: b */
    ImageView f63159b;

    /* JADX INFO: renamed from: c */
    TextView f63160c;

    /* JADX INFO: renamed from: d */
    private boolean f63161d;

    /* JADX INFO: renamed from: e */
    private String f63162e;

    /* JADX INFO: renamed from: f */
    private int f63163f;

    /* JADX INFO: renamed from: g */
    private String f63164g;

    /* JADX INFO: renamed from: h */
    private int f63165h;

    /* JADX INFO: renamed from: i */
    private int f63166i;

    /* JADX INFO: renamed from: j */
    private ValueAnimator f63167j;

    /* JADX INFO: renamed from: k */
    private Context f63168k;

    /* JADX INFO: renamed from: l */
    private FrameLayout f63169l;

    /* JADX INFO: renamed from: m */
    private FrameLayout f63170m;

    /* JADX INFO: renamed from: n */
    private LinearLayout f63171n;

    public C17192a(Context context) {
        super(context);
        this.f63161d = false;
        this.f63163f = 12;
        this.f63164g = ScrollClickView.DIR_UP;
        this.f63165h = 45;
        this.f63166i = 180;
        this.f63171n = null;
        m74621a(context);
    }

    public void setTitleText(String str) {
        this.f63162e = str;
    }

    public void setScrollDirection(String str) {
        this.f63164g = str;
    }

    public void setTitleFont(int i) {
        this.f63163f = i;
    }

    /* JADX INFO: renamed from: a */
    public void m74620a() {
        StringBuilder sb = new StringBuilder();
        sb.append("startAnim animator != null ? ");
        sb.append(this.f63167j != null);
        C17177f.m74451b("ScrollClickUtil", sb.toString());
        ValueAnimator valueAnimator = this.f63167j;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74622b() {
        ValueAnimator valueAnimator = this.f63167j;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f63167j.cancel();
        }
    }

    public void setHandWidth(int i) {
        this.f63165h = i;
    }

    public void setScrollbarHeight(int i) {
        this.f63166i = i;
    }

    /* JADX INFO: renamed from: c */
    public void m74623c() {
        try {
            if (!ScrollClickView.DIR_UP.equalsIgnoreCase(this.f63164g)) {
                if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f63164g)) {
                    this.f63171n = (LinearLayout) LayoutInflater.from(this.f63168k).inflate(C17080R.layout.oct_layout_scrollview_down, this);
                }
            } else {
                this.f63171n = (LinearLayout) LayoutInflater.from(this.f63168k).inflate(C17080R.layout.oct_layout_scrollview_up, this);
            }
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            if (!ScrollClickView.DIR_UP.equalsIgnoreCase(this.f63164g)) {
                if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f63164g)) {
                    this.f63171n = (LinearLayout) LayoutInflater.from(this.f63168k.getApplicationContext()).inflate(C17080R.layout.oct_layout_scrollview_down, this);
                }
            } else {
                this.f63171n = (LinearLayout) LayoutInflater.from(this.f63168k.getApplicationContext()).inflate(C17080R.layout.oct_layout_scrollview_up, this);
            }
        }
        LinearLayout linearLayout = this.f63171n;
        if (linearLayout == null) {
            return;
        }
        this.f63158a = (ImageView) linearLayout.findViewById(C17080R.id.hand);
        this.f63159b = (ImageView) this.f63171n.findViewById(C17080R.id.scrollbar);
        this.f63160c = (TextView) this.f63171n.findViewById(C17080R.id.title);
        this.f63169l = (FrameLayout) this.f63171n.findViewById(C17080R.id.scroll_container);
        this.f63170m = (FrameLayout) this.f63171n.findViewById(C17080R.id.scrollbar_container);
        this.f63165h = ViewUtil.dip2px(this.f63168k, this.f63165h);
        this.f63166i = ViewUtil.dip2px(this.f63168k, this.f63166i) + this.f63165h;
        TextView textView = this.f63160c;
        if (textView != null) {
            textView.setText(this.f63162e);
            this.f63160c.setTextSize(2, this.f63163f);
        }
        ImageView imageView = this.f63158a;
        if (imageView == null || this.f63159b == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f63159b.getLayoutParams();
        if (layoutParams != null) {
            int i = this.f63165h;
            layoutParams.width = i;
            layoutParams.height = i;
            if (layoutParams2 != null) {
                layoutParams2.height = this.f63166i;
                layoutParams2.width = (int) (i * 0.55f);
            }
        }
        if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f63164g)) {
            m74619e();
        } else if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f63164g)) {
            m74618d();
        } else {
            if ("left".equalsIgnoreCase(this.f63164g)) {
                return;
            }
            "right".equalsIgnoreCase(this.f63164g);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m74618d() {
        this.f63158a.post(new Runnable() { // from class: com.octopus.ad.e.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C17192a.this.f63169l == null || C17192a.this.f63170m == null) {
                    C17177f.m74451b("ScrollClickUtil", "scrollContainer or scrollBarContainer is null , please check !");
                    return;
                }
                if (C17192a.this.f63158a.getLayoutParams() == null) {
                    return;
                }
                final int i = C17192a.this.f63158a.getLayoutParams().height;
                C17192a c17192a = C17192a.this;
                c17192a.f63167j = ValueAnimator.ofInt(i, c17192a.f63166i);
                C17177f.m74451b("ScrollClickUtil", "handHeight = " + i + ",scrollbarHeight = " + C17192a.this.f63166i);
                ViewGroup.LayoutParams layoutParams = C17192a.this.f63159b.getLayoutParams();
                StringBuilder sb = new StringBuilder();
                sb.append("handHeight = ");
                sb.append(i);
                C17177f.m74451b("ScrollClickUtil", sb.toString());
                if (layoutParams != null) {
                    layoutParams.height = C17192a.this.f63166i;
                }
                C17192a.this.f63167j.setDuration(1000L);
                C17192a.this.f63167j.setRepeatCount(-1);
                C17192a.this.f63167j.setRepeatMode(1);
                C17192a.this.f63167j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.octopus.ad.e.a.1.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        ViewGroup.LayoutParams layoutParams2 = C17192a.this.f63158a.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).topMargin = C17192a.this.f63166i - iIntValue;
                        }
                        ViewGroup.LayoutParams layoutParams3 = C17192a.this.f63170m.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            layoutParams3.height = iIntValue - (i / 3);
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                            layoutParams4.topMargin = C17192a.this.f63166i - layoutParams4.height;
                        }
                        C17192a.this.f63169l.requestLayout();
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m74619e() {
        this.f63158a.post(new Runnable() { // from class: com.octopus.ad.e.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C17192a.this.f63169l == null || C17192a.this.f63170m == null) {
                    C17177f.m74451b("ScrollClickUtil", "scrollContainer or scrollBarContainer is null , please check !");
                    return;
                }
                if (C17192a.this.f63158a.getLayoutParams() == null) {
                    return;
                }
                final int i = C17192a.this.f63158a.getLayoutParams().height;
                C17192a c17192a = C17192a.this;
                c17192a.f63167j = ValueAnimator.ofInt(i, c17192a.f63166i);
                ViewGroup.LayoutParams layoutParams = C17192a.this.f63159b.getLayoutParams();
                C17177f.m74451b("ScrollClickUtil", "handHeight = " + i);
                if (layoutParams != null) {
                    layoutParams.height = C17192a.this.f63166i;
                }
                C17192a.this.f63167j.setDuration(1000L);
                C17192a.this.f63167j.setRepeatCount(-1);
                C17192a.this.f63167j.setRepeatMode(1);
                C17192a.this.f63167j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.octopus.ad.e.a.2.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        ViewGroup.LayoutParams layoutParams2 = C17192a.this.f63169l.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = iIntValue;
                        }
                        ViewGroup.LayoutParams layoutParams3 = C17192a.this.f63170m.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.height = iIntValue - (i / 3);
                        }
                        C17192a.this.f63169l.requestLayout();
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m74621a(Context context) {
        if (this.f63161d) {
            return;
        }
        this.f63168k = context;
        this.f63161d = true;
    }
}
