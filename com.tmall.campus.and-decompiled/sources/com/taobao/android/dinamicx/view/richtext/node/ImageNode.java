package com.taobao.android.dinamicx.view.richtext.node;

import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate;
import com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate;
import com.taobao.android.dinamicx.view.richtext.node.RichTextNode;
import com.taobao.android.dinamicx.view.richtext.span.CloneableLongClickSpan;
import com.taobao.android.dinamicx.view.richtext.span.CloneableNoStyleClickSpan;
import com.taobao.android.dinamicx.view.richtext.span.CloneableResizedImageSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ImageNode implements RichTextNode {
    private static final String NO_URL_TEXT = "[image]";
    private volatile List<Object> mCachedSpans;
    private CloneableNoStyleClickSpan mClickableSpan;
    private int mCornerRadius;
    private int mHeight;
    private String mLink;
    private CloneableLongClickSpan mLongClickSpan;
    private CloneableLongClickSpan mLongTapSpan;
    private RichTextNode.OnLinkTapListener mOnLinkTapListener;
    private RichTextNode.OnLongPressListener mOnLongPressListener;
    private RichTextNode.OnLongTapListener mOnLongTapListener;
    private RichTextNode.OnTapListener mOnTapListener;
    private String mPressData;
    private double mRadio;
    private CloneableNoStyleClickSpan mTapSpan;
    private int mWidth;
    private int oriHeight;
    private double oriRadio;
    private int oriWidth;

    private ImageNode() {
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public List<Object> toSpans() {
        return toSpans(false);
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public List<Object> toSpans(boolean z) {
        if (this.mCachedSpans == null || z) {
            this.mCachedSpans = generateSpans();
        }
        return this.mCachedSpans;
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    public Spanned toSpanned(boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<Object> spans = toSpans(z);
        spannableStringBuilder.append((CharSequence) getText());
        Iterator<Object> it = spans.iterator();
        while (it.hasNext()) {
            spannableStringBuilder.setSpan(it.next(), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public void setImage(Bitmap bitmap) {
        int i;
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        }
        for (Object obj : this.mCachedSpans) {
            if (obj instanceof CloneableResizedImageSpan) {
                if (DXConfigCenter.isEnableImageSpanAdaptiveRadio() && this.oriRadio <= 0.0d) {
                    double width = ((double) bitmap.getWidth()) / ((double) bitmap.getHeight());
                    this.oriRadio = width;
                    this.mRadio = width;
                    int i2 = this.oriWidth;
                    if (i2 <= 0 && (i = this.oriHeight) > 0) {
                        int iRound = (int) Math.round(width * ((double) i));
                        this.oriWidth = iRound;
                        this.mWidth = iRound;
                        ((CloneableResizedImageSpan) obj).setWidth(iRound);
                    } else if (this.oriHeight <= 0 && i2 > 0) {
                        int iRound2 = (int) Math.round(((double) i2) / width);
                        this.oriHeight = iRound2;
                        this.mHeight = iRound2;
                        ((CloneableResizedImageSpan) obj).setHeight(iRound2);
                    }
                }
                ((CloneableResizedImageSpan) obj).refreshDrawable(bitmap, this.mCornerRadius);
                return;
            }
        }
    }

    private List<Object> generateSpans() {
        int i;
        ArrayList arrayList = new ArrayList();
        if (this.mRadio <= 0.0d) {
            this.mRadio = 1.0d;
        }
        int i2 = this.mWidth;
        if (i2 <= 0 && (i = this.mHeight) > 0) {
            this.mWidth = (int) Math.round(this.mRadio * ((double) i));
        } else if (this.mHeight <= 0 && i2 > 0) {
            this.mHeight = (int) Math.round(((double) i2) / this.mRadio);
        }
        arrayList.add(new CloneableResizedImageSpan(Math.max(0, this.mWidth), Math.max(0, this.mHeight)));
        this.mClickableSpan = new CloneableNoStyleClickSpan();
        this.mLongClickSpan = new CloneableLongClickSpan();
        this.mTapSpan = new CloneableNoStyleClickSpan();
        this.mLongTapSpan = new CloneableLongClickSpan();
        arrayList.add(this.mClickableSpan);
        arrayList.add(this.mLongClickSpan);
        arrayList.add(this.mTapSpan);
        arrayList.add(this.mLongTapSpan);
        if (this.mOnLinkTapListener != null) {
            this.mClickableSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.1
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    ImageNode.this.mOnLinkTapListener.onLinkTap(ImageNode.this.mLink);
                }
            });
        }
        if (this.mOnLongPressListener != null) {
            this.mLongClickSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.2
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    return ImageNode.this.mOnLongPressListener.onLongPress(ImageNode.this.mPressData);
                }
            });
        }
        if (this.mOnTapListener != null) {
            this.mTapSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.3
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    ImageNode.this.mOnTapListener.onTap();
                }
            });
        }
        if (this.mOnLongTapListener != null) {
            this.mLongTapSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.4
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    ImageNode.this.mOnLongTapListener.onLongTap();
                    return true;
                }
            });
        }
        return arrayList;
    }

    @Override // com.taobao.android.dinamicx.view.richtext.node.RichTextNode
    @NonNull
    public String getText() {
        return NO_URL_TEXT;
    }

    public int getWidth() {
        initWH();
        return this.mWidth;
    }

    public int getHeight() {
        initWH();
        return this.mHeight;
    }

    public double getRadio() {
        return this.mRadio;
    }

    public String getLink() {
        return this.mLink;
    }

    public Object getPressData() {
        return this.mPressData;
    }

    public RichTextNode.OnLinkTapListener getOnLinkTapListener() {
        return this.mOnLinkTapListener;
    }

    public RichTextNode.OnLongPressListener getOnLongPressListener() {
        return this.mOnLongPressListener;
    }

    public void setOnTapListener(RichTextNode.OnTapListener onTapListener) {
        this.mOnTapListener = onTapListener;
        this.mTapSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.5
            @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
            public void onClick(@NonNull View view) {
                ImageNode.this.mOnTapListener.onTap();
            }
        });
    }

    public void setOnLongTapListener(RichTextNode.OnLongTapListener onLongTapListener) {
        this.mOnLongTapListener = onLongTapListener;
        this.mLongTapSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.6
            @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
            public boolean onLongClick(@NonNull View view) {
                ImageNode.this.mOnLongTapListener.onLongTap();
                return true;
            }
        });
    }

    public void setOnLinkTapListener(RichTextNode.OnLinkTapListener onLinkTapListener) {
        this.mOnLinkTapListener = onLinkTapListener;
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        } else {
            this.mClickableSpan.setClickDelegate(new ClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.7
                @Override // com.taobao.android.dinamicx.view.richtext.ClickSpanDelegate
                public void onClick(@NonNull View view) {
                    ImageNode.this.mOnLinkTapListener.onLinkTap(ImageNode.this.mLink);
                }
            });
        }
    }

    public void setOnLongPressListener(RichTextNode.OnLongPressListener onLongPressListener) {
        this.mOnLongPressListener = onLongPressListener;
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        } else {
            this.mLongClickSpan.setLongClickSpanDelegate(new LongClickSpanDelegate() { // from class: com.taobao.android.dinamicx.view.richtext.node.ImageNode.8
                @Override // com.taobao.android.dinamicx.view.richtext.LongClickSpanDelegate
                public boolean onLongClick(@NonNull View view) {
                    return ImageNode.this.mOnLongPressListener.onLongPress(ImageNode.this.mPressData);
                }
            });
        }
    }

    public void setAppendTransX(int i) {
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        }
        for (Object obj : this.mCachedSpans) {
            if (obj instanceof CloneableResizedImageSpan) {
                ((CloneableResizedImageSpan) obj).setAppendTransX(i);
            }
        }
    }

    public void setAppendTransY(int i) {
        setAppendTransY(i, false);
    }

    public void setAppendTransY(int i, boolean z) {
        if (this.mCachedSpans == null) {
            this.mCachedSpans = generateSpans();
        }
        for (Object obj : this.mCachedSpans) {
            if (obj instanceof CloneableResizedImageSpan) {
                CloneableResizedImageSpan cloneableResizedImageSpan = (CloneableResizedImageSpan) obj;
                if (z) {
                    i += cloneableResizedImageSpan.getAppendTransY();
                }
                cloneableResizedImageSpan.setAppendTransY(i);
            }
        }
    }

    private void initWH() {
        int i = this.mWidth;
        if (i >= 0 || this.mHeight <= 0) {
            if (i == 0) {
                this.mWidth = (int) Math.round(this.mRadio * ((double) this.mHeight));
            }
            if (this.mHeight == 0) {
                this.mHeight = (int) Math.round(((double) this.mWidth) / this.mRadio);
            }
        }
    }

    public static class Builder {
        private int mCornerRadius;
        private int mHeight;
        private String mLink;
        private RichTextNode.OnLinkTapListener mOnLinkTapListener;
        private RichTextNode.OnLongPressListener mOnLongPressListener;
        private RichTextNode.OnLongTapListener mOnLongTapListener;
        private RichTextNode.OnTapListener mOnTapListener;
        private String mPressData;
        private double mRadio;
        private int mWidth;

        public ImageNode build() {
            ImageNode imageNode = new ImageNode();
            imageNode.mWidth = this.mWidth;
            imageNode.oriWidth = this.mWidth;
            imageNode.mHeight = this.mHeight;
            imageNode.oriHeight = this.mHeight;
            imageNode.mRadio = this.mRadio;
            imageNode.oriRadio = this.mRadio;
            imageNode.mCornerRadius = this.mCornerRadius;
            imageNode.mLink = this.mLink;
            imageNode.mPressData = this.mPressData;
            imageNode.mOnLinkTapListener = this.mOnLinkTapListener;
            imageNode.mOnLongPressListener = this.mOnLongPressListener;
            imageNode.mOnTapListener = this.mOnTapListener;
            imageNode.mOnLongTapListener = this.mOnLongTapListener;
            return imageNode;
        }

        public Builder setWidth(int i) {
            this.mWidth = i;
            return this;
        }

        public Builder setHeight(int i) {
            this.mHeight = i;
            return this;
        }

        public Builder setRadio(double d) {
            this.mRadio = d;
            return this;
        }

        public Builder setLink(String str) {
            this.mLink = str;
            return this;
        }

        public Builder setCornerRadius(int i) {
            this.mCornerRadius = i;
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
    }
}
