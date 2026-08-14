package p007cj.mobile.p012fw.component.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PlaceholderImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: _h */
    public static final int f2878_h = Color.parseColor("#F0F0F0");

    /* JADX INFO: renamed from: _i */
    public static final int f2879_i = Color.parseColor("#666666");

    /* JADX INFO: renamed from: _a */
    public Paint f2880_a;

    /* JADX INFO: renamed from: _b */
    public Paint f2881_b;

    /* JADX INFO: renamed from: _c */
    public boolean f2882_c;

    /* JADX INFO: renamed from: _d */
    public String f2883_d;

    /* JADX INFO: renamed from: _e */
    public float f2884_e;

    /* JADX INFO: renamed from: _f */
    public Path f2885_f;

    /* JADX INFO: renamed from: _g */
    public RectF f2886_g;

    public PlaceholderImageView(Context context) {
        super(context);
        this.f2882_c = true;
        this.f2883_d = "Ad";
        this.f2884_e = 0.0f;
        m1268_a(context, null);
    }

    public PlaceholderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2882_c = true;
        this.f2883_d = "Ad";
        this.f2884_e = 0.0f;
        m1268_a(context, attributeSet);
    }

    public PlaceholderImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2882_c = true;
        this.f2883_d = "Ad";
        this.f2884_e = 0.0f;
        m1268_a(context, attributeSet);
    }

    /* JADX INFO: renamed from: _a */
    public final void m1268_a(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.f2880_a = paint;
        paint.setColor(f2878_h);
        this.f2880_a.setStyle(Paint.Style.FILL);
        this.f2880_a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f2881_b = paint2;
        paint2.setColor(f2879_i);
        this.f2881_b.setTextAlign(Paint.Align.CENTER);
        this.f2881_b.setAntiAlias(true);
        this.f2881_b.setTextSize(getResources().getDisplayMetrics().density * 16.0f);
        this.f2885_f = new Path();
        this.f2886_g = new RectF();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1244R.styleable.FwPlaceholderImageView);
            try {
                this.f2884_e = typedArrayObtainStyledAttributes.getDimension(C1244R.styleable.FwPlaceholderImageView_fw_cornerRadius, 0.0f);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1269_a(Canvas canvas) {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (this.f2884_e > 0.0f) {
            this.f2886_g.set(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + width, getPaddingTop() + height);
            RectF rectF = this.f2886_g;
            float f = this.f2884_e;
            canvas.drawRoundRect(rectF, f, f, this.f2880_a);
        } else {
            canvas.drawRect(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + width, getPaddingTop() + height, this.f2880_a);
        }
        String str = this.f2883_d;
        if (str == null || str.isEmpty()) {
            return;
        }
        Rect rect = new Rect();
        Paint paint = this.f2881_b;
        String str2 = this.f2883_d;
        paint.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(this.f2883_d, (width / 2.0f) + getPaddingLeft(), (rect.height() / 2.0f) + (height / 2.0f) + getPaddingTop(), this.f2881_b);
    }

    public float getCornerRadius() {
        return this.f2884_e;
    }

    public float getCornerRadiusDp() {
        return this.f2884_e / getResources().getDisplayMetrics().density;
    }

    public String getPlaceholderText() {
        return this.f2883_d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f2884_e <= 0.0f) {
            if (this.f2882_c && getDrawable() == null) {
                m1269_a(canvas);
                return;
            } else {
                super.onDraw(canvas);
                return;
            }
        }
        int iSave = canvas.save();
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            this.f2886_g.set(0.0f, 0.0f, width, height);
            this.f2885_f.reset();
            Path path = this.f2885_f;
            RectF rectF = this.f2886_g;
            float f = this.f2884_e;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.f2885_f);
        }
        if (this.f2882_c && getDrawable() == null) {
            m1269_a(canvas);
        } else {
            super.onDraw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void setCornerRadius(float f) {
        this.f2884_e = f;
        invalidate();
    }

    public void setCornerRadiusDp(float f) {
        setCornerRadius(f * getResources().getDisplayMetrics().density);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        if (bitmap == null || bitmap.isRecycled()) {
            if (this.f2882_c) {
                return;
            }
            this.f2882_c = true;
            invalidate();
            return;
        }
        if (this.f2882_c) {
            this.f2882_c = false;
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable != null) {
            if (this.f2882_c) {
                this.f2882_c = false;
                invalidate();
                return;
            }
            return;
        }
        if (this.f2882_c) {
            return;
        }
        this.f2882_c = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        if (i != 0) {
            if (this.f2882_c) {
                this.f2882_c = false;
                invalidate();
                return;
            }
            return;
        }
        if (this.f2882_c) {
            return;
        }
        this.f2882_c = true;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        if (uri != null) {
            if (this.f2882_c) {
                this.f2882_c = false;
                invalidate();
                return;
            }
            return;
        }
        if (this.f2882_c) {
            return;
        }
        this.f2882_c = true;
        invalidate();
    }

    public void setPlaceholderBackgroundColor(int i) {
        this.f2880_a.setColor(i);
        if (this.f2882_c) {
            invalidate();
        }
    }

    public void setPlaceholderText(String str) {
        this.f2883_d = str;
        if (this.f2882_c) {
            invalidate();
        }
    }

    public void setPlaceholderTextColor(int i) {
        this.f2881_b.setColor(i);
        if (this.f2882_c) {
            invalidate();
        }
    }

    public void setPlaceholderTextSize(float f) {
        this.f2881_b.setTextSize(f * getResources().getDisplayMetrics().scaledDensity);
        if (this.f2882_c) {
            invalidate();
        }
    }
}
