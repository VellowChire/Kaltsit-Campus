package com.byazt.p505ln;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.byazt.ln.mg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 1719})
public class C8820mg {

    /* JADX INFO: renamed from: vf */
    public static SoftReference<Toast> f39130vf;

    /* JADX INFO: renamed from: vf */
    private static Toast m41052vf(Context context) {
        if (context == null) {
            SoftReference<Toast> softReference = f39130vf;
            if (softReference != null) {
                return softReference.get();
            }
            return null;
        }
        SoftReference<Toast> softReference2 = new SoftReference<>(Toast.makeText(context.getApplicationContext(), "", 0));
        f39130vf = softReference2;
        return softReference2.get();
    }

    /* JADX INFO: renamed from: vf */
    public static Toast m41053vf(Context context, String str, int i, int i2, int i3, int i4) {
        Toast toast = new Toast(context);
        toast.setDuration(i);
        toast.setGravity(i2, i3, i4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(m41051vf(context, 10.0f));
        gradientDrawable.setColor(Color.parseColor("#CC161823"));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m41051vf(context, 20.0f), m41051vf(context, 12.0f), m41051vf(context, 20.0f), m41051vf(context, 12.0f));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        return toast;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41054vf(Context context, String str, int i) {
        m41050a(context, str, i, 80, 0, m41051vf(context, 40.0f));
    }

    /* JADX INFO: renamed from: a */
    public static void m41050a(Context context, String str, int i, int i2, int i3, int i4) {
        Toast toastM41052vf = m41052vf(context);
        if (toastM41052vf != null) {
            toastM41052vf.setDuration(i);
            toastM41052vf.setGravity(i2, i3, i4);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(m41051vf(context, 10.0f));
            gradientDrawable.setColor(Color.parseColor("#CC161823"));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(m41051vf(context, 20.0f), m41051vf(context, 12.0f), m41051vf(context, 20.0f), m41051vf(context, 12.0f));
            TextView textView = new TextView(context);
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setText(str);
            textView.setTextSize(2, 14.0f);
            linearLayout.addView(textView);
            toastM41052vf.setView(linearLayout);
            toastM41052vf.show();
            return;
        }
        C8826qa.m41136vf("TToast", "toast msg: ".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: vf */
    private static int m41051vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
