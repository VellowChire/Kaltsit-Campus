package com.ubixnow.ooooo;

import android.R;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.StringRes;
import com.ubixnow.core.C23485R;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: compiled from: ToastUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00O {
    private static Toast OooO00o;

    public static void OooO00o(String str) {
        try {
            Toast toast = new Toast(BaseUtils.getContext());
            TextView textView = new TextView(BaseUtils.getContext());
            textView.setText(str);
            textView.setTextColor(-1);
            textView.setBackgroundResource(C23485R.drawable.ubix_feedback_toast_bg);
            textView.setPadding(oO00Oo00.OooO00o(16.0f), oO00Oo00.OooO00o(8.0f), oO00Oo00.OooO00o(16.0f), oO00Oo00.OooO00o(8.0f));
            toast.setView(textView);
            toast.show();
        } catch (Throwable unused) {
        }
    }

    public static void OooO0O0(String str) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 0);
            OooO00o = toastMakeText;
            toastMakeText.setText(str);
        } else {
            toast.setText(str);
        }
        OooO00o.show();
    }

    public static void OooO0OO(@StringRes int i) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 0);
            OooO00o = toastMakeText;
            toastMakeText.setText(i);
        } else {
            toast.setText(i);
        }
        ((TextView) OooO00o.getView().findViewById(R.id.message)).setGravity(17);
        OooO00o.show();
    }

    public static void OooO0Oo(String str) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 1);
            OooO00o = toastMakeText;
            toastMakeText.setText(str);
        } else {
            toast.setText(str);
        }
        OooO00o.show();
    }

    public static void OooO0O0(@StringRes int i) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 0);
            OooO00o = toastMakeText;
            toastMakeText.setText(i);
        } else {
            toast.setText(i);
        }
        OooO00o.show();
    }

    public static void OooO00o(@StringRes int i) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 0);
            OooO00o = toastMakeText;
            toastMakeText.setText(i);
        } else {
            toast.setText(i);
        }
        OooO00o.show();
    }

    public static void OooO0OO(String str) {
        Toast toast = OooO00o;
        if (toast == null) {
            Toast toastMakeText = Toast.makeText(BaseUtils.getContext(), (CharSequence) null, 0);
            OooO00o = toastMakeText;
            toastMakeText.setText(str);
        } else {
            toast.setText(str);
        }
        ((TextView) OooO00o.getView().findViewById(R.id.message)).setGravity(17);
        OooO00o.show();
    }
}
