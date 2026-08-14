package com.byazt.p422hu;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p369fl.C7795t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.hu.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 63})
public class C8161a extends AbstractC11027a {

    /* JADX INFO: renamed from: z */
    public boolean f35581z;

    public C8161a(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo36952vf(Object... objArr) {
        String str;
        int iIntValue;
        int iIntValue2;
        int iM34322vf;
        Object obj;
        Map<String, Object> map = this.f50513i;
        int iM34322vf2 = 0;
        if (map == null || map.isEmpty()) {
            return false;
        }
        if (objArr.length > 0) {
            Object obj2 = objArr[0];
            str = obj2 instanceof String ? (String) obj2 : "";
        }
        if (objArr.length > 1) {
            Object obj3 = objArr[1];
            iIntValue = obj3 instanceof Integer ? ((Integer) obj3).intValue() : 0;
        }
        if (objArr.length > 2) {
            Object obj4 = objArr[2];
            iIntValue2 = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
        }
        if (!TextUtils.equals((!this.f50513i.containsKey("id") || (obj = this.f50513i.get("id")) == null) ? "" : String.valueOf(obj), str)) {
            return false;
        }
        if (this.f50513i.containsKey("state")) {
            Object obj5 = this.f50513i.get("state");
            iM34322vf = C7795t.m34322vf(obj5 != null ? String.valueOf(obj5) : "", 0);
        } else {
            iM34322vf = 0;
        }
        if (iM34322vf != iIntValue) {
            return false;
        }
        if (this.f50513i.containsKey("repeat")) {
            Object obj6 = this.f50513i.get("repeat");
            iM34322vf2 = C7795t.m34322vf(obj6 != null ? String.valueOf(obj6) : "", 0);
        }
        if (iM34322vf != 1) {
            if (iM34322vf == 2) {
                float fM34321vf = 0.0f;
                if (this.f50513i.containsKey("percent")) {
                    Object obj7 = this.f50513i.get("percent");
                    fM34321vf = C7795t.m34321vf(obj7 != null ? String.valueOf(obj7) : "", 0.0f);
                }
                if (iIntValue2 >= fM34321vf && (iM34322vf2 == 1 || !this.f35581z)) {
                    this.f35581z = true;
                    InterfaceC11097z interfaceC11097z = this.f50516vf;
                    if (interfaceC11097z != null) {
                        interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                    }
                }
            }
        } else if (iM34322vf2 == 1 || !this.f35581z) {
            this.f35581z = true;
            InterfaceC11097z interfaceC11097z2 = this.f50516vf;
            if (interfaceC11097z2 != null) {
                interfaceC11097z2.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
            }
        }
        return true;
    }
}
