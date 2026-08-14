package io.noties.markwon.core;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fluid.afm.styles.BlockQuoteStyle;
import com.fluid.afm.styles.BulletStyle;
import com.fluid.afm.styles.CodeStyle;
import com.fluid.afm.styles.FootnoteStyle;
import com.fluid.afm.styles.HorizonRuleStyle;
import com.fluid.afm.styles.LinkStyle;
import com.fluid.afm.styles.MarkdownStyles;
import com.fluid.afm.styles.OrderStyle;
import com.fluid.afm.styles.ParagraphStyle;
import com.fluid.afm.styles.TableStyle;
import com.fluid.afm.styles.TitleStyle;
import com.fluid.afm.styles.UnderlineStyle;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.MarkwonPlugin;
import io.noties.markwon.utils.ColorUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class MarkwonTheme {
    protected static final int BLOCK_QUOTE_DEF_COLOR_ALPHA = 25;
    public static final int CODE_BLOCK_HEADER_HEIGHT = Utils.dpToPx(40.0f);
    protected static final float CODE_DEF_TEXT_SIZE_RATIO = 0.87f;
    public static final int THEMATIC_BREAK_DEF_ALPHA = 25;
    private static final float THEMATIC_BREAK_DEF_WIDTH = 5.0f;
    private BulletStyle baseBullet;
    private OrderStyle baseOrder;
    private BlockQuoteStyle blockQuote;
    private Map<Integer, BulletStyle> bulletStyles;
    private CodeStyle code;
    private FootnoteStyle footnote;
    private HorizonRuleStyle horizonRule;
    private LinkStyle link;
    private Map<Integer, OrderStyle> orderStyles;
    private ParagraphStyle paragraph;
    private TableStyle table;
    private final TextView textView;
    private TitleStyle[] titleStyles;
    private UnderlineStyle underline;

    @NonNull
    public static Builder emptyBuilder() {
        return new Builder();
    }

    @NonNull
    public static Builder builder(@NonNull MarkwonTheme markwonTheme) {
        return new Builder(markwonTheme);
    }

    @NonNull
    public static Builder builderWithDefaults(@NonNull Context context) {
        return new Builder();
    }

    public MarkwonTheme(@NonNull Builder builder) {
        this.textView = builder.textView;
        updateStyles(builder.mProductStyles);
    }

    public void updateStyles(MarkdownStyles markdownStyles) {
        this.paragraph = markdownStyles.paragraphStyle();
        this.horizonRule = markdownStyles.horizonRuleStyle();
        this.link = markdownStyles.linkStyle();
        this.table = markdownStyles.tableStyle();
        this.titleStyles = markdownStyles.titleStyles();
        this.orderStyles = markdownStyles.getOrderStylesMap();
        this.baseOrder = markdownStyles.getBaseOrderStyle();
        this.bulletStyles = markdownStyles.getBulletStylesMap();
        this.baseBullet = markdownStyles.getBaseBulletStyle();
        this.footnote = markdownStyles.getFootnoteStyle();
        this.blockQuote = markdownStyles.blockQuoteStyle();
        this.code = markdownStyles.codeStyle();
        this.underline = markdownStyles.underlineStyle();
    }

    public UnderlineStyle underlineStyle() {
        return this.underline;
    }

    public BlockQuoteStyle blockQuoteStyle() {
        return this.blockQuote;
    }

    public LinkStyle linkStyle() {
        return this.link;
    }

    public FootnoteStyle footnoteStyle() {
        return this.footnote;
    }

    public CodeStyle codeStyle() {
        return this.code;
    }

    public TextView getTextView() {
        return this.textView;
    }

    public void applyLinkStyle(@NonNull TextPaint textPaint, int i, boolean z, String str) {
        textPaint.setUnderlineText(this.link.underline());
        if (i != 0) {
            textPaint.setColor(i);
        } else if (this.link.fontColor() != 0) {
            textPaint.setColor(this.link.fontColor());
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
        if (z || this.link.isBold()) {
            textPaint.setFakeBoldText(true);
        }
        if (TextUtils.equals("none", str)) {
            textPaint.setUnderlineText(false);
            return;
        }
        if (TextUtils.equals("line-through", str)) {
            textPaint.setUnderlineText(false);
            textPaint.setStrikeThruText(true);
        } else if (TextUtils.equals("underline", str)) {
            textPaint.setUnderlineText(true);
        } else {
            textPaint.setUnderlineText(this.link.underline());
        }
    }

    public void applyLinkStyle(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.link.underline());
        if (this.link.fontColor() != 0) {
            textPaint.setColor(this.link.fontColor());
        }
        if (this.link.isBold()) {
            textPaint.setFakeBoldText(true);
        }
    }

    public void applyLinkStyle(@NonNull Paint paint) {
        paint.setUnderlineText(this.link.underline());
        if (this.link.fontColor() != 0) {
            paint.setColor(this.link.fontColor());
        } else if (paint instanceof TextPaint) {
            paint.setColor(((TextPaint) paint).linkColor);
        }
    }

    public void applyBlockQuoteStyle(@NonNull Paint paint) {
        int iLineColor = this.blockQuote.lineColor();
        if (iLineColor == 0) {
            iLineColor = ColorUtils.applyAlpha(paint.getColor(), 25);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iLineColor);
    }

    public int getCodeBlockMargin() {
        return this.code.blockLeading();
    }

    public int getInlineCodeTextColor() {
        return this.code.inlineFontColor();
    }

    public void applyInlineCodeTextStyle(@NonNull Paint paint) {
        paint.setTextSize(this.code.inlineFontSize());
        paint.setColor(this.code.inlineFontColor());
        paint.setTypeface(this.code.codeTypeface());
    }

    public void applyCodeBlockTextStyle(@NonNull Paint paint) {
        int iCodeFontColor = this.code.codeFontColor();
        Typeface typefaceCodeTypeface = this.code.codeTypeface();
        int iCodeFontSize = this.code.codeFontSize();
        if (iCodeFontColor != 0) {
            paint.setColor(iCodeFontColor);
        }
        if (typefaceCodeTypeface != null) {
            paint.setTypeface(typefaceCodeTypeface);
            if (iCodeFontSize > 0) {
                paint.setTextSize(iCodeFontSize);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        if (iCodeFontSize > 0) {
            paint.setTextSize(iCodeFontSize);
        } else {
            paint.setTextSize(paint.getTextSize() * CODE_DEF_TEXT_SIZE_RATIO);
        }
    }

    public void applyCodeBackgroundColor(@NonNull Paint paint) {
        paint.setColor(this.code.codeBackgroundColor());
    }

    public void applyInlineCodeBackgroundColor(@NonNull Paint paint) {
        paint.setColor(this.code.inlineBackgroundColor());
    }

    public int getCodeBackgroundRadius() {
        return this.code.codeBackgroundRadius();
    }

    public int getCodeBlockBackgroundColor(@NonNull Paint paint) {
        return this.code.codeBackgroundColor();
    }

    public void applyThematicBreakStyle(@NonNull Paint paint) {
        paint.setColor(this.horizonRule.getColor() == 0 ? ColorUtils.applyAlpha(paint.getColor(), 25) : this.horizonRule.getColor());
        paint.setStyle(Paint.Style.FILL);
        if (this.horizonRule.getHeight() >= 0) {
            paint.setStrokeWidth(this.horizonRule.getHeight());
        } else {
            paint.setStrokeWidth(5.0f);
        }
    }

    public int getParagraphBreakHeight() {
        return this.paragraph.paragraphSpacing();
    }

    public TitleStyle getTitleStyle(int i) {
        return this.titleStyles[i - 1];
    }

    public TitleStyle getTitleStyles(int i) {
        return this.titleStyles[i];
    }

    public BulletStyle getBulletStyle(int i) {
        BulletStyle bulletStyle = this.bulletStyles.get(Integer.valueOf(i));
        if (bulletStyle != null) {
            return bulletStyle;
        }
        if (this.baseBullet == null) {
            this.baseBullet = BulletStyle.create();
        }
        return this.baseBullet;
    }

    public TableStyle getTableStyle() {
        return this.table;
    }

    public OrderStyle orderBean(int i) {
        OrderStyle orderStyle = this.orderStyles.get(Integer.valueOf(i));
        if (orderStyle != null) {
            return orderStyle;
        }
        if (this.baseOrder == null) {
            this.baseOrder = OrderStyle.create();
        }
        return this.baseOrder;
    }

    public LinkStyle getLinkStyles() {
        return this.link;
    }

    public HorizonRuleStyle getHorizonRule() {
        return this.horizonRule;
    }

    public static class Builder {
        private MarkdownStyles mProductStyles;
        private TextView textView;

        public Builder() {
        }

        public Builder(@NonNull MarkwonTheme markwonTheme) {
            this.textView = markwonTheme.getTextView();
            this.mProductStyles = new MarkdownStyles().paragraphStyle(markwonTheme.paragraph).codeStyle(markwonTheme.code).linkStyle(markwonTheme.link).blockQuoteStyle(markwonTheme.blockQuote).horizonRuleStyle(markwonTheme.horizonRule).tableStyle(markwonTheme.table).setTitleStyles(markwonTheme.titleStyles).setOrderStyles(markwonTheme.orderStyles).setBaseOrderStyle(markwonTheme.baseOrder).setBulletStyles(markwonTheme.bulletStyles).baseBulletStyle(markwonTheme.baseBullet).footnoteStyle(markwonTheme.footnote).underlineStyle(markwonTheme.underline);
        }

        public Builder setTextView(TextView textView) {
            this.textView = textView;
            return this;
        }

        public Builder setStyles(MarkdownStyles markdownStyles) {
            this.mProductStyles = markdownStyles;
            return this;
        }

        @NonNull
        public MarkwonTheme build(List<MarkwonPlugin> list) {
            if (list != null) {
                Iterator<MarkwonPlugin> it = list.iterator();
                while (it.hasNext()) {
                    it.next().configureTheme(this);
                }
            }
            return new MarkwonTheme(this);
        }
    }
}
