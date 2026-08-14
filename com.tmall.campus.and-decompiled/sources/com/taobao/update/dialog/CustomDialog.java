package com.taobao.update.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.taobao.tao.update.common.R$id;
import com.taobao.tao.update.common.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public class CustomDialog extends android.app.Dialog {
    public DialogInterface.OnClickListener mNegativeButtonClickListener;
    public DialogInterface.OnClickListener mPositiveButtonClickListener;

    @Override // android.app.Dialog
    public void show() {
        super.show();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = 0.0f;
        attributes.width = px2dip(getContext(), 560.0f);
        attributes.height = px2dip(getContext(), 840.0f);
        getWindow().setAttributes(attributes);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
    }

    public static int px2dip(Context context, float f) {
        return (int) (f * (context.getResources().getDisplayMetrics().density / 2.0f));
    }

    public CustomDialog(Context context) {
        super(context);
    }

    public static class Builder {
        public Context context;
        public String message;
        public DialogInterface.OnClickListener negativeButtonClickListener;
        public DialogInterface.OnClickListener positiveButtonClickListener;
        public String positiveButtonText;
        public String title;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder setMessage(String str) {
            this.message = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setPositiveButton(String str, DialogInterface.OnClickListener onClickListener) {
            this.positiveButtonText = str;
            this.positiveButtonClickListener = onClickListener;
            return this;
        }

        public Builder setNegativeButton(DialogInterface.OnClickListener onClickListener) {
            this.negativeButtonClickListener = onClickListener;
            return this;
        }

        public CustomDialog create() {
            LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService("layout_inflater");
            final CustomDialog customDialog = new CustomDialog(this.context);
            View viewInflate = layoutInflater.inflate(R$layout.custom_update_dialog, (ViewGroup) null);
            customDialog.addContentView(viewInflate, new ViewGroup.LayoutParams(-1, -2));
            View viewFindViewById = viewInflate.findViewById(R$id.card_view);
            DialogInterface.OnClickListener onClickListener = this.negativeButtonClickListener;
            if (onClickListener != null) {
                customDialog.mNegativeButtonClickListener = onClickListener;
            }
            DialogInterface.OnClickListener onClickListener2 = this.positiveButtonClickListener;
            if (onClickListener2 != null) {
                customDialog.mPositiveButtonClickListener = onClickListener2;
            }
            customDialog.setCanceledOnTouchOutside(true);
            customDialog.setCancelable(true);
            customDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.taobao.update.dialog.CustomDialog.Builder.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                    if (Builder.this.negativeButtonClickListener != null) {
                        Builder.this.negativeButtonClickListener.onClick(dialogInterface, -2);
                    }
                }
            });
            viewInflate.findViewById(R$id.close_btn).setOnClickListener(new View.OnClickListener() { // from class: com.taobao.update.dialog.CustomDialog.Builder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    customDialog.dismiss();
                    if (Builder.this.negativeButtonClickListener != null) {
                        Builder.this.negativeButtonClickListener.onClick(customDialog, -2);
                    }
                }
            });
            if (this.positiveButtonClickListener != null) {
                viewFindViewById.findViewById(R$id.image_button).setOnClickListener(new View.OnClickListener() { // from class: com.taobao.update.dialog.CustomDialog.Builder.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        customDialog.dismiss();
                        Builder.this.positiveButtonClickListener.onClick(customDialog, -1);
                    }
                });
            }
            if (!TextUtils.isEmpty(this.message)) {
                ((TextView) viewInflate.findViewById(R$id.text_content)).setText(this.message);
            }
            customDialog.setContentView(viewInflate);
            return customDialog;
        }
    }
}
