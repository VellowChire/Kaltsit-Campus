package com.byazt.p422hu;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.hu.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 775, 15})
public class C8165t extends AbstractC11027a {

    /* JADX INFO: renamed from: z */
    public String f35612z;

    public C8165t(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo36952vf(Object... objArr) {
        String str;
        String str2;
        if (objArr.length > 0) {
            Object obj = objArr[0];
            str = obj instanceof String ? (String) obj : "";
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            str2 = obj2 instanceof String ? (String) obj2 : "";
        }
        Map<String, Object> map = this.f50513i;
        if (map != null && map.size() > 0) {
            Object obj3 = this.f50513i.get("id");
            String strValueOf = obj3 != null ? String.valueOf(obj3) : "";
            Object obj4 = this.f50513i.get("state");
            this.f35612z = obj4 != null ? String.valueOf(obj4) : "";
            if (TextUtils.isEmpty(strValueOf)) {
                return false;
            }
            AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f50509a;
            if (abstractViewOnTouchListenerC8137t.m36658a(abstractViewOnTouchListenerC8137t) != null && TextUtils.equals(str, strValueOf) && TextUtils.equals(str2, this.f35612z)) {
                InterfaceC11097z interfaceC11097z = this.f50516vf;
                if (interfaceC11097z != null) {
                    interfaceC11097z.mo54112vf(this.f50509a, this.f50517w, this.f50515t.m54126a(), this.f50515t);
                }
                return true;
            }
        }
        return false;
    }
}
