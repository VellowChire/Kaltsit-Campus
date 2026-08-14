package com.beizi.fusion;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.motion.widget.Key;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.model.AdSpacesBean;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.vn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6669vn {

    /* JADX INFO: renamed from: A */
    private long f26831A;

    /* JADX INFO: renamed from: D */
    private String f26834D;

    /* JADX INFO: renamed from: G */
    private AnimatorSet f26837G;

    /* JADX INFO: renamed from: H */
    private String f26838H;

    /* JADX INFO: renamed from: I */
    private boolean f26839I;

    /* JADX INFO: renamed from: K */
    private int f26841K;

    /* JADX INFO: renamed from: L */
    private Sensor f26842L;

    /* JADX INFO: renamed from: M */
    private float f26843M;

    /* JADX INFO: renamed from: P */
    private float f26846P;

    /* JADX INFO: renamed from: Q */
    private float f26847Q;

    /* JADX INFO: renamed from: R */
    private float f26848R;

    /* JADX INFO: renamed from: S */
    private float f26849S;

    /* JADX INFO: renamed from: T */
    private float f26850T;

    /* JADX INFO: renamed from: U */
    private float f26851U;

    /* JADX INFO: renamed from: V */
    private boolean f26852V;

    /* JADX INFO: renamed from: W */
    private boolean f26853W;

    /* JADX INFO: renamed from: X */
    private long f26854X;

    /* JADX INFO: renamed from: Y */
    private boolean f26855Y;

    /* JADX INFO: renamed from: Z */
    private double f26856Z;

    /* JADX INFO: renamed from: a */
    private Context f26857a;

    /* JADX INFO: renamed from: a0 */
    private double f26858a0;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.ShakeViewBean f26859b;

    /* JADX INFO: renamed from: b0 */
    private double f26860b0;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.ShakeViewBean f26861c;

    /* JADX INFO: renamed from: c0 */
    private int f26862c0;

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.AliaseShakeViewBean f26863d;

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.CoolShakeViewBean f26864e;

    /* JADX INFO: renamed from: f */
    private AdSpacesBean.BuyerBean.PercentPositionBean f26865f;

    /* JADX INFO: renamed from: l */
    private SensorManager f26871l;

    /* JADX INFO: renamed from: m */
    private Sensor f26872m;

    /* JADX INFO: renamed from: o */
    private float f26874o;

    /* JADX INFO: renamed from: p */
    private float f26875p;

    /* JADX INFO: renamed from: q */
    private float f26876q;

    /* JADX INFO: renamed from: s */
    private double f26878s;

    /* JADX INFO: renamed from: t */
    private double f26879t;

    /* JADX INFO: renamed from: u */
    private double f26880u;

    /* JADX INFO: renamed from: v */
    private int f26881v;

    /* JADX INFO: renamed from: w */
    private int f26882w;

    /* JADX INFO: renamed from: g */
    private double f26866g = 9.8d;

    /* JADX INFO: renamed from: h */
    private int f26867h = -100;

    /* JADX INFO: renamed from: i */
    private int f26868i = 0;

    /* JADX INFO: renamed from: j */
    private int f26869j = 1;

    /* JADX INFO: renamed from: k */
    private int f26870k = 2;

    /* JADX INFO: renamed from: n */
    private f f26873n = null;

    /* JADX INFO: renamed from: r */
    private int f26877r = 0;

    /* JADX INFO: renamed from: x */
    private int f26883x = 0;

    /* JADX INFO: renamed from: y */
    private int f26884y = 0;

    /* JADX INFO: renamed from: z */
    private boolean f26885z = true;

    /* JADX INFO: renamed from: B */
    private boolean f26832B = false;

    /* JADX INFO: renamed from: C */
    private boolean f26833C = false;

    /* JADX INFO: renamed from: E */
    private int f26835E = 80;

    /* JADX INFO: renamed from: F */
    private float f26836F = 30.0f;

    /* JADX INFO: renamed from: J */
    private final SensorEventListener f26840J = new e();

    /* JADX INFO: renamed from: N */
    private float f26844N = 1.0E-9f;

    /* JADX INFO: renamed from: O */
    private float[] f26845O = new float[3];

    /* JADX INFO: renamed from: com.beizi.fusion.vn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6669vn.this.m25075u();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f26887a;

        public b(ImageView imageView) {
            this.f26887a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                ImageView imageView = this.f26887a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements C6549rf.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f26889a;

        public c(ImageView imageView) {
            this.f26889a = imageView;
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                ImageView imageView = this.f26889a;
                if (imageView == null || bitmap == null) {
                    return;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                if (C6669vn.this.f26837G != null) {
                    C6669vn.this.f26837G.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vn$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements SensorEventListener {
        public e() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Sensor sensor;
            if (sensorEvent == null || (sensor = sensorEvent.sensor) == null) {
                return;
            }
            int type = sensor.getType();
            if (type == 1) {
                C6669vn.this.m25060b(sensorEvent);
            } else if (type == 4) {
                C6669vn.this.m25053a(sensorEvent);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vn$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo19097a();
    }

    public C6669vn(Context context, AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean, String str, String str2) {
        float f2 = -100;
        this.f26874o = f2;
        this.f26875p = f2;
        this.f26876q = f2;
        this.f26834D = null;
        this.f26839I = false;
        try {
            this.f26857a = context;
            this.f26859b = shakeViewBean;
            if (!TextUtils.isEmpty(str)) {
                this.f26834D = "beizi_cool_" + str;
            }
            AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBeanM25051a = m25051a(shakeViewBean.getOrderData(), str2);
            if (orderDataShakeViewBeanM25051a != null && orderDataShakeViewBeanM25051a.getShakeView() != null) {
                this.f26861c = orderDataShakeViewBeanM25051a.getShakeView();
            }
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f26859b;
            if (shakeViewBean2 != null) {
                this.f26864e = shakeViewBean2.getCoolShakeView();
                this.f26841K = shakeViewBean.getRegulatoryAngle();
                this.f26862c0 = this.f26859b.getIsUnidirection();
            }
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean3 = this.f26861c;
            if (shakeViewBean3 != null) {
                this.f26863d = shakeViewBean3.getAliaseShakeView();
                this.f26865f = this.f26861c.getPosition();
                List<String> imageURL = this.f26861c.getImageURL();
                if (imageURL != null && imageURL.size() > 0) {
                    this.f26838H = imageURL.get(0);
                }
                this.f26841K = this.f26861c.getRegulatoryAngle();
                this.f26862c0 = this.f26861c.getIsUnidirection();
            } else {
                AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean4 = this.f26859b;
                if (shakeViewBean4 != null) {
                    this.f26863d = shakeViewBean4.getAliaseShakeView();
                    this.f26865f = this.f26859b.getPosition();
                    List<String> imageURL2 = this.f26859b.getImageURL();
                    if (imageURL2 != null && imageURL2.size() > 0) {
                        this.f26838H = imageURL2.get(0);
                    }
                }
            }
            if (!m25064f()) {
                this.f26839I = false;
                return;
            }
            this.f26839I = true;
            m25072r();
            m25070o();
            m25096q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m25064f() {
        double shakeStartAmplitude;
        double shakeEndAmplitude;
        int shakeCount;
        AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f26861c;
        if (shakeViewBean != null) {
            shakeStartAmplitude = shakeViewBean.getShakeStartAmplitude();
            shakeEndAmplitude = this.f26861c.getShakeEndAmplitude();
            shakeCount = this.f26861c.getShakeCount();
        } else {
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f26859b;
            if (shakeViewBean2 != null) {
                shakeStartAmplitude = shakeViewBean2.getShakeStartAmplitude();
                shakeEndAmplitude = this.f26859b.getShakeEndAmplitude();
                shakeCount = this.f26859b.getShakeCount();
            } else {
                shakeStartAmplitude = 0.0d;
                shakeEndAmplitude = 0.0d;
                shakeCount = 0;
            }
        }
        return shakeStartAmplitude > 0.0d && shakeEndAmplitude > 0.0d && shakeCount > 0;
    }

    /* JADX INFO: renamed from: g */
    private boolean m25065g() {
        try {
            AdSpacesBean.BuyerBean.AliaseShakeViewBean aliaseShakeViewBean = this.f26863d;
            if (aliaseShakeViewBean != null && aliaseShakeViewBean.getPassivationTime() > 0) {
                if (this.f26863d.getShakeCount() > 0) {
                    return true;
                }
                if (this.f26863d.getRotatCount() > 0) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private boolean m25066h() {
        try {
            AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f26864e;
            if (coolShakeViewBean == null) {
                return false;
            }
            if (coolShakeViewBean.getShakeCount() > 0) {
                return true;
            }
            if (this.f26864e.getRotatCount() > 0) {
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m25067i() {
        try {
            if (this.f26864e == null || TextUtils.isEmpty(this.f26834D)) {
                return false;
            }
            long coolTime = this.f26864e.getCoolTime();
            long jLongValue = ((Long) AbstractC6584sm.m24513b(this.f26857a, this.f26834D, 0L)).longValue();
            if (jLongValue != 0) {
                if (System.currentTimeMillis() - jLongValue < coolTime) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m25068j() {
        try {
            AdSpacesBean.BuyerBean.CoolShakeViewBean coolShakeViewBean = this.f26864e;
            if (coolShakeViewBean == null) {
                return false;
            }
            return System.currentTimeMillis() - AbstractC6743wo.m25554e(this.f26857a) < coolShakeViewBean.getUserProtectTime();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m25069n() {
        try {
            SensorManager sensorManager = this.f26871l;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                this.f26842L = defaultSensor;
                if (defaultSensor != null) {
                    this.f26871l.registerListener(this.f26840J, defaultSensor, 1);
                } else {
                    this.f26852V = true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m25070o() {
        try {
            AbstractC6440nh.m23342a("ShakeUtil", "registerShakeListener");
            this.f26833C = true;
            m25071p();
            if (this.f26871l == null) {
                this.f26871l = (SensorManager) this.f26857a.getApplicationContext().getSystemService(o0O0o.o00OoO0o);
            }
            if (this.f26872m == null) {
                this.f26872m = this.f26871l.getDefaultSensor(1);
            }
            this.f26871l.registerListener(this.f26840J, this.f26872m, 2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m25071p() {
        this.f26883x = 0;
        this.f26884y = 0;
        float f2 = this.f26867h;
        this.f26874o = f2;
        this.f26875p = f2;
        this.f26876q = f2;
        this.f26877r = this.f26868i;
        this.f26846P = 0.0f;
        this.f26847Q = 0.0f;
        this.f26848R = 0.0f;
        this.f26849S = 0.0f;
        this.f26850T = 0.0f;
        this.f26851U = 0.0f;
        this.f26843M = 0.0f;
        this.f26853W = false;
        if (this.f26841K > 0) {
            this.f26852V = false;
        } else if (this.f26856Z > 0.0d) {
            this.f26852V = true;
        }
        this.f26855Y = false;
    }

    /* JADX INFO: renamed from: r */
    private void m25072r() {
        try {
            m25071p();
            if (!m25068j() && !m25067i()) {
                this.f26832B = false;
            } else if (m25066h()) {
                this.f26832B = true;
            } else {
                this.f26832B = false;
            }
            if (this.f26832B) {
                m25074t();
            } else if (m25065g()) {
                m25073s();
            } else {
                m25075u();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m25073s() {
        try {
            if (this.f26863d == null) {
                return;
            }
            AbstractC6440nh.m23342a("ShakeUtil", "setShakeSensitivityAliase");
            m25088c(this.f26863d.getShakeCount());
            m25090d(this.f26863d.getShakeStartAmplitude());
            m25087c(this.f26863d.getShakeEndAmplitude());
            m25084b(this.f26863d.getRotatAmplitude());
            m25085b(this.f26863d.getRotatCount());
            new Handler().postDelayed(new a(), m25077a(this.f26863d.getPassivationTime()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m25074t() {
        try {
            if (this.f26864e == null) {
                return;
            }
            AbstractC6440nh.m23342a("ShakeUtil", "setShakeSensitivityCool");
            m25088c(this.f26864e.getShakeCount());
            m25090d(this.f26864e.getShakeStartAmplitude());
            m25087c(this.f26864e.getShakeEndAmplitude());
            m25084b(this.f26864e.getRotatAmplitude());
            m25085b(this.f26864e.getRotatCount());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m25075u() {
        try {
            AbstractC6440nh.m23342a("ShakeUtil", "setShakeSensitivityNormal");
            m25071p();
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean = this.f26861c;
            if (shakeViewBean != null) {
                m25088c(shakeViewBean.getShakeCount());
                m25090d(this.f26861c.getShakeStartAmplitude());
                m25087c(this.f26861c.getShakeEndAmplitude());
                m25084b(this.f26861c.getRotatAmplitude());
                m25085b(this.f26861c.getRotatCount());
                return;
            }
            AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean2 = this.f26859b;
            if (shakeViewBean2 != null) {
                m25088c(shakeViewBean2.getShakeCount());
                m25090d(this.f26859b.getShakeStartAmplitude());
                m25087c(this.f26859b.getShakeEndAmplitude());
                m25084b(this.f26859b.getRotatAmplitude());
                m25085b(this.f26859b.getRotatCount());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m25076v() {
        try {
            AbstractC6440nh.m23342a("ShakeUtil", "unRegisterShakeListener");
            this.f26833C = false;
            SensorManager sensorManager = this.f26871l;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.f26840J);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m25086c() {
        return this.f26838H;
    }

    /* JADX INFO: renamed from: d */
    public void m25091d(ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                if (this.f26857a != null && this.f26839I) {
                    ImageView imageView = new ImageView(this.f26857a);
                    imageView.setVisibility(0);
                    imageView.setImageResource(C5985R.mipmap.beizi_interaction_icon_shake);
                    if (!TextUtils.isEmpty(this.f26838H)) {
                        C6549rf.m24132a(this.f26857a).m24140b(this.f26838H, new b(imageView));
                    }
                    int[] iArrM25063c = m25063c(viewGroup);
                    if (viewGroup instanceof RelativeLayout) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        int i = iArrM25063c[0];
                        if (i > 0) {
                            layoutParams.width = i;
                        }
                        int i2 = iArrM25063c[1];
                        if (i2 > 0) {
                            layoutParams.height = i2;
                        }
                        layoutParams.leftMargin = iArrM25063c[2];
                        layoutParams.topMargin = iArrM25063c[3];
                        layoutParams.addRule(17);
                        viewGroup.addView(imageView, layoutParams);
                    } else if (viewGroup instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 17);
                        int i3 = iArrM25063c[0];
                        if (i3 > 0) {
                            layoutParams2.width = i3;
                        }
                        int i4 = iArrM25063c[1];
                        if (i4 > 0) {
                            layoutParams2.height = i4;
                        }
                        layoutParams2.leftMargin = iArrM25063c[2];
                        layoutParams2.topMargin = iArrM25063c[3];
                        viewGroup.addView(imageView, layoutParams2);
                    } else if (viewGroup instanceof LinearLayout) {
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2, 17.0f);
                        int i5 = iArrM25063c[0];
                        if (i5 > 0) {
                            layoutParams3.width = i5;
                        }
                        int i6 = iArrM25063c[1];
                        if (i6 > 0) {
                            layoutParams3.height = i6;
                        }
                        layoutParams3.leftMargin = iArrM25063c[2];
                        layoutParams3.topMargin = iArrM25063c[3];
                        viewGroup.addView(imageView, layoutParams3);
                    } else {
                        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, -2);
                        int i7 = iArrM25063c[0];
                        if (i7 > 0) {
                            layoutParams4.width = i7;
                        }
                        int i8 = iArrM25063c[1];
                        if (i8 > 0) {
                            layoutParams4.height = i8;
                        }
                        viewGroup.addView(imageView, layoutParams4);
                    }
                    m25081a(imageView);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public double m25092e() {
        return this.f26860b0;
    }

    /* JADX INFO: renamed from: k */
    public void m25093k() {
        try {
            m25076v();
            this.f26859b = null;
            this.f26861c = null;
            this.f26864e = null;
            this.f26863d = null;
            this.f26865f = null;
            this.f26857a = null;
            this.f26871l = null;
            this.f26872m = null;
            this.f26873n = null;
            AnimatorSet animatorSet = this.f26837G;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            this.f26837G = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m25094l() {
        try {
            this.f26885z = false;
            m25076v();
            m25071p();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m25095m() {
        try {
            if (!this.f26833C && this.f26839I) {
                this.f26885z = true;
                m25072r();
                m25070o();
                m25096q();
                m25079a(this.f26856Z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: q */
    public void m25096q() {
        if (this.f26841K > 0) {
            m25069n();
        } else {
            this.f26852V = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016c A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0036, B:16:0x0041, B:18:0x0047, B:21:0x004e, B:23:0x0069, B:24:0x006f, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171 A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0036, B:16:0x0041, B:18:0x0047, B:21:0x004e, B:23:0x0069, B:24:0x006f, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x0010 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] m25063c(ViewGroup viewGroup) {
        int i;
        int iM21113a;
        int iM21113a2;
        int[] iArr = new int[4];
        if (viewGroup != null) {
            try {
                AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean = this.f26865f;
                if (percentPositionBean != null) {
                    String centerX = percentPositionBean.getCenterX();
                    String centerY = this.f26865f.getCenterY();
                    String width = this.f26865f.getWidth();
                    String height = this.f26865f.getHeight();
                    if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                        centerX = "10";
                    }
                    if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
                        centerY = "10";
                    }
                    viewGroup.measure(0, 0);
                    int iM21116b = AbstractC6181eq.m21116b(this.f26857a, viewGroup.getMeasuredWidth());
                    int iM21116b2 = AbstractC6181eq.m21116b(this.f26857a, viewGroup.getMeasuredHeight());
                    if (iM21116b <= 0) {
                        iM21116b = AbstractC6743wo.m25559j(this.f26857a);
                    }
                    AbstractC6440nh.m23342a("ShakeUtil", "position containerWidth:" + iM21116b + ";containerHeight:" + iM21116b2 + ";" + viewGroup.getLayoutParams().width + ";" + viewGroup.getLayoutParams().height);
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = "20";
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "20";
                    }
                    int i2 = centerX.endsWith("%") ? (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * iM21116b) / 100 : !TextUtils.isEmpty(centerX) ? Integer.parseInt(centerX) : 0;
                    int i3 = centerY.endsWith("%") ? (iM21116b2 * Integer.parseInt(centerY.substring(0, centerY.indexOf("%")))) / 100 : !TextUtils.isEmpty(centerY) ? Integer.parseInt(centerY) : 0;
                    int i4 = 20;
                    int i5 = width.endsWith("%") ? (iM21116b * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100 : !TextUtils.isEmpty(width) ? Integer.parseInt(width) : 20;
                    if (!height.endsWith("%")) {
                        if (!TextUtils.isEmpty(width)) {
                            i = Integer.parseInt(height);
                        }
                        int iM21113a3 = AbstractC6181eq.m21113a(this.f26857a, i5);
                        int iM21113a4 = AbstractC6181eq.m21113a(this.f26857a, i4);
                        iM21113a = AbstractC6181eq.m21113a(this.f26857a, i2);
                        iM21113a2 = AbstractC6181eq.m21113a(this.f26857a, i3);
                        iArr[0] = iM21113a3;
                        iArr[1] = iM21113a4;
                        if (iM21113a > 0) {
                            iArr[2] = iM21113a;
                        }
                        if (iM21113a2 > 0) {
                            iArr[3] = iM21113a2;
                        }
                        AbstractC6440nh.m23342a("ShakeUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                        return iArr;
                    }
                    i = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i5) / 100;
                    i4 = i;
                    int iM21113a32 = AbstractC6181eq.m21113a(this.f26857a, i5);
                    int iM21113a42 = AbstractC6181eq.m21113a(this.f26857a, i4);
                    iM21113a = AbstractC6181eq.m21113a(this.f26857a, i2);
                    iM21113a2 = AbstractC6181eq.m21113a(this.f26857a, i3);
                    iArr[0] = iM21113a32;
                    iArr[1] = iM21113a42;
                    if (iM21113a > 0) {
                    }
                    if (iM21113a2 > 0) {
                    }
                    AbstractC6440nh.m23342a("ShakeUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                    return iArr;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return iArr;
            }
        }
        int iM21113a5 = AbstractC6181eq.m21113a(this.f26857a, 20.0f);
        int iM21113a6 = AbstractC6181eq.m21113a(this.f26857a, 10.0f);
        iArr[0] = iM21113a5;
        iArr[1] = iM21113a5;
        iArr[2] = iM21113a6;
        iArr[3] = iM21113a6;
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public void m25082a(AdSpacesBean.BuyerBean.ShakeViewBean shakeViewBean) {
        this.f26859b = shakeViewBean;
    }

    /* JADX INFO: renamed from: b */
    public void m25084b(double d2) {
        this.f26880u = d2;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataShakeViewBean m25051a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataShakeViewBean orderDataShakeViewBean = (AdSpacesBean.BuyerBean.OrderDataShakeViewBean) it.next();
                List<String> orderList = orderDataShakeViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataShakeViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m25085b(int i) {
        this.f26882w = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25060b(SensorEvent sensorEvent) {
        float[] fArr;
        try {
            if (System.currentTimeMillis() - this.f26831A >= 100 && sensorEvent != null && this.f26885z && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
                this.f26831A = System.currentTimeMillis();
                float f2 = fArr[0];
                float f3 = fArr[1];
                float f4 = fArr[2];
                double dM25050a = m25050a(f2, f3, f4);
                if (dM25050a > this.f26878s) {
                    double dM25057b = m25057b(f2, f3, f4);
                    if (this.f26858a0 < dM25057b) {
                        this.f26858a0 = dM25057b;
                    }
                    this.f26877r = this.f26869j;
                }
                if (dM25050a <= this.f26879t && this.f26877r == this.f26869j) {
                    this.f26877r = this.f26870k;
                    this.f26883x++;
                }
                int i = this.f26881v;
                if (i <= 0 || this.f26883x < i) {
                    return;
                }
                this.f26853W = true;
                AbstractC6440nh.m23345d("ShakeUtil", " current: " + String.format("%.4f", Double.valueOf(dM25050a)) + ", execute: " + this.f26883x + ", count: " + this.f26881v + "_" + this.f26882w + ", shake: " + this.f26878s + "_" + this.f26879t);
                if (this.f26853W && this.f26852V) {
                    m25059b();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public View m25078a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                if (this.f26857a != null && this.f26839I) {
                    ImageView imageView = new ImageView(this.f26857a);
                    imageView.setVisibility(0);
                    imageView.setImageResource(C5985R.drawable.beizi_icon_shake_native);
                    if (!TextUtils.isEmpty(this.f26838H)) {
                        C6549rf.m24132a(this.f26857a).m24140b(this.f26838H, new c(imageView));
                    }
                    int[] iArrM25062b = m25062b(viewGroup);
                    if (viewGroup instanceof RelativeLayout) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        int i = iArrM25062b[0];
                        if (i > 0) {
                            layoutParams.width = i;
                        }
                        int i2 = iArrM25062b[1];
                        if (i2 > 0) {
                            layoutParams.height = i2;
                        }
                        layoutParams.leftMargin = iArrM25062b[2];
                        layoutParams.topMargin = iArrM25062b[3];
                        layoutParams.addRule(83);
                        viewGroup.addView(imageView, layoutParams);
                        return imageView;
                    }
                    if (viewGroup instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 83);
                        int i3 = iArrM25062b[0];
                        if (i3 > 0) {
                            layoutParams2.width = i3;
                        }
                        int i4 = iArrM25062b[1];
                        if (i4 > 0) {
                            layoutParams2.height = i4;
                        }
                        viewGroup.addView(imageView, layoutParams2);
                        return imageView;
                    }
                    if (viewGroup instanceof LinearLayout) {
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2, 83.0f);
                        int i5 = iArrM25062b[0];
                        if (i5 > 0) {
                            layoutParams3.width = i5;
                        }
                        int i6 = iArrM25062b[1];
                        if (i6 > 0) {
                            layoutParams3.height = i6;
                        }
                        layoutParams3.leftMargin = iArrM25062b[2];
                        layoutParams3.topMargin = iArrM25062b[3];
                        viewGroup.addView(imageView, layoutParams3);
                        return imageView;
                    }
                    ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, -2);
                    int i7 = iArrM25062b[0];
                    if (i7 > 0) {
                        layoutParams4.width = i7;
                    }
                    int i8 = iArrM25062b[1];
                    if (i8 > 0) {
                        layoutParams4.height = i8;
                    }
                    viewGroup.addView(imageView, layoutParams4);
                    return imageView;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m25059b() {
        try {
            try {
                if (this.f26873n != null && this.f26885z && !this.f26855Y) {
                    this.f26855Y = true;
                    AbstractC6440nh.m23342a("ShakeUtil", "callBackResult");
                    m25094l();
                    if (!this.f26832B && !TextUtils.isEmpty(this.f26834D)) {
                        AbstractC6584sm.m24517d(this.f26857a, this.f26834D, Long.valueOf(System.currentTimeMillis()));
                    }
                    this.f26873n.mo19097a();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0186 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0034, B:16:0x003f, B:18:0x0045, B:21:0x004c, B:23:0x0052, B:26:0x005a, B:28:0x0060, B:31:0x0068, B:33:0x0083, B:34:0x0089, B:37:0x00c5, B:40:0x00cc, B:42:0x00d2, B:45:0x00d9, B:47:0x00df, B:52:0x00fb, B:54:0x0101, B:59:0x011d, B:61:0x0125, B:66:0x0141, B:68:0x0147, B:73:0x0163, B:75:0x0186, B:77:0x018b, B:78:0x018e, B:70:0x0158, B:72:0x015e, B:62:0x0135, B:64:0x013b, B:55:0x0111, B:57:0x0117, B:48:0x00ef, B:50:0x00f5, B:80:0x01d2), top: B:84:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018b A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0034, B:16:0x003f, B:18:0x0045, B:21:0x004c, B:23:0x0052, B:26:0x005a, B:28:0x0060, B:31:0x0068, B:33:0x0083, B:34:0x0089, B:37:0x00c5, B:40:0x00cc, B:42:0x00d2, B:45:0x00d9, B:47:0x00df, B:52:0x00fb, B:54:0x0101, B:59:0x011d, B:61:0x0125, B:66:0x0141, B:68:0x0147, B:73:0x0163, B:75:0x0186, B:77:0x018b, B:78:0x018e, B:70:0x0158, B:72:0x015e, B:62:0x0135, B:64:0x013b, B:55:0x0111, B:57:0x0117, B:48:0x00ef, B:50:0x00f5, B:80:0x01d2), top: B:84:0x0010 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] m25062b(ViewGroup viewGroup) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM21113a;
        int iM21113a2;
        int[] iArr = new int[4];
        if (viewGroup != null) {
            try {
                AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean = this.f26865f;
                if (percentPositionBean != null) {
                    String centerX = percentPositionBean.getCenterX();
                    String centerY = this.f26865f.getCenterY();
                    String width = this.f26865f.getWidth();
                    String height = this.f26865f.getHeight();
                    if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                        centerX = "0";
                    }
                    if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
                        centerY = "0";
                    }
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = "120";
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "36";
                    }
                    viewGroup.measure(0, 0);
                    int iM21116b = AbstractC6181eq.m21116b(this.f26857a, viewGroup.getMeasuredWidth());
                    int iM21116b2 = AbstractC6181eq.m21116b(this.f26857a, viewGroup.getMeasuredHeight());
                    if (iM21116b <= 0) {
                        iM21116b = AbstractC6743wo.m25559j(this.f26857a);
                    }
                    AbstractC6440nh.m23342a("ShakeUtil", "position containerWidth:" + iM21116b + ";containerHeight:" + iM21116b2 + ";" + viewGroup.getLayoutParams().width + ";" + viewGroup.getLayoutParams().height);
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = "20";
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "20";
                    }
                    if (centerX.endsWith("%")) {
                        i = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * iM21116b) / 100;
                    } else {
                        i = !TextUtils.isEmpty(centerX) ? Integer.parseInt(centerX) : 0;
                    }
                    if (centerY.endsWith("%")) {
                        i2 = (iM21116b2 * Integer.parseInt(centerY.substring(0, centerY.indexOf("%")))) / 100;
                    } else {
                        i2 = !TextUtils.isEmpty(centerY) ? Integer.parseInt(centerY) : 0;
                    }
                    int i5 = 20;
                    if (width.endsWith("%")) {
                        i3 = (iM21116b * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100;
                    } else {
                        i3 = !TextUtils.isEmpty(width) ? Integer.parseInt(width) : 20;
                    }
                    if (height.endsWith("%")) {
                        i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                    } else {
                        if (!TextUtils.isEmpty(width)) {
                            i4 = Integer.parseInt(height);
                        }
                        int iM21113a3 = AbstractC6181eq.m21113a(this.f26857a, i3);
                        int iM21113a4 = AbstractC6181eq.m21113a(this.f26857a, i5);
                        iM21113a = AbstractC6181eq.m21113a(this.f26857a, i);
                        iM21113a2 = AbstractC6181eq.m21113a(this.f26857a, i2);
                        iArr[0] = iM21113a3;
                        iArr[1] = iM21113a4;
                        if (iM21113a > 0) {
                            iArr[2] = iM21113a;
                        }
                        if (iM21113a2 > 0) {
                            iArr[3] = iM21113a2;
                        }
                        AbstractC6440nh.m23342a("ShakeUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                        return iArr;
                    }
                    i5 = i4;
                    int iM21113a32 = AbstractC6181eq.m21113a(this.f26857a, i3);
                    int iM21113a42 = AbstractC6181eq.m21113a(this.f26857a, i5);
                    iM21113a = AbstractC6181eq.m21113a(this.f26857a, i);
                    iM21113a2 = AbstractC6181eq.m21113a(this.f26857a, i2);
                    iArr[0] = iM21113a32;
                    iArr[1] = iM21113a42;
                    if (iM21113a > 0) {
                    }
                    if (iM21113a2 > 0) {
                    }
                    AbstractC6440nh.m23342a("ShakeUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                    return iArr;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return iArr;
            }
        }
        int iM21113a5 = AbstractC6181eq.m21113a(this.f26857a, 120.0f);
        int iM21113a6 = AbstractC6181eq.m21113a(this.f26857a, 36.0f);
        iArr[0] = iM21113a5;
        iArr[1] = iM21113a6;
        iArr[2] = 0;
        iArr[3] = 0;
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public void m25090d(double d2) {
        this.f26878s = d2;
    }

    /* JADX INFO: renamed from: d */
    public double m25089d() {
        try {
            double d2 = this.f26858a0;
            if (d2 > 0.0d) {
                this.f26858a0 = d2 / this.f26866g;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return this.f26858a0;
    }

    /* JADX INFO: renamed from: a */
    public void m25081a(ImageView imageView) {
        try {
            ArrayList arrayList = new ArrayList();
            m25054a(imageView, arrayList, Key.ROTATION, 0.0f, this.f26836F);
            m25054a(imageView, arrayList, Key.ROTATION, this.f26836F, 0.0f);
            m25054a(imageView, arrayList, Key.ROTATION, 0.0f, -this.f26836F);
            m25054a(imageView, arrayList, Key.ROTATION, -this.f26836F, 0.0f);
            if (arrayList.size() > 0) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f26837G = animatorSet;
                animatorSet.addListener(new d());
                this.f26837G.playSequentially(arrayList);
                this.f26837G.start();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25054a(ImageView imageView, List list, String str, float f2, float f3) {
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, str, f2, f3);
            objectAnimatorOfFloat.setDuration(this.f26835E);
            list.add(objectAnimatorOfFloat);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m25077a(int i) {
        return (int) ((Math.random() * ((double) i)) + 1.0d);
    }

    /* JADX INFO: renamed from: a */
    public void m25083a(f fVar) {
        this.f26873n = fVar;
    }

    /* JADX INFO: renamed from: a */
    private double m25050a(float f2, float f3, float f4) {
        try {
            return Math.sqrt(Math.pow(((double) f2) / this.f26866g, 2.0d) + Math.pow(((double) f3) / this.f26866g, 2.0d) + Math.pow(((double) f4) / this.f26866g, 2.0d));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25079a(double d2) {
        if (this.f26841K > 0) {
            return;
        }
        this.f26856Z = d2;
        m25069n();
        this.f26852V = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25053a(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            try {
                if (!this.f26855Y && System.currentTimeMillis() - this.f26854X >= 50) {
                    Sensor sensor = sensorEvent.sensor;
                    float[] fArr = sensorEvent.values;
                    int type = sensor.getType();
                    if (fArr != null && type == 4) {
                        this.f26854X = System.currentTimeMillis();
                        float f2 = this.f26843M;
                        if (f2 != 0.0f) {
                            float f3 = fArr[0];
                            float f4 = fArr[1];
                            float f5 = fArr[2];
                            float f6 = (sensorEvent.timestamp - f2) * this.f26844N;
                            float[] fArr2 = this.f26845O;
                            fArr2[0] = (float) (((double) fArr2[0]) + Math.toDegrees(f3 * f6));
                            float[] fArr3 = this.f26845O;
                            fArr3[1] = (float) (((double) fArr3[1]) + Math.toDegrees(f4 * f6));
                            float[] fArr4 = this.f26845O;
                            fArr4[2] = (float) (((double) fArr4[2]) + Math.toDegrees(f5 * f6));
                            float[] fArr5 = this.f26845O;
                            float f7 = fArr5[0];
                            if (f7 > 0.0f) {
                                if (f7 > this.f26849S) {
                                    this.f26849S = f7;
                                }
                            } else if (f7 < this.f26846P) {
                                this.f26846P = f7;
                            }
                            float f8 = fArr5[1];
                            if (f8 > 0.0f) {
                                if (f8 > this.f26850T) {
                                    this.f26850T = f8;
                                }
                            } else if (f8 < this.f26847Q) {
                                this.f26847Q = f8;
                            }
                            float f9 = fArr5[2];
                            if (f9 > 0.0f) {
                                if (f9 > this.f26851U) {
                                    this.f26851U = f9;
                                }
                            } else if (f9 < this.f26848R) {
                                this.f26848R = f9;
                            }
                            double dMax = Math.max(Math.abs(f7), Math.max(Math.abs(this.f26845O[1]), Math.abs(this.f26845O[2])));
                            if (this.f26860b0 < dMax) {
                                this.f26860b0 = dMax;
                            }
                            if (this.f26841K > 0) {
                                m25052a();
                                if (this.f26853W && this.f26852V) {
                                    m25059b();
                                }
                            }
                        }
                        this.f26843M = sensorEvent.timestamp;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25087c(double d2) {
        this.f26879t = d2;
    }

    /* JADX INFO: renamed from: c */
    public void m25088c(int i) {
        this.f26881v = i;
    }

    /* JADX INFO: renamed from: a */
    private void m25052a() {
        if (this.f26862c0 == 0) {
            if ((Math.abs(this.f26846P) <= this.f26841K || Math.abs(this.f26849S) <= this.f26841K) && ((Math.abs(this.f26847Q) <= this.f26841K || Math.abs(this.f26850T) <= this.f26841K) && (Math.abs(this.f26848R) <= this.f26841K || Math.abs(this.f26851U) <= this.f26841K))) {
                return;
            }
            AbstractC6440nh.m23342a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f26846P)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f26849S)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f26847Q)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f26850T)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f26848R)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f26851U)));
            this.f26852V = true;
            return;
        }
        if (Math.abs(this.f26846P) > this.f26841K || Math.abs(this.f26849S) > this.f26841K || Math.abs(this.f26847Q) > this.f26841K || Math.abs(this.f26850T) > this.f26841K || Math.abs(this.f26848R) > this.f26841K || Math.abs(this.f26851U) > this.f26841K) {
            AbstractC6440nh.m23342a("ShakeUtil", "rotate  xMin: " + String.format("%.4f", Float.valueOf(this.f26846P)) + ",xMax: " + String.format("%.4f", Float.valueOf(this.f26849S)) + ",yMin: " + String.format("%.4f", Float.valueOf(this.f26847Q)) + ",yMax: " + String.format("%.4f", Float.valueOf(this.f26850T)) + ",zMin: " + String.format("%.4f", Float.valueOf(this.f26848R)) + ",zMax: " + String.format("%.4f", Float.valueOf(this.f26851U)));
            this.f26852V = true;
        }
    }

    /* JADX INFO: renamed from: b */
    private double m25057b(float f2, float f3, float f4) {
        return Math.sqrt(Math.pow(f2, 2.0d) + Math.pow(f3, 2.0d) + Math.pow(f4, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    public void m25080a(double d2, double d3) {
        if (this.f26864e != null) {
            return;
        }
        this.f26878s = d2;
        this.f26879t = d3;
        this.f26883x = 0;
        this.f26884y = 0;
        float f2 = this.f26867h;
        this.f26874o = f2;
        this.f26875p = f2;
        this.f26876q = f2;
        this.f26877r = this.f26868i;
        this.f26846P = 0.0f;
        this.f26847Q = 0.0f;
        this.f26848R = 0.0f;
        this.f26849S = 0.0f;
        this.f26850T = 0.0f;
        this.f26851U = 0.0f;
        this.f26843M = 0.0f;
    }
}
