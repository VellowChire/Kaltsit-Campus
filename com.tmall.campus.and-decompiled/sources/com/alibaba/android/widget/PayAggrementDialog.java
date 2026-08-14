package com.alibaba.android.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import com.alibaba.android.R$color;
import com.alibaba.android.R$id;
import com.alibaba.android.R$layout;
import com.alibaba.android.status.AggrementCallback;
import com.alibaba.android.utils.SPUtils;

/* JADX INFO: loaded from: classes2.dex */
public class PayAggrementDialog extends Dialog implements View.OnClickListener {
    public AggrementCallback callback;
    public CheckBox remind;
    public SPUtils spUtils;

    public PayAggrementDialog(@NonNull Context context) {
        super(context);
        this.spUtils = new SPUtils(context);
    }

    public PayAggrementDialog setCallback(AggrementCallback aggrementCallback) {
        this.callback = aggrementCallback;
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.pay_aggreement_dialog);
        initDialogView();
        this.remind = (CheckBox) findViewById(R$id.cashier_remind);
        findViewById(R$id.cashier_close).setOnClickListener(this);
        findViewById(R$id.cashier_submit).setOnClickListener(this);
    }

    public final void initDialogView() {
        WindowManager windowManager = getWindow().getWindowManager();
        getWindow().setBackgroundDrawableResource(R$color.cashier_transparent);
        Display defaultDisplay = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = defaultDisplay.getWidth() - sp2px(getContext(), 100.0f);
        getWindow().setAttributes(attributes);
    }

    public final int sp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.cashier_close) {
            this.callback.cancel();
            dismiss();
        } else if (view.getId() == R$id.cashier_submit) {
            cacheRemind();
            this.callback.submit();
            dismiss();
        }
    }

    public void cacheRemind() {
        if (this.remind.isChecked()) {
            this.spUtils.putBoolean("key_cashier_remind", true);
        }
    }

    public boolean needRemind() {
        return !this.spUtils.getBoolean("key_cashier_remind", false);
    }
}
