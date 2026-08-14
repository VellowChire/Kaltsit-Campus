package com.smartdigimkt.p1371n1;

import android.content.Context;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1377o1.C18393b;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.n1.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18318q extends AbstractC18305d {

    /* JADX INFO: renamed from: g */
    public InterfaceC18164a f67917g;

    /* JADX INFO: renamed from: h */
    public BaseSdkSplashATView f67918h;

    /* JADX INFO: renamed from: i */
    public boolean f67919i;

    public C18318q(Context context, C18016a c18016a, String str, boolean z) {
        super(context, c18016a, str, z);
    }

    @Override // com.smartdigimkt.p1371n1.AbstractC18305d
    /* JADX INFO: renamed from: d */
    public final boolean mo77338d() {
        try {
            if (m77336a()) {
                return C18393b.m77388a(this.f67884a).m77390a(this.f67888e, this.f67885b, this.f67887d);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
