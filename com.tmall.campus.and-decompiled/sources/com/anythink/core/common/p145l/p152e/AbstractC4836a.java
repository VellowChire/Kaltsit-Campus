package com.anythink.core.common.p145l.p152e;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b;

/* JADX INFO: renamed from: com.anythink.core.common.l.e.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4836a implements InterfaceC4838b {
    private C4655c adCacheInfo;
    private int clickType;
    private int clickedArea;

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdDislikeButtonClick() {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdImpressed() {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdVideoEnd() {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdVideoProgress(int i) {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdVideoStart() {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onClose() {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onDeeplinkCallback(boolean z) {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onVideoError(String str, String str2) {
    }

    public AbstractC4836a() {
    }

    public AbstractC4836a(C4655c c4655c) {
        this.adCacheInfo = c4655c;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
    public void onAdClicked(View view) {
        ATBaseAdAdapter aTBaseAdAdapterM9859e;
        C4655c c4655c = this.adCacheInfo;
        if (c4655c == null || (aTBaseAdAdapterM9859e = c4655c.m9859e()) == null || aTBaseAdAdapterM9859e.getTrackingInfo() == null) {
            return;
        }
        C4672n trackingInfo = aTBaseAdAdapterM9859e.getTrackingInfo();
        trackingInfo.m10156P(getClickedArea());
        trackingInfo.m10158Q(getClickType());
    }

    public int getClickedArea() {
        return this.clickedArea;
    }

    public void setClickedArea(int i) {
        this.clickedArea = i;
    }

    public int getClickType() {
        return this.clickType;
    }

    public void setClickType(int i) {
        this.clickType = i;
    }
}
