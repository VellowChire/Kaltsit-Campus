package io.noties.markwon.ext.tables;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.view.KeyEvent;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.IMarkdownLayer;
import com.fluid.afm.styles.TableStyle;
import com.fluid.afm.utils.MDLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.markwon.core.spans.TextLayoutSpan;
import io.noties.markwon.core.spans.TextViewSpan;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.utils.LeadingMarginUtils;
import io.noties.markwon.utils.SpanUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TableRowSpan extends ReplacementSpan {
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 2;
    private final List<Cell> cells;
    private int currentMaxRows;
    public final boolean header;
    private int height;
    private Invalidator invalidator;
    private final boolean isHideHeader;
    private final List<Layout> layouts;
    private float leading;
    private final TableStyle mStyle;
    private final boolean odd;
    private final Paint paint;
    private final int radius;
    private final RectF rect;
    private final int rowsNumber;
    private final TextPaint textPaint;
    private int width;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Alignment {
    }

    public interface Invalidator {
        void invalidate();
    }

    public static class Cell {
        final int alignment;
        final CharSequence text;

        public Cell(int i, CharSequence charSequence) {
            this.alignment = i;
            this.text = charSequence;
        }

        public int alignment() {
            return this.alignment;
        }

        public CharSequence text() {
            return this.text;
        }

        @NonNull
        public String toString() {
            return "Cell{alignment=" + this.alignment + ", text=" + ((Object) this.text) + DinamicTokenizer.TokenRBR;
        }
    }

    public TableRowSpan(@NonNull TableStyle tableStyle, @NonNull List<Cell> list, boolean z, boolean z2, int i) {
        this.rect = new RectF();
        this.paint = new Paint(1);
        this.mStyle = tableStyle;
        this.cells = list;
        this.layouts = new ArrayList(list.size());
        this.textPaint = new TextPaint();
        this.header = z;
        this.isHideHeader = false;
        this.odd = z2;
        this.rowsNumber = i;
        this.radius = tableStyle.tableBlockRadius();
    }

    public TableRowSpan(@NonNull TableStyle tableStyle, @NonNull List<Cell> list, boolean z, boolean z2, boolean z3, int i) {
        this.rect = new RectF();
        this.paint = new Paint(1);
        this.mStyle = tableStyle;
        this.cells = list;
        this.layouts = new ArrayList(list.size());
        this.textPaint = new TextPaint();
        this.header = z;
        this.isHideHeader = z2;
        this.odd = z3;
        this.rowsNumber = i;
        this.radius = tableStyle.tableBlockRadius();
    }

    public void updateCurrentMaxRows(int i) {
        this.currentMaxRows = i;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        KeyEvent.Callback callbackTextViewOf;
        int viewMaxWidth = ((charSequence instanceof Spanned) && (callbackTextViewOf = TextViewSpan.textViewOf((Spanned) charSequence)) != null && (callbackTextViewOf instanceof IMarkdownLayer)) ? ((IMarkdownLayer) callbackTextViewOf).getViewMaxWidth() - 1 : 0;
        if (this.layouts.size() == 0 && paint != null) {
            int iWidth = SpanUtils.width(null, charSequence);
            int i3 = this.width;
            this.width = iWidth;
            if (iWidth <= 0) {
                this.width = viewMaxWidth;
            }
            if (paint instanceof TextPaint) {
                this.textPaint.set((TextPaint) paint);
            } else {
                this.textPaint.set(paint);
            }
            this.mStyle.applyTableTextStyle(this.textPaint, this.header);
            makeNewLayouts();
            this.width = i3;
        }
        if (this.layouts.size() > 0 && fontMetricsInt != null) {
            Iterator<Layout> it = this.layouts.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                int height = it.next().getHeight();
                if (height > i4) {
                    i4 = height;
                }
            }
            this.height = i4;
            int iCellTopBottomPadding = this.mStyle.cellTopBottomPadding() * 2;
            if (this.isHideHeader && this.header) {
                iCellTopBottomPadding = 0;
            }
            int i5 = -(i4 + iCellTopBottomPadding);
            fontMetricsInt.ascent = i5;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i5;
            fontMetricsInt.bottom = 0;
        }
        int iWidth2 = SpanUtils.width(null, charSequence);
        int iMin = this.width;
        if (viewMaxWidth > 0) {
            iMin = Math.min(iMin, viewMaxWidth);
        } else if (iWidth2 > 0) {
            iMin = Math.min(iMin, iWidth2);
        }
        return Math.min(1, (int) (iMin - this.leading));
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x03b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027d  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) throws Throwable {
        boolean z;
        float f2;
        int i6;
        int i7;
        int i8;
        float f3;
        int i9;
        int i10;
        int i11;
        int height;
        int i12;
        Invalidator invalidator;
        int i13;
        boolean z2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i;
        boolean z3 = this.rowsNumber == this.currentMaxRows;
        int iWidth = SpanUtils.width(canvas, charSequence);
        if (recreateLayouts(iWidth, f)) {
            this.width = iWidth;
            if (paint instanceof TextPaint) {
                this.textPaint.set((TextPaint) paint);
            } else {
                this.textPaint.set(paint);
            }
            this.leading = f;
            this.mStyle.applyTableTextStyle(this.textPaint, this.header);
            makeNewLayouts();
            z = true;
        } else {
            z = false;
        }
        int iCellTopBottomPadding = this.mStyle.cellTopBottomPadding();
        int iCellLeftRightPadding = this.mStyle.cellLeftRightPadding();
        int size = this.layouts.size();
        float fCellWidth = cellWidth(size);
        float f4 = (fCellWidth - (this.width / size)) * size;
        int iTitleBarHeight = (!this.header || this.isHideHeader) ? i3 : i3 + this.mStyle.titleBarHeight();
        if (this.header) {
            this.mStyle.applyTableHeaderRowStyle(this.paint);
        } else if (this.odd) {
            this.mStyle.applyTableOddRowStyle(this.paint);
        } else {
            this.mStyle.applyTableEvenRowStyle(this.paint);
        }
        if (this.paint.getColor() != 0) {
            int iSave = canvas.save();
            try {
                this.rect.set(0.0f, 0.0f, this.width, i5 - iTitleBarHeight);
                canvas.translate(0.0f, iTitleBarHeight);
                if (z3 && !this.isHideHeader) {
                    drawRectWithBottomRound(canvas, this.paint, this.rect, this.radius);
                    i18 = iSave;
                    f2 = 0.0f;
                    i6 = iTitleBarHeight;
                    i7 = size;
                    i8 = iCellLeftRightPadding;
                } else {
                    try {
                        if (this.isHideHeader && this.header && this.mStyle.drawBorder()) {
                            canvas.save();
                            canvas.clipRect(this.rect);
                            RectF rectF = this.rect;
                            float f5 = rectF.left;
                            float f6 = rectF.top;
                            float f7 = rectF.right;
                            float f8 = rectF.bottom;
                            int i19 = this.radius;
                            i18 = iSave;
                            f2 = 0.0f;
                            i6 = iTitleBarHeight;
                            i7 = size;
                            i8 = iCellLeftRightPadding;
                            canvas.drawRoundRect(f5, f6, f7, i19 + f8, i19, i19, this.paint);
                            canvas.restore();
                        } else {
                            i18 = iSave;
                            f2 = 0.0f;
                            i6 = iTitleBarHeight;
                            i7 = size;
                            i8 = iCellLeftRightPadding;
                            canvas.drawRect(this.rect, this.paint);
                        }
                    } catch (Throwable th) {
                        th = th;
                        canvas.restoreToCount(i18);
                        throw th;
                    }
                }
                canvas.restoreToCount(i18);
            } catch (Throwable th2) {
                th = th2;
                i18 = iSave;
            }
        } else {
            f2 = 0.0f;
            i6 = iTitleBarHeight;
            i7 = size;
            i8 = iCellLeftRightPadding;
        }
        this.paint.set(paint);
        this.mStyle.applyTableBorderStyle(this.paint);
        int iBorderWidth = this.mStyle.borderWidth();
        boolean z4 = iBorderWidth > 0;
        int i20 = i5 - i6;
        int i21 = (i20 - this.height) / 3;
        if (z4) {
            TableSpan[] tableSpanArr = (TableSpan[]) ((Spanned) charSequence).getSpans(i, i2, TableSpan.class);
            if (tableSpanArr == null || tableSpanArr.length <= 0) {
                f3 = 2.0f;
                i9 = 0;
            } else {
                i9 = 0;
                if (LeadingMarginUtils.selfStart(i, charSequence, tableSpanArr[0])) {
                    float f9 = (int) f2;
                    int i22 = iBorderWidth / 2;
                    this.rect.set(f9, i6 + i22, this.width, i6 + iBorderWidth + i22);
                    if (this.header && this.isHideHeader && this.mStyle.drawBorder() && this.radius > 0) {
                        int iSave2 = canvas.save();
                        this.rect.set(f9, i6, this.width, this.radius + i5);
                        canvas.clipRect(this.rect);
                        if (this.paint.getStrokeWidth() == 1.0f) {
                            this.paint.setStrokeWidth(2.0f);
                        }
                        RectF rectF2 = this.rect;
                        float f10 = rectF2.left;
                        float f11 = rectF2.top;
                        float f12 = rectF2.right;
                        float f13 = rectF2.bottom;
                        int i23 = this.radius;
                        f3 = 2.0f;
                        canvas.drawRoundRect(f10, f11, f12, f13, i23, i23, this.paint);
                        canvas.restoreToCount(iSave2);
                    } else {
                        f3 = 2.0f;
                        RectF rectF3 = this.rect;
                        float f14 = rectF3.left;
                        float f15 = rectF3.top;
                        canvas.drawLine(f14, f15, rectF3.right, f15, this.paint);
                    }
                    i17 = 1;
                    if (z3) {
                        float f16 = i5;
                        this.rect.set((int) f2, f16 - (iBorderWidth / f3), this.width, f16);
                        canvas.drawRect(this.rect, this.paint);
                    } else if (z3 && this.mStyle.drawBorder()) {
                        drawLineWithBottomRound(canvas, this.paint, f2, i6, this.width, i5, this.radius);
                    } else if (z3 && this.isHideHeader) {
                        this.rect.set((int) f2, i5 - iBorderWidth, this.width, i5);
                        canvas.drawRect(this.rect, this.paint);
                    }
                    if (i17 == 0) {
                        i10 = iBorderWidth;
                    }
                    int i24 = i20 - iBorderWidth;
                    i11 = i9;
                    height = i11;
                    i12 = i7;
                    while (i11 < i12) {
                        Layout layout = this.layouts.get(i11);
                        int iSave3 = canvas.save();
                        try {
                            canvas.translate((i11 * fCellWidth) + f2, i6);
                            if (z4) {
                                if (i11 == 0) {
                                    z2 = z4;
                                    this.rect.set(0.0f, i10, iBorderWidth, z3 ? (i24 - this.radius) + iBorderWidth : i24);
                                    if (this.header && this.isHideHeader && this.mStyle.drawBorder() && (i16 = this.radius) > 0) {
                                        RectF rectF4 = this.rect;
                                        i14 = i6;
                                        rectF4.set(rectF4.left, rectF4.top + i16, rectF4.right, rectF4.bottom + i16);
                                    } else {
                                        i14 = i6;
                                    }
                                } else {
                                    z2 = z4;
                                    i14 = i6;
                                    this.rect.set(0.0f, i10, iBorderWidth, i24);
                                }
                                if (this.mStyle.drawBorder() || i11 != 0) {
                                    RectF rectF5 = this.rect;
                                    float f17 = rectF5.left;
                                    float f18 = iBorderWidth / f3;
                                    canvas.drawLine(f17 + f18, rectF5.top, f17 + f18, rectF5.bottom, this.paint);
                                }
                                if (i11 == i12 - 1) {
                                    float f19 = iBorderWidth;
                                    this.rect.set(fCellWidth - f19, i10, fCellWidth - f4, z3 ? (i24 - this.radius) + iBorderWidth : i24);
                                    if (this.header && this.isHideHeader && this.mStyle.drawBorder() && (i15 = this.radius) > 0) {
                                        RectF rectF6 = this.rect;
                                        i13 = i10;
                                        rectF6.set(rectF6.left, rectF6.top + i15, rectF6.right, rectF6.bottom + i15);
                                    } else {
                                        i13 = i10;
                                    }
                                    if (this.mStyle.drawBorder()) {
                                        RectF rectF7 = this.rect;
                                        float f20 = rectF7.right;
                                        float f21 = f19 / f3;
                                        canvas.drawLine(f20 - f21, rectF7.top, f20 - f21, rectF7.bottom, this.paint);
                                    }
                                } else {
                                    i13 = i10;
                                }
                            } else {
                                i13 = i10;
                                z2 = z4;
                                i14 = i6;
                            }
                            int i25 = i8;
                            canvas.translate(i25, iCellTopBottomPadding + i21);
                            layout.draw(canvas);
                            if (layout.getHeight() > height) {
                                height = layout.getHeight();
                            }
                            canvas.restoreToCount(iSave3);
                            i11++;
                            z4 = z2;
                            i8 = i25;
                            i6 = i14;
                            i10 = i13;
                            f2 = 0.0f;
                        } catch (Throwable th3) {
                            canvas.restoreToCount(iSave3);
                            throw th3;
                        }
                    }
                    if ((this.height == height && !z) || (invalidator = this.invalidator) == null) {
                    }
                    invalidator.invalidate();
                    return;
                }
                f3 = 2.0f;
            }
            i17 = i9;
            if (z3) {
            }
            if (i17 == 0) {
            }
            int i242 = i20 - iBorderWidth;
            i11 = i9;
            height = i11;
            i12 = i7;
            while (i11 < i12) {
            }
            if (this.height == height) {
                return;
            }
        }
        f3 = 2.0f;
        i9 = 0;
        i10 = i9;
        int i2422 = i20 - iBorderWidth;
        i11 = i9;
        height = i11;
        i12 = i7;
        while (i11 < i12) {
        }
        if (this.height == height) {
        }
    }

    private void drawLineWithBottomRound(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        int iSave = canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        this.mStyle.applyTableBorderStyle(paint);
        if (paint.getStrokeWidth() == 1.0f) {
            paint.setStrokeWidth(2.0f);
        }
        float strokeWidth2 = paint.getStrokeWidth() / 2.0f;
        float f6 = f4 - f5;
        canvas.clipRect(f, f6, f3, f4 + strokeWidth2);
        canvas.drawRoundRect(f + strokeWidth2, f6 - f5, f3 - strokeWidth2, f4, f5, f5, paint);
        paint.setStrokeWidth(strokeWidth);
        paint.setColor(color);
        paint.setStyle(style);
        canvas.restoreToCount(iSave);
    }

    private void drawRectWithBottomRound(Canvas canvas, Paint paint, RectF rectF, float f) {
        drawRectWithBottomRound(canvas, paint, rectF.left, rectF.top, rectF.right, rectF.bottom, f);
    }

    private void drawRectWithBottomRound(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        int iSave = canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.FILL);
        Path path = new Path();
        RectF rectF = new RectF(f, f2, f3, f4);
        path.moveTo(rectF.left, rectF.top);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom - f5);
        float f6 = rectF.right;
        float f7 = 2.0f * f5;
        float f8 = rectF.bottom;
        path.arcTo(new RectF(f6 - f7, f8 - f7, f6, f8), 0.0f, 90.0f, false);
        path.lineTo(rectF.left + f5, rectF.bottom);
        float f9 = rectF.left;
        float f10 = rectF.bottom;
        path.arcTo(new RectF(f9, f10 - f7, f7 + f9, f10), 90.0f, 90.0f, false);
        path.lineTo(rectF.left, rectF.top);
        path.close();
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(strokeWidth);
        paint.setColor(color);
        paint.setStyle(style);
        canvas.restoreToCount(iSave);
    }

    private boolean recreateLayouts(int i, float f) {
        return (this.width == i && f == this.leading) ? false : true;
    }

    private void makeNewLayouts() {
        int size = this.cells.size();
        int iCellLeftRightPadding = this.mStyle.cellLeftRightPadding() * 2;
        float f = iCellLeftRightPadding;
        float fCellWidth = (cellWidth(size) - f) + this.mStyle.cellTopBottomPadding();
        if (fCellWidth < 0.0f) {
            MDLogger.m55712d("MYA_TableRowSpan", "w:" + f + ",padding:" + iCellLeftRightPadding);
        } else {
            f = fCellWidth;
        }
        this.layouts.clear();
        int size2 = this.cells.size();
        for (int i = 0; i < size2; i++) {
            makeLayout(i, (int) f, this.cells.get(i));
        }
    }

    private void makeLayout(final int i, final int i2, @NonNull final Cell cell) {
        Spannable spannableString;
        Runnable runnable = new Runnable() { // from class: io.noties.markwon.ext.tables.TableRowSpan$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$makeLayout$0(i, i2, cell);
            }
        };
        CharSequence charSequence = cell.text;
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(cell.text);
        }
        StaticLayout staticLayout = new StaticLayout(spannableString, this.textPaint, i2, alignment(cell.alignment), 1.0f, 0.0f, false);
        TextLayoutSpan.applyTo(spannableString, staticLayout);
        scheduleAsyncDrawables(spannableString, runnable);
        this.layouts.add(i, staticLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$makeLayout$0(int i, int i2, Cell cell) {
        Invalidator invalidator = this.invalidator;
        if (invalidator != null) {
            this.layouts.remove(i);
            makeLayout(i, i2, cell);
            invalidator.invalidate();
        }
    }

    private void scheduleAsyncDrawables(@NonNull Spannable spannable, @NonNull final Runnable runnable) {
        AsyncDrawableSpan[] asyncDrawableSpanArr = (AsyncDrawableSpan[]) spannable.getSpans(0, spannable.length(), AsyncDrawableSpan.class);
        if (asyncDrawableSpanArr == null || asyncDrawableSpanArr.length <= 0) {
            return;
        }
        for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArr) {
            AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
            if (!drawable.isAttached()) {
                drawable.setCallback2(new CallbackAdapter() { // from class: io.noties.markwon.ext.tables.TableRowSpan.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // io.noties.markwon.ext.tables.TableRowSpan.CallbackAdapter, android.graphics.drawable.Drawable.Callback
                    public void invalidateDrawable(@NonNull Drawable drawable2) {
                        runnable.run();
                    }
                });
            }
        }
    }

    @Nullable
    public Layout findLayoutForHorizontalOffset(int i) {
        int size = this.layouts.size();
        int iCellWidth = (int) (i / cellWidth(size));
        if (iCellWidth >= size) {
            return null;
        }
        return this.layouts.get(iCellWidth);
    }

    public int cellWidth() {
        return (int) cellWidth(this.layouts.size());
    }

    public float cellWidth(int i) {
        return (this.width * 1.0f) / i;
    }

    @SuppressLint({"SwitchIntDef"})
    private static Layout.Alignment alignment(int i) {
        if (i == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i == 2) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    public void invalidator(@Nullable Invalidator invalidator) {
        this.invalidator = invalidator;
    }

    public static abstract class CallbackAdapter implements Drawable.Callback {
        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        }

        private CallbackAdapter() {
        }
    }
}
