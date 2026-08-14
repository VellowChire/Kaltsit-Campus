package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.span.BaseIconTextSpan;
import com.fluid.afm.styles.OrderStyle;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.LeadingMarginUtils;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes8.dex */
public class OrderedListItemSpan extends BaseIconTextSpan implements LeadingMarginSpan {
    private Integer leadingMargin;
    private final int level;
    private float margin;
    private final String number;
    private int numberLength;
    private final Paint paint;
    private OrderStyle style;
    private final MarkwonTheme theme;
    private static final int DEFAULT_STROKE_WIDTH = Utils.dpToPx(1.0f);
    private static final int ICON_SPACING = Utils.dpToPx(5.0f);
    private static final int DEFAULT_LEADING_MARGIN = Utils.dpToPx(24.0f);
    private static final int BASE_CHAR_WIDTH = Utils.dpToPx(9.0f);
    private static final int SPACE = Utils.dpToPx(5.0f);

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    public static void measure(@androidx.annotation.NonNull android.widget.TextView r5, @androidx.annotation.NonNull java.lang.CharSequence r6) {
        /*
            boolean r0 = r6 instanceof android.text.Spanned
            if (r0 != 0) goto L5
            return
        L5:
            r0 = r6
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r6 = r6.length()
            java.lang.Class<io.noties.markwon.core.spans.OrderedListItemSpan> r1 = io.noties.markwon.core.spans.OrderedListItemSpan.class
            r2 = 0
            java.lang.Object[] r6 = r0.getSpans(r2, r6, r1)
            io.noties.markwon.core.spans.OrderedListItemSpan[] r6 = (io.noties.markwon.core.spans.OrderedListItemSpan[]) r6
            if (r6 == 0) goto L30
            android.text.TextPaint r5 = r5.getPaint()
            int r0 = r6.length
        L1c:
            if (r2 >= r0) goto L30
            r1 = r6[r2]
            java.lang.String r3 = r1.number
            float r3 = r5.measureText(r3)
            r4 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r4
            int r3 = (int) r3
            float r3 = (float) r3
            r1.margin = r3
            int r2 = r2 + 1
            goto L1c
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.core.spans.OrderedListItemSpan.measure(android.widget.TextView, java.lang.CharSequence):void");
    }

    public OrderedListItemSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        super(markwonTheme.getTextView());
        this.paint = ObjectsPool.paint();
        this.leadingMargin = null;
        OrderStyle orderStyleOrderBean = markwonTheme.orderBean(i2);
        this.style = orderStyleOrderBean;
        this.theme = markwonTheme;
        this.level = i2;
        if (orderStyleOrderBean != null && orderStyleOrderBean.shape() != null) {
            this.number = String.valueOf(i);
        } else {
            this.number = i + "." + Typography.nbsp;
        }
        this.numberLength = String.valueOf(i).length();
    }

    public int getLeadingMarginIfUsed() {
        return getProductLeading();
    }

    public int getProductLeading() {
        OrderStyle orderStyle = this.style;
        if (orderStyle != null) {
            if (orderStyle.shape() != null) {
                if (this.style.shape().type() == 2) {
                    return getIconSize() + this.style.leading() + this.style.leadingSpacing();
                }
                if (this.style.shape().type() == 1) {
                    return this.style.shape().size() + this.style.leading() + this.style.leadingSpacing();
                }
            } else {
                if (this.style.orderFontSize() > 0.0f) {
                    this.paint.setTextSize(this.style.orderFontSize());
                }
                return (int) (this.style.leading() + (this.numberLength * this.paint.measureText("4")) + this.style.leadingSpacing());
            }
        }
        return ((int) this.margin) + DEFAULT_LEADING_MARGIN;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        Integer numValueOf = Integer.valueOf(getProductLeading());
        this.leadingMargin = numValueOf;
        return numValueOf.intValue();
    }

    private void applyListItemStyle(@NonNull Paint paint) {
        paint.setStrokeWidth(DEFAULT_STROKE_WIDTH);
        paint.setLetterSpacing(0.0f);
        if (this.style.orderFontSize() > 0.0f) {
            paint.setTextSize(this.style.orderFontSize());
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        float f;
        float fMeasureText;
        float f2;
        boolean z2;
        float f3;
        float fLeading;
        String str;
        float f4;
        boolean z3;
        OrderStyle orderStyle;
        if (z && LeadingMarginUtils.selfStart(i6, charSequence, this)) {
            this.paint.set(paint);
            DrawableWrapper drawableWrapper = this.mDrawableWrapper;
            boolean z4 = (drawableWrapper == null || drawableWrapper.getDrawable() == null) ? false : true;
            float textSize = this.paint.getTextSize();
            boolean zIsFakeBoldText = this.paint.isFakeBoldText();
            if (z4 || !((orderStyle = this.style) == null || orderStyle.shape() == null)) {
                OrderStyle orderStyle2 = this.style;
                float fOrderFontSize = (orderStyle2 == null || orderStyle2.orderFontSize() <= 0.0f) ? 0.62f * textSize : this.style.orderFontSize();
                this.paint.setTextSize(fOrderFontSize);
                OrderStyle orderStyle3 = this.style;
                if (orderStyle3 != null && orderStyle3.isBold()) {
                    this.paint.setFakeBoldText(true);
                }
                f = ((textSize - fOrderFontSize) / 2.0f) * 0.8888889f;
            } else {
                f = 0.0f;
            }
            applyListItemStyle(this.paint);
            String str2 = this.number;
            float fMeasureText2 = this.paint.measureText(str2);
            float fIntValue = this.leadingMargin == null ? 0.0f : r15.intValue();
            OrderStyle orderStyle4 = this.style;
            if (orderStyle4 != null && orderStyle4.shape() != null) {
                fIntValue = this.style.shape().size();
            }
            if (fMeasureText2 > fIntValue) {
                OrderStyle orderStyle5 = this.style;
                if (orderStyle5 == null || orderStyle5.shape() == null) {
                    this.margin = fMeasureText2;
                    z2 = true;
                    f2 = fMeasureText2;
                    fMeasureText = f2;
                } else {
                    str2 = "...";
                    fMeasureText = (int) (this.paint.measureText("...") + 0.5f);
                    f2 = fIntValue;
                    z2 = false;
                }
            } else {
                this.margin = 0.0f;
                fMeasureText = fMeasureText2;
                f2 = fIntValue;
                z2 = true;
            }
            String str3 = str2;
            OrderStyle orderStyle6 = this.style;
            if (orderStyle6 != null) {
                fLeading = i;
            } else {
                if (i2 > 0) {
                    f3 = i;
                    f2 *= i2;
                } else {
                    f3 = i + (i2 * f2);
                }
                fLeading = f3 + f2;
            }
            if (z4) {
                float iconSize = fLeading - (getIconSize() + ICON_SPACING);
                canvas.save();
                canvas.translate(iconSize, i4 - this.iconOffset);
                this.mDrawableWrapper.getDrawable().draw(canvas);
                canvas.restore();
                fLeading = iconSize + ((getIconSize() - fMeasureText) / 2.0f);
                str = str3;
                f4 = textSize;
                z3 = zIsFakeBoldText;
            } else if (orderStyle6 != null && orderStyle6.shape() != null && this.style.shape().type() == 1) {
                float iconSize2 = ((getIconSize() - this.style.shape().size()) / 2.0f) + (i4 - this.iconOffset);
                int color = this.paint.getColor();
                Paint.Style style = this.paint.getStyle();
                this.paint.setStyle(Paint.Style.FILL);
                this.paint.setColor(this.style.shape().color());
                float fLeading2 = fLeading + this.style.leading();
                z3 = zIsFakeBoldText;
                f4 = textSize;
                str = str3;
                canvas.drawRoundRect(fLeading2, iconSize2, fLeading2 + this.style.shape().size(), iconSize2 + this.style.shape().size(), this.style.shape().radius(), this.style.shape().radius(), this.paint);
                this.paint.setStyle(style);
                this.paint.setColor(color);
                float size = (this.style.shape().size() - fMeasureText) / 2.0f;
                if (z2) {
                    size -= 1.0f;
                }
                fLeading = fLeading2 + size;
            } else {
                str = str3;
                f4 = textSize;
                z3 = zIsFakeBoldText;
                OrderStyle orderStyle7 = this.style;
                if (orderStyle7 == null) {
                    fLeading -= fMeasureText;
                } else if (orderStyle7.isBold()) {
                    fLeading += this.style.leading();
                    this.paint.setFakeBoldText(true);
                }
            }
            int color2 = this.paint.getColor();
            OrderStyle orderStyle8 = this.style;
            if (orderStyle8 != null && orderStyle8.orderFontColor() != 0) {
                this.paint.setColor(this.style.orderFontColor());
            }
            canvas.drawText(str, fLeading, i4 - f, this.paint);
            this.paint.setColor(color2);
            this.paint.setTextSize(f4);
            this.paint.setFakeBoldText(z3);
        }
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public String getImageUrl() {
        OrderStyle orderStyle = this.style;
        if (orderStyle != null && orderStyle.shape() != null && this.style.shape().type() == 2) {
            return this.style.shape().icon();
        }
        return "";
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public void applyStyle(TextPaint textPaint) {
        OrderStyle orderStyle = this.style;
        if (orderStyle == null || orderStyle.orderFontSize() == 0.0f) {
            this.paint.setTextSize(textPaint.getTextSize());
        } else {
            this.paint.setTextSize(this.style.orderFontSize());
        }
        OrderStyle orderStyle2 = this.style;
        if (orderStyle2 == null || orderStyle2.orderFontColor() == 0) {
            this.paint.setColor(textPaint.getColor());
        } else {
            this.paint.setColor(this.style.orderFontColor());
        }
    }
}
