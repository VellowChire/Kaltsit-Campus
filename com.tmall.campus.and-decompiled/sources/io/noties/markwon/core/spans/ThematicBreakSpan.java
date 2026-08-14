package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.styles.HorizonRuleStyle;
import io.noties.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes8.dex */
public class ThematicBreakSpan implements LeadingMarginSpan, LineHeightSpan {
    private HorizonRuleStyle mStyle;
    private final MarkwonTheme theme;
    private final Rect rect = ObjectsPool.rect();
    private final Paint paint = ObjectsPool.paint();
    private float textViewMultiplier = 1.0f;

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }

    public ThematicBreakSpan(@NonNull MarkwonTheme markwonTheme) {
        this.theme = markwonTheme;
        this.mStyle = markwonTheme.getHorizonRule();
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int iParagraphSpacing;
        int width;
        if (this.mStyle.paragraph().paragraphSpacing() <= 0 && this.mStyle.paragraphSpacingBefore() <= 0) {
            iParagraphSpacing = (i3 + ((i5 - i3) / 2)) - (this.mStyle.getHeight() / 2);
        } else if (this.mStyle.paragraphSpacingBefore() > 0) {
            iParagraphSpacing = (int) (i3 + (this.mStyle.paragraphSpacingBefore() / this.textViewMultiplier));
        } else {
            iParagraphSpacing = i5 - this.mStyle.paragraph().paragraphSpacing();
        }
        this.paint.set(paint);
        if (this.mStyle.getColor() == 0 || this.mStyle.getHeight() < 0) {
            this.theme.applyThematicBreakStyle(this.paint);
        } else {
            this.mStyle.apply(this.paint);
        }
        int strokeWidth = (int) (this.paint.getStrokeWidth() + 0.5f);
        if (i2 > 0) {
            width = canvas.getWidth();
        } else {
            width = i;
            i -= canvas.getWidth();
        }
        this.rect.set(i, iParagraphSpacing, width, strokeWidth + iParagraphSpacing);
        canvas.drawRect(this.rect, this.paint);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        TextView textViewTextViewOf;
        HorizonRuleStyle horizonRuleStyle = this.mStyle;
        if (horizonRuleStyle != null) {
            if ((horizonRuleStyle.paragraph().paragraphSpacing() > 0 || this.mStyle.paragraphSpacingBefore() > 0 || this.mStyle.getHeight() > 3) && selfStart(i, charSequence, this)) {
                int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
                int iParagraphSpacing = this.mStyle.paragraph().paragraphSpacing() + this.mStyle.paragraphSpacingBefore() + this.mStyle.getHeight();
                if ((charSequence instanceof Spanned) && (textViewTextViewOf = TextViewSpan.textViewOf((Spanned) charSequence)) != null) {
                    float lineSpacingMultiplier = textViewTextViewOf.getLineSpacingMultiplier();
                    if (lineSpacingMultiplier > 0.0f) {
                        iParagraphSpacing = (int) (iParagraphSpacing / lineSpacingMultiplier);
                        this.textViewMultiplier = lineSpacingMultiplier;
                    }
                }
                int iRound = Math.round(fontMetricsInt.descent * ((iParagraphSpacing * 1.0f) / i5));
                fontMetricsInt.descent = iRound;
                fontMetricsInt.ascent = iRound - iParagraphSpacing;
            }
        }
    }

    private static boolean selfStart(int i, CharSequence charSequence, Object obj) {
        return ((Spanned) charSequence).getSpanStart(obj) == i;
    }
}
