package p007cj.mobile;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _a6 {

    /* JADX INFO: renamed from: _a */
    public static volatile String f224_a;

    /* JADX INFO: renamed from: _b */
    public static volatile String f225_b;

    /* JADX INFO: renamed from: _c */
    public static volatile String f226_c;

    /* JADX INFO: renamed from: _d */
    public static volatile String f227_d;

    /* JADX INFO: renamed from: _a */
    public static String m382_a() {
        if (!TextUtils.isEmpty(f224_a)) {
            return f224_a;
        }
        try {
            Context context = PtgAdSdk.getContext();
            if (context != null) {
                CharSequence charSequence = context.getApplicationInfo().nonLocalizedLabel;
                if (charSequence != null) {
                    f224_a = charSequence.toString();
                }
                if (TextUtils.isEmpty(f224_a)) {
                    PackageManager packageManager = context.getPackageManager();
                    f224_a = packageManager.getApplicationInfo(context.getPackageName(), 128).loadLabel(packageManager).toString();
                }
            }
        } catch (Exception unused) {
        }
        return f224_a;
    }
}
