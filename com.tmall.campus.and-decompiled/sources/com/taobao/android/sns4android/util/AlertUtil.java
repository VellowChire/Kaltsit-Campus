package com.taobao.android.sns4android.util;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ali.user.mobile.helper.IDialogHelper;
import com.taobao.android.sns4android.C20133R;

/* JADX INFO: loaded from: classes6.dex */
public class AlertUtil {
    public static void alertConfirm(Context context, AlertModel alertModel, IDialogHelper iDialogHelper) {
        View viewInflate = LayoutInflater.from(context).inflate(C20133R.layout.aliuser_alert_confirm_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C20133R.id.dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(C20133R.id.dialog_content);
        if (!TextUtils.isEmpty(alertModel.title)) {
            textView.setText(alertModel.title);
        }
        String str = alertModel.content;
        if (str != null) {
            textView2.setText(str);
        }
        iDialogHelper.alert((Activity) context, "", viewInflate, context.getString(C20133R.string.aliuser_i_know), new DialogInterface.OnClickListener() { // from class: com.taobao.android.sns4android.util.AlertUtil.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }, null, null, Boolean.FALSE, null);
    }
}
