package com.ali.user.mobile.p025ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.ali.user.mobile.C2723R;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.utils.ScreenUtil;

/* JADX INFO: loaded from: classes.dex */
public class AliUserDialog extends Dialog {
    private final String mMessage;
    private final String mNegativeText;
    private final String mPositiveText;
    private final String mTitle;
    private final NegativeClickListener negativeClickListener;
    private final PositiveClickListener positiveClickListener;

    public interface NegativeClickListener {
        void onClick(View view);
    }

    public interface PositiveClickListener {
        void onClick(View view);
    }

    private AliUserDialog(Context context, String str, String str2, String str3, String str4, PositiveClickListener positiveClickListener, NegativeClickListener negativeClickListener) {
        super(context, C2723R.style.AliUserDialogTheme);
        this.mTitle = str;
        this.mMessage = str2;
        this.mPositiveText = str3;
        this.mNegativeText = str4;
        this.positiveClickListener = positiveClickListener;
        this.negativeClickListener = negativeClickListener;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2723R.layout.aliuser_dialog_layout);
        setCanceledOnTouchOutside(false);
        initView();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        try {
            getWindow().setLayout((int) (((double) getContext().getResources().getDisplayMetrics().widthPixels) * 0.73d), -2);
        } catch (Throwable unused) {
        }
    }

    public static Builder Builder(Context context) {
        return new Builder(context);
    }

    private void initView() {
        Button button = (Button) findViewById(C2723R.id.aliuser_dialog_confirm);
        Button button2 = (Button) findViewById(C2723R.id.aliuser_dialog_cancel);
        TextView textView = (TextView) findViewById(C2723R.id.aliuser_dialog_title);
        TextView textView2 = (TextView) findViewById(C2723R.id.aliuser_dialog_message);
        View viewFindViewById = findViewById(C2723R.id.aliuser_dialog_split);
        if (!TextUtils.isEmpty(this.mTitle)) {
            textView.setText(this.mTitle);
            textView.setVisibility(0);
            try {
                textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
                textView.getPaint().setStrokeWidth(0.7f);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            textView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            textView2.setText(this.mMessage);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mPositiveText)) {
            button.setText(this.mPositiveText);
            button.setVisibility(0);
        } else {
            button.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mNegativeText)) {
            button2.setText(this.mNegativeText);
            button2.setVisibility(0);
        } else {
            button2.setVisibility(8);
        }
        if (this.positiveClickListener != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.ui.widget.AliUserDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AliUserDialog.this.positiveClickListener.onClick(view);
                }
            });
        }
        if (this.negativeClickListener != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.ali.user.mobile.ui.widget.AliUserDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AliUserDialog.this.negativeClickListener.onClick(view);
                }
            });
        }
        if (!TextUtils.isEmpty(this.mPositiveText) && !TextUtils.isEmpty(this.mNegativeText)) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        scaleTextSize(button, button2, textView, textView2);
    }

    public AliUserDialog shown() {
        show();
        return this;
    }

    public static class Builder {
        private Context mContext;
        private String mMessage;
        private String mNegativeText;
        private NegativeClickListener mOnNegativeClickListener;
        private PositiveClickListener mPositiveClickListener;
        private String mPositiveText;
        private String mTitle;

        private Builder(Context context) {
            this.mContext = context;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder setMessage(String str) {
            this.mMessage = str;
            return this;
        }

        public Builder setOnPositiveClickListener(String str, PositiveClickListener positiveClickListener) {
            this.mPositiveText = str;
            this.mPositiveClickListener = positiveClickListener;
            return this;
        }

        public Builder setOnNegativeClickListener(String str, NegativeClickListener negativeClickListener) {
            this.mNegativeText = str;
            this.mOnNegativeClickListener = negativeClickListener;
            return this;
        }

        public AliUserDialog build() {
            return new AliUserDialog(this.mContext, this.mTitle, this.mMessage, this.mPositiveText, this.mNegativeText, this.mPositiveClickListener, this.mOnNegativeClickListener);
        }
    }

    public static int getScaleSize(int i) {
        if (!DataProviderFactory.getDataProvider().enableElder()) {
            return i;
        }
        if (i < 12) {
            return 15;
        }
        if (i >= 12 && i < 15) {
            return 18;
        }
        if (i < 15 || i >= 18) {
            return (i < 18 || i >= 21) ? 30 : 24;
        }
        return 21;
    }

    public static void scaleTextSize(TextView... textViewArr) {
        if (DataProviderFactory.getDataProvider().enableElder()) {
            for (TextView textView : textViewArr) {
                if (textView != null) {
                    int iPxTodip = ScreenUtil.pxTodip(DataProviderFactory.getApplicationContext(), textView.getTextSize());
                    int scaleSize = getScaleSize(iPxTodip);
                    if (scaleSize != iPxTodip) {
                        textView.setTextSize(1, scaleSize);
                    }
                }
            }
        }
    }
}
