package com.smartdigimkt.p1403s2;

import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.p1302c1.AbstractC17587b;
import com.smartdigimkt.p1327g.AbstractC17895u;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.s2.h */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18846h {

    /* JADX INFO: renamed from: a */
    public static final String[] f68839a = {"atwt:"};

    /* JADX INFO: renamed from: b */
    public static final Pattern f68840b = Pattern.compile("atwt://(.+?)#(.+?)/(.+?)(\\?(.*?))?");

    /* JADX INFO: renamed from: c */
    public static final HashMap f68841c = new HashMap();

    static {
        for (int i : AbstractC17895u.m76860b(9)) {
            f68841c.put(AbstractC17587b.m76565b(i), AbstractC17587b.m76564a(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77598a(String str) {
        String path;
        int iLastIndexOf;
        String str2 = (String) f68841c.get((TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (iLastIndexOf = path.lastIndexOf(".")) == -1) ? "" : path.substring(iLastIndexOf + 1));
        return str2 == null ? "" : str2;
    }
}
