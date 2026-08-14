package com.kwad.sdk.collector;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15546aa;
import com.kwad.sdk.utils.C15568aw;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kwad.sdk.collector.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14455f {
    @Nullable
    /* JADX INFO: renamed from: Ia */
    public static JSONArray m66698Ia() {
        Context context = ServiceProvider.getContext();
        List<C14456g> listM66700bG = m66700bG(context);
        listM66700bG.add(m66699bF(context));
        return C14456g.m66701C(listM66700bG);
    }

    /* JADX INFO: renamed from: bF */
    private static C14456g m66699bF(Context context) {
        boolean zM71054dK = C15568aw.m71054dK(context);
        C14994c.m68247d("InfoCollector", "queryAccessibilityServicePermission result: " + zM71054dK);
        return new C14456g(C12995g.f54650k, zM71054dK ? C14456g.PERMISSION_GRANTED : C14456g.PERMISSION_DENIED);
    }

    @NonNull
    /* JADX INFO: renamed from: bG */
    private static List<C14456g> m66700bG(Context context) {
        String[] strArrM70788di;
        int i;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (context != null && (strArrM70788di = C15546aa.m70788di(context)) != null) {
            for (String str : strArrM70788di) {
                int iM71051aA = C15568aw.m71051aA(context, str);
                if (iM71051aA == 0) {
                    i = C14456g.PERMISSION_GRANTED;
                } else if (iM71051aA == -1) {
                    i = C14456g.PERMISSION_DENIED;
                } else {
                    i = C14456g.aJf;
                }
                copyOnWriteArrayList.add(new C14456g(str, i));
            }
        }
        return copyOnWriteArrayList;
    }
}
