package com.kwad.components.p890ad.reward;

import android.os.Looper;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13257b {

    /* JADX INFO: renamed from: rZ */
    private final Set<InterfaceC13284l> f56516rZ;

    public /* synthetic */ C13257b(byte b) {
        this();
    }

    private C13257b() {
        this.f56516rZ = new HashSet();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.b$a */
    public static class a {

        /* JADX INFO: renamed from: sb */
        private static final C13257b f56518sb = new C13257b(0);
    }

    /* JADX INFO: renamed from: gw */
    public static C13257b m60914gw() {
        return a.f56518sb;
    }

    /* JADX INFO: renamed from: a */
    public final void m60916a(InterfaceC13284l interfaceC13284l) {
        if (interfaceC13284l != null) {
            this.f56516rZ.add(interfaceC13284l);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60917b(InterfaceC13284l interfaceC13284l) {
        this.f56516rZ.remove(interfaceC13284l);
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: gx */
    private void m60915gx() {
        if (this.f56516rZ.size() == 0) {
            return;
        }
        Iterator<InterfaceC13284l> it = this.f56516rZ.iterator();
        while (it.hasNext()) {
            it.next().onRewardVerify();
        }
    }

    public final void notifyRewardVerify() {
        if (isMainThread()) {
            m60915gx();
        } else {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.b.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13257b.this.notifyRewardVerify();
                }
            });
        }
    }
}
