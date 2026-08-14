package com.anythink.core.p215e;

import android.util.Log;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p190t.InterfaceC5126a;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5275n;

/* JADX INFO: renamed from: com.anythink.core.e.m */
/* JADX INFO: loaded from: classes2.dex */
public class C5274m implements InterfaceC4915s {

    /* JADX INFO: renamed from: a */
    private static final String f18783a = "m";

    /* JADX INFO: renamed from: b */
    private final C5275n f18784b;

    /* JADX INFO: renamed from: c */
    private final C4642bn f18785c;

    /* JADX INFO: renamed from: d */
    private final C5275n.b f18786d;

    /* JADX INFO: renamed from: e */
    private final C5273l f18787e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5126a f18788f;

    /* JADX INFO: renamed from: g */
    private boolean[] f18789g;

    /* JADX INFO: renamed from: h */
    private InterfaceRunnableC5127b f18790h;

    public C5274m(C5275n c5275n, C4642bn c4642bn, C5275n.b bVar, C5273l c5273l) {
        this.f18784b = c5275n;
        this.f18785c = c4642bn;
        this.f18786d = bVar;
        this.f18787e = c5273l;
    }

    public C5274m(C5275n c5275n, C4642bn c4642bn, C5275n.b bVar, C5273l c5273l, InterfaceC5126a interfaceC5126a, InterfaceRunnableC5127b interfaceRunnableC5127b, boolean[] zArr) {
        this.f18784b = c5275n;
        this.f18785c = c4642bn;
        this.f18786d = bVar;
        this.f18788f = interfaceC5126a;
        this.f18789g = zArr;
        this.f18790h = interfaceRunnableC5127b;
        this.f18787e = c5273l;
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadStart(int i) {
        C5275n.b bVar = this.f18786d;
        if (bVar != null) {
            bVar.mo8461a();
        }
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadFinish(int i, Object obj) {
        m15743a();
        C5275n.b bVar = this.f18786d;
        if (bVar != null) {
            bVar.mo8464b();
        }
        C5275n c5275n = this.f18784b;
        if (c5275n != null) {
            c5275n.m15752a(i, obj, this.f18785c, this.f18786d, this.f18789g, this.f18787e);
        }
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadError(int i, String str, AdError adError) {
        C5275n.b bVar;
        m15743a();
        if (this.f18785c != null) {
            if (ErrorCode.statuError.equals(adError.getCode()) && (ErrorCode.placementIdError.equals(adError.getPlatformCode()) || ErrorCode.appIdError.equals(adError.getPlatformCode()) || "10001".equals(adError.getPlatformCode()))) {
                C5173ad.m14308a(C4569s.m8182b().m8317g(), C4570t.b.f11865k, this.f18785c.m9422b() + this.f18785c.m9425d() + this.f18785c.m9424c(), System.currentTimeMillis());
                if (C4569s.m8182b().m8231H()) {
                    Log.e("anythink", "Please check these params in your code (AppId: " + this.f18785c.m9422b() + ", AppKey: " + this.f18785c.m9424c() + ", PlacementId: " + this.f18785c.m9425d() + ")");
                }
            }
            if ("699".equals(adError.getPlatformCode())) {
                this.f18784b.m15755a(this.f18785c.m9422b(), this.f18785c.m9425d(), this.f18787e);
                C5275n.b bVar2 = this.f18786d;
                if (bVar2 != null) {
                    bVar2.mo8462a(adError);
                    return;
                }
                return;
            }
        }
        C5273l c5273l = this.f18787e;
        if (c5273l == null && (bVar = this.f18786d) != null) {
            bVar.mo8462a(adError);
            return;
        }
        C5275n.b bVar3 = this.f18786d;
        if (bVar3 != null) {
            bVar3.mo8463a(c5273l);
        }
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadCanceled(int i) {
        m15743a();
        C5275n.b bVar = this.f18786d;
        if (bVar == null) {
            return;
        }
        C5273l c5273l = this.f18787e;
        if (c5273l == null) {
            bVar.mo8462a(ErrorCode.getErrorCode("9999", "", "by canceled"));
        } else {
            bVar.mo8463a(c5273l);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15743a() {
        InterfaceRunnableC5127b interfaceRunnableC5127b;
        InterfaceC5126a interfaceC5126a = this.f18788f;
        if (interfaceC5126a == null || (interfaceRunnableC5127b = this.f18790h) == null) {
            return;
        }
        interfaceC5126a.mo13887a(interfaceRunnableC5127b);
    }
}
