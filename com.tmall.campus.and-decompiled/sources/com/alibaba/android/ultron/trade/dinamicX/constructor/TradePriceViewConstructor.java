package com.alibaba.android.ultron.trade.dinamicX.constructor;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamic.constructor.DTextViewConstructor;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TradePriceViewConstructor extends DTextViewConstructor {
    @Override // com.taobao.android.dinamic.constructor.DTextViewConstructor
    public void setText(TextView textView, String str) {
    }

    @Override // com.taobao.android.dinamic.constructor.DTextViewConstructor, com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public View initializeView(String str, Context context, AttributeSet attributeSet) {
        return new TextView(context, attributeSet);
    }

    public final void setTextInternal(TextView textView, CharSequence charSequence) {
        if (textView == null || charSequence == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // com.taobao.android.dinamic.constructor.DTextViewConstructor, com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setAttributes(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        super.setAttributes(view, map, arrayList, dinamicParams);
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (arrayList.contains("dRichText")) {
            Object obj = map.get("dRichText");
            if (obj instanceof CharSequence) {
                setTextInternal(textView, (CharSequence) obj);
                return;
            } else {
                setTextInternal(textView, "");
                return;
            }
        }
        if (arrayList.contains("dPrice") || arrayList.contains("dSymbolScale") || arrayList.contains("dDecimalScale")) {
            setPrice(textView, map.get("dPrice"), getScale(map.get("dSymbolScale"), 0.625f), 1.0f, getScale(map.get("dDecimalScale"), 0.625f));
            return;
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT)) {
            Object obj2 = map.get(DAttrConstant.TV_TEXT);
            if (obj2 != null) {
                setTextInternal(textView, obj2.toString());
            } else {
                setTextInternal(textView, "");
            }
        }
    }

    public final float getScale(Object obj, float f) {
        if (obj != null && !TextUtils.isEmpty(obj.toString())) {
            try {
                return Float.valueOf(obj.toString()).floatValue();
            } catch (Throwable unused) {
            }
        }
        return f;
    }

    public final void setPrice(TextView textView, Object obj, float f, float f2, float f3) {
        if (textView == null) {
            return;
        }
        if (obj != null) {
            String string = obj.toString();
            int iIndexOf = string.indexOf(46);
            SpannableString spannableString = new SpannableString(string);
            int numberStartIndex = getNumberStartIndex(string);
            try {
                spannableString.setSpan(new RelativeSizeSpan(f), 0, numberStartIndex, 33);
                int length = string.length();
                if (iIndexOf < 0) {
                    spannableString.setSpan(new RelativeSizeSpan(f2), numberStartIndex, length, 33);
                } else {
                    spannableString.setSpan(new RelativeSizeSpan(f2), numberStartIndex, iIndexOf, 33);
                    spannableString.setSpan(new RelativeSizeSpan(f3), iIndexOf, length, 33);
                }
                setTextInternal(textView, spannableString);
                return;
            } catch (Throwable unused) {
                setTextInternal(textView, string);
                return;
            }
        }
        setTextInternal(textView, "");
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
}
