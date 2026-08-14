package com.kwad.components.p890ad.nativead;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.liveEnd.AdLiveEndCommonResultData;
import com.kwad.components.core.liveEnd.C13768a;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14050aq;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14061ba;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14065be;
import com.kwad.components.core.webview.jshandler.C14076g;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveMessageListener;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveShopListener;
import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener;
import com.kwad.components.offline.api.core.adlive.model.AdLiveMessageInfo;
import com.kwad.components.offline.api.core.adlive.model.AdLiveShopInfo;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d;
import com.kwad.components.p890ad.p930j.C13216c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.internal.api.NativeAdExtraDataImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13241e extends KSRelativeLayout implements InterfaceC15067c {

    /* JADX INFO: renamed from: cA */
    private boolean f56403cA;

    /* JADX INFO: renamed from: cM */
    private OfflineOnAudioConflictListener f56404cM;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f56405cv;

    /* JADX INFO: renamed from: ey */
    private final AdLivePlayStateListener f56406ey;

    /* JADX INFO: renamed from: fH */
    private IAdLiveOfflineView f56407fH;

    /* JADX INFO: renamed from: fI */
    private InterfaceC13780a f56408fI;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f56409fU;

    /* JADX INFO: renamed from: fh */
    private C14013a f56410fh;

    /* JADX INFO: renamed from: fi */
    private C15229b f56411fi;

    /* JADX INFO: renamed from: fj */
    private int f56412fj;

    /* JADX INFO: renamed from: fo */
    private C14052as.b f56413fo;

    /* JADX INFO: renamed from: fx */
    private C14205c f56414fx;

    /* JADX INFO: renamed from: iX */
    private C14065be f56415iX;

    /* JADX INFO: renamed from: iY */
    private C14059az f56416iY;

    /* JADX INFO: renamed from: iZ */
    private WebCardRegisterLiveMessageListener f56417iZ;

    /* JADX INFO: renamed from: ij */
    private KSRelativeLayout f56418ij;

    /* JADX INFO: renamed from: ir */
    public IAdLivePlayModule f56419ir;

    /* JADX INFO: renamed from: ja */
    private WebCardRegisterLiveShopListener f56420ja;

    /* JADX INFO: renamed from: je */
    private C14061ba.b f56421je;

    /* JADX INFO: renamed from: jf */
    private C14061ba.a f56422jf;

    /* JADX INFO: renamed from: js */
    private IAdLiveEndRequest f56423js;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private C13609d mApkDownloadHelper;
    private Context mContext;
    private boolean mIsAudioEnable;
    private final AbstractC15096l<C13768a, AdLiveEndCommonResultData> mNetworking;

    /* JADX INFO: renamed from: pD */
    private DialogInterfaceOnDismissListenerC13239d.a f56424pD;

    /* JADX INFO: renamed from: pP */
    private ImageView f56425pP;

    /* JADX INFO: renamed from: pQ */
    private RelativeLayout f56426pQ;

    /* JADX INFO: renamed from: pR */
    private AdBasePvFrameLayout f56427pR;

    /* JADX INFO: renamed from: pS */
    private KSAdVideoPlayConfigImpl f56428pS;

    /* JADX INFO: renamed from: pv */
    private KsNativeAd.VideoPlayListener f56429pv;

    /* JADX INFO: renamed from: px */
    private int f56430px;

    /* JADX INFO: renamed from: py */
    private int f56431py;

    public C13241e(@NonNull Context context) {
        super(context);
        this.f56430px = 0;
        this.f56431py = 0;
        this.f56413fo = new C14052as.b() { // from class: com.kwad.components.ad.nativead.e.10
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                C13241e.this.f56412fj = aVar.status;
                if (C13241e.this.f56412fj != 1) {
                    C13241e.this.mAdWebView.setVisibility(8);
                } else {
                    C13241e.this.mAdWebView.setVisibility(0);
                }
            }
        };
        this.mNetworking = new AbstractC15096l<C13768a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.nativead.e.12
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean isPostByJson() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m60845w(str);
            }

            @NonNull
            /* JADX INFO: renamed from: w */
            private static AdLiveEndCommonResultData m60845w(String str) {
                AdLiveEndCommonResultData adLiveEndCommonResultData = new AdLiveEndCommonResultData();
                adLiveEndCommonResultData.parseJson(new JSONObject(str));
                return adLiveEndCommonResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: cS, reason: merged with bridge method [inline-methods] */
            public C13768a createRequest() {
                return new C13768a(C13241e.this.f56423js);
            }
        };
        this.f56406ey = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.nativead.e.2
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                C13241e.this.m60817c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                if (C13241e.this.f56429pv != null) {
                    C13241e.this.f56429pv.onVideoPlayComplete();
                }
                String strM68884bn = C15132a.m68884bn(C13241e.this.mAdInfo);
                if (TextUtils.isEmpty(strM68884bn)) {
                    return;
                }
                InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
                if (interfaceC13780a != null) {
                    C13241e.this.f56423js = interfaceC13780a.getAdLiveEndRequest(strM68884bn);
                }
                C13241e.this.mNetworking.request(new AbstractC15099o<C13768a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.nativead.e.2.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onStartRequest(@NonNull C13768a c13768a) {
                        super.onStartRequest(c13768a);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(@NonNull C13768a c13768a, @NonNull AdLiveEndCommonResultData adLiveEndCommonResultData) {
                        super.onSuccess(c13768a, adLiveEndCommonResultData);
                        C14061ba.a aVar = new C14061ba.a();
                        aVar.status = 9;
                        aVar.totalWatchingDuration = adLiveEndCommonResultData.totalWatchingDuration;
                        aVar.watchingUserCount = adLiveEndCommonResultData.watchingUserCount;
                        aVar.displayWatchingUserCount = adLiveEndCommonResultData.displayWatchingUserCount;
                        aVar.likeUserCount = adLiveEndCommonResultData.likeUserCount;
                        aVar.displayLikeUserCount = adLiveEndCommonResultData.displayLikeUserCount;
                        aVar.liveDuration = adLiveEndCommonResultData.liveDuration;
                        if (C13241e.this.f56421je != null) {
                            C13241e.this.f56421je.m65098a(aVar);
                        } else {
                            C13241e.this.f56422jf = aVar;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onError(@NonNull C13768a c13768a, int i, String str) {
                        super.onError(c13768a, i, str);
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                C13767a.m63956tm().m63957a(C13241e.this.getCurrentVoiceItem());
                C13241e c13241e = C13241e.this;
                c13241e.f56419ir.setAudioEnabled(c13241e.m60831h(c13241e.mIsAudioEnable), false);
                if (C13241e.this.f56429pv != null) {
                    C13241e.this.f56429pv.onVideoPlayStart();
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                C13767a.m63956tm().m63957a(C13241e.this.getCurrentVoiceItem());
                C13241e c13241e = C13241e.this;
                c13241e.f56419ir.setAudioEnabled(c13241e.m60831h(c13241e.mIsAudioEnable), false);
                try {
                    C13241e.this.f56429pv.onVideoPlayResume();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayPause() {
                super.onLivePlayPause();
                try {
                    C13241e.this.f56429pv.onVideoPlayPause();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePrepared() {
                super.onLivePrepared();
                C13767a.m63956tm().m63957a(C13241e.this.getCurrentVoiceItem());
                try {
                    C13241e.this.f56429pv.onVideoPlayReady();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
                IAdLivePlayModule iAdLivePlayModule = C13241e.this.f56419ir;
                if (iAdLivePlayModule != null) {
                    iAdLivePlayModule.setAudioEnabled(false, false);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayCompleted() {
                super.onLivePlayCompleted();
                if (C13241e.this.f56429pv != null) {
                    C13241e.this.f56429pv.onVideoPlayComplete();
                }
            }
        };
        this.f56404cM = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.nativead.e.3
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                IAdLivePlayModule iAdLivePlayModule = C13241e.this.f56419ir;
                if (iAdLivePlayModule != null) {
                    iAdLivePlayModule.setAudioEnabled(false, false);
                }
            }
        };
        initView();
    }

    private void initView() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_native_live_layout, this);
        AdBasePvFrameLayout adBasePvFrameLayout = (AdBasePvFrameLayout) findViewById(C14385R.id.ksad_root_container);
        this.f56427pR = adBasePvFrameLayout;
        this.f56425pP = (ImageView) adBasePvFrameLayout.findViewById(C14385R.id.ksad_live_bg_img);
        this.f56418ij = (KSRelativeLayout) this.f56427pR.findViewById(C14385R.id.ksad_live_container);
        this.f56426pQ = (RelativeLayout) this.f56427pR.findViewById(C14385R.id.ksad_live_video_container);
        KsAdWebView ksAdWebView = (KsAdWebView) this.f56427pR.findViewById(C14385R.id.ksad_web_card_webView);
        this.mAdWebView = ksAdWebView;
        ksAdWebView.setBackgroundColor(0);
        this.f56408fI = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
    }

    public final void setInnerAdInteractionListener(DialogInterfaceOnDismissListenerC13239d.a aVar) {
        this.f56424pD = aVar;
    }

    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.f56429pv = videoPlayListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m60841a(Context context, AdTemplate adTemplate, @Nullable C13609d c13609d, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.mContext = context;
        this.f56428pS = kSAdVideoPlayConfigImpl;
        this.mApkDownloadHelper = c13609d;
        this.f56405cv = C15132a.m68892bv(adInfoM69168eO);
        this.f56414fx = new C13244g(getParent() == null ? this : (View) getParent());
        if (this.f56428pS.getVideoSoundValue() != 0) {
            this.mIsAudioEnable = this.f56428pS.isVideoSoundEnable();
        } else {
            this.mIsAudioEnable = C15132a.m68934ch(this.mAdInfo);
        }
        m60828fw();
        m60826fA();
    }

    /* JADX INFO: renamed from: fw */
    private void m60828fw() {
        try {
            NativeAdExtraDataImpl nativeAdExtraDataImpl = this.mAdTemplate.mAdScene.nativeAdExtraData;
            this.f56430px = nativeAdExtraDataImpl.showLiveStatus;
            this.f56431py = nativeAdExtraDataImpl.showLiveStyle;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: fA */
    private void m60826fA() {
        this.mAdWebView.setVisibility(8);
        m60813bi();
        if (m60821cN()) {
            this.mAdWebView.reload();
        } else {
            m60814bj();
        }
    }

    /* JADX INFO: renamed from: bj */
    private void m60814bj() {
        if (C15133b.m69010dH(this.mAdTemplate)) {
            m60827fB();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: fB */
    private void m60827fB() {
        m60815bl();
        this.mAdWebView.setClientConfig(this.mAdWebView.getClientConfig().m69495fo(this.mAdTemplate));
        C14013a c14013a = new C14013a(this.mAdWebView);
        this.f56410fh = c14013a;
        m60810a(c14013a);
        this.mAdWebView.addJavascriptInterface(this.f56410fh, "KwaiAd");
        this.mAdWebView.loadUrl(C15133b.m69068dv(this.mAdTemplate));
    }

    /* JADX INFO: renamed from: bi */
    private void m60813bi() {
        C15229b c15229b = new C15229b();
        this.f56411fi = c15229b;
        c15229b.setAdTemplate(this.mAdTemplate);
        C15229b c15229b2 = this.f56411fi;
        c15229b2.mScreenOrientation = 0;
        c15229b2.bbV = null;
        c15229b2.adW = this.f56427pR;
        c15229b2.ade = this.mAdWebView;
        c15229b2.mReportExtData = null;
        c15229b2.bbX = false;
    }

    /* JADX INFO: renamed from: bl */
    private void m60815bl() {
        C14013a c14013a = this.f56410fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f56410fh = null;
        }
    }

    /* JADX INFO: renamed from: cN */
    private boolean m60821cN() {
        return this.f56412fj == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cA */
    public IAdLivePlayModule m60819cA() {
        m60820cB();
        IAdLiveOfflineView iAdLiveOfflineViewM60546a = C13216c.m60546a(this.f56408fI, this.mContext, 3);
        this.f56407fH = iAdLiveOfflineViewM60546a;
        if (iAdLiveOfflineViewM60546a == null) {
            return null;
        }
        IAdLivePlayModule adLivePlayModule = this.f56408fI.getAdLivePlayModule(iAdLiveOfflineViewM60546a, ServiceProvider.getSDKConfig().appId, String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
        adLivePlayModule.setAudioEnabled(m60831h(this.mIsAudioEnable), false);
        adLivePlayModule.registerAdLivePlayStateListener(this.f56406ey);
        final View view = this.f56407fH.getView();
        this.f56426pQ.removeAllViews();
        this.f56426pQ.addView(view);
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.nativead.e.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13241e.this.m60818c(view);
            }
        });
        m60822cO();
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f56404cM);
        }
        return adLivePlayModule;
    }

    /* JADX INFO: renamed from: cB */
    private void m60820cB() {
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f56425pP.setImageDrawable(null);
            KSImageLoader.loadImage(this.f56425pP, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.nativead.e.5
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
            this.f56425pP.setVisibility(0);
            return;
        }
        this.f56425pP.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60818c(View view) {
        int width = this.f56418ij.getWidth();
        int height = this.f56418ij.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (height * 0.5625f), height);
        layoutParams.addRule(13, -1);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: cO */
    private void m60822cO() {
        this.f56407fH.registerLiveMessageListener(new AdLiveMessageListener() { // from class: com.kwad.components.ad.nativead.e.6
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener
            public final void handleAdLiveMessage(List<AdLiveMessageInfo> list) {
                if (C13241e.this.f56417iZ != null) {
                    C13241e.this.f56417iZ.m65004u(list);
                }
            }
        });
        this.f56407fH.registerLiveShopListener(new AdLiveShopListener() { // from class: com.kwad.components.ad.nativead.e.7
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener
            public final void handleAdLiveShop(AdLiveShopInfo adLiveShopInfo) {
                if (C13241e.this.f56420ja != null) {
                    C13241e.this.f56420ja.m65005a(adLiveShopInfo);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m60810a(C14013a c14013a) {
        this.f56415iX = new C14065be();
        C14059az c14059az = new C14059az();
        this.f56416iY = c14059az;
        c14013a.m64923a(c14059az);
        c14013a.m64923a(new C14036ac(this.f56411fi, this.mApkDownloadHelper, getClickListener(), (byte) 0));
        c14013a.m64923a(new C14095z(this.f56411fi, this.mApkDownloadHelper, getClickListener()));
        c14013a.m64923a(new C14110f());
        c14013a.m64923a(new C14039af(this.f56411fi));
        c14013a.m64923a(new C14042ai(this.f56411fi));
        c14013a.m64923a(new C14038ae(this.f56411fi));
        c14013a.m64923a(new C14052as(this.f56413fo, C15133b.m69065ds(this.mAdTemplate)));
        c14013a.m64923a(new C14063bc(this.f56411fi, this.mApkDownloadHelper));
        c14013a.m64923a(new C14046am(this.f56411fi));
        c14013a.m64924b(new C14084o(this.f56411fi));
        c14013a.m64924b(new C14083n(this.f56411fi));
        c14013a.m64923a(this.f56415iX);
        c14013a.m64923a(new C14050aq(getOpenNewPageListener()));
        c14013a.m64923a(new C14076g(this.f56430px, this.f56431py));
        this.f56420ja = new WebCardRegisterLiveShopListener();
        this.f56417iZ = new WebCardRegisterLiveMessageListener();
        c14013a.m64923a(this.f56420ja);
        c14013a.m64923a(this.f56417iZ);
        c14013a.m64923a(new C14061ba(getRegisterLiveListener()));
    }

    private C14061ba.c getRegisterLiveListener() {
        return new C14061ba.c() { // from class: com.kwad.components.ad.nativead.e.8
            @Override // com.kwad.components.core.webview.jshandler.C14061ba.c
            /* JADX INFO: renamed from: a */
            public final void mo59860a(C14061ba.b bVar) {
                C13241e.this.f56421je = bVar;
                if (C13241e.this.f56422jf != null) {
                    C13241e.this.f56421je.m65098a(C13241e.this.f56422jf);
                    C13241e.this.f56422jf = null;
                }
            }
        };
    }

    private C14050aq.a getOpenNewPageListener() {
        return new C14050aq.a() { // from class: com.kwad.components.ad.nativead.e.9
            @Override // com.kwad.components.core.webview.jshandler.C14050aq.a
            /* JADX INFO: renamed from: a */
            public final void mo59866a(C14015b c14015b) {
                AdWebViewActivityProxy.launch(C13241e.this.mContext, new AdWebViewActivityProxy.C13832a.a().m64179aY(c14015b.title).m64180aZ(c14015b.url).m64178aY(C13241e.this.mAdTemplate).m64184ua());
            }
        };
    }

    @NonNull
    private InterfaceC15249a getClickListener() {
        return new InterfaceC15249a() { // from class: com.kwad.components.ad.nativead.e.11
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                String str;
                int i = c15252a.ara;
                if (c15252a.f59664QK) {
                    i = c15252a.aqY ? 1 : 2;
                }
                boolean zM68879bi = C15132a.m68879bi(C13241e.this.mAdInfo);
                C15255d c15255d = c15252a.arb;
                if (c15255d != null && !TextUtils.isEmpty(c15255d.f59669QY)) {
                    str = c15252a.arb.f59669QY;
                } else {
                    str = "";
                }
                C13606a.a aVarM63225aw = new C13606a.a(C13241e.this.getContext()).m63206aJ(C13241e.this.mAdTemplate).m63229b(C13241e.this.mApkDownloadHelper).m63221as(false).m63210aN(i).m63227ay(c15252a.f59664QK).m63225aw(zM68879bi);
                IAdLivePlayModule iAdLivePlayModule = C13241e.this.f56419ir;
                C13606a.m63178a(aVarM63225aw.m63198D(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).m63218aq(str).m63223au(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.e.11.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        if (C13241e.this.f56424pD != null) {
                            C13241e.this.f56424pD.mo60776l(C13241e.this.mAdWebView);
                        }
                    }
                }));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m60831h(boolean z) {
        if (!z) {
            return false;
        }
        if (this.f56409fU != null) {
            C13767a.m63956tm();
            if (!C13767a.m63955b(this.f56409fU)) {
                return false;
            }
        }
        if (!C14969e.m68219hO()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f56403cA) {
            this.f56403cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f56403cA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60817c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f56405cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f56405cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    @Override // com.kwad.sdk.widget.KSRelativeLayout
    /* JADX INFO: renamed from: ae */
    public final void mo60842ae() {
        super.mo60842ae();
        this.f56414fx.m65462Aa();
        this.f56414fx.mo65466a(this);
    }

    @Override // com.kwad.sdk.widget.KSRelativeLayout
    /* JADX INFO: renamed from: af */
    public final void mo60843af() {
        super.mo60843af();
        this.f56414fx.m65462Aa();
        this.f56414fx.mo65467b(this);
        IAdLivePlayModule iAdLivePlayModule = this.f56419ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onDestroy();
            this.f56419ir = null;
        }
        C13767a.m63956tm().m63958c(this.f56409fU);
        this.f56422jf = null;
        this.f56421je = null;
        IAdLiveOfflineView iAdLiveOfflineView = this.f56407fH;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.f56407fH = null;
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C13767a.m63956tm().m63957a(getCurrentVoiceItem());
        IAdLivePlayModule iAdLivePlayModule = this.f56419ir;
        if (iAdLivePlayModule == null) {
            this.f56419ir = m60819cA();
        } else {
            iAdLivePlayModule.onResume();
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        IAdLivePlayModule iAdLivePlayModule = this.f56419ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onPause();
        }
        C13767a.m63956tm().m63958c(this.f56409fU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f56409fU == null) {
            this.f56409fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.nativead.e.4
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                    C13241e c13241e = C13241e.this;
                    if (c13241e.f56419ir == null) {
                        c13241e.f56419ir = c13241e.m60819cA();
                    }
                    C13241e c13241e2 = C13241e.this;
                    IAdLivePlayModule iAdLivePlayModule = c13241e2.f56419ir;
                    if (iAdLivePlayModule != null) {
                        iAdLivePlayModule.setAudioEnabled(c13241e2.m60831h(c13241e2.mIsAudioEnable), false);
                    }
                }
            });
        }
        return this.f56409fU;
    }
}
