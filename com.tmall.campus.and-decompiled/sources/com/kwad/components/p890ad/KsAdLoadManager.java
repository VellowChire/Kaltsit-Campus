package com.kwad.components.p890ad;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.p974c.C13577d;
import com.kwad.components.core.p974c.C13580g;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.components.p890ad.adbit.C13024e;
import com.kwad.components.p890ad.p930j.C13215b;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class KsAdLoadManager {

    /* JADX INFO: renamed from: bC */
    private volatile boolean f54945bC;

    public /* synthetic */ KsAdLoadManager(byte b) {
        this();
    }

    private KsAdLoadManager() {
        this.f54945bC = false;
    }

    public enum Holder {
        INSTANCE;

        private final KsAdLoadManager mInstance = new KsAdLoadManager(0);

        Holder() {
        }
    }

    /* JADX INFO: renamed from: O */
    public static KsAdLoadManager m59006O() {
        return Holder.INSTANCE.mInstance;
    }

    /* JADX INFO: renamed from: a */
    public final void m59009a(@NonNull C13951a c13951a) {
        if (!C15472o.m70427Gs().m70449GV()) {
            C15085e c15085e = C15085e.aTb;
            C13951a.m64643a(c13951a, c15085e.errorCode, c15085e.msg, true);
        } else {
            if (C13024e.m59029c(c13951a) || m59008b(c13951a)) {
                return;
            }
            if (!this.f54945bC) {
                m59007P();
                this.f54945bC = true;
            }
            C13577d.m63010oM().m63012d(c13951a);
        }
    }

    /* JADX INFO: renamed from: P */
    private static void m59007P() {
        boolean zM68164KP = C14969e.m68164KP();
        C14994c.m68247d("AdLoadManager", "reportInstallerCheckRecord isInstallerCheckEnable: " + zM68164KP);
        if (zM68164KP) {
            Context context = ServiceProvider.getContext();
            try {
                C13215b.m60542ak(context);
                C13215b.m60543al(context);
            } catch (Throwable th) {
                C15262b.m69613u(th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m59008b(C13951a c13951a) {
        try {
            C14513d.m67002f(DevelopMangerComponents.class);
            return false;
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized <T> void m59011b(List<T> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C13580g.m63030oV().add(it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized <T> void m59010a(T t) {
        C13580g.m63030oV().add(t);
    }
}
