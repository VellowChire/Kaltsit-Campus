package com.byazt.p461ji;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.InterfaceC8136a;
import com.byazt.p583pg.AbstractC9458fo;
import com.byazt.p583pg.AbstractC9469z;
import com.byazt.p583pg.C9459g;
import com.byazt.p583pg.EnumC9457dt;
import com.byazt.p583pg.EnumC9460h;
import com.byazt.p583pg.EnumC9461i;
import com.byazt.p583pg.EnumC9462ju;
import com.byazt.p583pg.EnumC9465t;
import com.byazt.p583pg.EnumC9466vf;
import com.byazt.p583pg.EnumC9467w;
import com.byazt.p583pg.EnumC9468y;
import com.byazt.p583pg.InterfaceC9464mj;
import com.byazt.p654sj.C9941y;
import com.byazt.p654sj.InterfaceC9937mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 255, 256})
public class YogaLayout extends ViewGroup implements InterfaceC8136a, InterfaceC9937mj {

    /* JADX INFO: renamed from: a */
    public final AbstractC9458fo f37507a;

    /* JADX INFO: renamed from: dt */
    public C9941y f37508dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC7246dt f37509t;

    /* JADX INFO: renamed from: vf */
    public final Map<View, AbstractC9458fo> f37510vf;

    public YogaLayout(Context context) {
        this(context, null, 0);
    }

