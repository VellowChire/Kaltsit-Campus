package com.alipay.sdk.p048m.p090x;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p087u.C3777e;

/* JADX INFO: renamed from: com.alipay.sdk.m.x.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3791b {

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.b$a */
    public static class a implements DialogInterface.OnKeyListener {
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return i == 4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Dialog m3082a(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builderM3081a = m3081a(context, str, str3, onClickListener, str4, onClickListener2);
        builderM3081a.setTitle(str);
        builderM3081a.setMessage(str2);
        AlertDialog alertDialogCreate = builderM3081a.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnKeyListener(new a());
        try {
            alertDialogCreate.show();
        } catch (Throwable th) {
            C3777e.m2954a(C3721a.f5176A, "showDialog ", th);
        }
        return alertDialogCreate;
    }

    /* JADX INFO: renamed from: a */
    public static AlertDialog.Builder m3081a(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (!TextUtils.isEmpty(str3) && onClickListener2 != null) {
            builder.setPositiveButton(str3, onClickListener2);
        }
        if (!TextUtils.isEmpty(str2) && onClickListener != null) {
            builder.setNegativeButton(str2, onClickListener);
        }
        return builder;
    }
}
