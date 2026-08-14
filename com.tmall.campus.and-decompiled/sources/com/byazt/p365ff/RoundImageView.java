package com.byazt.p365ff;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.InterfaceC9094i;
import com.byazt.p654sj.C9941y;
import com.byazt.p654sj.InterfaceC9937mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1566, 1841})
public class RoundImageView extends ImageView implements InterfaceC9094i, InterfaceC9937mj {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ boolean f33157a = true;

    /* JADX INFO: renamed from: c */
    public InterfaceC7246dt f33160c;

    /* JADX INFO: renamed from: cp */
    public boolean f33161cp;

    /* JADX INFO: renamed from: cz */
    public ImageView.ScaleType f33162cz;

    /* JADX INFO: renamed from: e */
    public Path f33163e;

    /* JADX INFO: renamed from: fo */
    public boolean f33164fo;

    /* JADX INFO: renamed from: g */
    public ColorFilter f33165g;

    /* JADX INFO: renamed from: gn */
    public final RectF f33166gn;

    /* JADX INFO: renamed from: h */
    public boolean f33167h;

    /* JADX INFO: renamed from: i */
    public final float[] f33168i;

    /* JADX INFO: renamed from: jq */
    public Shader.TileMode f33169jq;

    /* JADX INFO: renamed from: ju */
    public boolean f33170ju;

    /* JADX INFO: renamed from: l */
    public boolean f33171l;

    /* JADX INFO: renamed from: lg */
    public int f33172lg;

    /* JADX INFO: renamed from: mg */
    public Bitmap f33173mg;

    /* JADX INFO: renamed from: mj */
    public ColorStateList f33174mj;

    /* JADX INFO: renamed from: ot */
    public C9941y f33175ot;

    /* JADX INFO: renamed from: p */
    public float f33176p;

    /* JADX INFO: renamed from: pw */
    public Paint f33177pw;

    /* JADX INFO: renamed from: qa */
    public int f33178qa;

    /* JADX INFO: renamed from: t */
    public float f33179t;

    /* JADX INFO: renamed from: td */
    public float f33180td;

    /* JADX INFO: renamed from: tn */
    public Shader.TileMode f33181tn;

    /* JADX INFO: renamed from: w */
    public Drawable f33182w;

    /* JADX INFO: renamed from: ww */
    public float f33183ww;

    /* JADX INFO: renamed from: y */
    public float f33184y;

    /* JADX INFO: renamed from: yz */
    public Canvas f33185yz;

    /* JADX INFO: renamed from: z */
    public Drawable f33186z;

    /* JADX INFO: renamed from: vf */
    public static final Shader.TileMode f33159vf = Shader.TileMode.CLAMP;

