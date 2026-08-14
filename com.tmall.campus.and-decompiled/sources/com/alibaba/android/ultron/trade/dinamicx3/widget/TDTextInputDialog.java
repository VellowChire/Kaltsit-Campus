package com.alibaba.android.ultron.trade.dinamicx3.widget;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import com.alibaba.android.ultron.trade.R$id;
import com.alibaba.android.ultron.trade.R$layout;
import com.alibaba.android.ultron.trade.dinamicx3.constructor.TDTextInputWidgetNode;
import com.alibaba.android.ultron.trade.dinamicx3.tools.DinamicX3ETTools;

/* JADX INFO: loaded from: classes2.dex */
public class TDTextInputDialog extends AlertDialog {
    public EditText mEditText;
    public OnClickListener mNegativeListener;
    public EditText mOriginalEditText;
    public String mOriginalText;
    public OnClickListener mPositiveListener;

    public interface OnClickListener {
        void onClick(DialogInterface dialogInterface, CharSequence charSequence);
    }

    public TDTextInputDialog(Context context) {
        super(context);
        this.mOriginalText = "";
    }

    public final void initWindow() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        attributes.width = -1;
        attributes.height = -2;
        attributes.x = 0;
        attributes.y = 0;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
        window.clearFlags(131072);
        window.setSoftInputMode(5);
    }

    public final void initDialog(Context context) {
        setContentView(R$layout.trade_text_input);
        this.mEditText = (EditText) findViewById(R$id.et_input);
        findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.android.ultron.trade.dinamicx3.widget.TDTextInputDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TDTextInputDialog.this.dismiss();
                if (TDTextInputDialog.this.mEditText == null || TDTextInputDialog.this.mNegativeListener == null) {
                    return;
                }
                OnClickListener onClickListener = TDTextInputDialog.this.mNegativeListener;
                TDTextInputDialog tDTextInputDialog = TDTextInputDialog.this;
                onClickListener.onClick(tDTextInputDialog, tDTextInputDialog.mEditText.getText());
            }
        });
        findViewById(R$id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.android.ultron.trade.dinamicx3.widget.TDTextInputDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TDTextInputDialog.this.dismiss();
                if (TDTextInputDialog.this.mEditText == null || TDTextInputDialog.this.mPositiveListener == null) {
                    return;
                }
                Editable text = TDTextInputDialog.this.mEditText.getText();
                TDTextInputDialog.this.mOriginalEditText.setText(text);
                TDTextInputDialog.this.mPositiveListener.onClick(TDTextInputDialog.this, text);
            }
        });
    }

    public void setOriginalEditText(EditText editText) {
        this.mOriginalEditText = editText;
        copyEditTextProperties();
    }

    public final void copyEditTextProperties() {
        EditText editText = this.mOriginalEditText;
        if (editText == null || this.mEditText == null) {
            return;
        }
        Object tag = editText.getTag(TDTextInputWidgetNode.ID_KEY_BOARD);
        if (tag instanceof Integer) {
            DinamicX3ETTools.setKeyBoardType(this.mEditText, ((Integer) tag).intValue());
        }
        Object tag2 = this.mOriginalEditText.getTag(TDTextInputWidgetNode.ID_MAX_LENGTH);
        if (tag2 instanceof Integer) {
            DinamicX3ETTools.setMaxLength(this.mEditText, ((Integer) tag2).intValue());
        }
        Object tag3 = this.mOriginalEditText.getTag(TDTextInputWidgetNode.ID_PLACE_HOLDER);
        if (tag3 != null) {
            DinamicX3ETTools.setHint(this.mEditText, tag3.toString());
        }
        Object tag4 = this.mOriginalEditText.getTag(TDTextInputWidgetNode.ID_PLACE_HOLDER_COLOR);
        if (tag4 instanceof Integer) {
            DinamicX3ETTools.setHintColor(this.mEditText, ((Integer) tag4).intValue());
        }
        Object tag5 = this.mOriginalEditText.getTag(TDTextInputWidgetNode.ID_TV_TEXT);
        if (tag5 != null) {
            String string = tag5.toString();
            this.mOriginalText = string;
            DinamicX3ETTools.setText(this.mEditText, string);
        }
        Editable text = this.mEditText.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        this.mEditText.setSelection(text.length());
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        initDialog(getContext());
        initWindow();
        copyEditTextProperties();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public void setNegativeListener(OnClickListener onClickListener) {
        this.mNegativeListener = onClickListener;
    }

    public void setPositiveListener(OnClickListener onClickListener) {
        this.mPositiveListener = onClickListener;
    }
}
