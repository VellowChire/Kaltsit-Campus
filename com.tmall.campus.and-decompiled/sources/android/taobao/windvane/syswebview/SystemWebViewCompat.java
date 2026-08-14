package android.taobao.windvane.syswebview;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public class SystemWebViewCompat {
    public static PackageInfo getCurrentWebViewPackage(Context context) {
        return WebView.getCurrentWebViewPackage();
    }
}
