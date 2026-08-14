package com.alibaba.android.ultron.trade.dinamicx3.constructor;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.android.ultron.trade.R$id;
import com.alibaba.android.ultron.trade.dinamicx3.tools.DinamicX3ETTools;
import com.alibaba.android.ultron.trade.dinamicx3.widget.TDTextInputDialog;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TDTextInputWidgetNode extends DXTextViewWidgetNode {
    public String mHint;
    public int mHintColor;
    public String mInputType;
    public int mKeyboard;
    public int mMaxLength;
    public String mText;
    public String mTextUnit;
    public static final long DX_WIDGET_ID = DXHashUtil.hash("tdTextInput");
    public static final long TAG_PLACE_HOLDER = DXHashUtil.hash(MUSConstants.PLACE_HOLDER);
    public static final long TAG_PLACE_HOLDER_COLOR = DXHashUtil.hash("placeholderColor");
    public static final long TAG_KEYBOARD = DXHashUtil.hash(MUSEvent.ON_KEYBOARD);
    public static final long TAG_MAX_LENGTH = DXHashUtil.hash("maxLength");
    public static final long TAG_INPUT_TYPE = DXHashUtil.hash(RemoteMessageConst.INPUT_TYPE);
    public static final long TAG_TEXT_UNIT = DXHashUtil.hash("textUnit");
    public static final long TAG_EVENT_ON_FINISH = DXHashUtil.hash(DAttrConstant.VIEW_EVENT_FINISH);
    public static final int ID_TV_TEXT = R$id.trade_id_text;
    public static final int ID_KEY_BOARD = R$id.trade_id_key_board;
    public static final int ID_MAX_LENGTH = R$id.trade_id_max_length;
    public static final int ID_PLACE_HOLDER = R$id.trade_id_place_holder;
    public static final int ID_PLACE_HOLDER_COLOR = R$id.trade_id_place_holder_color;
    public static final int TEXT_WATCHER = R$id.trade_text_watcher;

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        EditText editText = new EditText(context);
        editText.setPadding(0, 0, 0, 0);
        return editText;
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new TDTextInputWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        super.onSetStringAttribute(j, str);
        if (38178040921L == j) {
            this.mText = str;
            return;
        }
        if (TAG_PLACE_HOLDER == j) {
            this.mHint = str;
        } else if (TAG_INPUT_TYPE == j) {
            this.mInputType = str;
        } else if (TAG_TEXT_UNIT == j) {
            this.mTextUnit = str;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        super.onSetIntAttribute(j, i);
        if (TAG_PLACE_HOLDER_COLOR == j) {
            this.mHintColor = i;
        } else if (TAG_KEYBOARD == j) {
            this.mKeyboard = i;
        } else if (TAG_MAX_LENGTH == j) {
            this.mMaxLength = i;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof TDTextInputWidgetNode) {
            TDTextInputWidgetNode tDTextInputWidgetNode = (TDTextInputWidgetNode) dXWidgetNode;
            this.mText = tDTextInputWidgetNode.mText;
            this.mTextUnit = tDTextInputWidgetNode.mTextUnit;
            this.mHint = tDTextInputWidgetNode.mHint;
            this.mHintColor = tDTextInputWidgetNode.mHintColor;
            this.mKeyboard = tDTextInputWidgetNode.mKeyboard;
            this.mMaxLength = tDTextInputWidgetNode.mMaxLength;
            this.mInputType = tDTextInputWidgetNode.mInputType;
        }
    }

    public final void setValues(View view) {
        if (view instanceof EditText) {
            view.setTag(ID_TV_TEXT, this.mText);
            EditText editText = (EditText) view;
            DinamicX3ETTools.setHintColor(editText, this.mHintColor);
            view.setTag(ID_PLACE_HOLDER_COLOR, Integer.valueOf(this.mHintColor));
            DinamicX3ETTools.setKeyBoardType(editText, this.mKeyboard);
            view.setTag(ID_KEY_BOARD, Integer.valueOf(this.mKeyboard));
            DinamicX3ETTools.setMaxLength(editText, this.mMaxLength);
            view.setTag(ID_MAX_LENGTH, Integer.valueOf(this.mMaxLength));
            if (!TextUtils.isEmpty(this.mHint)) {
                DinamicX3ETTools.setHint(editText, this.mHint);
                view.setTag(ID_PLACE_HOLDER, this.mHint);
            } else {
                if (TextUtils.isEmpty(this.mInputType)) {
                    return;
                }
                enableEditTextFocus(editText, "input".equalsIgnoreCase(this.mInputType));
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode
    public void onBeforeMeasure(TextView textView) {
        super.onBeforeMeasure(textView);
        setValues(textView);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (!TextUtils.isEmpty(this.mTextUnit)) {
            setText(this.mText + this.mTextUnit);
        }
        super.onRenderView(context, view);
        setValues(view);
    }

    public final void enableEditTextFocus(EditText editText, boolean z) {
        if (editText != null) {
            editText.setFocusable(z);
            editText.setFocusableInTouchMode(z);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
        if (TAG_EVENT_ON_FINISH == j) {
            new InputEventHandlerWorker(this.mInputType).bindEventHandler(view);
        }
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new TDTextInputWidgetNode();
        }
    }

    public class InputEventHandlerWorker {
        public String inputType;

        public InputEventHandlerWorker(String str) {
            this.inputType = str;
        }

        public void bindEventHandler(final View view) {
            if (view instanceof EditText) {
                InputTextWatcher inputTextWatcher = (InputTextWatcher) view.getTag(TDTextInputWidgetNode.TEXT_WATCHER);
                if (inputTextWatcher != null) {
                    ((EditText) view).removeTextChangedListener(inputTextWatcher);
                }
                InputTextWatcher inputTextWatcher2 = TDTextInputWidgetNode.this.new InputTextWatcher(view, this.inputType);
                view.setTag(TDTextInputWidgetNode.TEXT_WATCHER, inputTextWatcher2);
                ((EditText) view).addTextChangedListener(inputTextWatcher2);
                view.setOnTouchListener(new View.OnTouchListener() { // from class: com.alibaba.android.ultron.trade.dinamicx3.constructor.TDTextInputWidgetNode.InputEventHandlerWorker.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (motionEvent.getActionMasked() != 1 || view2.isFocusable()) {
                            return false;
                        }
                        TDTextInputDialog tDTextInputDialog = new TDTextInputDialog(view2.getContext());
                        tDTextInputDialog.setOriginalEditText((EditText) view);
                        tDTextInputDialog.setPositiveListener(new TDTextInputDialog.OnClickListener() { // from class: com.alibaba.android.ultron.trade.dinamicx3.constructor.TDTextInputWidgetNode.InputEventHandlerWorker.1.1
                            @Override // com.alibaba.android.ultron.trade.dinamicx3.widget.TDTextInputDialog.OnClickListener
                            public void onClick(DialogInterface dialogInterface, CharSequence charSequence) {
                                ViewOnTouchListenerC33441 viewOnTouchListenerC33441 = ViewOnTouchListenerC33441.this;
                                InputEventHandlerWorker inputEventHandlerWorker = InputEventHandlerWorker.this;
                                inputEventHandlerWorker.handlerDialogOnFinishEvent(view, inputEventHandlerWorker.inputType);
                            }
                        });
                        tDTextInputDialog.show();
                        return true;
                    }
                });
            }
        }

        public void handlerDialogOnFinishEvent(View view, String str) {
            if (MUSConstants.ARIA_ROLE_DIALOG.equals(str)) {
                ArrayList arrayList = new ArrayList(5);
                arrayList.add(MUSConstants.ARIA_ROLE_DIALOG);
                arrayList.add(((EditText) view).getText());
                view.setTag(ViewUtil.DINAMICX_3_CUSTOM_INPUT_KEY, arrayList);
                TDTextInputWidgetNode.this.postEvent(new DXEvent(TDTextInputWidgetNode.TAG_EVENT_ON_FINISH));
            }
        }
    }

    public class InputTextWatcher implements TextWatcher {
        public String inputType;
        public View view;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public InputTextWatcher(View view, String str) {
            this.view = view;
            this.inputType = str;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.view.isFocusable() && "input".equals(this.inputType)) {
                ArrayList arrayList = new ArrayList(5);
                arrayList.add("input");
                arrayList.add(((EditText) this.view).getText());
                this.view.setTag(ViewUtil.DINAMICX_3_CUSTOM_INPUT_KEY, arrayList);
                TDTextInputWidgetNode.this.postEvent(new DXEvent(TDTextInputWidgetNode.TAG_EVENT_ON_FINISH));
            }
        }
    }
}
