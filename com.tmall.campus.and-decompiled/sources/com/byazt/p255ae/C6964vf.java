package com.byazt.p255ae;

import android.util.SparseArray;
import com.amap.api.services.core.AMapException;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8156t;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9817ot;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ae.vf */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_CLIENT_URL_EXCEPTION, 16})
public class C6964vf implements InterfaceC9817ot, Function {

    /* JADX INFO: renamed from: vf */
    public InterfaceC9827vf f28138vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return getMediationAppLogUrl();
        }
        if (iIntValue == 2) {
            return Boolean.valueOf(isAppLogV2());
        }
        if (iIntValue != 3) {
            return null;
        }
        return Integer.valueOf(getEventBatchSize());
    }

    public C6964vf(InterfaceC9827vf interfaceC9827vf) {
        this.f28138vf = interfaceC9827vf;
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public String getMediationAppLogUrl() {
        return C8156t.m36860a();
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public boolean isAppLogV2() {
        return C8155a.m36855a().m41473dt();
    }

    @Override // com.byazt.p634rp.InterfaceC9817ot
    public int getEventBatchSize() {
        return C8155a.m36855a().m41477fj();
    }
}
