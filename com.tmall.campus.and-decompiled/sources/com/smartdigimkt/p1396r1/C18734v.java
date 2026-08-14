package com.smartdigimkt.p1396r1;

import android.view.View;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.mxchip.nordicscanner.ScanResult;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1407t.AbstractC18922b;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.r1.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18734v extends AbstractC18922b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseATView f68729b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18734v(BaseATView baseATView, AbstractC18074c abstractC18074c) {
        super(abstractC18074c);
        this.f68729b = baseATView;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
    public final void onStatusChanged(int i, String str) {
        View view = this.f68729b.f69049m;
        if (view != null && (view instanceof CTAButtonLayout)) {
            ((CTAButtonLayout) view).setMajorCTAText(str);
        }
        if (this.f68729b.f69051o != null) {
            HashMap map = new HashMap();
            map.put("cta_text", str);
            this.f68729b.f69051o.m76932a(map);
        }
        this.f68729b.mo77722a(SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH);
        if (i == 2) {
            this.f68729b.mo77722a(128);
        } else if (i == 4) {
            this.f68729b.mo77722a(Opcodes.IAND);
        } else {
            if (i != 5) {
                return;
            }
            this.f68729b.mo77722a(ScanResult.TX_POWER_NOT_PRESENT);
        }
    }
}
