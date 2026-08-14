package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.a2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5989a2 {
    /* JADX INFO: renamed from: a */
    private static String m19440a(Context context) {
        StringBuilder sb = new StringBuilder();
        String strM20107b = AbstractC6079b7.m20107b();
        String strM20118h = AbstractC6079b7.m20118h();
        String strM20113e = AbstractC6079b7.m20113e();
        String strM20104a = AbstractC6079b7.m20104a();
        long jM20110d = AbstractC6079b7.m20110d();
        String strM20108c = AbstractC6079b7.m20108c();
        sb.append(strM20107b);
        sb.append(strM20118h);
        sb.append(strM20113e);
        sb.append(strM20104a);
        sb.append(jM20110d);
        sb.append(strM20108c);
        sb.append(System.currentTimeMillis());
        String strM24641a = AbstractC6607th.m24641a(sb.toString());
        AbstractC6595t5.m24574b(context, AbstractC6595t5.m24566a(), "scopeID", strM24641a);
        return strM24641a;
    }

    /* JADX INFO: renamed from: b */
    public static String m19441b(Context context) {
        String strM24567a = AbstractC6595t5.m24567a(context, AbstractC6595t5.m24566a(), "scopeID", (String) null);
        return TextUtils.isEmpty(strM24567a) ? m19440a(context) : strM24567a;
    }
}
