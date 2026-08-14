package com.meishu.sdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsNativeAd;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15945d;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.bquery.InterfaceC15951j;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.IAd;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.SafeActivity;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.DownloadDialogBean;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.interstitial.C16206b;
import com.meishu.sdk.meishu_ad.interstitial.C16207c;
import com.meishu.sdk.meishu_ad.interstitial.InterfaceC16205a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.interstitial.C16478a;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.nativ.MediaView;
import com.p1274qq.p1275e.ads.nativ.NativeADEventListener;
import com.p1274qq.p1275e.ads.nativ.NativeADMediaListener;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.ads.nativ.widget.NativeAdContainer;
import com.p1274qq.p1275e.comm.util.AdError;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class SdkInterstitialActivity extends SafeActivity {
    private static final String TAG = "SdkInterstitialActivity";
    private static InterfaceC16205a adListener;
    private static BasePlatformLoader adWrapper;
    private static IAd msAd;
    private static Object sdkAd;
    private int act_type = 2;
    private ImageView adLogo;
    private LinearLayout adLogoLL;
    private TextView btn;
    private TextView cid;
    private ImageView closeImage;
    private TextView desc;
    private DownloadDialogBean downloadBean;
    private ImageView imageBg;
    private GifImageView imageView;
    private boolean isClickToClose;
    private boolean isDownloadType;
    private boolean isShake;
    private boolean isVideoAutoPlay;
    private int layout_height;
    private int layout_type;
    private int layout_width;
    private ImageView logo;
    private RelativeLayout mediaContainer;
    private RelativeLayout rl_container;
    private RelativeLayout rootView;
    private int shakeId;
    private boolean showed;
    private GifImageView startActionShakeImage;
    private TextView title;
    private TouchAdContainer touchAdContainer;
    private View view;

    /* JADX INFO: renamed from: com.meishu.sdk.activity.SdkInterstitialActivity$7 */
    public class C158947 implements InterfaceC15951j<File> {
        public final /* synthetic */ C16206b val$adSlot;
        public final /* synthetic */ C16207c val$sdkAd;

        public C158947(C16207c c16207c, C16206b c16206b) {
            this.val$sdkAd = c16207c;
            this.val$adSlot = c16206b;
        }

        @Override // com.meishu.sdk.core.bquery.InterfaceC15951j
        public void onFail(int i, String str) {
        }

        @Override // com.meishu.sdk.core.bquery.InterfaceC15951j
        public void onSuccess(String str, File file) {
            try {
                if (file.length() >= C16091j0.m71921a()) {
                    return;
                }
                this.val$sdkAd.f60553i = System.currentTimeMillis();
                DisplayMetrics displayMetrics = SdkInterstitialActivity.this.getResources().getDisplayMetrics();
                float f = displayMetrics.widthPixels;
                float f2 = displayMetrics.density;
                int i = (int) (f - (70.0f * f2));
                int i2 = (int) (f2 * 200.0f);
                try {
                    if (SdkInterstitialActivity.this.layout_type == 2) {
                        i2 = (int) (((((double) displayMetrics.widthPixels) * 0.86d) * ((double) SdkInterstitialActivity.this.layout_height)) / ((double) SdkInterstitialActivity.this.layout_width));
                        i = (int) (((double) displayMetrics.widthPixels) * 0.86d);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                final NormalMediaView normalMediaView = new NormalMediaView(SdkInterstitialActivity.this);
                normalMediaView.setContainerWidth(i);
                normalMediaView.setContainerHeight(i2);
                normalMediaView.setPlayOnce(true);
                normalMediaView.m72095g();
                normalMediaView.setUseTransform(false);
                normalMediaView.setFromLogoVisibility(8);
                normalMediaView.setFromLogo(null);
                normalMediaView.setNativeAdMediaListener(new InterfaceC16232e() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.7.1
                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onProgressUpdate(long j, long j2) {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoComplete() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoError() {
                        LogUtil.m71801d(SdkInterstitialActivity.TAG, "onVideoError");
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoLoaded() {
                        LogUtil.m71802e(SdkInterstitialActivity.TAG, "onADLoaded");
                        C158947.this.val$sdkAd.f60553i = System.currentTimeMillis();
                        normalMediaView.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.7.1.1
                            @Override // com.meishu.sdk.core.safe.RunnableC16036l
                            public void safeRun() {
                                SdkInterstitialActivity.this.showed = true;
                                C158947.this.val$sdkAd.m72074d();
                                C158947 c158947 = C158947.this;
                                SdkInterstitialActivity.this.startShake(c158947.val$adSlot);
                            }
                        });
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoMute() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoOneHalf() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoOneQuarter() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoPause() {
                    }

                    public void onVideoReplay() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoResume() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoStart() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoThreeQuarter() {
                    }

                    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e
                    public void onVideoUnmute() {
                    }
                });
                SdkInterstitialActivity.this.mediaContainer.removeAllViews();
                normalMediaView.setVideoPath(file.getAbsolutePath());
                if (this.val$adSlot.getScale_type() == 9) {
                    normalMediaView.setDisplayMode(2);
                    SdkInterstitialActivity.this.mediaContainer.addView(normalMediaView, -1, -1);
                } else {
                    normalMediaView.setDisplayMode(1);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams.addRule(13, -1);
                    SdkInterstitialActivity.this.mediaContainer.addView(normalMediaView, layoutParams);
                }
                SdkInterstitialActivity.this.imageBg.setVisibility(0);
                ExecutorService executorService = C16085h0.f60202a;
                C16085h0.b.f60206a.m71901a(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.7.2
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        try {
                            final Bitmap videoThumb = normalMediaView.getVideoThumb();
                            if (videoThumb != null) {
                                SdkHandler.getInstance().runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.7.2.1
                                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                                    public void safeRun() {
                                        try {
                                            Bitmap bitmap = videoThumb;
                                            if (bitmap != null) {
                                                Bitmap.Config config = bitmap.getConfig();
                                                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                                Bitmap bitmapCopy = config == config2 ? videoThumb : videoThumb.copy(config2, true);
                                                if (bitmapCopy != null) {
                                                    SdkInterstitialActivity.this.getApplicationContext();
                                                    Bitmap bitmapM71880a = C16079f0.m71880a(bitmapCopy, 25);
                                                    if (bitmapM71880a != null) {
                                                        SdkInterstitialActivity.this.imageBg.setImageBitmap(bitmapM71880a);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th.printStackTrace();
                                        }
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
                normalMediaView.start();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void fullHeightImage(Bitmap bitmap, ImageView imageView, int i, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (i2 * 1.0f) / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        bitmapCreateBitmap.getHeight();
        int width2 = bitmapCreateBitmap.getWidth();
        if (width2 < i) {
            imageView.setScaleType(ImageView.ScaleType.CENTER);
        } else {
            int i4 = (i3 == 6 || i3 == 2 || i3 == 1) ? (width2 - i) / 2 : (i3 != 7 && i3 == 8) ? width2 - i : 0;
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i4, 0, i, i2, (Matrix) null, false);
        }
        imageView.setImageBitmap(bitmapCreateBitmap);
    }

    private void fullWidthImage(Bitmap bitmap, GifImageView gifImageView, int i, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (i * 1.0f) / width;
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        gifImageView.setScaleType(scaleType);
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        int height2 = bitmapCreateBitmap.getHeight();
        bitmapCreateBitmap.getWidth();
        if (height2 < i2) {
            gifImageView.setScaleType(ImageView.ScaleType.CENTER);
        } else {
            int i4 = (i3 == 3 || i3 == 2 || i3 == 1) ? (height2 - i2) / 2 : (i3 != 4 && i3 == 5) ? height2 - i2 : 0;
            gifImageView.setScaleType(scaleType);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, i4, i, i2, (Matrix) null, false);
        }
        gifImageView.setImageBitmap(bitmapCreateBitmap);
    }

    private String getBDImageUrl(NativeResponse nativeResponse) {
        try {
            String imageUrl = nativeResponse.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                return imageUrl;
            }
            List<String> multiPicUrls = nativeResponse.getMultiPicUrls();
            if (multiPicUrls == null || multiPicUrls.size() <= 0) {
                return "";
            }
            String str = multiPicUrls.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private byte[] getImageBytes(Context context, int i) {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = inputStreamOpenRawResource.read(bArr);
                if (-1 == i2) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String getImageUrl(NativeUnifiedADData nativeUnifiedADData) {
        try {
            return !TextUtils.isEmpty(nativeUnifiedADData.getImgUrl()) ? nativeUnifiedADData.getImgUrl() : (nativeUnifiedADData.getImgList() == null || nativeUnifiedADData.getImgList().size() <= 0) ? "" : nativeUnifiedADData.getImgList().get(0);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private void handleBdAd() {
        final NativeResponse nativeResponse = (NativeResponse) sdkAd;
        if (nativeResponse.getAdActionType() == 2) {
            this.isDownloadType = true;
        }
        DownloadDialogBean downloadDialogBean = new DownloadDialogBean();
        this.downloadBean = downloadDialogBean;
        downloadDialogBean.setApp_name(nativeResponse.getBrandName());
        this.downloadBean.setApp_ver(nativeResponse.getAppVersion());
        this.downloadBean.setApp_size(((nativeResponse.getAppSize() / 1024) * 1024) + "MB");
        this.downloadBean.setDeveloper(nativeResponse.getPublisher());
        this.downloadBean.setApp_permission_url(nativeResponse.getAppPermissionLink());
        this.downloadBean.setApp_private_agreement(nativeResponse.getAppPrivacyLink());
        this.downloadBean.setApp_intro(nativeResponse.getDesc());
        this.title.setText(nativeResponse.getTitle());
        this.desc.setText(nativeResponse.getDesc());
        C15950i c15950i = new C15950i((Activity) this);
        if (!TextUtils.isEmpty(nativeResponse.getBaiduLogoUrl())) {
            c15950i.f59810d = this.adLogo;
            c15950i.m71668a(nativeResponse.getBaiduLogoUrl(), false);
        }
        if (!TextUtils.isEmpty(nativeResponse.getIconUrl())) {
            c15950i.f59810d = this.logo;
            c15950i.m71668a(nativeResponse.getIconUrl(), false);
        }
        if (nativeResponse.getAdActionType() != 2) {
            this.btn.setText("点击查看详情");
        } else {
            this.btn.setText("点击下载");
        }
        try {
            if (nativeResponse.getMaterialType().equals(NativeResponse.MaterialType.VIDEO)) {
                ExecutorService executorService = C16085h0.f60202a;
                C16085h0.b.f60206a.m71901a(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.12
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(nativeResponse.getVideoUrl());
                            final Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                            if (frameAtTime != null) {
                                SdkHandler.getInstance().runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.12.1
                                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                                    public void safeRun() {
                                        SdkInterstitialActivity.this.imageView.setImageBitmap(frameAtTime);
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            } else {
                String bDImageUrl = getBDImageUrl(nativeResponse);
                c15950i.f59810d = this.imageView;
                c15950i.m71668a(bDImageUrl, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.rl_container);
        nativeResponse.registerViewForInteraction(this.rl_container, arrayList, null, new NativeResponse.AdInteractionListener() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.13
            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void adActReward(int i) {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void adActRewardSuccess() {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposed() {
                try {
                    if (SdkInterstitialActivity.this.showed) {
                        return;
                    }
                    if (SdkInterstitialActivity.adWrapper.getLoaderListener() != null) {
                        SdkInterstitialActivity.adWrapper.getLoaderListener().onAdExposure();
                    }
                    if (SdkInterstitialActivity.msAd != null && SdkInterstitialActivity.msAd.getInteractionListener() != null) {
                        SdkInterstitialActivity.msAd.getInteractionListener().onAdExposure();
                    }
                    SdkInterstitialActivity.this.showed = true;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposureFailed(int i) {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADStatusChanged() {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdClick() {
                try {
                    LogUtil.m71801d(SdkInterstitialActivity.TAG, "send onAdClicked");
                    if (SdkInterstitialActivity.adWrapper != null && SdkInterstitialActivity.adWrapper.getSdkAdInfo() != null && SdkInterstitialActivity.msAd != null) {
                        C16063a0.m71815a(SdkInterstitialActivity.adWrapper.getContext(), C16078f.m71854a(SdkInterstitialActivity.adWrapper.getSdkAdInfo().getClk(), SdkInterstitialActivity.msAd), new C16087i());
                        SdkInterstitialActivity.adWrapper.getSdkAdInfo().getMsLoadedTime();
                        SdkInterstitialActivity.adWrapper.getAdLoader().getPosId();
                    }
                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                        return;
                    }
                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdUnionClick() {
            }
        });
    }

    private void handleButton() {
        try {
            int i = this.act_type;
            if ((i & 4) == 4 || (i & 64) == 64) {
                showShakeInButton();
                if (this.isDownloadType) {
                    this.btn.setText("摇一摇或点击下载三方应用");
                } else {
                    this.btn.setText("摇一摇或点击查看详情");
                }
            } else if (C16084h.m71899e(i)) {
                showShakeInButton();
                if (this.isDownloadType) {
                    this.btn.setText("扭一扭或点击下载三方应用");
                } else {
                    this.btn.setText("扭一扭或点击查看详情");
                }
            } else if (this.isDownloadType) {
                this.btn.setText("点击下载三方应用");
            } else {
                this.btn.setText("点击查看详情");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleGDTAd() {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) sdkAd;
        NativeUnifiedADAppMiitInfo appMiitInfo = nativeUnifiedADData.getAppMiitInfo();
        if (nativeUnifiedADData.isAppAd()) {
            this.isDownloadType = true;
        }
        if (appMiitInfo != null) {
            DownloadDialogBean downloadDialogBean = new DownloadDialogBean();
            this.downloadBean = downloadDialogBean;
            downloadDialogBean.setApp_name(appMiitInfo.getAppName());
            this.downloadBean.setApp_ver(appMiitInfo.getVersionName());
            this.downloadBean.setApp_size(((appMiitInfo.getPackageSizeBytes() / 1024) * 1024) + "MB");
            this.downloadBean.setDeveloper(appMiitInfo.getAuthorName());
            this.downloadBean.setApp_permission_url(appMiitInfo.getPermissionsUrl());
            this.downloadBean.setApp_private_agreement(appMiitInfo.getPrivacyAgreement());
        }
        nativeUnifiedADData.getPictureWidth();
        nativeUnifiedADData.getPictureHeight();
        this.title.setText(nativeUnifiedADData.getTitle());
        this.desc.setText(nativeUnifiedADData.getDesc());
        float f = getResources().getDisplayMetrics().density;
        new ArrayList().add(this.mediaContainer);
        C15950i c15950i = new C15950i((Activity) this);
        if (!TextUtils.isEmpty(nativeUnifiedADData.getIconUrl())) {
            c15950i.f59810d = this.logo;
            c15950i.m71668a(nativeUnifiedADData.getIconUrl(), false);
        }
        if (nativeUnifiedADData.isAppAd()) {
            this.btn.setText("点击下载");
        } else {
            this.btn.setText("点击查看详情");
        }
        this.adLogo.setImageResource(C15841R.drawable.ms_gdt_logo);
        NativeAdContainer nativeAdContainer = new NativeAdContainer(this);
        ViewGroup viewGroup = (ViewGroup) this.rl_container.getParent();
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = this.rl_container.getLayoutParams();
            viewGroup.removeView(this.rl_container);
            nativeAdContainer.addView(this.rl_container, new ViewGroup.LayoutParams(-1, -2));
            viewGroup.addView(nativeAdContainer, layoutParams);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.rl_container);
        arrayList.add(this.btn);
        nativeUnifiedADData.setNativeAdEventListener(new NativeADEventListener() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.9
            @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
            public void onADClicked() {
                try {
                    if (SdkInterstitialActivity.adWrapper != null && SdkInterstitialActivity.adWrapper.getSdkAdInfo() != null && SdkInterstitialActivity.msAd != null) {
                        LogUtil.m71801d(SdkInterstitialActivity.TAG, "send onADClicked");
                        C16063a0.m71815a(SdkInterstitialActivity.this.getApplicationContext(), C16078f.m71854a(SdkInterstitialActivity.adWrapper.getSdkAdInfo().getClk(), SdkInterstitialActivity.msAd), new C16087i());
                        SdkInterstitialActivity.adWrapper.getSdkAdInfo().getMsLoadedTime();
                        SdkInterstitialActivity.adWrapper.getAdLoader().getPosId();
                    }
                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                        return;
                    }
                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
            public void onADError(AdError adError) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
            public void onADExposed() {
                try {
                    if (SdkInterstitialActivity.adWrapper == null || SdkInterstitialActivity.adWrapper.getLoaderListener() == null || SdkInterstitialActivity.this.showed) {
                        return;
                    }
                    SdkInterstitialActivity.this.showed = true;
                    SdkInterstitialActivity.adWrapper.getLoaderListener().onAdExposure();
                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                        return;
                    }
                    SdkInterstitialActivity.msAd.getInteractionListener().onAdExposure();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
            public void onADStatusChanged() {
            }
        });
        nativeUnifiedADData.bindAdToView(this, nativeAdContainer, layoutParams2, arrayList);
        if (nativeUnifiedADData.getAdPatternType() != 2) {
            String imageUrl = getImageUrl(nativeUnifiedADData);
            if (TextUtils.isEmpty(imageUrl)) {
                return;
            }
            c15950i.f59810d = this.imageView;
            c15950i.m71668a(imageUrl, false);
            return;
        }
        this.mediaContainer.removeAllViews();
        MediaView mediaView = new MediaView(this);
        ViewGroup.LayoutParams layoutParams3 = mediaView.getLayoutParams();
        if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams3.width = -1;
        layoutParams3.height = -2;
        this.mediaContainer.addView(mediaView, layoutParams3);
        VideoOption.Builder builder = new VideoOption.Builder();
        builder.setAutoPlayPolicy(this.isVideoAutoPlay ? 1 : 2);
        builder.setAutoPlayMuted(true);
        builder.setNeedCoverImage(true);
        builder.setNeedProgressBar(true);
        builder.setEnableDetailPage(true);
        builder.setEnableUserControl(false);
        nativeUnifiedADData.bindMediaView(mediaView, builder.build(), new NativeADMediaListener() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.10
            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoClicked() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoCompleted() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoError(AdError adError) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoInit() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoLoaded(int i) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoLoading() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoPause() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoReady() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoResume() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoStart() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeADMediaListener
            public void onVideoStop() {
            }
        });
    }

    private void handleKsAd() {
        KsNativeAd ksNativeAd = (KsNativeAd) sdkAd;
        if (ksNativeAd.getInteractionType() == 1) {
            this.isDownloadType = true;
        }
        DownloadDialogBean downloadDialogBean = new DownloadDialogBean();
        this.downloadBean = downloadDialogBean;
        downloadDialogBean.setApp_name(ksNativeAd.getAppName());
        this.downloadBean.setApp_ver(ksNativeAd.getAppVersion());
        this.downloadBean.setApp_size(((ksNativeAd.getAppPackageSize() / 1024) * 1024) + "MB");
        this.downloadBean.setDeveloper(ksNativeAd.getCorporationName());
        this.downloadBean.setApp_permission_url(ksNativeAd.getPermissionInfoUrl());
        this.downloadBean.setApp_private_agreement(ksNativeAd.getAppPrivacyUrl());
        this.downloadBean.setApp_intro(ksNativeAd.getAdDescription());
        this.title.setVisibility(8);
        this.desc.setText(ksNativeAd.getAdDescription());
        C15950i c15950i = new C15950i((Activity) this);
        c15950i.f59810d = this.logo;
        int i = 0;
        c15950i.m71668a(ksNativeAd.getAppIconUrl(), false);
        c15950i.f59810d = this.adLogo;
        c15950i.m71671c(C15841R.drawable.ms_ksad_sdk_logo);
        if (ksNativeAd.getInteractionType() == 1) {
            this.btn.setText("点击下载");
        } else {
            this.btn.setText("点击查看详情");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.rl_container);
        arrayList.add(this.btn);
        ksNativeAd.registerViewForInteraction(this.rl_container, arrayList, new KsNativeAd.AdInteractionListener() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.11
            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                return false;
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onAdClicked(View view, KsNativeAd ksNativeAd2) {
                try {
                    LogUtil.m71801d(SdkInterstitialActivity.TAG, "send onAdClicked");
                    if (SdkInterstitialActivity.adWrapper != null && SdkInterstitialActivity.adWrapper.getSdkAdInfo() != null && SdkInterstitialActivity.msAd != null) {
                        C16063a0.m71815a(SdkInterstitialActivity.adWrapper.getContext(), C16078f.m71854a(SdkInterstitialActivity.adWrapper.getSdkAdInfo().getClk(), SdkInterstitialActivity.msAd), new C16087i());
                        SdkInterstitialActivity.adWrapper.getSdkAdInfo().getMsLoadedTime();
                        SdkInterstitialActivity.adWrapper.getAdLoader().getPosId();
                    }
                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                        return;
                    }
                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onAdShow(KsNativeAd ksNativeAd2) {
                try {
                    if (SdkInterstitialActivity.this.showed) {
                        return;
                    }
                    if (SdkInterstitialActivity.adWrapper.getLoaderListener() != null) {
                        SdkInterstitialActivity.adWrapper.getLoaderListener().onAdExposure();
                    }
                    if (SdkInterstitialActivity.msAd != null && SdkInterstitialActivity.msAd.getInteractionListener() != null) {
                        SdkInterstitialActivity.msAd.getInteractionListener().onAdExposure();
                    }
                    SdkInterstitialActivity.this.showed = true;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onDownloadTipsDialogDismiss() {
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onDownloadTipsDialogShow() {
            }
        });
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        float f2 = displayMetrics.widthPixels;
        int i2 = (int) (f2 - (70.0f * f));
        if (this.layout_type == 2) {
            i2 = (int) (f2 - (f * 84.0f));
        }
        if (ksNativeAd.getMaterialType() == 1) {
            View videoView = ksNativeAd.getVideoView(this, new KsAdVideoPlayConfig.Builder().videoSoundEnable(false).build());
            if (videoView != null) {
                this.mediaContainer.removeAllViews();
                int videoWidth = ksNativeAd.getVideoWidth();
                int videoHeight = ksNativeAd.getVideoHeight();
                if (videoWidth > 0 && videoHeight > 0) {
                    i = (videoHeight * i2) / videoWidth;
                }
                this.mediaContainer.addView(videoView, -1, i);
                return;
            }
            return;
        }
        List<KsImage> imageList = ksNativeAd.getImageList();
        if (imageList == null || imageList.size() <= 0) {
            return;
        }
        KsImage ksImage = imageList.get(0);
        int width = ksImage.getWidth();
        int height = ksImage.getHeight();
        String imageUrl = imageList.get(0).getImageUrl();
        c15950i.f59810d = this.imageView;
        c15950i.m71668a(imageUrl, false);
        if (width > 0 && height > 0) {
            i = (height * i2) / width;
        }
        ViewGroup.LayoutParams layoutParams = this.imageView.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = -1;
        this.imageView.setLayoutParams(layoutParams);
    }

    private void handleMsAd() {
        ShakeUtil.getInstance().m72293e();
        final C16207c c16207c = (C16207c) sdkAd;
        final C16206b c16206bM72073c = c16207c.mo72070a();
        int act_type = c16206bM72073c.getAct_type();
        if ((act_type & 1) != 1 && (act_type & 2) != 2) {
            c16206bM72073c.setAct_type(act_type | 1);
        }
        AdType adType = AdType.INTERSTITIAL;
        adType.value();
        C16084h.m71895a();
        int iM71894a = C16084h.m71894a(c16206bM72073c.getAct_type(), adType.value());
        c16206bM72073c.setAct_type(iM71894a);
        this.act_type = iM71894a;
        if (c16207c.getInteractionType() == 1) {
            this.isDownloadType = true;
        }
        this.downloadBean = DownloadView.toBean(c16206bM72073c);
        C15950i c15950i = new C15950i((Activity) this);
        if (this.layout_type == 1) {
            if (TextUtils.isEmpty(c16206bM72073c.f60543a)) {
                this.title.setText("");
                this.title.setVisibility(8);
            } else {
                this.title.setVisibility(0);
                this.title.setText(c16206bM72073c.f60543a);
            }
            if (TextUtils.isEmpty(c16206bM72073c.getDesc())) {
                this.desc.setVisibility(8);
                this.desc.setText("");
            } else {
                this.desc.setVisibility(0);
                this.desc.setText(c16206bM72073c.getDesc());
            }
        }
        if (this.logo != null) {
            if (TextUtils.isEmpty(c16206bM72073c.getIconUrl())) {
                c15950i.f59810d = this.logo;
                c15950i.m71672d(8);
            } else {
                c15950i.f59810d = this.logo;
                c15950i.m71672d(0);
                c15950i.f59810d = this.logo;
                c15950i.m71668a(c16206bM72073c.getIconUrl(), false);
            }
        }
        this.adLogoLL.setBackground(getResources().getDrawable(C15841R.drawable.ms_black_oval_gray));
        if (TextUtils.isEmpty(c16206bM72073c.getFromLogo())) {
            c15950i.f59810d = this.adLogo;
            Drawable drawable = getResources().getDrawable(C15841R.drawable.ms_ad);
            View view = c15950i.f59810d;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(drawable);
            }
        } else {
            c15950i.f59810d = this.adLogo;
            c15950i.m71668a(c16206bM72073c.getFromLogo(), false);
        }
        if (!TextUtils.isEmpty(c16206bM72073c.getCid())) {
            this.cid.setText(c16206bM72073c.getCid());
        }
        StringBuilder sbM71655a = C15897a.m71655a("adSlot.getAdPatternType()=");
        sbM71655a.append(c16206bM72073c.getAdPatternType());
        LogUtil.m71801d(TAG, sbM71655a.toString());
        if (c16207c.f60551g == 0) {
            c16207c.f60551g = System.currentTimeMillis();
        }
        if (c16206bM72073c.getAdPatternType() == 2) {
            loadNativeVideo(c15950i, c16206bM72073c, c16207c);
        } else {
            C15953a.m71680a(c16206bM72073c.getImageUrls()[0], new InterfaceC16134y() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.3
                @Override // com.meishu.sdk.core.utils.InterfaceC16134y
                public void onFailure(@NotNull IOException iOException) {
                    if (SdkInterstitialActivity.adListener != null) {
                        ((C16478a) SdkInterstitialActivity.adListener).onAdRenderFail("图片加载失败", -1);
                    }
                }

                @Override // com.meishu.sdk.core.utils.InterfaceC16134y
                public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
                    byte[] responseBody;
                    try {
                        if (!httpResponse.isSuccessful() || (responseBody = httpResponse.getResponseBody()) == null || responseBody.length <= 0) {
                            return;
                        }
                        if (!SdkInterstitialActivity.this.isGif(responseBody)) {
                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                            if (bitmapDecodeByteArray != null) {
                                SdkInterstitialActivity.this.setImageShowType(c16206bM72073c.getScale_type(), bitmapDecodeByteArray, SdkInterstitialActivity.this.imageView);
                            } else if (SdkInterstitialActivity.adListener != null) {
                                ((C16478a) SdkInterstitialActivity.adListener).onAdRenderFail("bitmap加载失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
                            }
                            try {
                                Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                                if (bitmapDecodeByteArray2 != null) {
                                    SdkInterstitialActivity.this.getApplicationContext();
                                    SdkInterstitialActivity.this.imageBg.setImageBitmap(C16079f0.m71880a(bitmapDecodeByteArray2, 25));
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        } else if (SdkInterstitialActivity.this.imageView != null) {
                            SdkInterstitialActivity.this.imageView.setBytes(responseBody);
                            SdkInterstitialActivity.this.imageView.startAnimation();
                        }
                        c16207c.f60553i = System.currentTimeMillis();
                        SdkInterstitialActivity.this.view.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.3.1
                            @Override // com.meishu.sdk.core.safe.RunnableC16036l
                            public void safeRun() {
                                SdkInterstitialActivity.this.showed = true;
                                c16207c.m72074d();
                                C158903 c158903 = C158903.this;
                                SdkInterstitialActivity.this.startShake(c16206bM72073c);
                            }
                        });
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }, true);
        }
        c16207c.setAdView(this.rootView);
        if ((c16206bM72073c.getAct_type() & 1) == 1) {
            this.rl_container.setOnClickListener(new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.4
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view2) {
                    if (SdkInterstitialActivity.this.showed) {
                        if (SdkInterstitialActivity.msAd != null && SdkInterstitialActivity.msAd.getInteractionListener() != null && c16206bM72073c.getCbc() == 0) {
                            SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                        }
                        c16206bM72073c.setClkActType(1);
                        try {
                            if (SdkInterstitialActivity.this.isClickToClose) {
                                c16207c.mo72070a().setAdClosed(true);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        C16078f.m71862a((InterfaceC16465c) c16207c, true);
                        if (SdkInterstitialActivity.this.isClickToClose) {
                            SdkInterstitialActivity.this.finish();
                            if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                                return;
                            }
                            SdkInterstitialActivity.msAd.getInteractionListener().onAdClosed();
                        }
                    }
                }
            });
        } else if ((c16206bM72073c.getAct_type() & 2) == 2) {
            this.btn.setOnClickListener(new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.5
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view2) {
                    if (SdkInterstitialActivity.this.showed) {
                        if (SdkInterstitialActivity.msAd != null && SdkInterstitialActivity.msAd.getInteractionListener() != null && c16206bM72073c.getCbc() == 0) {
                            SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                        }
                        c16206bM72073c.setClkActType(2);
                        C16078f.m71862a((InterfaceC16465c) c16207c, true);
                        if (SdkInterstitialActivity.this.isClickToClose) {
                            SdkInterstitialActivity.this.finish();
                            if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                                return;
                            }
                            SdkInterstitialActivity.msAd.getInteractionListener().onAdClosed();
                        }
                    }
                }
            });
        }
    }

    private void handleSdk() {
        Object obj = sdkAd;
        if (obj != null) {
            try {
                if (obj instanceof NativeUnifiedADData) {
                    handleGDTAd();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                if (sdkAd instanceof KsNativeAd) {
                    handleKsAd();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                if (sdkAd instanceof C16207c) {
                    handleMsAd();
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                if (sdkAd instanceof NativeResponse) {
                    handleBdAd();
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            handleButton();
            handleDownloadView();
        }
    }

    private void initView() {
        TouchAdContainer touchAdContainer;
        try {
            this.touchAdContainer = (TouchAdContainer) findViewById(C15841R.id.ms_activity_sdk_interstitial_touchAdContainer);
            this.startActionShakeImage = (GifImageView) findViewById(C15841R.id.ms_action_shakeImage);
            this.mediaContainer = (RelativeLayout) findViewById(C15841R.id.ms_activity_sdk_interstitial_mediaContainer);
            this.imageView = (GifImageView) findViewById(C15841R.id.ms_activity_sdk_interstitial_imageview);
            this.imageBg = (ImageView) findViewById(C15841R.id.ms_activity_sdk_interstitial_imageBg);
            this.closeImage = (ImageView) findViewById(C15841R.id.ms_activity_sdk_interstitial_cacel);
            this.adLogo = (ImageView) findViewById(C15841R.id.ms_activity_sdk_interstitial_adLogo);
            this.cid = (TextView) findViewById(C15841R.id.ms_layout_native_interstitial_cid);
            this.rl_container = (RelativeLayout) findViewById(C15841R.id.ms_activity_sdk_interstitial_rl_container);
            this.adLogoLL = (LinearLayout) findViewById(C15841R.id.ms_activity_sdk_interstitial_adLogoLL);
            this.logo = (ImageView) findViewById(C15841R.id.ms_activity_sdk_interstitial_logo);
            this.title = (TextView) findViewById(C15841R.id.ms_activity_sdk_interstitial_title);
            this.desc = (TextView) findViewById(C15841R.id.ms_activity_sdk_interstitial_desc);
            this.btn = (TextView) findViewById(C15841R.id.ms_activity_sdk_interstitial_btn);
            IAd iAd = msAd;
            if (iAd != null && (touchAdContainer = this.touchAdContainer) != null) {
                touchAdContainer.setTouchPositionListener(new TouchPositionListener(iAd));
            }
            this.closeImage.setOnClickListener(new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.1
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view) {
                    SdkInterstitialActivity.this.finish();
                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                        return;
                    }
                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClosed();
                }
            });
            this.adLogoLL.post(new Runnable() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.2
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        SdkInterstitialActivity sdkInterstitialActivity = SdkInterstitialActivity.this;
                        int navigationBarHeight = sdkInterstitialActivity.getNavigationBarHeight(sdkInterstitialActivity);
                        if (navigationBarHeight > 0) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SdkInterstitialActivity.this.adLogoLL.getLayoutParams();
                            layoutParams.bottomMargin = navigationBarHeight + 15;
                            SdkInterstitialActivity.this.adLogoLL.setLayoutParams(layoutParams);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.layout_type == 2) {
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                if (this.layout_width > 0 && this.layout_height > 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.touchAdContainer.getLayoutParams();
                    double d = ((double) displayMetrics.widthPixels) * 0.86d;
                    layoutParams.width = (int) d;
                    layoutParams.height = (int) ((d * ((double) this.layout_height)) / ((double) this.layout_width));
                    int i = (int) (((double) displayMetrics.heightPixels) * 0.07d);
                    layoutParams.topMargin = i;
                    layoutParams.bottomMargin = i;
                    this.touchAdContainer.setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            handleSdk();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isGif(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        return new BigInteger(1, bArr2).toString(16).startsWith("47494638");
    }

    private void loadNativeVideo(C15950i c15950i, C16206b c16206b, C16207c c16207c) {
        String str = c16206b.getImageUrls()[0];
        C158947 c158947 = new C158947(c16207c, c16206b);
        c15950i.getClass();
        c15950i.m71669a(str, 86400000, true, new C15945d(c15950i, c158947));
    }

    public static void setAdListener(InterfaceC16205a interfaceC16205a) {
        try {
            adListener = interfaceC16205a;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setAdWrapper(BasePlatformLoader basePlatformLoader) {
        adWrapper = basePlatformLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setImageShowType(int i, Bitmap bitmap, GifImageView gifImageView) {
        int i2;
        int i3;
        int i4;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i5 = displayMetrics.widthPixels;
        float f = displayMetrics.density;
        int i6 = (int) (i5 - (70.0f * f));
        int i7 = (int) (f * 200.0f);
        try {
        } catch (Exception e) {
            e = e;
            i2 = i7;
        }
        if (this.layout_type == 2) {
            double d = ((double) i5) * 0.86d;
            i2 = (int) ((((double) this.layout_height) * d) / ((double) this.layout_width));
            i6 = (int) d;
            try {
                i7 = (int) (((double) displayMetrics.heightPixels) * 0.86d);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
            i4 = i6;
            i3 = i7;
            i7 = i2;
            if (i7 < i3) {
                gifImageView.setImageBitmap(bitmap);
                return;
            }
            try {
                switch (i) {
                    case 1:
                        if ((bitmap.getHeight() * 1.0f) / i3 <= (bitmap.getWidth() * 1.0f) / i4) {
                            fullHeightImage(bitmap, gifImageView, i4, i3, i);
                        } else {
                            fullWidthImage(bitmap, gifImageView, i4, i3, i);
                        }
                        break;
                    case 2:
                    default:
                        if ((bitmap.getWidth() * 1.0f) / i4 <= (bitmap.getHeight() * 1.0f) / i3) {
                            fullHeightImage(bitmap, gifImageView, i4, i3, i);
                        } else {
                            fullWidthImage(bitmap, gifImageView, i4, i3, i);
                        }
                        break;
                    case 3:
                    case 4:
                    case 5:
                        fullWidthImage(bitmap, gifImageView, i4, i3, i);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        fullHeightImage(bitmap, gifImageView, i4, i3, i);
                        break;
                    case 9:
                        gifImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        gifImageView.setImageBitmap(bitmap);
                        break;
                }
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                gifImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                gifImageView.setImageBitmap(bitmap);
                return;
            }
        }
        i4 = i6;
        i3 = i7;
        if (i7 < i3) {
        }
        e.printStackTrace();
        i4 = i6;
        i3 = i7;
        i7 = i2;
        if (i7 < i3) {
        }
    }

    public static void setMsAd(IAd iAd) {
        msAd = iAd;
    }

    public static void setSdkAd(Object obj) {
        sdkAd = obj;
    }

    private void showShakeInButton() {
        Drawable drawable = getResources().getDrawable(C15841R.drawable.ms_shake_angle);
        drawable.setBounds(0, 0, 100, 100);
        this.btn.setPadding(20, 0, 60, 0);
        this.btn.setCompoundDrawables(drawable, null, null, null);
    }

    private void showStartShakeImage() {
        this.startActionShakeImage.setVisibility(0);
        byte[] imageBytes = getImageBytes(this, C15841R.raw.ms_new_shake);
        if (imageBytes != null && imageBytes.length > 0) {
            this.startActionShakeImage.setBytes(imageBytes, 1);
            this.startActionShakeImage.startAnimation();
        }
        new Handler().postDelayed(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.6
            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                SdkInterstitialActivity.this.startActionShakeImage.clear();
                SdkInterstitialActivity.this.startActionShakeImage.setVisibility(8);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startShake(final C16206b c16206b) {
        this.rootView.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.8
            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    if (C16084h.m71897c(c16206b.getAct_type())) {
                        SdkInterstitialActivity.this.isShake = true;
                        int power_index = c16206b.getPower_index();
                        int power_index2 = c16206b.getPower_index2();
                        SdkInterstitialActivity.this.shakeId = ShakeUtil.getInstance().m72289b();
                        int iM71896b = C16084h.m71896b(c16206b.getAct_type());
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        ShakeUtil.getInstance().m72286a(c16206b.getPosId(), c16206b.getLoadedTime(), c16206b.getDclk());
                        ShakeUtil.getInstance().m72283a(power_index2, power_index, iM71896b, c16206b.getPower_delay(), c16206b.getPower_count(), SdkInterstitialActivity.this.shakeId, c16206b.getEcpm(), new ShakeUtil.InterfaceC16509c() { // from class: com.meishu.sdk.activity.SdkInterstitialActivity.8.1
                            @Override // com.meishu.sdk.platform.p1179ms.splash.ShakeUtil.InterfaceC16509c
                            public void onShake(int i, boolean z, int i2, ShakeResult shakeResult) {
                                ShakeUtil.getInstance().m72282a(SdkInterstitialActivity.this.shakeId);
                                if (SdkInterstitialActivity.msAd != null && SdkInterstitialActivity.msAd.getInteractionListener() != null && c16206b.getCbc() == 0) {
                                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClicked();
                                }
                                if (shakeResult != null) {
                                    shakeResult.setTotalTurnTime(System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                C16207c c16207c = (C16207c) SdkInterstitialActivity.sdkAd;
                                C16206b c16206bM72073c = c16207c.mo72070a();
                                c16206bM72073c.setClkActType(i);
                                c16206bM72073c.setClkPower(i2);
                                c16206bM72073c.setShakeResult(shakeResult);
                                try {
                                    if (SdkInterstitialActivity.this.isClickToClose) {
                                        c16207c.mo72070a().setAdClosed(true);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                C16078f.m71862a(c16207c, i2 >= 50);
                                if (SdkInterstitialActivity.this.isClickToClose) {
                                    SdkInterstitialActivity.this.finish();
                                    if (SdkInterstitialActivity.msAd == null || SdkInterstitialActivity.msAd.getInteractionListener() == null) {
                                        return;
                                    }
                                    SdkInterstitialActivity.msAd.getInteractionListener().onAdClosed();
                                }
                            }
                        });
                        ShakeUtil.getInstance().m72287a(true);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public int getNavigationBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public void handleDownloadView() {
        try {
            LogUtil.m71801d(TAG, "handleDownloadView: interactionType=" + this.isDownloadType);
            if (this.isDownloadType) {
                TextView textView = (TextView) findViewById(C15841R.id.ms_download_layer_textview);
                textView.setVisibility(0);
                DownloadView.bindClickableDownloadInfo(textView, this.downloadBean);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        initView();
        super.onConfigurationChanged(configuration);
    }

    @Override // com.meishu.sdk.core.safe.SafeActivity
    public void safeOnCreate(Bundle bundle) {
        super.safeOnCreate(bundle);
        setContentView(C15841R.layout.ms_activity_sdk_interstitial);
        try {
            getWindow().getDecorView().setSystemUiVisibility(1792);
            getWindow().setNavigationBarColor(0);
            getWindow().setStatusBarColor(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        Intent intent = getIntent();
        this.isVideoAutoPlay = intent.getBooleanExtra("isVideoAutoPlay", true);
        this.isClickToClose = intent.getBooleanExtra("isClickToClose", false);
        this.act_type = intent.getIntExtra("act_type", 2);
        this.layout_type = intent.getIntExtra("layout_type", 1);
        this.layout_width = intent.getIntExtra("layout_width", 0);
        this.layout_height = intent.getIntExtra("layout_height", 0);
        this.rootView = (RelativeLayout) findViewById(C15841R.id.ms_activity_sdk_interstitial_rootView);
        this.view = View.inflate(this, C15841R.layout.ms_layout_sdk_interstitial_1, null);
        if (this.layout_type == 2) {
            this.view = View.inflate(this, C15841R.layout.ms_layout_sdk_interstitial_2, null);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.rootView.addView(this.view, layoutParams);
        initView();
    }

    @Override // com.meishu.sdk.core.safe.SafeActivity
    public void safeOnDestroy() {
        super.safeOnDestroy();
        sdkAd = null;
        adWrapper = null;
        msAd = null;
        adListener = null;
        ShakeUtil.getInstance().m72282a(this.shakeId);
    }

    @Override // com.meishu.sdk.core.safe.SafeActivity
    public void safeOnPause() {
        super.safeOnPause();
        if (this.isShake) {
            ShakeUtil.getInstance().m72293e();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeActivity
    public void safeOnResume() {
        super.safeOnResume();
        if (this.isShake) {
            ShakeUtil.getInstance().m72294f();
        }
    }
}
