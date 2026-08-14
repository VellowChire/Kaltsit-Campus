package com.alipay.android.phone.mrpc.core.p038a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.sdk.p048m.p057e.C3679e;
import com.alipay.sdk.p048m.p087u.C3784l;
import java.lang.reflect.Type;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3535d extends AbstractC3532a {
    public C3535d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p038a.InterfaceC3534c
    /* JADX INFO: renamed from: a */
    public final Object mo2143a() {
        try {
            String str = new String(this.f4696b);
            Thread.currentThread().getId();
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(C3784l.f5616a);
            if (i == 1000) {
                return this.f4695a == String.class ? jSONObject.optString("result") : C3679e.m2508a(jSONObject.optString("result"), this.f4695a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("response  =");
            sb.append(new String(this.f4696b));
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(e);
            throw new RpcException((Integer) 10, sb.toString() == null ? "" : e.getMessage());
        }
    }
}
