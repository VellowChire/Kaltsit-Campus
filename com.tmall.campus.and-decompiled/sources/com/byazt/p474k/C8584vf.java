package com.byazt.p474k;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.k.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 871, 16})
public class C8584vf {

    /* JADX INFO: renamed from: vf */
    public static final String f38049vf;

    static {
        StringBuilder sb = new StringBuilder();
        String str = Build.VERSION.RELEASE;
        boolean z = !TextUtils.isEmpty(str);
        String str2 = Build.ID;
        boolean z2 = !TextUtils.isEmpty(str2);
        boolean z3 = "REL".equals(Build.VERSION.CODENAME) && !TextUtils.isEmpty(Build.MODEL);
        sb.append("AppDownloader");
        if (z) {
            sb.append("/");
            sb.append(str);
        }
        sb.append(" (Linux; U; Android");
        if (z) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append(str);
        }
        if (z3 || z2) {
            sb.append(";");
            if (z3) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(Build.MODEL);
            }
            if (z2) {
                sb.append(" Build/");
                sb.append(str2);
            }
        }
        sb.append(")");
        f38049vf = sb.toString();
    }
}
