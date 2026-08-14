package p007cj.mobile.p013jt.core.splash.api;

import android.graphics.Bitmap;
import p007cj.mobile.p013jt.common.utils.InterfaceC2315g0;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;

/* JADX INFO: renamed from: cj.mobile.jt.core.splash.api.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2539e implements InterfaceC2315g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2541g f3902a;

    public C2539e(C2541g c2541g) {
        this.f3902a = c2541g;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1464a() {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1465a(Bitmap bitmap) {
        if (bitmap != null) {
            if (bitmap.getByteCount() < ((int) (Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()))) / 2) {
                this.f3902a.f3904i.setImageBitmap(bitmap);
                return;
            }
        }
        InterfaceC2426b interfaceC2426b = this.f3902a.f3905j.f3579c;
        if (interfaceC2426b != null) {
            interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1466a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length < ((int) (Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()))) / 2) {
                RunnableC2567k runnableC2567k = (RunnableC2567k) this.f3902a.f3904i;
                runnableC2567k.setOnAnimationStop(new C2538d(runnableC2567k));
                runnableC2567k.setBytes(bArr);
                runnableC2567k.f3995d = true;
                runnableC2567k.m1765d();
                return;
            }
        }
        InterfaceC2426b interfaceC2426b = this.f3902a.f3905j.f3579c;
        if (interfaceC2426b != null) {
            interfaceC2426b.onShowError(new AdError.Builder().fromAdErrorCode(AdErrorCode.RENDER_FAIL).build());
        }
    }
}
