package com.byazt.p777xt;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.luck.picture.lib.config.PictureMimeType;

/* JADX INFO: renamed from: com.byazt.xt.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 16})
public class C10836vf {
    /* JADX INFO: renamed from: vf */
    public static String m52955vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/images/");
        if (str.indexOf(".") > 0) {
            sb.append(str);
            return sb.toString();
        }
        sb.append(str);
        sb.append(PictureMimeType.PNG);
        return sb.toString();
    }
}
