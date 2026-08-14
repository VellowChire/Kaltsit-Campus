package com.smartdigimkt.p1400s;

import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1371n1.C18318q;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.format.SDMSplashAdExtraInfo;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.s.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18811b0 implements InterfaceC18164a {
    final /* synthetic */ SDMMyOfferSplashAd this$0;
    final /* synthetic */ WeakReference val$finalCacheSplash;

    public C18811b0(SDMMyOfferSplashAd sDMMyOfferSplashAd, WeakReference weakReference) {
        this.this$0 = sDMMyOfferSplashAd;
        this.val$finalCacheSplash = weakReference;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onAdClick(C18183t c18183t) {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdClick();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAdClosed() {
        int i;
        C18318q c18318q;
        Map map;
        WeakReference weakReference = this.val$finalCacheSplash;
        if (weakReference == null || (c18318q = (C18318q) weakReference.get()) == null || (map = c18318q.f67889f) == null) {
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
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShow();
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onDeeplinkCallback(boolean z) {
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18164a
    public void onShowFailed(C17633f c17633f) {
        String str = c17633f != null ? c17633f.f65399b : "";
        if (this.this$0.mDevListener != null) {
            this.this$0.mDevListener.onAdShowFail(AbstractC17996b.m77003a("20002", str));
        }
    }
}
