package com.byazt.p435ih;

import android.text.TextUtils;
import com.byazt.p271az.C7095mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.ih.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 602, 16})
public class C8325vf {
    /* JADX INFO: renamed from: vf */
    public static String m38210vf(String str) {
        if (!C8826qa.m41130t() || TextUtils.isEmpty(str)) {
            return str;
        }
        C7095mj c7095mj = new C7095mj(C9420y.m44864qa().m44937td());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = c7095mj.m28585a().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(c7095mj.m28586vf());
                } else {
                    sb.append("?");
                    sb.append(c7095mj.m28586vf());
                }
            }
        }
        return sb.toString();
    }
}
