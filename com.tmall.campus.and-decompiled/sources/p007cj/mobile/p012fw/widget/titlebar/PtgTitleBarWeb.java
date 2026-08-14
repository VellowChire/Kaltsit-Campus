package p007cj.mobile.p012fw.widget.titlebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile._kr;
import p007cj.mobile._la;
import p007cj.mobile._p2;
import p007cj.mobile.p012fw.activity.PtgWebActivity;
import p007cj.mobile.p012fw.widget.web.AdvancedWebView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgTitleBarWeb extends _kr {

    /* JADX INFO: renamed from: _t */
    public InterfaceC2103_d f2971_t;

    /* JADX INFO: renamed from: _u */
    public ImageView f2972_u;

    /* JADX INFO: renamed from: _v */
    public ImageView f2973_v;

    /* JADX INFO: renamed from: _w */
    public View f2974_w;

    /* JADX INFO: renamed from: cj.mobile.fw.widget.titlebar.PtgTitleBarWeb$_a */
    public class ViewOnClickListenerC2100_a implements View.OnClickListener {
        public ViewOnClickListenerC2100_a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC2103_d interfaceC2103_d = PtgTitleBarWeb.this.f2971_t;
            if (interfaceC2103_d != null) {
                _la _laVar = (_la) interfaceC2103_d;
                PtgWebActivity ptgWebActivity = _laVar.f1770_a;
                AdvancedWebView advancedWebView = ptgWebActivity.f2753_b;
                if (advancedWebView == null) {
                    ptgWebActivity.finish();
                } else if (advancedWebView.m1308_b()) {
                    _laVar.f1770_a.finish();
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.titlebar.PtgTitleBarWeb$_b */
    public class ViewOnClickListenerC2101_b implements View.OnClickListener {
        public ViewOnClickListenerC2101_b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC2103_d interfaceC2103_d = PtgTitleBarWeb.this.f2971_t;
            if (interfaceC2103_d != null) {
                _la _laVar = (_la) interfaceC2103_d;
                PtgWebActivity ptgWebActivity = _laVar.f1770_a;
                _p2 _p2Var = ptgWebActivity.f2757_f;
                if (_p2Var == null) {
                    ptgWebActivity.finish();
                } else if (_p2Var.m1084_a()) {
                    _laVar.f1770_a.finish();
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.titlebar.PtgTitleBarWeb$_c */
    public class ViewOnClickListenerC2102_c implements View.OnClickListener {
        public ViewOnClickListenerC2102_c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC2103_d interfaceC2103_d = PtgTitleBarWeb.this.f2971_t;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.titlebar.PtgTitleBarWeb$_d */
    public interface InterfaceC2103_d {
    }

    public PtgTitleBarWeb(Context context) {
        super(context);
    }

    public PtgTitleBarWeb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PtgTitleBarWeb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // p007cj.mobile._kr
    /* JADX INFO: renamed from: _a */
    public final void mo857_a() {
        super.mo857_a();
    }

    @Override // p007cj.mobile._kr
    /* JADX INFO: renamed from: _b */
    public final void mo860_b() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        View viewInflate = View.inflate(getContext(), C1244R.layout.fw_layout_web_view_left, null);
        this.f2972_u = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgBack);
        this.f2973_v = (ImageView) viewInflate.findViewById(C1244R.id.ptgImgClose);
        this.f2972_u.setOnClickListener(new ViewOnClickListenerC2100_a());
        this.f2973_v.setOnClickListener(new ViewOnClickListenerC2101_b());
        this.f1665_a.setGravity(17);
        this.f1665_a.addView(viewInflate);
        addView(this.f1665_a, layoutParams);
    }

    @Override // p007cj.mobile._kr
    /* JADX INFO: renamed from: _c */
    public final void mo861_c() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        View viewInflate = View.inflate(getContext(), C1244R.layout.fw_layout_web_view_right, null);
        this.f2974_w = viewInflate;
        ((TextView) this.f2974_w.findViewById(C1244R.id.ptgWebRightTitle)).setText("分享");
        this.f2974_w.setOnClickListener(new ViewOnClickListenerC2102_c());
        this.f1668_d.addView(this.f2974_w);
        addView(this.f1668_d, layoutParams);
    }

    /* JADX INFO: renamed from: _d */
    public final void m1300_d() {
        View view = this.f2974_w;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // p007cj.mobile._kr, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LinearLayout linearLayout;
        int measuredWidth;
        int i5;
        int i6;
        LinearLayout linearLayout2;
        this.f1677_m = getResources().getDisplayMetrics().widthPixels;
        LinearLayout linearLayout3 = this.f1665_a;
        linearLayout3.layout(0, this.f1678_n, linearLayout3.getMeasuredWidth(), this.f1665_a.getMeasuredHeight() + this.f1678_n);
        LinearLayout linearLayout4 = this.f1668_d;
        linearLayout4.layout(this.f1677_m - linearLayout4.getMeasuredWidth(), this.f1678_n, this.f1677_m, this.f1668_d.getMeasuredHeight() + this.f1678_n);
        if (this.f1665_a.getMeasuredWidth() > this.f1668_d.getMeasuredWidth()) {
            linearLayout = this.f1671_g;
            measuredWidth = this.f1665_a.getMeasuredWidth();
            i5 = this.f1678_n;
            i6 = this.f1677_m;
            linearLayout2 = this.f1665_a;
        } else {
            linearLayout = this.f1671_g;
            measuredWidth = this.f1668_d.getMeasuredWidth();
            i5 = this.f1678_n;
            i6 = this.f1677_m;
            linearLayout2 = this.f1668_d;
        }
        linearLayout.layout(measuredWidth, i5, i6 - linearLayout2.getMeasuredWidth(), getMeasuredHeight());
        this.f1675_k.layout(0, getMeasuredHeight() - this.f1675_k.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // p007cj.mobile._kr, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        LinearLayout linearLayout;
        int i3;
        LinearLayout linearLayout2;
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            int i4 = this.f1679_o;
            size = this.f1678_n + i4;
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else {
            size = View.MeasureSpec.getSize(i2) + this.f1678_n;
        }
        measureChild(this.f1665_a, i, i2);
        measureChild(this.f1668_d, i, i2);
        if (this.f1665_a.getMeasuredWidth() > this.f1668_d.getMeasuredWidth()) {
            linearLayout = this.f1671_g;
            i3 = this.f1677_m;
            linearLayout2 = this.f1665_a;
        } else {
            linearLayout = this.f1671_g;
            i3 = this.f1677_m;
            linearLayout2 = this.f1668_d;
        }
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(i3 - (linearLayout2.getMeasuredWidth() * 2), 1073741824), i2);
        measureChild(this.f1675_k, i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }

    public void setOnClickListener(InterfaceC2103_d interfaceC2103_d) {
        this.f2971_t = interfaceC2103_d;
    }
}
