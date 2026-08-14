package com.meishu.sdk.core.cache;

import android.graphics.Bitmap;
import android.os.Looper;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.SdkHandler;
import java.io.IOException;

/* JADX INFO: renamed from: com.meishu.sdk.core.cache.a */
/* JADX INFO: compiled from: ImageDownloadApiAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15953a {
    /* JADX INFO: renamed from: a */
    public static void m71680a(String str, InterfaceC16134y interfaceC16134y, boolean z) {
        C15955c.m71685a(str, new a(z, interfaceC16134y));
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.cache.a$a */
    /* JADX INFO: compiled from: ImageDownloadApiAdapter.java */
    public class a implements InterfaceC15956d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f59815a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16134y f59816b;

        /* JADX INFO: renamed from: com.meishu.sdk.core.cache.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageDownloadApiAdapter.java */
        public class C26176a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ byte[] f59817a;

            public C26176a(byte[] bArr) {
                this.f59817a = bArr;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                a.this.m71684a(this.f59817a);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.cache.a$a$b */
        /* JADX INFO: compiled from: ImageDownloadApiAdapter.java */
        public class b extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f59819a;

            public b(int i) {
                this.f59819a = i;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                InterfaceC16134y interfaceC16134y = a.this.f59816b;
                if (interfaceC16134y != null) {
                    StringBuilder sbM71655a = C15897a.m71655a("download image error2:");
                    sbM71655a.append(this.f59819a);
                    interfaceC16134y.onFailure(new IOException(sbM71655a.toString()));
                }
            }
        }

        public a(boolean z, InterfaceC16134y interfaceC16134y) {
            this.f59815a = z;
            this.f59816b = interfaceC16134y;
        }

        @Override // com.meishu.sdk.core.cache.InterfaceC15956d
        /* JADX INFO: renamed from: a */
        public void mo71681a() {
        }

        @Override // com.meishu.sdk.core.cache.InterfaceC15956d
        /* JADX INFO: renamed from: a */
        public void mo71683a(Bitmap bitmap, byte[] bArr, boolean z) {
            if (Looper.getMainLooper() == Looper.myLooper() || !this.f59815a) {
                m71684a(bArr);
            } else {
                SdkHandler.runOnMainThread(new C26176a(bArr));
            }
        }

        @Override // com.meishu.sdk.core.cache.InterfaceC15956d
        /* JADX INFO: renamed from: a */
        public void mo71682a(int i) {
            try {
                if (Looper.getMainLooper() != Looper.myLooper() && this.f59815a) {
                    SdkHandler.runOnMainThread(new b(i));
                } else {
                    InterfaceC16134y interfaceC16134y = this.f59816b;
                    if (interfaceC16134y != null) {
                        interfaceC16134y.onFailure(new IOException("download image error2:" + i));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m71684a(byte[] bArr) {
            try {
                if (this.f59816b != null) {
                    HttpResponse<byte[]> httpResponse = new HttpResponse<>();
                    httpResponse.setSuccessful(true);
                    httpResponse.setResponseBody(bArr);
                    this.f59816b.onResponse(httpResponse);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
