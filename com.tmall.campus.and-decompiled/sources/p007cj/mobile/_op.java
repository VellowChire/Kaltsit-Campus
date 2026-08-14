package p007cj.mobile;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class _op {

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f2286_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public static final AtomicInteger f2287_b = new AtomicInteger(0);

    /* JADX INFO: renamed from: _c */
    public static volatile String f2288_c = "";

    /* JADX INFO: renamed from: cj.mobile._op$_a */
    public interface InterfaceC1686_a {
    }

    /* JADX INFO: renamed from: _a */
    public static String m1058_a(Context context) {
        if (context == null) {
            if (TextUtils.isEmpty(f2288_c)) {
                return "";
            }
        } else {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    return defaultUserAgent != null ? defaultUserAgent : "";
                } catch (Exception unused) {
                    return "";
                }
            }
            if (TextUtils.isEmpty(f2288_c)) {
                return "";
            }
        }
        return f2288_c;
    }

    /* JADX INFO: renamed from: _a */
    public static void m1059_a(InterfaceC1686_a interfaceC1686_a, String str) {
        if (interfaceC1686_a != null) {
            if (str == null) {
                str = "";
            }
            try {
                _c7 _c7Var = ((_on) interfaceC1686_a).f2283_a;
                if (_c7Var != null) {
                    _c7Var.f474_z = TextUtils.isEmpty(str) ? "" : str;
                }
            } catch (Exception unused) {
            }
        }
    }
}
