package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.AbstractC19310e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseNewStyleSDKSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: i0 */
    public int f69082i0;

    /* JADX INFO: renamed from: j0 */
    public int f69083j0;

    public BaseNewStyleSDKSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77721a() {
        super.mo77721a();
        getMaterialRealSize();
    }

    public void getMaterialRealSize() {
        int i;
        int i2;
        String str = this.f69039c.f66774f;
        if (TextUtils.isEmpty(str)) {
            AbstractC18074c abstractC18074c = this.f69039c;
            int i3 = abstractC18074c.f66749K;
            if (i3 <= 0 || (i = abstractC18074c.f66750L) <= 0) {
                return;
            }
            this.f69082i0 = i3;
            this.f69083j0 = i;
            return;
        }
        AbstractC18074c abstractC18074c2 = this.f69039c;
        synchronized (abstractC18074c2) {
            i2 = abstractC18074c2.f66747I;
        }
        if (i2 > 0 || this.f69039c.m77076b() > 0) {
            this.f69082i0 = this.f69039c.m77079c();
            this.f69083j0 = this.f69039c.m77076b();
            return;
        }
        C19202e.m78157a().getClass();
        if (C19202e.m78158b()) {
            return;
        }
        C19050b0.m77962a().getClass();
        int[] iArrM78413a = AbstractC19310e.m78413a(C19050b0.m77963a(1, str));
        if (iArrM78413a != null) {
            this.f69082i0 = iArrM78413a[0];
            this.f69083j0 = iArrM78413a[1];
        }
    }

    public BaseNewStyleSDKSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    /* JADX INFO: renamed from: a */
    public final void mo77742a(int i, boolean z) {
        super.mo77742a(i, z);
    }
}
