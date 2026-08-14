package com.meishu.sdk.meishu_ad;

import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.c0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16191c0 implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16276v f60499b;

    public C16191c0(C16276v c16276v, InterfaceC16262a interfaceC16262a) {
        this.f60499b = c16276v;
        this.f60498a = interfaceC16262a;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        this.f60499b.f60889w = 2;
        if (this.f60499b.f60887u == 2 && this.f60499b.f60888v == 2) {
            this.f60499b.m72164a(this.f60498a, "def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
        }
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        if (httpResponse == null || !httpResponse.isSuccessful()) {
            this.f60499b.f60889w = 2;
            if (this.f60499b.f60887u == 2 && this.f60499b.f60888v == 2) {
                this.f60499b.m72164a(this.f60498a, "def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
                return;
            }
            return;
        }
        byte[] responseBody = httpResponse.getResponseBody();
        if (responseBody != null) {
            this.f60499b.f60889w = 1;
            this.f60499b.f60890x = responseBody;
        }
    }
}
