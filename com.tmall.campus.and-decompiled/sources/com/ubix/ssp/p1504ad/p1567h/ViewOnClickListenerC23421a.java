package com.ubix.ssp.p1504ad.p1567h;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.C23174f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23415e;
import com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.a */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23421a extends AbstractC23137b implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private int f73289A;

    /* JADX INFO: renamed from: B */
    private int f73290B;

    /* JADX INFO: renamed from: C */
    private ValueAnimator f73291C;

    /* JADX INFO: renamed from: l */
    protected HashMap<String, Integer> f73292l;

    /* JADX INFO: renamed from: m */
    private AtomicBoolean f73293m;

    /* JADX INFO: renamed from: n */
    private InterfaceC23415e f73294n;

    /* JADX INFO: renamed from: o */
    private AbstractViewOnClickListenerC23424b f73295o;

    /* JADX INFO: renamed from: p */
    private int f73296p;

    /* JADX INFO: renamed from: q */
    private int f73297q;

    /* JADX INFO: renamed from: r */
    private int f73298r;

    /* JADX INFO: renamed from: s */
    private int f73299s;

    /* JADX INFO: renamed from: t */
    private int f73300t;

    /* JADX INFO: renamed from: u */
    private float f73301u;

    /* JADX INFO: renamed from: v */
    private int f73302v;

    /* JADX INFO: renamed from: w */
    private int f73303w;

    /* JADX INFO: renamed from: x */
    private boolean f73304x;

    /* JADX INFO: renamed from: y */
    private Rect f73305y;

    /* JADX INFO: renamed from: z */
    private int f73306z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.a$a */
    public class a implements C23327r.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f73307a;

        public a(ImageView imageView) {
            this.f73307a = imageView;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (!ViewOnClickListenerC23421a.this.isShown() || C23334b.m80251a(ViewOnClickListenerC23421a.this)) {
                    return;
                }
                ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71635f.m80194f();
                ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__CLICK_AREA__", "3");
                ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__CLICK_TRIGGER__", "3");
                if (ViewOnClickListenerC23421a.this.f73294n != null) {
                    ViewOnClickListenerC23421a.this.f73294n.mo78846a(((AbstractC23137b) ViewOnClickListenerC23421a.this).f71631b, this.f73307a, ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            try {
                if (!ViewOnClickListenerC23421a.this.isShown() || C23334b.m80251a(ViewOnClickListenerC23421a.this)) {
                    return;
                }
                C23329t.m80222e("onSensorInfo=" + bundle.toString());
                if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                    ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71630a.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                }
                if (ViewOnClickListenerC23421a.this.f73294n != null) {
                    ViewOnClickListenerC23421a.this.f73294n.mo78863a(((AbstractC23137b) ViewOnClickListenerC23421a.this).f71631b, bundle);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.a$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (ViewOnClickListenerC23421a.this.f73290B != (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * ViewOnClickListenerC23421a.this.f73289A) / 100) {
                ViewOnClickListenerC23421a.this.f73290B = (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * ViewOnClickListenerC23421a.this.f73289A) / 100;
                View viewFindViewById = ViewOnClickListenerC23421a.this.findViewById(400001);
                if (viewFindViewById != null && (viewFindViewById instanceof TextView) && ViewOnClickListenerC23421a.this.f73306z == 4) {
                    ((TextView) viewFindViewById).setText("跳过 " + (ViewOnClickListenerC23421a.this.f73290B + 1));
                }
            }
            ViewOnClickListenerC23421a.this.f73290B = (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * ViewOnClickListenerC23421a.this.f73289A) / 100;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.a$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (ViewOnClickListenerC23421a.this.f73294n != null) {
                ViewOnClickListenerC23421a.this.f73294n.mo78852e(0);
            }
            try {
                if (ViewOnClickListenerC23421a.this.f73291C != null) {
                    ViewOnClickListenerC23421a.this.f73291C.removeAllListeners();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.a$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((C23158b.f71806y != 1 || !((AbstractC23137b) ViewOnClickListenerC23421a.this).f71633d) && ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71635f != null) {
                ViewOnClickListenerC23421a.this.setShakeSensor(null);
            }
            try {
                View viewFindViewById = ViewOnClickListenerC23421a.this.findViewById(400001);
                if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                    ((C23174f) viewFindViewById).m79185d();
                }
                if (ViewOnClickListenerC23421a.this.f73291C != null) {
                    ViewOnClickListenerC23421a.this.f73291C.resume();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.a$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((C23158b.f71806y != 1 || !((AbstractC23137b) ViewOnClickListenerC23421a.this).f71633d) && ((AbstractC23137b) ViewOnClickListenerC23421a.this).f71635f != null) {
                ViewOnClickListenerC23421a.this.setShakeSensor(null);
            }
            try {
                View viewFindViewById = ViewOnClickListenerC23421a.this.findViewById(400001);
                if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                    ((C23174f) viewFindViewById).m79185d();
                }
                if (ViewOnClickListenerC23421a.this.f73291C != null) {
                    ViewOnClickListenerC23421a.this.f73291C.resume();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC23421a(Context context) {
        super(context);
        this.f73292l = new HashMap<>();
        this.f73293m = new AtomicBoolean(false);
        this.f73298r = 4;
        this.f73300t = 0;
        this.f73301u = 0.05f;
        this.f73302v = 5;
        this.f73303w = 5;
        this.f73304x = false;
        this.f73305y = new Rect();
        this.f73306z = 0;
        this.f73289A = 5;
        this.f73290B = 5;
    }

    /* JADX INFO: renamed from: a */
    private boolean m80558a(float f, int i, int i2) {
        return Math.abs((f / ((((float) i) * 1.0f) / ((float) i2))) - 1.0f) <= this.f73301u;
    }

    /* JADX INFO: renamed from: c */
    private Rect m80560c(int i, int i2) {
        Rect rect = new Rect();
        if (i * i2 > 0) {
            int i3 = (int) (this.f73303w * i2 * 0.01f);
            int i4 = (int) (this.f73302v * i * 0.01f);
            rect.left = i4;
            rect.top = i3;
            rect.right = i - i4;
            rect.bottom = i2 - i3;
        }
        return rect;
    }

    /* JADX INFO: renamed from: o */
    private void m80574o() {
        if (this.f73293m.get() || !isShown()) {
            return;
        }
        this.f73293m.set(true);
        InterfaceC23415e interfaceC23415e = this.f73294n;
        if (interfaceC23415e != null) {
            interfaceC23415e.mo78845a(0, this);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m80575p() {
        if (this.f73291C != null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(99, 0);
        this.f73291C = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f73289A * 1000);
        this.f73291C.setInterpolator(new LinearInterpolator());
        this.f73291C.addUpdateListener(new b());
        this.f73291C.addListener(new c());
        this.f73291C.start();
    }

    /* JADX INFO: renamed from: q */
    private void m80578q() {
        TextView textView;
        String str;
        try {
            if (this.f73306z == 0 || this.f73295o.getRealTemplateId() != 6004) {
                if (this.f73295o.getRealTemplateId() != 6014) {
                    return;
                }
            }
            m80575p();
            View viewFindViewById = findViewById(400001);
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(0);
            int i = this.f73306z;
            if (i == 2) {
                ((C23174f) viewFindViewById).setDuration(this.f73289A * 1000);
                ((C23174f) viewFindViewById).m79186e();
                return;
            }
            if (i == 3) {
                textView = (TextView) viewFindViewById;
                str = "跳过";
            } else {
                if (i != 4) {
                    return;
                }
                textView = (TextView) viewFindViewById;
                str = "跳过 " + this.f73289A;
            }
            textView.setText(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bc, code lost:
    
        if (r13 > r14) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e5, code lost:
    
        if (r13 > r14) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
    
        r4 = (int) (r4 / r13);
        r11 = (int) (r11 / r13);
        r13 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[PHI: r10 r13 r14
  0x005b: PHI (r10v19 int) = (r10v7 int), (r10v22 int), (r10v26 int) binds: [B:42:0x00bf, B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r13v17 int) = (r13v6 int), (r13v19 int), (r13v26 int) binds: [B:42:0x00bf, B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r14v6 float) = (r14v3 float), (r14v8 float), (r14v10 float) binds: [B:42:0x00bf, B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061 A[PHI: r10 r12 r13
  0x0061: PHI (r10v23 int) = (r10v22 int), (r10v26 int) binds: [B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r12v21 float) = (r12v20 float), (r12v23 float) binds: [B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r13v20 int) = (r13v19 int), (r13v26 int) binds: [B:24:0x0085, B:14:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Integer> m80586a(Context context, int i, int i2, int i3) {
        int iWidth;
        int iHeight;
        float f;
        float f2;
        int i4;
        int i5;
        int iWidth2;
        HashMap<String, Integer> map;
        int iIntValue;
        int iIntValue2;
        int i6;
        float f3;
        float f4;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i7 = displayMetrics.heightPixels;
        int i8 = displayMetrics.widthPixels;
        int iM80166i = i7 - C23326q.m80166i(context);
        double d2 = displayMetrics.density;
        float f5 = i;
        float f6 = i2;
        float f7 = (1.0f * f5) / f6;
        if (i8 > i7) {
            if (i3 == 6004 || i3 == 6014) {
                if (this.f73300t == 1) {
                    if (!m80558a(f7, i8, iM80166i)) {
                        Rect rectM80560c = m80560c(i8, i7);
                        iWidth2 = rectM80560c.width();
                        iHeight = rectM80560c.height();
                        f4 = f5 / iWidth2;
                        f2 = f6 / iHeight;
                        if (f4 > f2) {
                            i4 = (int) (f5 / f4);
                            f3 = f6 / f4;
                        } else {
                            i4 = (int) (f5 / f2);
                            f3 = f6 / f2;
                        }
                    }
                    i4 = i8;
                    iWidth2 = i4;
                    iHeight = iM80166i;
                    i5 = iHeight;
                }
                iHeight = i7;
                i5 = iHeight;
                i4 = i8;
                iWidth2 = i4;
            } else {
                iHeight = ((i7 / 10) * 9) - C23326q.m80166i(context);
                iWidth2 = (i3 == 6003 || i3 == 6013) ? (int) (((double) ((iHeight * i) / i2)) / 1.8d) : (iHeight * i) / i2;
                f2 = f5 / iWidth2;
                f4 = f6 / iHeight;
                if (f2 > f4) {
                }
            }
            i5 = (int) f3;
        } else {
            if (i3 == 6004 || i3 == 6014) {
                if (this.f73300t == 1) {
                    if (!m80558a(f7, i8, iM80166i)) {
                        Rect rectM80560c2 = m80560c(i8, i7);
                        iWidth = rectM80560c2.width();
                        iHeight = rectM80560c2.height();
                        f = f5 / iWidth;
                        f2 = f6 / iHeight;
                    }
                    i4 = i8;
                    iWidth2 = i4;
                    iHeight = iM80166i;
                    i5 = iHeight;
                }
                iHeight = i7;
                i5 = iHeight;
                i4 = i8;
                iWidth2 = i4;
            } else {
                iHeight = ((i7 / 10) * 9) - C23326q.m80166i(context);
                iWidth = (i3 == 6003 || i3 == 6013) ? (int) (((double) ((iHeight * i) / i2)) / 1.8d) : (iHeight * i) / i2;
                int i9 = (i8 / 10) * 9;
                if (iWidth > i9) {
                    iWidth = i9;
                }
                f = f5 / iWidth;
                f2 = f6 / iHeight;
            }
            i5 = (int) f3;
        }
        int i10 = (int) (((double) i4) - d2);
        int iMin = (int) (((double) i5) - d2);
        this.f73292l.put("screenWidth", Integer.valueOf(i8));
        this.f73292l.put("screenHeight", Integer.valueOf(i7));
        this.f73292l.put("frameWidth", Integer.valueOf(iWidth2));
        this.f73292l.put("frameHeight", Integer.valueOf(iHeight));
        this.f73292l.put("instlWidth", Integer.valueOf(i10));
        this.f73292l.put("instlHeight", Integer.valueOf(iMin));
        this.f73292l.put("bitmapWidth", Integer.valueOf(i));
        this.f73292l.put("bitmapHeight", Integer.valueOf(i2));
        this.f73292l.put("drawingWidth", Integer.valueOf(i10));
        if (i8 > i7) {
            this.f73292l.put("drawingHeight", Integer.valueOf(iHeight));
        } else {
            if (i3 == 6001 || i3 == 6002) {
                map = this.f73292l;
            } else {
                map = this.f73292l;
                if (iMin <= i10) {
                    iMin = (int) (((double) ((int) (((double) Math.min(iHeight, iWidth2)) * 1.8d))) - (((double) (i10 - iMin)) * 1.3d));
                }
            }
            map.put("drawingHeight", Integer.valueOf(iMin));
        }
        if (i3 == 6004 || i3 == 6014) {
            this.f73292l.put("adLeft", 0);
            this.f73292l.put("adTop", 0);
            this.f73292l.put("adRight", Integer.valueOf(iWidth2));
            this.f73292l.put("adBottom", Integer.valueOf(iHeight));
            iIntValue = 0;
            iIntValue2 = iHeight;
            i6 = 0;
        } else {
            i6 = (i8 - i10) / 2;
            this.f73292l.put("adLeft", Integer.valueOf(i6));
            HashMap<String, Integer> map2 = this.f73292l;
            iIntValue = (iM80166i - map2.get("drawingHeight").intValue()) / 2;
            map2.put("adTop", Integer.valueOf(iIntValue));
            iWidth2 = (i8 + i10) / 2;
            this.f73292l.put("adRight", Integer.valueOf(iWidth2));
            HashMap<String, Integer> map3 = this.f73292l;
            iIntValue2 = (iM80166i + map3.get("drawingHeight").intValue()) / 2;
            map3.put("adBottom", Integer.valueOf(iIntValue2));
        }
        this.f71630a.put("__WIDTH__", (iWidth2 - i6) + "");
        this.f71630a.put("__HEIGHT__", (iIntValue2 - iIntValue) + "");
        this.f71630a.put("__IMP_AREA__", i6 + "_" + iIntValue + "_" + iWidth2 + "_" + iIntValue2);
        HashMap<String, String> map4 = this.f71630a;
        StringBuilder sb = new StringBuilder();
        sb.append(i6);
        sb.append("");
        map4.put("adLeft", sb.toString());
        this.f71630a.put("adRight", iWidth2 + "");
        this.f71630a.put("adTop", iIntValue + "");
        this.f71630a.put("adBottom", iIntValue2 + "");
        return this.f73292l;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo78796a(int i, int i2, double d2, int i3, int[] iArr, int i4, String str, String str2, int i5, double d3) {
        C23170b c23170b;
        boolean z;
        boolean z2;
        this.f73299s = i;
        if (i != 128 && i != 132) {
            if (i == 2) {
                mo78799a(i, str, str2, true);
                if (this.f73295o.getRealTemplateId() == 6003 || this.f73295o.getRealTemplateId() == 6013) {
                    m78810a(false, i2, 1, false, false, d2, iArr, i4, i5, d3);
                    return;
                } else {
                    m78810a(false, i2, 0, false, false, d2, iArr, i4, i5, d3);
                    return;
                }
            }
            if (i == 3) {
                mo78799a(i, str, str2, false);
                if (this.f73295o.getRealTemplateId() == 6003 || this.f73295o.getRealTemplateId() == 6013) {
                    m78810a(false, i2, 1, true, false, d2, iArr, i4, i5, d3);
                    return;
                } else {
                    m78810a(false, i2, 0, false, false, d2, iArr, i4, i5, d3);
                    return;
                }
            }
            if (i == 4) {
                mo78799a(i, str, str2, true);
                if (this.f73295o.getRealTemplateId() == 6003 || this.f73295o.getRealTemplateId() == 6013) {
                }
            } else if (i != 5) {
                mo78799a(i, TextUtils.isEmpty(str) ? "点击此处" : str, str2, false);
                c23170b = (C23170b) findViewById(910301);
                if (c23170b == null) {
                    return;
                }
            } else {
                mo78799a(i, str, str2, false);
                if (this.f73295o.getRealTemplateId() == 6003 || this.f73295o.getRealTemplateId() == 6013) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                    z2 = false;
                }
            }
            m78811a(z, z2, d2, i3);
            return;
        }
        if (this.f73295o.getRealTemplateId() == 6003 || this.f73295o.getRealTemplateId() == 6001 || this.f73295o.getRealTemplateId() == 6002 || this.f73295o.getRealTemplateId() == 6004) {
            mo78799a(i, str, str2, true);
            m78795a(i, d2, i3);
            return;
        } else {
            mo78799a(i, TextUtils.isEmpty(str) ? "点击此处" : str, str2, false);
            c23170b = (C23170b) findViewById(910301);
            if (c23170b == null) {
                return;
            }
        }
        c23170b.setNeedWave(true);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78799a(int i, String str, String str2, boolean z) {
        View viewFindViewById;
        super.mo78799a(i, str, str2, z);
        if (this.f73295o.mo80613a(i) && (viewFindViewById = findViewById(910301)) != null) {
            if (z) {
                viewFindViewById.setBackgroundColor(0);
            } else {
                viewFindViewById.setBackground(C23312c.m79973a(getContext(), Color.parseColor("#ccc9c9c9"), 72, -1));
                mo78804a(viewFindViewById);
            }
        }
        if (findViewById(400001) != null) {
            findViewById(400001).bringToFront();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        this.f73298r = (int) (this.f73298r * C23326q.m80161a().m80168a(context));
        this.f73300t = bundle.getInt("RENDER_MODE", 0);
        this.f73301u = bundle.getFloat("SCALE_IGNORE_PERCENT", 0.05f);
        int i = bundle.getInt("SCALE_HORIZONTAL_MARGIN", 5);
        this.f73302v = i;
        if (i >= 50) {
            this.f73302v = 5;
        }
        int i2 = bundle.getInt("SCALE_VERTICAL_MARGIN", 5);
        this.f73303w = i2;
        if (i2 >= 50) {
            this.f73303w = 5;
        }
        int i3 = bundle.getInt("AD_WIDTH");
        this.f73296p = i3;
        int i4 = bundle.getInt("AD_HEIGHT");
        this.f73297q = i4;
        HashMap<String, Integer> mapM80586a = m80586a(context, i3, i4, bundle.getInt("TEMPLATE_ID"));
        this.f73292l = mapM80586a;
        bundle.putSerializable("SIZE_MAP", mapM80586a);
        bundle.putSerializable("CLICK_MAP", this.f71630a);
        this.f73306z = bundle.getInt("SKIP_VIEW_STYLE", 0);
        this.f73289A = bundle.getInt("SKIP_COUNT_TIME", 5);
        this.f73295o = AbstractViewOnClickListenerC23424b.m80614a(context, bundle);
        if (bundle.getInt("TEMPLATE_ID") != this.f73295o.getRealTemplateId()) {
            HashMap<String, Integer> mapM80586a2 = m80586a(context, bundle.getInt("AD_WIDTH"), bundle.getInt("AD_HEIGHT"), this.f73295o.getRealTemplateId());
            this.f73292l = mapM80586a2;
            this.f73295o.m80620a(mapM80586a2);
        }
        setOnClickListener(this);
        addView(this.f73295o);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78804a(View view) {
        super.mo78804a(view);
        view.setOnClickListener(this);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78808a(String str, String str2) {
        try {
            C23327r c23327r = this.f71635f;
            if (c23327r != null) {
                c23327r.m80194f();
            }
            View viewFindViewById = mo78825n().findViewById(910104);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                mo78825n().removeView(viewFindViewById);
            }
            View viewFindViewById2 = mo78825n().findViewById(910301);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
                mo78825n().removeView(viewFindViewById2);
            }
            mo78796a(1, 0, 0.0d, 0, new int[0], 0, str, str2, 0, 0.0d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78809a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        super.mo78809a(str, str2, str3, str4, str5, str6, j);
        this.f73295o.m80619a(str, str2, str3, str4, str5, str6, j);
    }

    /* JADX INFO: renamed from: a */
    public boolean m80587a(int i, float f, float f2) {
        getGlobalVisibleRect(new Rect());
        if (i == 128 || i == 132) {
            C23172d c23172d = (C23172d) findViewById(910401);
            if (c23172d != null) {
                c23172d.getGlobalVisibleRect(this.f73305y);
                Rect rect = this.f73305y;
                return c23172d.m79160a(f - rect.left, (f2 - rect.top) + r0.top);
            }
        } else if ((i & 4) == 4) {
            try {
                return new Rect(this.f73292l.get("adLeft").intValue(), this.f73292l.get("adTop").intValue(), this.f73292l.get("adRight").intValue(), this.f73292l.get("adBottom").intValue()).contains((int) f, (int) f2);
            } catch (Exception unused) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        return this.f73295o.m80621a(bundle);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f73304x = m80587a(this.f73299s, motionEvent.getX(), motionEvent.getY());
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!m78812a(this.f73299s, motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        m78803a(motionEvent);
        HashMap<String, String> map = this.f71630a;
        map.put("__TRI_VAL__", Base64.encodeToString(((Math.round(this.f71640k * 100.0f) / 100.0f) + "").getBytes(), 10));
        this.f71630a.put("__INSIDE_AREA__", this.f73304x + "");
        this.f71630a.put("__CLICK_AREA__", "4");
        this.f71630a.put("__CLICK_TRIGGER__", "4");
        InterfaceC23415e interfaceC23415e = this.f73294n;
        if (interfaceC23415e == null) {
            return true;
        }
        interfaceC23415e.mo78846a(this.f71631b, this, this.f71630a);
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: f */
    public void mo78818f() {
        super.mo78818f();
        AbstractViewOnClickListenerC23424b abstractViewOnClickListenerC23424b = this.f73295o;
        if (abstractViewOnClickListenerC23424b != null) {
            abstractViewOnClickListenerC23424b.m80617a();
        }
        ValueAnimator valueAnimator = this.f73291C;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f73291C.cancel();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return this.f73294n;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: j */
    public boolean mo78822j() {
        return (this.f73299s & 4) == 4;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: m */
    public void mo78824m() {
        View viewFindViewById = findViewById(400001);
        if (viewFindViewById != null) {
            viewFindViewById.bringToFront();
        }
        View viewFindViewById2 = findViewById(400002);
        if (viewFindViewById2 != null) {
            viewFindViewById2.bringToFront();
        }
        View viewFindViewById3 = findViewById(400003);
        if (viewFindViewById3 != null) {
            viewFindViewById3.bringToFront();
        }
        View viewFindViewById4 = findViewById(920301);
        if (viewFindViewById4 != null) {
            viewFindViewById4.bringToFront();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: n */
    public ViewGroup mo78825n() {
        return this.f73295o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m80574o();
        m80578q();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        HashMap<String, String> map;
        String str;
        this.f71630a.put("__CLICK_TRIGGER__", "");
        if (view.getId() == 910301 || view.getId() == 910401) {
            if (view.getId() == 910401) {
                map = this.f71630a;
                str = this.f73304x + "";
            } else {
                map = this.f71630a;
                str = "true";
            }
            map.put("__INSIDE_AREA__", str);
            this.f71630a.put("__CLICK_AREA__", "2");
            this.f71630a.put("__CLICK_TRIGGER__", "2");
        }
        InterfaceC23415e interfaceC23415e = this.f73294n;
        if (interfaceC23415e != null) {
            interfaceC23415e.mo78846a(this.f71631b, view, this.f71630a);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f73292l = m80586a(getContext(), this.f73296p, this.f73297q, this.f73295o.getRealTemplateId());
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            post(new d());
            return;
        }
        C23327r c23327r = this.f71635f;
        if (c23327r != null) {
            c23327r.m80194f();
        }
        try {
            View viewFindViewById = findViewById(400001);
            if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                ((C23174f) viewFindViewById).m79184c();
            }
            ValueAnimator valueAnimator = this.f73291C;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            m80574o();
            post(new e());
            return;
        }
        C23327r c23327r = this.f71635f;
        if (c23327r != null) {
            c23327r.m80194f();
        }
        try {
            View viewFindViewById = findViewById(400001);
            if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                ((C23174f) viewFindViewById).m79184c();
            }
            ValueAnimator valueAnimator = this.f73291C;
            if (valueAnimator != null) {
                valueAnimator.pause();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73294n = (InterfaceC23415e) interfaceC23412b;
        this.f73295o.setInnerListener(interfaceC23412b);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShakeSensor(ImageView imageView) {
        super.setShakeSensor(imageView);
        if (this.f71635f == null || !isShown()) {
            return;
        }
        this.f71635f.m80193a(new a(imageView));
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShowCloseBtnDelay(int i) {
    }
}
