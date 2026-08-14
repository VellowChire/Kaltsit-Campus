package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18617f4;
import com.smartdigimkt.p1396r1.C18625g4;
import com.smartdigimkt.p1396r1.C18633h4;
import com.smartdigimkt.p1396r1.C18641i4;
import com.smartdigimkt.p1396r1.C18649j4;
import com.smartdigimkt.p1396r1.InterfaceC18657k4;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18609e4;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundFrameLayout;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PanelView extends RelativeLayout {
    public static final int TYPE_FULL_SCREEN_BANNER = 100;
    public static final int TYPE_FULL_SCREEN_EMPTY_INFO = 108;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_LANDSCAPE = 106;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_PORTRAIT = 101;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_LANDSCAPE = 102;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_PORTRAIT = 105;
    public static final int TYPE_HALF_SCREEN_EMPTY_INFO = 107;
    public static final int TYPE_HALF_SCREEN_HORIZONTAL = 104;
    public static final int TYPE_HALF_SCREEN_VERTICAL = 103;
    public static final int TYPE_LETTER = 109;
    public static final int TYPE_UNINITIALIZED = 0;

    /* JADX INFO: renamed from: a */
    public View f69326a;

    /* JADX INFO: renamed from: b */
    public ImageView f69327b;

    /* JADX INFO: renamed from: c */
    public ImageView f69328c;

    /* JADX INFO: renamed from: d */
    public TextView f69329d;

    /* JADX INFO: renamed from: e */
    public TextView f69330e;

    /* JADX INFO: renamed from: f */
    public CTAButtonLayout f69331f;

    /* JADX INFO: renamed from: g */
    public BaseShakeView f69332g;

    /* JADX INFO: renamed from: h */
    public InterfaceC18657k4 f69333h;

    /* JADX INFO: renamed from: i */
    public int f69334i;

    /* JADX INFO: renamed from: j */
    public AbstractC18075d f69335j;

    /* JADX INFO: renamed from: k */
    public C18016a f69336k;

    /* JADX INFO: renamed from: l */
    public AbstractC18074c f69337l;

    /* JADX INFO: renamed from: m */
    public int f69338m;

    /* JADX INFO: renamed from: n */
    public boolean f69339n;

    /* JADX INFO: renamed from: o */
    public ArrayList f69340o;

    /* JADX INFO: renamed from: p */
    public C18338t f69341p;

    /* JADX INFO: renamed from: q */
    public View f69342q;

    /* JADX INFO: renamed from: r */
    public boolean f69343r;

    /* JADX INFO: renamed from: s */
    public final ViewOnClickListenerC18609e4 f69344s;

    public PanelView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69338m = 0;
        this.f69339n = false;
        this.f69343r = false;
        this.f69344s = new ViewOnClickListenerC18609e4(this);
    }

    private void setDataFrom(AbstractC18074c abstractC18074c) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        ImageView imageView = this.f69327b;
        if (imageView != null) {
            View view = this.f69342q;
            if (view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    AbstractC19107d.m78052a(imageView);
                    AbstractC19107d.m78052a(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i = this.f69338m;
                    if (i == 102 || i == 106) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.f69327b = (ImageView) view;
                    }
                }
            } else {
                String str = abstractC18074c.f66773e;
                if (!TextUtils.isEmpty(str)) {
                    ViewGroup.LayoutParams layoutParams2 = this.f69327b.getLayoutParams();
                    C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), layoutParams2.width, layoutParams2.height, new C18633h4(this, str));
                }
            }
            if (!m77793a()) {
                this.f69327b.setVisibility(8);
            }
        }
        if (this.f69330e != null) {
            if (TextUtils.isEmpty(abstractC18074c.f66771d)) {
                this.f69330e.setVisibility(8);
            } else {
                this.f69330e.setText(abstractC18074c.f66771d);
            }
        }
        if (this.f69329d != null) {
            if (TextUtils.isEmpty(abstractC18074c.f66769c)) {
                this.f69329d.setVisibility(8);
            } else {
                this.f69329d.setText(abstractC18074c.f66769c);
            }
        }
        CTAButtonLayout cTAButtonLayout = this.f69331f;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(abstractC18074c, this.f69336k, this.f69343r, new C18641i4(this));
            int i2 = this.f69338m;
            if (i2 == 108 || i2 == 107) {
                this.f69331f.changeMinorButtonStyle();
            }
        }
        new C18330l(abstractC18074c, this.f69336k).m77342a(this);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77793a() {
        AbstractC18074c abstractC18074c = this.f69337l;
        return ((abstractC18074c == null || TextUtils.isEmpty(abstractC18074c.f66773e)) && this.f69342q == null) ? false : true;
    }

    public View getCTAButton() {
        return this.f69331f;
    }

    public List<View> getClickViews() {
        return this.f69340o;
    }

    public View getDescView() {
        return this.f69330e;
    }

    public View getIconView() {
        ImageView imageView = this.f69327b;
        View view = this.f69342q;
        return view != null ? view : imageView;
    }

    public View getShakeView() {
        return this.f69332g;
    }

    public View getTitleView() {
        return this.f69329d;
    }

    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, int i, boolean z, InterfaceC18657k4 interfaceC18657k4) {
        this.f69333h = interfaceC18657k4;
        this.f69334i = i;
        this.f69337l = abstractC18074c;
        this.f69336k = c18016a;
        this.f69335j = c18016a.f66605r;
        this.f69339n = z;
        abstractC18074c.m77081f();
        int i2 = this.f69335j.f66892h;
        this.f69340o = new ArrayList();
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d == null || !AbstractC19080z.m77990a(abstractC18075d)) {
            return;
        }
        this.f69341p = new C18338t(abstractC18074c, this.f69335j);
    }

    public void notifyHalfScreenEndCardShow() {
        this.f69343r = true;
        CTAButtonLayout cTAButtonLayout = this.f69331f;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(this.f69337l, this.f69336k, true, new C18649j4(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setBaseAdIconView(View view) {
        this.f69342q = view;
    }

    public void setLayoutType(int i) {
        BaseShakeView baseShakeView;
        if (this.f69338m == i) {
            return;
        }
        this.f69338m = i;
        switch (i) {
            case 101:
                if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_horizontal_portrait", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 102:
            case 106:
                if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_landscape_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_landscape", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 103:
                if (this.f69334i != 1) {
                    if (!m77793a()) {
                        this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_vertical_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                    } else {
                        this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                    }
                } else if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_horizontal_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 104:
                if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_horizontal_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 105:
                if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_endcard_vertical_portrait", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 107:
                this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            case 108:
                this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_full_screen_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            case 109:
                this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_letter", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            default:
                if (!m77793a()) {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_bottom_banner_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f69326a = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_bottom_banner", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
        }
        this.f69343r = (i == 101 || i == 102 || i == 105 || i == 106 || i == 109) && !AbstractC19080z.m77992b(this.f69337l, this.f69336k);
        this.f69340o.clear();
        this.f69327b = (ImageView) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_iv_banner_icon", "id"));
        this.f69329d = (TextView) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_banner_title", "id"));
        this.f69330e = (TextView) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_banner_desc", "id"));
        this.f69331f = (CTAButtonLayout) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_panel_cta_layout", "id"));
        this.f69328c = (ImageView) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_ad_logo", "id"));
        try {
            BaseShakeView baseShakeView2 = (BaseShakeView) this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_shake_hint_text", "id"));
            this.f69332g = baseShakeView2;
            baseShakeView2.setShakeSetting(this.f69336k.f66605r, this.f69337l.f66783o);
            this.f69332g.startShakeIconAnimation();
        } catch (Throwable unused) {
        }
        if (this.f69339n && (baseShakeView = this.f69332g) != null && this.f69338m != 108) {
            baseShakeView.setVisibility(0);
        }
        setDataFrom(this.f69337l);
        if (this.f69327b != null) {
            this.f69337l.getClass();
            this.f69327b.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69327b);
        }
        if (this.f69329d != null) {
            this.f69337l.getClass();
            this.f69329d.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69329d);
        }
        if (this.f69330e != null) {
            this.f69337l.getClass();
            this.f69330e.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69330e);
        }
        if (this.f69331f != null) {
            this.f69337l.getClass();
            this.f69331f.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69331f);
        }
        if (this.f69328c != null) {
            this.f69337l.getClass();
            this.f69328c.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69328c);
        }
        if (this.f69332g != null && this.f69339n) {
            this.f69337l.getClass();
            this.f69332g.setOnClickListener(this.f69344s);
            this.f69332g.setOnShakeListener(new C18625g4(this), this.f69335j);
        }
        View viewFindViewById = this.f69326a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            this.f69337l.getClass();
            viewFindViewById.setOnClickListener(this.f69344s);
            this.f69340o.add(viewFindViewById);
        } else {
            this.f69337l.getClass();
            this.f69326a.setOnClickListener(this.f69344s);
            this.f69340o.add(this.f69326a);
        }
        ImageView imageView = this.f69327b;
        if (imageView instanceof RoundImageView) {
            ((RoundImageView) imageView).setNeedRadiu(true);
            int i2 = this.f69338m;
            if (i2 == 102 || i2 == 106) {
                ((RoundImageView) this.f69327b).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.f69327b).setRadiusInDip(12);
            }
            this.f69327b.invalidate();
        }
        C18338t c18338t = this.f69341p;
        if (c18338t != null) {
            c18338t.f67966c = this.f69338m;
            c18338t.f67975l = new C18617f4(this);
            c18338t.m77352a(getContext(), this.f69326a);
        }
    }
}
