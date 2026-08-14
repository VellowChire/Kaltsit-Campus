package com.taobao.android.dinamic.constructor;

import android.content.Context;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.event.InputEventHandlerWorker;
import com.taobao.android.dinamic.expressionv2.NumberUtil;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.property.ScreenTool;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DTextInputConstructor extends DinamicViewAdvancedConstructor {
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static final String TAG = "DTextInputConstructor";

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public View initializeView(String str, Context context, AttributeSet attributeSet) {
        return new EditText(context, attributeSet);
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setAttributes(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        super.setAttributes(view, map, arrayList, dinamicParams);
        EditText editText = (EditText) view;
        if (arrayList.contains(DAttrConstant.TV_TEXT)) {
            setText(editText, (String) map.get(DAttrConstant.TV_TEXT));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_SIZE)) {
            setTextSize(editText, (String) map.get(DAttrConstant.TV_TEXT_SIZE));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_COLOR)) {
            setTextColor(editText, (String) map.get(DAttrConstant.TV_TEXT_COLOR));
        }
        if (arrayList.contains(DAttrConstant.TV_TEXT_GRAVITY) || arrayList.contains(DAttrConstant.TV_TEXT_ALIGNMENT)) {
            setTextGravity(editText, (String) map.get(DAttrConstant.TV_TEXT_GRAVITY), (String) map.get(DAttrConstant.TV_TEXT_ALIGNMENT));
        }
        if (arrayList.contains(DAttrConstant.ET_PLACE_HOLDER)) {
            editText.setHint((String) map.get(DAttrConstant.ET_PLACE_HOLDER));
        }
        if (arrayList.contains(DAttrConstant.ET_PLACE_HOLDER_COLOR)) {
            setHintColor(editText, (String) map.get(DAttrConstant.ET_PLACE_HOLDER_COLOR));
        }
        if (arrayList.contains(DAttrConstant.ET_KEYBOARD)) {
            setKeyBoardType(editText, (String) map.get(DAttrConstant.ET_KEYBOARD));
        }
        if (arrayList.contains(DAttrConstant.ET_MAX_LENGTH)) {
            setMaxLength(editText, (String) map.get(DAttrConstant.ET_MAX_LENGTH));
        }
        if (arrayList.contains(DAttrConstant.INPUT_FOCUSABLE)) {
            boolean z = NumberUtil.parseBoolean((String) map.get(DAttrConstant.INPUT_FOCUSABLE));
            editText.setFocusable(z);
            editText.setFocusableInTouchMode(z);
        }
    }

    private void setMaxLength(EditText editText, String str) {
        if (TextUtils.isEmpty(str)) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
            return;
        }
        Integer numValueOf = Integer.valueOf(str);
        if (numValueOf.intValue() <= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        } else {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(numValueOf.intValue())});
        }
    }

    private void setKeyBoardType(EditText editText, String str) {
        if (TextUtils.isEmpty(str)) {
            editText.setInputType(1);
            return;
        }
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            editText.setInputType(1);
            return;
        }
        if (iIntValue == 1) {
            editText.setInputType(2);
            return;
        }
        if (iIntValue == 2) {
            editText.setInputType(3);
        } else if (iIntValue == 3) {
            editText.setInputType(128);
        } else {
            editText.setInputType(1);
        }
    }

    private void setHintColor(EditText editText, String str) {
        editText.setHintTextColor(DAttrUtils.parseColor(str, -16777216));
    }

    private void setBackground(EditText editText, String str) {
        editText.setBackgroundColor(DAttrUtils.parseColor(str, -16777216));
    }

    public void setText(EditText editText, String str) {
        editText.setText(str);
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void applyDefaultProperty(View view, Map<String, Object> map, DinamicParams dinamicParams) {
        super.applyDefaultProperty(view, map, dinamicParams);
        EditText editText = (EditText) view;
        editText.setLines(1);
        editText.setSingleLine();
        editText.setImeOptions(6);
        if (!map.containsKey(DAttrConstant.TV_TEXT_SIZE)) {
            editText.setTextSize(1, 12.0f);
        }
        if (!map.containsKey(DAttrConstant.TV_TEXT_COLOR)) {
            editText.setTextColor(-16777216);
        }
        if (!map.containsKey(DAttrConstant.TV_LINE_BREAK_MODE)) {
            editText.setEllipsize(null);
        }
        if (map.containsKey(DAttrConstant.TV_TEXT_GRAVITY) || map.containsKey(DAttrConstant.TV_TEXT_ALIGNMENT)) {
            return;
        }
        editText.setGravity(16);
    }

    public void setTextSize(EditText editText, String str) {
        int px = ScreenTool.getPx(editText.getContext(), str, -1);
        if (px == -1) {
            editText.setTextSize(1, 12.0f);
        } else {
            editText.setTextSize(0, px);
        }
    }

    public void setTextStyle(EditText editText, String str) {
        if (TextUtils.isEmpty(str)) {
            editText.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            editText.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        if (iIntValue == 1) {
            editText.setTypeface(Typeface.defaultFromStyle(1));
        } else if (iIntValue == 2) {
            editText.setTypeface(Typeface.defaultFromStyle(2));
        } else {
            if (iIntValue != 3) {
                return;
            }
            editText.setTypeface(Typeface.defaultFromStyle(3));
        }
    }

    public void setTextTheme(EditText editText, String str, String str2) {
        if (str != null) {
            if ("normal".equals(str)) {
                editText.setTypeface(Typeface.defaultFromStyle(0));
                return;
            }
            if ("bold".equals(str)) {
                editText.setTypeface(Typeface.defaultFromStyle(1));
                return;
            } else if ("italic".equals(str)) {
                editText.setTypeface(Typeface.defaultFromStyle(2));
                return;
            } else {
                editText.setTypeface(Typeface.defaultFromStyle(0));
                return;
            }
        }
        setTextStyle(editText, str2);
    }

    public void setTextColor(EditText editText, String str) {
        editText.setTextColor(DAttrUtils.parseColor(str, -16777216));
    }

    public void setTextLineBreakMode(EditText editText, String str) {
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            editText.setEllipsize(null);
            return;
        }
        if (iIntValue == 1) {
            editText.setEllipsize(TextUtils.TruncateAt.START);
        } else if (iIntValue == 2) {
            editText.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else {
            if (iIntValue != 3) {
                return;
            }
            editText.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public void setTextGravity(EditText editText, String str, String str2) {
        if (str != null) {
            if ("left".equals(str)) {
                editText.setGravity(19);
                return;
            }
            if ("center".equals(str)) {
                editText.setGravity(17);
                return;
            } else if ("right".equals(str)) {
                editText.setGravity(21);
                return;
            } else {
                editText.setGravity(16);
                return;
            }
        }
        setTextAlignment(editText, str2);
    }

    public void setTextAlignment(EditText editText, String str) {
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            editText.setGravity(19);
        } else if (iIntValue == 1) {
            editText.setGravity(17);
        } else {
            if (iIntValue != 2) {
                return;
            }
            editText.setGravity(21);
        }
    }

    public void setMaxLines(EditText editText, String str) {
        Integer numValueOf = Integer.valueOf(str);
        if (numValueOf.intValue() <= 0) {
            editText.setMaxLines(Integer.MAX_VALUE);
        } else if (numValueOf.intValue() == 1) {
            editText.setMaxLines(1);
        } else {
            editText.setMaxLines(numValueOf.intValue());
        }
    }

    public void setMaxWidth(EditText editText, String str) {
        int px = ScreenTool.getPx(editText.getContext(), str, -1);
        if (px != -1) {
            editText.setMaxWidth(px);
        }
    }

    public void setDeleteLine(EditText editText, String str) {
        if (TextUtils.equals("single", str)) {
            editText.getPaint().setFlags(16);
        }
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setEvents(View view, DinamicParams dinamicParams) {
        new InputEventHandlerWorker().bindEventHandler(view, dinamicParams);
    }
}
