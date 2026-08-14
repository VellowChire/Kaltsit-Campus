package com.meishu.sdk.meishu_ad.interstitial;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.meishu.sdk.activity.SdkInterstitialActivity;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.platform.p1179ms.interstitial.C16478a;
import java.io.IOException;
import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.interstitial.e */
/* JADX INFO: compiled from: NativeInterstitialAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16209e implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f60560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16207c f60561b;

    public C16209e(C16207c c16207c, Activity activity) {
        this.f60561b = c16207c;
        this.f60560a = activity;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        InterfaceC16205a interfaceC16205a = this.f60561b.f60546b;
        if (interfaceC16205a != null) {
            ((C16478a) interfaceC16205a).onAdRenderFail("load image error", -1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        try {
            if (!httpResponse.isSuccessful()) {
                InterfaceC16205a interfaceC16205a = this.f60561b.f60546b;
                if (interfaceC16205a != null) {
                    ((C16478a) interfaceC16205a).onAdRenderFail("load image error", httpResponse.getErrorCode());
                    return;
                }
                return;
            }
            try {
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    InterfaceC16205a interfaceC16205a2 = this.f60561b.f60546b;
                    if (interfaceC16205a2 != null) {
                        ((C16478a) interfaceC16205a2).onAdRenderFail("load image error", httpResponse.getErrorCode());
                        return;
                    }
                    return;
                }
                this.f60561b.getClass();
                byte[] bArr = new byte[4];
                System.arraycopy(responseBody, 0, bArr, 0, 4);
                if (new BigInteger(1, bArr).toString(16).startsWith("47494638")) {
                    GifImageView gifImageView = new GifImageView(this.f60560a);
                    gifImageView.setBytes(responseBody);
                    this.f60561b.f60549e = gifImageView.getGifHeight();
                    this.f60561b.f60550f = gifImageView.getGifWidth();
                    gifImageView.clear();
                } else {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                    this.f60561b.f60550f = bitmapDecodeByteArray.getWidth();
                    this.f60561b.f60549e = bitmapDecodeByteArray.getHeight();
                }
                C16207c c16207c = this.f60561b;
                if (c16207c.f60549e > c16207c.f60550f) {
                    c16207c.f60548d = 2;
                }
                LogUtil.m71801d("NativeInterstitialAd", "create_type=" + this.f60561b.mo72070a().getAdPatternType());
                LogUtil.m71801d("NativeInterstitialAd", "actType=" + this.f60561b.mo72070a().getAct_type());
                SdkInterstitialActivity.setSdkAd(this.f60561b);
                SdkInterstitialActivity.setAdWrapper(this.f60561b.f60545a);
                SdkInterstitialActivity.setMsAd(this.f60561b);
                SdkInterstitialActivity.setAdListener(this.f60561b.f60546b);
                Intent intent = new Intent(this.f60560a, (Class<?>) SdkInterstitialActivity.class);
                intent.putExtra("isVideoAutoPlay", ((InterstitialAdLoader) this.f60561b.f60545a.getAdLoader()).getIsVideoAutoPlay());
                intent.putExtra("isClickToClose", ((InterstitialAdLoader) this.f60561b.f60545a.getAdLoader()).getIsClickToClose());
                intent.putExtra("act_type", this.f60561b.mo72070a().getAct_type());
                intent.putExtra("layout_type", this.f60561b.f60548d);
                intent.putExtra("layout_width", this.f60561b.f60550f);
                intent.putExtra("layout_height", this.f60561b.f60549e);
                this.f60560a.startActivity(intent);
            } catch (Throwable th) {
                InterfaceC16205a interfaceC16205a3 = this.f60561b.f60546b;
                if (interfaceC16205a3 != null) {
                    ((C16478a) interfaceC16205a3).onAdRenderFail("load image error", httpResponse.getErrorCode());
                }
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            InterfaceC16205a interfaceC16205a4 = this.f60561b.f60546b;
            if (interfaceC16205a4 != null) {
                ((C16478a) interfaceC16205a4).onAdRenderFail("load image error", httpResponse.getErrorCode());
            }
            th2.printStackTrace();
        }
    }
}
