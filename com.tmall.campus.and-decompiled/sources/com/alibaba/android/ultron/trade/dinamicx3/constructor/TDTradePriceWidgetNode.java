package com.alibaba.android.ultron.trade.dinamicx3.constructor;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;

/* JADX INFO: loaded from: classes2.dex */
public class TDTradePriceWidgetNode extends DXTextViewWidgetNode {
    public CharSequence mPrice;
    public CharSequence mRichText;
    public static final long DX_WIDGET_ID = DXHashUtil.hash("tdTradePriceView");
    public static final long TAG_RICH_TEXT = DXHashUtil.hash("richText");
    public static final long TAG_PRICE = DXHashUtil.hash(C5255e.a.f18114h);
    public static final long TAG_SYMBOL_SCALE = DXHashUtil.hash("symbolScale");
    public static final long TAG_DECIMAL_SCALE = DXHashUtil.hash("decimalScale");
    public float mSymbolScale = 0.625f;
    public float mIntegerScale = 1.0f;
    public float mDecimalScale = 0.625f;

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new TDTradePriceWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof TDTradePriceWidgetNode) {
            TDTradePriceWidgetNode tDTradePriceWidgetNode = (TDTradePriceWidgetNode) dXWidgetNode;
            this.mRichText = tDTradePriceWidgetNode.mRichText;
            this.mPrice = tDTradePriceWidgetNode.mPrice;
            this.mSymbolScale = tDTradePriceWidgetNode.mSymbolScale;
            this.mDecimalScale = tDTradePriceWidgetNode.mDecimalScale;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        super.onSetDoubleAttribute(j, d);
        if (TAG_SYMBOL_SCALE == j) {
            this.mSymbolScale = (float) d;
        } else if (TAG_DECIMAL_SCALE == j) {
            this.mDecimalScale = (float) d;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        super.onSetStringAttribute(j, str);
        if (TAG_PRICE == j) {
            this.mPrice = str;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        super.onSetObjAttribute(j, obj);
        if (TAG_RICH_TEXT == j) {
            if (obj instanceof CharSequence) {
                this.mRichText = (CharSequence) obj;
            } else {
                this.mRichText = "";
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode
    public void onBeforeMeasure(TextView textView) {
        super.onBeforeMeasure(textView);
        if (!TextUtils.isEmpty(this.mRichText)) {
            textView.setText(this.mRichText);
        } else {
            if (TextUtils.isEmpty(this.mPrice)) {
                return;
            }
            CharSequence charSequenceDealPrice = dealPrice(this.mPrice);
            this.mPrice = charSequenceDealPrice;
            textView.setText(charSequenceDealPrice);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!TextUtils.isEmpty(this.mRichText)) {
                textView.setText(this.mRichText);
            } else {
                if (TextUtils.isEmpty(this.mPrice)) {
                    return;
                }
                CharSequence charSequenceDealPrice = dealPrice(this.mPrice);
                this.mPrice = charSequenceDealPrice;
                textView.setText(charSequenceDealPrice);
            }
        }
    }

    public final CharSequence dealPrice(CharSequence charSequence) {
        if (charSequence instanceof SpannableString) {
            return charSequence;
        }
        if (charSequence != null) {
            String string = charSequence.toString();
            int iIndexOf = string.indexOf(46);
            SpannableString spannableString = new SpannableString(string);
            int numberStartIndex = getNumberStartIndex(string);
            try {
                spannableString.setSpan(new RelativeSizeSpan(this.mSymbolScale), 0, numberStartIndex, 33);
                int length = string.length();
                if (iIndexOf < 0) {
                    spannableString.setSpan(new RelativeSizeSpan(this.mIntegerScale), numberStartIndex, length, 33);
                } else {
                    spannableString.setSpan(new RelativeSizeSpan(this.mIntegerScale), numberStartIndex, iIndexOf, 33);
                    spannableString.setSpan(new RelativeSizeSpan(this.mDecimalScale), iIndexOf, length, 33);
                }
                return spannableString;
            } catch (Throwable unused) {
                return string;
            }
        }
        return "";
    }

    public final int getNumberStartIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (Character.isDigit(charArray[i])) {
                return i;
            }
        }
        return 0;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new TDTradePriceWidgetNode();
        }
    }
}
