package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.TextureView;
import android.view.View;
import com.byazt.p433if.C8304g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 2028})
public class VideoFrame extends View {

    /* JADX INFO: renamed from: a */
    public final Matrix f31595a;

    /* JADX INFO: renamed from: dt */
    public RenderScript f31596dt;

    /* JADX INFO: renamed from: i */
    public ScriptIntrinsicBlur f31597i;

    /* JADX INFO: renamed from: mj */
    public Bitmap f31598mj;

    /* JADX INFO: renamed from: t */
    public final C8304g.vf.C25993vf f31599t;

    /* JADX INFO: renamed from: vf */
    public final TextureView f31600vf;

    /* JADX INFO: renamed from: w */
    public long f31601w;

    /* JADX INFO: renamed from: y */
    public int f31602y;

    public VideoFrame(Context context, TextureView textureView, C8304g.vf.C25993vf c25993vf) {
        super(context);
        this.f31601w = -1L;
        this.f31598mj = null;
        this.f31602y = 0;
        this.f31600vf = textureView;
        this.f31595a = new Matrix();
        this.f31599t = c25993vf;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        super.onDraw(canvas);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f31601w >= 40) {
            this.f31601w = jElapsedRealtime;
            TextureView textureView = this.f31600vf;
            if (textureView != null && textureView.isAvailable()) {
                float width = this.f31600vf.getWidth() / 160.0f;
                if (width > 0.0f) {
                    this.f31602y = (int) (this.f31600vf.getHeight() / width);
                }
                int i = this.f31602y;
                if (i > 0 && (bitmap2 = this.f31600vf.getBitmap(160, i)) != null) {
                    Bitmap bitmap3 = this.f31598mj;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        this.f31598mj.recycle();
                    }
                    this.f31598mj = m31875vf(bitmap2, this.f31599t.f36571vf);
                    bitmap2.recycle();
                }
            }
        }
        if (this.f31602y <= 0 || (bitmap = this.f31598mj) == null || bitmap.isRecycled()) {
            return;
        }
        canvas.save();
        this.f31595a.reset();
        this.f31595a.setScale(getWidth() / 160.0f, getHeight() / this.f31602y);
        canvas.concat(this.f31595a);
        canvas.drawBitmap(this.f31598mj, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RenderScript renderScript = this.f31596dt;
        if (renderScript != null) {
            renderScript.destroy();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f31597i;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
        }
        RenderScript renderScriptCreate = RenderScript.create(getContext());
        this.f31596dt = renderScriptCreate;
        this.f31597i = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f31598mj;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f31598mj.recycle();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f31597i;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.f31597i = null;
        }
        RenderScript renderScript = this.f31596dt;
        if (renderScript != null) {
            renderScript.destroy();
            this.f31596dt = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m31875vf(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap;
        try {
            RenderScript renderScript = this.f31596dt;
            if (renderScript != null && this.f31597i != null) {
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(this.f31596dt, allocationCreateFromBitmap.getType());
                this.f31597i.setRadius(f);
                this.f31597i.setInput(allocationCreateFromBitmap);
                this.f31597i.forEach(allocationCreateTyped);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                try {
                    allocationCreateTyped.copyTo(bitmapCreateBitmap);
                    allocationCreateTyped.destroy();
                    allocationCreateFromBitmap.destroy();
                    return bitmapCreateBitmap;
                } catch (Throwable th) {
                    th = th;
                    C8826qa.m41139vf(th);
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
    }
}
