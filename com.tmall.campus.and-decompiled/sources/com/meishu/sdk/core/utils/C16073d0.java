package com.meishu.sdk.core.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.IOException;
import java.lang.ref.SoftReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.d0 */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16073d0 implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SoftReference f60167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f60168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f60169c;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.d0$a */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ImageView f60170a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bitmap f60171b;

        public a(C16073d0 c16073d0, ImageView imageView, Bitmap bitmap) {
            this.f60170a = imageView;
            this.f60171b = bitmap;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            this.f60170a.setImageBitmap(this.f60171b);
        }
    }

    public C16073d0(SoftReference softReference, String str, boolean z) {
        this.f60167a = softReference;
        this.f60168b = str;
        this.f60169c = z;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        byte[] responseBody;
        Bitmap bitmapDecodeByteArray;
        ImageView imageView;
        try {
            if (!httpResponse.isSuccessful() || (responseBody = httpResponse.getResponseBody()) == null || responseBody.length <= 0 || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length)) == null || (imageView = (ImageView) this.f60167a.get()) == null || imageView.getTag() == null || !imageView.getTag().equals(this.f60168b)) {
                return;
            }
            if (this.f60169c) {
                AdSdk.getContext();
                bitmapDecodeByteArray = C16079f0.m71880a(bitmapDecodeByteArray, 25);
            }
            C16063a0.f60104c.post(new a(this, imageView, bitmapDecodeByteArray));
        } catch (Throwable unused) {
        }
    }
}
