package io.noties.markwon.ext.tasklist;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class TaskListDrawable extends Drawable {
    private static final Point POINT_0 = new Point(0.15277778f, 0.45833334f);
    private static final Point POINT_1 = new Point(0.3888889f, 0.6944444f);
    private static final Point POINT_2 = new Point(0.8472222f, 0.2638889f);
    private final Paint checkMarkPaint;
    private final Path checkMarkPath;
    private final int checkedFillColor;
    private boolean isChecked;
    private final int normalOutlineColor;
    private final Paint paint = new Paint(1);
    private final RectF rectF = new RectF();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public TaskListDrawable(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        Paint paint = new Paint(1);
        this.checkMarkPaint = paint;
        this.checkMarkPath = new Path();
        this.checkedFillColor = i;
        this.normalOutlineColor = i2;
        paint.setColor(i3);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float fMin = Math.min(rect.width(), rect.height());
        float f = fMin / 8.0f;
        float f2 = fMin - f;
        this.rectF.set(0.0f, 0.0f, f2, f2);
        this.paint.setStrokeWidth(f);
        this.checkMarkPaint.setStrokeWidth(f);
        this.checkMarkPath.reset();
        POINT_0.moveTo(this.checkMarkPath, f2);
        POINT_1.lineTo(this.checkMarkPath, f2);
        POINT_2.lineTo(this.checkMarkPath, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Paint.Style style;
        int i;
        if (this.isChecked) {
            style = Paint.Style.FILL_AND_STROKE;
            i = this.checkedFillColor;
        } else {
            style = Paint.Style.STROKE;
            i = this.normalOutlineColor;
        }
        this.paint.setStyle(style);
        this.paint.setColor(i);
        Rect bounds = getBounds();
        float fWidth = (bounds.width() - this.rectF.width()) / 2.0f;
        float fHeight = (bounds.height() - this.rectF.height()) / 2.0f;
        float fWidth2 = this.rectF.width() / 8.0f;
        int iSave = canvas.save();
        try {
            canvas.translate(fWidth, fHeight);
            canvas.drawRoundRect(this.rectF, fWidth2, fWidth2, this.paint);
            if (this.isChecked) {
                canvas.drawPath(this.checkMarkPath, this.checkMarkPaint);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m29to = 255) int i) {
        this.paint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        int length = iArr != null ? iArr.length : 0;
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                if (16842912 == iArr[i]) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        boolean z2 = z != this.isChecked;
        if (z2) {
            invalidateSelf();
            this.isChecked = z;
        }
        return z2;
    }

    public static class Point {

        /* JADX INFO: renamed from: x */
        final float f78222x;

        /* JADX INFO: renamed from: y */
        final float f78223y;

        public Point(float f, float f2) {
            this.f78222x = f;
            this.f78223y = f2;
        }

        public void moveTo(@NonNull Path path, float f) {
            path.moveTo(this.f78222x * f, f * this.f78223y);
        }

        public void lineTo(@NonNull Path path, float f) {
            path.lineTo(this.f78222x * f, f * this.f78223y);
        }
    }
}
