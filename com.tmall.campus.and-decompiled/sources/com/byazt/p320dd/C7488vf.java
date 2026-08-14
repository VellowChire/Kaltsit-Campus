package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8088t;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8318y;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.dd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 16})
public class C7488vf extends C7486mj {

    /* JADX INFO: renamed from: fo */
    public ImageView f31712fo;

    /* JADX INFO: renamed from: g */
    public float f31713g;

    /* JADX INFO: renamed from: h */
    public final Runnable f31714h;

    /* JADX INFO: renamed from: ju */
    public final Handler f31715ju;

    /* JADX INFO: renamed from: l */
    public LottieAnimationView f31716l;

    /* JADX INFO: renamed from: y */
    public float f31717y;

    /* JADX INFO: renamed from: z */
    public Drawable f31718z;

    public C7488vf(C8318y c8318y, C7490y c7490y, Context context) {
        super(c8318y, c7490y);
        this.f31717y = -1.0f;
        this.f31713g = -1.0f;
        this.f31715ju = new Handler(Looper.getMainLooper());
        this.f31714h = new Runnable() { // from class: com.byazt.dd.vf.5
            @Override // java.lang.Runnable
            public void run() {
                if (C7488vf.this.f31716l != null && C7488vf.this.f31716l.m37928i()) {
                    C7488vf.this.f31716l.invalidate();
                }
                C7488vf.this.f31715ju.postDelayed(C7488vf.this.f31714h, 40L);
            }
        };
        if (((C7486mj) this).f31673mj == null || c8318y == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewM38093a = c8318y.m38093a();
        this.f31716l = lottieAnimationViewM38093a;
        if (lottieAnimationViewM38093a == null) {
            return;
        }
        float fM36265vf = C8084fo.m36265vf();
        this.f31717y = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
        this.f31713g = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
        C8300c c8300cM38128pw = c8318y.m38128pw();
        String strMo30647vf = c8300cM38128pw != null ? c8300cM38128pw.mo30647vf(((C7486mj) this).f31673mj.m37956ju()) : null;
        if (TextUtils.isEmpty(strMo30647vf)) {
            return;
        }
        ImageView imageView = new ImageView(context);
        this.f31712fo = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f31712fo.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.dd.vf.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (C7488vf.this.f31712fo == view) {
                    C7488vf.this.m31981cz();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (C7488vf.this.f31712fo == view) {
                    C7488vf.this.m31985lg();
                    if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(C7488vf.this.f31718z)) {
                        return;
                    }
                    AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(C7488vf.this.f31718z).stop();
                }
            }
        });
        this.f31716l.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.dd.vf.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (C7488vf.this.f31716l == view) {
                    if (C7488vf.this.m31963a()) {
                        C7488vf.this.f31716l.removeOnAttachStateChangeListener(this);
                    } else {
                        C7488vf.this.m31975vf(new Runnable() { // from class: com.byazt.dd.vf.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C7488vf.this.m31984jq();
                            }
                        });
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (C7488vf.this.f31716l == view) {
                    C7488vf.this.m31975vf(new Runnable() { // from class: com.byazt.dd.vf.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewParent parent = C7488vf.this.f31712fo.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(C7488vf.this.f31712fo);
                            }
                        }
                    });
                }
            }
        });
        m31993vf(strMo30647vf, context);
    }

    /* JADX INFO: renamed from: vf */
    private void m31993vf(String str, Context context) {
        File file = new File(C8088t.m36322vf(context), C8832w.m41168a(str));
        if (file.exists()) {
            m31992vf(file);
        } else {
            C8088t.m36323vf(str, context, new C8088t.vf<File>() { // from class: com.byazt.dd.vf.3
                @Override // com.byazt.p401gx.C8088t.vf
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32002vf(File file2) {
                    C7488vf.this.m31992vf(file2);
                }

                @Override // com.byazt.p401gx.C8088t.vf
                /* JADX INFO: renamed from: vf */
                public void mo32001vf(int i, String str2) {
                    C8826qa.m41136vf("TMe", "--==--- webp: " + i + ", " + str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31992vf(File file) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(this.f31718z)) {
                    AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(this.f31718z).stop();
                }
                this.f31718z = ImageDecoder.decodeDrawable(ImageDecoder.createSource(file));
                this.f31715ju.post(new Runnable() { // from class: com.byazt.dd.vf.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C7488vf.this.m31984jq();
                    }
                });
            } catch (IOException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m31985lg() {
        this.f31715ju.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: qa */
    private void m31987qa() {
        m31985lg();
        if (this.f31716l != null) {
            this.f31715ju.postDelayed(this.f31714h, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m31981cz() {
        if (Build.VERSION.SDK_INT < 28 || !AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(this.f31718z) || AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(this.f31718z).isRunning()) {
            return;
        }
        AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(this.f31718z).setRepeatCount(-1);
        AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(this.f31718z).start();
        m31987qa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public void m31984jq() {
        if (this.f31718z != null) {
            ViewParent parent = this.f31712fo.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f31712fo);
            }
            ViewParent parent2 = this.f31716l.getParent();
            if (parent2 instanceof ViewGroup) {
                this.f31712fo.setTranslationX(2.1474836E9f);
                this.f31712fo.setImageDrawable(this.f31718z);
                ((ViewGroup) parent2).addView(this.f31712fo);
            }
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        if (this.f31717y <= 0.0f || this.f31712fo == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31971vf(i);
        float fM31978y = m31978y();
        m31990vf(this.f31712fo, (int) this.f31717y, (int) this.f31713g);
        this.f31712fo.setAlpha(fM31978y);
        canvas.clipRect(0.0f, 0.0f, this.f31717y, this.f31713g);
        this.f31712fo.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private static void m31990vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
