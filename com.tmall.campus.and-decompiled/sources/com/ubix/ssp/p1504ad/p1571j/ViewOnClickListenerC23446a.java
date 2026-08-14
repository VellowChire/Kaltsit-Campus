package com.ubix.ssp.p1504ad.p1571j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23171c;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23174f;
import com.ubix.ssp.p1504ad.p1509e.C23176h;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.C23181m;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23419i;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j;
import com.ubix.ssp.p1504ad.p1572k.ViewOnClickListenerC23448a;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.j.a */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23446a extends AbstractC23137b implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private ValueAnimator f73551A;

    /* JADX INFO: renamed from: B */
    private boolean f73552B;

    /* JADX INFO: renamed from: C */
    private double f73553C;

    /* JADX INFO: renamed from: D */
    private int f73554D;

    /* JADX INFO: renamed from: E */
    private boolean f73555E;

    /* JADX INFO: renamed from: F */
    private int f73556F;

    /* JADX INFO: renamed from: G */
    private float f73557G;

    /* JADX INFO: renamed from: H */
    private int f73558H;

    /* JADX INFO: renamed from: I */
    private int f73559I;

    /* JADX INFO: renamed from: J */
    private float f73560J;

    /* JADX INFO: renamed from: K */
    private boolean f73561K;

    /* JADX INFO: renamed from: L */
    private boolean f73562L;

    /* JADX INFO: renamed from: M */
    Rect f73563M;

    /* JADX INFO: renamed from: l */
    private C23200e f73564l;

    /* JADX INFO: renamed from: m */
    ViewOnClickListenerC23448a f73565m;

    /* JADX INFO: renamed from: n */
    private boolean f73566n;

    /* JADX INFO: renamed from: o */
    private int f73567o;

    /* JADX INFO: renamed from: p */
    private i f73568p;

    /* JADX INFO: renamed from: q */
    private float f73569q;

    /* JADX INFO: renamed from: r */
    private int f73570r;

    /* JADX INFO: renamed from: s */
    private int f73571s;

    /* JADX INFO: renamed from: t */
    private int f73572t;

    /* JADX INFO: renamed from: u */
    private AtomicBoolean f73573u;

    /* JADX INFO: renamed from: v */
    private ValueAnimator f73574v;

    /* JADX INFO: renamed from: w */
    private int f73575w;

    /* JADX INFO: renamed from: x */
    private int f73576x;

    /* JADX INFO: renamed from: y */
    private int f73577y;

    /* JADX INFO: renamed from: z */
    private InterfaceC23419i f73578z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$a */
    public class a implements InterfaceC23420j {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78860a(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78861a(int i, int i2) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: a */
        public void mo78862a(int i, long j, long j2) {
            if (ViewOnClickListenerC23446a.this.f73578z != null) {
                ViewOnClickListenerC23446a.this.f73578z.m80554a(i, j, j2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78863a(int i, Bundle bundle) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78845a(int i, View view) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.putAll(map);
            if (ViewOnClickListenerC23446a.this.f73578z != null) {
                ViewOnClickListenerC23446a.this.f73578z.mo78846a(i, view, ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: b */
        public void mo78850b(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: b */
        public void mo78864b(int i, int i2) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: c */
        public void mo78865c(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: e */
        public void mo78852e(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: f */
        public void mo78853f(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: g */
        public void mo78866g(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: h */
        public void mo78867h(int i) {
            ViewOnClickListenerC23446a.this.f73565m.setVisibility(0);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: i */
        public void mo78854i(int i) {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
        /* JADX INFO: renamed from: j */
        public void mo78868j(int i) {
            if (ViewOnClickListenerC23446a.this.f73577y == 2) {
                ViewOnClickListenerC23446a.this.f73565m.m80921q();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__WIDTH__", ViewOnClickListenerC23446a.this.getWidth() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__HEIGHT__", ViewOnClickListenerC23446a.this.getHeight() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__IMP_AREA__", ViewOnClickListenerC23446a.this.getLeft() + "_" + ViewOnClickListenerC23446a.this.getTop() + "_" + ViewOnClickListenerC23446a.this.getRight() + "_" + ViewOnClickListenerC23446a.this.getBottom());
            HashMap map = ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a;
            StringBuilder sb = new StringBuilder();
            sb.append(ViewOnClickListenerC23446a.this.getLeft());
            sb.append("");
            map.put("adLeft", sb.toString());
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adRight", ViewOnClickListenerC23446a.this.getRight() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adTop", ViewOnClickListenerC23446a.this.getTop() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adBottom", ViewOnClickListenerC23446a.this.getBottom() + "");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (ViewOnClickListenerC23446a.this.f73572t != (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * 5) / 100) {
                ViewOnClickListenerC23446a.this.f73572t = (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * 5) / 100;
                ViewOnClickListenerC23446a.this.m80843k(1);
            }
            ViewOnClickListenerC23446a.this.f73572t = (Integer.parseInt(valueAnimator.getAnimatedValue() + "") * 5) / 100;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$d */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOnClickListenerC23446a.this.f73568p.sendEmptyMessage(5);
            try {
                if (ViewOnClickListenerC23446a.this.f73574v != null) {
                    ViewOnClickListenerC23446a.this.f73574v.removeAllListeners();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$e */
    public class e implements C23327r.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f73583a;

        public e(ImageView imageView) {
            this.f73583a = imageView;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (ViewOnClickListenerC23446a.this.isShown()) {
                    ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71635f.m80194f();
                    ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                    ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__CLICK_AREA__", "3");
                    ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__CLICK_TRIGGER__", "3");
                    if (ViewOnClickListenerC23446a.this.f73578z != null) {
                        ViewOnClickListenerC23446a.this.f73578z.mo78846a(((AbstractC23137b) ViewOnClickListenerC23446a.this).f71631b, this.f73583a, ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            try {
                if (ViewOnClickListenerC23446a.this.isShown()) {
                    C23329t.m80222e("onSensorInfo=" + bundle.toString());
                    if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                        ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                    }
                    if (ViewOnClickListenerC23446a.this.f73578z != null) {
                        ViewOnClickListenerC23446a.this.f73578z.mo78863a(((AbstractC23137b) ViewOnClickListenerC23446a.this).f71631b, bundle);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__WIDTH__", ViewOnClickListenerC23446a.this.getWidth() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__HEIGHT__", ViewOnClickListenerC23446a.this.getHeight() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("__IMP_AREA__", ViewOnClickListenerC23446a.this.getLeft() + "_" + ViewOnClickListenerC23446a.this.getTop() + "_" + ViewOnClickListenerC23446a.this.getRight() + "_" + ViewOnClickListenerC23446a.this.getBottom());
            HashMap map = ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a;
            StringBuilder sb = new StringBuilder();
            sb.append(ViewOnClickListenerC23446a.this.getLeft());
            sb.append("");
            map.put("adLeft", sb.toString());
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adRight", ViewOnClickListenerC23446a.this.getRight() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adTop", ViewOnClickListenerC23446a.this.getTop() + "");
            ((AbstractC23137b) ViewOnClickListenerC23446a.this).f71630a.put("adBottom", ViewOnClickListenerC23446a.this.getBottom() + "");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$g */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById = ViewOnClickListenerC23446a.this.findViewById(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
            if (viewFindViewById != null) {
                viewFindViewById.bringToFront();
            }
            View viewFindViewById2 = ViewOnClickListenerC23446a.this.findViewById(300012);
            if (viewFindViewById2 != null) {
                viewFindViewById2.bringToFront();
            }
            View viewFindViewById3 = ViewOnClickListenerC23446a.this.findViewById(300008);
            if (viewFindViewById3 != null) {
                viewFindViewById3.bringToFront();
            }
            View viewFindViewById4 = ViewOnClickListenerC23446a.this.findViewById(300016);
            if (viewFindViewById4 != null) {
                viewFindViewById4.bringToFront();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$h */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC23446a.this.m80843k(3);
            if (ViewOnClickListenerC23446a.this.m80828q()) {
                if (ViewOnClickListenerC23446a.this.findViewById(920101) != null) {
                    ((RelativeLayout.LayoutParams) ViewOnClickListenerC23446a.this.findViewById(920101).getLayoutParams()).bottomMargin = C23326q.m80160a(16.0f);
                }
                if (ViewOnClickListenerC23446a.this.findViewById(300008) != null) {
                    ((RelativeLayout.LayoutParams) ViewOnClickListenerC23446a.this.findViewById(300008).getLayoutParams()).bottomMargin = C23326q.m80160a(40.0f);
                }
                if (ViewOnClickListenerC23446a.this.findViewById(300012) != null) {
                    ((RelativeLayout.LayoutParams) ViewOnClickListenerC23446a.this.findViewById(300012).getLayoutParams()).bottomMargin = C23326q.m80160a(36.0f);
                }
            }
            if (ViewOnClickListenerC23446a.this.findViewById(920101) != null) {
                ViewOnClickListenerC23446a.this.findViewById(920101).setVisibility(0);
            }
            if (ViewOnClickListenerC23446a.this.findViewById(300008) != null) {
                ViewOnClickListenerC23446a.this.findViewById(300008).setVisibility(0);
            }
            if (ViewOnClickListenerC23446a.this.findViewById(300012) != null) {
                ViewOnClickListenerC23446a.this.findViewById(300012).setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.a$i */
    public static class i extends Handler {

        /* JADX INFO: renamed from: a */
        private SoftReference<ViewOnClickListenerC23446a> f73588a;

        public i(ViewOnClickListenerC23446a viewOnClickListenerC23446a) {
            this.f73588a = new SoftReference<>(viewOnClickListenerC23446a);
        }

        /* JADX INFO: renamed from: a */
        private void m80844a(int i) {
            View viewFindViewById;
            SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
            if (softReference == null || softReference.get() == null || (viewFindViewById = this.f73588a.get().findViewById(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP)) == null || !(viewFindViewById instanceof TextView) || this.f73588a.get().f73567o != 4) {
                return;
            }
            ((TextView) viewFindViewById).setText("跳过 " + i);
        }

        /* JADX INFO: renamed from: a */
        private void m80845a(boolean z) {
            SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            if (this.f73588a.get().f73565m != null) {
                this.f73588a.get().f73565m.setMute(z);
            }
            SoftReference<ViewOnClickListenerC23446a> softReference2 = this.f73588a;
            if (softReference2 == null || softReference2.get().findViewById(300012) == null) {
                return;
            }
            ((ImageView) this.f73588a.get().findViewById(300012)).setImageDrawable(C23180l.m79245a(z ? "ubix/ic_volume_off.webp" : "ubix/ic_volume_on.webp"));
        }

        /* JADX INFO: renamed from: c */
        private void m80846c() {
            SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            this.f73588a.get().m80832s();
        }

        /* JADX INFO: renamed from: d */
        private void m80847d() {
            try {
                SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                if (this.f73588a.get().f73574v != null) {
                    this.f73588a.get().f73574v.pause();
                    if (this.f73588a.get().f73551A != null) {
                        this.f73588a.get().f73551A.pause();
                    }
                }
                View viewFindViewById = this.f73588a.get().findViewById(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
                if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                    ((C23174f) viewFindViewById).m79184c();
                }
                if (this.f73588a.get().f73565m != null) {
                    this.f73588a.get().f73565m.m80921q();
                    this.f73588a.get().f73577y = 2;
                }
                if (((AbstractC23137b) this.f73588a.get()).f71635f != null) {
                    ((AbstractC23137b) this.f73588a.get()).f71635f.m80194f();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m80848e() {
            try {
                SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                if (this.f73588a.get().f73574v != null) {
                    this.f73588a.get().f73574v.resume();
                    if (this.f73588a.get().f73551A != null) {
                        this.f73588a.get().f73551A.resume();
                    }
                }
                View viewFindViewById = this.f73588a.get().findViewById(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
                if (viewFindViewById != null && (viewFindViewById instanceof C23174f)) {
                    ((C23174f) viewFindViewById).m79185d();
                }
                if (this.f73588a.get().f73565m != null) {
                    this.f73588a.get().f73565m.m80922r();
                    this.f73588a.get().f73577y = 3;
                }
                if (this.f73588a.get().m78820h() || !this.f73588a.get().f73552B) {
                    return;
                }
                if ((C23158b.f71806y == 1 && ((AbstractC23137b) this.f73588a.get()).f71633d) || this.f73588a.get().findViewById(910101) == null) {
                    return;
                }
                this.f73588a.get().setShakeSensor((ImageView) this.f73588a.get().findViewById(910101));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m80849a() {
            C23329t.m80212a("handleAdClose");
            try {
                SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                this.f73588a.get().f73577y = 5;
                if (((AbstractC23137b) this.f73588a.get()).f71635f != null) {
                    ((AbstractC23137b) this.f73588a.get()).f71635f.m80194f();
                }
                if (this.f73588a.get().f73578z != null) {
                    this.f73588a.get().f73578z.mo78852e(((AbstractC23137b) this.f73588a.get()).f71631b);
                }
                if (this.f73588a.get().f73565m != null) {
                    this.f73588a.get().f73565m.m80923s();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m80850b() {
            C23329t.m80212a("handleAdSkip");
            try {
                SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                this.f73588a.get().f73577y = 5;
                if (this.f73588a.get().f73578z != null) {
                    if (((AbstractC23137b) this.f73588a.get()).f71635f != null) {
                        ((AbstractC23137b) this.f73588a.get()).f71635f.m80194f();
                    }
                    if (this.f73588a.get().f73574v != null) {
                        this.f73588a.get().f73574v.cancel();
                    }
                    if (this.f73588a.get().f73551A != null) {
                        this.f73588a.get().f73551A.cancel();
                    }
                    this.f73588a.get().f73578z.mo80555a(((AbstractC23137b) this.f73588a.get()).f71631b, this.f73588a.get().f73571s);
                }
                if (this.f73588a.get().f73565m != null) {
                    this.f73588a.get().f73565m.m80923s();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    m80846c();
                    break;
                case 1:
                    SoftReference<ViewOnClickListenerC23446a> softReference = this.f73588a;
                    if (softReference != null && softReference.get() != null && (this.f73588a.get().f73574v == null || !this.f73588a.get().f73574v.isRunning())) {
                        sendEmptyMessage(0);
                    }
                    m80844a(message.arg1);
                    break;
                case 2:
                    m80847d();
                    removeMessages(1);
                    break;
                case 3:
                    if (!hasMessages(1)) {
                        m80848e();
                        this.f73588a.get().m80843k(1);
                    } else {
                        C23329t.m80216b("msg already exist");
                    }
                    break;
                case 4:
                    removeMessages(1);
                    removeMessages(2);
                    removeMessages(3);
                    m80850b();
                    break;
                case 5:
                    removeMessages(1);
                    removeMessages(2);
                    removeMessages(3);
                    m80849a();
                    break;
                case 6:
                    SoftReference<ViewOnClickListenerC23446a> softReference2 = this.f73588a;
                    if (softReference2 != null && softReference2.get() != null && this.f73588a.get().f73565m != null) {
                        m80845a(true);
                        break;
                    }
                    break;
                case 7:
                    SoftReference<ViewOnClickListenerC23446a> softReference3 = this.f73588a;
                    if (softReference3 != null && softReference3.get() != null && this.f73588a.get().f73565m != null) {
                        m80845a(false);
                        break;
                    }
                    break;
            }
        }
    }

    public ViewOnClickListenerC23446a(Context context) {
        super(context);
        this.f73566n = false;
        this.f73569q = 0.0f;
        this.f73570r = 5;
        this.f73571s = 5;
        this.f73572t = 5;
        this.f73573u = new AtomicBoolean();
        this.f73575w = 0;
        this.f73576x = 0;
        this.f73577y = 0;
        this.f73553C = 3.0d;
        this.f73555E = false;
        this.f73556F = 0;
        this.f73557G = 0.05f;
        this.f73558H = 5;
        this.f73559I = 5;
        this.f73560J = 0.5625f;
        this.f73561K = false;
        this.f73562L = false;
        this.f73563M = new Rect();
        this.f73568p = new i(this);
        setClickable(true);
        this.f73553C = C23326q.m80161a().m80168a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m80804a(String str, String str2, int i2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("AD_TYPE", 1);
        bundle.putInt("VIDEO_RENDER_TYPE", i2);
        ViewOnClickListenerC23448a viewOnClickListenerC23448a = new ViewOnClickListenerC23448a(getContext(), bundle);
        this.f73565m = viewOnClickListenerC23448a;
        viewOnClickListenerC23448a.setId(300011);
        boolean z = false;
        this.f73565m.setShowAdLogo(false);
        this.f73565m.setShowCountDown(false);
        this.f73565m.setShowVolumeSwitch(false);
        this.f73565m.setShowBanner(false);
        if (i2 != 0 ? i2 != 2 : !C23158b.f71782a.isUseTextureView()) {
            z = true;
        }
        if (z) {
            this.f73565m.setVisibility(4);
        }
        this.f73565m.setInnerListener(new a());
        m80805a(!z);
        m80808b(str2);
        this.f73565m.m80919b(str, (String) null);
        if (this.f73556F != 1) {
            this.f73565m.setVideoDisplayType(1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80805a(boolean z) {
        ImageView imageView = new ImageView(getContext());
        imageView.setId(300012);
        imageView.setVisibility(4);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C23326q.m80160a(32.0f), C23326q.m80160a(38.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, C23326q.m80160a(10.0f), C23326q.m80160a(32.0f));
        imageView.setPadding(C23326q.m80160a(4.0f), C23326q.m80160a(4.0f), C23326q.m80160a(4.0f), C23326q.m80160a(4.0f));
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_volume_off.webp"));
        imageView.setOnClickListener(this);
        findViewById(300015).setVisibility(0);
        if (z) {
            ((FrameLayout) findViewById(900100)).addView(this.f73565m, 0, new FrameLayout.LayoutParams(-1, -1));
        } else {
            ((FrameLayout) findViewById(900100)).addView(this.f73565m, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(imageView, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    private boolean m80808b(String str) {
        try {
            int i2 = this.f73556F;
            if (i2 == 1) {
                Bitmap bitmapM79994b = C23312c.m79994b(str);
                if (bitmapM79994b != null) {
                    if (bitmapM79994b.getHeight() != 0) {
                        this.f73560J = (bitmapM79994b.getWidth() * 1.0f) / bitmapM79994b.getHeight();
                    }
                    findViewById(900100).setBackground(new BitmapDrawable(bitmapM79994b));
                }
            } else if (i2 == 2) {
                this.f73564l.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            AbstractC23206e.m79414b().mo79398a(str, (ImageView) findViewById(900102));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private Rect m80809c(int i2, int i3) {
        Rect rect = new Rect();
        if (i2 * i3 > 0) {
            int i4 = (int) (this.f73559I * i3 * 0.01f);
            int i5 = (int) (this.f73558H * i2 * 0.01f);
            rect.left = i5;
            rect.top = i4;
            rect.right = i2 - i5;
            rect.bottom = i3 - i4;
        }
        return rect;
    }

    /* JADX INFO: renamed from: d */
    private boolean m80812d(int i2, int i3) {
        return Math.abs((this.f73560J / ((((float) i2) * 1.0f) / ((float) i3))) - 1.0f) <= this.f73557G;
    }

    private int getCurrentRotation() {
        return ((WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getRotation();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m80824o() {
        RelativeLayout.LayoutParams layoutParams;
        View view;
        this.f73575w = C23326q.m80161a().m80169c(getContext());
        this.f73576x = C23326q.m80161a().m80174h(getContext());
        FrameLayout frameLayout = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        ImageView imageView = new ImageView(getContext());
        TextView textView2 = new TextView(getContext());
        this.f73564l = new C23200e(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, C23326q.m80163b(24.0f));
        int i2 = this.f73567o;
        if (i2 != 1) {
            if (i2 == 2) {
                C23174f c23174f = new C23174f(getContext());
                c23174f.setTextSize(C23326q.m80160a(4.0f));
                c23174f.setTextColor(-1);
                c23174f.setText("跳过");
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C23326q.m80163b(24.0f), C23326q.m80163b(24.0f));
                layoutParams2.addRule(4, DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
                view = c23174f;
                layoutParams = layoutParams3;
            } else if (i2 == 3 || i2 == 4) {
                TextView textView3 = new TextView(getContext());
                textView3.setBackground(C23312c.m79972a(getContext(), Integer.MIN_VALUE, 72));
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(40.0f), C23326q.m80163b(16.0f));
                view = textView3;
            }
            this.f73564l.setScaleType(ImageView.ScaleType.FIT_XY);
            textView.setId(300015);
            imageView.setId(300008);
            imageView.setVisibility(0);
            textView2.setId(300016);
            textView2.setTextColor(-1);
            if (view != null) {
                view.setId(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
            }
            this.f73564l.setId(900102);
            frameLayout.setId(900100);
            frameLayout.addView(this.f73564l, new FrameLayout.LayoutParams(-1, -1));
            layoutParams2.addRule(0, DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
            layoutParams2.setMargins(0, C23326q.m80163b(20.0f), C23326q.m80163b(8.0f), C23326q.m80163b(1.0f));
            textView.setGravity(16);
            if (layoutParams != null) {
                layoutParams.addRule(11);
                layoutParams.addRule(10);
                layoutParams.setMargins(0, C23326q.m80163b(23.0f), C23326q.m80163b(10.0f), 0);
            }
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C23326q.m80160a(34.0f), C23326q.m80160a(16.0f));
            layoutParams4.addRule(9);
            layoutParams4.addRule(2);
            layoutParams4.setMargins(C23326q.m80163b(6.0f), 0, 0, C23326q.m80160a(38.0f));
            layoutParams4.addRule(6, 920101);
            textView.setVisibility(8);
            addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
            if (view != null) {
                view.setVisibility(4);
                addView(view, layoutParams);
            }
            addView(textView, layoutParams2);
            addView(imageView, layoutParams4);
            addView(textView2);
            textView.setShadowLayer(3.0f, 0.0f, 1.0f, 1711276032);
            textView.setTextColor(-1);
            textView.setText("已WiFi预加载");
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo.png"));
            if (this.f73566n) {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams5.addRule(12);
                layoutParams5.setMargins(C23326q.m80163b(6.0f), 0, C23326q.m80163b(6.0f), C23326q.m80163b(6.0f));
                addView(C23173e.m79162a(getContext()), layoutParams5);
            }
            setOnClickListener(this);
            if (this.f73562L) {
                return;
            }
            View viewM78816d = m78816d();
            addView(viewM78816d);
            viewM78816d.setOnClickListener(this);
            return;
        }
        layoutParams2.addRule(11);
        view = null;
        layoutParams = null;
        this.f73564l.setScaleType(ImageView.ScaleType.FIT_XY);
        textView.setId(300015);
        imageView.setId(300008);
        imageView.setVisibility(0);
        textView2.setId(300016);
        textView2.setTextColor(-1);
        if (view != null) {
        }
        this.f73564l.setId(900102);
        frameLayout.setId(900100);
        frameLayout.addView(this.f73564l, new FrameLayout.LayoutParams(-1, -1));
        layoutParams2.addRule(0, DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
        layoutParams2.setMargins(0, C23326q.m80163b(20.0f), C23326q.m80163b(8.0f), C23326q.m80163b(1.0f));
        textView.setGravity(16);
        if (layoutParams != null) {
        }
        RelativeLayout.LayoutParams layoutParams42 = new RelativeLayout.LayoutParams(C23326q.m80160a(34.0f), C23326q.m80160a(16.0f));
        layoutParams42.addRule(9);
        layoutParams42.addRule(2);
        layoutParams42.setMargins(C23326q.m80163b(6.0f), 0, 0, C23326q.m80160a(38.0f));
        layoutParams42.addRule(6, 920101);
        textView.setVisibility(8);
        addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
        if (view != null) {
        }
        addView(textView, layoutParams2);
        addView(imageView, layoutParams42);
        addView(textView2);
        textView.setShadowLayer(3.0f, 0.0f, 1.0f, 1711276032);
        textView.setTextColor(-1);
        textView.setText("已WiFi预加载");
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo.png"));
        if (this.f73566n) {
        }
        setOnClickListener(this);
        if (this.f73562L) {
        }
    }

    /* JADX INFO: renamed from: p */
    private void m80826p() {
        if (this.f73573u.get() || !isShown()) {
            return;
        }
        this.f73573u.set(true);
        InterfaceC23419i interfaceC23419i = this.f73578z;
        if (interfaceC23419i != null) {
            interfaceC23419i.mo78845a(this.f71631b, this);
        }
        m80834t();
        post(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m80828q() {
        return ((double) getHeight()) > ((double) this.f73575w) * 0.88d;
    }

    /* JADX INFO: renamed from: r */
    private void m80830r() {
        if (this.f73574v != null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(99, 0);
        this.f73574v = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f73570r * 1000);
        this.f73574v.setInterpolator(new LinearInterpolator());
        this.f73574v.addUpdateListener(new c());
        this.f73574v.addListener(new d());
        this.f73574v.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m80832s() {
        m80830r();
        View viewFindViewById = findViewById(DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        int i2 = this.f73567o;
        if (i2 == 2) {
            C23174f c23174f = (C23174f) viewFindViewById;
            c23174f.setDuration(this.f73571s * 1000);
            c23174f.m79186e();
        } else if (i2 == 3 || i2 == 4) {
            ((TextView) viewFindViewById).setText("跳过");
        }
        viewFindViewById.setOnClickListener(this);
    }

    private void setClickArea(int i2) {
        HashMap<String, String> map;
        String str;
        if (i2 == 132 || i2 == 68) {
            map = this.f71630a;
            str = "4";
        } else if (i2 == 16) {
            map = this.f71630a;
            str = "7";
        } else if (i2 == 32) {
            map = this.f71630a;
            str = AgooConstants.ACK_BODY_NULL;
        } else {
            if ((i2 & 4) != 4) {
                return;
            }
            map = this.f71630a;
            str = "4";
        }
        map.put("__CLICK_AREA__", str);
        this.f71630a.put("__CLICK_TRIGGER__", str);
    }

    /* JADX INFO: renamed from: t */
    private void m80834t() {
        TextView textView = (TextView) findViewById(920101);
        if (textView != null) {
            int iM80163b = this.f73576x - C23326q.m80163b(12.0f);
            textView.getPaint().measureText(((Object) textView.getText()) + "");
            textView.setMinWidth(iM80163b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0147 A[PHI: r0
  0x0147: PHI (r0v4 android.view.View) = 
  (r0v3 android.view.View)
  (r0v13 android.view.View)
  (r0v18 android.view.View)
  (r0v28 android.view.View)
  (r0v34 android.view.View)
  (r0v38 android.view.View)
 binds: [B:61:0x0145, B:57:0x0125, B:49:0x0103, B:40:0x00b9, B:32:0x006d, B:29:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo78796a(int i2, int i3, double d2, int i4, int[] iArr, int i5, String str, String str2, int i6, double d3) {
        View viewFindViewById;
        String str3;
        boolean z;
        int i7;
        String str4 = str;
        this.f73554D = i2;
        if (i2 != 16) {
            if (i2 == 32) {
                str3 = str2;
                z = true;
                m78815b(i2, d2, i4);
            } else if (i2 == 64 || i2 == 68) {
                m78800a(i2, str, str2, this.f73561K, d2, i4);
                viewFindViewById = findViewById(910701);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this);
                }
            } else if (i2 == 128 || i2 == 132) {
                m78795a(i2, d2, i4);
                mo78799a(i2, str4, str2, true);
                viewFindViewById = findViewById(910401);
                if (viewFindViewById != null) {
                }
            } else if (i2 == 2) {
                if (this.f73561K) {
                    m78810a(false, i3, 0, true, false, d2, iArr, i5, i6, d3);
                } else {
                    m78810a(false, i3, 0, false, false, d2, iArr, i5, i6, d3);
                }
                str3 = str2;
                z = true;
            } else if (i2 == 3) {
                mo78799a(i2, str4, str2, false);
                if (this.f73561K) {
                    i7 = 910301;
                    m78810a(false, i3, 0, true, false, d2, iArr, i5, i6, d3);
                } else {
                    i7 = 910301;
                    m78810a(false, i3, 0, false, false, d2, iArr, i5, i6, d3);
                }
                viewFindViewById = findViewById(i7);
                if (viewFindViewById != null) {
                }
            } else if (i2 == 4) {
                m78811a(false, false, d2, i4);
                mo78799a(i2, str4, str2, true);
            } else if (i2 != 5) {
                if (TextUtils.isEmpty(str)) {
                    str4 = "点击此处";
                }
                mo78799a(i2, str4, str2, false);
                C23170b c23170b = (C23170b) findViewById(910301);
                if (c23170b != null) {
                    c23170b.setNeedWave(true);
                }
                viewFindViewById = findViewById(910301);
                if (viewFindViewById != null) {
                }
            } else {
                mo78799a(i2, str4, str2, false);
                m78811a(false, false, d2, i4);
                viewFindViewById = findViewById(910301);
                if (viewFindViewById != null) {
                }
            }
            mo78799a(i2, str4, str3, z);
        } else {
            m78798a(i2, str, str2, d2, i4);
            viewFindViewById = findViewById(910501);
            if (viewFindViewById != null) {
            }
        }
        post(new f());
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        this.f73562L = bundle.getBoolean("SUPPORT_FEED_BACK");
        this.f73567o = bundle.getInt("SKIP_VIEW_STYLE");
        this.f73566n = bundle.getBoolean("IS_DOWNLOAD", false);
        int currentRotation = getCurrentRotation();
        if (currentRotation == 0 || currentRotation == 2) {
            this.f73561K = false;
        } else {
            this.f73561K = true;
        }
        m80824o();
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
        textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79167a(this.f73578z));
    }

    /* JADX INFO: renamed from: a */
    public boolean m80841a(int i2, float f2, float f3) {
        getGlobalVisibleRect(new Rect());
        if (i2 == 128 || i2 == 132) {
            C23172d c23172d = (C23172d) findViewById(910401);
            if (c23172d == null) {
                return false;
            }
            c23172d.getGlobalVisibleRect(this.f73563M);
            return c23172d.m79160a(f2, (f3 - this.f73563M.top) + r0.top);
        }
        if (i2 == 64 || i2 == 68) {
            C23171c c23171c = (C23171c) findViewById(910701);
            if (c23171c == null) {
                return false;
            }
            c23171c.getGlobalVisibleRect(this.f73563M);
            Rect rect = this.f73563M;
            return c23171c.m79154a(f2 - rect.left, (f3 - rect.top) + r0.top);
        }
        if (i2 != 16) {
            return i2 == 32 || (i2 & 4) == 4;
        }
        C23181m c23181m = (C23181m) findViewById(910501);
        if (c23181m == null) {
            return false;
        }
        c23181m.getGlobalVisibleRect(this.f73563M);
        Rect rect2 = this.f73563M;
        return c23181m.m79254a(f2 - rect2.left, (f3 - rect2.top) + r0.top);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        TextView textView;
        String string = bundle.getString("AD_SOURCE");
        this.f73556F = bundle.getInt("RENDER_MODE", 0);
        this.f73557G = bundle.getFloat("SCALE_IGNORE_PERCENT", 0.05f);
        int i2 = bundle.getInt("SCALE_HORIZONTAL_MARGIN", 5);
        this.f73558H = i2;
        if (i2 >= 50) {
            this.f73558H = 5;
        }
        int i3 = bundle.getInt("SCALE_VERTICAL_MARGIN", 5);
        this.f73559I = i3;
        if (i3 >= 50) {
            this.f73559I = 5;
        }
        if (!TextUtils.isEmpty(string) && (textView = (TextView) findViewById(300016)) != null) {
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, 1711276032);
            textView.setTextSize(6.0f);
            textView.setGravity(17);
            textView.setText(string);
        }
        if (!bundle.getBoolean("IS_VIDEO")) {
            return m80808b(bundle.getStringArray("IMAGE_URL")[0]);
        }
        m80804a(bundle.getString("VIDEO_URL"), bundle.getStringArray("IMAGE_URL")[0], bundle.getInt("VIDEO_RENDER_TYPE", 0));
        m80842b(bundle.getBoolean("AUTO_MUTE", true));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m80842b(boolean z) {
        m80843k(z ? 7 : 6);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f73555E = m80841a(this.f73554D, motionEvent.getX(), motionEvent.getY());
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!m78812a(this.f73554D, motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        m78803a(motionEvent);
        try {
            float fRound = Math.round(this.f71640k * 100.0f) / 100.0f;
            this.f71630a.put("__TRI_VAL__", Base64.encodeToString((fRound + "").getBytes(), 10));
        } catch (Exception unused) {
        }
        this.f71630a.put("__INSIDE_AREA__", this.f73555E + "");
        setClickArea(this.f73554D);
        InterfaceC23419i interfaceC23419i = this.f73578z;
        if (interfaceC23419i == null) {
            return true;
        }
        interfaceC23419i.mo78846a(this.f71631b, this, this.f71630a);
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: f */
    public void mo78818f() {
        C23327r c23327r = this.f71635f;
        if (c23327r != null) {
            c23327r.m80191a();
        }
        this.f73568p.sendEmptyMessage(4);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return this.f73578z;
    }

    public long getSkipTime() {
        return this.f73570r * 1000;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: j */
    public boolean mo78822j() {
        int i2 = this.f73554D;
        return i2 == 16 || i2 == 32 || (i2 & 4) == 4;
    }

    /* JADX INFO: renamed from: k */
    public void m80843k(int i2) {
        Message message = new Message();
        message.what = i2;
        message.arg1 = this.f73572t + 1;
        this.f73568p.sendMessage(message);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: m */
    public void mo78824m() {
        post(new g());
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: n */
    public ViewGroup mo78825n() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m80826p();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC23419i interfaceC23419i;
        this.f71630a.put("__CLICK_TRIGGER__", "");
        if (view.getId() == 300012) {
            m80843k(this.f73565m.m80920p() ? 7 : 6);
            return;
        }
        if (view.getId() == 300001) {
            this.f73568p.sendEmptyMessage(4);
            return;
        }
        if (view.getId() == 910301 || view.getId() == 910401 || view.getId() == 910701 || view.getId() == 910501) {
            if (view.getId() == 910401 || view.getId() == 910701 || view.getId() == 910501) {
                this.f71630a.put("__INSIDE_AREA__", this.f73555E + "");
            }
            this.f71630a.put("__CLICK_AREA__", "2");
            this.f71630a.put("__CLICK_TRIGGER__", "2");
            interfaceC23419i = this.f73578z;
            if (interfaceC23419i == null) {
                return;
            }
        } else {
            if (view.getId() == 920301) {
                InterfaceC23419i interfaceC23419i2 = this.f73578z;
                if (interfaceC23419i2 != null) {
                    interfaceC23419i2.mo78860a(this.f71631b);
                    return;
                }
                return;
            }
            interfaceC23419i = this.f73578z;
            if (interfaceC23419i == null) {
                return;
            }
        }
        interfaceC23419i.mo78846a(this.f71631b, view, this.f71630a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iM80163b;
        int iM80160a;
        int right;
        int iM80160a2;
        int top2;
        int measuredWidth;
        int iM80160a3;
        int measuredWidth2;
        int iM80160a4;
        View viewFindViewById;
        int i6;
        int i7;
        int iM80160a5;
        int measuredWidth3;
        int bottom;
        int measuredWidth4;
        int bottom2;
        int iM80160a6;
        int iM80160a7;
        int measuredWidth5;
        int i8;
        int iM80160a8;
        int i9;
        int iM80160a9;
        C23170b c23170b;
        double d2;
        int i10;
        int i11;
        int i12;
        int iM80160a10;
        int i13;
        C23171c c23171c;
        double d3;
        C23171c c23171c2;
        int i14;
        int i15;
        super.onLayout(z, i2, i3, i4, i5);
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            try {
                View childAt = getChildAt(i16);
                switch (childAt.getId()) {
                    case 300008:
                        View viewFindViewById2 = findViewById(920101);
                        if (viewFindViewById2 != null) {
                            int left = viewFindViewById2.getLeft();
                            int top3 = (int) (((double) viewFindViewById2.getTop()) - (((double) C23326q.m80160a(28.0f)) * 0.53d));
                            int iM80160a11 = C23326q.m80160a(28.0f) + viewFindViewById2.getLeft();
                            top2 = viewFindViewById2.getTop();
                            iM80163b = left;
                            right = iM80160a11;
                            iM80160a2 = top3;
                            childAt.layout(iM80163b, iM80160a2, right, top2);
                        } else {
                            iM80163b = C23326q.m80163b(6.0f);
                            int iM80160a12 = i5 - (C23326q.m80160a(38.0f) + ((int) (((double) C23326q.m80160a(28.0f)) * 0.53d)));
                            int iM80160a13 = C23326q.m80160a(28.0f) + C23326q.m80163b(6.0f);
                            iM80160a = i5 - C23326q.m80160a(38.0f);
                            right = iM80160a13;
                            iM80160a2 = iM80160a12;
                            top2 = iM80160a;
                            childAt.layout(iM80163b, iM80160a2, right, top2);
                        }
                        break;
                    case 300012:
                        View viewFindViewById3 = findViewById(920101);
                        if (viewFindViewById3 != null) {
                            int right2 = viewFindViewById3.getRight() - C23326q.m80160a(32.0f);
                            iM80160a2 = viewFindViewById3.getTop() - C23326q.m80160a(32.0f);
                            right = viewFindViewById3.getRight();
                            top2 = viewFindViewById3.getTop();
                            iM80163b = right2;
                            childAt.layout(iM80163b, iM80160a2, right, top2);
                        } else {
                            iM80163b = (i4 - C23326q.m80163b(6.0f)) - C23326q.m80160a(32.0f);
                            iM80160a2 = i5 - (C23326q.m80160a(38.0f) + C23326q.m80160a(38.0f));
                            int iM80163b2 = i4 - C23326q.m80163b(6.0f);
                            iM80160a = i5 - C23326q.m80160a(38.0f);
                            right = iM80163b2;
                            top2 = iM80160a;
                            childAt.layout(iM80163b, iM80160a2, right, top2);
                        }
                        break;
                    case 300016:
                        View viewFindViewById4 = findViewById(300008);
                        childAt.layout(viewFindViewById4.getRight(), viewFindViewById4.getTop() + ((viewFindViewById4.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById4.getRight() + childAt.getMeasuredWidth(), viewFindViewById4.getTop() + ((viewFindViewById4.getHeight() + childAt.getMeasuredHeight()) / 2));
                        break;
                    case 900100:
                        try {
                            if (this.f73556F == 1) {
                                int i17 = i4 - i2;
                                int i18 = i5 - i3;
                                if (!m80812d(i17, i18)) {
                                    this.f73564l.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    Rect rectM80809c = m80809c(i17, i18);
                                    if (rectM80809c.width() > 0 && rectM80809c.height() > 0 && childAt.findViewById(900102) != null) {
                                        childAt.findViewById(900102).layout(rectM80809c.left, rectM80809c.top, rectM80809c.right, rectM80809c.bottom);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        break;
                    case 910100:
                        if (C23312c.m80016h(getContext())) {
                            childAt.layout((this.f73576x - childAt.getMeasuredWidth()) / 2, (i5 - C23326q.m80160a(180.0f)) - childAt.getMeasuredHeight(), (this.f73576x + childAt.getMeasuredWidth()) / 2, i5 - C23326q.m80160a(180.0f));
                            viewFindViewById = childAt.findViewById(910104);
                        } else if (this.f73561K) {
                            childAt.layout((this.f73576x - childAt.getMeasuredWidth()) / 2, (i5 - C23326q.m80160a(130.0f)) - childAt.getMeasuredHeight(), (this.f73576x + childAt.getMeasuredWidth()) / 2, i5 - C23326q.m80160a(130.0f));
                            ((C23176h) childAt.findViewById(910104)).m79227a(true);
                        } else {
                            if (m80828q()) {
                                measuredWidth = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                                iM80160a3 = (i5 - C23326q.m80160a(210.0f)) - childAt.getMeasuredHeight();
                                measuredWidth2 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                                iM80160a4 = C23326q.m80160a(210.0f);
                            } else {
                                measuredWidth = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                                iM80160a3 = (i5 - C23326q.m80160a(165.0f)) - childAt.getMeasuredHeight();
                                measuredWidth2 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                                iM80160a4 = C23326q.m80160a(165.0f);
                            }
                            childAt.layout(measuredWidth, iM80160a3, measuredWidth2, i5 - iM80160a4);
                            viewFindViewById = childAt.findViewById(910104);
                        }
                        ((C23176h) viewFindViewById).m79227a(false);
                        break;
                    case 910101:
                        if (m80828q()) {
                            int i19 = this.f73576x;
                            iM80163b = (i19 - (i19 / 5)) / 2;
                            int iM80160a14 = i5 - C23326q.m80160a(200.0f);
                            int i20 = this.f73576x;
                            i6 = iM80160a14 - (i20 / 5);
                            i7 = (i20 + (i20 / 5)) / 2;
                            iM80160a5 = C23326q.m80160a(200.0f);
                        } else {
                            int i21 = this.f73576x;
                            iM80163b = (i21 - (i21 / 5)) / 2;
                            int iM80160a15 = i5 - C23326q.m80160a(120.0f);
                            int i22 = this.f73576x;
                            i6 = iM80160a15 - (i22 / 5);
                            i7 = (i22 + (i22 / 5)) / 2;
                            iM80160a5 = C23326q.m80160a(120.0f);
                        }
                        top2 = i5 - iM80160a5;
                        right = i7;
                        iM80160a2 = i6;
                        childAt.layout(iM80163b, iM80160a2, right, top2);
                        break;
                    case 910102:
                        if (m80828q()) {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            bottom = findViewById(910101).getBottom() + 20;
                            measuredWidth4 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            bottom2 = findViewById(910101).getBottom();
                        } else {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            bottom = findViewById(910101).getBottom() + 20;
                            measuredWidth4 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            bottom2 = findViewById(910101).getBottom();
                        }
                        int i23 = measuredWidth4;
                        iM80160a6 = bottom2 + C23326q.m80160a(20.0f) + 20;
                        iM80160a7 = bottom;
                        measuredWidth5 = i23;
                        childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        break;
                    case 910200:
                        if (!this.f73561K && m80828q()) {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            iM80160a7 = (i5 - C23326q.m80160a(190.0f)) - childAt.getMeasuredHeight();
                            measuredWidth5 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            iM80160a10 = C23326q.m80160a(190.0f);
                            iM80160a6 = i5 - iM80160a10;
                            childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        } else {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            iM80160a7 = (i5 - C23326q.m80160a(145.0f)) - childAt.getMeasuredHeight();
                            measuredWidth5 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            iM80160a10 = C23326q.m80160a(145.0f);
                            iM80160a6 = i5 - iM80160a10;
                            childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        }
                        break;
                    case 910301:
                        int iMin = Math.min((int) (((double) this.f73576x) * 0.8d * 0.212d), (int) (((double) C23326q.m80161a().m80169c(getContext())) * 0.15d));
                        int i24 = (int) ((this.f73553C * 25.0d) / 2.0d);
                        if (C23312c.m80016h(getContext())) {
                            int iMin2 = (int) (((double) Math.min(this.f73576x, this.f73575w)) * 0.45d);
                            int i25 = (int) (((double) iMin2) * 0.2d);
                            childAt.layout(((this.f73576x - iMin2) / 2) - i24, ((i5 - C23326q.m80160a(80.0f)) - i25) - i24, ((this.f73576x + iMin2) / 2) + i24, (i5 - C23326q.m80160a(80.0f)) + i24);
                            c23170b = (C23170b) childAt;
                            int i26 = i24 * 2;
                            i11 = iMin2 + i26;
                            i10 = i25 + i26;
                        } else {
                            if (this.f73561K) {
                                childAt.layout(((int) (((double) this.f73576x) * 0.3d)) - i24, ((i5 - C23326q.m80160a(60.0f)) - iMin) - i24, ((int) (((double) this.f73576x) * 0.7d)) + i24, (i5 - C23326q.m80160a(60.0f)) + i24);
                                c23170b = (C23170b) childAt;
                                d2 = ((double) this.f73576x) * 0.4d;
                            } else {
                                if (m80828q()) {
                                    i8 = ((int) (((double) this.f73576x) * 0.1d)) - i24;
                                    iM80160a8 = ((i5 - C23326q.m80160a(100.0f)) - iMin) - i24;
                                    i9 = ((int) (((double) this.f73576x) * 0.9d)) + i24;
                                    iM80160a9 = C23326q.m80160a(100.0f);
                                } else {
                                    i8 = ((int) (((double) this.f73576x) * 0.1d)) - i24;
                                    iM80160a8 = ((i5 - C23326q.m80160a(70.0f)) - iMin) - i24;
                                    i9 = ((int) (((double) this.f73576x) * 0.9d)) + i24;
                                    iM80160a9 = C23326q.m80160a(70.0f);
                                }
                                childAt.layout(i8, iM80160a8, i9, (i5 - iM80160a9) + i24);
                                c23170b = (C23170b) childAt;
                                d2 = ((double) this.f73576x) * 0.8d;
                            }
                            int i27 = i24 * 2;
                            int i28 = ((int) d2) + i27;
                            i10 = iMin + i27;
                            i11 = i28;
                        }
                        c23170b.m79148a(i11, i10);
                        break;
                    case 910401:
                        if (C23312c.m80016h(getContext())) {
                            double d4 = i5;
                            if (this.f73561K) {
                                i12 = (int) (d4 * 0.5d);
                                childAt.layout(0, i5 - i12, i4, i5);
                            } else {
                                i12 = (int) (d4 * 0.4d);
                                childAt.layout(0, i5 - i12, i4, i5);
                            }
                        } else if (this.f73561K) {
                            i12 = (int) (((double) i5) * 0.65d);
                            childAt.layout(0, i5 - i12, i4, i5);
                        } else {
                            double d5 = i5;
                            if (m80828q()) {
                                i12 = (int) (d5 * 0.45d);
                                childAt.layout(0, i5 - i12, i4, i5);
                            } else {
                                i12 = (int) (d5 * 0.35d);
                                childAt.layout(0, i5 - i12, i4, i5);
                            }
                        }
                        ((C23172d) childAt).m79158a(i4, i12);
                        break;
                    case 910501:
                        childAt.layout(i4 - (i4 / 4), i3, i4, i5);
                        ((C23181m) childAt).m79252a(i4 / 4, i5);
                        break;
                    case 910601:
                        if (this.f73561K) {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            iM80160a7 = (i5 - C23326q.m80160a(130.0f)) - childAt.getMeasuredHeight();
                            measuredWidth5 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            iM80160a10 = C23326q.m80160a(130.0f);
                            iM80160a6 = i5 - iM80160a10;
                            childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        } else if (m80828q()) {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            iM80160a7 = (i5 - C23326q.m80160a(190.0f)) - childAt.getMeasuredHeight();
                            measuredWidth5 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            iM80160a10 = C23326q.m80160a(190.0f);
                            iM80160a6 = i5 - iM80160a10;
                            childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        } else {
                            measuredWidth3 = (this.f73576x - childAt.getMeasuredWidth()) / 2;
                            iM80160a7 = (i5 - C23326q.m80160a(145.0f)) - childAt.getMeasuredHeight();
                            measuredWidth5 = (this.f73576x + childAt.getMeasuredWidth()) / 2;
                            iM80160a10 = C23326q.m80160a(145.0f);
                            iM80160a6 = i5 - iM80160a10;
                            childAt.layout(measuredWidth3, iM80160a7, measuredWidth5, iM80160a6);
                        }
                        break;
                    case 910701:
                        if (C23312c.m80016h(getContext())) {
                            if (this.f73561K) {
                                double d6 = i4;
                                childAt.layout((int) (d6 * 0.2d), i5 - ((int) (0.35d * d6)), (int) (d6 * 0.8d), i5);
                                c23171c2 = (C23171c) childAt;
                                i14 = (int) (d6 * 0.6d);
                                i15 = (int) (d6 * 0.4d);
                                c23171c2.m79153a(true, i14, i15);
                            } else {
                                double d7 = i4;
                                i13 = (int) (d7 * 0.4d);
                                childAt.layout((int) (d7 * 0.2d), i5 - i13, (int) (d7 * 0.8d), i5);
                                c23171c = (C23171c) childAt;
                                d3 = d7 * 0.6d;
                                c23171c.m79153a(false, (int) d3, i13);
                            }
                        } else if (this.f73561K) {
                            double d8 = i4;
                            childAt.layout((int) (d8 * 0.2d), i5 - ((int) (0.3d * d8)), (int) (d8 * 0.8d), i5);
                            c23171c2 = (C23171c) childAt;
                            i14 = (int) (d8 * 0.6d);
                            i15 = (int) (d8 * 0.4d);
                            c23171c2.m79153a(true, i14, i15);
                        } else {
                            double d9 = i4;
                            i13 = (int) (0.5d * d9);
                            childAt.layout((int) (0.1d * d9), i5 - i13, (int) (0.9d * d9), i5);
                            c23171c = (C23171c) childAt;
                            d3 = d9 * 0.8d;
                            c23171c.m79153a(false, (int) d3, i13);
                        }
                        break;
                    default:
                        break;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
            return;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        int currentRotation = getCurrentRotation();
        this.f73561K = (currentRotation == 0 || currentRotation == 2) ? false : true;
        this.f73575w = C23326q.m80161a().m80169c(getContext());
        this.f73576x = C23326q.m80161a().m80174h(getContext());
        m80834t();
        post(new b());
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        i iVar;
        int i2;
        super.onWindowFocusChanged(z);
        if (z) {
            iVar = this.f73568p;
            i2 = 3;
        } else {
            iVar = this.f73568p;
            i2 = 2;
        }
        iVar.sendEmptyMessage(i2);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onWindowVisibilityChanged(int i2) {
        i iVar;
        super.onWindowVisibilityChanged(i2);
        int i3 = 5;
        if (i2 == 0) {
            m80826p();
            if (!m78820h()) {
                return;
            } else {
                iVar = this.f73568p;
            }
        } else {
            if (this.f73577y == 5) {
                return;
            }
            iVar = this.f73568p;
            i3 = 2;
        }
        iVar.sendEmptyMessage(i3);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        this.f73578z = (InterfaceC23419i) interfaceC23412b;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setShakeSensor(ImageView imageView) {
        if (this.f73577y == 5) {
            C23329t.m80212a("展示已经结束不再延时监听");
            return;
        }
        super.setShakeSensor(imageView);
        C23327r c23327r = this.f71635f;
        if (c23327r == null) {
            return;
        }
        this.f73552B = true;
        c23327r.m80193a(new e(imageView));
    }
}
