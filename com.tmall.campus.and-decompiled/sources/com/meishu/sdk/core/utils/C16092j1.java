package com.meishu.sdk.core.utils;

import android.graphics.Bitmap;
import com.meishu.sdk.core.domain.HttpResponse;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.j1 */
/* JADX INFO: compiled from: SplashLoadImageUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16092j1 implements InterfaceC16132x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16095k1 f60214a;

    public C16092j1(C16095k1 c16095k1) {
        this.f60214a = c16095k1;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16132x
    /* JADX INFO: renamed from: a */
    public void mo71922a(HttpResponse<byte[]> httpResponse, Bitmap bitmap, Bitmap bitmap2) throws IOException {
        C16095k1 c16095k1 = this.f60214a;
        c16095k1.getClass();
        try {
            synchronized (c16095k1.f60218b) {
                try {
                    InterfaceC16132x interfaceC16132x = c16095k1.f60217a;
                    if (interfaceC16132x != null) {
                        interfaceC16132x.mo71922a(httpResponse, bitmap, bitmap2);
                        c16095k1.f60217a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16132x
    public void onFailure(@NotNull IOException iOException) {
        C16095k1.m71924a(this.f60214a, iOException);
    }
}
