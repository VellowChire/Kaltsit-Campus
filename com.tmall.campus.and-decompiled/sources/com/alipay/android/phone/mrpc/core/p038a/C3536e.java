package com.alipay.android.phone.mrpc.core.p038a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.sdk.p048m.p057e.C3680f;
import java.util.ArrayList;
import java.util.Objects;
import mtopsdk.common.util.SymbolExpUtil;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3536e extends AbstractC3533b {

    /* JADX INFO: renamed from: c */
    public int f4699c;

    /* JADX INFO: renamed from: d */
    public Object f4700d;

    public C3536e(int i, String str, Object obj) {
        super(str, obj);
        this.f4699c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p038a.InterfaceC3537f
    /* JADX INFO: renamed from: a */
    public final void mo2144a(Object obj) {
        this.f4700d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p038a.InterfaceC3537f
    /* JADX INFO: renamed from: a */
    public final byte[] mo2145a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f4700d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C3680f.m2509a(this.f4700d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f4697a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f4699c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            Objects.toString(this.f4698b);
            Object obj = this.f4698b;
            arrayList.add(new BasicNameValuePair("requestData", obj == null ? "[]" : C3680f.m2509a(obj)));
            return URLEncodedUtils.format(arrayList, SymbolExpUtil.CHARSET_UTF8).getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f4698b);
            sb2.append(SymbolExpUtil.SYMBOL_COLON);
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
