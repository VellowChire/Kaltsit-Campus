package com.kwad.components.core.page;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p1037t.C13960c;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.p1025d.C13865e;
import com.kwad.components.core.page.p1025d.C13866f;
import com.kwad.components.core.page.p1025d.C13867g;
import com.kwad.components.core.page.p1027e.C13869a;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.api.proxy.app.KsFullScreenLandScapeVideoActivity;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.page.widget.RoundAngleImageView;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.DownloadProgressBar;
import com.kwad.sdk.widget.KSLinearLayout;
import com.kwad.sdk.widget.KSRelativeLayout;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Keep
public class DownloadLandPageActivity extends AbstractC13774b<C13865e> {
    private static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_NEED_CLOSE_REWARD = "key_close_reward";
    private static final String TAG = "DownloadLandPageActivity";
    public static boolean showingAdWebViewLandPage = false;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private ImageView mBackIcon;
    private ImageView mCloseIcon;
    private DetailVideoView mDetailVideoView;
    private boolean mIsRewardLandPage;
    private KSRelativeLayout mKsadVideoContainer;
    private C13869a mPlayModule;
    private ImageView mVideoBlurBg;
    private ImageView mVideoCover;
    private InterfaceC14011l mVideoPlayStateListener;

    public static void launch(@NonNull Context context, @NonNull AdTemplate adTemplate, boolean z) {
        Class cls = C15564as.m71004VM() ? AdWebViewActivity.class : KsFullScreenLandScapeVideoActivity.class;
        C15534c.putComponentProxy(cls, DownloadLandPageActivity.class);
        Intent intent = new Intent(context, (Class<?>) cls);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adTemplate.createAdResultData()));
        intent.putExtra(KEY_NEED_CLOSE_REWARD, z);
        context.startActivity(intent);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        try {
            this.mAdTemplate = C13579f.m63023oU().m63025d(getIntent().getIntExtra("key_ad_result_cache_idx", 0), true).getFirstAdTemplate();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        return this.mAdTemplate != null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        if (C15564as.m71004VM()) {
            return C14385R.layout.ksad_activity_ad_land_page;
        }
        return C14385R.layout.ksad_activity_land_page_horizontal;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        showingAdWebViewLandPage = true;
        this.mIsRewardLandPage = getIntent().getBooleanExtra(KEY_NEED_CLOSE_REWARD, false);
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        KSRelativeLayout kSRelativeLayout = (KSRelativeLayout) findViewById(C14385R.id.ksad_root_container);
        this.mKsadVideoContainer = (KSRelativeLayout) findViewById(C14385R.id.ksad_video_container);
        DetailVideoView detailVideoView = (DetailVideoView) kSRelativeLayout.findViewById(C14385R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.m64787g(true, C14969e.m68199Ky());
        this.mVideoBlurBg = (ImageView) kSRelativeLayout.findViewById(C14385R.id.ksad_video_blur_bg);
        this.mBackIcon = (ImageView) kSRelativeLayout.findViewById(C14385R.id.ksad_back_icon);
        this.mCloseIcon = (ImageView) kSRelativeLayout.findViewById(C14385R.id.ksad_right_close);
        this.mVideoCover = (ImageView) kSRelativeLayout.findViewById(C14385R.id.ksad_video_cover);
        if (this.mAdTemplate.adInfoList.size() > 0) {
            loadBlurImage(C15132a.m68817aa(this.mAdTemplate.adInfoList.get(0)), this.mVideoBlurBg);
        }
        this.mBackIcon.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    C14552c.m67200t(DownloadLandPageActivity.this.mAdTemplate, 153);
                    DownloadLandPageActivity.this.finish();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        if (C15132a.m68879bi(C15136e.m69168eO(this.mAdTemplate))) {
            setVideoData();
        }
        if (this.mIsRewardLandPage) {
            handleCloseBtn();
        }
    }

    private void setVideoData() {
        ViewGroup.LayoutParams layoutParams = this.mKsadVideoContainer.getLayoutParams();
        if (C15564as.m71004VM()) {
            layoutParams.height = (C14445a.getScreenWidth(this.mContext) * 9) / 16;
            layoutParams.width = -1;
        } else {
            layoutParams.width = C14445a.getScreenWidth(this.mContext) / 2;
            layoutParams.height = -1;
        }
        this.mKsadVideoContainer.setLayoutParams(layoutParams);
        this.mKsadVideoContainer.setVisibility(0);
        KSImageLoader.loadImage(this.mVideoCover, C15132a.m68845bA(this.mAdInfo).getUrl(), this.mAdTemplate);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public C13865e onCreateCallerContext() {
        C13865e c13865e = new C13865e(this);
        AdTemplate adTemplate = this.mAdTemplate;
        c13865e.mAdTemplate = adTemplate;
        if (C15132a.m68879bi(C15136e.m69168eO(adTemplate))) {
            C13958a.m64675aO(this.mContext).m64678bd(true);
            C13869a c13869a = new C13869a(this.mAdTemplate, this.mDetailVideoView, new KsVideoPlayConfig.Builder().videoSoundEnable(true).build());
            this.mPlayModule = c13869a;
            c13865e.mPlayModule = c13869a;
            c13869a.m64307a(getVideoPlayStateListener());
            c13865e.abk.add(this.mPlayModule);
        }
        return c13865e;
    }

    private void loadBlurImage(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        imageView.setVisibility(0);
        KSImageLoader.loadImage(imageView, str, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.2
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                return true;
            }
        });
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        if (C15132a.m68879bi(C15136e.m69168eO(this.mAdTemplate))) {
            presenter.m70401a(new C13866f());
        }
        presenter.m70401a(new C13867g(getWebViewStateListener(), this.mIsRewardLandPage));
        return presenter;
    }

    @NonNull
    private C13867g.a getWebViewStateListener() {
        return new C13867g.a() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.3
            @Override // com.kwad.components.core.page.p1025d.C13867g.a
            /* JADX INFO: renamed from: bw */
            public final void mo64185bw(int i) {
                if (i != 1) {
                    DownloadLandPageActivity.this.initNativeLandPage();
                }
            }
        };
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return TAG;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            showingAdWebViewLandPage = false;
            C13609d c13609d = this.mApkDownloadHelper;
            if (c13609d != null) {
                c13609d.clear();
            }
            C13869a c13869a = this.mPlayModule;
            if (c13869a != null) {
                c13869a.release();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initNativeLandPage() {
        findViewById(C14385R.id.ksad_ad_land_page_native).setVisibility(0);
        ComplianceTextView complianceTextView = (ComplianceTextView) findViewById(C14385R.id.ksad_compliance_view);
        complianceTextView.setVisibility(0);
        complianceTextView.setAdTemplate(this.mAdTemplate);
        RoundAngleImageView roundAngleImageView = (RoundAngleImageView) findViewById(C14385R.id.ksad_ad_cover);
        TextView textView = (TextView) findViewById(C14385R.id.ksad_ad_title);
        TextView textView2 = (TextView) findViewById(C14385R.id.ksad_ad_info);
        KSLinearLayout kSLinearLayout = (KSLinearLayout) findViewById(C14385R.id.ksad_info_container);
        KsLogoView ksLogoView = (KsLogoView) findViewById(C14385R.id.ksad_land_page_logo);
        DownloadProgressBar downloadProgressBar = (DownloadProgressBar) findViewById(C14385R.id.ksad_web_download_progress);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        setAdTitle(textView, adInfoM69168eO);
        textView2.setText(adInfoM69168eO.adBaseInfo.adDescription);
        roundAngleImageView.setRadius(32.0f);
        if (!TextUtils.isEmpty(C15132a.m68948cv(adInfoM69168eO))) {
            KSImageLoader.loadImage(roundAngleImageView, C15132a.m68948cv(adInfoM69168eO), this.mAdTemplate);
        }
        setAdkDownload(downloadProgressBar, adInfoM69168eO);
        buildView(complianceTextView, kSLinearLayout, ksLogoView);
    }

    private void setAdTitle(TextView textView, AdInfo adInfo) {
        if (!TextUtils.isEmpty(adInfo.adBaseInfo.appName)) {
            textView.setText(adInfo.adBaseInfo.appName);
        } else {
            if (TextUtils.isEmpty(adInfo.advertiserInfo.rawUserName)) {
                return;
            }
            textView.setText(adInfo.advertiserInfo.rawUserName);
        }
    }

    private void buildView(ComplianceTextView complianceTextView, KSLinearLayout kSLinearLayout, KsLogoView ksLogoView) {
        if (C15132a.m68879bi(C15136e.m69168eO(this.mAdTemplate))) {
            return;
        }
        ((FrameLayout.LayoutParams) complianceTextView.getLayoutParams()).gravity = 80;
        if (!C15564as.m71004VM()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ksLogoView.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 0, C14445a.m66635a(this.mContext, 100.0f));
            ksLogoView.setLayoutParams(marginLayoutParams);
        }
        ksLogoView.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kSLinearLayout.getLayoutParams();
        layoutParams.gravity = 17;
        kSLinearLayout.setLayoutParams(layoutParams);
    }

    private void setAdkDownload(final DownloadProgressBar downloadProgressBar, final AdInfo adInfo) {
        if (C15132a.m68802aL(adInfo)) {
            this.mApkDownloadHelper = new C13609d(this.mAdTemplate, new AbstractC15004a() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.4
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    downloadProgressBar.setProgress(100.0f);
                    downloadProgressBar.setText(C15132a.m68801aK(adInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    downloadProgressBar.setProgress(i);
                    downloadProgressBar.setText(C15132a.m68987eF(i));
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    downloadProgressBar.setProgress(i);
                    downloadProgressBar.setText(C15132a.m68988eG(i));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    downloadProgressBar.setProgress(100.0f);
                    downloadProgressBar.setText(C15132a.m68907cK(DownloadLandPageActivity.this.mAdTemplate));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    downloadProgressBar.setProgress(100.0f);
                    downloadProgressBar.setText(C15132a.m68822af(adInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    downloadProgressBar.setProgress(100.0f);
                    downloadProgressBar.setText(C15132a.m68801aK(adInfo));
                }
            });
            downloadProgressBar.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C14552c.m67200t(DownloadLandPageActivity.this.mAdTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF);
                    DownloadLandPageActivity.this.mApkDownloadHelper.m63323v(new C13606a.a(DownloadLandPageActivity.this.getActivity()).m63221as(true).m63222at(false).m63206aJ(DownloadLandPageActivity.this.mAdTemplate).m63224av(false));
                    if (DownloadLandPageActivity.this.mIsRewardLandPage) {
                        C14552c.m67132a(DownloadLandPageActivity.this.mAdTemplate, new C14554b(), (JSONObject) null);
                    }
                }
            });
        }
    }

    private InterfaceC14011l getVideoPlayStateListener() {
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.6
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                DownloadLandPageActivity.this.mVideoCover.setVisibility(8);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                DownloadLandPageActivity.this.mVideoCover.setVisibility(0);
            }
        };
        this.mVideoPlayStateListener = c14012m;
        return c14012m;
    }

    private void handleCloseBtn() {
        long jM68833aq = C15132a.m68833aq(this.mAdInfo);
        if (jM68833aq == 0) {
            this.mCloseIcon.setVisibility(0);
        } else {
            this.mCloseIcon.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.7
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (DownloadLandPageActivity.this.getActivity() == null || DownloadLandPageActivity.this.getActivity().isFinishing()) {
                        return;
                    }
                    DownloadLandPageActivity.this.mCloseIcon.setVisibility(0);
                    DownloadLandPageActivity.this.mCloseIcon.setAlpha(0.0f);
                    DownloadLandPageActivity.this.mCloseIcon.animate().alpha(1.0f).setDuration(500L).start();
                }
            }, jM68833aq);
        }
        this.mCloseIcon.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.DownloadLandPageActivity.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    C13960c.m64684wG().m64687wH();
                    DownloadLandPageActivity.this.finish();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }
}
