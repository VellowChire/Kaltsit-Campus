package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8312ot;
import com.byazt.p433if.C8318y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dd.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 417})
public class C7482h extends C7486mj {

    /* JADX INFO: renamed from: fo */
    public int f31630fo;

    /* JADX INFO: renamed from: g */
    public int f31631g;

    /* JADX INFO: renamed from: y */
    public Path f31632y;

    public C7482h(C8318y c8318y, C7490y c7490y, Context context) {
        super(c8318y, c7490y);
        this.f31632y = null;
        this.f31631g = -1;
        this.f31630fo = -1;
        if (((C7486mj) this).f31673mj != null) {
            float fM36265vf = C8084fo.m36265vf();
            this.f31631g = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
            this.f31630fo = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.f31631g, this.f31630fo);
            Path path = new Path();
            this.f31632y = path;
            float f = fM36265vf * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        C8312ot c8312otM38139vf = this.f31676a.m38139vf();
        View viewMo30648vf = c8312otM38139vf != null ? c8312otM38139vf.mo30648vf("videoview:", null) : null;
        if (this.f31631g <= 0 || viewMo30648vf == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31971vf(i);
        float fM31978y = m31978y();
        m31900vf(viewMo30648vf, this.f31631g, this.f31630fo);
        viewMo30648vf.setAlpha(fM31978y);
        canvas.clipPath(this.f31632y);
        viewMo30648vf.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private static void m31900vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
