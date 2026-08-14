package com.alibaba.android.ultron.trade.dinamicX.constructor;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.alibaba.android.ultron.trade.R$id;
import com.alibaba.android.ultron.trade.dinamicX.tools.DinamicXEditTextTools;
import com.alibaba.android.ultron.trade.dinamicX.widget.TradeTextInputDialog;
import com.alibaba.android.ultron.trade.utils.ColorUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DinamicEventHandlerWorker;
import com.taobao.android.dinamic.property.DinamicProperty;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TradeTextInputConstructor extends DinamicViewAdvancedConstructor {
    public static final int ID_TV_TEXT = R$id.trade_id_text;
    public static final int ID_KEY_BOARD = R$id.trade_id_key_board;
    public static final int ID_MAX_LENGTH = R$id.trade_id_max_length;
    public static final int ID_PLACE_HOLDER = R$id.trade_id_place_holder;
    public static final int ID_PLACE_HOLDER_COLOR = R$id.trade_id_place_holder_color;
    public static final int TEXT_WATCHER = R$id.trade_text_watcher;

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public View initializeView(String str, Context context, AttributeSet attributeSet) {
        return new EditText(context, attributeSet);
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setAttributes(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        super.setAttributes(view, map, arrayList, dinamicParams);
        EditText editText = (EditText) view;
        if (arrayList.contains(DAttrConstant.TV_TEXT)) {
            String str = (String) map.get(DAttrConstant.TV_TEXT);
            DinamicXEditTextTools.setText(editText, str);
            view.setTag(ID_TV_TEXT, str);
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
            String str2 = (String) map.get(DAttrConstant.ET_PLACE_HOLDER);
            DinamicXEditTextTools.setHint(editText, str2);
            view.setTag(ID_PLACE_HOLDER, str2);
        }
        if (arrayList.contains(DAttrConstant.ET_PLACE_HOLDER_COLOR)) {
            String str3 = (String) map.get(DAttrConstant.ET_PLACE_HOLDER_COLOR);
            DinamicXEditTextTools.setHintColor(editText, str3);
            view.setTag(ID_PLACE_HOLDER_COLOR, str3);
        }
        if (arrayList.contains(DAttrConstant.ET_KEYBOARD)) {
            String str4 = (String) map.get(DAttrConstant.ET_KEYBOARD);
            DinamicXEditTextTools.setKeyBoardType(editText, str4);
            view.setTag(ID_KEY_BOARD, str4);
        }
        if (arrayList.contains(DAttrConstant.ET_MAX_LENGTH)) {
            String str5 = (String) map.get(DAttrConstant.ET_MAX_LENGTH);
            DinamicXEditTextTools.setMaxLength(editText, str5);
            view.setTag(ID_MAX_LENGTH, str5);
        }
        if (arrayList.contains("dInputType")) {
            enableEditTextFocus(editText, "input".equalsIgnoreCase((String) map.get("dInputType")));
        }
    }

    public final void enableEditTextFocus(EditText editText, boolean z) {
        if (editText != null) {
            editText.setFocusable(z);
            editText.setFocusableInTouchMode(z);
        }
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
        if (!map.containsKey(DAttrConstant.TV_TEXT_GRAVITY) && !map.containsKey(DAttrConstant.TV_TEXT_ALIGNMENT)) {
            editText.setGravity(16);
        }
        if (map.containsKey(DAttrConstant.VIEW_ACCESSIBILITYTEXT_HIDDEN)) {
            return;
        }
        setAccessibilityHidden(view, true);
    }

    public void setTextSize(EditText editText, String str) {
        int px = ScreenTool.getPx(editText.getContext(), str, -1);
        if (px == -1) {
            editText.setTextSize(1, 12.0f);
        } else {
            editText.setTextSize(0, px);
        }
    }

    public void setTextColor(EditText editText, String str) {
        editText.setTextColor(ColorUtils.parseColor(str, -16777216));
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

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setEvents(View view, DinamicParams dinamicParams) {
        new InputEventHandlerWorker().bindEventHandler(view, dinamicParams);
    }

    public static class InputEventHandlerWorker extends DinamicEventHandlerWorker {
        @Override // com.taobao.android.dinamic.property.DinamicEventHandlerWorker
        public void bindEventHandler(View view, DinamicParams dinamicParams) {
            bindSelfEvent(view, dinamicParams);
        }

        public void bindSelfEvent(final View view, final DinamicParams dinamicParams) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.setFocusable(true);
                viewGroup.setFocusableInTouchMode(true);
            }
            final DinamicProperty dinamicProperty = (DinamicProperty) view.getTag(DinamicConstant.PROPERTY_KEY);
            if (dinamicProperty == null) {
                return;
            }
            final Map<String, String> map = dinamicProperty.eventProperty;
            if (map.isEmpty()) {
                return;
            }
            InputTextWatcher inputTextWatcher = (InputTextWatcher) view.getTag(TradeTextInputConstructor.TEXT_WATCHER);
            if (inputTextWatcher != null) {
                ((EditText) view).removeTextChangedListener(inputTextWatcher);
            }
            InputTextWatcher inputTextWatcher2 = new InputTextWatcher(this, view, dinamicProperty);
            inputTextWatcher2.setDinamicParams(dinamicParams);
            view.setTag(TradeTextInputConstructor.TEXT_WATCHER, inputTextWatcher2);
            ((EditText) view).addTextChangedListener(inputTextWatcher2);
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.alibaba.android.ultron.trade.dinamicX.constructor.TradeTextInputConstructor.InputEventHandlerWorker.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() != 1 || view2.isFocusable()) {
                        return false;
                    }
                    TradeTextInputDialog tradeTextInputDialog = new TradeTextInputDialog(view2.getContext());
                    tradeTextInputDialog.setOriginalEditText((EditText) view);
                    tradeTextInputDialog.setPositiveListener(new TradeTextInputDialog.OnClickListener() { // from class: com.alibaba.android.ultron.trade.dinamicX.constructor.TradeTextInputConstructor.InputEventHandlerWorker.1.1
                        @Override // com.alibaba.android.ultron.trade.dinamicX.widget.TradeTextInputDialog.OnClickListener
                        public void onClick(DialogInterface dialogInterface, CharSequence charSequence) {
                            String str = (String) map.get(DAttrConstant.VIEW_EVENT_FINISH);
                            ViewOnTouchListenerC33411 viewOnTouchListenerC33411 = ViewOnTouchListenerC33411.this;
                            InputEventHandlerWorker.this.handlerDialogOnFinishEvent(view, dinamicParams, dinamicProperty, str);
                        }
                    });
                    tradeTextInputDialog.show();
                    return true;
                }
            });
        }

        public void handlerDialogOnFinishEvent(View view, DinamicParams dinamicParams, DinamicProperty dinamicProperty, String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ArrayList arrayList = new ArrayList(5);
            arrayList.add(MUSConstants.ARIA_ROLE_DIALOG);
            arrayList.add(((EditText) view).getText());
            view.setTag(DinamicConstant.VIEW_PARAMS, arrayList);
            DinamicEventHandlerWorker.handleEvent(view, dinamicParams, dinamicProperty, str);
        }
    }

    public static class InputTextWatcher implements TextWatcher {
        public DinamicParams dinamicParams;
        public InputEventHandlerWorker handler;
        public String onFinishEventExp;
        public DinamicProperty property;
        public View view;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public InputTextWatcher(InputEventHandlerWorker inputEventHandlerWorker, View view, DinamicProperty dinamicProperty) {
            this.handler = inputEventHandlerWorker;
            this.property = dinamicProperty;
            this.view = view;
            Map<String, String> map = dinamicProperty.eventProperty;
            if (map.isEmpty()) {
                return;
            }
            this.onFinishEventExp = map.get(DAttrConstant.VIEW_EVENT_FINISH);
        }

        public void setDinamicParams(DinamicParams dinamicParams) {
            this.dinamicParams = dinamicParams;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!this.view.isFocusable() || TextUtils.isEmpty(this.onFinishEventExp)) {
                return;
            }
            ArrayList arrayList = new ArrayList(5);
            arrayList.add("input");
            arrayList.add(((EditText) this.view).getText());
            this.view.setTag(DinamicConstant.VIEW_PARAMS, arrayList);
            DinamicEventHandlerWorker.handleEvent(this.view, this.dinamicParams, this.property, this.onFinishEventExp);
        }
    }
}
