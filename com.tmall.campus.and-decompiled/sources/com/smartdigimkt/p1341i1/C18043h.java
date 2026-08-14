package com.smartdigimkt.p1341i1;

import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Opcodes;
import com.mxchip.nordicscanner.ScanResult;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1407t.AbstractC18922b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.i1.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18043h extends AbstractC18922b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18047l f66672b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18043h(AbstractC18047l abstractC18047l, AbstractC18079h abstractC18079h) {
        super(abstractC18079h);
        this.f66672b = abstractC18047l;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
    public final void onStatusChanged(int i, String str) {
        WeakReference weakReference = this.f66672b.f66684r;
        if (weakReference == null || weakReference.get() == null) {
            this.f66672b.mo77056n();
        }
        WeakReference weakReference2 = this.f66672b.f66684r;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setText(str);
        }
        if (i == 2) {
            this.f66672b.m77043a(128);
        } else if (i == 4) {
            this.f66672b.m77043a(Opcodes.IAND);
        } else {
            if (i != 5) {
                return;
            }
            this.f66672b.m77043a(ScanResult.TX_POWER_NOT_PRESENT);
        }
    }
}
