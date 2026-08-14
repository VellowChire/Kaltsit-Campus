package com.byazt.p726vr;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p374fr.C7870a;
import com.byazt.p374fr.C7871vf;
import com.byazt.p427hz.C8194t;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p605qh.C9579a;
import com.byazt.p605qh.C9580vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11192a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 6, 1353})
public class UpieImageView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f47020a;

    /* JADX INFO: renamed from: dt */
    public String f47021dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC10361vf f47022fo;

    /* JADX INFO: renamed from: g */
    public int f47023g;

    /* JADX INFO: renamed from: i */
    public Bitmap f47024i;

    /* JADX INFO: renamed from: mj */
    public final Map<String, Integer> f47025mj;

    /* JADX INFO: renamed from: t */
    public volatile LottieAnimationView f47026t;

    /* JADX INFO: renamed from: vf */
    public final Context f47027vf;

    /* JADX INFO: renamed from: w */
    public final Map<String, Bitmap> f47028w;

    /* JADX INFO: renamed from: y */
    public int f47029y;

    /* JADX INFO: renamed from: z */
    public long f47030z;

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ int m50582t(UpieImageView upieImageView) {
        int i = upieImageView.f47023g;
        upieImageView.f47023g = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ int m50598y(UpieImageView upieImageView) {
        int i = upieImageView.f47029y;
        upieImageView.f47029y = i + 1;
        return i;
    }

    public UpieImageView(Context context, C7871vf c7871vf, InterfaceC8191a interfaceC8191a, InterfaceC10361vf interfaceC10361vf) {
        super(context);
        this.f47028w = new HashMap();
        this.f47025mj = new HashMap();
        this.f47029y = 0;
        this.f47023g = 0;
        this.f47027vf = context;
        this.f47022fo = interfaceC10361vf;
        m50599vf(c7871vf, interfaceC8191a, interfaceC10361vf);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m50599vf(final C7871vf c7871vf, InterfaceC8191a interfaceC8191a, InterfaceC10361vf interfaceC10361vf) {
        if (c7871vf == null) {
            return;
        }
        try {
            if (this.f47026t != null) {
                return;
            }
            this.f47022fo = interfaceC10361vf;
            final String strM34722t = c7871vf.m34722t();
            String strM34723vf = c7871vf.m34723vf();
            if (!TextUtils.isEmpty(strM34723vf)) {
                this.f47026t = new LottieAnimationView(this.f47027vf);
                this.f47026t.setVideoStats(interfaceC8191a);
                this.f47026t.setRepeatCount(-1);
                this.f47026t.setRepeatMode(1);
                this.f47026t.setClickable(false);
                this.f47026t.setImageAssetDelegate(new InterfaceC8302dt() { // from class: com.byazt.vr.UpieImageView.1
                    @Override // com.byazt.p433if.InterfaceC8302dt
                    /* JADX INFO: renamed from: vf */
                    public Bitmap mo30619vf(C8304g c8304g) {
                        if (c8304g != null) {
                            String strM37956ju = c8304g.m37956ju();
                            if (!TextUtils.isEmpty(strM37956ju)) {
                                if (strM37956ju.startsWith("${") && strM37956ju.endsWith(C3781i.f5608d)) {
                                    strM37956ju = C9580vf.m45927vf(strM37956ju, c7871vf.m34721mj());
                                    if (TextUtils.isEmpty(strM37956ju)) {
                                        return null;
                                    }
                                    if (TextUtils.equals(strM34722t, strM37956ju)) {
                                        Bitmap bitmap = UpieImageView.this.f47024i;
                                        if (bitmap != null && (bitmap.getWidth() != c8304g.m37962vf() || bitmap.getHeight() != c8304g.m37950a())) {
                                            UpieImageView.this.f47024i = Bitmap.createScaledBitmap(bitmap, c8304g.m37962vf(), c8304g.m37950a(), false);
                                        }
                                        return UpieImageView.this.f47024i;
                                    }
                                }
                                Bitmap bitmap2 = (Bitmap) UpieImageView.this.f47028w.get(strM37956ju);
                                if (bitmap2 != null) {
                                    return bitmap2;
                                }
                                UpieImageView.this.m50595vf(strM37956ju, c8304g.m37962vf(), c8304g.m37950a());
                            }
                        }
                        return null;
                    }
                });
                this.f47026t.setTextDelegate(new C8300c(this.f47026t) { // from class: com.byazt.vr.UpieImageView.2
                    @Override // com.byazt.p433if.C8300c
                    /* JADX INFO: renamed from: vf */
                    public String mo30647vf(String str) {
                        return C9580vf.m45927vf(str, c7871vf.m34721mj());
                    }
                });
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            ImageView imageView = new ImageView(this.f47027vf);
            this.f47020a = imageView;
            addView(imageView, layoutParams);
            if (this.f47026t != null) {
                addView(this.f47026t, layoutParams);
            }
            this.f47030z = SystemClock.elapsedRealtime();
            m50594vf(strM34723vf);
            m50576a(strM34722t);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50594vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            m50585vf(10000, "lottieJsonUrl为空");
        } else {
            C9579a.m45925t(new Runnable() { // from class: com.byazt.vr.UpieImageView.3
                @Override // java.lang.Runnable
                public void run() {
                    String strM34705vf = C7870a.m34700vf().m34705vf(str);
                    if (!TextUtils.isEmpty(strM34705vf)) {
                        UpieImageView.this.m50596vf(strM34705vf, str);
                    } else {
                        C7870a.m34700vf().m34708vf(str, new C7870a.vf<String>() { // from class: com.byazt.vr.UpieImageView.3.1
                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public void mo34710vf(String str2) {
                                C8826qa.m41136vf("UpieImageView", "--==-- lottie jsonStr ok");
                                RunnableC103553 runnableC103553 = RunnableC103553.this;
                                UpieImageView.this.m50596vf(str2, str);
                            }

                            @Override // com.byazt.p374fr.C7870a.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo34709vf(int i, String str2) {
                                C8826qa.m41136vf("UpieImageView", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    UpieImageView.this.m50585vf(i, str2);
                                    return;
                                }
                                UpieImageView.m50582t(UpieImageView.this);
                                if (UpieImageView.this.f47023g > 3) {
                                    UpieImageView.this.m50585vf(i, str2);
                                } else {
                                    RunnableC103553 runnableC103553 = RunnableC103553.this;
                                    UpieImageView.this.m50594vf(str);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50576a(final String str) {
        if (TextUtils.isEmpty(str)) {
            new C8194t(60008, 10002, "广告主图url为空");
        } else {
            C7870a.m34700vf().m34703a(str, new C7870a.vf<Bitmap>() { // from class: com.byazt.vr.UpieImageView.4
                @Override // com.byazt.p374fr.C7870a.vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo34710vf(Bitmap bitmap) {
                    UpieImageView.this.f47024i = bitmap;
                    final Bitmap bitmapM54927vf = C11192a.m54927vf(UpieImageView.this.f47027vf, UpieImageView.this.f47024i, 25);
                    C9579a.m45924a(new Runnable() { // from class: com.byazt.vr.UpieImageView.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (UpieImageView.this.f47026t != null) {
                                UpieImageView.this.f47026t.invalidate();
                            }
                            UpieImageView.this.f47020a.setImageBitmap(UpieImageView.this.f47024i);
                            UpieImageView.this.f47020a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            if (bitmapM54927vf != null) {
                                UpieImageView.this.f47020a.setBackground(new BitmapDrawable(bitmapM54927vf));
                            }
                        }
                    });
                }

                @Override // com.byazt.p374fr.C7870a.vf
                /* JADX INFO: renamed from: vf */
                public void mo34709vf(int i, String str2) {
                    UpieImageView.m50598y(UpieImageView.this);
                    if (UpieImageView.this.f47029y <= 3) {
                        UpieImageView.this.m50576a(str);
                    } else {
                        new C8194t(60008, 10003, "广告主图url加载失败");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50595vf(final String str, final int i, final int i2) {
        Integer num = this.f47025mj.get(str);
        if (num == null || num.intValue() != 1) {
            this.f47025mj.put(str, 1);
            this.f47026t.m37936vf(str, new InterfaceC7740g() { // from class: com.byazt.vr.UpieImageView.5
                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30621vf(Bitmap bitmap) {
                    UpieImageView.this.m50587vf(bitmap, str, i, i2);
                }

                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30620vf() {
                    C7870a.m34700vf().m34707vf(UpieImageView.this.f47027vf, str, new C7870a.vf<Bitmap>() { // from class: com.byazt.vr.UpieImageView.5.1
                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo34710vf(Bitmap bitmap) {
                            C103575 c103575 = C103575.this;
                            UpieImageView.this.m50587vf(bitmap, str, i, i2);
                        }

                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo34709vf(int i3, String str2) {
                            UpieImageView.this.f47025mj.put(str, 2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50587vf(Bitmap bitmap, String str, int i, int i2) {
        if (bitmap != null) {
            if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
            }
            this.f47028w.put(str, bitmap);
            C9579a.m45926vf(new Runnable() { // from class: com.byazt.vr.UpieImageView.6
                @Override // java.lang.Runnable
                public void run() {
                    if (UpieImageView.this.f47026t != null) {
                        UpieImageView.this.f47026t.invalidate();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50585vf(int i, String str) {
        InterfaceC10361vf interfaceC10361vf = this.f47022fo;
        if (interfaceC10361vf != null) {
            interfaceC10361vf.mo50600vf(i, str);
        }
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.vr.UpieImageView.7
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.f47026t != null) {
                    UpieImageView upieImageView = UpieImageView.this;
                    upieImageView.removeView(upieImageView.f47026t);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50586vf(long j) {
        if (this.f47022fo != null) {
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(j - this.f47030z));
            this.f47022fo.mo50601vf(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50596vf(final String str, final String str2) {
        this.f47021dt = str;
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.vr.UpieImageView.8
            @Override // java.lang.Runnable
            public void run() {
                if (UpieImageView.this.f47026t != null) {
                    UpieImageView.this.f47026t.m37937vf(str, str2);
                    UpieImageView.this.f47026t.m37933vf(new Animator.AnimatorListener() { // from class: com.byazt.vr.UpieImageView.8.1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            UpieImageView.this.f47026t.m37924a(this);
                            UpieImageView.this.m50586vf(SystemClock.elapsedRealtime());
                        }
                    });
                    UpieImageView.this.f47026t.m37932vf();
                }
            }
        });
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != null) {
            if (this.f47026t != null) {
                this.f47026t.setScaleType(scaleType);
                return;
            }
            ImageView imageView = this.f47020a;
            if (imageView != null) {
                imageView.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f47026t == null || this.f47021dt == null) {
            return;
        }
        this.f47026t.m37932vf();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f47026t != null) {
            this.f47026t.m37940w();
        }
    }
}
