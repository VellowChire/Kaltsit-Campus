package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8312ot;
import com.byazt.p433if.C8318y;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dd.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 73})
public class C7483i extends C7486mj {

    /* JADX INFO: renamed from: fo */
    public VideoFrame f31633fo;

    /* JADX INFO: renamed from: g */
    public float f31634g;

    /* JADX INFO: renamed from: l */
    public C8304g.vf.C25993vf f31635l;

    /* JADX INFO: renamed from: y */
    public float f31636y;

    /* JADX INFO: renamed from: z */
    public LottieAnimationView f31637z;

    public C7483i(C8318y c8318y, C7490y c7490y, Context context, C8304g.vf.C25993vf c25993vf) {
        super(c8318y, c7490y);
        this.f31636y = -1.0f;
        this.f31634g = -1.0f;
        this.f31635l = c25993vf;
        if (((C7486mj) this).f31673mj == null || c8318y == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewM38093a = c8318y.m38093a();
        this.f31637z = lottieAnimationViewM38093a;
        if (lottieAnimationViewM38093a == null) {
            return;
        }
        float fM36265vf = C8084fo.m36265vf();
        this.f31636y = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
        this.f31634g = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
        C8312ot c8312otM38139vf = c8318y.m38139vf();
        View viewMo30648vf = c8312otM38139vf != null ? c8312otM38139vf.mo30648vf("videoview:", null) : null;
        if (viewMo30648vf instanceof TextureView) {
            this.f31633fo = new VideoFrame(context, (TextureView) viewMo30648vf, c25993vf);
        }
        this.f31637z.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.dd.i.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (C7483i.this.f31637z == view) {
                    C7483i.this.m31902lg();
                }
            }
        });
        m31902lg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m31902lg() {
        VideoFrame videoFrame = this.f31633fo;
        if (videoFrame != null) {
            ViewParent parent = videoFrame.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f31633fo);
            }
            ViewParent parent2 = this.f31637z.getParent();
            if (parent2 instanceof ViewGroup) {
                this.f31633fo.setTranslationX(2.1474836E9f);
                ((ViewGroup) parent2).addView(this.f31633fo);
            }
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        if (this.f31636y <= 0.0f || this.f31633fo == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31971vf(i);
        float fM31978y = m31978y();
        m31904vf(this.f31633fo, (int) this.f31636y, (int) this.f31634g);
        this.f31633fo.setAlpha(fM31978y);
        this.f31633fo.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private static void m31904vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
