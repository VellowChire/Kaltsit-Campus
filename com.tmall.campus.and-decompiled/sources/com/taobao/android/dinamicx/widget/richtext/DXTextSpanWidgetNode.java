package com.taobao.android.dinamicx.widget.richtext;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextLinkEvent;
import com.taobao.android.dinamicx.expression.event.DXRichTextPressEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.richtext.node.RichTextNode;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXTextSpanWidgetNode extends DXWidgetNode {
    public static final long DXTEXTSPAN_BORDERWIDTHBOTTOM = -7546047556260837628L;
    public static final long DXTEXTSPAN_BORDERWIDTHLEFT = 1317227382400967960L;
    public static final long DXTEXTSPAN_BORDERWIDTHRIGHT = 9159148641061676940L;
    public static final long DXTEXTSPAN_BORDERWIDTHTOP = 3321771109451140287L;
    public static final long DXTEXTSPAN_ENABLETEXTSIZESTRATEGY = 4822617398935994384L;
    public static final long DXTEXTSPAN_FONT = 34149272427L;
    public static final long DXTEXTSPAN_ISBOLD = 9423384817756195L;
    public static final long DXTEXTSPAN_ISITALIC = 3527554185889034042L;
    public static final long DXTEXTSPAN_ISTRUNCATED = -1735247218921453423L;
    public static final long DXTEXTSPAN_LINK = 35873943762L;
    public static final long DXTEXTSPAN_ONLINK = 9859228430928305L;
    public static final long DXTEXTSPAN_ONPRESS = 5176476879387311985L;
    public static final long DXTEXTSPAN_PRESS = 19050239308914L;
    public static final long DXTEXTSPAN_SHADOWCOLOR = -7272671779511765872L;
    public static final long DXTEXTSPAN_SHADOWOFFSET = -946588628814454279L;
    public static final long DXTEXTSPAN_SHADOWRADIUS = -946376925464026374L;
    public static final long DXTEXTSPAN_STRIKETHROUGHCOLOR = -5920401438808043356L;
    public static final long DXTEXTSPAN_STRIKETHROUGHSTYLE = -5902081368050436426L;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_DOUBLE = 3;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_NONE = 0;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_SINGLE = 1;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_THICK = 2;
    public static final long DXTEXTSPAN_TEXT = 38178040921L;
    public static final long DXTEXTSPAN_TEXTCOLOR = 5737767606580872653L;
    public static final long DXTEXTSPAN_TEXTSIZE = 6751005219504497256L;
    public static final long DXTEXTSPAN_TEXTSPAN = -2672364301597372865L;
    public static final long DXTEXTSPAN_TRUNCATESTRATEGY = -4543350806168160567L;
    public static final int DXTEXTSPAN_TRUNCATESTRATEGY_NONE = 0;
    public static final int DXTEXTSPAN_TRUNCATESTRATEGY_TRUNCATESTART = 1;
    public static final long DXTEXTSPAN_UNDERLINECOLOR = 2436253123551448787L;
    public static final long DXTEXTSPAN_UNDERLINESTYLE = 2437398193491227877L;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_DOUBLE = 3;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_NONE = 0;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_SINGLE = 1;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_THICK = 2;
    private String font;
    private boolean hasDeepCloneTextSpanStyle;
    private boolean isBold;
    private boolean isItalic;
    private boolean isTruncated;
    private String link;
    private TextNode mTextNode;
    private String text;
    private Integer textColor;
    private int textSize;
    TextSpanStyle textSpanStyle;
    private boolean enableTextSizeStrategy = true;
    private int truncateStrategy = 0;

    public class TextSpanStyle {
        int shadowColor;
        JSONArray shadowOffset;
        double shadowRadius;
        int strikethroughColor;
        int underlineColor;
        int underlineStyle = 0;
        int borderWidthBottom = -1;
        int borderWidthLeft = -1;
        int borderWidthRight = -1;
        int borderWidthTop = -1;
        int strikethroughStyle = 0;
        private String press = "none";

        public TextSpanStyle() {
        }

        public TextSpanStyle deepClone() {
            TextSpanStyle textSpanStyle = DXTextSpanWidgetNode.this.new TextSpanStyle();
            textSpanStyle.underlineColor = this.underlineColor;
            textSpanStyle.underlineStyle = this.underlineStyle;
            textSpanStyle.borderWidthBottom = this.borderWidthBottom;
            textSpanStyle.borderWidthLeft = this.borderWidthLeft;
            textSpanStyle.borderWidthRight = this.borderWidthRight;
            textSpanStyle.borderWidthTop = this.borderWidthTop;
            textSpanStyle.shadowColor = this.shadowColor;
            textSpanStyle.shadowOffset = this.shadowOffset;
            textSpanStyle.shadowRadius = this.shadowRadius;
            textSpanStyle.strikethroughColor = this.strikethroughColor;
            textSpanStyle.strikethroughStyle = this.strikethroughStyle;
            textSpanStyle.press = this.press;
            return textSpanStyle;
        }
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXTextSpanWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXTextSpanWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXTextSpanWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXTextSpanWidgetNode dXTextSpanWidgetNode = (DXTextSpanWidgetNode) dXWidgetNode;
        this.textSpanStyle = dXTextSpanWidgetNode.textSpanStyle;
        this.font = dXTextSpanWidgetNode.font;
        this.isBold = dXTextSpanWidgetNode.isBold;
        this.isItalic = dXTextSpanWidgetNode.isItalic;
        this.isTruncated = dXTextSpanWidgetNode.isTruncated;
        this.link = dXTextSpanWidgetNode.link;
        this.text = dXTextSpanWidgetNode.text;
        this.textColor = dXTextSpanWidgetNode.textColor;
        this.textSize = dXTextSpanWidgetNode.textSize;
        this.mTextNode = dXTextSpanWidgetNode.mTextNode;
        this.enableTextSizeStrategy = dXTextSpanWidgetNode.enableTextSizeStrategy;
        this.truncateStrategy = dXTextSpanWidgetNode.truncateStrategy;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
            return null;
        }
        return super.onCreateView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, final long j) {
        TextNode textNode = this.mTextNode;
        if (textNode == null) {
            if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
                return;
            }
            super.onBindEvent(context, view, j);
            return;
        }
        if (j == 9859228430928305L) {
            textNode.setOnLinkTapListener(new RichTextNode.OnLinkTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode.1
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLinkTapListener
                public void onLinkTap(String str) {
                    DXRichTextLinkEvent dXRichTextLinkEvent = new DXRichTextLinkEvent(j);
                    dXRichTextLinkEvent.setLink(str);
                    DXTextSpanWidgetNode.this.postEvent(dXRichTextLinkEvent);
                }
            });
            return;
        }
        if (j == 5176476879387311985L) {
            textNode.setOnLongPressListener(new RichTextNode.OnLongPressListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode.2
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLongPressListener
                public boolean onLongPress(String str) {
                    DXRichTextPressEvent dXRichTextPressEvent = new DXRichTextPressEvent(j);
                    dXRichTextPressEvent.setData(str);
                    DXTextSpanWidgetNode.this.postEvent(dXRichTextPressEvent);
                    return true;
                }
            });
            return;
        }
        if (j == DXHashConstant.DX_VIEWEVENT_ONTAP) {
            textNode.setOnTapListener(new RichTextNode.OnTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode.3
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnTapListener
                public void onTap() {
                    DXTextSpanWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
                }
            });
        } else if (j == DXHashConstant.DX_VIEWEVENT_ONLONGTAP) {
            textNode.setOnLongTapListener(new RichTextNode.OnLongTapListener() { // from class: com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode.4
                @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode.OnLongTapListener
                public void onLongTap() {
                    DXTextSpanWidgetNode.this.postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONLONGTAP));
                }
            });
        } else {
            if (DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
                return;
            }
            super.onBindEvent(context, view, j);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (j == -946588628814454279L) {
            setShadowOffset(jSONArray);
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == 34149272427L) {
            this.font = str;
            return;
        }
        if (j == 35873943762L) {
            this.link = str;
            return;
        }
        if (j == 19050239308914L) {
            setPress(str);
        } else if (j == 38178040921L) {
            this.text = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (j == -946376925464026374L) {
            setShadowRadius(d);
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 9423384817756195L) {
            this.isBold = i != 0;
            return;
        }
        if (j == 3527554185889034042L) {
            this.isItalic = i != 0;
            return;
        }
        if (j == -1735247218921453423L) {
            this.isTruncated = i != 0;
            return;
        }
        if (j == -7272671779511765872L) {
            setShadowColor(i);
            return;
        }
        if (j == -5920401438808043356L) {
            setStrikethroughColor(i);
            return;
        }
        if (j == -5902081368050436426L) {
            setStrikethroughStyle(i);
            return;
        }
        if (j == 5737767606580872653L) {
            this.textColor = Integer.valueOf(i);
            return;
        }
        if (j == 6751005219504497256L) {
            this.textSize = i;
            return;
        }
        if (j == 2436253123551448787L) {
            setUnderlineColor(i);
            return;
        }
        if (j == 2437398193491227877L) {
            setUnderlineStyle(i);
            return;
        }
        if (j == 4822617398935994384L) {
            this.enableTextSizeStrategy = i != 0;
            return;
        }
        if (j == DXTEXTSPAN_BORDERWIDTHBOTTOM) {
            setBorderWidthBottom(i);
            return;
        }
        if (j == DXTEXTSPAN_BORDERWIDTHLEFT) {
            setBorderWidthLeft(i);
            return;
        }
        if (j == DXTEXTSPAN_BORDERWIDTHRIGHT) {
            setBorderWidthRight(i);
            return;
        }
        if (j == DXTEXTSPAN_BORDERWIDTHTOP) {
            setBorderWidthTop(i);
        } else if (j == DXTEXTSPAN_TRUNCATESTRATEGY) {
            setTruncateStrategy(i);
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public String getDefaultValueForStringAttr(long j) {
        if (j == 19050239308914L) {
            return "none";
        }
        return super.getDefaultValueForStringAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == -5902081368050436426L || j == 2437398193491227877L) {
            return 0;
        }
        if (j == 5737767606580872653L) {
            return -16777216;
        }
        if (j == 4822617398935994384L) {
            return 1;
        }
        if (j == DXTEXTSPAN_BORDERWIDTHBOTTOM || j == DXTEXTSPAN_BORDERWIDTHLEFT || j == DXTEXTSPAN_BORDERWIDTHRIGHT || j == DXTEXTSPAN_BORDERWIDTHTOP) {
            return -1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public TextNode generateRichTextNode() {
        if (TextUtils.isEmpty(this.text)) {
            return null;
        }
        int borderWidthLeft = getBorderWidthLeft();
        int borderWidthTop = getBorderWidthTop();
        int borderWidthRight = getBorderWidthRight();
        int borderWidthBottom = getBorderWidthBottom();
        TextNode.Builder borderColor = new TextNode.Builder(this.text, getEngine()).setTextSize(this.textSize).setBackgroundColor(getBackGroundColor()).setBorderColor(getBorderColor());
        int[] iArr = new int[4];
        if (borderWidthLeft != 0) {
            borderWidthLeft = getBorderWidth();
        }
        iArr[0] = borderWidthLeft;
        if (borderWidthTop != 0) {
            borderWidthTop = getBorderWidth();
        }
        iArr[1] = borderWidthTop;
        if (borderWidthRight != 0) {
            borderWidthRight = getBorderWidth();
        }
        iArr[2] = borderWidthRight;
        if (borderWidthBottom != 0) {
            borderWidthBottom = getBorderWidth();
        }
        iArr[3] = borderWidthBottom;
        TextNode.Builder paddingBottom = borderColor.setBorderWidths(iArr).setBorderType(getBorderType()).setBorderDashWidth(getDashWidth()).setBorderDashGap(getDashGap()).setCornerRadius(getCornerRadius()).setCornerRadii(new int[]{getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom()}).setIsBold(this.isBold).setIsItalic(this.isItalic).setLink(this.link).setPressData(getPress()).setShadowRadius((float) getShadowRadius()).setShadowColor(getShadowColor()).setUnderlineColor(getUnderlineColor()).setUnderlineStyle(getUnderlineStyle()).setStrikeThroughColor(getStrikethroughColor()).setStrikeThroughStyle(getStrikethroughStyle()).setPaddingLeft(getPaddingLeft()).setPaddingRight(getPaddingRight()).setPaddingTop(getPaddingTop()).setPaddingBottom(getPaddingBottom());
        Integer num = this.textColor;
        if (num != null) {
            paddingBottom.setTextColor(num.intValue());
        }
        JSONArray shadowOffset = getShadowOffset();
        if (shadowOffset != null) {
            if (shadowOffset.size() >= 1) {
                paddingBottom.setShadowOffsetX(shadowOffset.getFloat(0).floatValue());
            }
            if (shadowOffset.size() >= 2) {
                paddingBottom.setShadowOffsetY(shadowOffset.getFloat(1).floatValue());
            }
        }
        if (getDXRuntimeContext() != null && getDXRuntimeContext().getContext() != null) {
            paddingBottom.setFont(getDXRuntimeContext().getContext().getAssets(), this.font);
        }
        TextNode textNodeBuild = paddingBottom.build();
        this.mTextNode = textNodeBuild;
        return textNodeBuild;
    }

    public String getFont() {
        return this.font;
    }

    public void setFont(String str) {
        this.font = str;
    }

    public boolean isBold() {
        return this.isBold;
    }

    public void setBold(boolean z) {
        this.isBold = z;
    }

    public boolean isItalic() {
        return this.isItalic;
    }

    public void setItalic(boolean z) {
        this.isItalic = z;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public String getPress() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle != null) {
            return textSpanStyle.press;
        }
        return "none";
    }

    public void setPress(String str) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.press = str;
    }

    public int getShadowColor() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0;
        }
        return textSpanStyle.shadowColor;
    }

    public void setShadowColor(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.shadowColor = i;
    }

    public JSONArray getShadowOffset() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return null;
        }
        return textSpanStyle.shadowOffset;
    }

    public void setShadowOffset(JSONArray jSONArray) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.shadowOffset = jSONArray;
    }

    public double getShadowRadius() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0.0d;
        }
        return textSpanStyle.shadowRadius;
    }

    public void setShadowRadius(double d) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.shadowRadius = d;
    }

    public int getStrikethroughColor() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0;
        }
        return textSpanStyle.strikethroughColor;
    }

    public void setStrikethroughColor(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.strikethroughColor = i;
    }

    public int getStrikethroughStyle() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0;
        }
        return textSpanStyle.strikethroughStyle;
    }

    public void setStrikethroughStyle(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.strikethroughStyle = i;
    }

    public int getBorderWidthBottom() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return -1;
        }
        return textSpanStyle.borderWidthBottom;
    }

    public void setBorderWidthBottom(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.borderWidthBottom = i;
    }

    public int getBorderWidthLeft() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return -1;
        }
        return textSpanStyle.borderWidthLeft;
    }

    public void setBorderWidthLeft(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.borderWidthLeft = i;
    }

    public int getBorderWidthRight() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return -1;
        }
        return textSpanStyle.borderWidthRight;
    }

    public void setBorderWidthRight(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.borderWidthRight = i;
    }

    public int getBorderWidthTop() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return -1;
        }
        return textSpanStyle.borderWidthTop;
    }

    public void setBorderWidthTop(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.borderWidthTop = i;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }

    public Integer getTextColor() {
        return this.textColor;
    }

    public void setTextColor(Integer num) {
        this.textColor = num;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public int getUnderlineColor() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0;
        }
        return textSpanStyle.underlineColor;
    }

    public void setUnderlineColor(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.underlineColor = i;
    }

    public int getUnderlineStyle() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            return 0;
        }
        return textSpanStyle.underlineStyle;
    }

    public void setUnderlineStyle(int i) {
        setSpanStyleBeforeCheck();
        this.textSpanStyle.underlineStyle = i;
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public void setTruncated(boolean z) {
        this.isTruncated = z;
    }

    public int getTruncateStrategy() {
        return this.truncateStrategy;
    }

    public void setTruncateStrategy(int i) {
        this.truncateStrategy = i;
    }

    public boolean isEnableTextSizeStrategy() {
        return this.enableTextSizeStrategy;
    }

    public void setEnableTextSizeStrategy(boolean z) {
        this.enableTextSizeStrategy = z;
    }

    public void setSpanStyleBeforeCheck() {
        TextSpanStyle textSpanStyle = this.textSpanStyle;
        if (textSpanStyle == null) {
            this.textSpanStyle = new TextSpanStyle();
            this.hasDeepCloneTextSpanStyle = true;
        } else {
            if (this.hasDeepCloneTextSpanStyle) {
                return;
            }
            this.textSpanStyle = textSpanStyle.deepClone();
            this.hasDeepCloneTextSpanStyle = true;
        }
    }
}
