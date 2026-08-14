package com.byazt.opg;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p374fr.C7870a;
import com.byazt.p374fr.C7871vf;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8312ot;
import com.byazt.p433if.InterfaceC8302dt;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p605qh.C9579a;
import com.byazt.p605qh.C9580vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p716vd.InterfaceC10318vf;
import com.byazt.p716vd.SSRenderTextureView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 1340})
public class UpieVideoView extends FrameLayout implements InterfaceC10317a {

    /* JADX INFO: renamed from: a */
    public final LottieAnimationView f41335a;

    /* JADX INFO: renamed from: dt */
    public final Map<String, Integer> f41336dt;

    /* JADX INFO: renamed from: i */
    public final Handler f41337i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC10317a.vf f41338mj;

    /* JADX INFO: renamed from: t */
    public final Map<String, Bitmap> f41339t;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10317a f41340vf;

    /* JADX INFO: renamed from: w */
    public final Runnable f41341w;

    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    public View getView() {
        return this;
    }

    public UpieVideoView(final Context context, final C7871vf c7871vf) {
        super(context);
        this.f41339t = new HashMap();
        this.f41336dt = new HashMap();
        this.f41337i = new Handler(Looper.getMainLooper());
        this.f41341w = new Runnable() { // from class: com.byazt.opg.UpieVideoView.6
            @Override // java.lang.Runnable
            public void run() {
                if (UpieVideoView.this.f41335a != null && UpieVideoView.this.f41335a.m37928i()) {
                    UpieVideoView.this.f41335a.invalidate();
                }
                UpieVideoView.this.f41337i.postDelayed(UpieVideoView.this.f41341w, 40L);
            }
        };
        SSRenderTextureView sSRenderTextureView = new SSRenderTextureView(context);
        this.f41340vf = sSRenderTextureView;
        addView(sSRenderTextureView.getView());
        sSRenderTextureView.getView().setTranslationX(2.1474836E9f);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.f41335a = lottieAnimationView;
        lottieAnimationView.setImageAssetDelegate(new InterfaceC8302dt() { // from class: com.byazt.opg.UpieVideoView.1
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
            
                if (r1.startsWith("http") != false) goto L17;
             */
            @Override // com.byazt.p433if.InterfaceC8302dt
            /* JADX INFO: renamed from: vf */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Bitmap mo30619vf(C8304g c8304g) {
                if (c8304g != null) {
                    String strM37956ju = c8304g.m37956ju();
                    if (!TextUtils.isEmpty(strM37956ju)) {
                        if (strM37956ju.startsWith("${") && strM37956ju.endsWith(C3781i.f5608d)) {
                            C7871vf c7871vf2 = c7871vf;
                            if (c7871vf2 != null) {
                                strM37956ju = C9580vf.m45927vf(strM37956ju, c7871vf2.m34721mj());
                                if (!TextUtils.isEmpty(strM37956ju)) {
                                }
                            }
                            return null;
                        }
                        Bitmap bitmap = (Bitmap) UpieVideoView.this.f41339t.get(strM37956ju);
                        if (bitmap != null) {
                            return bitmap;
                        }
                        UpieVideoView.this.m44088vf(context, strM37956ju, c8304g.m37962vf(), c8304g.m37950a());
                    }
                }
                return null;
            }
        });
        lottieAnimationView.setTextDelegate(new C8300c(lottieAnimationView) { // from class: com.byazt.opg.UpieVideoView.2
            @Override // com.byazt.p433if.C8300c
            /* JADX INFO: renamed from: vf */
            public String mo30647vf(String str) {
                C7871vf c7871vf2 = c7871vf;
                return C9580vf.m45927vf(str, c7871vf2 != null ? c7871vf2.m34721mj() : null);
            }
        });
        lottieAnimationView.setViewDelegate(new C8312ot() { // from class: com.byazt.opg.UpieVideoView.3
            @Override // com.byazt.p433if.C8312ot
            /* JADX INFO: renamed from: vf */
            public View mo30648vf(String str, Map<String, Object> map) {
                if ("videoview:".equals(str)) {
                    return UpieVideoView.this.f41340vf.getView();
                }
                return null;
            }
        });
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lottieAnimationView.setClickable(false);
        lottieAnimationView.m37933vf(new Animator.AnimatorListener() { // from class: com.byazt.opg.UpieVideoView.4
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
                if (UpieVideoView.this.f41335a != null) {
                    UpieVideoView.this.f41335a.m37924a(this);
                }
                UpieVideoView.this.m44081dt();
            }
        });
        lottieAnimationView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.opg.UpieVideoView.5
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (UpieVideoView.this.f41335a == view) {
                    UpieVideoView.this.m44086t();
                }
            }
        });
        addView(lottieAnimationView, new FrameLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m44086t() {
        this.f41337i.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m44081dt() {
        m44086t();
        if (this.f41335a != null) {
            this.f41337i.postDelayed(this.f41341w, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44088vf(final Context context, final String str, final int i, final int i2) {
        Integer num = this.f41336dt.get(str);
        if (num == null || num.intValue() != 1) {
            this.f41336dt.put(str, 1);
            this.f41335a.m37936vf(str, new InterfaceC7740g() { // from class: com.byazt.opg.UpieVideoView.7
                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30621vf(Bitmap bitmap) {
                    UpieVideoView.this.m44089vf(bitmap, str, i, i2);
                }

                @Override // com.byazt.p361fa.InterfaceC7740g
                /* JADX INFO: renamed from: vf */
                public void mo30620vf() {
                    C7870a.m34700vf().m34707vf(context, str, new C7870a.vf<Bitmap>() { // from class: com.byazt.opg.UpieVideoView.7.1
                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo34710vf(Bitmap bitmap) {
                            C93387 c93387 = C93387.this;
                            UpieVideoView.this.m44089vf(bitmap, str, i, i2);
                        }

                        @Override // com.byazt.p374fr.C7870a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo34709vf(int i3, String str2) {
                            UpieVideoView.this.f41336dt.put(str, 2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44089vf(Bitmap bitmap, String str, int i, int i2) {
        if (bitmap != null) {
            if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
            }
            this.f41339t.put(str, bitmap);
        }
    }

    public LottieAnimationView getLottieAnimationView() {
        return this.f41335a;
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44079vf(InterfaceC10318vf interfaceC10318vf) {
        InterfaceC10317a interfaceC10317a = this.f41340vf;
        if (interfaceC10317a != null) {
            interfaceC10317a.mo44079vf(interfaceC10318vf);
        }
    }

    @Override // com.byazt.p716vd.InterfaceC10317a
    /* JADX INFO: renamed from: vf */
    public void mo44078vf(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LottieAnimationView lottieAnimationView = this.f41335a;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44095vf() {
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.UpieVideoView.8
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.m44081dt();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m44094a() {
        C9579a.m45926vf(new Runnable() { // from class: com.byazt.opg.UpieVideoView.9
            @Override // java.lang.Runnable
            public void run() {
                UpieVideoView.this.m44086t();
            }
        });
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(InterfaceC10317a.vf vfVar) {
        this.f41338mj = vfVar;
    }
}
