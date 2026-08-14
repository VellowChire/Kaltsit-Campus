package com.meishu.sdk.core.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: loaded from: classes5.dex */
public class MSDialog extends Dialog {
    private boolean canceledOnTouchOutside;
    private String iconUrl;
    private View.OnClickListener negativeListener;
    private String negativeText;
    private View.OnClickListener positiveListener;
    private String positiveText;
    private boolean showCloseBtn;
    private String title;

    public static class Builder {
        private boolean canceledOnTouchOutside;
        private Context context;
        private String iconUrl;
        private View.OnClickListener negativeListener;
        private String negativeText;
        private View.OnClickListener positiveListener;
        private String positiveText;
        private boolean showCloseBtn;
        private String title;

        public Builder(Context context) {
            this.context = context;
        }

        public MSDialog build() {
            MSDialog mSDialog = new MSDialog(this.context);
            mSDialog.title = this.title;
            mSDialog.iconUrl = this.iconUrl;
            mSDialog.showCloseBtn = this.showCloseBtn;
            mSDialog.canceledOnTouchOutside = this.canceledOnTouchOutside;
            mSDialog.positiveText = this.positiveText;
            mSDialog.negativeText = this.negativeText;
            mSDialog.negativeListener = this.negativeListener;
            mSDialog.positiveListener = this.positiveListener;
            return mSDialog;
        }

        public Builder setCanceledOnTouchOutside(boolean z) {
            this.canceledOnTouchOutside = z;
            return this;
        }

        public Builder setIconUrl(String str) {
            this.iconUrl = str;
            return this;
        }

        public Builder setNegativeButton(String str, View.OnClickListener onClickListener) {
            this.negativeText = str;
            this.negativeListener = onClickListener;
            return this;
        }

        public Builder setPositiveButton(String str, View.OnClickListener onClickListener) {
            this.positiveText = str;
            this.positiveListener = onClickListener;
            return this;
        }

        public Builder setShowCloseBtn(boolean z) {
            this.showCloseBtn = z;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }
    }

    public MSDialog(Context context) {
        super(context);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        setContentView(C15841R.layout.ms_dialog);
        C15950i c15950i = new C15950i(findViewById(C15841R.id.ms_dialog_root));
        if (!TextUtils.isEmpty(this.iconUrl)) {
            c15950i.m71670b(C15841R.id.ms_dialog_icon).m71668a(this.iconUrl, false);
        }
        c15950i.m71670b(C15841R.id.ms_dialog_title).m71667a(this.title);
        c15950i.m71670b(C15841R.id.ms_dialog_close).m71672d(this.showCloseBtn ? 0 : 8);
        if (!TextUtils.isEmpty(this.negativeText)) {
            c15950i.m71670b(C15841R.id.ms_dialog_negative).m71667a(this.negativeText);
        }
        C15950i c15950iM71670b = c15950i.m71670b(C15841R.id.ms_dialog_negative);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.core.view.MSDialog.1
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view) {
                super.safeOnClick(view);
                MSDialog.this.dismiss();
                if (MSDialog.this.negativeListener != null) {
                    MSDialog.this.negativeListener.onClick(view);
                }
            }
        };
        View view = c15950iM71670b.f59810d;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC16039o);
        }
        if (!TextUtils.isEmpty(this.positiveText)) {
            c15950i.m71670b(C15841R.id.ms_dialog_positive).m71667a(this.positiveText);
        }
        ViewOnClickListenerC16039o viewOnClickListenerC16039o2 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.core.view.MSDialog.2
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view2) {
                super.safeOnClick(view2);
                MSDialog.this.dismiss();
                if (MSDialog.this.positiveListener != null) {
                    MSDialog.this.positiveListener.onClick(view2);
                }
            }
        };
        View view2 = c15950i.m71670b(C15841R.id.ms_dialog_positive).f59810d;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC16039o2);
        }
        View view3 = c15950i.m71670b(C15841R.id.ms_dialog_close).f59810d;
        if (view3 != null) {
            view3.setOnClickListener(viewOnClickListenerC16039o2);
        }
        setCanceledOnTouchOutside(this.canceledOnTouchOutside);
        setCancelable(this.canceledOnTouchOutside);
    }
}
