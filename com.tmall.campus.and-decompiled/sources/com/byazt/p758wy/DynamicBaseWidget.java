package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7042i;
import com.byazt.p265ar.C7043mj;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.C8493vf;
import com.byazt.p496lb.C8765a;
import com.byazt.p505ln.C8825pw;
import com.byazt.p505ln.C8826qa;
import com.byazt.p636rr.C9836vf;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p808ze.C11059vf;
import com.byazt.p808ze.InterfaceC11058a;
import com.byazt.p823zt.C11201y;
import com.bytedance.component.sdk.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1860})
public abstract class DynamicBaseWidget extends FrameLayout implements InterfaceC11058a, InterfaceC10624dt, InterfaceC10625i {

    /* JADX INFO: renamed from: a */
    public float f48210a;

    /* JADX INFO: renamed from: c */
    public float f48211c;

    /* JADX INFO: renamed from: cp */
    public boolean f48212cp;

    /* JADX INFO: renamed from: cz */
    public C8765a f48213cz;

    /* JADX INFO: renamed from: dt */
    public float f48214dt;

    /* JADX INFO: renamed from: fo */
    public int f48215fo;

    /* JADX INFO: renamed from: g */
    public int f48216g;

    /* JADX INFO: renamed from: h */
    public DynamicRootView f48217h;

    /* JADX INFO: renamed from: i */
    public float f48218i;

    /* JADX INFO: renamed from: jq */
    public C11059vf f48219jq;

    /* JADX INFO: renamed from: ju */
    public C7047y f48220ju;

    /* JADX INFO: renamed from: l */
    public C7043mj f48221l;

    /* JADX INFO: renamed from: lg */
    public View f48222lg;

    /* JADX INFO: renamed from: mj */
    public int f48223mj;

    /* JADX INFO: renamed from: ot */
    public C8825pw f48224ot;

    /* JADX INFO: renamed from: qa */
    public boolean f48225qa;

    /* JADX INFO: renamed from: t */
    public float f48226t;

    /* JADX INFO: renamed from: tn */
    public float f48227tn;

    /* JADX INFO: renamed from: vf */
    public float f48228vf;

    /* JADX INFO: renamed from: w */
    public float f48229w;

    /* JADX INFO: renamed from: y */
    public int f48230y;

    /* JADX INFO: renamed from: z */
    public Context f48231z;