    /* JADX INFO: renamed from: dt */
    public static final ImageView.ScaleType[] f33158dt = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    public RoundImageView(Context context) {
        super(context);
        this.f33168i = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.f33174mj = ColorStateList.valueOf(-16777216);
        this.f33184y = 0.0f;
        this.f33165g = null;
        this.f33164fo = false;
        this.f33171l = false;
        this.f33170ju = false;
        this.f33167h = false;
        Shader.TileMode tileMode = f33159vf;
        this.f33169jq = tileMode;
        this.f33181tn = tileMode;
        this.f33161cp = false;
        this.f33176p = 50.0f;
        this.f33166gn = new RectF();
        this.f33175ot = new C9941y(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f33162cz;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!f33157a && scaleType == null) {
            throw new AssertionError();
        }
        if (this.f33162cz != scaleType) {
            this.f33162cz = scaleType;
            int i = C77661.f33187vf[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            m34184t();
            m34187vf(false);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: com.byazt.ff.RoundImageView$1 */
    @InterfaceC10114vf(m49241vf = {0, 1, 1566, 1567})
    public static /* synthetic */ class C77661 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f33187vf;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f33187vf = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33187vf[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33187vf[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33187vf[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33187vf[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33187vf[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33187vf[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f33172lg = 0;
        this.f33186z = C7768vf.m34221vf(drawable);
        m34184t();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f33172lg = 0;
        this.f33186z = C7768vf.m34222vf(bitmap);
        m34184t();
        super.setImageDrawable(this.f33186z);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.f33172lg != i) {
            this.f33172lg = i;
            this.f33186z = m34185vf();
            m34184t();
            super.setImageDrawable(this.f33186z);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    /* JADX INFO: renamed from: vf */
    private Drawable m34185vf() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.f33172lg;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                C8826qa.m41122a("RoundedImageView", "Unable to find resource: " + this.f33172lg, e);
                this.f33172lg = 0;
            }
        }
        return C7768vf.m34221vf(drawable);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.f33178qa != i) {
            this.f33178qa = i;
            Drawable drawableM34182a = m34182a();
            this.f33182w = drawableM34182a;
            setBackgroundDrawable(drawableM34182a);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.f33182w = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    /* JADX INFO: renamed from: a */
    private Drawable m34182a() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.f33178qa;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                C8826qa.m41122a("RoundedImageView", "Unable to find resource: " + this.f33178qa, e);
                this.f33178qa = 0;
            }
        }
        return C7768vf.m34221vf(drawable);
    }

    /* JADX INFO: renamed from: t */
    private void m34184t() {
        m34186vf(this.f33186z, this.f33162cz);
    }

    /* JADX INFO: renamed from: vf */
    private void m34187vf(boolean z) {
        if (this.f33167h) {
            if (z) {
                this.f33182w = C7768vf.m34221vf(this.f33182w);
            }
            m34186vf(this.f33182w, ImageView.ScaleType.FIT_XY);
        }
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f33165g != colorFilter) {
            this.f33165g = colorFilter;
            this.f33171l = true;
            this.f33164fo = true;
            m34183dt();
            invalidate();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m34183dt() {
        Drawable drawable = this.f33186z;
        if (drawable == null || !this.f33164fo) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f33186z = drawableMutate;
        if (this.f33171l) {
            drawableMutate.setColorFilter(this.f33165g);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34186vf(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof C7768vf) {
            C7768vf c7768vf = (C7768vf) drawable;
            c7768vf.m34231vf(scaleType).m34227vf(this.f33184y).m34229vf(this.f33174mj).m34232vf(this.f33170ju).m34230vf(this.f33169jq).m34226a(this.f33181tn);
            float[] fArr = this.f33168i;
            if (fArr != null) {
                c7768vf.m34228vf(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            m34183dt();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                m34186vf(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f33182w = drawable;
        m34187vf(true);
        super.setBackgroundDrawable(this.f33182w);
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.f33168i) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        m34188vf(dimension, dimension, dimension, dimension);
    }

    public void setCornerRadius(float f) {
        m34188vf(f, f, f, f);
    }

    /* JADX INFO: renamed from: vf */
    public void m34188vf(float f, float f2, float f3, float f4) {
        float[] fArr = this.f33168i;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        m34184t();
        m34187vf(false);
        invalidate();
    }

    public float getBorderWidth() {
        return this.f33184y;
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    public void setBorderWidth(float f) {
        if (this.f33184y == f) {
            return;
        }
        this.f33184y = f;
        m34184t();
        m34187vf(false);
        invalidate();
    }

    public int getBorderColor() {
        return this.f33174mj.getDefaultColor();
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public ColorStateList getBorderColors() {
        return this.f33174mj;
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.f33174mj.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.f33174mj = colorStateList;
        m34184t();
        m34187vf(false);
        if (this.f33184y > 0.0f) {
            invalidate();
        }
    }

    public void setOval(boolean z) {
        this.f33170ju = z;
        m34184t();
        m34187vf(false);
        invalidate();
    }

    public Shader.TileMode getTileModeX() {
        return this.f33169jq;
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f33169jq == tileMode) {
            return;
        }
        this.f33169jq = tileMode;
        m34184t();
        m34187vf(false);
        invalidate();
    }

    public Shader.TileMode getTileModeY() {
        return this.f33181tn;
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f33181tn == tileMode) {
            return;
        }
        this.f33181tn = tileMode;
        m34184t();
        m34187vf(false);
        invalidate();
    }

    /* JADX INFO: renamed from: vf */
    public void m34189vf(InterfaceC7246dt interfaceC7246dt) {
        this.f33160c = interfaceC7246dt;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f33161cp && (canvas2 = this.f33185yz) != null && this.f33173mg != null) {
            super.onDraw(canvas2);
            this.f33185yz.drawPath(this.f33163e, this.f33177pw);
            canvas.drawBitmap(this.f33173mg, 0.0f, 0.0f, (Paint) null);
        } else {
            super.onDraw(canvas);
        }
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29952vf(canvas, this);
            this.f33160c.mo29951vf(canvas);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29946a(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i3);
        }
        if (i <= 0 || i2 <= 0 || !this.f33161cp) {
            return;
        }
        this.f33173mg = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.f33185yz = new Canvas(this.f33173mg);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
        Canvas canvas = this.f33185yz;
        if (canvas != null) {
            canvas.setBitmap(null);
        }
        Bitmap bitmap = this.f33173mg;
        if (bitmap != null) {
            bitmap.recycle();
            this.f33185yz = null;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iWidth;
        if (this.f33161cp) {
            this.f33160c.mo29948i();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f33163e.moveTo(x, y);
                this.f33183ww = x;
                this.f33180td = y;
                HashMap map = new HashMap();
                map.put("state", 1);
                this.f33160c.mo29953vf("eraseState", map);
            } else if (action == 1) {
                this.f33163e.computeBounds(this.f33166gn, true);
                try {
                    iWidth = (int) (((this.f33166gn.width() * this.f33166gn.height()) / (getWidth() * getHeight())) * 100.0f);
                } catch (Exception unused) {
                    iWidth = 0;
                }
                HashMap map2 = new HashMap();
                map2.put("state", 2);
                map2.put("percent", Integer.valueOf(iWidth));
                this.f33160c.mo29953vf("eraseState", map2);
            } else if (action == 2 && x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
                float f = this.f33183ww;
                float f2 = this.f33180td;
                this.f33163e.quadTo(f, f2, (f + x) / 2.0f, (f2 + y) / 2.0f);
                this.f33183ww = x;
                this.f33180td = y;
            }
            postInvalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.byazt.p537nb.InterfaceC9094i, com.byazt.p654sj.InterfaceC9937mj
    public float getRipple() {
        return this.f33179t;
    }

    public void setShine(float f) {
        C9941y c9941y = this.f33175ot;
        if (c9941y != null) {
            c9941y.m47979t(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getShine() {
        return this.f33175ot.getShine();
    }

    public void setStretch(float f) {
        C9941y c9941y = this.f33175ot;
        if (c9941y != null) {
            c9941y.m47977dt(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getStretch() {
        return this.f33175ot.getStretch();
    }

    public void setRubIn(float f) {
        C9941y c9941y = this.f33175ot;
        if (c9941y != null) {
            c9941y.m47978i(f);
        }
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRubIn() {
        return this.f33175ot.getRubIn();
    }

    public void setRipple(float f) {
        this.f33179t = f;
        C9941y c9941y = this.f33175ot;
        if (c9941y != null) {
            c9941y.m47976a(f);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f33160c;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    public void setBorderRadius(float f) {
        C9941y c9941y = this.f33175ot;
        if (c9941y != null) {
            c9941y.m47981vf(f);
        }
    }

    public float getBorderRadius() {
        return this.f33175ot.m47980vf();
    }

    public void setEraseEnabled(boolean z) {
        if (z) {
            this.f33163e = new Path();
            Paint paint = new Paint();
            this.f33177pw = paint;
            paint.setAntiAlias(true);
            this.f33177pw.setDither(true);
            this.f33177pw.setStyle(Paint.Style.STROKE);
            this.f33177pw.setStrokeWidth(this.f33176p * 2.0f);
            this.f33177pw.setStrokeCap(Paint.Cap.ROUND);
            this.f33177pw.setStrokeJoin(Paint.Join.ROUND);
            this.f33177pw.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.f33177pw.setColor(0);
            this.f33161cp = true;
        } else {
            this.f33161cp = false;
        }
        postInvalidate();
    }

    public void setEraseRadius(float f) {
        this.f33176p = f;
        Paint paint = this.f33177pw;
        if (paint != null) {
            paint.setStrokeWidth(f * 2.0f);
        }
    }
}
