package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10784fo;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p823zt.C11192a;
import com.taobao.android.weex_framework.event.MUSEvent;
import io.noties.markwon.image.ImageSizeResolverDef;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1183})
public class ImageFlipSlide extends View {

    /* JADX INFO: renamed from: a */
    public float f50241a;

    /* JADX INFO: renamed from: dt */
    public List<String> f50242dt;

    /* JADX INFO: renamed from: i */
    public Path f50243i;

    /* JADX INFO: renamed from: mj */
    public final Rect f50244mj;

    /* JADX INFO: renamed from: t */
    public Bitmap f50245t;

    /* JADX INFO: renamed from: vf */
    public Paint f50246vf;

    /* JADX INFO: renamed from: w */
    public final Rect f50247w;

    /* JADX INFO: renamed from: y */
    public final boolean f50248y;

    public ImageFlipSlide(Context context, boolean z) {
        super(context);
        this.f50241a = 0.1f;
        this.f50247w = new Rect();
        this.f50244mj = new Rect();
        this.f50248y = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m53650vf(String str, String str2, List<String> list) {
        final InterfaceC10787h interfaceC10787hKey = C9914vf.m47892vf().m47895i().from(str).key(str2);
        this.f50242dt = list;
        interfaceC10787hKey.config(Bitmap.Config.ARGB_4444).type(2);
        if (getBlurPx() != 0) {
            interfaceC10787hKey.converter(new InterfaceC10784fo() { // from class: com.byazt.yu.ImageFlipSlide.1
                @Override // com.byazt.p772xn.InterfaceC10784fo
                public Bitmap coverterTo(Bitmap bitmap) {
                    try {
                        return C11192a.m54927vf(ImageFlipSlide.this.getContext(), bitmap, ImageFlipSlide.this.getBlurPx());
                    } catch (Exception unused) {
                        return bitmap;
                    }
                }
            });
        }
        post(new Runnable() { // from class: com.byazt.yu.ImageFlipSlide.2
            @Override // java.lang.Runnable
            public void run() {
                interfaceC10787hKey.mo35634to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.yu.ImageFlipSlide.2.1
                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onFailed(int i, String str3, Throwable th) {
                    }

                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                        try {
                            ImageFlipSlide imageFlipSlide = ImageFlipSlide.this;
                            imageFlipSlide.f50245t = imageFlipSlide.m53644vf(interfaceC10800qa.getResult(), ImageFlipSlide.this.getWidth(), ImageFlipSlide.this.getHeight());
                        } catch (Exception unused) {
                        }
                        ImageFlipSlide.this.invalidate();
                    }
                });
            }
        });
        Paint paint = new Paint();
        this.f50246vf = paint;
        paint.setAntiAlias(true);
        this.f50246vf.setDither(true);
        if (this.f50248y) {
            this.f50246vf.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
        List<String> list2 = this.f50242dt;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        for (int i = 0; i < this.f50242dt.size(); i++) {
            m53647vf(colorMatrix, this.f50242dt.get(i));
        }
        this.f50246vf.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX INFO: renamed from: vf */
    private void m53647vf(ColorMatrix colorMatrix, String str) {
        try {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (str.startsWith("hue-rotate")) {
                colorMatrix2.setRotate(0, Integer.parseInt(str.split("\\(")[1].split("deg")[0]));
            } else if (str.startsWith("grayscale") || str.startsWith("contrast")) {
                colorMatrix2.setSaturation(Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f);
            } else if (str.startsWith("invert")) {
                float f = (Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f) * 255.0f;
                colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, -1.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, -1.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            } else if (str.startsWith("sepia")) {
                float f2 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                colorMatrix2.setScale(f2, f2, 1.0f, 1.0f);
            } else if (str.startsWith("brightness")) {
                float f3 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                colorMatrix2.setScale(f3, f3, f3, 1.0f);
            }
            colorMatrix.postConcat(colorMatrix2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBlurPx() {
        if (this.f50242dt == null) {
            return 0;
        }
        for (int i = 0; i < this.f50242dt.size(); i++) {
            if (this.f50242dt.get(i).contains(MUSEvent.ON_BLUR)) {
                return Integer.parseInt(this.f50242dt.get(i).split("\\(")[1].split(ImageSizeResolverDef.UNIT_PX)[0]);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m53648vf(float f) {
        this.f50241a = f;
        invalidate();
    }

    /* JADX INFO: renamed from: vf */
    public void m53649vf(Path path) {
        this.f50243i = path;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f50245t == null) {
            return;
        }
        if (this.f50248y) {
            this.f50247w.left = (int) (r0.getWidth() * (1.0f - this.f50241a));
            this.f50247w.right = this.f50245t.getWidth();
            Rect rect = this.f50247w;
            rect.top = 0;
            rect.bottom = this.f50245t.getHeight();
            this.f50244mj.left = (int) (getWidth() * (1.0f - this.f50241a));
            this.f50244mj.right = getWidth();
            Rect rect2 = this.f50244mj;
            rect2.top = 0;
            rect2.bottom = getHeight();
            canvas.drawBitmap(this.f50245t, this.f50247w, this.f50244mj, this.f50246vf);
            return;
        }
        canvas.clipPath(this.f50243i);
        canvas.drawBitmap(this.f50245t, 0.0f, 0.0f, this.f50246vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Bitmap m53644vf(Bitmap bitmap, int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i;
        float f2 = (width * 1.0f) / f;
        float f3 = i2;
        float f4 = (height * 1.0f) / f3;
        Matrix matrix = new Matrix();
        int i6 = 0;
        if (f4 > f2) {
            int i7 = (int) (f3 * f2);
            float f5 = 1.0f / f2;
            matrix.setScale(f5, f5);
            i4 = i7;
            i3 = width;
            i5 = (height / 2) - (i7 / 2);
        } else {
            int i8 = (int) (f * f4);
            float f6 = 1.0f / f4;
            matrix.setScale(f6, f6);
            i3 = i8;
            i4 = height;
            i5 = 0;
            i6 = (width / 2) - (i8 / 2);
        }
        return Bitmap.createBitmap(bitmap, i6, i5, i3, i4, matrix, false);
    }
}
