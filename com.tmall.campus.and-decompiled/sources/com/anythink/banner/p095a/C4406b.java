package com.anythink.banner.p095a;

import android.content.Context;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.banner.unitgroup.api.CustomBannerEventListener;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5189c;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.banner.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4406b implements CustomBannerEventListener {

    /* JADX INFO: renamed from: a */
    WeakReference<InterfaceC4408d> f10157a;

    /* JADX INFO: renamed from: b */
    CustomBannerAdapter f10158b;

    /* JADX INFO: renamed from: c */
    boolean f10159c;

    public C4406b(InterfaceC4408d interfaceC4408d, CustomBannerAdapter customBannerAdapter, boolean z) {
        this.f10159c = false;
        this.f10157a = new WeakReference<>(interfaceC4408d);
        this.f10158b = customBannerAdapter;
        this.f10159c = z;
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerEventListener
    public final void onBannerAdClose() {
        if (this.f10158b != null) {
            C5189c.m14421a().m14430c(this.f10158b);
            InterfaceC4408d interfaceC4408d = this.f10157a.get();
            if (interfaceC4408d != null) {
                interfaceC4408d.onBannerClose(this.f10158b);
            }
            C4672n trackingInfo = this.f10158b.getTrackingInfo();
            C5170aa.m14274a(trackingInfo, C4559i.s.f11488e, C4559i.s.f11496m, "");
            if (trackingInfo != null) {
                C5160f.m14095a(trackingInfo, false);
            }
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerEventListener
    public final void onBannerAdShow() {
        if (this.f10158b != null) {
            C5189c.m14421a().m14424a(this.f10158b);
            InterfaceC4408d interfaceC4408d = this.f10157a.get();
            if (interfaceC4408d != null) {
                interfaceC4408d.onBannerShow(this.f10158b, this.f10159c);
            }
            C4672n trackingInfo = this.f10158b.getTrackingInfo();
            trackingInfo.m10193a(this.f10158b.getInternalNetworkInfoMap());
            C5170aa.m14274a(trackingInfo, C4559i.s.f11486c, C4559i.s.f11496m, "");
            C5177ah.m14344b(trackingInfo, this.f10158b);
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14056a(4, trackingInfo, this.f10158b.getUnitGroupInfo());
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerEventListener
    public final void onBannerAdClicked() {
        CustomBannerAdapter customBannerAdapter = this.f10158b;
        if (customBannerAdapter != null) {
            C4672n trackingInfo = customBannerAdapter.getTrackingInfo();
            C5177ah.m14346c(trackingInfo, this.f10158b);
            C5159e.m14054a(C4569s.m8182b().m8317g());
            C5159e.m14055a(6, trackingInfo);
            if (trackingInfo == null || !trackingInfo.m10195aA()) {
                C5189c.m14421a().m14428b(this.f10158b);
                C5170aa.m14274a(trackingInfo, C4559i.s.f11487d, C4559i.s.f11496m, "");
                InterfaceC4408d interfaceC4408d = this.f10157a.get();
                if (interfaceC4408d != null) {
                    interfaceC4408d.onBannerClicked(this.f10158b);
                }
            }
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerEventListener
    public final void onDeeplinkCallback(boolean z) {
        InterfaceC4408d interfaceC4408d = this.f10157a.get();
        if (interfaceC4408d != null) {
            interfaceC4408d.onDeeplinkCallback(this.f10158b, z);
        }
        CustomBannerAdapter customBannerAdapter = this.f10158b;
        if (customBannerAdapter != null) {
            C5170aa.m14274a(customBannerAdapter.getTrackingInfo(), C4559i.s.f11493j, z ? C4559i.s.f11496m : C4559i.s.f11497n, "");
        }
    }

    @Override // com.anythink.banner.unitgroup.api.CustomBannerEventListener
    public final void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        InterfaceC4408d interfaceC4408d = this.f10157a.get();
        if (interfaceC4408d != null) {
            interfaceC4408d.onDownloadConfirm(context, this.f10158b, aTNetworkConfirmInfo);
        }
        CustomBannerAdapter customBannerAdapter = this.f10158b;
        if (customBannerAdapter != null) {
            C5170aa.m14274a(customBannerAdapter.getTrackingInfo(), C4559i.s.f11494k, C4559i.s.f11496m, "");
        }
    }
}
