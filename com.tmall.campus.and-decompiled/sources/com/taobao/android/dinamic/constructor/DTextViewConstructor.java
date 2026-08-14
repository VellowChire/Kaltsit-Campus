package com.taobao.android.dinamic.constructor;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.expressionv2.NumberUtil;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.android.dinamicx.DXElderCenter;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DTextViewConstructor extends DinamicViewAdvancedConstructor {
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static final String TAG = "DTextViewConstructor";

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public View initializeView(String str, Context context, AttributeSet attributeSet) {
        return new TextView(context, attributeSet);
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setAttributes(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        super.setAttributes(view, map, arrayList, dinamicParams);
        TextView textView = (TextView) view;
        if (arrayList.contains(DAttrConstant.TV_TEXT)) {
            setText(textView, (String) map.get(DAttrConstant.TV_TEXT));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_SIZE)) {
            if (DXElderCenter.isInWhitelistUsers(dinamicParams.getModule())) {
                if (!map.containsKey(DAttrConstant.TV_TEXT_SIZE_ENABLE_STRATEGY) || NumberUtil.parseBoolean((String) map.get(DAttrConstant.TV_TEXT_SIZE_ENABLE_STRATEGY))) {
                    setElderTextSize(textView, (String) map.get(DAttrConstant.TV_TEXT_SIZE));
                } else {
                    setTextSize(textView, (String) map.get(DAttrConstant.TV_TEXT_SIZE));
                }
            } else {
                setTextSize(textView, (String) map.get(DAttrConstant.TV_TEXT_SIZE));
            }
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_THEME) || arrayList.contains(DAttrConstant.TV_TEXT_STYLE)) {
            setTextTheme(textView, (String) map.get(DAttrConstant.TV_TEXT_THEME), (String) map.get(DAttrConstant.TV_TEXT_STYLE));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_COLOR)) {
            setTextColor(textView, (String) map.get(DAttrConstant.TV_TEXT_COLOR));
        }
        if (arrayList.contains(DAttrConstant.TV_MAX_LINES)) {
            setMaxLines(textView, (String) map.get(DAttrConstant.TV_MAX_LINES));
        }
        if (arrayList.contains(DAttrConstant.TV_MAX_WIDTH)) {
            setMaxWidth(textView, (String) map.get(DAttrConstant.TV_MAX_WIDTH));
        }
        if (arrayList.contains(DAttrConstant.TV_LINE_BREAK_MODE)) {
            setTextLineBreakMode(textView, (String) map.get(DAttrConstant.TV_LINE_BREAK_MODE));
        }
        if (arrayList.contains(DAttrConstant.TV_STRIKE_THROUGH)) {
            setDeleteLine(textView, (String) map.get(DAttrConstant.TV_STRIKE_THROUGH));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_GRAVITY) || arrayList.contains(DAttrConstant.TV_TEXT_ALIGNMENT)) {
            setTextGravity(textView, (String) map.get(DAttrConstant.TV_TEXT_GRAVITY), (String) map.get(DAttrConstant.TV_TEXT_ALIGNMENT));
        }
    }

    public void setText(TextView textView, String str) {
        textView.setText(str);
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void applyDefaultProperty(View view, Map<String, Object> map, DinamicParams dinamicParams) {
        super.applyDefaultProperty(view, map, dinamicParams);
        TextView textView = (TextView) view;
        if (!map.containsKey(DAttrConstant.TV_TEXT_SIZE)) {
            textView.setTextSize(1, 12.0f);
        }
        if (!map.containsKey(DAttrConstant.TV_TEXT_COLOR)) {
            textView.setTextColor(-16777216);
        }
        if (!map.containsKey(DAttrConstant.TV_MAX_LINES)) {
            textView.setMaxLines(1);
        }
        if (!map.containsKey(DAttrConstant.TV_LINE_BREAK_MODE)) {
            textView.setEllipsize(null);
        }
        if (!map.containsKey(DAttrConstant.TV_TEXT_GRAVITY) && !map.containsKey(DAttrConstant.TV_TEXT_ALIGNMENT)) {
            textView.setGravity(16);
        }
        if (map.containsKey(DAttrConstant.VIEW_ACCESSIBILITYTEXT_HIDDEN)) {
            return;
        }
        setAccessibilityHidden(view, true);
    }

    public void setTextSize(TextView textView, String str) {
        int px = ScreenTool.getPx(textView.getContext(), str, -1);
        if (px == -1) {
            textView.setTextSize(1, 12.0f);
        } else {
            textView.setTextSize(0, px);
        }
    }

    public void setElderTextSize(TextView textView, String str) {
        int iAdjustedConvertTextSize = (int) DXElderCenter.adjustedConvertTextSize(ScreenTool.getPx(textView.getContext(), str, -1));
        if (iAdjustedConvertTextSize == -1) {
            textView.setTextSize(1, 18.0f);
        } else {
            textView.setTextSize(0, iAdjustedConvertTextSize);
        }
    }

    public void setTextStyle(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            textView.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        if (iIntValue == 1) {
            textView.setTypeface(Typeface.defaultFromStyle(1));
        } else if (iIntValue == 2) {
            textView.setTypeface(Typeface.defaultFromStyle(2));
        } else {
            if (iIntValue != 3) {
                return;
            }
            textView.setTypeface(Typeface.defaultFromStyle(3));
        }
    }

    public void setTextTheme(TextView textView, String str, String str2) {
        if (str != null) {
            if ("normal".equals(str)) {
                textView.setTypeface(Typeface.defaultFromStyle(0));
                return;
            }
            if ("bold".equals(str)) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
                return;
            } else if ("italic".equals(str)) {
                textView.setTypeface(Typeface.defaultFromStyle(2));
                return;
            } else {
                textView.setTypeface(Typeface.defaultFromStyle(0));
                return;
            }
        }
        setTextStyle(textView, str2);
    }

    public void setTextColor(TextView textView, String str) {
        textView.setTextColor(DAttrUtils.parseColor(str, -16777216));
    }

    public void setTextLineBreakMode(TextView textView, String str) {
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            textView.setEllipsize(null);
            return;
        }
        if (iIntValue == 1) {
            textView.setEllipsize(TextUtils.TruncateAt.START);
        } else if (iIntValue == 2) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else {
            if (iIntValue != 3) {
                return;
            }
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public void setTextGravity(TextView textView, String str, String str2) {
        if (str != null) {
            if ("left".equals(str)) {
                textView.setGravity(19);
                return;
            }
            if ("center".equals(str)) {
                textView.setGravity(17);
                return;
            } else if ("right".equals(str)) {
                textView.setGravity(21);
                return;
            } else {
                textView.setGravity(16);
                return;
            }
        }
        setTextAlignment(textView, str2);
    }

    public void setTextAlignment(TextView textView, String str) {
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            textView.setGravity(19);
        } else if (iIntValue == 1) {
            textView.setGravity(17);
        } else {
            if (iIntValue != 2) {
                return;
            }
            textView.setGravity(21);
        }
    }

    public void setMaxLines(TextView textView, String str) {
        Integer numValueOf = Integer.valueOf(str);
        if (numValueOf.intValue() <= 0) {
            textView.setMaxLines(Integer.MAX_VALUE);
        } else if (numValueOf.intValue() == 1) {
            textView.setMaxLines(1);
        } else {
            textView.setMaxLines(numValueOf.intValue());
        }
    }

    public void setMaxWidth(TextView textView, String str) {
        int px = ScreenTool.getPx(textView.getContext(), str, -1);
        if (px != -1) {
            textView.setMaxWidth(px);
        }
    }

    public void setDeleteLine(TextView textView, String str) {
        if (TextUtils.equals("single", str)) {
            textView.getPaint().setFlags(16);
        }
    }
}
