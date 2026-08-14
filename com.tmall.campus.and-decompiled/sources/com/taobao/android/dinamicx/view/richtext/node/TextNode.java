package com.taobao.android.dinamicx.view.richtext.node;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate;
import com.taobao.android.dinamicx.view.richtext.FontCache;
import com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate;
import com.taobao.android.dinamicx.view.richtext.node.RichTextNode;
import com.taobao.android.dinamicx.view.richtext.span.CloneableLongClickSpan;
import com.taobao.android.dinamicx.view.richtext.span.CloneableNoStyleClickSpan;
import com.taobao.android.dinamicx.view.richtext.span.CloneableShadowSpan;
import com.taobao.android.dinamicx.view.richtext.span.CloneableUnderlineSpan;
import com.taobao.android.dinamicx.view.richtext.span.EmptyPlaceSpan;
import com.taobao.android.dinamicx.view.richtext.span.RoundedBackgroundReplacementSpan;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TextNode implements RichTextNode {
    public static final int NONE_STRIKE_THROUGH = 0;
    public static final int NONE_UNDERLINE = 0;
    public static final String PADDING_TEXT = " ";
    private AssetManager mAssetManager;
    private int mBackgroundColor;
    private int mBorderColor;
    private int mBorderDashGap;
    private int mBorderDashWidth;
    private int mBorderType;
    private int[] mBorderWidths;
    private List<Object> mCachedSpans;
    private int[] mCornerRadii;
    private String mFont;
    private boolean mIsBold;
    private boolean mIsItalic;
    private String mLink;
    private CloneableNoStyleClickSpan mLinkClickableSpan;
    private CloneableLongClickSpan mLongPressClickSpan;
    private CloneableLongClickSpan mLongTapSpan;
    private RichTextNode.OnLinkTapListener mOnLinkTapListener;
    private RichTextNode.OnLongPressListener mOnLongPressListener;
    private RichTextNode.OnLongTapListener mOnLongTapListener;
    private RichTextNode.OnTapListener mOnTapListener;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    private String mPressData;
    private int mShadowColor;
    private float mShadowOffsetX;
    private float mShadowOffsetY;
    private float mShadowRadius;
    private int mStrikeThroughColor;
    private int mStrikeThroughStyle;
    private CloneableNoStyleClickSpan mTapSpan;
    private String mText;
    private Integer mTextColor;
    private int mTextSize;
    private int mUnderlineColor;
    private int mUnderlineStyle;

    private TextNode() {
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public List<Object> toSpans() {
        return toSpans(false);
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public List<Object> toSpans(boolean z) {
        if (!z || this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        }
        return this.mCachedSpans;
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    public Spanned toSpanned(boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.mPaddingLeft > 0) {
            spannableStringBuilder.append((CharSequence) PADDING_TEXT);
            spannableStringBuilder.setSpan(new EmptyPlaceSpan(this.mPaddingLeft), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        List<Object> spans = toSpans(z);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) getText());
        Iterator<Object> it = spans.iterator();
        while (it.hasNext()) {
            spannableStringBuilder.setSpan(it.next(), length, spannableStringBuilder.length(), 33);
        }
        if (this.mPaddingRight > 0) {
            spannableStringBuilder.append((CharSequence) PADDING_TEXT);
            spannableStringBuilder.setSpan(new EmptyPlaceSpan(this.mPaddingRight), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    private List<Object> generateSpans() {
        LinkedList linkedList = new LinkedList();
        if (this.mTextSize > 0) {
            linkedList.add(new AbsoluteSizeSpan(this.mTextSize, true));
        }
        if (this.mTextColor != null) {
            linkedList.add(new ForegroundColorSpan(this.mTextColor.intValue()));
        }
        if (this.mUnderlineStyle != 0) {
            linkedList.add(new CloneableUnderlineSpan(this.mUnderlineColor));
        }
        if (this.mStrikeThroughStyle != 0) {
            linkedList.add(new StrikethroughSpan());
        }
        if (this.mIsBold) {
            linkedList.add(new StyleSpan(1));
        }
        if (this.mIsItalic) {
            linkedList.add(new StyleSpan(2));
        }
        if (this.mBackgroundColor != 0) {
            linkedList.add(new BackgroundColorSpan(this.mBackgroundColor));
        }
        this.mLinkClickableSpan = new CloneableNoStyleClickSpan();
        this.mLongPressClickSpan = new CloneableLongClickSpan();
        this.mTapSpan = new CloneableNoStyleClickSpan();
        this.mLongTapSpan = new CloneableLongClickSpan();
        linkedList.add(this.mLinkClickableSpan);
        linkedList.add(this.mLongPressClickSpan);
        linkedList.add(this.mTapSpan);
        linkedList.add(this.mLongTapSpan);
        if (this.mOnLinkTapListener != null) {
            this.mLinkClickableSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.1
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    TextNode.this.mOnLinkTapListener.onLinkTap(TextNode.this.mLink);
                }
            });
        }
        if (this.mOnLongPressListener != null) {
            this.mLongPressClickSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.2
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    return TextNode.this.mOnLongPressListener.onLongPress(TextNode.this.mPressData);
                }
            });
        }
        if (this.mOnTapListener != null) {
            this.mTapSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.3
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    TextNode.this.mOnTapListener.onTap();
                }
            });
        }
        if (this.mOnLongTapListener != null) {
            this.mLongTapSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.4
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    TextNode.this.mOnLongTapListener.onLongTap();
                    return true;
                }
            });
        }
        if (this.mShadowRadius != 0.0f && this.mShadowColor != 0) {
            linkedList.add(new CloneableShadowSpan(this.mShadowRadius, this.mShadowOffsetX, this.mShadowOffsetY, this.mShadowColor));
        }
        if (this.mFont != null && this.mAssetManager != null && Build.VERSION.SDK_INT >= 28) {
            TextNode$$ExternalSyntheticApiModelOutline1.m78485m();
            FontCache fontCache = FontCache.getInstance();
            String str = this.mFont;
            linkedList.add(TextNode$$ExternalSyntheticApiModelOutline0.m78484m(fontCache.getOrPut(str, Typeface.createFromAsset(this.mAssetManager, str))));
        }
        if ((hasBorderWidth() && this.mBorderColor != 0) || (this.mBackgroundColor != 0 && (hasCornerRadii() || hasPadding()))) {
            linkedList.add(new RoundedBackgroundReplacementSpan(this.mTextColor, this.mBorderWidths, this.mBorderColor, this.mBorderType, this.mBorderDashWidth, this.mBorderDashGap, this.mBackgroundColor, this.mCornerRadii, this.mPaddingLeft, this.mPaddingRight, this.mPaddingTop, this.mPaddingBottom));
        }
        return linkedList;
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public String getText() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mPaddingLeft > 0 ? PADDING_TEXT : "");
        sb.append(this.mText);
        sb.append(this.mPaddingRight > 0 ? PADDING_TEXT : "");
        return sb.toString();
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    @Nullable
    public Integer getTextColor() {
        return this.mTextColor;
    }

    public boolean isIsBold() {
        return this.mIsBold;
    }

    public boolean isIsItalic() {
        return this.mIsItalic;
    }

    public String getFont() {
        return this.mFont;
    }

    public AssetManager getAssetManager() {
        return this.mAssetManager;
    }

    @Nullable
    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    @Nullable
    public int getBorderColor() {
        return this.mBorderColor;
    }

    public int[] getBorderWidth() {
        return this.mBorderWidths;
    }

    public int[] getCornerRadii() {
        return this.mCornerRadii;
    }

    public int getUnderlineStyle() {
        return this.mUnderlineStyle;
    }

    public int getUnderlineColor() {
        return this.mUnderlineColor;
    }

    public int getStrikethroughStyle() {
        return this.mStrikeThroughStyle;
    }

    public int getStrikeThroughColor() {
        return this.mStrikeThroughColor;
    }

    @Nullable
    public String getLink() {
        return this.mLink;
    }

    @Nullable
    public Object getPressData() {
        return this.mPressData;
    }

    @Nullable
    public RichTextNode.OnLinkTapListener getOnLinkTapListener() {
        return this.mOnLinkTapListener;
    }

    @Nullable
    public RichTextNode.OnLongPressListener getOnLongPresslistener() {
        return this.mOnLongPressListener;
    }

    public float getShadowOffsetX() {
        return this.mShadowOffsetX;
    }

    public float getShadowOffsetY() {
        return this.mShadowOffsetY;
    }

    @Nullable
    public int getShadowColor() {
        return this.mShadowColor;
    }

    public float getShadowRadius() {
        return this.mShadowRadius;
    }

    public void setOnTapListener(RichTextNode.OnTapListener onTapListener) {
        this.mOnTapListener = onTapListener;
        this.mTapSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.5
            @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
            public void onClick(@NonNull View view) {
                TextNode.this.mOnTapListener.onTap();
            }
        });
    }

    public void setOnLongTapListener(RichTextNode.OnLongTapListener onLongTapListener) {
        this.mOnLongTapListener = onLongTapListener;
        this.mLongTapSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.6
            @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
            public boolean onLongClick(@NonNull View view) {
                TextNode.this.mOnLongTapListener.onLongTap();
                return true;
            }
        });
    }

    public void setOnLinkTapListener(RichTextNode.OnLinkTapListener onLinkTapListener) {
        this.mOnLinkTapListener = onLinkTapListener;
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        } else {
            this.mLinkClickableSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.7
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    TextNode.this.mOnLinkTapListener.onLinkTap(TextNode.this.mLink);
                }
            });
        }
    }

    public void setOnLongPressListener(RichTextNode.OnLongPressListener onLongPressListener) {
        this.mOnLongPressListener = onLongPressListener;
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        } else {
            this.mLongPressClickSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.TextNode.8
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    return TextNode.this.mOnLongPressListener.onLongPress(TextNode.this.mPressData);
                }
            });
        }
    }

    private boolean hasBorderWidth() {
        int[] iArr = this.mBorderWidths;
        if (iArr != null && iArr.length == 4) {
            for (int i : iArr) {
                if (i > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCornerRadii() {
        int[] iArr = this.mCornerRadii;
        if (iArr != null && iArr.length == 4) {
            for (int i : iArr) {
                if (i > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasPadding() {
        return this.mPaddingLeft > 0 || this.mPaddingRight > 0 || this.mPaddingTop > 0 || this.mPaddingBottom > 0;
    }

    public static class Builder {
        private final DinamicXEngine engine;
        private AssetManager mAssetManager;
        private int mBackgroundColor;
        private int mBorderColor;
        private int mBorderDashGap;
        private int mBorderDashWidth;
        private int mBorderType;
        private int[] mBorderWidths;
        private int[] mCornerRadii;
        private int mCornerRadius;
        private String mFont;
        private boolean mIsBold;
        private boolean mIsItalic;
        private String mLink;
        private RichTextNode.OnLinkTapListener mOnLinkTapListener;
        private RichTextNode.OnLongPressListener mOnLongPressListener;
        private RichTextNode.OnLongTapListener mOnLongTapListener;
        private RichTextNode.OnTapListener mOnTapListener;
        private int mPaddingBottom;
        private int mPaddingLeft;
        private int mPaddingRight;
        private int mPaddingTop;
        private String mPressData;
        private int mShadowColor;
        private float mShadowOffsetX;
        private float mShadowOffsetY;
        private float mShadowRadius;
        private int mStrikeThroughColor;
        private String mText;
        private Integer mTextColor;
        private int mTextSize;
        private int mUnderlineColor;
        private int mUnderlineStyle = 0;
        private int mStrikeThroughStyle = 0;

        public Builder(String str, DinamicXEngine dinamicXEngine) {
            this.mText = str;
            this.engine = dinamicXEngine;
        }

        @NonNull
        public TextNode build() {
            int i;
            int iMax;
            int iMax2;
            TextNode textNode = new TextNode();
            textNode.mText = this.mText;
            textNode.mTextSize = this.mTextSize;
            textNode.mTextColor = this.mTextColor;
            textNode.mIsBold = this.mIsBold;
            textNode.mIsItalic = this.mIsItalic;
            textNode.mFont = this.mFont;
            textNode.mAssetManager = this.mAssetManager;
            textNode.mBackgroundColor = this.mBackgroundColor;
            textNode.mBorderColor = this.mBorderColor;
            textNode.mBorderType = this.mBorderType;
            textNode.mUnderlineColor = this.mUnderlineColor;
            textNode.mUnderlineStyle = this.mUnderlineStyle;
            textNode.mStrikeThroughColor = this.mStrikeThroughColor;
            textNode.mStrikeThroughStyle = this.mStrikeThroughStyle;
            textNode.mLink = this.mLink;
            textNode.mPressData = this.mPressData;
            textNode.mOnLinkTapListener = this.mOnLinkTapListener;
            textNode.mOnLongPressListener = this.mOnLongPressListener;
            textNode.mOnTapListener = this.mOnTapListener;
            textNode.mOnLongTapListener = this.mOnLongTapListener;
            textNode.mShadowColor = this.mShadowColor;
            textNode.mShadowOffsetX = this.mShadowOffsetX;
            textNode.mShadowOffsetY = this.mShadowOffsetY;
            textNode.mShadowRadius = this.mShadowRadius;
            textNode.mPaddingLeft = this.mPaddingLeft;
            textNode.mPaddingRight = this.mPaddingRight;
            textNode.mPaddingTop = this.mPaddingTop;
            textNode.mPaddingBottom = this.mPaddingBottom;
            textNode.mBorderWidths = this.mBorderWidths;
            int i2 = this.mCornerRadius;
            if (i2 > 0) {
                textNode.mCornerRadii = new int[]{i2, i2, i2, i2};
            } else {
                textNode.mCornerRadii = this.mCornerRadii;
            }
            int i3 = 0;
            if (this.mBorderType == 1) {
                if (this.mBorderDashWidth <= -1 && DinamicXEngine.getApplicationContext() != null) {
                    iMax = DXScreenTool.ap2px(this.engine, DinamicXEngine.getApplicationContext(), 6.0f);
                } else {
                    iMax = Math.max(0, this.mBorderDashWidth);
                }
                if (this.mBorderDashGap <= -1 && DinamicXEngine.getApplicationContext() != null) {
                    iMax2 = DXScreenTool.ap2px(this.engine, DinamicXEngine.getApplicationContext(), 4.0f);
                } else {
                    iMax2 = Math.max(0, this.mBorderDashGap);
                }
                int i4 = iMax2;
                i3 = iMax;
                i = i4;
            } else {
                i = 0;
            }
            textNode.mBorderDashWidth = i3;
            textNode.mBorderDashGap = i;
            return textNode;
        }

        public Builder setText(@NonNull String str) {
            this.mText = str;
            return this;
        }

        public Builder setTextSize(int i) {
            this.mTextSize = i;
            return this;
        }

        public Builder setTextColor(int i) {
            this.mTextColor = Integer.valueOf(i);
            return this;
        }

        public Builder setIsBold(boolean z) {
            this.mIsBold = z;
            return this;
        }

        public Builder setIsItalic(boolean z) {
            this.mIsItalic = z;
            return this;
        }

        public Builder setFont(AssetManager assetManager, String str) {
            this.mFont = str;
            this.mAssetManager = assetManager;
            return this;
        }

        public Builder setBackgroundColor(int i) {
            this.mBackgroundColor = i;
            return this;
        }

        public Builder setBorderColor(int i) {
            this.mBorderColor = i;
            return this;
        }

        public Builder setBorderWidths(int[] iArr) {
            this.mBorderWidths = iArr;
            return this;
        }

        public Builder setBorderType(int i) {
            this.mBorderType = i;
            return this;
        }

        public Builder setBorderDashWidth(int i) {
            this.mBorderDashWidth = i;
            return this;
        }

        public Builder setBorderDashGap(int i) {
            this.mBorderDashGap = i;
            return this;
        }

        public Builder setCornerRadius(int i) {
            this.mCornerRadius = i;
            return this;
        }

        public Builder setCornerRadii(int[] iArr) {
            this.mCornerRadii = iArr;
            return this;
        }

        public Builder setUnderlineStyle(int i) {
            this.mUnderlineStyle = i;
            return this;
        }

        public Builder setUnderlineColor(int i) {
            this.mUnderlineColor = i;
            return this;
        }

        public Builder setStrikeThroughStyle(int i) {
            this.mStrikeThroughStyle = i;
            return this;
        }

        public Builder setStrikeThroughColor(int i) {
            this.mStrikeThroughColor = i;
            return this;
        }

        public Builder setLink(@NonNull String str) {
            this.mLink = str;
            return this;
        }

        public Builder setPressData(String str) {
            this.mPressData = str;
            return this;
        }

        public Builder setOnLinkTapListener(RichTextNode.OnLinkTapListener onLinkTapListener) {
            this.mOnLinkTapListener = onLinkTapListener;
            return this;
        }

        public Builder setOnLongPressListener(RichTextNode.OnLongPressListener onLongPressListener) {
            this.mOnLongPressListener = onLongPressListener;
            return this;
        }

        public Builder setOnTapListener(RichTextNode.OnTapListener onTapListener) {
            this.mOnTapListener = onTapListener;
            return this;
        }

        public Builder setOnLongTapListener(RichTextNode.OnLongTapListener onLongTapListener) {
            this.mOnLongTapListener = onLongTapListener;
            return this;
        }

        public Builder setShadowOffsetX(float f) {
            this.mShadowOffsetX = f;
            return this;
        }

        public Builder setShadowOffsetY(float f) {
            this.mShadowOffsetY = f;
            return this;
        }

        public Builder setShadowColor(int i) {
            this.mShadowColor = i;
            return this;
        }

        public Builder setShadowRadius(float f) {
            this.mShadowRadius = f;
            return this;
        }

        public Builder setPaddingLeft(int i) {
            this.mPaddingLeft = i;
            return this;
        }

        public Builder setPaddingRight(int i) {
            this.mPaddingRight = i;
            return this;
        }

        public Builder setPaddingTop(int i) {
            this.mPaddingTop = i;
            return this;
        }

        public Builder setPaddingBottom(int i) {
            this.mPaddingBottom = i;
            return this;
        }
    }
}
