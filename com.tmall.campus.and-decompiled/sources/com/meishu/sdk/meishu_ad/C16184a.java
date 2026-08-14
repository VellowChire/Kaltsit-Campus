package com.meishu.sdk.meishu_ad;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.banner.C16188a;
import com.meishu.sdk.meishu_ad.banner.InterfaceC16189b;
import com.meishu.sdk.meishu_ad.banner.MeishuBannerRootView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.banner.C16462a;
import com.meishu.sdk.platform.p1179ms.banner.C16464c;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16184a implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16189b f60456a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16188a f60457b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MeishuBannerRootView f60458c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ GifImageView f60459d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C15950i f60460e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16276v f60461f;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a$a */
    /* JADX INFO: compiled from: AdNative.java */
    public class a extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16464c f60462a;

        public a(C16464c c16464c) {
            this.f60462a = c16464c;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            if (C16184a.this.f60458c.getParent() != null) {
                ((ViewGroup) C16184a.this.f60458c.getParent()).removeView(C16184a.this.f60458c);
            }
            InterfaceC16189b interfaceC16189b = C16184a.this.f60456a;
            if (interfaceC16189b != null) {
                ((C16462a) interfaceC16189b).f61160a.onAdClosed();
            }
            if (this.f60462a.getInteractionListener() != null) {
                this.f60462a.getInteractionListener().onAdClosed();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.a$b */
    /* JADX INFO: compiled from: AdNative.java */
    public class b extends ViewOnClickListenerC16039o {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16464c f60464a;

        public b(C16464c c16464c) {
            this.f60464a = c16464c;
        }

        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
        public void safeOnClick(View view) {
            if (this.f60464a.getInteractionListener() != null && C16184a.this.f60457b.getCbc() == 0) {
                this.f60464a.getInteractionListener().onAdClicked();
            }
            C16184a.this.f60457b.setClkActType(1);
            C16078f.m71862a((InterfaceC16465c) this.f60464a, true);
        }
    }

    public C16184a(C16276v c16276v, InterfaceC16189b interfaceC16189b, C16188a c16188a, MeishuBannerRootView meishuBannerRootView, GifImageView gifImageView, C15950i c15950i) {
        this.f60461f = c16276v;
        this.f60456a = interfaceC16189b;
        this.f60457b = c16188a;
        this.f60458c = meishuBannerRootView;
        this.f60459d = gifImageView;
        this.f60460e = c15950i;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        try {
            if (!httpResponse.isSuccessful()) {
                this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
                return;
            }
            byte[] responseBody = httpResponse.getResponseBody();
            if (responseBody == null || responseBody.length <= 0) {
                this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
                return;
            }
            if (responseBody.length >= C16091j0.m71921a()) {
                this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
                return;
            }
            this.f60461f.f60882p = System.currentTimeMillis();
            C16188a c16188a = this.f60457b;
            c16188a.setMonitorUrl(C16088i0.m71916b(c16188a.getMonitorUrl(), this.f60461f.m72162a()));
            C16464c c16464c = new C16464c(this.f60457b);
            this.f60458c.setBannerAd(c16464c);
            if (this.f60456a != null) {
                c16464c.setAdView(this.f60458c);
                ((C16462a) this.f60456a).onADLoaded(c16464c);
            }
            if (C16079f0.m71884a(responseBody)) {
                GifImageView gifImageView = this.f60459d;
                if (gifImageView != null) {
                    gifImageView.setBytes(responseBody);
                    this.f60459d.startAnimation();
                }
            } else {
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                if (bitmapDecodeByteArray == null) {
                    this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
                    return;
                }
                this.f60459d.setImageBitmap(bitmapDecodeByteArray);
            }
            C15950i c15950iM71670b = this.f60460e.m71670b(C15841R.id.ms_banner_close_button);
            a aVar = new a(c16464c);
            View view = c15950iM71670b.f59810d;
            if (view != null) {
                view.setOnClickListener(aVar);
            }
            C15950i c15950iM71670b2 = this.f60460e.m71670b(C15841R.id.ms_banner_image);
            b bVar = new b(c16464c);
            View view2 = c15950iM71670b2.f59810d;
            if (view2 != null) {
                view2.setOnClickListener(bVar);
            }
        } catch (Throwable unused) {
            this.f60461f.m72164a(this.f60456a, "图片资源加载错误", ErrorCodeUtil.RES_LOAD_ERROR);
        }
    }
}
