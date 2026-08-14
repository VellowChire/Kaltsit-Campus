package com.kwad.library.solder.p1074a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.library.p1070b.C14336a;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1076b.C14358a;
import com.kwad.library.solder.lib.p1076b.C14360c;
import com.kwad.library.solder.lib.p1077c.C14363b;

/* JADX INFO: renamed from: com.kwad.library.solder.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14349a {
    /* JADX INFO: renamed from: n */
    public static C14336a m66133n(Context context, String str) {
        AbstractC14351a abstractC14351aM66283p = C14377i.m66273DQ().m66283p(context, str);
        if (abstractC14351aM66283p != null && abstractC14351aM66283p.isLoaded() && (abstractC14351aM66283p instanceof C14336a)) {
            return (C14336a) abstractC14351aM66283p;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m66132a(Context context, @NonNull C14363b c14363b, InterfaceC14370b.c cVar) {
        C14377i.m66273DQ().m66281a(context, new C14360c(c14363b), cVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m66131a(Context context, @NonNull C14363b c14363b, InterfaceC14370b.a aVar) {
        C14377i.m66273DQ().m66281a(context, new C14358a(c14363b), aVar);
    }

    /* JADX INFO: renamed from: o */
    public static void m66134o(Context context, String str) {
        C14377i.m66273DQ().m66282o(context, str);
    }
}
