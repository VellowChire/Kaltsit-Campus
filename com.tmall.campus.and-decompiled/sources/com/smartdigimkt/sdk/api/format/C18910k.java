package com.smartdigimkt.sdk.api.format;

import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1323f1.C17858l;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.sdk.api.format.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18910k implements InterfaceC18164a {
    final /* synthetic */ SDMSplashAd this$0;
    final /* synthetic */ WeakReference val$finalCacheSplash;

    public C18910k(SDMSplashAd sDMSplashAd, WeakReference weakReference) {
        this.this$0 = sDMSplashAd;
        this.val$finalCacheSplash = weakReference;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClick(C18183t c18183t) {
        this.this$0.printAdStatusLog("click", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClick();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAdClosed() {
        int i;
        C17858l c17858l;
        Map map;
        this.this$0.printAdStatusLog("close", "success", "");
        WeakReference weakReference = this.val$finalCacheSplash;
        if (weakReference == null || (c17858l = (C17858l) weakReference.get()) == null || (map = c17858l.f66033h) == null) {
            i = 0;
        } else {
            try {
                int iIntValue = ((Integer) AbstractC19247k.m78325a(map, C4522b.b.f10979a, (Object) 1)).intValue();
                i = 3;
                if (iIntValue != 2) {
                    if (iIntValue == 3 || iIntValue == 5) {
                        i = 99;
                    } else if (iIntValue == 6) {
                        i = 4;
                    } else if (iIntValue != 10) {
                        i = 2;
                    }
                }
            } catch (Throwable unused) {
                i = 0;
            }
        }
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClose(new SDMSplashAdExtraInfo(i));
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdShow(C18183t c18183t) {
        this.this$0.printAdStatusLog("impression", "success", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onDeeplinkCallback(boolean z) {
        this.this$0.printAdStatusLog("deeplink", z ? "success" : "fail", "");
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onShowFailed(C17633f c17633f) {
        String str = c17633f != null ? c17633f.f65399b : "";
        this.this$0.printAdStatusLog("show_failed", "fail", c17633f != null ? c17633f.m76608a() : "", new C17995a(c17633f != null ? c17633f.f65398a : "", str));
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShowFail(AbstractC17996b.m77003a("20002", str));
        }
    }
}
