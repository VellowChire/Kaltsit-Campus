package com.byazt.p291bw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Toast;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bw.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1401, 71})
public final class C7300dt {

    /* JADX INFO: renamed from: vf */
    public static Toast f30723vf;

    /* JADX INFO: renamed from: vf */
    public static void m30557vf(Context context, String str) {
        m30558vf(context, str, 0);
    }

    /* JADX INFO: renamed from: vf */
    public static void m30558vf(Context context, String str, int i) {
        Toast toastM30556vf = m30556vf(context);
        if (toastM30556vf != null) {
            toastM30556vf.setDuration(i);
            toastM30556vf.setText(String.valueOf(str));
            toastM30556vf.show();
            return;
        }
        C8651a.m40000a("TToast", "toast msg: ".concat(String.valueOf(str)));
    }

    @SuppressLint({"ShowToast"})
    /* JADX INFO: renamed from: vf */
    private static Toast m30556vf(Context context) {
        if (context == null) {
            return f30723vf;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), "", 0);
        f30723vf = toastMakeText;
        return toastMakeText;
    }
}
