package com.kwad.components.p890ad.reward.presenter;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15564as;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.c */
/* JADX INFO: loaded from: classes5.dex */
public class C13389c extends C13385b {

    /* JADX INFO: renamed from: ww */
    private ImageView f57160ww;

    /* JADX INFO: renamed from: wx */
    private AdInfo f57161wx;

    public C13389c(AdInfo adInfo) {
        this.f57161wx = adInfo;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57160ww = (ImageView) findViewById(mo61578iO());
    }

    /* JADX INFO: renamed from: iO */
    public int mo61578iO() {
        return C14385R.id.ksad_blur_video_cover;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdTemplate adTemplate = this.f57143uj.mAdTemplate;
        if (m61538iN() || adTemplate.adInfoList.size() <= 0) {
            return;
        }
        String strM68817aa = C15132a.m68817aa(adTemplate.adInfoList.get(0));
        this.f57160ww.setVisibility(mo61579iP());
        try {
            m61577a(this.f57160ww, strM68817aa, adTemplate);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: renamed from: iP */
    public int mo61579iP() {
        getContext();
        if (C13290g.m61015S(this.f57143uj.mAdTemplate) && !C15564as.m71004VM()) {
            return 0;
        }
        if (C13290g.m61014R(this.f57143uj.mAdTemplate) && !C15564as.m71004VM()) {
            return 0;
        }
        if ((!C15136e.m69180fa(this.f57143uj.mAdTemplate) || C15564as.m71004VM()) && !C13290g.m61032g(this.f57161wx)) {
            return (C15132a.m68917cQ(this.f57161wx) && C13256b.m60908hY() && !C15564as.m71004VM()) ? 0 : 8;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static void m61577a(ImageView imageView, String str, AdTemplate adTemplate) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        KSImageLoader.loadImage(imageView, str, adTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.reward.presenter.c.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                return true;
            }
        });
    }
}
