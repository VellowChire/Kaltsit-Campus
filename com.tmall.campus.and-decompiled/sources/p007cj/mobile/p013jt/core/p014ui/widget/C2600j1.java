package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.Pair;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2600j1 {
    /* JADX INFO: renamed from: a */
    public static void m1786a(TextView textView, Drawable drawable, Pair pair, String str, int i, int i2) {
        if (textView == null || drawable == null) {
            return;
        }
        Context context = textView.getContext();
        drawable.setBounds(0, 0, (int) ((((Float) pair.first).floatValue() * context.getResources().getDisplayMetrics().density) + 0.5f), (int) ((((Float) pair.second).floatValue() * context.getResources().getDisplayMetrics().density) + 0.5f));
        if (i == 1) {
            SpannableString spannableString = new SpannableString("  ".concat(str));
            spannableString.setSpan(new C2597i1(drawable), 0, 1, 33);
            textView.setText(spannableString);
        } else {
            textView.setText(str);
            textView.setCompoundDrawablePadding(C2325j1.m1518a(textView.getContext(), i2));
            textView.setCompoundDrawables(drawable, null, null, null);
        }
    }
}
