package com.ubix.ssp.p1504ad.p1572k;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.C23361g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23411a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23418h;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.k.a */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23448a extends AbstractC23137b implements View.OnClickListener, InterfaceC23420j {

    /* JADX INFO: renamed from: A */
    private long f73598A;

    /* JADX INFO: renamed from: B */
    private long f73599B;

    /* JADX INFO: renamed from: C */
    private int f73600C;

    /* JADX INFO: renamed from: D */
    private AtomicBoolean f73601D;

    /* JADX INFO: renamed from: E */
    int f73602E;

    /* JADX INFO: renamed from: F */
    boolean f73603F;

    /* JADX INFO: renamed from: G */
    private boolean f73604G;

    /* JADX INFO: renamed from: H */
    private InterfaceC23420j f73605H;

    /* JADX INFO: renamed from: I */
    private int f73606I;

    /* JADX INFO: renamed from: J */
    private int f73607J;

    /* JADX INFO: renamed from: K */
    private int f73608K;

    /* JADX INFO: renamed from: L */
    private int f73609L;

    /* JADX INFO: renamed from: M */
    private String f73610M;

    /* JADX INFO: renamed from: N */
    boolean f73611N;

    /* JADX INFO: renamed from: O */
    boolean f73612O;

    /* JADX INFO: renamed from: P */
    private boolean f73613P;

    /* JADX INFO: renamed from: Q */
    boolean f73614Q;

    /* JADX INFO: renamed from: R */
    private int f73615R;

    /* JADX INFO: renamed from: S */
    private float f73616S;

    /* JADX INFO: renamed from: T */
    private int f73617T;

    /* JADX INFO: renamed from: U */
    private int f73618U;

    /* JADX INFO: renamed from: V */
    private int f73619V;

    /* JADX INFO: renamed from: W */
    private float f73620W;

    /* JADX INFO: renamed from: a0 */
    private boolean f73621a0;

    /* JADX INFO: renamed from: b0 */
    HandlerThread f73622b0;

    /* JADX INFO: renamed from: c0 */
    private Handler f73623c0;

    /* JADX INFO: renamed from: d0 */
    Bitmap f73624d0;

    /* JADX INFO: renamed from: e0 */
    Matrix f73625e0;

    /* JADX INFO: renamed from: f0 */
    float f73626f0;

    /* JADX INFO: renamed from: g0 */
    float f73627g0;

    /* JADX INFO: renamed from: h0 */
    long f73628h0;

    /* JADX INFO: renamed from: i0 */
    private final int f73629i0;

    /* JADX INFO: renamed from: j0 */
    boolean f73630j0;

    /* JADX INFO: renamed from: k0 */
    int f73631k0;

    /* JADX INFO: renamed from: l */
    private C23361g f73632l;

    /* JADX INFO: renamed from: l0 */
    float f73633l0;

    /* JADX INFO: renamed from: m */
    private ImageView f73634m;

    /* JADX INFO: renamed from: m0 */
    int f73635m0;

    /* JADX INFO: renamed from: n */
    private TextView f73636n;

    /* JADX INFO: renamed from: n0 */
    int f73637n0;

    /* JADX INFO: renamed from: o */
    private TextView f73638o;

    /* JADX INFO: renamed from: o0 */
    int f73639o0;

    /* JADX INFO: renamed from: p */
    private ImageView f73640p;

    /* JADX INFO: renamed from: p0 */
    private boolean f73641p0;

    /* JADX INFO: renamed from: q */
    private TextView f73642q;

    /* JADX INFO: renamed from: q0 */
    private ValueAnimator f73643q0;

    /* JADX INFO: renamed from: r */
    private ImageView f73644r;

    /* JADX INFO: renamed from: s */
    private boolean f73645s;

    /* JADX INFO: renamed from: t */
    private boolean f73646t;

    /* JADX INFO: renamed from: u */
    private boolean f73647u;

    /* JADX INFO: renamed from: v */
    private boolean f73648v;

    /* JADX INFO: renamed from: w */
    private boolean f73649w;

    /* JADX INFO: renamed from: x */
    private boolean f73650x;

    /* JADX INFO: renamed from: y */
    private boolean f73651y;

    /* JADX INFO: renamed from: z */
    private boolean f73652z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewOnClickListenerC23448a.this.f73605H != null) {
                ViewOnClickListenerC23448a.this.f73605H.mo78862a(1, 1L, 1L);
            }
            if (ViewOnClickListenerC23448a.this.f73605H != null) {
                ViewOnClickListenerC23448a.this.f73605H.mo78865c(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f73654a;

        public b(long j) {
            this.f73654a = j;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean zMo80553c = (ViewOnClickListenerC23448a.this.f73605H == null || !(ViewOnClickListenerC23448a.this.f73605H instanceof InterfaceC23418h)) ? false : ((InterfaceC23418h) ViewOnClickListenerC23448a.this.f73605H).mo80553c();
            long j = this.f73654a;
            int i = Integer.parseInt(valueAnimator.getAnimatedValue() + "");
            long j2 = (long) ((((float) i) / 1000.0f) * ((float) j));
            if (i > 999) {
                ViewOnClickListenerC23448a.this.f73613P = true;
                ViewOnClickListenerC23448a.this.m80911t();
            }
            ViewOnClickListenerC23448a.this.m80884a(zMo80553c, i, j2, j);
            if (ViewOnClickListenerC23448a.this.f73605H != null) {
                ViewOnClickListenerC23448a.this.f73605H.mo78862a(i, j2, j);
            }
            if (!ViewOnClickListenerC23448a.this.f73613P || ViewOnClickListenerC23448a.this.f73605H == null) {
                return;
            }
            ViewOnClickListenerC23448a.this.f73605H.mo78865c(0);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (ViewOnClickListenerC23448a.this.f73644r != null) {
                ViewOnClickListenerC23448a.this.f73644r.setAlpha(Float.parseFloat(valueAnimator.getAnimatedValue() + "") / 100.0f);
            }
            ViewOnClickListenerC23448a.this.f73602E = (int) (((double) ((int) Float.parseFloat(valueAnimator.getAnimatedValue() + ""))) * 0.9d);
            if (ViewOnClickListenerC23448a.this.f73638o != null) {
                ViewOnClickListenerC23448a.this.f73638o.requestLayout();
            }
            if (ViewOnClickListenerC23448a.this.f73636n != null) {
                ViewOnClickListenerC23448a.this.f73636n.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$d */
    public class d implements InterfaceC23411a {
        public d() {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78845a(int i, View view) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            String str;
            HashMap map2;
            if (view == null || view.getId() != 500104) {
                str = "";
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__CLICK_AREA__", "");
                map2 = ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a;
            } else {
                str = "2";
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__CLICK_AREA__", "2");
                map2 = ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a;
            }
            map2.put("__CLICK_TRIGGER__", str);
            if (ViewOnClickListenerC23448a.this.f73605H != null) {
                ViewOnClickListenerC23448a.this.f73605H.mo78846a(i, view, ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: b */
        public void mo78850b(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: e */
        public void mo78852e(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: f */
        public void mo78853f(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: i */
        public void mo78854i(int i) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$e */
    public class e implements C23327r.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f73658a;

        public e(ImageView imageView) {
            this.f73658a = imageView;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (!ViewOnClickListenerC23448a.this.isShown() || C23334b.m80251a(ViewOnClickListenerC23448a.this)) {
                    return;
                }
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71635f.m80194f();
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__CLICK_AREA__", "3");
                ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__CLICK_TRIGGER__", "3");
                if (ViewOnClickListenerC23448a.this.f73605H != null) {
                    ViewOnClickListenerC23448a.this.f73605H.mo78846a(((AbstractC23137b) ViewOnClickListenerC23448a.this).f71631b, this.f73658a, ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            try {
                if (!ViewOnClickListenerC23448a.this.isShown() || C23334b.m80251a(ViewOnClickListenerC23448a.this)) {
                    return;
                }
                C23329t.m80222e("onSensorInfo=" + bundle.toString());
                if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                    ((AbstractC23137b) ViewOnClickListenerC23448a.this).f71630a.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                }
                if (ViewOnClickListenerC23448a.this.f73605H != null) {
                    ViewOnClickListenerC23448a.this.f73605H.mo78863a(((AbstractC23137b) ViewOnClickListenerC23448a.this).f71631b, bundle);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.k.a$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ViewOnClickListenerC23448a.this.f73621a0) {
                    return;
                }
                ViewOnClickListenerC23448a viewOnClickListenerC23448a = ViewOnClickListenerC23448a.this;
                if (viewOnClickListenerC23448a.f73631k0 == -99) {
                    viewOnClickListenerC23448a.f73631k0 = 3;
                }
                if (viewOnClickListenerC23448a.f73631k0 <= 0) {
                    viewOnClickListenerC23448a.f73631k0 = -99;
                    viewOnClickListenerC23448a.f73623c0.postDelayed(this, 1500L);
                    ViewOnClickListenerC23448a viewOnClickListenerC23448a2 = ViewOnClickListenerC23448a.this;
                    int i = viewOnClickListenerC23448a2.f73639o0 - 1;
                    viewOnClickListenerC23448a2.f73639o0 = i;
                    if (i < 1) {
                        viewOnClickListenerC23448a2.f73621a0 = true;
                        return;
                    }
                    return;
                }
                if (viewOnClickListenerC23448a.findViewById(500100) != null) {
                    ViewOnClickListenerC23448a viewOnClickListenerC23448a3 = ViewOnClickListenerC23448a.this;
                    if (viewOnClickListenerC23448a3.f73635m0 * viewOnClickListenerC23448a3.f73637n0 <= 0) {
                        viewOnClickListenerC23448a3.f73635m0 = (viewOnClickListenerC23448a3.findViewById(500100).getRight() / 5) * 4;
                        ViewOnClickListenerC23448a viewOnClickListenerC23448a4 = ViewOnClickListenerC23448a.this;
                        viewOnClickListenerC23448a4.f73637n0 = viewOnClickListenerC23448a4.findViewById(500100).getBottom() - ((ViewOnClickListenerC23448a.this.findViewById(500100).getBottom() - ViewOnClickListenerC23448a.this.findViewById(500100).getTop()) / 2);
                    }
                }
                ViewOnClickListenerC23448a.this.postInvalidate();
                ViewOnClickListenerC23448a.this.f73623c0.postDelayed(this, 16L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC23448a(Context context) {
        super(context);
        this.f73645s = true;
        this.f73646t = true;
        this.f73647u = true;
        this.f73648v = true;
        this.f73649w = true;
        this.f73650x = false;
        this.f73651y = true;
        this.f73652z = true;
        this.f73598A = -1L;
        this.f73599B = -1L;
        this.f73600C = -1;
        this.f73601D = new AtomicBoolean(true);
        this.f73602E = 0;
        this.f73603F = false;
        this.f73604G = false;
        this.f73606I = -1;
        this.f73611N = false;
        this.f73612O = false;
        this.f73613P = false;
        this.f73614Q = true;
        this.f73615R = 0;
        this.f73616S = 0.05f;
        this.f73617T = 5;
        this.f73618U = 5;
        this.f73619V = 0;
        this.f73620W = 0.5625f;
        this.f73621a0 = false;
        this.f73622b0 = new HandlerThread("ConfirmViewDraw");
        this.f73625e0 = new Matrix();
        this.f73626f0 = 1.5f;
        this.f73627g0 = 50.0f;
        this.f73629i0 = 16;
        this.f73630j0 = false;
        this.f73631k0 = 3;
        this.f73633l0 = 0.2f;
        this.f73639o0 = 3;
        this.f73641p0 = false;
    }

    public ViewOnClickListenerC23448a(Context context, Bundle bundle) {
        super(context);
        this.f73645s = true;
        this.f73646t = true;
        this.f73647u = true;
        this.f73648v = true;
        this.f73649w = true;
        this.f73650x = false;
        this.f73651y = true;
        this.f73652z = true;
        this.f73598A = -1L;
        this.f73599B = -1L;
        this.f73600C = -1;
        this.f73601D = new AtomicBoolean(true);
        this.f73602E = 0;
        this.f73603F = false;
        this.f73604G = false;
        this.f73606I = -1;
        this.f73611N = false;
        this.f73612O = false;
        this.f73613P = false;
        this.f73614Q = true;
        this.f73615R = 0;
        this.f73616S = 0.05f;
        this.f73617T = 5;
        this.f73618U = 5;
        this.f73619V = 0;
        this.f73620W = 0.5625f;
        this.f73621a0 = false;
        this.f73622b0 = new HandlerThread("ConfirmViewDraw");
        this.f73625e0 = new Matrix();
        this.f73626f0 = 1.5f;
        this.f73627g0 = 50.0f;
        this.f73629i0 = 16;
        this.f73630j0 = false;
        this.f73631k0 = 3;
        this.f73633l0 = 0.2f;
        this.f73639o0 = 3;
        this.f73641p0 = false;
        mo78802a(context, bundle);
    }

    /* JADX INFO: renamed from: a */
    private void m80883a(boolean z) {
        try {
            ImageView imageView = this.f73644r;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(2.0f));
                valueAnimatorOfFloat.setDuration(400L);
                valueAnimatorOfFloat.addUpdateListener(new c());
                valueAnimatorOfFloat.start();
                return;
            }
            ImageView imageView2 = this.f73644r;
            if (imageView2 != null) {
                imageView2.setAlpha(1.0f);
            }
            this.f73602E = 90;
            TextView textView = this.f73638o;
            if (textView != null) {
                textView.requestLayout();
            }
            TextView textView2 = this.f73636n;
            if (textView2 != null) {
                textView2.requestLayout();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc A[PHI: r8
  0x00bc: PHI (r8v12 android.widget.TextView) = (r8v11 android.widget.TextView), (r8v14 android.widget.TextView) binds: [B:37:0x00b6, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m80884a(boolean z, int i, long j, long j2) {
        long j3;
        InterfaceC23420j interfaceC23420j;
        int i2;
        InterfaceC23420j interfaceC23420j2;
        TextView textView;
        String str;
        if (this.f73646t) {
            long j4 = this.f73598A;
            if (j4 != -1) {
                this.f73599B = Math.min(j2, Math.max((((long) this.f73608K) * j2) / 100, j4));
                this.f73598A = Math.min(this.f73598A, j2);
                if (this.f73609L == 0) {
                    j3 = this.f73599B;
                }
                if (i != 0) {
                    if (j >= this.f73598A) {
                        this.f73636n.setVisibility(0);
                        int i3 = this.f73609L;
                        if (i3 == 0) {
                            this.f73636n.setText("恭喜获得奖励");
                            m80911t();
                            if (!this.f73611N) {
                            }
                            this.f73611N = true;
                        } else if (i3 == 1 || i3 == 3) {
                            if (!z) {
                                textView = this.f73636n;
                                str = TextUtils.isEmpty(this.f73610M) ? "点击广告获取奖励" : this.f73610M;
                                textView.setText(str);
                                if (!this.f73611N && (interfaceC23420j2 = this.f73605H) != null) {
                                    if (interfaceC23420j2 instanceof InterfaceC23418h) {
                                        ((InterfaceC23418h) interfaceC23420j2).mo80551a();
                                    }
                                    m80924u();
                                }
                                this.f73611N = true;
                            }
                            this.f73636n.setText("恭喜获得奖励");
                            m80911t();
                            if (!this.f73611N) {
                                if (interfaceC23420j2 instanceof InterfaceC23418h) {
                                }
                                m80924u();
                            }
                            this.f73611N = true;
                        } else {
                            if (i3 == 2 || i3 == 4) {
                                if (!z) {
                                    textView = this.f73636n;
                                    if (TextUtils.isEmpty(this.f73610M)) {
                                        str = "点击广告并跳转获取奖励";
                                    }
                                    textView.setText(str);
                                }
                                this.f73636n.setText("恭喜获得奖励");
                                m80911t();
                            }
                            if (!this.f73611N) {
                            }
                            this.f73611N = true;
                        }
                    } else if (!this.f73636n.getText().equals("恭喜获得奖励")) {
                        this.f73636n.setText(((((int) (this.f73598A - j)) / 1000) + 1) + "秒后" + this.f73610M);
                        this.f73636n.setVisibility(0);
                    }
                }
                if (i == 0 && j >= this.f73599B) {
                    if (!this.f73612O && (interfaceC23420j = this.f73605H) != null) {
                        if (interfaceC23420j instanceof InterfaceC23418h) {
                            ((InterfaceC23418h) interfaceC23420j).mo80552b();
                        }
                        i2 = this.f73609L;
                        if (i2 != 2 && i2 != 1) {
                            m80911t();
                        }
                    }
                    this.f73612O = true;
                }
                return;
            }
            j3 = (int) ((j2 * ((long) this.f73608K)) / 100);
            this.f73599B = j3;
            this.f73598A = j3;
            if (i != 0) {
            }
            if (i == 0) {
                return;
            }
            if (!this.f73612O) {
                if (interfaceC23420j instanceof InterfaceC23418h) {
                }
                i2 = this.f73609L;
                if (i2 != 2) {
                    m80911t();
                }
            }
            this.f73612O = true;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80886b(boolean z) {
        if (this.f73604G) {
            return;
        }
        this.f73604G = true;
        m80883a(z);
        this.f73644r.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: c */
    private Rect m80889c(int i, int i2) {
        Rect rect = new Rect();
        if (i * i2 > 0) {
            int i3 = (int) (this.f73618U * i2 * 0.01f);
            int i4 = (int) (this.f73617T * i * 0.01f);
            rect.left = i4;
            rect.top = i3;
            rect.right = i - i4;
            rect.bottom = i2 - i3;
        }
        return rect;
    }

    /* JADX INFO: renamed from: c */
    private boolean m80891c(String str) {
        try {
            int i = this.f73615R;
            if (i == 1) {
                Bitmap bitmapM79994b = C23312c.m79994b(str);
                if (bitmapM79994b != null) {
                    if (bitmapM79994b.getHeight() != 0) {
                        this.f73620W = (bitmapM79994b.getWidth() * 1.0f) / bitmapM79994b.getHeight();
                    }
                    setBackground(new BitmapDrawable(bitmapM79994b));
                }
            } else if (i == 2) {
                ((C23200e) findViewById(900102)).setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m80893d(int i, int i2) {
        return Math.abs((this.f73620W / ((((float) i) * 1.0f) / ((float) i2))) - 1.0f) <= this.f73616S;
    }

    /* JADX INFO: renamed from: o */
    private void m80905o() {
        if (this.f73649w) {
            Bundle bundle = new Bundle();
            bundle.putInt("AD_WIDTH", (int) (C23326q.m80161a().m80174h(getContext()) / C23326q.m80161a().m80168a(getContext())));
            bundle.putInt("AD_HEIGHT", 100);
            bundle.putInt("TEMPLATE_ID", 99001);
            AbstractC23137b abstractC23137bM78792a = AbstractC23137b.m78792a(getContext(), bundle, 4, false);
            abstractC23137bM78792a.setId(500100);
            addView(abstractC23137bM78792a);
            abstractC23137bM78792a.setInnerListener(new d());
        }
        TextView textView = new TextView(getContext());
        this.f73636n = textView;
        textView.setMaxLines(1);
        this.f73636n.setMaxWidth(C23326q.m80161a().m80174h(getContext()) - (C23326q.m80160a(40.0f) * 2));
        this.f73636n.setEllipsize(TextUtils.TruncateAt.END);
        this.f73636n.setId(500005);
        this.f73636n.setTextColor(-1);
        this.f73636n.setGravity(17);
        this.f73636n.setVisibility(4);
        this.f73636n.setPadding(C23326q.m80160a(7.0f), 0, C23326q.m80160a(7.0f), 0);
        if (this.f73652z) {
            Drawable drawableM79245a = C23180l.m79245a("ubix/ic_reward_gift.webp");
            drawableM79245a.setBounds(-C23326q.m80160a(2.0f), 0, C23326q.m80160a(16.0f) - C23326q.m80160a(2.0f), C23326q.m80160a(16.0f));
            this.f73636n.setCompoundDrawables(drawableM79245a, null, null, null);
        }
        addView(this.f73636n, new RelativeLayout.LayoutParams(-2, C23326q.m80160a(28.0f)));
        if (this.f73651y) {
            this.f73636n.setOnClickListener(this);
        }
        if (this.f73645s) {
            ImageView imageView = new ImageView(getContext());
            this.f73634m = imageView;
            imageView.setId(500002);
            addView(this.f73634m);
            this.f73634m.setOnClickListener(this);
            this.f73634m.setVisibility(8);
        }
        if (this.f73650x) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            layoutParams.setMargins(C23326q.m80160a(16.0f), 0, C23326q.m80160a(16.0f), C23326q.m80163b(2.0f));
            addView(C23173e.m79162a(getContext()), layoutParams);
        }
        if (this.f73647u) {
            ImageView imageView2 = new ImageView(getContext());
            this.f73640p = imageView2;
            imageView2.setId(500003);
            this.f73640p.setImageDrawable(C23180l.m79245a("ubix/ic_logo.png"));
            addView(this.f73640p);
        }
        if (this.f73648v) {
            TextView textView2 = new TextView(getContext());
            this.f73642q = textView2;
            textView2.setId(500006);
            this.f73642q.setTextColor(-1);
            this.f73642q.setTextSize(6.0f);
            addView(this.f73642q);
        }
        ImageView imageView3 = new ImageView(getContext());
        this.f73644r = imageView3;
        imageView3.setId(500004);
        this.f73644r.setImageDrawable(C23180l.m79245a("ubix/ic_close_shade.webp"));
        this.f73644r.setAlpha(0.0f);
        this.f73644r.setVisibility(4);
        addView(this.f73644r);
        if (this.f73641p0) {
            View viewM78816d = m78816d();
            addView(viewM78816d);
            viewM78816d.setOnClickListener(this);
        }
    }

    private void setTimer(long j) {
        boolean zMo80553c = false;
        if (j == 0) {
            this.f73613P = true;
            InterfaceC23420j interfaceC23420j = this.f73605H;
            if (interfaceC23420j != null && (interfaceC23420j instanceof InterfaceC23418h)) {
                zMo80553c = ((InterfaceC23418h) interfaceC23420j).mo80553c();
            }
            m80884a(zMo80553c, 1, 1L, 1L);
            postDelayed(new a(), 200L);
            return;
        }
        if (this.f73643q0 != null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
        this.f73643q0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(j);
        this.f73643q0.setInterpolator(new LinearInterpolator());
        this.f73643q0.addUpdateListener(new b(j));
        this.f73643q0.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m80911t() {
        try {
            this.f73621a0 = true;
            this.f73631k0 = 0;
            HandlerThread handlerThread = this.f73622b0;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78860a(int i) {
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: a */
    public void mo78861a(int i, int i2) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78861a(i, i2);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78796a(int i, int i2, double d2, int i3, int[] iArr, int i4, String str, String str2, int i5, double d3) {
        View viewFindViewById;
        String str3 = str;
        this.f73607J = i;
        try {
            if (getContext() instanceof Activity) {
                this.f73606I = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        int i6 = this.f73606I;
        boolean z = i6 == 1 || i6 == 3;
        if (i == 2) {
            mo78799a(i, str3, str2, true);
            m78810a(false, i2, 0, z, false, d2, iArr, i4, i5, d3);
            return;
        }
        if (i == 3) {
            if (TextUtils.isEmpty(str)) {
                str3 = "摇动或点击图标";
            }
            mo78799a(i, str3, str2, true);
            m78810a(false, i2, 0, z, false, d2, iArr, i4, i5, d3);
            viewFindViewById = findViewById(910100);
            if (viewFindViewById == null) {
                return;
            }
        } else if (i == 32) {
            m78801a(i, false, d2, i3);
            mo78799a(i, str3, str2, true);
            return;
        } else {
            if (i != 33) {
                return;
            }
            m78801a(i, false, d2, i3);
            if (TextUtils.isEmpty(str)) {
                str3 = "滑动或点击图标";
            }
            mo78799a(i, str3, str2, true);
            viewFindViewById = findViewById(910601);
            if (viewFindViewById == null) {
                return;
            }
        }
        viewFindViewById.setOnClickListener(this);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: a */
    public void mo78862a(int i, long j, long j2) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        m80884a((interfaceC23420j == null || !(interfaceC23420j instanceof InterfaceC23418h)) ? false : ((InterfaceC23418h) interfaceC23420j).mo80553c(), i, j, j2);
        InterfaceC23420j interfaceC23420j2 = this.f73605H;
        if (interfaceC23420j2 != null) {
            interfaceC23420j2.mo78862a(i, j, j2);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78863a(int i, Bundle bundle) {
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78845a(int i, View view) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78845a(i, view);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78846a(int i, View view, HashMap<String, String> map) {
        map.put("__CLICK_TRIGGER__", "");
        this.f71630a.putAll(map);
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78846a(i, this, this.f71630a);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        this.f73650x = bundle.getBoolean("IS_DOWNLOAD", false);
        this.f73641p0 = bundle.getBoolean("SUPPORT_FEED_BACK");
        int i = bundle.getInt("COUNTDOWN_STATUS", 0);
        this.f73652z = i == 1 || i == 3;
        int i2 = 2;
        this.f73651y = i == 2 || i == 3;
        this.f73609L = bundle.getInt("REWARD_TYPE", 0);
        this.f73608K = bundle.getInt("REWARD_PLAY_PERCENT", 90);
        this.f73598A = bundle.getLong("REWARD_DURATION", -1L);
        this.f73610M = bundle.getString("REWARD_DESCRIPTION", "");
        int i3 = bundle.getInt("VIDEO_RENDER_TYPE", 0);
        if (i3 != 0) {
            i2 = i3;
        } else if (!C23158b.f71782a.isUseTextureView()) {
            i2 = 1;
        }
        this.f73632l = new C23361g(context, i2);
        if (bundle.getInt("AD_TYPE") == 1) {
            this.f73632l.m80389a(false);
        }
        this.f73632l.setId(500001);
        C23200e c23200e = new C23200e(getContext());
        c23200e.setId(900102);
        c23200e.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(this.f73632l, new RelativeLayout.LayoutParams(-1, -1));
        addView(c23200e);
        m80905o();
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
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78809a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        boolean z;
        String strM80097a;
        String str7;
        String str8;
        super.mo78809a(str, str2, str3, str4, str5, str6, j);
        TextView textView = (TextView) findViewById(920101);
        if (textView == null) {
            return;
        }
        String str9 = "";
        if (j > 0) {
            strM80097a = C23319j.m80097a(j);
            z = true;
        } else {
            z = false;
            strM80097a = "";
        }
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        if (TextUtils.isEmpty(str5)) {
            str7 = "";
        } else {
            str7 = "丨备案号:" + str5;
        }
        objArr[3] = str7;
        if (TextUtils.isEmpty(str6)) {
            str8 = "";
        } else {
            str8 = "丨适用年龄:" + str6;
        }
        objArr[4] = str8;
        if (z) {
            str9 = "丨应用大小:" + strM80097a;
        }
        objArr[5] = str9;
        textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79167a(this.f73605H));
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        TextView textView;
        setMute(!bundle.getBoolean("AUTO_MUTE"));
        this.f73614Q = bundle.getBoolean("IS_VIDEO");
        this.f73615R = bundle.getInt("RENDER_MODE", 0);
        this.f73616S = bundle.getFloat("SCALE_IGNORE_PERCENT", 0.05f);
        int i = bundle.getInt("SCALE_HORIZONTAL_MARGIN", 5);
        this.f73617T = i;
        if (i >= 50) {
            this.f73617T = 5;
        }
        int i2 = bundle.getInt("SCALE_VERTICAL_MARGIN", 5);
        this.f73618U = i2;
        if (i2 >= 50) {
            this.f73618U = 5;
        }
        if (this.f73614Q) {
            m80919b(bundle.getString("VIDEO_URL"), bundle.getStringArray("IMAGE_URL")[0]);
        } else {
            if (this.f73598A <= -1) {
                this.f73598A = 5000L;
                this.f73599B = 5000L;
            }
            if (this.f73598A > 10000) {
                this.f73598A = 10000L;
                this.f73599B = 10000L;
            }
            this.f73632l.setVisibility(4);
            m80891c(bundle.getStringArray("IMAGE_URL")[0]);
            m80918b(bundle.getStringArray("IMAGE_URL")[0]);
            this.f73636n.setBackground(C23312c.m79972a(getContext(), 1073741824, 72));
            setTimer(this.f73598A);
            findViewById(900102).setOnClickListener(this);
        }
        if (this.f73649w) {
            ((AbstractC23137b) findViewById(500100)).mo78813a(bundle);
        }
        setIsDownloadAd(this.f73650x);
        String string = bundle.getString("AD_SOURCE");
        if (!TextUtils.isEmpty(string) && (textView = (TextView) findViewById(500006)) != null) {
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView.setText(string);
        }
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: b */
    public void mo78850b(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78850b(i);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: b */
    public void mo78864b(int i, int i2) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78864b(i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80918b(String str) {
        if (str == null || findViewById(900102) == null) {
            return;
        }
        try {
            AbstractC23206e.m79414b().mo79399a(str, (ImageView) findViewById(900102), 10, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80919b(String str, String str2) {
        String str3 = C23319j.m80108f(getContext()).getPath() + "/" + str.hashCode();
        File fileMo79420a = AbstractC23206e.m79415c().mo79420a(str);
        if (fileMo79420a != null && fileMo79420a.exists()) {
            str = str3;
        }
        this.f73632l.m80359a(str, (String) null);
        this.f73632l.setVideoViewListener(this);
        this.f73632l.setVideoImageDisplayType(4);
        if (str2 == null || findViewById(900102) == null) {
            return;
        }
        try {
            AbstractC23206e.m79414b().mo79399a(str2, (ImageView) findViewById(900102), 10, null);
        } catch (Exception unused) {
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: c */
    public void mo78865c(int i) {
        this.f73613P = true;
        mo78862a(100, this.f73632l.getDuration(), this.f73632l.getDuration());
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78865c(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f2;
        super.dispatchDraw(canvas);
        try {
            if (this.f73624d0 == null) {
                return;
            }
            Matrix matrix = this.f73625e0;
            float f3 = this.f73626f0 + this.f73633l0;
            matrix.setScale(f3, f3);
            if (this.f73630j0) {
                this.f73633l0 += 0.02f;
                float f4 = this.f73627g0;
                if (f4 >= 50.0f) {
                    this.f73627g0 = 50.0f;
                    this.f73630j0 = false;
                    this.f73631k0--;
                } else {
                    f2 = f4 >= 40.0f ? f4 + 2.0f : f4 >= 30.0f ? f4 + 2.5f : f4 + 3.0f;
                    this.f73627g0 = f2;
                }
            } else {
                this.f73633l0 -= 0.02f;
                float f5 = this.f73627g0;
                if (f5 <= 0.0f) {
                    this.f73627g0 = 0.0f;
                    this.f73630j0 = true;
                } else {
                    f2 = f5 <= 10.0f ? f5 - 2.0f : f5 <= 20.0f ? f5 - 2.5f : f5 - 3.0f;
                    this.f73627g0 = f2;
                }
            }
            Matrix matrix2 = this.f73625e0;
            float f6 = this.f73635m0;
            float f7 = this.f73627g0;
            matrix2.postTranslate(f6 + f7, this.f73637n0 + f7);
            if (this.f73631k0 > 0) {
                canvas.drawBitmap(this.f73624d0, this.f73625e0, null);
            } else {
                canvas.drawColor(0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!m78812a(this.f73607J, motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        m78803a(motionEvent);
        try {
            float fRound = Math.round(this.f71640k * 100.0f) / 100.0f;
            this.f71630a.put("__TRI_VAL__", Base64.encodeToString((fRound + "").getBytes(), 10));
        } catch (Exception unused) {
        }
        this.f71630a.put("__INSIDE_AREA__", "true");
        this.f71630a.put("__CLICK_AREA__", AgooConstants.ACK_BODY_NULL);
        this.f71630a.put("__CLICK_TRIGGER__", AgooConstants.ACK_BODY_NULL);
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j == null) {
            return true;
        }
        interfaceC23420j.mo78846a(this.f71631b, this, this.f71630a);
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: e */
    public void mo78852e(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78852e(i);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: f */
    public void mo78818f() {
        super.mo78818f();
        try {
            try {
                ValueAnimator valueAnimator = this.f73643q0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.f73643q0.cancel();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            m80911t();
            this.f73632l.m80390p();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: f */
    public void mo78853f(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78853f(i);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: g */
    public void mo78866g(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78866g(i);
        }
    }

    public int getAppInfoTop() {
        View viewFindViewById = findViewById(920101);
        if (viewFindViewById != null && viewFindViewById.getVisibility() != 8) {
            return viewFindViewById.getTop();
        }
        View viewFindViewById2 = findViewById(500100);
        return (viewFindViewById2 == null || viewFindViewById2.getVisibility() == 8) ? getBottom() - C23326q.m80160a(80.0f) : viewFindViewById2.getTop();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return this.f73605H;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: h */
    public void mo78867h(int i) {
        if (this.f73603F) {
            return;
        }
        this.f73603F = true;
        if (findViewById(900102) != null) {
            findViewById(900102).setVisibility(8);
        }
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78867h(i);
        }
        this.f73636n.setBackground(C23312c.m79972a(getContext(), 1073741824, 72));
        if (this.f73645s) {
            this.f73634m.setVisibility(0);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: i */
    public void mo78854i(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78854i(i);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: j */
    public void mo78868j(int i) {
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78868j(i);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: j */
    public boolean mo78822j() {
        return (this.f73607J & 32) == 32;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: n */
    public ViewGroup mo78825n() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        HashMap<String, String> map;
        String str;
        InterfaceC23420j interfaceC23420j;
        switch (view.getId()) {
            case 500002:
                if (this.f73632l != null) {
                    setMute(!r5.f73168t);
                }
                break;
            case 500004:
                InterfaceC23420j interfaceC23420j2 = this.f73605H;
                if (interfaceC23420j2 != null) {
                    interfaceC23420j2.mo78852e(0);
                }
                break;
            case 500005:
                if (this.f73605H != null) {
                    map = this.f71630a;
                    str = AgooConstants.ACK_FLAG_NULL;
                    map.put("__CLICK_TRIGGER__", str);
                    this.f71630a.put("__CLICK_AREA__", str);
                    interfaceC23420j = this.f73605H;
                    interfaceC23420j.mo78846a(this.f71631b, view, this.f71630a);
                }
                break;
            case 910100:
            case 910601:
                if (this.f73605H != null) {
                    map = this.f71630a;
                    str = "2";
                    map.put("__CLICK_TRIGGER__", str);
                    this.f71630a.put("__CLICK_AREA__", str);
                    interfaceC23420j = this.f73605H;
                    interfaceC23420j.mo78846a(this.f71631b, view, this.f71630a);
                }
                break;
            case 920301:
                InterfaceC23420j interfaceC23420j3 = this.f73605H;
                if (interfaceC23420j3 != null) {
                    interfaceC23420j3.mo78860a(this.f71631b);
                }
                break;
            default:
                this.f71630a.put("__CLICK_TRIGGER__", "");
                interfaceC23420j = this.f73605H;
                if (interfaceC23420j == null) {
                }
                interfaceC23420j.mo78846a(this.f71631b, view, this.f71630a);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC23420j interfaceC23420j = this.f73605H;
        if (interfaceC23420j != null) {
            interfaceC23420j.mo78852e(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        int iM80160a;
        int iM80160a2;
        int iM80160a3;
        int iM80160a4;
        int i8;
        int measuredHeight;
        int iM80160a5;
        int iM80160a6;
        int measuredWidth;
        int iM80160a7;
        int i9 = i;
        int i10 = i2;
        int i11 = this.f73606I;
        boolean z3 = true;
        boolean z4 = i11 == 1 || i11 == 3;
        this.f71630a.put("__WIDTH__", getWidth() + "");
        this.f71630a.put("__HEIGHT__", getHeight() + "");
        this.f71630a.put("__IMP_AREA__", getLeft() + "_" + getTop() + "_" + getRight() + "_" + getBottom());
        HashMap<String, String> map = this.f71630a;
        StringBuilder sb = new StringBuilder();
        sb.append(getLeft());
        sb.append("");
        map.put("adLeft", sb.toString());
        this.f71630a.put("adRight", getRight() + "");
        this.f71630a.put("adTop", getTop() + "");
        this.f71630a.put("adBottom", getBottom() + "");
        int i12 = 0;
        int top2 = 0;
        while (i12 < getChildCount()) {
            View childAt = getChildAt(i12);
            int id = childAt.getId();
            switch (id) {
                case 500001:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    childAt.layout(i9, i7, i3, i4);
                    top2 = i6;
                    break;
                case 500002:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    if (!this.f73641p0) {
                        iM80160a = C23326q.m80160a(10.0f);
                        iM80160a2 = C23326q.m80160a(38.0f);
                        iM80160a3 = C23326q.m80160a(38.0f);
                        iM80160a4 = C23326q.m80160a(66.0f);
                        childAt.layout(iM80160a, iM80160a2, iM80160a3, iM80160a4);
                        top2 = i6;
                    } else {
                        childAt.layout(C23326q.m80160a(10.0f) + C23326q.m80163b(26.0f), C23326q.m80160a(38.0f), C23326q.m80160a(38.0f) + C23326q.m80163b(26.0f), C23326q.m80160a(66.0f));
                        top2 = i6;
                    }
                    break;
                case 500003:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    iM80160a = C23326q.m80160a(16.0f);
                    iM80160a2 = getAppInfoTop() - C23326q.m80160a(12.0f);
                    iM80160a3 = C23326q.m80160a(46.0f);
                    iM80160a4 = getAppInfoTop();
                    childAt.layout(iM80160a, iM80160a2, iM80160a3, iM80160a4);
                    top2 = i6;
                    break;
                case 500004:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    iM80160a = i3 - C23326q.m80160a(30.0f);
                    iM80160a2 = C23326q.m80160a(42.0f);
                    iM80160a3 = i3 - C23326q.m80160a(10.0f);
                    iM80160a4 = C23326q.m80160a(62.0f);
                    childAt.layout(iM80160a, iM80160a2, iM80160a3, iM80160a4);
                    top2 = i6;
                    break;
                case 500005:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    int iM80160a8 = i3 - (C23326q.m80160a(40.0f) * 2);
                    if (childAt.getMeasuredWidth() < iM80160a8) {
                        iM80160a8 = childAt.getMeasuredWidth();
                    }
                    childAt.layout(((i3 - C23326q.m80160a(10.0f)) - iM80160a8) - this.f73602E, C23326q.m80160a(38.0f), (i3 - C23326q.m80160a(10.0f)) - this.f73602E, C23326q.m80160a(66.0f));
                    top2 = i6;
                    break;
                case 500006:
                    z2 = z3;
                    i5 = i12;
                    i6 = top2;
                    i7 = i10;
                    View viewFindViewById = findViewById(500003);
                    childAt.layout(viewFindViewById.getRight(), viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + childAt.getMeasuredWidth(), viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    top2 = i6;
                    break;
                default:
                    switch (id) {
                        case 500100:
                            z2 = z3;
                            i5 = i12;
                            i6 = top2;
                            i7 = i10;
                            childAt.layout(0, i4 - C23326q.m80160a(100.0f), i3, i4);
                            top2 = i6;
                            break;
                        case 900102:
                            i5 = i12;
                            i6 = top2;
                            try {
                                z2 = true;
                                if (this.f73615R == 1) {
                                    int i13 = i3 - i9;
                                    i7 = i2;
                                    int i14 = i4 - i7;
                                    try {
                                        if (!m80893d(i13, i14)) {
                                            ((C23200e) childAt).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                            Rect rectM80889c = m80889c(i13, i14);
                                            if (rectM80889c.width() > 0 && rectM80889c.height() > 0 && childAt.findViewById(900102) != null) {
                                                childAt.findViewById(900102).layout(rectM80889c.left, rectM80889c.top, rectM80889c.right, rectM80889c.bottom);
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        e.printStackTrace();
                                    }
                                } else {
                                    i7 = i2;
                                    childAt.layout(i9, i7, i3, i4);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i7 = i2;
                                z2 = true;
                            }
                            top2 = i6;
                            break;
                        case 910100:
                            i5 = i12;
                            int i15 = top2;
                            View viewFindViewById2 = findViewById(910301);
                            top2 = viewFindViewById2 != null ? viewFindViewById2.getTop() : i15;
                            i9 = i;
                            int i16 = i3 - i9;
                            int measuredHeight2 = (i16 - childAt.getMeasuredHeight()) / 2;
                            int measuredHeight3 = top2 - childAt.getMeasuredHeight();
                            int iM80160a9 = C23326q.m80160a(5.0f);
                            if (z4) {
                                i8 = measuredHeight3 + iM80160a9;
                                measuredHeight = (i16 + childAt.getMeasuredHeight()) / 2;
                                iM80160a5 = C23326q.m80160a(5.0f) + top2;
                            } else {
                                i8 = measuredHeight3 - iM80160a9;
                                measuredHeight = (i16 + childAt.getMeasuredHeight()) / 2;
                                iM80160a5 = top2 - C23326q.m80160a(5.0f);
                            }
                            childAt.layout(measuredHeight2, i8, measuredHeight, iM80160a5);
                            i7 = i2;
                            z2 = true;
                            break;
                        case 910301:
                            try {
                                double dM80168a = C23326q.m80161a().m80168a(getContext());
                                double d2 = i3 - i9;
                                double d3 = 0.8d * d2;
                                int iMin = Math.min((int) (d3 * 0.212d), (int) (((double) C23326q.m80161a().m80169c(getContext())) * (z4 ? 0.13d : 0.15d)));
                                int i17 = (int) ((dM80168a * 25.0d) / 2.0d);
                                View viewFindViewById3 = findViewById(500100);
                                int top3 = viewFindViewById3 != null ? viewFindViewById3.getTop() : 0;
                                i5 = i12;
                                i6 = top2;
                                double d4 = i17;
                                try {
                                    childAt.layout((int) ((0.1d * d2) - d4), ((top3 - iMin) - C23326q.m80160a(z4 ? 30.0f : 65.0f)) - i17, (int) ((d2 * 0.9d) + d4), (top3 - C23326q.m80160a(z4 ? 30.0f : 65.0f)) + i17);
                                    int i18 = i17 * 2;
                                    ((C23170b) childAt).m79148a((int) (((double) i18) + d3), iMin + i18);
                                } catch (Exception e4) {
                                    e = e4;
                                    e.printStackTrace();
                                }
                            } catch (Exception e5) {
                                e = e5;
                                i5 = i12;
                                i6 = top2;
                            }
                            i9 = i;
                            i7 = i2;
                            z2 = true;
                            top2 = i6;
                            break;
                        case 910601:
                            View viewFindViewById4 = findViewById(910301);
                            if (viewFindViewById4 != null) {
                                top2 = viewFindViewById4.getTop();
                            }
                            int i19 = i3 - i9;
                            int measuredWidth2 = (i19 - childAt.getMeasuredWidth()) / 2;
                            int measuredHeight4 = top2 - childAt.getMeasuredHeight();
                            if (z4) {
                                iM80160a6 = measuredHeight4 + C23326q.m80160a(15.0f);
                                measuredWidth = (i19 + childAt.getMeasuredWidth()) / 2;
                                iM80160a7 = C23326q.m80160a(15.0f) + top2;
                            } else {
                                iM80160a6 = measuredHeight4 - C23326q.m80160a(5.0f);
                                measuredWidth = (i19 + childAt.getMeasuredWidth()) / 2;
                                iM80160a7 = top2 - C23326q.m80160a(5.0f);
                            }
                            childAt.layout(measuredWidth2, iM80160a6, measuredWidth, iM80160a7);
                            z2 = z3;
                            i5 = i12;
                            i7 = i10;
                            break;
                        case 920101:
                            childAt.layout(C23326q.m80160a(16.0f), (findViewById(500100).getTop() - childAt.getMeasuredHeight()) - C23326q.m80160a(3.0f), i3 - C23326q.m80160a(16.0f), findViewById(500100).getTop() - C23326q.m80160a(3.0f));
                            childAt.getLayoutParams().width = (i3 - i9) - C23326q.m80160a(32.0f);
                            z2 = z3;
                            i5 = i12;
                            i6 = top2;
                            i7 = i10;
                            top2 = i6;
                            break;
                        case 920301:
                            childAt.layout(C23326q.m80160a(10.0f), C23326q.m80160a(38.0f), C23326q.m80160a(10.0f) + C23326q.m80163b(24.0f), C23326q.m80160a(38.0f) + C23326q.m80163b(13.0f));
                            z2 = z3;
                            i5 = i12;
                            i6 = top2;
                            i7 = i10;
                            top2 = i6;
                            break;
                        default:
                            z2 = z3;
                            i5 = i12;
                            i6 = top2;
                            i7 = i10;
                            top2 = i6;
                            break;
                    }
                    break;
            }
            i12 = i5 + 1;
            i10 = i7;
            z3 = z2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        try {
            this.f73606I = ((WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getRotation();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        try {
            InterfaceC23420j interfaceC23420j = this.f73605H;
            if (interfaceC23420j != null && (interfaceC23420j instanceof InterfaceC23418h)) {
                boolean zMo80553c = ((InterfaceC23418h) interfaceC23420j).mo80553c();
                if (this.f73613P && zMo80553c) {
                    long j = this.f73599B;
                    m80884a(true, 100, j, j);
                }
            }
            if (z) {
                ValueAnimator valueAnimator = this.f73643q0;
                if (valueAnimator != null) {
                    valueAnimator.resume();
                }
            } else {
                ValueAnimator valueAnimator2 = this.f73643q0;
                if (valueAnimator2 != null) {
                    valueAnimator2.pause();
                }
            }
            if (z) {
                if (C23158b.f71806y == 1 && this.f71633d) {
                    return;
                }
                setShakeSensor(null);
                return;
            }
            C23327r c23327r = this.f71635f;
            if (c23327r != null) {
                c23327r.m80194f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onWindowVisibilityChanged(int i) {
        InterfaceC23420j interfaceC23420j;
        super.onWindowVisibilityChanged(i);
        try {
            InterfaceC23420j interfaceC23420j2 = this.f73605H;
            if (interfaceC23420j2 != null && (interfaceC23420j2 instanceof InterfaceC23418h)) {
                boolean zMo80553c = ((InterfaceC23418h) interfaceC23420j2).mo80553c();
                if (this.f73613P && zMo80553c) {
                    long j = this.f73599B;
                    m80884a(true, 100, j, j);
                }
            }
            if (!this.f73614Q && this.f73601D.get() && isShown()) {
                this.f73601D.set(false);
                InterfaceC23420j interfaceC23420j3 = this.f73605H;
                if (interfaceC23420j3 != null) {
                    interfaceC23420j3.mo78845a(0, this);
                }
            }
            if (i != 0) {
                C23327r c23327r = this.f71635f;
                if (c23327r != null) {
                    c23327r.m80194f();
                }
            } else if (C23158b.f71806y != 1 || !this.f71633d) {
                setShakeSensor(null);
            }
            if (this.f73614Q || (interfaceC23420j = this.f73605H) == null) {
                return;
            }
            interfaceC23420j.mo78864b(0, i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m80920p() {
        return this.f73632l.f73168t;
    }

    /* JADX INFO: renamed from: q */
    public void m80921q() {
        this.f73632l.m80363i();
    }

    /* JADX INFO: renamed from: r */
    public void m80922r() {
        this.f73632l.m80364j();
    }

    /* JADX INFO: renamed from: s */
    public void m80923s() {
        try {
            C23361g c23361g = this.f73632l;
            if (c23361g != null) {
                c23361g.m80363i();
                this.f73632l.m80390p();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73605H = interfaceC23412b instanceof InterfaceC23418h ? (InterfaceC23418h) interfaceC23412b : (InterfaceC23420j) interfaceC23412b;
    }

    public void setIsDownloadAd(boolean z) {
        this.f73650x = z;
    }

    public void setMute(boolean z) {
        this.f73632l.setMute(z);
        if (findViewById(500002) != null) {
            ((ImageView) findViewById(500002)).setImageDrawable(C23180l.m79245a(z ? "ubix/ic_volume_off.webp" : "ubix/ic_volume_on.webp"));
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShakeSensor(ImageView imageView) {
        super.setShakeSensor(imageView);
        if (this.f71635f == null || !isShown()) {
            return;
        }
        this.f71635f.m80193a(new e(imageView));
    }

    public void setShowAdLogo(boolean z) {
        this.f73647u = z;
        if (findViewById(500003) != null) {
            findViewById(500003).setVisibility(z ? 0 : 8);
        }
    }

    public void setShowBanner(boolean z) {
        this.f73649w = z;
        if (findViewById(500100) != null) {
            findViewById(500100).setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShowCloseBtnDelay(int i) {
        super.setShowCloseBtnDelay(i);
        m80886b(false);
    }

    public void setShowCountDown(boolean z) {
        this.f73646t = z;
        if (findViewById(500005) != null) {
            findViewById(500005).setVisibility(z ? 0 : 8);
        }
    }

    public void setShowVolumeSwitch(boolean z) {
        this.f73645s = z;
        if (findViewById(500002) != null) {
            findViewById(500002).setVisibility(z ? 0 : 8);
        }
    }

    public void setVideoDisplayType(int i) {
        C23361g c23361g = this.f73632l;
        if (c23361g != null) {
            c23361g.setVideoImageDisplayType(i);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m80924u() {
        if (this.f73622b0.isAlive()) {
            return;
        }
        this.f73624d0 = C23180l.m79243a(getContext(), "ubix/ic_slide_hand.webp");
        this.f73628h0 = System.currentTimeMillis();
        f fVar = new f();
        this.f73622b0.start();
        Handler handler = new Handler(this.f73622b0.getLooper());
        this.f73623c0 = handler;
        handler.postDelayed(fVar, 16L);
        setWillNotDraw(false);
        if (findViewById(500100) != null) {
            this.f73635m0 = (findViewById(500100).getRight() / 5) * 4;
            this.f73637n0 = findViewById(500100).getBottom() - ((findViewById(500100).getBottom() - findViewById(500100).getTop()) / 2);
        }
    }
}