    /* JADX INFO: renamed from: p */
    public static final View.OnTouchListener f48209p = new View.OnTouchListener() { // from class: com.byazt.wy.DynamicBaseWidget.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };

    /* JADX INFO: renamed from: e */
    public static final View.OnClickListener f48208e = new View.OnClickListener() { // from class: com.byazt.wy.DynamicBaseWidget.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getShineValue() {
        return this.f48210a;
    }

    public void setShineValue(float f) {
        this.f48210a = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getRippleValue() {
        return this.f48228vf;
    }

    public void setRippleValue(float f) {
        this.f48228vf = f;
        postInvalidate();
    }

    @Override // com.byazt.p808ze.InterfaceC11058a
    public float getMarqueeValue() {
        return this.f48227tn;
    }

    public void setMarqueeValue(float f) {
        this.f48227tn = f;
        postInvalidate();
    }

    public float getStretchValue() {
        return this.f48211c;
    }

    public void setStretchValue(float f) {
        this.f48211c = f;
        this.f48219jq.m53972vf(this, f);
    }

    public DynamicBaseWidget(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context);
        this.f48212cp = true;
        this.f48231z = context;
        this.f48217h = dynamicRootView;
        this.f48220ju = c7047y;
        this.f48226t = c7047y.m27487w();
        this.f48214dt = c7047y.m27468mj();
        this.f48218i = c7047y.m27489y();
        this.f48229w = c7047y.m27460g();
        this.f48216g = (int) C11201y.m54956vf(this.f48231z, this.f48226t);
        this.f48215fo = (int) C11201y.m54956vf(this.f48231z, this.f48214dt);
        this.f48223mj = (int) C11201y.m54956vf(this.f48231z, this.f48218i);
        this.f48230y = (int) C11201y.m54956vf(this.f48231z, this.f48229w);
        C7043mj c7043mj = new C7043mj(c7047y.m27459fo());
        this.f48221l = c7043mj;
        if (c7043mj.m27150jq() > 0) {
            this.f48223mj += this.f48221l.m27150jq() * 2;
            this.f48230y += this.f48221l.m27150jq() * 2;
            this.f48216g -= this.f48221l.m27150jq();
            this.f48215fo -= this.f48221l.m27150jq();
            List<C7047y> listM27490z = c7047y.m27490z();
            if (listM27490z != null) {
                for (C7047y c7047y2 : listM27490z) {
                    c7047y2.m27474t(c7047y2.m27487w() + C11201y.m54951a(this.f48231z, this.f48221l.m27150jq()));
                    c7047y2.m27457dt(c7047y2.m27468mj() + C11201y.m54951a(this.f48231z, this.f48221l.m27150jq()));
                    c7047y2.m27479vf(C11201y.m54951a(this.f48231z, this.f48221l.m27150jq()));
                    c7047y2.m27450a(C11201y.m54951a(this.f48231z, this.f48221l.m27150jq()));
                }
            }
        }
        this.f48225qa = this.f48221l.m27146h() > 0.0d;
        this.f48219jq = new C11059vf();
    }

    public void setShouldInvisible(boolean z) {
        this.f48225qa = z;
    }

    public boolean getBeginInvisibleAndShow() {
        return this.f48225qa;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51695vf() {
        mo51708y();
        mo51686i();
        mo51688t();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m51693vf(int i) {
        C7043mj c7043mj = this.f48221l;
        if (c7043mj != null && c7043mj.m27184vf(i)) {
            mo51708y();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof DynamicBaseWidget)) {
                    ((DynamicBaseWidget) childAt).m51693vf(i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean mo51688t() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.f48222lg;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (mo51685dt()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = f48209p;
            onClickListener = f48208e;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iM47255vf = C9836vf.m47255vf(this.f48221l);
            if (iM47255vf == 2 || iM47255vf == 3) {
                view2.setOnClickListener(f48208e);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        m51694vf(view2);
        m51684a(view2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m51694vf(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f48220ju.m27489y());
            jSONObject.put("height", this.f48220ju.m27460g());
            if (C8046dt.m36050vf()) {
                view.setTag(C8493vf.f37395c, this.f48221l.m27170po());
                view.setTag(C8493vf.f37408ot, this.f48220ju.m27459fo().getType());
                view.setTag(C8493vf.f37396cp, this.f48220ju.m27473t());
                view.setTag(C8493vf.f37409p, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.f48221l.m27170po());
            view.setTag(2097610715, this.f48220ju.m27459fo().getType());
            view.setTag(2097610714, this.f48220ju.m27473t());
            view.setTag(2097610713, jSONObject.toString());
            int iM47255vf = C9836vf.m47255vf(this.f48221l);
            if (iM47255vf == 1) {
                view.setTag(2097610707, new Pair(this.f48221l.m27171pw(), Long.valueOf(this.f48221l.m27186ww())));
                view.setTag(2097610708, Integer.valueOf(iM47255vf));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51684a(View view) {
        C7046w c7046wM27112i;
        C7047y c7047y = this.f48220ju;
        if (c7047y == null || (c7046wM27112i = c7047y.m27459fo().m27112i()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(c7046wM27112i.m27393tb()));
    }

    /* JADX INFO: renamed from: dt */
    public boolean mo51685dt() {
        C7043mj c7043mj = this.f48221l;
        return (c7043mj == null || c7043mj.m27178td() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
        layoutParams.topMargin = this.f48215fo;
        int i = this.f48216g;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public int getClickArea() {
        return this.f48221l.m27178td();
    }

    public String getImageObjectFit() {
        return this.f48221l.m27127b();
    }

    public InterfaceC9850vf getDynamicClickListener() {
        return this.f48217h.getDynamicClickListener();
    }

    public Drawable getBackgroundDrawable() {
        return m51689vf(false, "");
    }

    /* JADX INFO: renamed from: vf */
    public Drawable m51689vf(boolean z, String str) {
        String[] strArrSplit;
        int[] iArr;
        int iM27193yz;
        if (!TextUtils.isEmpty(this.f48221l.m27140fj())) {
            try {
                String strM27140fj = this.f48221l.m27140fj();
                String strSubstring = strM27140fj.substring(strM27140fj.indexOf("(") + 1, strM27140fj.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(SymbolExpUtil.SYMBOL_COMMA)).trim(), strSubstring.substring(strSubstring.indexOf(SymbolExpUtil.SYMBOL_COMMA) + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{C7043mj.m27123vf(strArrSplit[1]), C7043mj.m27123vf(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{C7043mj.m27123vf(strArrSplit[1].substring(0, 7)), C7043mj.m27123vf(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d > 225.0d && d < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableMo51691vf = mo51691vf(m51690vf(strArrSplit[0]), iArr);
                gradientDrawableMo51691vf.setShape(0);
                gradientDrawableMo51691vf.setCornerRadius(C11201y.m54956vf(this.f48231z, this.f48221l.m27156lg()));
                return gradientDrawableMo51691vf;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fM54956vf = C11201y.m54956vf(this.f48231z, this.f48221l.m27156lg());
        drawable.setCornerRadius(fM54956vf);
        if (fM54956vf < 1.0f) {
            float fM54956vf2 = C11201y.m54956vf(this.f48231z, this.f48221l.m27143gn());
            float fM54956vf3 = C11201y.m54956vf(this.f48231z, this.f48221l.m27164n());
            float fM54956vf4 = C11201y.m54956vf(this.f48231z, this.f48221l.m27173r());
            float fM54956vf5 = C11201y.m54956vf(this.f48231z, this.f48221l.m27174s());
            float[] fArr = new float[8];
            if (fM54956vf2 > 0.0f) {
                fArr[0] = fM54956vf2;
                fArr[1] = fM54956vf2;
            }
            if (fM54956vf3 > 0.0f) {
                fArr[2] = fM54956vf3;
                fArr[3] = fM54956vf3;
            }
            if (fM54956vf4 > 0.0f) {
                fArr[4] = fM54956vf4;
                fArr[5] = fM54956vf4;
            }
            if (fM54956vf5 > 0.0f) {
                fArr[6] = fM54956vf5;
                fArr[7] = fM54956vf5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            iM27193yz = Color.parseColor(str);
        } else {
            iM27193yz = this.f48221l.m27193yz();
        }
        drawable.setColor(iM27193yz);
        if (this.f48221l.m27131cz() > 0.0f) {
            drawable.setStroke((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27131cz()), this.f48221l.m27172qa());
            return drawable;
        }
        if (this.f48221l.m27150jq() <= 0) {
            return drawable;
        }
        drawable.setStroke(this.f48221l.m27150jq(), this.f48221l.m27172qa());
        drawable.setAlpha(50);
        if (!TextUtils.equals(this.f48220ju.m27459fo().getType(), "video-vd")) {
            return drawable;
        }
        setLayerType(1, null);
        return new C10626t((int) fM54956vf, this.f48221l.m27150jq());
    }

    /* JADX INFO: renamed from: vf */
    public C10623a mo51692vf(Bitmap bitmap) {
        return new C10627vf(bitmap, null);
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(m51683vf(m51679a(this.f48221l.m27140fj().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private Drawable[] m51683vf(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = C7043mj.m27123vf(strArrSplit[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable gradientDrawableMo51691vf = mo51691vf(m51690vf(strArrSplit[0]), iArr);
                gradientDrawableMo51691vf.setShape(0);
                gradientDrawableMo51691vf.setCornerRadius(C11201y.m54956vf(this.f48231z, this.f48221l.m27156lg()));
                drawableArr[(list.size() - 1) - i] = gradientDrawableMo51691vf;
            }
        }
        return drawableArr;
    }

    /* JADX INFO: renamed from: a */
    private List<String> m51679a(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    /* JADX INFO: renamed from: vf */
    public GradientDrawable mo51691vf(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return new GradientDrawable();
        }
        if (iArr.length == 1) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iArr[0]);
            return gradientDrawable;
        }
        return new GradientDrawable(orientation, iArr);
    }

    /* JADX INFO: renamed from: vf */
    public GradientDrawable.Orientation m51690vf(String str) {
        try {
            int i = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f48219jq.m53971vf(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C11059vf c11059vf = this.f48219jq;
        View view = this.f48222lg;
        if (view == null) {
            view = this;
        }
        c11059vf.m53973vf(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m51696w();
        m51681g();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.f48224ot != null) {
            DynamicRootView dynamicRootView = this.f48217h;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                if (z) {
                    this.f48224ot.m41115vf(0);
                    return;
                } else {
                    this.f48224ot.m41101a(0);
                    return;
                }
            }
            if (z) {
                this.f48224ot.m41115vf(this.f48217h.getRenderRequest().m52019yz());
            } else {
                this.f48224ot.m41101a(this.f48217h.getRenderRequest().m52019yz());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        mo40753a();
        super.onDetachedFromWindow();
        if (this.f48224ot != null) {
            DynamicRootView dynamicRootView = this.f48217h;
            if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                this.f48224ot.m41101a(this.f48217h.getRenderRequest().m52019yz());
            } else {
                this.f48224ot.m41101a(0);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m51696w() {
        if (m51687mj()) {
            return;
        }
        View view = this.f48222lg;
        if (view == null) {
            view = this;
        }
        C8765a c8765a = new C8765a(view, this.f48220ju.m27459fo().m27112i().m27404ud());
        this.f48213cz = c8765a;
        c8765a.m40754vf();
    }

    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        C8765a c8765a = this.f48213cz;
        if (c8765a != null) {
            c8765a.mo40753a();
        }
    }

    /* JADX INFO: renamed from: mj */
    public boolean m51687mj() {
        C7047y c7047y = this.f48220ju;
        return c7047y == null || c7047y.m27459fo() == null || this.f48220ju.m27459fo().m27112i() == null || this.f48220ju.m27459fo().m27112i().m27404ud() == null;
    }

    public int getDynamicWidth() {
        return this.f48223mj;
    }

    public int getDynamicHeight() {
        return this.f48230y;
    }

    public C7046w getDynamicLayoutBrickValue() {
        C7042i c7042iM27459fo;
        C7047y c7047y = this.f48220ju;
        if (c7047y == null || (c7042iM27459fo = c7047y.m27459fo()) == null) {
            return null;
        }
        return c7042iM27459fo.m27112i();
    }

    /* JADX INFO: renamed from: g */
    private void m51681g() {
        if (isShown()) {
            int iM47255vf = C9836vf.m47255vf(this.f48221l);
            if (iM47255vf == 2) {
                if (this.f48224ot == null) {
                    this.f48224ot = new C8825pw(getContext().getApplicationContext(), 1, this.f48212cp);
                }
                this.f48224ot.m41111vf(new C8825pw.vf() { // from class: com.byazt.wy.DynamicBaseWidget.3
                    @Override // com.byazt.p505ln.C8825pw.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29568vf(int i) {
                        if (i == 1 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.m51680fo();
                        }
                    }
                });
                C10653ju renderRequest = this.f48217h.getRenderRequest();
                if (renderRequest != null) {
                    this.f48224ot.m41108vf(renderRequest.m51994cz());
                    this.f48224ot.m41104i(renderRequest.m52008p());
                    this.f48224ot.m41107t(renderRequest.m52007ot());
                    this.f48224ot.m41100a(renderRequest.m52013tn());
                    this.f48224ot.m41116w(renderRequest.m51996e());
                    this.f48224ot.m41112vf(renderRequest.m51992c());
                    this.f48224ot.m41102a(renderRequest.m51993cp());
                }
            } else if (iM47255vf == 3) {
                if (this.f48224ot == null) {
                    this.f48224ot = new C8825pw(getContext().getApplicationContext(), 2, this.f48212cp);
                }
                this.f48224ot.m41111vf(new C8825pw.vf() { // from class: com.byazt.wy.DynamicBaseWidget.4
                    @Override // com.byazt.p505ln.C8825pw.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29568vf(int i) {
                        if (i == 2 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.m51680fo();
                        }
                    }
                });
                C10653ju renderRequest2 = this.f48217h.getRenderRequest();
                if (renderRequest2 != null) {
                    this.f48224ot.m41100a(renderRequest2.m52013tn());
                    this.f48224ot.m41116w(renderRequest2.m51996e());
                    this.f48224ot.m41112vf(renderRequest2.m51992c());
                    this.f48224ot.m41102a(renderRequest2.m51993cp());
                }
            }
            C8825pw c8825pw = this.f48224ot;
            if (c8825pw != null) {
                DynamicRootView dynamicRootView = this.f48217h;
                if (dynamicRootView != null) {
                    C10653ju renderRequest3 = dynamicRootView.getRenderRequest();
                    if (renderRequest3 != null) {
                        this.f48224ot.m41115vf(renderRequest3.m52019yz());
                        return;
                    }
                    return;
                }
                c8825pw.m41115vf(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public void m51680fo() {
        try {
            View view = this.f48222lg;
            if (view == null) {
                view = this;
            }
            view.setOnClickListener((View.OnClickListener) getDynamicClickListener());
            view.performClick();
            view.setOnClickListener(f48208e);
        } catch (Exception unused) {
        }
    }

    public void setCanUseSensor(boolean z) {
        this.f48212cp = z;
    }
}
