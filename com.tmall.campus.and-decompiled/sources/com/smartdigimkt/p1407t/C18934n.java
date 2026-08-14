package com.smartdigimkt.p1407t;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.p1309d1.DialogC17649i;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.t.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18934n {

    /* JADX INFO: renamed from: a */
    public DialogC17649i f69955a;

    /* JADX INFO: renamed from: a */
    public final void m77870a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18933m interfaceC18933m) {
        Context context2;
        try {
            C18932l c18932lM77862a = C18932l.m77862a();
            synchronized (c18932lM77862a.f69953r) {
                try {
                    WeakReference weakReference = c18932lM77862a.f69952q;
                    context2 = weakReference != null ? (Activity) weakReference.get() : null;
                } finally {
                }
            }
            if ((context instanceof Activity) || context2 == null) {
                context2 = context;
            }
            DialogC17649i dialogC17649i = new DialogC17649i(context2, AbstractC19247k.m78322a(context, "myoffer_feedback_dialog", "style"));
            this.f69955a = dialogC17649i;
            dialogC17649i.f65451d = interfaceC18933m;
            dialogC17649i.f65449b = abstractC18074c;
            dialogC17649i.f65450c = c18016a;
            if (abstractC18074c != null) {
                dialogC17649i.f65469v = abstractC18074c.f66758T;
            }
            dialogC17649i.show();
        } catch (Throwable th) {
            AbstractC19029h.m77935a("show feedback dialog error", th.getMessage() + ", " + AbstractC19247k.m78327a(th.getStackTrace()), C19229g.m78213f().m78227g(), "");
        }
    }
}
