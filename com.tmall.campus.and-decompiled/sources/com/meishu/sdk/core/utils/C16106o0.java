package com.meishu.sdk.core.utils;

import android.app.Activity;
import com.meishu.sdk.core.service.AbstractC16040a;
import com.meishu.sdk.core.service.C16043d;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.o0 */
/* JADX INFO: compiled from: OpenDeepLinkUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16106o0 extends AbstractC16040a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f60239a;

    public C16106o0(boolean z) {
        this.f60239a = z;
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityPause(Activity activity) {
    }

    @Override // com.meishu.sdk.core.service.AbstractC16040a, com.meishu.sdk.core.service.InterfaceC16044e
    public void onActivityResume(Activity activity) {
        C16109p0.m71944a(this.f60239a);
        C16043d.m71788b(this);
    }

    @Override // com.meishu.sdk.core.service.InterfaceC16044e
    public boolean onAppStateUpdate(boolean z) {
        return true;
    }
}
