package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Bitmap;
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
import com.anythink.core.common.inner.mixad.p135f.C4727b;
import com.anythink.core.common.inner.p136ui.component.RoundFrameLayout;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.inner.p136ui.p142e.C4789c;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PanelView extends RelativeLayout {
    public static final int TYPE_FULL_SCREEN_BANNER = 0;
    public static final int TYPE_FULL_SCREEN_EMPTY_INFO = 8;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_LANDSCAPE = 6;
    public static final int TYPE_FULL_SCREEN_ENDCARD_HORIZONTAL_PORTRAIT = 1;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_LANDSCAPE = 2;
    public static final int TYPE_FULL_SCREEN_ENDCARD_VERTICAL_PORTRAIT = 5;
    public static final int TYPE_HALF_SCREEN_EMPTY_INFO = 7;
    public static final int TYPE_HALF_SCREEN_HORIZONTAL = 4;
    public static final int TYPE_HALF_SCREEN_VERTICAL = 3;
    public static final int TYPE_LETTER = 9;

    /* JADX INFO: renamed from: a */
    protected boolean f14282a;

    /* JADX INFO: renamed from: b */
    private View f14283b;

    /* JADX INFO: renamed from: c */
    private ImageView f14284c;

    /* JADX INFO: renamed from: d */
    private ImageView f14285d;

    /* JADX INFO: renamed from: e */
    private TextView f14286e;

    /* JADX INFO: renamed from: f */
    private TextView f14287f;

    /* JADX INFO: renamed from: g */
    private ScanningAnimButton f14288g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4771a f14289h;

    /* JADX INFO: renamed from: i */
    private int f14290i;

    /* JADX INFO: renamed from: j */
    private AbstractC4683y f14291j;

    /* JADX INFO: renamed from: k */
    private C4682x f14292k;

    /* JADX INFO: renamed from: l */
    private AbstractC4681w f14293l;

    /* JADX INFO: renamed from: m */
    private int f14294m;

    /* JADX INFO: renamed from: n */
    private boolean f14295n;

    /* JADX INFO: renamed from: o */
    private boolean f14296o;

    /* JADX INFO: renamed from: p */
    private boolean f14297p;

    /* JADX INFO: renamed from: q */
    private List<View> f14298q;

    /* JADX INFO: renamed from: r */
    private View f14299r;

    /* JADX INFO: renamed from: s */
    private final View.OnClickListener f14300s;

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.PanelView$a */
    public interface InterfaceC4771a {
        /* JADX INFO: renamed from: a */
        void m11172a();

        /* JADX INFO: renamed from: b */
        boolean m11173b();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11161a(int i) {
        return i == 1 || i == 2 || i == 5 || i == 6 || i == 9;
    }

    /* JADX INFO: renamed from: d */
    private static void m11167d() {
    }

    public PanelView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14294m = 0;
        this.f14295n = false;
        this.f14296o = false;
        this.f14297p = false;
        this.f14282a = false;
        this.f14300s = new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.PanelView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PanelView.this.f14291j != null) {
                    if (PanelView.this.f14291j.m10793q() == 1) {
                        if (view != PanelView.this.f14288g || PanelView.this.f14289h == null) {
                            return;
                        }
                        InterfaceC4771a unused = PanelView.this.f14289h;
                        int i = C4727b.f14018a;
                        return;
                    }
                    if (PanelView.this.f14289h != null) {
                        if (view == PanelView.this.f14288g) {
                            InterfaceC4771a unused2 = PanelView.this.f14289h;
                            int i2 = C4727b.f14018a;
                        } else {
                            InterfaceC4771a unused3 = PanelView.this.f14289h;
                            int i3 = C4727b.f14018a;
                        }
                    }
                }
            }
        };
    }

    public void init(AbstractC4681w abstractC4681w, C4682x c4682x, int i, boolean z, InterfaceC4771a interfaceC4771a) {
        this.f14289h = interfaceC4771a;
        this.f14290i = i;
        this.f14293l = abstractC4681w;
        this.f14292k = c4682x;
        this.f14291j = c4682x.f13661t;
        this.f14297p = z;
        this.f14295n = abstractC4681w.m10449D();
        this.f14296o = this.f14291j.m10765j() == 1;
        this.f14298q = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private boolean m11160a() {
        return this.f14295n && !this.f14296o;
    }

    /* JADX INFO: renamed from: c */
    private void m11165c() {
        ImageView imageView = this.f14284c;
        if (imageView instanceof RoundImageView) {
            ((RoundImageView) imageView).setNeedRadiu(true);
            int i = this.f14294m;
            if (i == 2 || i == 6) {
                ((RoundImageView) this.f14284c).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.f14284c).setRadiusInDip(12);
            }
            this.f14284c.invalidate();
        }
    }

    public void setLayoutType(int i) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        this.f14294m = i;
        switch (i) {
            case 1:
                if (!m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_horizontal_portrait", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 2:
            case 6:
                if (!m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_landscape_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_landscape", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 3:
                if (this.f14290i == 1) {
                    if (m11170g()) {
                        this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                    } else {
                        this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_horizontal_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                    }
                } else if (!m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_vertical_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 4:
                if (m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_horizontal_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 5:
                if (!m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_portrait_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_endcard_vertical_portrait", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
            case 7:
                this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            case 8:
                this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_full_screen_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            case 9:
                this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_letter", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                break;
            default:
                if (!m11170g()) {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_bottom_banner_without_icon", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                } else {
                    this.f14283b = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_panel_view_bottom_banner", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
                }
                break;
        }
        this.f14282a = i == 1 || i == 2 || i == 5 || i == 6 || i == 9;
        this.f14298q.clear();
        this.f14284c = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_iv_banner_icon", "id"));
        this.f14286e = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_title", "id"));
        this.f14287f = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_desc", "id"));
        this.f14288g = (ScanningAnimButton) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_cta_layout", "id"));
        this.f14285d = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_ad_logo", "id"));
        AbstractC4681w abstractC4681w = this.f14293l;
        ImageView imageView = this.f14284c;
        if (imageView != null) {
            View view = this.f14299r;
            if (view == null) {
                String strM10507m = abstractC4681w.m10507m();
                if (!TextUtils.isEmpty(strM10507m)) {
                    ViewGroup.LayoutParams layoutParams = this.f14284c.getLayoutParams();
                    C5089b.m13499a(getContext()).m13513a(new C5095e(1, strM10507m), layoutParams.width, layoutParams.height, new C47692(strM10507m));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    C5180ak.m14359a(imageView);
                    C5180ak.m14359a(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i2 = this.f14294m;
                    if (i2 == 2 || i2 == 6) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.f14284c = (ImageView) view;
                    }
                }
            }
            if (!m11170g()) {
                this.f14284c.setVisibility(8);
            }
        }
        if (this.f14287f != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10504l())) {
                this.f14287f.setText(abstractC4681w.m10504l());
            } else {
                this.f14287f.setVisibility(8);
            }
        }
        if (this.f14286e != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10501k())) {
                this.f14286e.setText(abstractC4681w.m10501k());
            } else {
                this.f14286e.setVisibility(8);
            }
        }
        if (this.f14288g != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10516p())) {
                this.f14288g.setText(abstractC4681w.m10516p());
            } else {
                this.f14288g.setText(C4789c.m11226a(getContext(), abstractC4681w));
            }
            this.f14288g.setOnClickListener(new ViewOnClickListenerC47703());
            this.f14288g.startAnimation(this.f14292k.f13661t.m10638D());
        }
        new C4787a(abstractC4681w, this.f14292k).m11221b(this);
        if (this.f14284c != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14284c.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14284c);
        }
        if (this.f14286e != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14286e.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14286e);
        }
        if (this.f14287f != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14287f.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14287f);
        }
        if (this.f14288g != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14288g.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14288g);
        }
        if (this.f14285d != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14285d.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14285d);
        }
        View viewFindViewById = this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.f14293l.mo10451E()) {
                viewFindViewById.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(viewFindViewById);
        } else {
            if (!this.f14293l.mo10451E()) {
                this.f14283b.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14283b);
        }
        ImageView imageView2 = this.f14284c;
        if (imageView2 instanceof RoundImageView) {
            ((RoundImageView) imageView2).setNeedRadiu(true);
            int i3 = this.f14294m;
            if (i3 == 2 || i3 == 6) {
                ((RoundImageView) this.f14284c).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.f14284c).setRadiusInDip(12);
            }
            this.f14284c.invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m11168e() {
        this.f14298q.clear();
        this.f14284c = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_iv_banner_icon", "id"));
        this.f14286e = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_title", "id"));
        this.f14287f = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_desc", "id"));
        this.f14288g = (ScanningAnimButton) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_cta_layout", "id"));
        this.f14285d = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_ad_logo", "id"));
    }

    /* JADX INFO: renamed from: f */
    private void m11169f() {
        if (this.f14284c != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14284c.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14284c);
        }
        if (this.f14286e != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14286e.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14286e);
        }
        if (this.f14287f != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14287f.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14287f);
        }
        if (this.f14288g != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14288g.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14288g);
        }
        if (this.f14285d != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14285d.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14285d);
        }
        View viewFindViewById = this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.f14293l.mo10451E()) {
                viewFindViewById.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(viewFindViewById);
        } else {
            if (!this.f14293l.mo10451E()) {
                this.f14283b.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14283b);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11158a(AbstractC4681w abstractC4681w) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        ImageView imageView = this.f14284c;
        if (imageView != null) {
            View view = this.f14299r;
            if (view == null) {
                String strM10507m = abstractC4681w.m10507m();
                if (!TextUtils.isEmpty(strM10507m)) {
                    ViewGroup.LayoutParams layoutParams = this.f14284c.getLayoutParams();
                    C5089b.m13499a(getContext()).m13513a(new C5095e(1, strM10507m), layoutParams.width, layoutParams.height, new C47692(strM10507m));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    C5180ak.m14359a(imageView);
                    C5180ak.m14359a(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i = this.f14294m;
                    if (i == 2 || i == 6) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.f14284c = (ImageView) view;
                    }
                }
            }
            if (!m11170g()) {
                this.f14284c.setVisibility(8);
            }
        }
        if (this.f14287f != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10504l())) {
                this.f14287f.setText(abstractC4681w.m10504l());
            } else {
                this.f14287f.setVisibility(8);
            }
        }
        if (this.f14286e != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10501k())) {
                this.f14286e.setText(abstractC4681w.m10501k());
            } else {
                this.f14286e.setVisibility(8);
            }
        }
        if (this.f14288g != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10516p())) {
                this.f14288g.setText(abstractC4681w.m10516p());
            } else {
                this.f14288g.setText(C4789c.m11226a(getContext(), abstractC4681w));
            }
            this.f14288g.setOnClickListener(new ViewOnClickListenerC47703());
            this.f14288g.startAnimation(this.f14292k.f13661t.m10638D());
        }
        new C4787a(abstractC4681w, this.f14292k).m11221b(this);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.PanelView$2 */
    public class C47692 implements C5089b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f14302a;

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public C47692(String str) {
            this.f14302a = str;
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.f14302a)) {
                PanelView.this.f14284c.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.PanelView$3 */
    public class ViewOnClickListenerC47703 implements View.OnClickListener {
        public ViewOnClickListenerC47703() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PanelView.this.f14289h != null) {
                InterfaceC4771a unused = PanelView.this.f14289h;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public List<View> getClickViews() {
        return this.f14298q;
    }

    public View getIconView() {
        ImageView imageView = this.f14284c;
        View view = this.f14299r;
        return view != null ? view : imageView;
    }

    public View getCTAButton() {
        return this.f14288g;
    }

    /* JADX INFO: renamed from: g */
    private boolean m11170g() {
        return m11171h() || this.f14299r != null;
    }

    public View getTitleView() {
        return this.f14286e;
    }

    public View getDescView() {
        return this.f14287f;
    }

    /* JADX INFO: renamed from: h */
    private boolean m11171h() {
        AbstractC4681w abstractC4681w = this.f14293l;
        return (abstractC4681w == null || TextUtils.isEmpty(abstractC4681w.m10507m())) ? false : true;
    }

    public void setBaseAdIconView(View view) {
        this.f14299r = view;
    }

    /* JADX INFO: renamed from: a */
    private void m11157a(ImageView imageView, View view) {
        ViewGroup viewGroup;
        int iIndexOfChild;
        if (imageView == null || view == null) {
            return;
        }
        imageView.setVisibility(0);
        view.setVisibility(0);
        ViewParent parent = imageView.getParent();
        if (!(parent instanceof ViewGroup) || (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        C5180ak.m14359a(imageView);
        C5180ak.m14359a(view);
        RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
        int i = this.f14294m;
        if (i == 2 || i == 6) {
            roundFrameLayout.setRadius(8);
        } else {
            roundFrameLayout.setRadius(12);
        }
        roundFrameLayout.addView(view);
        viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams);
        roundFrameLayout.setId(imageView.getId());
        if (view instanceof ImageView) {
            this.f14284c = (ImageView) view;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11159a(RoundFrameLayout roundFrameLayout) {
        int i = this.f14294m;
        if (i == 2 || i == 6) {
            roundFrameLayout.setRadius(8);
        } else {
            roundFrameLayout.setRadius(12);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11163b() {
        ViewGroup viewGroup;
        int iIndexOfChild;
        this.f14298q.clear();
        this.f14284c = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_iv_banner_icon", "id"));
        this.f14286e = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_title", "id"));
        this.f14287f = (TextView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_tv_banner_desc", "id"));
        this.f14288g = (ScanningAnimButton) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_cta_layout", "id"));
        this.f14285d = (ImageView) this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_ad_logo", "id"));
        AbstractC4681w abstractC4681w = this.f14293l;
        ImageView imageView = this.f14284c;
        if (imageView != null) {
            View view = this.f14299r;
            if (view == null) {
                String strM10507m = abstractC4681w.m10507m();
                if (!TextUtils.isEmpty(strM10507m)) {
                    ViewGroup.LayoutParams layoutParams = this.f14284c.getLayoutParams();
                    C5089b.m13499a(getContext()).m13513a(new C5095e(1, strM10507m), layoutParams.width, layoutParams.height, new C47692(strM10507m));
                }
            } else if (imageView != null && view != null) {
                imageView.setVisibility(0);
                view.setVisibility(0);
                ViewParent parent = imageView.getParent();
                if ((parent instanceof ViewGroup) && (iIndexOfChild = (viewGroup = (ViewGroup) parent).indexOfChild(imageView)) >= 0) {
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    C5180ak.m14359a(imageView);
                    C5180ak.m14359a(view);
                    RoundFrameLayout roundFrameLayout = new RoundFrameLayout(getContext());
                    int i = this.f14294m;
                    if (i == 2 || i == 6) {
                        roundFrameLayout.setRadius(8);
                    } else {
                        roundFrameLayout.setRadius(12);
                    }
                    roundFrameLayout.addView(view);
                    viewGroup.addView(roundFrameLayout, iIndexOfChild, layoutParams2);
                    roundFrameLayout.setId(imageView.getId());
                    if (view instanceof ImageView) {
                        this.f14284c = (ImageView) view;
                    }
                }
            }
            if (!m11170g()) {
                this.f14284c.setVisibility(8);
            }
        }
        if (this.f14287f != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10504l())) {
                this.f14287f.setText(abstractC4681w.m10504l());
            } else {
                this.f14287f.setVisibility(8);
            }
        }
        if (this.f14286e != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10501k())) {
                this.f14286e.setText(abstractC4681w.m10501k());
            } else {
                this.f14286e.setVisibility(8);
            }
        }
        if (this.f14288g != null) {
            if (!TextUtils.isEmpty(abstractC4681w.m10516p())) {
                this.f14288g.setText(abstractC4681w.m10516p());
            } else {
                this.f14288g.setText(C4789c.m11226a(getContext(), abstractC4681w));
            }
            this.f14288g.setOnClickListener(new ViewOnClickListenerC47703());
            this.f14288g.startAnimation(this.f14292k.f13661t.m10638D());
        }
        new C4787a(abstractC4681w, this.f14292k).m11221b(this);
        if (this.f14284c != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14284c.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14284c);
        }
        if (this.f14286e != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14286e.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14286e);
        }
        if (this.f14287f != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14287f.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14287f);
        }
        if (this.f14288g != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14288g.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14288g);
        }
        if (this.f14285d != null) {
            if (!this.f14293l.mo10451E()) {
                this.f14285d.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14285d);
        }
        View viewFindViewById = this.f14283b.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
        if (viewFindViewById != null) {
            if (!this.f14293l.mo10451E()) {
                viewFindViewById.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(viewFindViewById);
        } else {
            if (!this.f14293l.mo10451E()) {
                this.f14283b.setOnClickListener(this.f14300s);
            }
            this.f14298q.add(this.f14283b);
        }
        ImageView imageView2 = this.f14284c;
        if (imageView2 instanceof RoundImageView) {
            ((RoundImageView) imageView2).setNeedRadiu(true);
            int i2 = this.f14294m;
            if (i2 == 2 || i2 == 6) {
                ((RoundImageView) this.f14284c).setRadiusInDip(8);
            } else {
                ((RoundImageView) this.f14284c).setRadiusInDip(12);
            }
            this.f14284c.invalidate();
        }
    }
}
