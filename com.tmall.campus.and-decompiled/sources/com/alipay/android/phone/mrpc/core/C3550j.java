package com.alipay.android.phone.mrpc.core;

import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3550j extends AbstractC3531a {

    /* JADX INFO: renamed from: g */
    public InterfaceC3547g f4721g;

    public C3550j(InterfaceC3547g interfaceC3547g, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f4721g = interfaceC3547g;
    }

    @Override // com.alipay.android.phone.mrpc.core.InterfaceC3562v
    /* JADX INFO: renamed from: a */
    public final Object mo2170a() {
        C3555o c3555o = new C3555o(this.f4721g.mo2164a());
        c3555o.m2187a(this.f4690b);
        c3555o.m2183a(this.f4693e);
        c3555o.m2186a(this.f4694f);
        c3555o.m2184a("id", String.valueOf(this.f4692d));
        c3555o.m2184a("operationType", this.f4691c);
        c3555o.m2184a("gzip", String.valueOf(this.f4721g.mo2167d()));
        c3555o.m2185a(new BasicHeader(AlipayConstant.SSO_ALIPAY_UUID_KEY, UUID.randomUUID().toString()));
        List<Header> listM2148b = this.f4721g.mo2166c().m2148b();
        if (listM2148b != null && !listM2148b.isEmpty()) {
            Iterator<Header> it = listM2148b.iterator();
            while (it.hasNext()) {
                c3555o.m2185a(it.next());
            }
        }
        Thread.currentThread().getId();
        c3555o.toString();
        try {
            C3561u c3561u = this.f4721g.mo2165b().mo2150a(c3555o).get();
            if (c3561u != null) {
                return c3561u.m2218b();
            }
            throw new RpcException((Integer) 9, "response is null");
        } catch (InterruptedException e) {
            throw new RpcException(13, "", e);
        } catch (CancellationException e2) {
            throw new RpcException(13, "", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause == null || !(cause instanceof HttpException)) {
                throw new RpcException(9, "", e3);
            }
            HttpException httpException = (HttpException) cause;
            int code = httpException.getCode();
            switch (code) {
                case 1:
                    code = 2;
                    break;
                case 2:
                    code = 3;
                    break;
                case 3:
                    code = 4;
                    break;
                case 4:
                    code = 5;
                    break;
                case 5:
                    code = 6;
                    break;
                case 6:
                    code = 7;
                    break;
                case 7:
                    code = 8;
                    break;
                case 8:
                    code = 15;
                    break;
                case 9:
                    code = 16;
                    break;
            }
            throw new RpcException(Integer.valueOf(code), httpException.getMsg());
        }
    }
}
