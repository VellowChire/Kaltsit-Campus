package io.noties.markwon.core.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.fluid.afm.icon.DrawableWrapper;
import com.fluid.afm.span.BaseIconTextSpan;
import com.fluid.afm.styles.TitleStyle;
import io.noties.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes8.dex */
public class HeadingSpan extends BaseIconTextSpan {
    private final int level;
    private TitleStyle style;
    private final MarkwonTheme theme;

    public HeadingSpan(@NonNull MarkwonTheme markwonTheme, @IntRange(from = 1, m29to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i) {
        super(markwonTheme.getTextView());
        this.theme = markwonTheme;
        this.level = i;
        this.style = markwonTheme.getTitleStyles(i - 1);
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public String getImageUrl() {
        TitleStyle titleStyle = this.style;
        if (titleStyle != null) {
            return titleStyle.icon();
        }
        return "";
    }

    @Override // com.fluid.afm.span.BaseIconTextSpan
    public void applyStyle(TextPaint textPaint) {
        TitleStyle titleStyles = this.theme.getTitleStyles(this.level - 1);
        this.style = titleStyles;
        titleStyles.apply(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        TitleStyle titleStyle = this.style;
        if (titleStyle == null || !z || TextUtils.isEmpty(titleStyle.icon())) {
            return 0;
        }
        return this.realTextSize;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        DrawableWrapper drawableWrapper;
        if (!z || (drawableWrapper = this.mDrawableWrapper) == null || drawableWrapper.getDrawable() == null) {
            return;
        }
        canvas.save();
        canvas.translate(i, i4 - this.iconOffset);
        this.mDrawableWrapper.getDrawable().draw(canvas);
        canvas.restore();
    }

    public int getLevel() {
        return this.level;
    }
}
