package com.byazt.p817zn;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.zn.c */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 527})
public class C11113c {
    /* JADX INFO: renamed from: vf */
    public static void m54299vf(final Uri uri, final C9397gn c9397gn) {
        if (c9397gn == null || !c9397gn.m44618vf(uri)) {
            return;
        }
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c9397gn.m44522a(uri);
                }
            });
        } catch (Exception e) {
            C8826qa.m41121a("WebView", "TTAndroidObj handleUri exception: ".concat(String.valueOf(e)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54300vf(final InterfaceC9139dt interfaceC9139dt, final int i, final boolean z) {
        if (interfaceC9139dt == null) {
            return;
        }
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zn.c.2
            @Override // java.lang.Runnable
            public void run() {
                String userAgentString = interfaceC9139dt.getUserAgentString();
                if (TextUtils.isEmpty(userAgentString)) {
                    return;
                }
                StringBuilder sb = new StringBuilder(userAgentString);
                sb.append(" open_news open_news_u_s/");
                sb.append(i);
                if (z) {
                    sb.append("/");
                    sb.append(C11136po.m54582y());
                }
                interfaceC9139dt.setUserAgentString(sb.toString());
            }
        });
    }
}
