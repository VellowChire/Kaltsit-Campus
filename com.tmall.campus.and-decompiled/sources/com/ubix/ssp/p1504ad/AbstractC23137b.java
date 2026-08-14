package com.ubix.ssp.p1504ad;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1505c.C23138a;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23171c;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.C23175g;
import com.ubix.ssp.p1504ad.p1509e.C23176h;
import com.ubix.ssp.p1504ad.p1509e.C23178j;
import com.ubix.ssp.p1504ad.p1509e.C23179k;
import com.ubix.ssp.p1504ad.p1509e.C23181m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1564f.C23402a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1567h.ViewOnClickListenerC23421a;
import com.ubix.ssp.p1504ad.p1569i.ViewOnClickListenerC23430a;
import com.ubix.ssp.p1504ad.p1571j.ViewOnClickListenerC23446a;
import com.ubix.ssp.p1504ad.p1572k.ViewOnClickListenerC23448a;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: renamed from: com.ubix.ssp.ad.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23137b extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    protected HashMap<String, String> f71630a;

    /* JADX INFO: renamed from: b */
    protected int f71631b;

    /* JADX INFO: renamed from: c */
    protected boolean f71632c;

    /* JADX INFO: renamed from: d */
    protected boolean f71633d;

    /* JADX INFO: renamed from: e */
    protected boolean f71634e;

    /* JADX INFO: renamed from: f */
    protected C23327r f71635f;

    /* JADX INFO: renamed from: g */
    protected double f71636g;

    /* JADX INFO: renamed from: h */
    protected double f71637h;

    /* JADX INFO: renamed from: i */
    protected int f71638i;

    /* JADX INFO: renamed from: j */
    private ValueAnimator f71639j;

    /* JADX INFO: renamed from: k */
    protected float f71640k;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.b$a */
    public class a implements C23175g.c {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.C23175g.c
        /* JADX INFO: renamed from: a */
        public void mo78826a() {
            AbstractC23137b.this.f71630a.put("__CLICK_TRIGGER__", "8");
            AbstractC23137b.this.f71630a.put("__CLICK_AREA__", "8");
            HashMap<String, String> map = AbstractC23137b.this.f71630a;
            map.put("__RAW_UP_X__", map.get("__RAW_DOWN_X__"));
            HashMap<String, String> map2 = AbstractC23137b.this.f71630a;
            map2.put("__RAW_UP_Y__", map2.get("__RAW_DOWN_Y__"));
            HashMap<String, String> map3 = AbstractC23137b.this.f71630a;
            map3.put("__UP_X__", map3.get("__DOWN_X__"));
            HashMap<String, String> map4 = AbstractC23137b.this.f71630a;
            map4.put("__UP_Y__", map4.get("__DOWN_Y__"));
            if (AbstractC23137b.this.getInterface() != null) {
                InterfaceC23412b interfaceC23412b = AbstractC23137b.this.getInterface();
                AbstractC23137b abstractC23137b = AbstractC23137b.this;
                interfaceC23412b.mo78846a(0, abstractC23137b, abstractC23137b.f71630a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.b$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23170b f71642a;

        public b(C23170b c23170b) {
            this.f71642a = c23170b;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC23137b.this.f71630a.put("__BUTTON_AREA__", this.f71642a.getLeft() + "_" + this.f71642a.getTop() + "_" + this.f71642a.getRight() + "_" + this.f71642a.getBottom());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f71644a;

        public c(View view) {
            this.f71644a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC23137b.this.m78807a((ImageView) this.f71644a.findViewById(910101));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.b$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f71646a;

        public d(e eVar) {
            this.f71646a = eVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (Integer.parseInt(valueAnimator.getAnimatedValue() + "") == 0) {
                e eVar = this.f71646a;
                if (eVar != null) {
                    AbstractC23137b abstractC23137b = AbstractC23137b.this;
                    eVar.mo78768a(abstractC23137b.f71631b, abstractC23137b.f71630a);
                }
                AbstractC23137b.this.f71639j = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.b$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo78768a(int i, HashMap<String, String> map);
    }

    public AbstractC23137b(Context context) {
        super(context);
        this.f71630a = new HashMap<>();
        this.f71633d = false;
        this.f71634e = false;
        this.f71636g = -1.0d;
        this.f71637h = -1.0d;
        this.f71638i = 5;
        this.f71640k = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    private RectF m78791a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new RectF();
        }
        try {
            if (str.split("_").length == 4) {
                return new RectF(Integer.parseInt(r6[0]), Integer.parseInt(r6[1]), Integer.parseInt(r6[2]), Integer.parseInt(r6[3]));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new RectF();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC23137b m78792a(Context context, Bundle bundle, int i, boolean z) {
        AbstractC23137b abstractC23137b = null;
        try {
            Class<? extends AbstractC23137b> clsM78793a = m78793a(i, z);
            if (clsM78793a == null) {
                return null;
            }
            AbstractC23137b abstractC23137bNewInstance = clsM78793a.getConstructor(Context.class).newInstance(context);
            try {
                abstractC23137bNewInstance.mo78802a(context, bundle);
                return abstractC23137bNewInstance;
            } catch (Throwable th) {
                th = th;
                abstractC23137b = abstractC23137bNewInstance;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        th.printStackTrace();
        return abstractC23137b;
    }

    /* JADX INFO: renamed from: a */
    private static Class<? extends AbstractC23137b> m78793a(int i, boolean z) {
        if (i == 1) {
            return ViewOnClickListenerC23446a.class;
        }
        if (i == 2) {
            return z ? ViewOnClickListenerC23430a.class : C23402a.class;
        }
        if (i == 3) {
            return C23402a.class;
        }
        if (i == 4) {
            return C23138a.class;
        }
        if (i == 6) {
            return ViewOnClickListenerC23421a.class;
        }
        if (i != 9) {
            return null;
        }
        return ViewOnClickListenerC23448a.class;
    }

    /* JADX INFO: renamed from: l */
    private void m78794l() {
        try {
            int iNextInt = new Random().nextInt(320) + 100;
            int iNextInt2 = new Random().nextInt(640) + 100;
            int iNextInt3 = new Random().nextInt(320) + 100;
            int iNextInt4 = new Random().nextInt(640) + 100;
            this.f71630a.put("__DOWN_X__", iNextInt + "");
            this.f71630a.put("__DOWN_Y__", iNextInt2 + "");
            this.f71630a.put("__RAW_DOWN_X__", iNextInt3 + "");
            this.f71630a.put("__RAW_DOWN_Y__", iNextInt4 + "");
            this.f71630a.put("__UP_X__", (new Random().nextInt(100) + iNextInt) + "");
            this.f71630a.put("__UP_Y__", (new Random().nextInt(100) + iNextInt2) + "");
            this.f71630a.put("__WIDTH__", getWidth() + "");
            this.f71630a.put("__HEIGHT__", getHeight() + "");
            this.f71630a.put("__RAW_UP_X__", (iNextInt3 + new Random().nextInt(100)) + "");
            this.f71630a.put("__RAW_UP_Y__", (iNextInt4 + new Random().nextInt(100)) + "");
            this.f71630a.put("__CLICK_XY__", iNextInt + "_" + iNextInt2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78795a(int i, double d2, int i2) {
        this.f71638i = i2;
        this.f71636g = d2;
        C23172d c23172d = new C23172d(getContext());
        c23172d.setId(910401);
        mo78825n().addView(c23172d, mo78825n().getChildCount() <= 2 ? 0 : 2);
        mo78824m();
        c23172d.m79159a(i == 132);
        mo78804a(c23172d);
    }

    /* JADX INFO: renamed from: a */
    public void mo78796a(int i, int i2, double d2, int i3, int[] iArr, int i4, String str, String str2, int i5, double d3) {
    }

    /* JADX INFO: renamed from: a */
    public void m78797a(int i, e eVar) {
        if (this.f71639j != null) {
            return;
        }
        this.f71630a.put("__CLICK_AREA__", "6");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(99, 0);
        this.f71639j = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i);
        this.f71639j.setInterpolator(new LinearInterpolator());
        this.f71639j.addUpdateListener(new d(eVar));
        this.f71639j.start();
    }

    /* JADX INFO: renamed from: a */
    public void m78798a(int i, String str, String str2, double d2, int i2) {
        this.f71637h = d2;
        this.f71638i = i2;
        C23181m c23181m = new C23181m(getContext());
        c23181m.setId(910501);
        c23181m.m79253a(str, str2);
        mo78825n().addView(c23181m, mo78825n().getChildCount() <= 2 ? 0 : 2);
        mo78824m();
        c23181m.m79255b();
    }

    /* JADX INFO: renamed from: a */
    public void mo78799a(int i, String str, String str2, boolean z) {
        boolean z2;
        try {
            C23170b c23170b = new C23170b(getContext(), z);
            c23170b.setId(910301);
            String str3 = "点击此处";
            String str4 = !TextUtils.isEmpty(str) ? str : "点击此处";
            if ((i & 2) == 2) {
                if (TextUtils.isEmpty(str)) {
                    str4 = z ? "摇动手机" : "摇动或点击";
                }
                z2 = false;
            } else {
                z2 = true;
            }
            if ((i & 4) == 4) {
                if (TextUtils.isEmpty(str)) {
                    str4 = z ? "向上滑动" : "上滑或点击";
                }
                z2 = false;
            }
            if ((i & 32) == 32) {
                if (TextUtils.isEmpty(str)) {
                    str4 = i == 36 ? "滑动或点击" : "滑动";
                }
                z2 = false;
            }
            if ((i & 128) == 128) {
                if (!TextUtils.isEmpty(str)) {
                    str3 = str4;
                } else if (i == 132) {
                    str3 = "向上滑动或点击";
                }
                str4 = str3;
                z2 = false;
            }
            c23170b.setTitle(str4);
            c23170b.setSubTitle(str2);
            if (z) {
                c23170b.setBackgroundColor(0);
            } else {
                c23170b.setBackground(C23312c.m79973a(getContext(), Color.parseColor("#99000000"), MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, -1));
                mo78804a(c23170b);
            }
            mo78825n().addView(c23170b);
            c23170b.setVisibility(0);
            c23170b.setNeedWave(z2);
            post(new b(c23170b));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78800a(int i, String str, String str2, boolean z, double d2, int i2) {
        this.f71636g = d2;
        this.f71638i = i2;
        C23171c c23171c = new C23171c(getContext(), z);
        boolean z2 = i == 68;
        if (TextUtils.isEmpty(str)) {
            str = z2 ? "向上滑动或点击" : "点击此处";
        }
        c23171c.setTitle(str);
        if (!TextUtils.isEmpty(str2)) {
            c23171c.setSubTitle(str2);
        }
        c23171c.m79152a(z2);
        c23171c.setId(910701);
        mo78825n().addView(c23171c, mo78825n().getChildCount() > 2 ? 2 : 0);
        mo78824m();
    }

    /* JADX INFO: renamed from: a */
    public void m78801a(int i, boolean z, double d2, int i2) {
        this.f71637h = d2;
        this.f71636g = d2;
        this.f71638i = i2;
        C23179k c23179k = new C23179k(getContext(), z);
        c23179k.m79242a();
        c23179k.setId(910601);
        mo78825n().addView(c23179k);
        mo78824m();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo78802a(Context context, Bundle bundle);

    /* JADX INFO: renamed from: a */
    public void m78803a(MotionEvent motionEvent) {
        HashMap<String, String> map;
        String str;
        HashMap<String, String> map2;
        String str2;
        String str3;
        HashMap<String, String> map3;
        String str4;
        try {
            if (motionEvent.getAction() == 0) {
                RectF rectFM78791a = m78791a(this.f71630a.get("__BUTTON_AREA__"));
                if (rectFM78791a.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.f71630a.put("__DOWN_X__", ((int) (motionEvent.getX() - rectFM78791a.left)) + "");
                    map3 = this.f71630a;
                    str4 = ((int) (motionEvent.getY() - rectFM78791a.top)) + "";
                } else {
                    this.f71630a.put("__DOWN_X__", motionEvent.getX() + "");
                    map3 = this.f71630a;
                    str4 = motionEvent.getY() + "";
                }
                map3.put("__DOWN_Y__", str4);
                this.f71630a.put("__RAW_DOWN_X__", motionEvent.getRawX() + "");
                map2 = this.f71630a;
                str2 = motionEvent.getRawY() + "";
                str3 = "__RAW_DOWN_Y__";
            } else {
                if (motionEvent.getAction() != 1) {
                    return;
                }
                RectF rectFM78791a2 = m78791a(this.f71630a.get("__BUTTON_AREA__"));
                if (rectFM78791a2.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.f71630a.put("__UP_X__", ((int) (motionEvent.getX() - rectFM78791a2.left)) + "");
                    map = this.f71630a;
                    str = ((int) (motionEvent.getY() - rectFM78791a2.top)) + "";
                } else {
                    this.f71630a.put("__UP_X__", motionEvent.getX() + "");
                    map = this.f71630a;
                    str = motionEvent.getY() + "";
                }
                map.put("__UP_Y__", str);
                this.f71630a.put("__WIDTH__", getWidth() + "");
                this.f71630a.put("__HEIGHT__", getHeight() + "");
                this.f71630a.put("__RAW_UP_X__", motionEvent.getRawX() + "");
                this.f71630a.put("__RAW_UP_Y__", motionEvent.getRawY() + "");
                map2 = this.f71630a;
                str2 = motionEvent.getX() + "_" + motionEvent.getY();
                str3 = "__CLICK_XY__";
            }
            map2.put(str3, str2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo78804a(View view) {
    }

    /* JADX INFO: renamed from: a */
    public void m78805a(ViewGroup viewGroup, View view, boolean z, int i, boolean z2, double d2, int[] iArr, int i2, int i3, double d3) {
        m78806a(viewGroup, view, z, i, false, z2, d2, iArr, i2, i3, d3);
    }

    /* JADX INFO: renamed from: a */
    public void m78806a(ViewGroup viewGroup, View view, boolean z, int i, boolean z2, boolean z3, double d2, int[] iArr, int i2, int i3, double d3) {
        try {
            this.f71635f = i == 1 ? new C23327r(getContext(), d2, iArr, i3, d3) : new C23327r(getContext(), d2, iArr[0], d3);
            if (!z2 && !z) {
                view.setVisibility(0);
            }
            if (viewGroup == null) {
                addView(view);
            } else {
                viewGroup.addView(view);
            }
            postDelayed(new c(view), i2);
            if (z3) {
                return;
            }
            this.f71635f.m80192a((ImageView) view.findViewById(910101));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78807a(ImageView imageView) {
        setShakeSensor(imageView);
    }

    /* JADX INFO: renamed from: a */
    public void mo78808a(String str, String str2) {
    }

    /* JADX INFO: renamed from: a */
    public void mo78809a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
    }

    /* JADX INFO: renamed from: a */
    public void m78810a(boolean z, int i, int i2, boolean z2, boolean z3, double d2, int[] iArr, int i3, int i4, double d3) {
        try {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setId(910100);
            C23176h c23176h = new C23176h(getContext(), i2, z2, z3);
            c23176h.setId(910104);
            linearLayout.setVisibility(4);
            linearLayout.setGravity(17);
            linearLayout.addView(c23176h, new LinearLayout.LayoutParams(z ? 0 : -2, z ? 0 : -2));
            m78805a(mo78825n(), (View) linearLayout, z, i, false, d2, iArr, i3, i4, d3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78811a(boolean z, boolean z2, double d2, int i) {
        try {
            this.f71638i = i;
            this.f71636g = d2;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setId(910200);
            linearLayout.addView(new C23178j(getContext(), z, z2));
            mo78825n().addView(linearLayout);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00df, code lost:
    
        if (java.lang.Math.toDegrees(java.lang.Math.atan(java.lang.Math.abs(r2 / r5))) <= r16.f71638i) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0124, code lost:
    
        if (r7 <= r16.f71638i) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0142, code lost:
    
        if (java.lang.Math.toDegrees(java.lang.Math.atan(java.lang.Math.abs(r5 / r2))) <= r16.f71638i) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m78812a(int i, MotionEvent motionEvent) {
        int i2;
        float f;
        float fM80174h;
        float f2;
        float fM80169c;
        if (motionEvent.getAction() != 1 || ((this.f71636g == -1.0d && this.f71637h == -1.0d) || !mo78822j())) {
            return false;
        }
        String str = this.f71630a.get("__DOWN_X__");
        String str2 = this.f71630a.get("__DOWN_Y__");
        if (!TextUtils.isEmpty(str)) {
            f = Float.parseFloat(str) - motionEvent.getX();
            fM80174h = f / C23326q.m80161a().m80174h(getContext());
            if (this.f71637h == -1.0d || Math.abs(fM80174h) <= this.f71637h) {
                i2 = 0;
            } else if (f < 0.0f) {
                i2 = 8;
            } else if (f > 0.0f) {
                i2 = 4;
            }
            return false;
        }
        i2 = 0;
        f = 0.0f;
        fM80174h = 0.0f;
        if (TextUtils.isEmpty(str2)) {
            f2 = 0.0f;
            fM80169c = 0.0f;
        } else {
            f2 = Float.parseFloat(str2) - motionEvent.getY();
            fM80169c = f2 / C23326q.m80161a().m80169c(getContext());
            if (this.f71636g != -1.0d && Math.abs(fM80169c) > this.f71636g) {
                if (f2 < 0.0f) {
                    i2 += 2;
                } else if (f2 > 0.0f) {
                    i2++;
                }
            }
        }
        if (i == 16) {
            if (f > 0.0f) {
                if ((i2 & 4) == 4) {
                }
            }
            return false;
        }
        if (i != 32 && i != 33) {
            if (f2 > 0.0f) {
                if ((i2 & 1) == 1) {
                }
            }
            return false;
        }
        double degrees = ((i2 & 4) == 4 || (i2 & 8) == 8) ? Math.toDegrees(Math.atan(Math.abs(f2 / f))) : 360.0d;
        if (degrees > this.f71638i) {
            if ((i2 & 1) == 1 || (i2 & 2) == 2) {
                degrees = Math.toDegrees(Math.atan(Math.abs(f / f2)));
            }
        }
        if (this.f71636g >= 0.0d) {
            fM80174h = fM80169c;
        }
        this.f71640k = fM80174h;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo78813a(Bundle bundle);

    /* JADX INFO: renamed from: a */
    public boolean m78814a(C23168l.a aVar) {
        try {
            ViewGroup viewGroupMo78825n = mo78825n();
            if (viewGroupMo78825n == null) {
                return false;
            }
            C23175g c23175g = new C23175g(getContext());
            c23175g.setClickable(aVar.m79139f());
            c23175g.setMaxStage(3);
            c23175g.setDuration(aVar.m79134a());
            if (aVar.m79141h()) {
                c23175g.setResource(aVar.m79136c());
            } else {
                if (TextUtils.isEmpty(aVar.m79138e())) {
                    return false;
                }
                c23175g.setResource(aVar.m79138e());
            }
            viewGroupMo78825n.addView(c23175g, new ViewGroup.LayoutParams(-1, -1));
            mo78824m();
            c23175g.m79211e();
            c23175g.setItemClickListener(new a());
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m78815b(int i, double d2, int i2) {
        m78801a(i, false, d2, i2);
    }

    /* JADX INFO: renamed from: d */
    public View m78816d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(24.0f), C23326q.m80163b(13.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(10);
        layoutParams.setMargins(C23326q.m80163b(10.0f), C23326q.m80163b(23.0f), 0, 0);
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setBackground(C23312c.m79972a(getContext(), Integer.MIN_VALUE, 72));
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setText("反馈");
        textView.setId(920301);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m78803a(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public void m78817e() {
        try {
            ValueAnimator valueAnimator = this.f71639j;
            if (valueAnimator == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f71639j.cancel();
            }
            this.f71639j = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo78818f() {
    }

    /* JADX INFO: renamed from: g */
    public void m78819g() {
        this.f71632c = true;
    }

    public HashMap<String, String> getClickMap() {
        C23329t.m80216b(this.f71630a.toString());
        if (TextUtils.isEmpty(this.f71630a.get("__DOWN_X__"))) {
            m78794l();
        }
        return this.f71630a;
    }

    public abstract InterfaceC23412b getInterface();

    /* JADX INFO: renamed from: h */
    public boolean m78820h() {
        return this.f71632c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m78821i() {
        return this.f71633d;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo78822j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m78823k() {
        this.f71632c = false;
    }

    /* JADX INFO: renamed from: m */
    public void mo78824m() {
    }

    /* JADX INFO: renamed from: n */
    public ViewGroup mo78825n() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m78803a(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            ValueAnimator valueAnimator = this.f71639j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f71639j.pause();
            return;
        }
        ValueAnimator valueAnimator2 = this.f71639j;
        if (valueAnimator2 == null || !valueAnimator2.isPaused()) {
            return;
        }
        this.f71639j.resume();
    }

    public abstract <T extends InterfaceC23412b> void setInnerListener(T t);

    public void setShakeSensor(ImageView imageView) {
    }

    public void setShakeTrigger(boolean z) {
        this.f71633d = z;
    }

    public void setShowCloseBtnDelay(int i) {
    }

    public void setSlideTrigger(boolean z) {
        this.f71634e = z;
    }
}