    public YogaLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37508dt = new C9941y(this);
        AbstractC9458fo abstractC9458foM45162vf = AbstractC9469z.m45162vf();
        this.f37507a = abstractC9458foM45162vf;
        this.f37510vf = new HashMap();
        abstractC9458foM45162vf.mo26445vf(this);
        abstractC9458foM45162vf.mo26441vf((InterfaceC9464mj) new C8524a());
        m39050vf((C8525vf) generateDefaultLayoutParams(), abstractC9458foM45162vf, this);
    }

    public AbstractC9458fo getYogaNode() {
        return this.f37507a;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9458fo m39055vf(View view) {
        return this.f37510vf.get(view);
    }

    @Override // com.byazt.p413hl.InterfaceC8136a
    /* JADX INFO: renamed from: vf */
    public void mo36643vf(int i) {
        AbstractC9458fo abstractC9458fo = this.f37507a;
        if (abstractC9458fo != null) {
            m39053vf(abstractC9458fo, i);
            requestLayout();
        }
    }

    @Override // com.byazt.p413hl.InterfaceC8136a
    /* JADX INFO: renamed from: a */
    public void mo36640a(int i) {
        AbstractC9458fo abstractC9458fo = this.f37507a;
        if (abstractC9458fo != null) {
            m39047a(abstractC9458fo, i);
            requestLayout();
        }
    }

    @Override // com.byazt.p413hl.InterfaceC8136a
    /* JADX INFO: renamed from: vf */
    public void mo36644vf(View view, int i) {
        AbstractC9458fo abstractC9458foM39055vf;
        if (view == null || (abstractC9458foM39055vf = m39055vf(view)) == null) {
            return;
        }
        m39053vf(abstractC9458foM39055vf, i);
        view.requestLayout();
    }

    @Override // com.byazt.p413hl.InterfaceC8136a
    /* JADX INFO: renamed from: a */
    public void mo36641a(View view, int i) {
        AbstractC9458fo abstractC9458foM39055vf;
        if (view == null || (abstractC9458foM39055vf = m39055vf(view)) == null) {
            return;
        }
        m39047a(abstractC9458foM39055vf, i);
        view.requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    private void m39053vf(AbstractC9458fo abstractC9458fo, int i) {
        if (i == -1) {
            abstractC9458fo.mo26421i(100.0f);
        } else if (i == -2) {
            abstractC9458fo.mo26414dt();
        } else {
            abstractC9458fo.mo26415dt(i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39047a(AbstractC9458fo abstractC9458fo, int i) {
        if (i == -1) {
            abstractC9458fo.mo26425mj(100.0f);
        } else if (i == -2) {
            abstractC9458fo.mo26420i();
        } else {
            abstractC9458fo.mo26448w(i);
        }
    }

    @Override // com.byazt.p413hl.InterfaceC8136a
    /* JADX INFO: renamed from: t */
    public void mo36642t(View view, int i) {
        m39054dt(view, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC9458fo abstractC9458foM45162vf;
        this.f37507a.mo26441vf((InterfaceC9464mj) null);
        if (view instanceof VirtualYogaLayout) {
            VirtualYogaLayout virtualYogaLayout = (VirtualYogaLayout) view;
            virtualYogaLayout.m39046vf(this);
            AbstractC9458fo yogaNode = virtualYogaLayout.getYogaNode();
            AbstractC9458fo abstractC9458fo = this.f37507a;
            abstractC9458fo.mo26437vf(yogaNode, abstractC9458fo.mo26431vf());
            return;
        }
        super.addView(view, i, layoutParams);
        if (this.f37510vf.containsKey(view)) {
            return;
        }
        if (view instanceof YogaLayout) {
            abstractC9458foM45162vf = ((YogaLayout) view).getYogaNode();
        } else {
            if (this.f37510vf.containsKey(view)) {
                abstractC9458foM45162vf = this.f37510vf.get(view);
            } else {
                abstractC9458foM45162vf = AbstractC9469z.m45162vf();
            }
            abstractC9458foM45162vf.mo26445vf(view);
            abstractC9458foM45162vf.mo26441vf((InterfaceC9464mj) new C8524a());
        }
        m39050vf((C8525vf) view.getLayoutParams(), abstractC9458foM45162vf, view);
        this.f37510vf.put(view, abstractC9458foM45162vf);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.f37507a.mo26431vf()));
        } else {
            AbstractC9458fo abstractC9458fo2 = this.f37507a;
            abstractC9458fo2.mo26437vf(abstractC9458foM45162vf, abstractC9458fo2.mo26431vf());
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m39054dt(View view, int i) {
        int iMo26432vf;
        view.setVisibility(i);
        try {
            AbstractC9458fo abstractC9458fo = this.f37510vf.get(view);
            Object tag = view.getTag(151060224);
            if (i != 0) {
                if (i != 8 || (iMo26432vf = this.f37507a.mo26432vf(abstractC9458fo)) == -1) {
                    return;
                }
                this.f37507a.mo26409a(iMo26432vf);
                view.setTag(151060224, Integer.valueOf(iMo26432vf));
                m39051vf(this.f37507a);
                return;
            }
            if (tag == null || this.f37507a.mo26432vf(abstractC9458fo) != -1) {
                return;
            }
            int iIntValue = ((Integer) tag).intValue();
            if (iIntValue < this.f37507a.mo26431vf()) {
                this.f37507a.mo26437vf(this.f37510vf.get(view), iIntValue);
            } else {
                this.f37507a.mo26437vf(this.f37510vf.get(view), this.f37507a.mo26431vf());
            }
            m39051vf(this.f37507a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39051vf(AbstractC9458fo abstractC9458fo) {
        if (abstractC9458fo.mo26408a() != null) {
            m39051vf(abstractC9458fo.mo26408a());
        } else {
            abstractC9458fo.mo26435vf(Float.NaN, Float.NaN);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39056vf(View view, AbstractC9458fo abstractC9458fo) {
        this.f37510vf.put(view, abstractC9458fo);
        addView(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        m39049vf(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        m39049vf(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        m39049vf(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m39049vf(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m39049vf(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            m39049vf(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            m39049vf(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    /* JADX INFO: renamed from: vf */
    private void m39049vf(View view, boolean z) {
        try {
            AbstractC9458fo abstractC9458fo = this.f37510vf.get(view);
            if (abstractC9458fo == null) {
                return;
            }
            AbstractC9458fo abstractC9458foMo26408a = abstractC9458fo.mo26408a();
            int i = 0;
            while (true) {
                if (i >= abstractC9458foMo26408a.mo26431vf()) {
                    break;
                }
                if (abstractC9458foMo26408a.mo26433vf(i).equals(abstractC9458fo)) {
                    abstractC9458foMo26408a.mo26409a(i);
                    break;
                }
                i++;
            }
            abstractC9458fo.mo26445vf((Object) null);
            this.f37510vf.remove(view);
            if (z) {
                this.f37507a.mo26435vf(Float.NaN, Float.NaN);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39052vf(AbstractC9458fo abstractC9458fo, float f, float f2) {
        View view = (View) abstractC9458fo.mo26416fo();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(abstractC9458fo.mo26447w() + f);
            int iRound2 = Math.round(abstractC9458fo.mo26424mj() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(abstractC9458fo.mo26449y()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(abstractC9458fo.mo26418g()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iMo26431vf = abstractC9458fo.mo26431vf();
        for (int i = 0; i < iMo26431vf; i++) {
            if (equals(view)) {
                m39052vf(abstractC9458fo.mo26433vf(i), f, f2);
            } else if (!(view instanceof YogaLayout)) {
                m39052vf(abstractC9458fo.mo26433vf(i), abstractC9458fo.mo26447w() + f, abstractC9458fo.mo26424mj() + f2);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29951vf(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29946a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29947dt();
        }
        if (!(getParent() instanceof YogaLayout)) {
            m39048vf(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        m39052vf(this.f37507a, 0.0f, 0.0f);
        InterfaceC7246dt interfaceC7246dt2 = this.f37509t;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29950vf(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof YogaLayout)) {
            m39048vf(i, i2);
        }
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            setMeasuredDimension(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            setMeasuredDimension(Math.round(this.f37507a.mo26449y()), Math.round(this.f37507a.mo26418g()));
        }
        InterfaceC7246dt interfaceC7246dt2 = this.f37509t;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29949t();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39048vf(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.f37507a.mo26448w(size2);
        }
        if (mode == 1073741824) {
            this.f37507a.mo26415dt(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.f37507a.mo26452z(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.f37507a.mo26417fo(size);
        }
        this.f37507a.mo26435vf(Float.NaN, Float.NaN);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39050vf(C8525vf c8525vf, AbstractC9458fo abstractC9458fo, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            abstractC9458fo.mo26442vf(EnumC9465t.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                abstractC9458fo.mo26411a(EnumC9457dt.LEFT, r0.left);
                abstractC9458fo.mo26411a(EnumC9457dt.TOP, r0.top);
                abstractC9458fo.mo26411a(EnumC9457dt.RIGHT, r0.right);
                abstractC9458fo.mo26411a(EnumC9457dt.BOTTOM, r0.bottom);
            }
        }
        for (int i = 0; i < c8525vf.f37526vf.size(); i++) {
            int iKeyAt = c8525vf.f37526vf.keyAt(i);
            float fFloatValue = c8525vf.f37526vf.valueAt(i).floatValue();
            if (iKeyAt == 4) {
                abstractC9458fo.mo26430t(EnumC9466vf.m45153vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                abstractC9458fo.mo26443vf(EnumC9466vf.m45153vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                abstractC9458fo.mo26412a(EnumC9466vf.m45153vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                abstractC9458fo.mo26422l(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    abstractC9458fo.mo26427t();
                } else {
                    abstractC9458fo.mo26428t(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                abstractC9458fo.mo26439vf(EnumC9461i.m45142vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                abstractC9458fo.mo26434vf(fFloatValue);
            } else if (iKeyAt == 7) {
                abstractC9458fo.mo26410a(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    abstractC9458fo.mo26425mj(100.0f);
                } else if (fFloatValue == -2.0f) {
                    abstractC9458fo.mo26420i();
                } else {
                    abstractC9458fo.mo26448w(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                abstractC9458fo.mo26436vf(EnumC9457dt.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                abstractC9458fo.mo26444vf(EnumC9467w.m45157vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                abstractC9458fo.mo26436vf(EnumC9457dt.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                abstractC9458fo.mo26436vf(EnumC9457dt.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                abstractC9458fo.mo26436vf(EnumC9457dt.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                abstractC9458fo.mo26419g(fFloatValue);
            } else if (iKeyAt == 27) {
                abstractC9458fo.mo26450y(fFloatValue);
            } else if (iKeyAt == 22) {
                abstractC9458fo.mo26411a(EnumC9457dt.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                abstractC9458fo.mo26411a(EnumC9457dt.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                abstractC9458fo.mo26411a(EnumC9457dt.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                abstractC9458fo.mo26411a(EnumC9457dt.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                abstractC9458fo.mo26429t(EnumC9457dt.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                abstractC9458fo.mo26429t(EnumC9457dt.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                abstractC9458fo.mo26429t(EnumC9457dt.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                abstractC9458fo.mo26429t(EnumC9457dt.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                abstractC9458fo.mo26440vf(EnumC9462ju.m45146vf(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    abstractC9458fo.mo26421i(100.0f);
                } else if (fFloatValue == -2.0f) {
                    abstractC9458fo.mo26414dt();
                } else {
                    abstractC9458fo.mo26415dt(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                abstractC9458fo.mo26438vf(EnumC9460h.m45138vf(Math.round(fFloatValue)));
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8525vf(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C8525vf(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8525vf;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f37509t;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39057vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f37509t = abstractViewOnTouchListenerC8137t;
    }

    public void setBorderRadius(float f) {
        this.f37508dt.m47981vf(f);
    }

    public float getBorderRadius() {
        return this.f37508dt.m47980vf();
    }

    public void setRipple(float f) {
        C9941y c9941y = this.f37508dt;
        if (c9941y != null) {
            c9941y.m47976a(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRipple() {
        return this.f37508dt.getRipple();
    }

    public void setShine(float f) {
        C9941y c9941y = this.f37508dt;
        if (c9941y != null) {
            c9941y.m47979t(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getShine() {
        return this.f37508dt.getShine();
    }

    public void setStretch(float f) {
        C9941y c9941y = this.f37508dt;
        if (c9941y != null) {
            c9941y.m47977dt(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getStretch() {
        return this.f37508dt.getStretch();
    }

    public void setRubIn(float f) {
        C9941y c9941y = this.f37508dt;
        if (c9941y != null) {
            c9941y.m47978i(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRubIn() {
        return this.f37508dt.getRubIn();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f37508dt.m47982vf(i);
    }

    /* JADX INFO: renamed from: com.byazt.ji.YogaLayout$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 255, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM2})
    public static class C8525vf extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public SparseArray<String> f37511a;

        /* JADX INFO: renamed from: cz */
        public float f37512cz;

        /* JADX INFO: renamed from: dt */
        public float f37513dt;

        /* JADX INFO: renamed from: fo */
        public float f37514fo;

        /* JADX INFO: renamed from: g */
        public float f37515g;

        /* JADX INFO: renamed from: h */
        public float f37516h;

        /* JADX INFO: renamed from: i */
        public float f37517i;

        /* JADX INFO: renamed from: jq */
        public float f37518jq;

        /* JADX INFO: renamed from: ju */
        public float f37519ju;

        /* JADX INFO: renamed from: l */
        public float f37520l;

        /* JADX INFO: renamed from: lg */
        public float f37521lg;

        /* JADX INFO: renamed from: mj */
        public float f37522mj;

        /* JADX INFO: renamed from: qa */
        public float f37523qa;

        /* JADX INFO: renamed from: t */
        public float f37524t;

        /* JADX INFO: renamed from: tn */
        public float f37525tn;

        /* JADX INFO: renamed from: vf */
        public SparseArray<Float> f37526vf;

        /* JADX INFO: renamed from: w */
        public float f37527w;

        /* JADX INFO: renamed from: y */
        public float f37528y;

        /* JADX INFO: renamed from: z */
        public float f37529z;

        public C8525vf(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof C8525vf) {
                C8525vf c8525vf = (C8525vf) layoutParams;
                this.f37526vf = c8525vf.f37526vf.clone();
                this.f37511a = c8525vf.f37511a.clone();
                return;
            }
            this.f37526vf = new SparseArray<>();
            this.f37511a = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.f37526vf.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.f37526vf.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public C8525vf(int i, int i2) {
            super(i, i2);
            this.f37526vf = new SparseArray<>();
            this.f37511a = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.f37526vf.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.f37526vf.put(16, Float.valueOf(i2));
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m39073vf(float f) {
            this.f37522mj = f;
            this.f37526vf.put(5, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: a */
        public void m39060a(float f) {
            this.f37528y = f;
            this.f37526vf.put(6, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: t */
        public void m39072t(float f) {
            this.f37515g = f;
            this.f37526vf.put(7, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: dt */
        public void m39062dt(float f) {
            this.f37514fo = f;
            this.f37526vf.put(8, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: i */
        public void m39066i(float f) {
            this.f37529z = f;
            this.f37526vf.put(9, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: w */
        public void m39074w(float f) {
            this.f37520l = f;
            this.f37526vf.put(14, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: mj */
        public void m39070mj(float f) {
            this.f37519ju = f;
            this.f37526vf.put(10, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: y */
        public void m39075y(float f) {
            this.f37516h = f;
            this.f37526vf.put(11, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: g */
        public void m39064g(float f) {
            this.f37521lg = f;
            this.f37526vf.put(12, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: fo */
        public void m39063fo(float f) {
            this.f37523qa = f;
            this.f37526vf.put(13, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: z */
        public void m39076z(float f) {
            this.f37524t = f;
            this.f37526vf.put(17, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: l */
        public void m39068l(float f) {
            this.f37513dt = f;
            this.f37526vf.put(18, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: ju */
        public void m39067ju(float f) {
            this.f37517i = f;
            this.f37526vf.put(19, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: h */
        public void m39065h(float f) {
            this.f37527w = f;
            this.f37526vf.put(20, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: lg */
        public void m39069lg(float f) {
            this.f37512cz = f;
            this.f37526vf.put(25, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: qa */
        public void m39071qa(float f) {
            this.f37518jq = f;
            this.f37526vf.put(27, Float.valueOf(f));
        }

        /* JADX INFO: renamed from: cz */
        public void m39061cz(float f) {
            this.f37525tn = f;
            this.f37526vf.put(28, Float.valueOf(f));
        }
    }

    /* JADX INFO: renamed from: com.byazt.ji.YogaLayout$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 255, 2517})
    public static class C8524a implements InterfaceC9464mj {
        @Override // com.byazt.p583pg.InterfaceC9464mj
        /* JADX INFO: renamed from: vf */
        public long mo39059vf(AbstractC9458fo abstractC9458fo, float f, EnumC9468y enumC9468y, float f2, EnumC9468y enumC9468y2) {
            View view = (View) abstractC9458fo.mo26416fo();
            if (view == null || (view instanceof YogaLayout)) {
                return C9459g.m45136vf(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, m39058vf(enumC9468y)), View.MeasureSpec.makeMeasureSpec((int) f2, m39058vf(enumC9468y2)));
            return C9459g.m45136vf(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        /* JADX INFO: renamed from: vf */
        private int m39058vf(EnumC9468y enumC9468y) {
            if (enumC9468y == EnumC9468y.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return enumC9468y == EnumC9468y.EXACTLY ? 1073741824 : 0;
        }
    }
}
