package com.beizi.fusion.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6396mh;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScrollClickView extends LinearLayout {
    public static final String DIR_DOWN = "down";
    public static final String DIR_LEFT = "left";
    public static final String DIR_RIGHT = "right";
    public static final String DIR_UP = "up";

    /* JADX INFO: renamed from: a */
    private boolean f27273a;

    /* JADX INFO: renamed from: b */
    ImageView f27274b;

    /* JADX INFO: renamed from: c */
    ImageView f27275c;

    /* JADX INFO: renamed from: d */
    TextView f27276d;

    /* JADX INFO: renamed from: e */
    TextView f27277e;

    /* JADX INFO: renamed from: f */
    private String f27278f;

    /* JADX INFO: renamed from: g */
    private String f27279g;

    /* JADX INFO: renamed from: h */
    private int f27280h;

    /* JADX INFO: renamed from: i */
    private int f27281i;

    /* JADX INFO: renamed from: j */
    private String f27282j;

    /* JADX INFO: renamed from: k */
    private int f27283k;

    /* JADX INFO: renamed from: l */
    private int f27284l;

    /* JADX INFO: renamed from: m */
    private ValueAnimator f27285m;

    /* JADX INFO: renamed from: n */
    private Context f27286n;

    /* JADX INFO: renamed from: o */
    private FrameLayout f27287o;

    /* JADX INFO: renamed from: p */
    private FrameLayout f27288p;

    /* JADX INFO: renamed from: q */
    private LinearLayout f27289q;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.ScrollClickView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6723a implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.ScrollClickView$a$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f27291a;

            public a(int i) {
                this.f27291a = i;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    ViewGroup.LayoutParams layoutParams = ScrollClickView.this.f27274b.getLayoutParams();
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).topMargin = ScrollClickView.this.f27284l - iIntValue;
                    }
                    ViewGroup.LayoutParams layoutParams2 = ScrollClickView.this.f27288p.getLayoutParams();
                    if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        layoutParams2.height = iIntValue - (this.f27291a / 3);
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                        layoutParams3.topMargin = ScrollClickView.this.f27284l - layoutParams3.height;
                    }
                    ScrollClickView.this.f27287o.requestLayout();
                } catch (Exception unused) {
                }
            }
        }

        public RunnableC6723a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ScrollClickView.this.f27287o != null && ScrollClickView.this.f27288p != null) {
                    if (ScrollClickView.this.f27274b.getLayoutParams() == null) {
                        return;
                    }
                    int i = ScrollClickView.this.f27274b.getLayoutParams().height;
                    ScrollClickView scrollClickView = ScrollClickView.this;
                    scrollClickView.f27285m = ValueAnimator.ofInt(i, scrollClickView.f27284l);
                    AbstractC6396mh.m23010c("ScrollClickUtil", "handHeight = " + i + ",scrollbarHeight = " + ScrollClickView.this.f27284l);
                    ViewGroup.LayoutParams layoutParams = ScrollClickView.this.f27275c.getLayoutParams();
                    StringBuilder sb = new StringBuilder();
                    sb.append("handHeight = ");
                    sb.append(i);
                    AbstractC6396mh.m23010c("ScrollClickUtil", sb.toString());
                    if (layoutParams != null) {
                        layoutParams.height = ScrollClickView.this.f27284l;
                    }
                    ScrollClickView.this.f27285m.setDuration(1000L);
                    ScrollClickView.this.f27285m.setRepeatCount(-1);
                    ScrollClickView.this.f27285m.setRepeatMode(1);
                    ScrollClickView.this.f27285m.addUpdateListener(new a(i));
                    return;
                }
                AbstractC6396mh.m23010c("ScrollClickUtil", "scrollContainer or scrollBarContainer is null , please check !");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.ScrollClickView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6724b implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.ScrollClickView$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f27294a;

            public a(int i) {
                this.f27294a = i;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    ViewGroup.LayoutParams layoutParams = ScrollClickView.this.f27287o.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iIntValue;
                    }
                    ViewGroup.LayoutParams layoutParams2 = ScrollClickView.this.f27288p.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = iIntValue - (this.f27294a / 3);
                    }
                    ScrollClickView.this.f27287o.requestLayout();
                } catch (Exception unused) {
                }
            }
        }

        public RunnableC6724b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ScrollClickView.this.f27287o != null && ScrollClickView.this.f27288p != null) {
                    if (ScrollClickView.this.f27274b.getLayoutParams() == null) {
                        return;
                    }
                    int i = ScrollClickView.this.f27274b.getLayoutParams().height;
                    ScrollClickView scrollClickView = ScrollClickView.this;
                    scrollClickView.f27285m = ValueAnimator.ofInt(i, scrollClickView.f27284l);
                    ViewGroup.LayoutParams layoutParams = ScrollClickView.this.f27275c.getLayoutParams();
                    AbstractC6396mh.m23010c("ScrollClickUtil", "handHeight = " + i);
                    if (layoutParams != null) {
                        layoutParams.height = ScrollClickView.this.f27284l;
                    }
                    ScrollClickView.this.f27285m.setDuration(1000L);
                    ScrollClickView.this.f27285m.setRepeatCount(-1);
                    ScrollClickView.this.f27285m.setRepeatMode(1);
                    ScrollClickView.this.f27285m.addUpdateListener(new a(i));
                    return;
                }
                AbstractC6396mh.m23010c("ScrollClickUtil", "scrollContainer or scrollBarContainer is null , please check !");
            } catch (Exception unused) {
            }
        }
    }

    public ScrollClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27273a = false;
        this.f27282j = DIR_UP;
        this.f27283k = 45;
        this.f27284l = 180;
        this.f27289q = null;
        init(context);
    }

    public void buildRealView() {
        try {
            if (DIR_UP.equalsIgnoreCase(this.f27282j)) {
                this.f27289q = (LinearLayout) LayoutInflater.from(this.f27286n).inflate(C5985R.layout.beizi_layout_scrollview_up, this);
            } else if (DIR_DOWN.equalsIgnoreCase(this.f27282j)) {
                this.f27289q = (LinearLayout) LayoutInflater.from(this.f27286n).inflate(C5985R.layout.beizi_layout_scrollview_down, this);
            }
        } catch (Throwable unused) {
            if (DIR_UP.equalsIgnoreCase(this.f27282j)) {
                this.f27289q = (LinearLayout) LayoutInflater.from(this.f27286n.getApplicationContext()).inflate(C5985R.layout.beizi_layout_scrollview_up, this);
            } else if (DIR_DOWN.equalsIgnoreCase(this.f27282j)) {
                this.f27289q = (LinearLayout) LayoutInflater.from(this.f27286n.getApplicationContext()).inflate(C5985R.layout.beizi_layout_scrollview_down, this);
            }
        }
        try {
            LinearLayout linearLayout = this.f27289q;
            if (linearLayout == null) {
                return;
            }
            this.f27274b = (ImageView) linearLayout.findViewById(C5985R.id.hand);
            this.f27275c = (ImageView) this.f27289q.findViewById(C5985R.id.scrollbar);
            this.f27276d = (TextView) this.f27289q.findViewById(C5985R.id.title);
            this.f27277e = (TextView) this.f27289q.findViewById(C5985R.id.details);
            this.f27287o = (FrameLayout) this.f27289q.findViewById(C5985R.id.scroll_container);
            this.f27288p = (FrameLayout) this.f27289q.findViewById(C5985R.id.scrollbar_container);
            this.f27283k = AbstractC6670vo.m25097a(this.f27286n, this.f27283k);
            this.f27284l = AbstractC6670vo.m25097a(this.f27286n, this.f27284l) + this.f27283k;
            TextView textView = this.f27276d;
            if (textView != null) {
                textView.setText(this.f27278f);
                this.f27276d.setTextSize(2, this.f27280h);
            }
            TextView textView2 = this.f27277e;
            if (textView2 != null) {
                textView2.setText(this.f27279g);
                this.f27277e.setTextSize(2, this.f27281i);
            }
            ImageView imageView = this.f27274b;
            if (imageView == null || this.f27275c == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.f27275c.getLayoutParams();
            if (layoutParams != null) {
                int i = this.f27283k;
                layoutParams.width = i;
                layoutParams.height = i;
                if (layoutParams2 != null) {
                    layoutParams2.height = this.f27284l;
                    layoutParams2.width = (int) (i * 0.55f);
                }
            }
            if (DIR_DOWN.equalsIgnoreCase(this.f27282j)) {
                m25439a();
            } else if (DIR_UP.equalsIgnoreCase(this.f27282j)) {
                m25441b();
            } else {
                if ("left".equalsIgnoreCase(this.f27282j)) {
                    return;
                }
                "right".equalsIgnoreCase(this.f27282j);
            }
        } catch (Exception unused2) {
        }
    }

    public void init(Context context) {
        if (this.f27273a) {
            return;
        }
        this.f27286n = context;
        this.f27273a = true;
    }

    public void setDetailText(String str) {
        this.f27279g = str;
    }

    public void setDetailsFont(int i) {
        this.f27281i = i;
    }

    public void setHandWidth(int i) {
        this.f27283k = i;
    }

    public void setScrollDirection(String str) {
        this.f27282j = str;
    }

    public void setScrollbarHeight(int i) {
        this.f27284l = i;
    }

    public void setTitleFont(int i) {
        this.f27280h = i;
    }

    public void setTitleText(String str) {
        this.f27278f = str;
    }

    public void startAnim() {
        StringBuilder sb = new StringBuilder();
        sb.append("startAnim animator != null ? ");
        sb.append(this.f27285m != null);
        AbstractC6396mh.m23010c("ScrollClickUtil", sb.toString());
        try {
            ValueAnimator valueAnimator = this.f27285m;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        } catch (Exception unused) {
        }
    }

    public void stopAnim() {
        try {
            ValueAnimator valueAnimator = this.f27285m;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.f27285m.cancel();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m25441b() {
        try {
            this.f27274b.post(new RunnableC6723a());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25439a() {
        try {
            this.f27274b.post(new RunnableC6724b());
        } catch (Exception unused) {
        }
    }

    public ScrollClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27273a = false;
        this.f27282j = DIR_UP;
        this.f27283k = 45;
        this.f27284l = 180;
        this.f27289q = null;
        init(context);
    }

    public ScrollClickView(Context context) {
        super(context);
        this.f27273a = false;
        this.f27282j = DIR_UP;
        this.f27283k = 45;
        this.f27284l = 180;
        this.f27289q = null;
        init(context);
    }
}
