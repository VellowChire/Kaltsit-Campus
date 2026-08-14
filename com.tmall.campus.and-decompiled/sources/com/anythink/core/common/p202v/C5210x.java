package com.anythink.core.common.p202v;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.basead.p106ui.web.WebLandPageActivity;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.v.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5210x {
    /* JADX INFO: renamed from: a */
    public static void m14757a(String str) {
        List<ResolveInfo> listM14755a;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268468224);
            Context contextM8317g = C4569s.m8182b().m8317g();
            if (contextM8317g != null) {
                C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                if (c5263bM15374b != null && c5263bM15374b.m15223aR() && (listM14755a = m14755a(contextM8317g, intent)) != null && listM14755a.size() > 1) {
                    String str2 = listM14755a.get(0).activityInfo != null ? listM14755a.get(0).activityInfo.packageName : "";
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setPackage(str2);
                    }
                }
                contextM8317g.startActivity(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14756a(Context context, String str) {
        try {
            WebLandPageActivity.m7489a(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<ResolveInfo> m14755a(Context context, Intent intent) {
        ArrayList arrayList = new ArrayList();
        return (C4569s.m8182b().m8303c(C4902f.f15184bG) || C4569s.m8182b().m8303c(C4902f.f15185bH) || context == null || intent == null) ? arrayList : context.getPackageManager().queryIntentActivities(intent, 131072);
    }
}
