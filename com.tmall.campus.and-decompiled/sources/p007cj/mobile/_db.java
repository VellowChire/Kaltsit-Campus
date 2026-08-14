package p007cj.mobile;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _db {

    /* JADX INFO: renamed from: _a */
    public static final HashMap f708_a = new HashMap();

    /* JADX INFO: renamed from: _a */
    public static void m558_a(TextView textView) {
        _dc _dcVar = _dc.PTG_AD_HOT_AREA_BG;
        if (textView != null) {
            Context context = textView.getContext();
            HashMap map = f708_a;
            Drawable drawable = map.containsKey(_dcVar) ? (Drawable) ((WeakReference) map.get(_dcVar)).get() : null;
            if (drawable == null) {
                _d9 _d9Var = (_d9) _da.f707_a.get(_dcVar);
                GradientDrawable gradientDrawableMo557_a = _d9Var != null ? _d9Var.mo557_a(context) : null;
                map.put(_dcVar, new WeakReference(gradientDrawableMo557_a));
                drawable = gradientDrawableMo557_a;
            }
            if (drawable != null) {
                textView.setBackground(drawable);
            }
        }
    }
}
