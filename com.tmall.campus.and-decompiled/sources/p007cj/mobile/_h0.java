package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _h0 {
    /* JADX INFO: renamed from: _a */
    public static AppCompatActivity m729_a(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return m729_a(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: _b */
    public static Activity m730_b(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m730_b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: _c */
    public static void m731_c(Context context) {
        ActionBar supportActionBar;
        if (m729_a(context) != null && (supportActionBar = m729_a(context).getSupportActionBar()) != null) {
            supportActionBar.show();
        }
        if (m730_b(context) != null) {
            m730_b(context).getWindow().clearFlags(1024);
        }
    }
}
