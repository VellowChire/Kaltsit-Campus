package com.fluid.afm.styles;

import android.graphics.Typeface;
import com.fluid.afm.utils.ParseUtil;
import com.taobao.android.dinamicx.widget.DXScrollerIndicator;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownStyles {
    private ParagraphStyle paragraph = ParagraphStyle.create();
    private HorizonRuleStyle horizonRule = HorizonRuleStyle.create();
    private LinkStyle link = LinkStyle.create();
    private TableStyle table = TableStyle.create();
    private TitleStyle[] titleStyles = TitleStyle.TITLE_DEFAULT_SIZES;
    private Map<Integer, OrderStyle> orderStyles = new ConcurrentHashMap();
    private OrderStyle baseOrder = OrderStyle.create();
    private Map<Integer, BulletStyle> bulletStyles = new ConcurrentHashMap();
    private BulletStyle baseBullet = BulletStyle.create();
    private FootnoteStyle footnote = FootnoteStyle.create();
    private BlockQuoteStyle blockQuote = BlockQuoteStyle.create();
    private CodeStyle code = CodeStyle.create();
    private UnderlineStyle underline = UnderlineStyle.create(ParseUtil.parseDp("6rpx"), 2048292863);

    public MarkdownStyles paragraphStyle(ParagraphStyle paragraphStyle) {
        this.paragraph = paragraphStyle;
        return this;
    }

    public MarkdownStyles horizonRuleStyle(HorizonRuleStyle horizonRuleStyle) {
        this.horizonRule = horizonRuleStyle;
        return this;
    }

    public MarkdownStyles tableStyle(TableStyle tableStyle) {
        this.table = tableStyle;
        return this;
    }

    public MarkdownStyles setTitleStyles(TitleStyle[] titleStyleArr) {
        this.titleStyles = titleStyleArr;
        return this;
    }

    public MarkdownStyles setTitleStyle(int i, TitleStyle titleStyle) {
        if (i >= 0) {
            TitleStyle[] titleStyleArr = this.titleStyles;
            if (i < titleStyleArr.length) {
                if (titleStyleArr == TitleStyle.TITLE_DEFAULT_SIZES) {
                    TitleStyle[] titleStyleArr2 = new TitleStyle[6];
                    this.titleStyles = titleStyleArr2;
                    Arrays.fill(titleStyleArr2, TitleStyle.TITLE_DEFAULT);
                }
                this.titleStyles[i] = titleStyle;
            }
        }
        return this;
    }

    public Map<Integer, OrderStyle> getOrderStylesMap() {
        return this.orderStyles;
    }

    public MarkdownStyles setOrderStyles(Map<Integer, OrderStyle> map) {
        this.orderStyles = map;
        return this;
    }

    public OrderStyle getBaseOrderStyle() {
        return this.baseOrder;
    }

    public MarkdownStyles setBaseOrderStyle(OrderStyle orderStyle) {
        this.baseOrder = orderStyle;
        return this;
    }

    public MarkdownStyles setBulletStyles(Map<Integer, BulletStyle> map) {
        this.bulletStyles = map;
        return this;
    }

    public BulletStyle getBaseBulletStyle() {
        return this.baseBullet;
    }

    public Map<Integer, BulletStyle> getBulletStylesMap() {
        return this.bulletStyles;
    }

    public MarkdownStyles baseBulletStyle(BulletStyle bulletStyle) {
        this.baseBullet = bulletStyle;
        return this;
    }

    public FootnoteStyle getFootnoteStyle() {
        return this.footnote;
    }

    public MarkdownStyles footnoteStyle(FootnoteStyle footnoteStyle) {
        this.footnote = footnoteStyle;
        return this;
    }

    public CodeStyle codeStyle() {
        return this.code;
    }

    public MarkdownStyles codeStyle(CodeStyle codeStyle) {
        this.code = codeStyle;
        return this;
    }

    public UnderlineStyle underlineStyle() {
        return this.underline;
    }

    public MarkdownStyles underlineStyle(UnderlineStyle underlineStyle) {
        this.underline = underlineStyle;
        return this;
    }

    public BlockQuoteStyle blockQuoteStyle() {
        return this.blockQuote;
    }

    public MarkdownStyles blockQuoteStyle(BlockQuoteStyle blockQuoteStyle) {
        this.blockQuote = blockQuoteStyle;
        return this;
    }

    public TitleStyle[] titleStyles() {
        return this.titleStyles;
    }

    public ParagraphStyle paragraphStyle() {
        return this.paragraph;
    }

    public HorizonRuleStyle horizonRuleStyle() {
        return this.horizonRule;
    }

    public LinkStyle linkStyle() {
        return this.link;
    }

    public MarkdownStyles linkStyle(LinkStyle linkStyle) {
        this.link = linkStyle;
        return this;
    }

    public TableStyle tableStyle() {
        return this.table;
    }

    public static MarkdownStyles getDefaultStyles() {
        MarkdownStyles markdownStyles = new MarkdownStyles();
        markdownStyles.paragraphStyle(ParagraphStyle.create().fontSize(ParseUtil.parseDp("30rpx")).fontColor(-13421773).lineHeight(ParseUtil.parseDp("48rpx")).paragraphSpacing(ParseUtil.parseDp("10px"))).horizonRuleStyle(HorizonRuleStyle.create(ParseUtil.parseDp("0.5px"), -1907213, ParseUtil.parseDp("16px"), ParseUtil.parseDp("6px"))).linkStyle(LinkStyle.create().underline(false).fontColor(-15558949)).setBaseOrderStyle(OrderStyle.create().leading(ParseUtil.parseDp("1px")).isBold(true).leadingSpacing(ParseUtil.parseDp("5px"))).baseBulletStyle(BulletStyle.create().leading(ParseUtil.parseDp("1px")).leadingSpacing(ParseUtil.parseDp("8px")).setShape(new Shape().setColor(-15527618).setType(0).setSize(ParseUtil.parseDp("5px")))).footnoteStyle(FootnoteStyle.create(-6710887, 337591139).isBold(true).size(ParseUtil.parseDp("32rpx")).fontSize(ParseUtil.parseDp("20rpx"))).blockQuoteStyle(BlockQuoteStyle.create().lineColor(-1118482).fontColor(-6710887).lineWidth(ParseUtil.parseDp("4px")).lineCornerRadius(ParseUtil.parseDp("2px")).lineMargin(ParseUtil.parseDp("40rpx"))).tableStyle(TableStyle.create().tableBlockRadius(ParseUtil.parseDp("24rpx")).fontColor(-13421773).titleFontColor(-6710887).titleBackgroundColor(-1183757).titleFontSize(ParseUtil.parseDp("30rpx")).headerBackgroundColor(-591879).headerFontSize(ParseUtil.parseDp("26rpx")).titleBackgroundRadius(ParseUtil.parseDp("24rpx")).bodyBackgroundColor(-1).cellTopBottomPadding(ParseUtil.parseDp("6px")).bodyFontSize(ParseUtil.parseDp("26rpx")).drawBorder(true).borderColor(DXScrollerIndicator.DEFAULT_INDICATOR_BG_COLOR).borderWidth(ParseUtil.parseDp("1rpx"))).codeStyle(CodeStyle.create().inlineFontColor(-14057287).inlineFontSize(ParseUtil.parseDp("30rpx")).inlineCodeBackgroundColor(505363299).inlineCodeBackgroundRadius(ParseUtil.parseDp("8rpx")).inlinePaddingHorizontal(ParseUtil.parseDp("4rpx")).inlinePaddingVertical(ParseUtil.parseDp("3rpx")).codeFontColor(-13421773).codeFontSize(ParseUtil.parseDp("26rpx")).titleFontColor(-6710887).titleFontSize(ParseUtil.parseDp("26rpx")).borderColor(DXScrollerIndicator.DEFAULT_INDICATOR_BG_COLOR).borderWidth(ParseUtil.parseDp("1rpx")).lightIcon(true).drawBorder(true).codeTypeface(Typeface.MONOSPACE)).underlineStyle(UnderlineStyle.create(ParseUtil.parseDp("12rpx"), 2048292863)).setTitleStyle(0, TitleStyle.create(1.3f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"))).setTitleStyle(1, TitleStyle.create(1.2f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"))).setTitleStyle(2, TitleStyle.create(1.1f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"))).setTitleStyle(3, TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"))).setTitleStyle(4, TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px"))).setTitleStyle(5, TitleStyle.create(1.0f).paragraphSpacing(ParseUtil.parseDp("10px")).paragraphSpacingBefore(ParseUtil.parseDp("4px")));
        return markdownStyles;
    }
}
