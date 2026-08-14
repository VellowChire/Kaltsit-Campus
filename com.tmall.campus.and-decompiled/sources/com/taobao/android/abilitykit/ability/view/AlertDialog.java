package com.taobao.android.abilitykit.ability.view;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.taobao.android.abilitykit.C19606R;

/* JADX INFO: loaded from: classes6.dex */
public class AlertDialog {
    private static final String TAG = "AlertDialog";
    private Activity activity;
    private android.app.AlertDialog mDialog;

    public AlertDialog(Activity activity, IAlertResultListener iAlertResultListener, String str, String str2, String str3, String str4) {
        createDialog(activity, iAlertResultListener, str, str2, str3, str4);
    }

    private void createDialog(Activity activity, final IAlertResultListener iAlertResultListener, String str, String str2, String str3, String str4) {
        if (activity == null || TextUtils.isEmpty(str2)) {
            return;
        }
        this.activity = activity;
        String string = activity.getString(C19606R.string.ak_alert_confirm);
        AlertDialog.Builder builderCreateAlertDialogBuilder = createAlertDialogBuilder(str, str2, str3, activity);
        if (!TextUtils.isEmpty(str3)) {
            builderCreateAlertDialogBuilder.setNegativeButton(str3, new DialogInterface.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                    if (iAlertResultListener2 != null) {
                        iAlertResultListener2.onResult(false);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = string;
        }
        builderCreateAlertDialogBuilder.setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                if (iAlertResultListener2 != null) {
                    iAlertResultListener2.onResult(true);
                }
            }
        }).setCancelable(!TextUtils.isEmpty(str3)).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.taobao.android.abilitykit.ability.view.AlertDialog.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                IAlertResultListener iAlertResultListener2 = iAlertResultListener;
                if (iAlertResultListener2 != null) {
                    iAlertResultListener2.onResult(false);
                }
            }
        });
        this.mDialog = builderCreateAlertDialogBuilder.create();
    }

    public void show() {
        Activity activity;
        if (this.mDialog == null || (activity = this.activity) == null || activity.isFinishing()) {
            return;
        }
        this.mDialog.show();
    }

    @TargetApi(11)
    private static AlertDialog.Builder createAlertDialogBuilder(String str, String str2, String str3, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, 3);
        if (!TextUtils.isEmpty(str)) {
            builder.setTitle(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            builder.setMessage(str2);
        }
        return builder;
    }
}
