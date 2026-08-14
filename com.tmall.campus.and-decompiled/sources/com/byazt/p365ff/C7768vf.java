package com.byazt.p365ff;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashSet;

/* JADX INFO: renamed from: com.byazt.ff.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1566, 16})
public class C7768vf extends Drawable {

    /* JADX INFO: renamed from: c */
    public ImageView.ScaleType f33208c;

    /* JADX INFO: renamed from: cz */
    public boolean f33209cz;

    /* JADX INFO: renamed from: dt */
    public final Bitmap f33210dt;

    /* JADX INFO: renamed from: fo */
    public final Matrix f33211fo;

    /* JADX INFO: renamed from: g */
    public final Paint f33212g;

    /* JADX INFO: renamed from: h */
    public boolean f33213h;

    /* JADX INFO: renamed from: i */
    public final Paint f33214i;

    /* JADX INFO: renamed from: jq */
    public float f33215jq;

    /* JADX INFO: renamed from: ju */
    public Shader.TileMode f33216ju;

    /* JADX INFO: renamed from: l */
    public Shader.TileMode f33217l;

    /* JADX INFO: renamed from: lg */
    public float f33218lg;

    /* JADX INFO: renamed from: mj */
    public final int f33219mj;

    /* JADX INFO: renamed from: qa */
    public final boolean[] f33220qa;

    /* JADX INFO: renamed from: t */
    public final RectF f33221t;

    /* JADX INFO: renamed from: tn */
    public ColorStateList f33222tn;

    /* JADX INFO: renamed from: w */
    public final int f33224w;

    /* JADX INFO: renamed from: y */
    public final RectF f33225y;

    /* JADX INFO: renamed from: z */
    public final RectF f33226z;

    /* JADX INFO: renamed from: vf */
    public final RectF f33223vf = new RectF();

    /* JADX INFO: renamed from: a */
    public final RectF f33207a = new RectF();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C7768vf(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f33221t = rectF;
        this.f33225y = new RectF();
        this.f33211fo = new Matrix();
        this.f33226z = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f33217l = tileMode;
        this.f33216ju = tileMode;
        this.f33213h = true;
        this.f33218lg = 0.0f;
        this.f33220qa = new boolean[]{true, true, true, true};
        this.f33209cz = false;
        this.f33215jq = 0.0f;
        this.f33222tn = ColorStateList.valueOf(-16777216);
        this.f33208c = ImageView.ScaleType.FIT_CENTER;
        this.f33210dt = bitmap;
        int width = bitmap.getWidth();
        this.f33224w = width;
        int height = bitmap.getHeight();
        this.f33219mj = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f33214i = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f33212g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f33222tn.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f33215jq);
    }

    /* JADX INFO: renamed from: vf */
    public static C7768vf m34222vf(Bitmap bitmap) {
        if (bitmap != null) {
            return new C7768vf(bitmap);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static Drawable m34221vf(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof C7768vf) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), m34221vf(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapM34218a = m34218a(drawable);
        return bitmapM34218a != null ? new C7768vf(bitmapM34218a) : drawable;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m34218a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C8826qa.m41121a("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f33222tn.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.f33222tn.getColorForState(iArr, 0);
        if (this.f33212g.getColor() != colorForState) {
            this.f33212g.setColor(colorForState);
            return true;
        }
        return super.onStateChange(iArr);
    }

    /* JADX INFO: renamed from: com.byazt.ff.vf$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1566, 47})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f33227vf;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f33227vf = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33227vf[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33227vf[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33227vf[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33227vf[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33227vf[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33227vf[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34223vf() {
        float fWidth;
        float fHeight;
        int i = AnonymousClass1.f33227vf[this.f33208c.ordinal()];
        if (i == 1) {
            this.f33225y.set(this.f33223vf);
            RectF rectF = this.f33225y;
            float f = this.f33215jq;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.f33211fo.reset();
            this.f33211fo.setTranslate((int) (((this.f33225y.width() - this.f33224w) * 0.5f) + 0.5f), (int) (((this.f33225y.height() - this.f33219mj) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.f33225y.set(this.f33223vf);
            RectF rectF2 = this.f33225y;
            float f2 = this.f33215jq;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.f33211fo.reset();
            float fWidth2 = 0.0f;
            if (this.f33224w * this.f33225y.height() > this.f33225y.width() * this.f33219mj) {
                fWidth = this.f33225y.height() / this.f33219mj;
                fHeight = 0.0f;
                fWidth2 = (this.f33225y.width() - (this.f33224w * fWidth)) * 0.5f;
            } else {
                fWidth = this.f33225y.width() / this.f33224w;
                fHeight = (this.f33225y.height() - (this.f33219mj * fWidth)) * 0.5f;
            }
            this.f33211fo.setScale(fWidth, fWidth);
            Matrix matrix = this.f33211fo;
            float f3 = this.f33215jq;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f3 / 2.0f), ((int) (fHeight + 0.5f)) + (f3 / 2.0f));
        } else if (i == 3) {
            this.f33211fo.reset();
            float fMin = (((float) this.f33224w) > this.f33223vf.width() || ((float) this.f33219mj) > this.f33223vf.height()) ? Math.min(this.f33223vf.width() / this.f33224w, this.f33223vf.height() / this.f33219mj) : 1.0f;
            float fWidth3 = (int) (((this.f33223vf.width() - (this.f33224w * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.f33223vf.height() - (this.f33219mj * fMin)) * 0.5f) + 0.5f);
            this.f33211fo.setScale(fMin, fMin);
            this.f33211fo.postTranslate(fWidth3, fHeight2);
            this.f33225y.set(this.f33221t);
            this.f33211fo.mapRect(this.f33225y);
            RectF rectF3 = this.f33225y;
            float f4 = this.f33215jq;
            rectF3.inset(f4 / 2.0f, f4 / 2.0f);
            this.f33211fo.setRectToRect(this.f33221t, this.f33225y, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.f33225y.set(this.f33221t);
            this.f33211fo.setRectToRect(this.f33221t, this.f33223vf, Matrix.ScaleToFit.END);
            this.f33211fo.mapRect(this.f33225y);
            RectF rectF4 = this.f33225y;
            float f5 = this.f33215jq;
            rectF4.inset(f5 / 2.0f, f5 / 2.0f);
            this.f33211fo.setRectToRect(this.f33221t, this.f33225y, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.f33225y.set(this.f33221t);
            this.f33211fo.setRectToRect(this.f33221t, this.f33223vf, Matrix.ScaleToFit.START);
            this.f33211fo.mapRect(this.f33225y);
            RectF rectF5 = this.f33225y;
            float f6 = this.f33215jq;
            rectF5.inset(f6 / 2.0f, f6 / 2.0f);
            this.f33211fo.setRectToRect(this.f33221t, this.f33225y, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.f33225y.set(this.f33221t);
            this.f33211fo.setRectToRect(this.f33221t, this.f33223vf, Matrix.ScaleToFit.CENTER);
            this.f33211fo.mapRect(this.f33225y);
            RectF rectF6 = this.f33225y;
            float f7 = this.f33215jq;
            rectF6.inset(f7 / 2.0f, f7 / 2.0f);
            this.f33211fo.setRectToRect(this.f33221t, this.f33225y, Matrix.ScaleToFit.FILL);
        } else {
            this.f33225y.set(this.f33223vf);
            RectF rectF7 = this.f33225y;
            float f8 = this.f33215jq;
            rectF7.inset(f8 / 2.0f, f8 / 2.0f);
            this.f33211fo.reset();
            this.f33211fo.setRectToRect(this.f33221t, this.f33225y, Matrix.ScaleToFit.FILL);
        }
        this.f33207a.set(this.f33225y);
        this.f33213h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f33223vf.set(rect);
        m34223vf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f33213h) {
            BitmapShader bitmapShader = new BitmapShader(this.f33210dt, this.f33217l, this.f33216ju);
            Shader.TileMode tileMode = this.f33217l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f33216ju == tileMode2) {
                bitmapShader.setLocalMatrix(this.f33211fo);
            }
            this.f33214i.setShader(bitmapShader);
            this.f33213h = false;
        }
        if (this.f33209cz) {
            if (this.f33215jq > 0.0f) {
                canvas.drawOval(this.f33207a, this.f33214i);
                canvas.drawOval(this.f33225y, this.f33212g);
                return;
            } else {
                canvas.drawOval(this.f33207a, this.f33214i);
                return;
            }
        }
        if (m34225vf(this.f33220qa)) {
            float f = this.f33218lg;
            if (this.f33215jq > 0.0f) {
                canvas.drawRoundRect(this.f33207a, f, f, this.f33214i);
                canvas.drawRoundRect(this.f33225y, f, f, this.f33212g);
                m34224vf(canvas);
                m34219a(canvas);
                return;
            }
            canvas.drawRoundRect(this.f33207a, f, f, this.f33214i);
            m34224vf(canvas);
            return;
        }
        canvas.drawRect(this.f33207a, this.f33214i);
        if (this.f33215jq > 0.0f) {
            canvas.drawRect(this.f33225y, this.f33212g);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34224vf(Canvas canvas) {
        if (m34220a(this.f33220qa) || this.f33218lg == 0.0f) {
            return;
        }
        RectF rectF = this.f33207a;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.f33207a.height() + f2;
        float f3 = this.f33218lg;
        if (!this.f33220qa[0]) {
            this.f33226z.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.f33226z, this.f33214i);
        }
        if (!this.f33220qa[1]) {
            this.f33226z.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.f33226z, this.f33214i);
        }
        if (!this.f33220qa[2]) {
            this.f33226z.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.f33226z, this.f33214i);
        }
        if (this.f33220qa[3]) {
            return;
        }
        this.f33226z.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.f33226z, this.f33214i);
    }

    /* JADX INFO: renamed from: a */
    private void m34219a(Canvas canvas) {
        float f;
        if (m34220a(this.f33220qa) || this.f33218lg == 0.0f) {
            return;
        }
        RectF rectF = this.f33207a;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width() + f2;
        float fHeight = f3 + this.f33207a.height();
        float f4 = this.f33218lg;
        float f5 = this.f33215jq / 2.0f;
        if (!this.f33220qa[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.f33212g);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.f33212g);
        }
        if (!this.f33220qa[1]) {
            canvas.drawLine((fWidth - f4) - f5, f3, fWidth, f3, this.f33212g);
            canvas.drawLine(fWidth, f3 - f5, fWidth, f3 + f4, this.f33212g);
        }
        if (this.f33220qa[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((fWidth - f4) - f5, fHeight, fWidth + f5, fHeight, this.f33212g);
            canvas.drawLine(fWidth, fHeight - f, fWidth, fHeight, this.f33212g);
        }
        if (this.f33220qa[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, fHeight, f2 + f, fHeight, this.f33212g);
        canvas.drawLine(f2, fHeight - f, f2, fHeight, this.f33212g);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f33214i.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f33214i.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f33214i.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33214i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f33214i.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f33214i.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f33224w;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f33219mj;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34228vf(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
        }
        if (!hashSet.isEmpty()) {
            float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
            }
            this.f33218lg = fFloatValue;
        } else {
            this.f33218lg = 0.0f;
        }
        boolean[] zArr = this.f33220qa;
        zArr[0] = f > 0.0f;
        zArr[1] = f2 > 0.0f;
        zArr[2] = f3 > 0.0f;
        zArr[3] = f4 > 0.0f;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34227vf(float f) {
        this.f33215jq = f;
        this.f33212g.setStrokeWidth(f);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34229vf(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f33222tn = colorStateList;
        this.f33212g.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34232vf(boolean z) {
        this.f33209cz = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34231vf(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f33208c != scaleType) {
            this.f33208c = scaleType;
            m34223vf();
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7768vf m34230vf(Shader.TileMode tileMode) {
        if (this.f33217l != tileMode) {
            this.f33217l = tileMode;
            this.f33213h = true;
            invalidateSelf();
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7768vf m34226a(Shader.TileMode tileMode) {
        if (this.f33216ju != tileMode) {
            this.f33216ju = tileMode;
            this.f33213h = true;
            invalidateSelf();
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m34225vf(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m34220a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }
}
