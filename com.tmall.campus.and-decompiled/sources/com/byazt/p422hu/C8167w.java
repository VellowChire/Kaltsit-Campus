package com.byazt.p422hu;

import android.content.Context;
import com.byazt.p369fl.C7795t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.hu.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 80})
public class C8167w extends AbstractC11027a {

    /* JADX INFO: renamed from: z */
    public boolean f35620z;

    public C8167w(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo36952vf(Object... objArr) {
        int iIntValue;
        int iIntValue2;
        Map<String, Object> map = this.f50513i;
        if (map == null || map.isEmpty()) {
            return false;
        }
        if (objArr.length > 0) {
            Object obj = objArr[0];
            iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : -1;
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            iIntValue2 = obj2 instanceof Integer ? ((Integer) obj2).intValue() : -1;
        }
        if (iIntValue <= 0) {
            this.f35620z = false;
        }
        if (this.f50513i.containsKey("percent")) {
            Object obj3 = this.f50513i.get("percent");
            float fM34321vf = C7795t.m34321vf(obj3 != null ? String.valueOf(obj3) : "", -1.0f);
            if (fM34321vf >= 0.0f) {
                if (iIntValue >= (fM34321vf / 100.0f) * iIntValue2 && !this.f35620z) {
                    this.f35620z = true;
                    InterfaceC11097z interfaceC11097z = this.f50516vf;
                    if (interfaceC11097z != null) {
                        interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                    }
                }
            }
        } else {
            Object obj4 = this.f50513i.get("interval");
            if (iIntValue >= C7795t.m34322vf(obj4 != null ? String.valueOf(obj4) : "", -1) && !this.f35620z) {
                this.f35620z = true;
                InterfaceC11097z interfaceC11097z2 = this.f50516vf;
                if (interfaceC11097z2 != null) {
                    interfaceC11097z2.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                }
            }
        }
        return true;
    }
}
