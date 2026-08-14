package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1738})
public class FlowLightView extends View {

    /* JADX INFO: renamed from: a */
    public Rect f50195a;

    /* JADX INFO: renamed from: dt */
    public int f50196dt;

    /* JADX INFO: renamed from: fo */
    public Paint f50197fo;

    /* JADX INFO: renamed from: g */
    public Bitmap f50198g;

    /* JADX INFO: renamed from: h */
    public final List<C10965vf> f50199h;

    /* JADX INFO: renamed from: i */
    public int f50200i;

    /* JADX INFO: renamed from: ju */
    public LinearGradient f50201ju;

    /* JADX INFO: renamed from: l */
    public PorterDuff.Mode f50202l;

    /* JADX INFO: renamed from: mj */
    public int f50203mj;

    /* JADX INFO: renamed from: t */
    public int f50204t;

    /* JADX INFO: renamed from: vf */
    public Rect f50205vf;

    /* JADX INFO: renamed from: w */
    public int f50206w;

    /* JADX INFO: renamed from: y */
    public int[] f50207y;

    /* JADX INFO: renamed from: z */
    public Xfermode f50208z;

    public FlowLightView(Context context) {
        super(context);
        this.f50202l = PorterDuff.Mode.DST_IN;
        this.f50199h = new ArrayList();
        m53615vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m53615vf() {
        this.f50204t = Color.parseColor("#00ffffff");
        this.f50196dt = Color.parseColor("#ffffffff");
        int color = Color.parseColor("#00ffffff");
        this.f50200i = color;
        this.f50206w = 10;
        this.f50203mj = 40;
        this.f50207y = new int[]{this.f50204t, this.f50196dt, color};
        setLayerType(1, null);
        this.f50197fo = new Paint(1);
        C8819lg.m41043vf(getContext(), "tt_splash_unlock_image_arrow", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.yu.FlowLightView.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                FlowLightView.this.f50198g = bitmap;
                FlowLightView.this.post(new Runnable() { // from class: com.byazt.yu.FlowLightView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FlowLightView.this.invalidate();
                    }
                });
            }
        }, 320);
        this.f50208z = new PorterDuffXfermode(this.f50202l);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f50198g;
        if (bitmap == null) {
            return;
        }
        canvas.drawBitmap(bitmap, this.f50205vf, this.f50195a, this.f50197fo);
        canvas.save();
        Iterator<C10965vf> it = this.f50199h.iterator();
        while (it.hasNext()) {
            C10965vf next = it.next();
            this.f50201ju = new LinearGradient(next.f50211a, 0.0f, next.f50211a + this.f50203mj, this.f50206w, this.f50207y, (float[]) null, Shader.TileMode.CLAMP);
            this.f50197fo.setColor(-1);
            this.f50197fo.setShader(this.f50201ju);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f50197fo);
            this.f50197fo.setShader(null);
            next.m53618vf();
            if (next.f50211a > getWidth()) {
                it.remove();
            }
        }
        this.f50197fo.setXfermode(this.f50208z);
        canvas.drawBitmap(this.f50198g, this.f50205vf, this.f50195a, this.f50197fo);
        this.f50197fo.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f50198g == null) {
            return;
        }
        this.f50205vf = new Rect(0, 0, this.f50198g.getWidth(), this.f50198g.getHeight());
        this.f50195a = new Rect(0, 0, getWidth(), getHeight());
    }

    /* JADX INFO: renamed from: vf */
    public void m53616vf(int i) {
        this.f50199h.add(new C10965vf(i));
        postInvalidate();
    }

    /* JADX INFO: renamed from: com.byazt.yu.FlowLightView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 151, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF})
    public static class C10965vf {

        /* JADX INFO: renamed from: a */
        public int f50211a = 0;

        /* JADX INFO: renamed from: vf */
        public final int f50212vf;

        public C10965vf(int i) {
            this.f50212vf = i;
        }

        /* JADX INFO: renamed from: vf */
        public void m53618vf() {
            this.f50211a += this.f50212vf;
        }
    }
}
