package com.smartdigimkt.p1448z4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.z4.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19311f {
    /* JADX INFO: renamed from: a */
    public static void m78416a(String str) {
        List listM78414a;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268468224);
            Context contextM78225d = C19229g.m78213f().m78225d();
            if (contextM78225d != null) {
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                if (c19181aM78058a != null && !c19181aM78058a.f70662f && c19181aM78058a.f70667h0 != 1 && (listM78414a = m78414a(contextM78225d, intent)) != null && listM78414a.size() > 1) {
                    String str2 = ((ResolveInfo) listM78414a.get(0)).activityInfo != null ? ((ResolveInfo) listM78414a.get(0)).activityInfo.packageName : "";
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setPackage(str2);
                    }
                }
                contextM78225d.startActivity(intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78415a(Context context, String str) {
        try {
            WebLandPageActivity.m77852a(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m78414a(Context context, Intent intent) {
        ArrayList arrayList = new ArrayList();
        return (C19229g.m78213f().m78221a(C4902f.f15184bG) || C19229g.m78213f().m78221a(C4902f.f15185bH) || context == null) ? arrayList : context.getPackageManager().queryIntentActivities(intent, 131072);
    }
}
