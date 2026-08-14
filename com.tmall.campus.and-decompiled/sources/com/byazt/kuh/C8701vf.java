package com.byazt.kuh;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kuh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1006, 16})
public class C8701vf extends AbstractViewOnTouchListenerC8137t<CycleSkipView> {
    public C8701vf(@NonNull Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public CycleSkipView mo29260vf() {
        return new CycleSkipView(this.f35222a);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
    }

    /* JADX INFO: renamed from: a */
    public void m40337a(int i, int i2) {
        T t = this.f35261i;
        if (t != 0) {
            ((CycleSkipView) t).m40335vf(i, i2);
        }
    }
}
