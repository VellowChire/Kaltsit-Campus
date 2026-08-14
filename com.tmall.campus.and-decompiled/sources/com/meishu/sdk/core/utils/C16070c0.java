package com.meishu.sdk.core.utils;

import android.graphics.Bitmap;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.cache.InterfaceC15956d;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.C16276v;
import java.io.IOException;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.c0 */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16070c0 implements InterfaceC15956d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16132x f60136a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60137b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f60138c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f60139d;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.c0$a */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f60140a;

        public a(int i) {
            this.f60140a = i;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC16132x interfaceC16132x = C16070c0.this.f60136a;
            StringBuilder sbM71655a = C15897a.m71655a("download error1:");
            sbM71655a.append(this.f60140a);
            interfaceC16132x.onFailure(new IOException(sbM71655a.toString()));
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.c0$b */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class b extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ byte[] f60142a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bitmap f60143b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Bitmap f60144c;

        public b(byte[] bArr, Bitmap bitmap, Bitmap bitmap2) {
            this.f60142a = bArr;
            this.f60143b = bitmap;
            this.f60144c = bitmap2;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                HttpResponse<byte[]> httpResponse = new HttpResponse<>();
                httpResponse.setSuccessful(true);
                httpResponse.setResponseBody(this.f60142a);
                C16070c0.this.f60136a.mo71922a(httpResponse, this.f60143b, this.f60144c);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C16070c0(InterfaceC16132x interfaceC16132x, int i, int i2, int i3) {
        this.f60136a = interfaceC16132x;
        this.f60137b = i;
        this.f60138c = i2;
        this.f60139d = i3;
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71681a() {
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71682a(int i) {
        SdkHandler.runOnMainThread(new a(i));
    }

    @Override // com.meishu.sdk.core.cache.InterfaceC15956d
    /* JADX INFO: renamed from: a */
    public void mo71683a(Bitmap bitmap, byte[] bArr, boolean z) {
        Bitmap bitmap2 = null;
        if (bArr != null) {
            try {
                if (!C16079f0.m71884a(bArr)) {
                    Bitmap[] bitmapArrM72154a = C16276v.m72154a(this.f60137b, bitmap, this.f60138c, this.f60139d);
                    if (bitmapArrM72154a.length == 2) {
                        bitmap = bitmapArrM72154a[0];
                        bitmap2 = bitmapArrM72154a[1];
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        SdkHandler.runOnMainThread(new b(bArr, bitmap, bitmap2));
    }
}
