package com.kwad.sdk.p1162m;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1162m.C15449d;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15554ai;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.m.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15438a {
    public static final String TAG = "Ranger_" + C15448c.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static void m70235a(@NonNull C15449d c15449d) {
        final List<C15449d.a> list = c15449d.bmR;
        if (list == null || list.isEmpty()) {
            return;
        }
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.m.a.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityCreated */
            public final void mo63425a(Activity activity, Bundle bundle) {
                super.mo63425a(activity, bundle);
                try {
                    C15438a.m70234a(activity, list);
                } catch (Throwable th) {
                    C14994c.m68249e(C15438a.TAG, Log.getStackTraceString(th));
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70234a(Activity activity, @NonNull List<C15449d.a> list) {
        try {
            for (C15449d.a aVar : list) {
                if (aVar != null) {
                    String strM70236e = "";
                    if (TextUtils.equals(activity.getClass().getName(), aVar.bmT)) {
                        strM70236e = aVar.bmT;
                    } else if (!TextUtils.isEmpty(aVar.bmU) && activity.getClass().getName().startsWith(aVar.bmT)) {
                        strM70236e = m70236e(activity, aVar.bmU);
                    }
                    if (!TextUtils.isEmpty(strM70236e)) {
                        int iM70920b = C15554ai.m70920b("ksadsdk_perf_ranger_v2", strM70236e, 0) + 1;
                        C15554ai.m70894a("ksadsdk_perf_ranger_v2", strM70236e, iM70920b);
                        C14994c.m68247d(TAG, "act:" + strM70236e + " num:" + iM70920b);
                    }
                }
            }
        } catch (Throwable th) {
            C14994c.m68249e(TAG, "record:" + Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m70236e(Object obj, String str) {
        Object field;
        if (!TextUtils.isEmpty(str) && (field = C15547ab.getField(obj, str)) != null) {
            return field.getClass().getName();
        }
        return "";
    }
}
