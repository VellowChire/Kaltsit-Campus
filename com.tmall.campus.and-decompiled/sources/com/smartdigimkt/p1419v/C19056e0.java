package com.smartdigimkt.p1419v;

import android.app.Activity;
import com.smartdigimkt.p1407t.AbstractC18921a;
import com.smartdigimkt.p1411t3.C18966d;

/* JADX INFO: renamed from: com.smartdigimkt.v.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19056e0 extends AbstractC18921a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19060g0 f70261a;

    public C19056e0(C19060g0 c19060g0) {
        this.f70261a = c19060g0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C18966d c18966d = this.f70261a.f70274a;
        if (c18966d != null) {
            c18966d.m77883a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C18966d c18966d = this.f70261a.f70274a;
        if (c18966d != null) {
            c18966d.m77884b();
        }
    }
}
