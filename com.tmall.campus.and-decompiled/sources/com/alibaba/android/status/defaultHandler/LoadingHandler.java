package com.alibaba.android.status.defaultHandler;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.alibaba.android.R$layout;
import com.alibaba.android.R$style;
import com.alibaba.android.core.CashierPresenter;
import com.alibaba.android.status.Container;

/* JADX INFO: loaded from: classes2.dex */
public class LoadingHandler {
    public Container mWindow;

    public void onShowLoading(CashierPresenter cashierPresenter, final Context context, int i) {
        if (this.mWindow == null) {
            this.mWindow = new Container(context, R$style.Dialog_Status_Container);
            this.mWindow.setContentView(View.inflate(context, R$layout.progressbar_layout, null));
            this.mWindow.initPosition();
            this.mWindow.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.alibaba.android.status.defaultHandler.LoadingHandler.1
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface.dismiss();
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        ((Activity) context2).finish();
                    }
                }
            });
            this.mWindow.show();
        }
    }

    public void onFinishLoading(CashierPresenter cashierPresenter, Context context, int i) {
        Container container = this.mWindow;
        if (container != null) {
            container.dismiss();
            this.mWindow.setOnCancelListener(null);
            this.mWindow = null;
        }
    }
}
