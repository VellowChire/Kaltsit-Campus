package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6770xn;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.SlideModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView;
import com.beizi.fusion.widget.ScrollClickView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeArcView extends ScopeSimpleView {

    /* JADX INFO: renamed from: e */
    private EnumC6030c f22890e;

    /* JADX INFO: renamed from: f */
    private C6031d f22891f;

    /* JADX INFO: renamed from: g */
    private final Paint f22892g;

    /* JADX INFO: renamed from: h */
    private final Paint f22893h;

    /* JADX INFO: renamed from: i */
    private final Paint f22894i;

    /* JADX INFO: renamed from: j */
    private final Paint f22895j;

    /* JADX INFO: renamed from: k */
    private final Paint f22896k;

    /* JADX INFO: renamed from: l */
    private final Path f22897l;

    /* JADX INFO: renamed from: m */
    private Drawable f22898m;

    /* JADX INFO: renamed from: n */
    private float f22899n;

    /* JADX INFO: renamed from: o */
    private float f22900o;

    /* JADX INFO: renamed from: p */
    private float f22901p;

    /* JADX INFO: renamed from: q */
    private float f22902q;

    /* JADX INFO: renamed from: r */
    private float f22903r;

    /* JADX INFO: renamed from: s */
    private float f22904s;

    /* JADX INFO: renamed from: t */
    private float f22905t;

    /* JADX INFO: renamed from: u */
    private ValueAnimator f22906u;

    /* JADX INFO: renamed from: v */
    private ValueAnimator f22907v;

    /* JADX INFO: renamed from: w */
    private final int f22908w;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6028a implements Runnable {
        public RunnableC6028a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScopeArcView.this.m19694c();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6029b implements Runnable {
        public RunnableC6029b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScopeArcView.this.m19694c();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum EnumC6030c {
        SemiArc,
        HandArc
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class C6031d {

        /* JADX INFO: renamed from: h */
        private static final C6031d f22914h = new C6031d(3.0f, ScrollClickView.DIR_UP, "#0000004D", "#E5E5E5FF");

        /* JADX INFO: renamed from: a */
        private final float f22915a;

        /* JADX INFO: renamed from: b */
        private final String f22916b;

        /* JADX INFO: renamed from: c */
        private final long f22917c = 1200;

        /* JADX INFO: renamed from: d */
        private final String f22918d = "跳转至第三方应用或网页";

        /* JADX INFO: renamed from: e */
        private final String f22919e = "滑动或点击";

        /* JADX INFO: renamed from: f */
        private final int[] f22920f;

        /* JADX INFO: renamed from: g */
        private final String f22921g;

        public C6031d(float f, String str, String str2, String str3) {
            this.f22915a = f;
            this.f22916b = str;
            this.f22920f = m19699a(str2);
            this.f22921g = str3;
        }

        /* JADX INFO: renamed from: a */
        private int[] m19699a(String str) {
            int i;
            int i2;
            int i3 = 77;
            int i4 = 0;
            if (!TextUtils.isEmpty(str) && str.startsWith("#")) {
                String strSubstring = str.substring(1);
                if (strSubstring.length() == 6) {
                    i4 = Integer.parseInt(strSubstring.substring(0, 2), 16);
                    i2 = Integer.parseInt(strSubstring.substring(2, 4), 16);
                    i = Integer.parseInt(strSubstring.substring(4, 6), 16);
                } else if (strSubstring.length() == 8) {
                    i3 = Integer.parseInt(strSubstring.substring(0, 2), 16);
                    i4 = Integer.parseInt(strSubstring.substring(2, 4), 16);
                    i2 = Integer.parseInt(strSubstring.substring(4, 6), 16);
                    i = Integer.parseInt(strSubstring.substring(6, 8), 16);
                } else {
                    i = 0;
                    i2 = 0;
                }
                return new int[]{i3, i4, i2, i};
            }
            return new int[]{0, 0, 0, 77};
        }
    }

    public ScopeArcView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19691b() {
        float f;
        float f2;
        float f3;
        float f4;
        float width = getWidth();
        float height = getHeight();
        float f5 = 0.0f;
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f6 = this.f22891f.f22915a;
        String str = this.f22891f.f22916b;
        if ("all".equalsIgnoreCase(str) && this.f22890e == EnumC6030c.SemiArc) {
            float f7 = width * 0.5f;
            this.f22899n = f7;
            float f8 = height * 0.5f;
            this.f22900o = f8;
            this.f22901p = Math.min(f7, f8) - (f6 * 0.5f);
        } else {
            float f9 = height * 0.5f;
            float fMin = Math.min(f9, m19674a(60.0f));
            if (this.f22890e == EnumC6030c.HandArc) {
                f = width * 0.5f;
                f2 = width;
                f3 = 0.0f;
                f4 = fMin;
                if (m19688a(f5, fMin, f, f3, f2, f4)) {
                    float[] fArrM19689a = m19689a(f5, fMin, f, f3, f2, f4, f6 * 0.5f);
                    this.f22899n = fArrM19689a[0];
                    this.f22900o = fArrM19689a[1];
                    this.f22901p = Math.max(fArrM19689a[2], f6 * 2.0f);
                } else {
                    this.f22899n = 0.5f * width;
                    this.f22900o = f9;
                    this.f22901p = Math.max(Math.min(width, height) * 0.4f, f6 * 2.0f);
                }
            } else {
                str.getClass();
                switch (str) {
                    case "down":
                        fMin = height - fMin;
                        f = width * 0.5f;
                        f2 = width;
                        f3 = height;
                        f4 = fMin;
                        break;
                    case "left":
                        f2 = width;
                        f4 = height;
                        f = 0.0f;
                        fMin = 0.0f;
                        f3 = f9;
                        f5 = f2;
                        break;
                    case "right":
                        f = width;
                        f4 = height;
                        fMin = 0.0f;
                        f2 = 0.0f;
                        f3 = f9;
                        break;
                }
                if (m19688a(f5, fMin, f, f3, f2, f4)) {
                }
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19694c() {
        if (!isAttachedToWindow() || getVisibility() != 0 || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        ValueAnimator valueAnimator = this.f22906u;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            startAnimation();
        }
    }

    private void setConfig(C6031d c6031d) {
        ValueAnimator valueAnimator;
        this.f22891f = c6031d;
        m19691b();
        if (!isAttachedToWindow() || (valueAnimator = this.f22906u) == null || !valueAnimator.isStarted()) {
            invalidate();
        } else {
            stopAnimation();
            startAnimation();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView, com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        super.bindRenderModel(renderModel);
        setConfig(m19681a(renderModel));
        this.f22892g.setColor(Color.argb(this.f22891f.f22920f[0], this.f22891f.f22920f[1], this.f22891f.f22920f[2], this.f22891f.f22920f[3]));
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeSimpleView, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        super.fillContent(aVar);
        RenderModel renderModel = this.f22991b;
        if (renderModel == null || renderModel.getViewModel() == null) {
            return;
        }
        ViewModel viewModel = this.f22991b.getViewModel();
        AbstractC6770xn.m25743a(getContext(), this, "#00000000", AbstractC6531qo.m24045i(viewModel.getBorderSize()), viewModel.getBorderColor(), AbstractC6770xn.m25741a(viewModel.getBorderRadius(), getLayoutParams().height));
        aVar.mo20500b(this.f22991b.getId());
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).setClipChildren(false);
        }
        post(new RunnableC6028a());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        stopAnimation();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iM19678a = m19678a(canvas, m19680a());
        super.onDraw(canvas);
        this.f22893h.setStrokeWidth(this.f22891f.f22915a);
        this.f22893h.setColor(Color.parseColor(this.f22891f.f22921g));
        float fMax = Math.max(0.0f, this.f22901p + this.f22902q);
        this.f22897l.reset();
        this.f22897l.addCircle(this.f22899n, this.f22900o, fMax, Path.Direction.CW);
        canvas.drawPath(this.f22897l, this.f22892g);
        canvas.drawPath(this.f22897l, this.f22893h);
        m19692b(canvas);
        if (this.f22890e == EnumC6030c.HandArc) {
            m19683a(canvas);
        }
        canvas.restoreToCount(iM19678a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m19691b();
        post(new Runnable() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m19694c();
            }
        });
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            stopAnimation();
        } else {
            post(new RunnableC6029b());
        }
    }

    public void setDisplayMode(EnumC6030c enumC6030c) {
        this.f22890e = enumC6030c;
    }

    public void startAnimation() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        stopAnimation();
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        final DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22906u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1200L);
        this.f22906u.setRepeatCount(-1);
        this.f22906u.setInterpolator(new LinearInterpolator());
        this.f22906u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.m19682a(accelerateDecelerateInterpolator, decelerateInterpolator, valueAnimator);
            }
        });
        if (this.f22890e == EnumC6030c.SemiArc) {
            this.f22906u.start();
        } else if (!"left".equalsIgnoreCase(this.f22891f.f22916b) && !"right".equalsIgnoreCase(this.f22891f.f22916b)) {
            this.f22906u.start();
        }
        if (this.f22890e == EnumC6030c.HandArc) {
            ValueAnimator valueAnimatorM19679a = m19679a(1200L);
            this.f22907v = valueAnimatorM19679a;
            valueAnimatorM19679a.start();
        }
    }

    public void stopAnimation() {
        ValueAnimator valueAnimator = this.f22906u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f22906u = null;
        }
        ValueAnimator valueAnimator2 = this.f22907v;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f22907v = null;
        }
        this.f22902q = 0.0f;
        this.f22903r = 0.3f;
        this.f22892g.setColor(Color.argb(this.f22891f.f22920f[0], this.f22891f.f22920f[1], this.f22891f.f22920f[2], this.f22891f.f22920f[3]));
        this.f22904s = 0.0f;
        this.f22905t = 0.0f;
        invalidate();
    }

    public ScopeArcView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScopeArcView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22890e = EnumC6030c.HandArc;
        Paint paint = new Paint(1);
        this.f22892g = paint;
        Paint paint2 = new Paint(1);
        this.f22893h = paint2;
        Paint paint3 = new Paint(1);
        this.f22894i = paint3;
        Paint paint4 = new Paint(1);
        this.f22895j = paint4;
        Paint paint5 = new Paint(1);
        this.f22896k = paint5;
        this.f22897l = new Path();
        this.f22903r = 0.3f;
        this.f22908w = ViewConfiguration.get(context).getScaledTouchSlop();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(Color.argb(76, 0, 0, 0));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setColor(-1);
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        paint3.setShadowLayer(3.0f, 0.0f, 1.0f, Color.argb(128, 0, 0, 0));
        paint4.setColor(-1);
        paint4.setTextAlign(align);
        paint4.setShadowLayer(3.0f, 0.0f, 1.0f, Color.argb(128, 0, 0, 0));
        paint5.setStyle(style);
        paint5.setColor(Color.rgb(51, 153, 255));
        paint5.setShadowLayer(6.0f, 0.0f, 2.0f, Color.argb(128, 0, 0, 0));
        this.f22898m = getResources().getDrawable(C5985R.drawable.asnp_hand, null);
        m19691b();
    }

    /* JADX INFO: renamed from: a */
    private C6031d m19681a(RenderModel renderModel) {
        String str;
        String slideDirection;
        SlideModel slideModel;
        if (renderModel == null) {
            return C6031d.f22914h;
        }
        ViewModel viewModel = renderModel.getViewModel();
        String str2 = "#E5E5E5FF";
        str = "#0000004D";
        if (viewModel != null) {
            String borderSize = viewModel.getBorderSize();
            String bgColor = viewModel.getBgColor();
            String borderColor = viewModel.getBorderColor();
            float fM24044h = AbstractC6531qo.m24044h(borderSize);
            f = fM24044h > 0.0f ? fM24044h : 3.0f;
            str = TextUtils.isEmpty(bgColor) ? "#0000004D" : bgColor;
            if (!TextUtils.isEmpty(borderColor)) {
                str2 = borderColor;
            }
        }
        InteractionModel interactionModel = renderModel.getInteractionModel();
        if (interactionModel != null && (slideModel = interactionModel.getSlideModel()) != null) {
            slideDirection = slideModel.getSlideDirection("normal");
        } else {
            slideDirection = ScrollClickView.DIR_UP;
        }
        return new C6031d(f, slideDirection, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m19695a(float f, float f2) {
        return ((float) Math.hypot((double) (f - this.f22899n), (double) (f2 - this.f22900o))) <= Math.max(0.0f, this.f22901p + this.f22902q) + this.f22891f.f22915a;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private RectF m19680a() {
        float fM19674a;
        float fM19674a2;
        float fM19674a3;
        float fM19674a4 = m19674a(28.0f);
        if (this.f22890e == EnumC6030c.HandArc) {
            String str = this.f22891f.f22916b;
            str.getClass();
            switch (str) {
                case "up":
                    fM19674a2 = m19674a(120.0f) + m19674a(52.0f) + fM19674a4;
                    fM19674a = fM19674a4;
                    fM19674a3 = fM19674a;
                    break;
                case "all":
                    float fM19674a5 = m19674a(56.0f) + fM19674a4;
                    float fM19674a6 = m19674a(56.0f) + fM19674a4;
                    float fM19674a7 = m19674a(56.0f) + fM19674a4;
                    fM19674a = fM19674a6;
                    fM19674a3 = fM19674a4 + m19674a(56.0f);
                    fM19674a4 = fM19674a5;
                    fM19674a2 = fM19674a7;
                    break;
                case "down":
                    fM19674a = fM19674a4;
                    fM19674a3 = m19674a(100.0f) + m19674a(40.0f) + m19674a(52.0f) + fM19674a4;
                    fM19674a2 = fM19674a;
                    break;
                case "left":
                case "right":
                    float fM19674a8 = m19674a(72.0f) + fM19674a4;
                    fM19674a = m19674a(72.0f) + fM19674a4;
                    fM19674a3 = fM19674a4;
                    fM19674a4 = fM19674a8;
                    fM19674a2 = fM19674a3;
                    break;
                default:
                    fM19674a = fM19674a4;
                    fM19674a2 = fM19674a;
                    fM19674a3 = fM19674a2;
                    break;
            }
        }
        return new RectF(fM19674a4, fM19674a2, fM19674a, fM19674a3);
    }

    /* JADX INFO: renamed from: b */
    private String[] m19693b(RenderModel renderModel) {
        ViewModel viewModel;
        String normal = "跳转至第三方应用或网页";
        String normal2 = "滑动或点击";
        if (renderModel != null && (viewModel = renderModel.getViewModel()) != null) {
            StatusTitleModel interactiveTitle = viewModel.getInteractiveTitle();
            if (interactiveTitle != null) {
                normal = interactiveTitle.getNormal() != null ? interactiveTitle.getNormal().getNormal() : "";
            }
            StatusTitleModel interactiveSubTitle = viewModel.getInteractiveSubTitle();
            if (interactiveSubTitle != null) {
                normal2 = interactiveSubTitle.getNormal() != null ? interactiveSubTitle.getNormal().getNormal() : "";
            }
        }
        return new String[]{normal, normal2};
    }

    /* JADX INFO: renamed from: a */
    private int m19678a(Canvas canvas, RectF rectF) {
        return canvas.saveLayer(-rectF.left, -rectF.top, getWidth() + rectF.right, getHeight() + rectF.bottom, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19682a(TimeInterpolator timeInterpolator, TimeInterpolator timeInterpolator2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f22902q = m19676a(fFloatValue, 0.0f, m19674a(20.0f), 0.0f, timeInterpolator, timeInterpolator2);
        float fM19676a = m19676a(fFloatValue, 0.3f, 0.45f, 0.3f, timeInterpolator, timeInterpolator2);
        this.f22903r = fM19676a;
        this.f22892g.setColor(Color.argb(m19677a((int) (fM19676a * 255.0f), 0, 255), this.f22891f.f22920f[1], this.f22891f.f22920f[2], this.f22891f.f22920f[3]));
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    private void m19692b(Canvas canvas) {
        String[] strArrM19693b = m19693b(this.f22991b);
        String str = strArrM19693b[0];
        String str2 = strArrM19693b[1];
        float fMin = Math.min(m19674a(30.0f), Math.min(getWidth() / 2.0f, getHeight() / 4.0f));
        String str3 = this.f22891f.f22916b;
        this.f22894i.setTextSize(m19690b(17.0f));
        this.f22894i.setFakeBoldText(true);
        this.f22895j.setTextSize(m19690b(15.0f));
        this.f22895j.setFakeBoldText(false);
        if (this.f22890e == EnumC6030c.HandArc) {
            float height = ((getHeight() * 0.5f) - fMin) - this.f22894i.getFontMetrics().ascent;
            canvas.drawText(str, getWidth() * 0.5f, height, this.f22894i);
            canvas.drawText(str2, getWidth() * 0.5f, height + this.f22894i.getFontSpacing(), this.f22895j);
            return;
        }
        if (!ScrollClickView.DIR_UP.equalsIgnoreCase(str3) && !ScrollClickView.DIR_DOWN.equalsIgnoreCase(str3) && !"all".equalsIgnoreCase(str3)) {
            if ("right".equalsIgnoreCase(str3)) {
                float fMax = Math.max(fMin, m19674a(22.0f));
                float width = getWidth() * 0.5f;
                float fM19674a = m19674a(8.0f) * 0.5f;
                float f = fMax * 0.5f;
                m19684a(canvas, str, width + fM19674a + f, true);
                m19684a(canvas, str2, (width - fM19674a) - f, false);
                return;
            }
            float fMax2 = Math.max(fMin, m19674a(22.0f));
            float width2 = getWidth() * 0.5f;
            float fM19674a2 = m19674a(8.0f) * 0.5f;
            float f2 = fMax2 * 0.5f;
            m19684a(canvas, str, (width2 - fM19674a2) - f2, true);
            m19684a(canvas, str2, width2 + fM19674a2 + f2, false);
            return;
        }
        float height2 = ((getHeight() * 0.5f) - fMin) - this.f22894i.getFontMetrics().ascent;
        canvas.drawText(str, getWidth() * 0.5f, height2, this.f22894i);
        canvas.drawText(str2, getWidth() * 0.5f, height2 + this.f22894i.getFontSpacing(), this.f22895j);
    }

    /* JADX INFO: renamed from: a */
    private void m19684a(Canvas canvas, String str, float f, boolean z) {
        Paint paint = z ? this.f22894i : this.f22895j;
        char[] charArray = str.toCharArray();
        if (charArray.length == 0) {
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = (fontMetrics.descent - fontMetrics.ascent) * 1.08f;
        float height = ((getHeight() - (charArray.length * f2)) * 0.5f) - fontMetrics.ascent;
        for (char c : charArray) {
            canvas.drawText(String.valueOf(c), f, height, paint);
            height += f2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private void m19683a(Canvas canvas) {
        float f;
        float f2;
        float fM19674a = m19674a(50.0f);
        float width = getWidth();
        float height = getHeight();
        float fM19674a2 = m19674a(8.0f);
        String str = this.f22891f.f22916b;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 96673:
                if (str.equals("all")) {
                    b = 0;
                }
                break;
            case 3089570:
                if (str.equals(ScrollClickView.DIR_DOWN)) {
                    b = 1;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b = 2;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 3;
                }
                break;
        }
        float f3 = (width - fM19674a) * 0.5f;
        switch (b) {
            case 0:
            case 2:
            case 3:
                f = (height - fM19674a) * 0.5f;
                break;
            case 1:
                f = (height - fM19674a) - fM19674a2;
                break;
            default:
                f = fM19674a2 * 0.5f;
                break;
        }
        float f4 = f3 + this.f22904s;
        float f5 = f + this.f22905t;
        this.f22898m.setBounds((int) f4, (int) f5, (int) (f4 + fM19674a), (int) (f5 + fM19674a));
        if ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str)) {
            f2 = 90.0f;
        } else {
            ScrollClickView.DIR_DOWN.equalsIgnoreCase(str);
            f2 = 0.0f;
        }
        if (f2 != 0.0f) {
            canvas.save();
            canvas.rotate(f2, (r2 + r1) * 0.5f, (r9 + r0) * 0.5f);
            this.f22898m.draw(canvas);
            canvas.restore();
            return;
        }
        this.f22898m.draw(canvas);
    }

    /* JADX INFO: renamed from: b */
    private float m19690b(float f) {
        return f * getResources().getDisplayMetrics().scaledDensity;
    }

    /* JADX INFO: renamed from: a */
    private ValueAnimator m19679a(long j) {
        final String str = this.f22891f.f22916b;
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        final DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        if ("all".equalsIgnoreCase(str)) {
            long jMax = Math.max(1L, j * 2);
            float fM19674a = m19674a(50.0f);
            float f = -fM19674a;
            final float[][] fArr = {new float[]{0.0f, f}, new float[]{0.0f, fM19674a}, new float[]{f, 0.0f}, new float[]{fM19674a, 0.0f}, new float[]{f, f}, new float[]{fM19674a, fM19674a}, new float[]{fM19674a, f}, new float[]{f, fM19674a}};
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(jMax);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.m19687a(fArr, accelerateDecelerateInterpolator, decelerateInterpolator, valueAnimator);
                }
            });
            return valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(Math.max(1L, j));
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.prefab.ScopeArcView$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.m19686a(str, accelerateDecelerateInterpolator, decelerateInterpolator, valueAnimator);
            }
        });
        return valueAnimatorOfFloat2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19687a(float[][] fArr, TimeInterpolator timeInterpolator, TimeInterpolator timeInterpolator2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int length = fArr.length;
        float f = fFloatValue * length;
        int iM19677a = m19677a((int) f, 0, length - 1);
        int i = (iM19677a + 1) % length;
        float fM19675a = m19675a(f - iM19677a, 0.0f, 1.0f);
        float[] fArr2 = fArr[iM19677a];
        float[] fArr3 = fArr[i];
        if (iM19677a % 2 != 0) {
            timeInterpolator = timeInterpolator2;
        }
        float interpolation = timeInterpolator.getInterpolation(fM19675a);
        float f2 = fArr2[0];
        this.f22904s = f2 + ((fArr3[0] - f2) * interpolation);
        float f3 = fArr2[1];
        this.f22905t = f3 + ((fArr3[1] - f3) * interpolation);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m19686a(String str, TimeInterpolator timeInterpolator, TimeInterpolator timeInterpolator2, ValueAnimator valueAnimator) {
        float fFloatValue;
        fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        str.getClass();
        switch (str) {
            case "up":
                this.f22904s = 0.0f;
                this.f22905t = m19676a(fFloatValue, 0.0f, -m19674a(120.0f), 0.0f, timeInterpolator, timeInterpolator2);
                break;
            case "down":
                this.f22904s = 0.0f;
                this.f22905t = m19676a(fFloatValue, -m19674a(100.0f), m19674a(20.0f), -m19674a(100.0f), timeInterpolator, timeInterpolator2);
                break;
            case "left":
                this.f22904s = m19676a(fFloatValue, m19674a(60.0f), -m19674a(60.0f), m19674a(60.0f), timeInterpolator, timeInterpolator2);
                this.f22905t = 0.0f;
                break;
            case "right":
                this.f22904s = m19676a(fFloatValue, -m19674a(60.0f), m19674a(60.0f), -m19674a(60.0f), timeInterpolator, timeInterpolator2);
                this.f22905t = 0.0f;
                break;
            default:
                this.f22904s = 0.0f;
                this.f22905t = 0.0f;
                break;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    private float m19674a(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: a */
    private static int m19677a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    /* JADX INFO: renamed from: a */
    private static float m19675a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m19688a(float f, float f2, float f3, float f4, float f5, float f6) {
        return Math.abs(((f3 - f) * (f6 - f2)) - ((f4 - f2) * (f5 - f))) < 1.0E-4f;
    }

    /* JADX INFO: renamed from: a */
    private static float[] m19689a(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = (f3 - f) * 2.0f;
        float f9 = (f4 - f2) * 2.0f;
        float f10 = f * f;
        float f11 = ((f3 * f3) - f10) + (f4 * f4);
        float f12 = f2 * f2;
        float f13 = f11 - f12;
        float f14 = (f5 - f) * 2.0f;
        float f15 = (f6 - f2) * 2.0f;
        float f16 = (((f5 * f5) - f10) + (f6 * f6)) - f12;
        float f17 = (f8 * f15) - (f14 * f9);
        return new float[]{((f15 * f13) - (f9 * f16)) / f17, ((f8 * f16) - (f14 * f13)) / f17, ((float) Math.hypot(r5 - f, r0 - f2)) - f7};
    }

    /* JADX INFO: renamed from: a */
    private static float m19676a(float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, TimeInterpolator timeInterpolator2) {
        if (f <= 0.7f) {
            return f2 + ((f3 - f2) * timeInterpolator.getInterpolation(m19675a(f / 0.7f, 0.0f, 1.0f)));
        }
        return f3 + ((f4 - f3) * timeInterpolator2.getInterpolation(m19675a((f - 0.7f) / 0.3f, 0.0f, 1.0f)));
    }
}
