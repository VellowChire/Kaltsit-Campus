package com.kwad.sdk.core.webview.p1134b.p1136b;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15236a;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.utils.C15537a;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15637y;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15235b {
    /* JADX INFO: renamed from: a */
    public static synchronized boolean m69546a(Context context, C15351b c15351b) {
        try {
            String str = c15351b.bgI;
            File file = new File(str);
            if (!C15637y.m71444Q(file)) {
                return false;
            }
            if (!TextUtils.isEmpty(c15351b.aEX)) {
                String fileMD5 = C15537a.getFileMD5(file);
                if (fileMD5 != null && fileMD5.length() > 10) {
                    fileMD5 = fileMD5.substring(0, 10);
                }
                if (!C15592br.isEquals(fileMD5, c15351b.aEX)) {
                    C15637y.m71465ad(file);
                    return false;
                }
            }
            C15237b.m69558a(c15351b, 2);
            try {
                C15236a.m69554f(context, str, C15236a.m69547K(context, c15351b.bgH));
                C15637y.m71465ad(file);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                C15237b.m69559a(c15351b, 0, 2, e.getMessage());
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
