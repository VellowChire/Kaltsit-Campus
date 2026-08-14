package com.kwad.components.p890ad.feed.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.liveEnd.AdLiveEndCommonResultData;
import com.kwad.components.core.liveEnd.C13768a;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.video.C14004e;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.webview.AbstractC14018c;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.C14017b;
import com.kwad.components.core.webview.jshandler.C14037ad;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.components.core.webview.jshandler.C14050aq;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14053at;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14061ba;
import com.kwad.components.core.webview.jshandler.C14062bb;
import com.kwad.components.core.webview.jshandler.C14065be;
import com.kwad.components.core.webview.jshandler.C14076g;
import com.kwad.components.core.webview.jshandler.C14077h;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveMessageListener;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveShopListener;
import com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler;
import com.kwad.components.core.webview.p1039a.C14015b;
import com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b;
import com.kwad.components.model.FeedType;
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
import com.kwad.components.p890ad.feed.C13108b;
import com.kwad.components.p890ad.feed.C13110d;
import com.kwad.components.p890ad.feed.C13112f;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.components.p890ad.feed.p909a.C13107b;
import com.kwad.components.p890ad.p930j.C13216c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.C15627o;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.kwad.sdk.widget.RatioFrameLayout;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.q */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13132q extends AbstractDialogInterfaceOnDismissListenerC14206b<AdResultData, AdTemplate> implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: jb */
    private static final HashMap<Long, Double> f55547jb = new HashMap<>(8);

    /* JADX INFO: renamed from: cA */
    private boolean f55548cA;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f55549cB;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f55550cK;

    /* JADX INFO: renamed from: cM */
    private OfflineOnAudioConflictListener f55551cM;

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f55552ce;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f55553cv;

    /* JADX INFO: renamed from: ey */
    private final AdLivePlayStateListener f55554ey;

    /* JADX INFO: renamed from: fH */
    private IAdLiveOfflineView f55555fH;

    /* JADX INFO: renamed from: fI */
    private InterfaceC13780a f55556fI;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f55557fU;

    /* JADX INFO: renamed from: fW */
    private View f55558fW;

    /* JADX INFO: renamed from: fj */
    private int f55559fj;

    /* JADX INFO: renamed from: hD */
    private C13110d.d f55560hD;

    /* JADX INFO: renamed from: hP */
    private long f55561hP;

    /* JADX INFO: renamed from: hQ */
    private float f55562hQ;

    /* JADX INFO: renamed from: hR */
    private float f55563hR;

    /* JADX INFO: renamed from: iT */
    private RatioFrameLayout f55564iT;

    /* JADX INFO: renamed from: iU */
    private double f55565iU;

    /* JADX INFO: renamed from: iV */
    private LinearLayout f55566iV;

    /* JADX INFO: renamed from: iW */
    private TextView f55567iW;

    /* JADX INFO: renamed from: iX */
    private C14065be f55568iX;

    /* JADX INFO: renamed from: iY */
    private C14059az f55569iY;

    /* JADX INFO: renamed from: iZ */
    private WebCardRegisterLiveMessageListener f55570iZ;

    /* JADX INFO: renamed from: ij */
    private KSRelativeLayout f55571ij;

    /* JADX INFO: renamed from: ik */
    private ImageView f55572ik;

    /* JADX INFO: renamed from: il */
    private C14004e f55573il;

    /* JADX INFO: renamed from: im */
    private C13119d f55574im;

    /* JADX INFO: renamed from: iq */
    private final ViewOnClickListenerC13995a.a f55575iq;

    /* JADX INFO: renamed from: ir */
    private IAdLivePlayModule f55576ir;

    /* JADX INFO: renamed from: is */
    private boolean f55577is;
    private boolean isNative;

    /* JADX INFO: renamed from: ja */
    private WebCardRegisterLiveShopListener f55578ja;

    /* JADX INFO: renamed from: jc */
    private boolean f55579jc;

    /* JADX INFO: renamed from: jd */
    private String f55580jd;

    /* JADX INFO: renamed from: je */
    private C14061ba.b f55581je;

    /* JADX INFO: renamed from: jf */
    private C14061ba.a f55582jf;

    /* JADX INFO: renamed from: jg */
    private AbstractDialogInterfaceOnDismissListenerC14206b f55583jg;

    /* JADX INFO: renamed from: jh */
    private boolean f55584jh;

    /* JADX INFO: renamed from: ji */
    private a f55585ji;

    /* JADX INFO: renamed from: jj */
    private ViewGroup.MarginLayoutParams f55586jj;

    /* JADX INFO: renamed from: jk */
    private Handler f55587jk;

    /* JADX INFO: renamed from: jl */
    private C13120e f55588jl;

    /* JADX INFO: renamed from: jm */
    private C14053at f55589jm;

    /* JADX INFO: renamed from: jn */
    private boolean f55590jn;

    /* JADX INFO: renamed from: jo */
    private boolean f55591jo;

    /* JADX INFO: renamed from: jp */
    private C14017b f55592jp;

    /* JADX INFO: renamed from: jq */
    private AbstractC14018c f55593jq;

    /* JADX INFO: renamed from: jr */
    private AbstractDialogInterfaceOnDismissListenerC14206b.a f55594jr;

    /* JADX INFO: renamed from: js */
    private IAdLiveEndRequest f55595js;
    private KsAdWebView mAdWebView;

    @Nullable
    private C13609d mApkDownloadHelper;
    private boolean mIsAudioEnable;
    private final AbstractC15096l<C13768a, AdLiveEndCommonResultData> mNetworking;
    private int mWidth;

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.q$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        void mo59552e(int i, String str);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final void setMargin(int i) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m59761a(ViewOnClickListenerC13132q viewOnClickListenerC13132q, C15252a c15252a) {
        return m59804b(c15252a);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m59762a(ViewOnClickListenerC13132q viewOnClickListenerC13132q, boolean z) {
        viewOnClickListenerC13132q.f55548cA = false;
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m59822d(ViewOnClickListenerC13132q viewOnClickListenerC13132q, boolean z) {
        viewOnClickListenerC13132q.f55590jn = true;
        return true;
    }

    public ViewOnClickListenerC13132q(@NonNull Context context) {
        super(context);
        this.f55559fj = -1;
        this.mIsAudioEnable = false;
        this.isNative = false;
        this.f55587jk = new Handler(Looper.getMainLooper());
        this.f55590jn = false;
        this.f55591jo = false;
        this.f55551cM = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.feed.widget.q.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                ViewOnClickListenerC13132q.m59762a(ViewOnClickListenerC13132q.this, false);
                if (ViewOnClickListenerC13132q.this.f55549cB != null) {
                    ViewOnClickListenerC13132q.this.f55549cB.setVideoSoundEnable(false);
                }
                if (ViewOnClickListenerC13132q.this.f55576ir != null) {
                    ViewOnClickListenerC13132q.this.f55576ir.setAudioEnabled(false, false);
                }
            }
        };
        this.f55593jq = new AnonymousClass12();
        this.f55594jr = new AbstractDialogInterfaceOnDismissListenerC14206b.a() { // from class: com.kwad.components.ad.feed.widget.q.14
            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdClicked() {
                if (ViewOnClickListenerC13132q.this.avs != null) {
                    ViewOnClickListenerC13132q.this.avs.onAdClicked();
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdShow() {
                if (ViewOnClickListenerC13132q.this.avs != null && ViewOnClickListenerC13132q.this.isNative) {
                    ViewOnClickListenerC13132q.this.avs.onAdShow();
                }
                if (ViewOnClickListenerC13132q.this.isNative) {
                    C14554b c14554b = new C14554b();
                    C14543a.a aVar = new C14543a.a();
                    FeedType feedTypeFromInt = FeedType.fromInt(ViewOnClickListenerC13132q.this.mAdTemplate.type, ViewOnClickListenerC13132q.this.mAdTemplate.defaultType);
                    if (feedTypeFromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        feedTypeFromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    aVar.templateId = String.valueOf(feedTypeFromInt.getType());
                    c14554b.m67223b(aVar);
                    c14554b.m67247z((int) Math.ceil(ViewOnClickListenerC13132q.this.f55565iU), ViewOnClickListenerC13132q.this.mWidth);
                    C13959b.m64682wF().m64683a(ViewOnClickListenerC13132q.this.mAdTemplate, null, c14554b);
                    C13115b.m59608i(ViewOnClickListenerC13132q.this.mAdTemplate, 1, 2);
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDislikeClicked() {
                if (ViewOnClickListenerC13132q.this.avs != null) {
                    ViewOnClickListenerC13132q.this.avs.onDislikeClicked();
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogShow() {
                if (ViewOnClickListenerC13132q.this.avs != null) {
                    ViewOnClickListenerC13132q.this.avs.onDownloadTipsDialogShow();
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogDismiss() {
                if (ViewOnClickListenerC13132q.this.avs != null) {
                    ViewOnClickListenerC13132q.this.avs.onDownloadTipsDialogDismiss();
                }
            }
        };
        this.mNetworking = new AbstractC15096l<C13768a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.feed.widget.q.16
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean isPostByJson() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m59862w(str);
            }

            @NonNull
            /* JADX INFO: renamed from: w */
            private static AdLiveEndCommonResultData m59862w(String str) {
                AdLiveEndCommonResultData adLiveEndCommonResultData = new AdLiveEndCommonResultData();
                adLiveEndCommonResultData.parseJson(new JSONObject(str));
                return adLiveEndCommonResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: cS, reason: merged with bridge method [inline-methods] */
            public C13768a createRequest() {
                return new C13768a(ViewOnClickListenerC13132q.this.f55595js);
            }
        };
        this.f55554ey = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.q.17
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePrepared() {
                super.onLivePrepared();
                ViewOnClickListenerC13132q.this.f55576ir.setAudioEnabled(false, false);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                ViewOnClickListenerC13132q.this.m59807c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                String strM68884bn = C15132a.m68884bn(ViewOnClickListenerC13132q.this.mAdInfo);
                if (TextUtils.isEmpty(strM68884bn)) {
                    return;
                }
                InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
                if (interfaceC13780a != null) {
                    ViewOnClickListenerC13132q.this.f55595js = interfaceC13780a.getAdLiveEndRequest(strM68884bn);
                }
                ViewOnClickListenerC13132q.this.mNetworking.request(new AbstractC15099o<C13768a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.feed.widget.q.17.1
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
                        if (ViewOnClickListenerC13132q.this.f55581je != null) {
                            ViewOnClickListenerC13132q.this.f55581je.m65098a(aVar);
                        } else {
                            ViewOnClickListenerC13132q.this.f55582jf = aVar;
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
                C13767a.m63956tm().m63957a(ViewOnClickListenerC13132q.this.getCurrentVoiceItem());
                super.onLivePlayStart();
                IAdLivePlayModule iAdLivePlayModule = ViewOnClickListenerC13132q.this.f55576ir;
                ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                iAdLivePlayModule.setAudioEnabled(viewOnClickListenerC13132q.m59827h(viewOnClickListenerC13132q.mIsAudioEnable), false);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                C13767a.m63956tm().m63957a(ViewOnClickListenerC13132q.this.getCurrentVoiceItem());
                super.onLivePlayResume();
                IAdLivePlayModule iAdLivePlayModule = ViewOnClickListenerC13132q.this.f55576ir;
                ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                iAdLivePlayModule.setAudioEnabled(viewOnClickListenerC13132q.m59827h(viewOnClickListenerC13132q.mIsAudioEnable), false);
            }
        };
        this.f55575iq = new ViewOnClickListenerC13995a.a() { // from class: com.kwad.components.ad.feed.widget.q.11
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.a
            /* JADX INFO: renamed from: a */
            public final void mo59670a(int i, C15557al.a aVar) {
                int i2;
                int i3 = 2;
                boolean z = false;
                if (i == 1) {
                    i2 = 13;
                } else if (i == 2) {
                    i2 = 82;
                } else if (i != 3) {
                    i2 = 108;
                } else {
                    i2 = 83;
                    i3 = 1;
                    z = true;
                }
                ViewOnClickListenerC13132q.this.m59815cM();
                C13606a.m63178a(new C13606a.a(ViewOnClickListenerC13132q.this.getContext()).m63206aJ(ViewOnClickListenerC13132q.this.mAdTemplate).m63229b(ViewOnClickListenerC13132q.this.mApkDownloadHelper).m63210aN(i3).m63221as(z).m63223au(true).m63209aM(i2).m63230d(aVar).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.q.11.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        ViewOnClickListenerC13132q.this.m65477zN();
                    }
                }));
            }
        };
    }

    public final void setWidth(int i) {
        if (i <= 0) {
            i = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        this.mWidth = i;
    }

    public final void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        C14004e c14004e;
        IAdLivePlayModule iAdLivePlayModule;
        this.f55552ce = ksAdVideoPlayConfig;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                boolean zIsVideoSoundEnable = kSAdVideoPlayConfigImpl.isVideoSoundEnable();
                this.mIsAudioEnable = zIsVideoSoundEnable;
                R r = this.mAdTemplate;
                if (r != 0) {
                    r.mIsAudioEnable = zIsVideoSoundEnable;
                }
                IAdLiveOfflineView iAdLiveOfflineView = this.f55555fH;
                if (iAdLiveOfflineView != null && iAdLiveOfflineView.getView() != null && (iAdLivePlayModule = this.f55576ir) != null) {
                    iAdLivePlayModule.setAudioEnabled(m59827h(this.mIsAudioEnable), false);
                } else {
                    TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f55549cB;
                    if (textureViewSurfaceTextureListenerC15175a != null) {
                        textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(m59827h(this.mIsAudioEnable));
                    }
                }
                if (this.mIsAudioEnable) {
                    C13958a.m64675aO(this.mContext).m64676a(this.f55551cM);
                }
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() == 0 || (c14004e = this.f55573il) == null) {
                return;
            }
            c14004e.setDataAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (!C14969e.m68183Ki() || !C15135d.m69152eD(this.mAdTemplate)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (C15133b.m68994cR(this.mAdTemplate) == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        m59801b(motionEvent);
        if ((action == 2 || action == 3) && this.mAdWebView != null && !this.isNative && Math.abs(motionEvent.getX() - this.f55562hQ) > 0.0f) {
            this.mAdWebView.requestDisallowInterceptTouchEvent(true);
            double dAbs = Math.abs(motionEvent.getX() - this.f55562hQ);
            double dAbs2 = Math.abs(motionEvent.getY() - this.f55563hR);
            if (Math.tan(r1.maxRange) * dAbs < dAbs2 || Math.tan(r1.minRange) * dAbs < dAbs2) {
                this.mAdWebView.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: b */
    private void m59801b(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return;
        }
        this.f55562hQ = motionEvent.getX();
        this.f55563hR = motionEvent.getY();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m59827h(boolean z) {
        if (!z) {
            return false;
        }
        if (this.f55557fU != null) {
            C13767a.m63956tm();
            if (!C13767a.m63955b(this.f55557fU)) {
                return false;
            }
        }
        if (!C14969e.m68219hO()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f55548cA) {
            this.f55548cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f55548cA;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_webview;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        C13115b.m59604co();
        this.f55564iT = (RatioFrameLayout) findViewById(C14385R.id.ksad_container);
        this.f55571ij = (KSRelativeLayout) findViewById(C14385R.id.ksad_feed_ad_video_container);
        this.f55566iV = (LinearLayout) findViewById(C14385R.id.ksad_video_immerse_text_container);
        this.f55567iW = (TextView) findViewById(C14385R.id.ksad_video_immerse_text);
        this.f55572ik = (ImageView) findViewById(C14385R.id.ksad_video_first_frame_container);
        this.f55558fW = findViewById(C14385R.id.ksad_live_end_bg_mantle);
    }

    /* JADX INFO: renamed from: t */
    private void m59840t(AdTemplate adTemplate) {
        if (this.f55591jo) {
            return;
        }
        if (C15132a.m68925cY(C15136e.m69168eO(adTemplate))) {
            this.mAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_web_bottom_card_webView);
        } else {
            this.mAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_web_default_bottom_card_webView);
        }
        this.f55591jo = true;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        m59840t(adTemplateM69145r);
        adTemplateM69145r.realShowType = 2;
        super.mo59628d(adResultData);
        if (this.f55579jc) {
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55583jg;
            if (abstractDialogInterfaceOnDismissListenerC14206b != null) {
                abstractDialogInterfaceOnDismissListenerC14206b.mo59628d(adResultData);
                AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b2 = this.f55583jg;
                if (abstractDialogInterfaceOnDismissListenerC14206b2 instanceof AbstractViewOnClickListenerC13118c) {
                    ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b2).m59667b(this.f55552ce);
                    return;
                }
                return;
            }
            return;
        }
        if (!C15133b.m69005dC(this.mAdTemplate)) {
            m59760a("0", 0, 1);
            return;
        }
        if (!m59816cN()) {
            m59844v(this.mAdTemplate);
        }
        try {
            String str = this.f55580jd;
            if (str == null || !str.equals(adTemplateM69145r.mOriginJString)) {
                if (m59816cN()) {
                    this.mAdWebView.reload();
                } else {
                    this.f55559fj = -2;
                    m59805bj();
                }
            }
        } catch (Throwable unused) {
            m59760a("0", 0, 2);
        }
        this.f55580jd = adTemplateM69145r.mOriginJString;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: cw */
    public final void mo59627cw() {
        super.mo59627cw();
        if (this.f55559fj == 1 || this.f55579jc) {
            return;
        }
        this.mAdWebView.stopLoading();
        this.mAdWebView.setVisibility(8);
        m59760a("0", 1, 3);
    }

    public final void setPreloadListener(a aVar) {
        a aVar2 = this.f55585ji;
        if (aVar2 != null) {
            aVar2.mo59552e(this.f55559fj == 1 ? 2 : 1, "");
        }
        this.f55585ji = aVar;
    }

    /* JADX INFO: renamed from: u */
    private static float m59841u(AdTemplate adTemplate) {
        int i = adTemplate.type;
        if (i == 1) {
            return 0.6013f;
        }
        return (i == 2 || i == 3) ? 0.283f : 0.968f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    private void m59844v(AdTemplate adTemplate) {
        C13609d c13609d = new C13609d(this.mAdTemplate);
        this.mApkDownloadHelper = c13609d;
        c13609d.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        if (f55547jb.get(Long.valueOf(this.mAdTemplate.posId)) != null) {
            this.f55564iT.setRatio(r5.floatValue());
        } else if (C15133b.m69004dB(this.mAdTemplate) > 0.0d) {
            this.f55564iT.setRatio(C15133b.m69004dB(this.mAdTemplate));
        } else if (this.f55564iT.getRatio() == 0.0d) {
            this.f55564iT.setRatio(m59841u(this.mAdTemplate));
        }
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        this.f55556fI = interfaceC13780a;
        if (interfaceC13780a != null && interfaceC13780a.mo63972tu() && C15132a.m68925cY(this.mAdInfo)) {
            this.f55577is = true;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    /* JADX INFO: renamed from: bj */
    private void m59805bj() {
        C14017b c14017b = this.f55592jp;
        if (c14017b != null) {
            c14017b.m64958kV();
        }
        this.mAdWebView.setVisibility(4);
        this.mAdWebView.setBackgroundColor(0);
        this.f55592jp = new C14017b();
        this.f55592jp.m64956a(new C14017b.a().m64967bi(this.mAdTemplate).m64969bu(C15133b.m69065ds(this.mAdTemplate)).m64971f(this.mAdWebView).m64974m(this.f55564iT).m64970f(this.mApkDownloadHelper).m64964a(this.f55593jq));
        this.mAdWebView.loadUrl(C15133b.m69065ds(this.mAdTemplate));
        R r = this.mAdTemplate;
        C13115b.m59595a(r, C15133b.m69065ds(r));
        m59813cK();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.q$12, reason: invalid class name */
    public class AnonymousClass12 extends AbstractC14018c {
        public AnonymousClass12() {
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59851a(C14013a c14013a, C15229b c15229b) {
            c15229b.bbX = false;
            c14013a.m64923a(new C14077h(ViewOnClickListenerC13132q.this.mAdTemplate.loadType));
            ViewOnClickListenerC13132q.this.f55568iX = new C14065be();
            c14013a.m64923a(ViewOnClickListenerC13132q.this.f55568iX);
            c14013a.m64923a(new C14050aq(ViewOnClickListenerC13132q.this.getOpenNewPageListener()));
            c14013a.m64923a(new WebCardVideoPositionHandler(new WebCardVideoPositionHandler.InterfaceC14026a() { // from class: com.kwad.components.ad.feed.widget.q.12.1
                @Override // com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler.InterfaceC14026a
                /* JADX INFO: renamed from: a */
                public final void mo59857a(WebCardVideoPositionHandler.VideoPosition videoPosition) {
                    if (ViewOnClickListenerC13132q.this.mAdInfo != null) {
                        if (C15132a.m68879bi(ViewOnClickListenerC13132q.this.mAdInfo) || ViewOnClickListenerC13132q.this.f55577is) {
                            ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                            viewOnClickListenerC13132q.f55586jj = (ViewGroup.MarginLayoutParams) viewOnClickListenerC13132q.f55571ij.getLayoutParams();
                            int iCeil = (int) Math.ceil(ViewOnClickListenerC13132q.this.f55565iU);
                            int i = ViewOnClickListenerC13132q.this.mWidth;
                            if (videoPosition.widthRation == 0.0d) {
                                videoPosition.widthRation = 0.9200000166893005d;
                                videoPosition.leftMarginRation = 0.03999999910593033d;
                            }
                            ViewOnClickListenerC13132q.this.f55586jj.topMargin = (int) (videoPosition.topMarginRation * ((double) iCeil));
                            double d = i;
                            ViewOnClickListenerC13132q.this.f55586jj.leftMargin = (int) (videoPosition.leftMarginRation * d);
                            ViewOnClickListenerC13132q.this.f55586jj.width = (int) (d * videoPosition.widthRation);
                            ViewOnClickListenerC13132q.this.f55586jj.height = (int) (((double) ViewOnClickListenerC13132q.this.f55586jj.width) * videoPosition.heightWidthRation);
                            ViewOnClickListenerC13132q.this.f55571ij.setRadius(videoPosition.borderRadius);
                            ViewOnClickListenerC13132q.this.f55571ij.setLayoutParams(ViewOnClickListenerC13132q.this.f55586jj);
                            ViewOnClickListenerC13132q.this.f55571ij.setVisibility(0);
                            if ((ViewOnClickListenerC13132q.this.f55552ce instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) ViewOnClickListenerC13132q.this.f55552ce).getVideoSoundValue() != 0) {
                                ViewOnClickListenerC13132q viewOnClickListenerC13132q2 = ViewOnClickListenerC13132q.this;
                                viewOnClickListenerC13132q2.mIsAudioEnable = viewOnClickListenerC13132q2.f55552ce.isVideoSoundEnable();
                            } else {
                                ViewOnClickListenerC13132q viewOnClickListenerC13132q3 = ViewOnClickListenerC13132q.this;
                                viewOnClickListenerC13132q3.mIsAudioEnable = C15132a.m68934ch(viewOnClickListenerC13132q3.mAdInfo);
                            }
                            ViewOnClickListenerC13132q.this.mAdTemplate.mIsAudioEnable = ViewOnClickListenerC13132q.this.mIsAudioEnable;
                            ViewOnClickListenerC13132q viewOnClickListenerC13132q4 = ViewOnClickListenerC13132q.this;
                            viewOnClickListenerC13132q4.f55553cv = C15132a.m68892bv(viewOnClickListenerC13132q4.mAdInfo);
                            if (ViewOnClickListenerC13132q.this.f55577is) {
                                if (ViewOnClickListenerC13132q.this.f55576ir != null) {
                                    IAdLivePlayModule iAdLivePlayModule = ViewOnClickListenerC13132q.this.f55576ir;
                                    ViewOnClickListenerC13132q viewOnClickListenerC13132q5 = ViewOnClickListenerC13132q.this;
                                    iAdLivePlayModule.setAudioEnabled(viewOnClickListenerC13132q5.m59827h(viewOnClickListenerC13132q5.mIsAudioEnable), false);
                                    return;
                                }
                                return;
                            }
                            ViewOnClickListenerC13132q viewOnClickListenerC13132q6 = ViewOnClickListenerC13132q.this;
                            viewOnClickListenerC13132q6.m59850b(viewOnClickListenerC13132q6.f55552ce);
                        }
                    }
                }
            }));
            c14013a.m64923a(new C14037ad(c15229b, new C14037ad.a() { // from class: com.kwad.components.ad.feed.widget.q.12.2
                @Override // com.kwad.components.core.webview.jshandler.C14037ad.a
                /* JADX INFO: renamed from: cQ */
                public final void mo59858cQ() {
                    ViewOnClickListenerC13132q.this.f55587jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.q.12.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            ViewOnClickListenerC13132q.this.m65478zO();
                        }
                    });
                }
            }));
            c14013a.m64923a(new C14062bb(new C14062bb.a() { // from class: com.kwad.components.ad.feed.widget.q.12.3
                @Override // com.kwad.components.core.webview.jshandler.C14062bb.a
                /* JADX INFO: renamed from: cR */
                public final void mo59859cR() {
                    ViewOnClickListenerC13132q.m59822d(ViewOnClickListenerC13132q.this, true);
                    ViewOnClickListenerC13132q.this.m59814cL();
                }
            }));
            ViewOnClickListenerC13132q.this.f55589jm = new C14053at();
            c14013a.m64923a(ViewOnClickListenerC13132q.this.f55589jm);
            if (ViewOnClickListenerC13132q.this.f55577is) {
                c14013a.m64923a(new C14076g(1, 1));
                ViewOnClickListenerC13132q.this.f55578ja = new WebCardRegisterLiveShopListener();
                ViewOnClickListenerC13132q.this.f55570iZ = new WebCardRegisterLiveMessageListener();
                c14013a.m64923a(ViewOnClickListenerC13132q.this.f55578ja);
                c14013a.m64923a(ViewOnClickListenerC13132q.this.f55570iZ);
                c14013a.m64923a(new C14061ba(ViewOnClickListenerC13132q.this.getRegisterLiveListener()));
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59854a(C14059az c14059az) {
            ViewOnClickListenerC13132q.this.f55569iY = c14059az;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onAdShow() {
            super.onAdShow();
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.q.12.4
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (ViewOnClickListenerC13132q.this.avs == null || ViewOnClickListenerC13132q.this.isNative) {
                        return;
                    }
                    ViewOnClickListenerC13132q.this.avs.onAdShow();
                    C13115b.m59608i(ViewOnClickListenerC13132q.this.mAdTemplate, 2, 2);
                }
            });
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59852a(C14045al.a aVar) {
            if (ViewOnClickListenerC13132q.this.isNative) {
                return;
            }
            ViewOnClickListenerC13132q.this.mAdWebView.setVisibility(0);
            if (ViewOnClickListenerC13132q.this.f55565iU == 0.0d) {
                ViewOnClickListenerC13132q.this.f55565iU = aVar.height;
                ViewOnClickListenerC13132q.this.f55564iT.setRatio((float) r0);
                ViewOnClickListenerC13132q.f55547jb.put(Long.valueOf(ViewOnClickListenerC13132q.this.mAdTemplate.posId), Double.valueOf(aVar.height / ViewOnClickListenerC13132q.this.mWidth));
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: b */
        public final void mo59856b(C14038ae.a aVar) {
            aVar.height = 0;
            aVar.width = ViewOnClickListenerC13132q.this.mWidth;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59855a(C15252a c15252a) {
            String str;
            ViewOnClickListenerC13132q.this.m59815cM();
            int i = c15252a.ara;
            if (c15252a.f59664QK) {
                i = c15252a.aqY ? 1 : 2;
            }
            boolean zM68879bi = C15132a.m68879bi(ViewOnClickListenerC13132q.this.mAdInfo);
            C15255d c15255d = c15252a.arb;
            if (c15255d != null && !TextUtils.isEmpty(c15255d.f59669QY)) {
                str = c15252a.arb.f59669QY;
            } else {
                str = "";
            }
            C13606a.m63178a(new C13606a.a(ViewOnClickListenerC13132q.this.getContext()).m63206aJ(ViewOnClickListenerC13132q.this.mAdTemplate).m63229b(ViewOnClickListenerC13132q.this.mApkDownloadHelper).m63221as(ViewOnClickListenerC13132q.m59761a(ViewOnClickListenerC13132q.this, c15252a)).m63210aN(i).m63209aM(c15252a.f59666nm).m63218aq(str).m63208aL(5).m63227ay(c15252a.f59664QK).m63225aw(zM68879bi).m63198D(ViewOnClickListenerC13132q.this.f55576ir == null ? 0L : ViewOnClickListenerC13132q.this.f55576ir.getPlayDuration()).m63223au(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.q.12.5
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    if (ViewOnClickListenerC13132q.this.avs != null) {
                        ViewOnClickListenerC13132q.this.avs.onAdClicked();
                    }
                }
            }));
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59853a(C14052as.a aVar) {
            if (ViewOnClickListenerC13132q.this.f55579jc) {
                return;
            }
            ViewOnClickListenerC13132q.this.f55559fj = aVar.status;
            if (ViewOnClickListenerC13132q.this.f55559fj != 1) {
                ViewOnClickListenerC13132q.this.m59760a("3", 3, 4);
                return;
            }
            ViewOnClickListenerC13132q.this.f55587jk.removeCallbacksAndMessages(null);
            if (ViewOnClickListenerC13132q.this.f55583jg != null) {
                ViewOnClickListenerC13132q.this.f55583jg.setVisibility(8);
            }
            ViewOnClickListenerC13132q.this.mAdWebView.setVisibility(0);
            C13823a.m64115vL().m64127bd(ViewOnClickListenerC13132q.this.mAdTemplate);
            if (ViewOnClickListenerC13132q.this.f55585ji != null) {
                ViewOnClickListenerC13132q.this.f55585ji.mo59552e(2, "");
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onReceivedHttpError(int i, String str, String str2) {
            ViewOnClickListenerC13132q.this.m59760a("1", 2, 5);
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onPageFinished() {
            C13115b.m59596a(ViewOnClickListenerC13132q.this.mAdTemplate, C15133b.m69065ds(ViewOnClickListenerC13132q.this.mAdTemplate), System.currentTimeMillis() - ViewOnClickListenerC13132q.this.mAdWebView.getLoadTime());
        }
    }

    /* JADX INFO: renamed from: cK */
    private void m59813cK() {
        this.f55587jk.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.q.13
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13132q.this.mAdWebView.stopLoading();
                ViewOnClickListenerC13132q.this.mAdWebView.setVisibility(8);
                ViewOnClickListenerC13132q.this.m59760a("0", 1, 6);
            }
        }, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m59760a(String str, int i, int i2) {
        int i3;
        C14994c.m68247d("FeedWebView", "handleWebViewError " + str);
        this.f55587jk.removeCallbacksAndMessages(null);
        if (this.f55579jc) {
            return;
        }
        this.f55579jc = true;
        if (this.mAdWebView != null) {
            R r = this.mAdTemplate;
            C13115b.m59597a(r, C15133b.m69065ds(r), System.currentTimeMillis() - this.mAdWebView.getLoadTime(), i);
        }
        C13823a c13823aM64115vL = C13823a.m64115vL();
        AdTemplate adTemplate = this.mAdTemplate;
        c13823aM64115vL.m64124b(adTemplate, C15133b.m69065ds(adTemplate), str);
        try {
            i3 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            C14994c.m68247d("FeedWebView", "handleWebViewError errorCode exception" + str);
            i3 = 0;
        }
        C13115b.m59586a(i3, C15132a.m68881bk(this.mAdInfo), this.mAdTemplate, i2);
        a aVar = this.f55585ji;
        if (aVar != null) {
            aVar.mo59552e(1, str);
        }
        this.f55585ji = null;
        if (this.f55583jg == null) {
            this.isNative = true;
            AbstractDialogInterfaceOnDismissListenerC14206b.m65473e(this);
            int iM68881bk = C15132a.m68881bk(this.mAdInfo);
            IAdLivePlayModule iAdLivePlayModule = this.f55576ir;
            if (iAdLivePlayModule != null) {
                iAdLivePlayModule.setAudioEnabled(false, false);
                this.f55576ir.onDestroy();
                this.f55576ir = null;
            }
            IAdLiveOfflineView iAdLiveOfflineView = this.f55555fH;
            if (iAdLiveOfflineView != null) {
                iAdLiveOfflineView.onDestroy();
                this.f55555fH = null;
            }
            Context context = this.mContext;
            R r2 = this.mAdTemplate;
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206bM59534a = C13108b.m59534a(context, FeedType.fromInt(r2.type, r2.defaultType), iM68881bk);
            this.f55583jg = abstractDialogInterfaceOnDismissListenerC14206bM59534a;
            if (abstractDialogInterfaceOnDismissListenerC14206bM59534a != null) {
                this.f55583jg.setMargin(C14445a.m66635a(this.mContext, 16.0f));
                this.f55564iT.removeAllViews();
                this.f55564iT.setRatio(0.0d);
                KsAdWebView ksAdWebView = this.mAdWebView;
                if (ksAdWebView != null) {
                    ksAdWebView.setVisibility(8);
                }
                this.f55571ij.setVisibility(8);
                this.f55583jg.setInnerAdInteractionListener(this.f55594jr);
                this.f55564iT.addView(this.f55583jg);
                this.f55583jg.mo59628d(this.mAdResultData);
                AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55583jg;
                if (abstractDialogInterfaceOnDismissListenerC14206b instanceof AbstractViewOnClickListenerC13118c) {
                    ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b).m59667b(this.f55552ce);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C14061ba.c getRegisterLiveListener() {
        return new C14061ba.c() { // from class: com.kwad.components.ad.feed.widget.q.15
            @Override // com.kwad.components.core.webview.jshandler.C14061ba.c
            /* JADX INFO: renamed from: a */
            public final void mo59860a(C14061ba.b bVar) {
                ViewOnClickListenerC13132q.this.f55581je = bVar;
                if (ViewOnClickListenerC13132q.this.f55582jf != null) {
                    ViewOnClickListenerC13132q.this.f55581je.m65098a(ViewOnClickListenerC13132q.this.f55582jf);
                    ViewOnClickListenerC13132q.this.f55582jf = null;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cL */
    public void m59814cL() {
        float fM69071dy = C15133b.m69071dy(this.mAdTemplate);
        this.f55560hD = new C13110d.d() { // from class: com.kwad.components.ad.feed.widget.q.18
            @Override // com.kwad.components.p890ad.feed.C13110d.d
            /* JADX INFO: renamed from: b */
            public final boolean mo59577b(final double d) {
                if (!C15609cb.m71322r(ViewOnClickListenerC13132q.this.f55564iT, (int) (C14969e.m68178Kd() * 100.0f)) || !ViewOnClickListenerC13132q.this.m65476fx()) {
                    return false;
                }
                C13606a.m63178a(new C13606a.a(ViewOnClickListenerC13132q.this.getContext()).m63206aJ(ViewOnClickListenerC13132q.this.mAdTemplate).m63229b(ViewOnClickListenerC13132q.this.mApkDownloadHelper).m63210aN(2).m63221as(false).m63223au(false).m63209aM(157).m63208aL(5).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.q.18.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        C14994c.m68247d("FeedWebView", "convertEnable End" + C15136e.m69178eY(ViewOnClickListenerC13132q.this.mAdTemplate));
                        C14554b c14554b = new C14554b();
                        c14554b.m67246j(d);
                        c14554b.m67225ec(157);
                        ViewOnClickListenerC13132q.this.m65475c(c14554b);
                    }
                }));
                return true;
            }
        };
        C13110d.m59562a(C15133b.m69012dI(this.mAdInfo), fM69071dy, this.mContext, this.f55560hD, C15133b.m69013dJ(this.mAdInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C14050aq.a getOpenNewPageListener() {
        return new C14050aq.a() { // from class: com.kwad.components.ad.feed.widget.q.19
            @Override // com.kwad.components.core.webview.jshandler.C14050aq.a
            /* JADX INFO: renamed from: a */
            public final void mo59866a(C14015b c14015b) {
                AdWebViewActivityProxy.launch(ViewOnClickListenerC13132q.this.mContext, new AdWebViewActivityProxy.C13832a.a().m64179aY(c14015b.title).m64180aZ(c14015b.url).m64175aQ(true).m64178aY(ViewOnClickListenerC13132q.this.mAdTemplate).m64184ua());
            }
        };
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: aa */
    public final void mo59849aa() {
        C14059az c14059az;
        AbstractDialogInterfaceOnDismissListenerC14206b.a aVar;
        if (!this.mAdTemplate.mPvReported && (aVar = this.avs) != null && this.isNative) {
            aVar.onAdShow();
            C13115b.m59608i(this.mAdTemplate, 1, 2);
        }
        if (this.isNative || (c14059az = this.f55569iY) == null) {
            return;
        }
        c14059az.m65093yy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cM */
    public void m59815cM() {
        if (this.f55584jh) {
            return;
        }
        this.f55584jh = true;
        C13115b.m59594a(this.mAdTemplate, 2, getStayTime());
    }

    /* JADX INFO: renamed from: cN */
    private boolean m59816cN() {
        return this.f55559fj == 1;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        super.mo59300bz();
        C13767a.m63956tm().m63957a(getCurrentVoiceItem());
        if (this.f55577is) {
            IAdLivePlayModule iAdLivePlayModule = this.f55576ir;
            if (iAdLivePlayModule == null) {
                this.f55576ir = m59811cA();
            } else {
                iAdLivePlayModule.onResume();
            }
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        super.mo59299bA();
        IAdLivePlayModule iAdLivePlayModule = this.f55576ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onPause();
        }
        C13767a.m63956tm().m63958c(this.f55557fU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f55557fU == null) {
            this.f55557fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.feed.widget.q.2
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                    if (ViewOnClickListenerC13132q.this.f55577is) {
                        if (ViewOnClickListenerC13132q.this.f55576ir == null) {
                            ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                            viewOnClickListenerC13132q.f55576ir = viewOnClickListenerC13132q.m59811cA();
                        }
                        IAdLivePlayModule iAdLivePlayModule = ViewOnClickListenerC13132q.this.f55576ir;
                        ViewOnClickListenerC13132q viewOnClickListenerC13132q2 = ViewOnClickListenerC13132q.this;
                        iAdLivePlayModule.setAudioEnabled(viewOnClickListenerC13132q2.m59827h(viewOnClickListenerC13132q2.mIsAudioEnable), false);
                        return;
                    }
                    if (ViewOnClickListenerC13132q.this.f55549cB != null) {
                        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = ViewOnClickListenerC13132q.this.f55549cB;
                        ViewOnClickListenerC13132q viewOnClickListenerC13132q3 = ViewOnClickListenerC13132q.this;
                        textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(viewOnClickListenerC13132q3.m59827h(viewOnClickListenerC13132q3.mIsAudioEnable));
                    }
                }
            });
        }
        return this.f55557fU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cA */
    public IAdLivePlayModule m59811cA() {
        m59812cB();
        IAdLiveOfflineView iAdLiveOfflineViewM60546a = C13216c.m60546a(this.f55556fI, this.mContext, 3);
        this.f55555fH = iAdLiveOfflineViewM60546a;
        if (iAdLiveOfflineViewM60546a == null) {
            return null;
        }
        IAdLivePlayModule adLivePlayModule = this.f55556fI.getAdLivePlayModule(iAdLiveOfflineViewM60546a, ServiceProvider.getSDKConfig().appId, String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
        adLivePlayModule.setAudioEnabled(m59827h(this.mIsAudioEnable), false);
        adLivePlayModule.registerAdLivePlayStateListener(this.f55554ey);
        final View view = this.f55555fH.getView();
        if (this.f55571ij.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.f55571ij;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.f55571ij.setTag(null);
        }
        this.f55571ij.addView(view);
        this.f55571ij.setTag(view);
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.q.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13132q.this.m59808c(view);
            }
        });
        m59817cO();
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f55551cM);
        }
        return adLivePlayModule;
    }

    /* JADX INFO: renamed from: cO */
    private void m59817cO() {
        this.f55555fH.registerLiveMessageListener(new AdLiveMessageListener() { // from class: com.kwad.components.ad.feed.widget.q.4
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener
            public final void handleAdLiveMessage(List<AdLiveMessageInfo> list) {
                if (ViewOnClickListenerC13132q.this.f55570iZ != null) {
                    ViewOnClickListenerC13132q.this.f55570iZ.m65004u(list);
                }
            }
        });
        this.f55555fH.registerLiveShopListener(new AdLiveShopListener() { // from class: com.kwad.components.ad.feed.widget.q.5
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener
            public final void handleAdLiveShop(AdLiveShopInfo adLiveShopInfo) {
                if (ViewOnClickListenerC13132q.this.f55578ja != null) {
                    ViewOnClickListenerC13132q.this.f55578ja.m65005a(adLiveShopInfo);
                }
            }
        });
    }

    /* JADX INFO: renamed from: cB */
    private void m59812cB() {
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        this.f55572ik.setVisibility(0);
        this.f55558fW.setVisibility(0);
        if (!TextUtils.isEmpty(url)) {
            this.f55572ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f55572ik, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.feed.widget.q.6
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
        } else {
            this.f55572ik.setImageResource(C14385R.drawable.ksad_ad_live_end);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59808c(View view) {
        int width = this.f55571ij.getWidth();
        int height = this.f55571ij.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (height * 0.5625f), height);
        layoutParams.addRule(13, -1);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m59850b(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        String strM69384fx;
        String url = C15132a.m68845bA(this.mAdInfo).getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.f55572ik.setImageDrawable(null);
            KSImageLoader.loadImage(this.f55572ik, url, this.mAdTemplate);
            this.f55572ik.setVisibility(0);
        } else {
            this.f55572ik.setVisibility(8);
        }
        TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = new TextureViewSurfaceTextureListenerC15175a(this.mContext);
        this.f55549cB = textureViewSurfaceTextureListenerC15175a;
        textureViewSurfaceTextureListenerC15175a.setTag(this.f55553cv);
        int iM68098Ga = C14969e.m68098Ga();
        String strM68775M = C15132a.m68775M(this.mAdInfo);
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        if (iM68098Ga < 0) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
            if (fileM68332cO == null || !fileM68332cO.exists()) {
                strM68775M = null;
            } else {
                strM69384fx = fileM68332cO.getAbsolutePath();
                strM68775M = strM69384fx;
            }
        } else if (iM68098Ga != 0) {
            C15197f c15197fM69351cm = C15190a.m69351cm(this.mContext);
            if (C14969e.m68136Jn()) {
                int iM68098Ga2 = C14969e.m68098Ga();
                if (!c15197fM69351cm.m69386fz(strM68775M)) {
                    if (c15197fM69351cm.m69382a(strM68775M, iM68098Ga2 * 1024, new C15072a.a(), null)) {
                        strM69384fx = c15197fM69351cm.m69384fx(strM68775M);
                    }
                } else {
                    strM69384fx = c15197fM69351cm.m69384fx(strM68775M);
                }
                strM68775M = strM69384fx;
            } else {
                strM68775M = c15197fM69351cm.m69384fx(strM68775M);
            }
        }
        if (TextUtils.isEmpty(strM68775M)) {
            return;
        }
        this.f55549cB.m69324a(new C14531b.a(this.mAdTemplate).m67017dQ(strM68775M).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67015b(new C14530a(this.mAdTemplate, System.currentTimeMillis())).m67013IG(), null);
        TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.ad.feed.widget.q.7
            @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC15171c mo59087a(C14531b c14531b) {
                if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                    return null;
                }
                C14006g c14006g = new C14006g(c14531b, ViewOnClickListenerC13132q.this.mAdTemplate);
                if (C14006g.isWaynePlayerReady()) {
                    return c14006g;
                }
                return null;
            }
        };
        this.f55550cK = aVar;
        this.f55549cB.setExternalPlayerListener(aVar);
        this.f55549cB.setVideoSoundEnable(m59827h(this.mIsAudioEnable));
        this.f55573il = new C14004e(this.mContext, this.mAdTemplate, this.f55549cB, ksAdVideoPlayConfig);
        this.f55561hP = SystemClock.elapsedRealtime();
        this.f55573il.setVideoPlayCallback(getVideoPlayCallback());
        this.f55573il.setAdClickListener(this.f55575iq);
        this.f55549cB.setController(this.f55573il);
        if (this.f55571ij.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.f55571ij;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.f55571ij.setTag(null);
        }
        this.f55571ij.addView(this.f55549cB, 1);
        this.f55571ij.setTag(this.f55549cB);
        this.f55571ij.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f55571ij, this);
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f55551cM);
        }
        int i = this.mAdTemplate.type;
        if (i == 1 || i == 19) {
            this.f55566iV.setVisibility(0);
            this.f55567iW.setVisibility(0);
            this.f55567iW.setText(C13112f.m59579p(this.mAdTemplate));
            new GestureDetectorOnGestureListenerC15649h(this.f55567iW, this);
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        if (view == this.f55571ij) {
            if (this.f55549cB.isIdle()) {
                C15627o.m71407fq(this.mAdTemplate);
                this.f55549cB.setKsPlayLogParam(C14530a.m67005cm(this.mAdTemplate));
                this.f55549cB.start();
                return;
            }
            m59759a(this.f55549cB, 100);
            return;
        }
        if (view == this.f55567iW) {
            m59759a(this.f55549cB, 25);
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (C15135d.m69152eD(this.mAdTemplate)) {
            if (view == this.f55571ij || view == this.f55567iW) {
                m59759a(this.f55549cB, 153);
            }
        }
    }

    private ViewOnClickListenerC13995a.b getVideoPlayCallback() {
        return new ViewOnClickListenerC13995a.b() { // from class: com.kwad.components.ad.feed.widget.q.8

            /* JADX INFO: renamed from: eV */
            private boolean f55625eV = false;

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
                ViewOnClickListenerC13132q.this.m59807c(j);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
                C13767a.m63956tm().m63957a(ViewOnClickListenerC13132q.this.getCurrentVoiceItem());
                C13115b.m59593a(ViewOnClickListenerC13132q.this.mAdTemplate, 1, 1, C15132a.m68775M(ViewOnClickListenerC13132q.this.mAdInfo), null, SystemClock.elapsedRealtime() - ViewOnClickListenerC13132q.this.f55561hP);
                C14552c.m67160ct(ViewOnClickListenerC13132q.this.mAdTemplate);
                ViewOnClickListenerC13132q.this.f55568iX.m65105cf(3);
                if (ViewOnClickListenerC13132q.this.f55574im != null && (ViewOnClickListenerC13132q.this.f55574im.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) ViewOnClickListenerC13132q.this.f55574im.getParent()).removeView(ViewOnClickListenerC13132q.this.f55574im);
                    ViewOnClickListenerC13132q.this.f55574im.m59685cF();
                    ViewOnClickListenerC13132q.this.f55574im = null;
                }
                if (ViewOnClickListenerC13132q.this.f55588jl == null && C15133b.m69069dw(ViewOnClickListenerC13132q.this.mAdTemplate) && ViewOnClickListenerC13132q.this.f55590jn) {
                    ViewOnClickListenerC13132q.this.f55588jl = new C13120e(ViewOnClickListenerC13132q.this.mContext);
                    ViewOnClickListenerC13132q.this.f55571ij.addView(ViewOnClickListenerC13132q.this.f55588jl, new FrameLayout.LayoutParams(-1, -1));
                    ViewOnClickListenerC13132q.this.f55588jl.setOnViewEventListener(new InterfaceC15645d() { // from class: com.kwad.components.ad.feed.widget.q.8.1
                        @Override // com.kwad.sdk.widget.InterfaceC15645d
                        /* JADX INFO: renamed from: a */
                        public final void mo59076a(View view) {
                            if (C15133b.m69070dx(ViewOnClickListenerC13132q.this.mAdTemplate)) {
                                return;
                            }
                            ViewOnClickListenerC13132q.this.m59728P(158);
                        }

                        @Override // com.kwad.sdk.widget.InterfaceC15645d
                        /* JADX INFO: renamed from: a */
                        public final void mo59077a(View view, float f, float f2, float f3, float f4) {
                            if (C15133b.m69070dx(ViewOnClickListenerC13132q.this.mAdTemplate) || !C15135d.m69152eD(ViewOnClickListenerC13132q.this.mAdTemplate)) {
                                return;
                            }
                            ViewOnClickListenerC13132q.this.m59728P(153);
                        }
                    });
                    ViewOnClickListenerC13132q.this.f55588jl.m59696a(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.q.8.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            ViewOnClickListenerC13132q.this.f55589jm.m65078ce(1);
                            ViewOnClickListenerC13132q.this.f55571ij.removeView(ViewOnClickListenerC13132q.this.f55588jl);
                        }
                    });
                }
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
                if (!this.f55625eV) {
                    this.f55625eV = true;
                    C13823a.m64115vL().m64118a(ViewOnClickListenerC13132q.this.mAdTemplate, System.currentTimeMillis(), 1);
                }
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = ViewOnClickListenerC13132q.this.f55549cB;
                ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(viewOnClickListenerC13132q.m59827h(viewOnClickListenerC13132q.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                C14552c.m67161cu(ViewOnClickListenerC13132q.this.mAdTemplate);
                ViewOnClickListenerC13132q.this.f55568iX.m65105cf(9);
                ViewOnClickListenerC13132q.this.f55571ij.setVisibility(8);
                if (C13107b.m59531cl() && ViewOnClickListenerC13132q.this.f55574im == null && !ViewOnClickListenerC13132q.this.f55590jn) {
                    ViewOnClickListenerC13132q.this.f55574im = new C13119d(ViewOnClickListenerC13132q.this.mContext);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    ViewOnClickListenerC13132q viewOnClickListenerC13132q = ViewOnClickListenerC13132q.this;
                    viewOnClickListenerC13132q.addView(viewOnClickListenerC13132q.f55574im, layoutParams);
                    ViewOnClickListenerC13132q.this.f55574im.m59684cE();
                }
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.b
            public final void onVideoPlayError(int i, int i2) {
                C13115b.m59593a(ViewOnClickListenerC13132q.this.mAdTemplate, 2, 1, C15132a.m68775M(ViewOnClickListenerC13132q.this.mAdInfo), i + TextNode.PADDING_TEXT + i2, SystemClock.elapsedRealtime() - ViewOnClickListenerC13132q.this.f55561hP);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m59728P(final int i) {
        m59815cM();
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(1).m63221as(true).m63209aM(i).m63208aL(5).m63223au(false).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.q.9
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                ViewOnClickListenerC13132q.this.m65474bY(i);
            }
        }));
    }

    /* JADX INFO: renamed from: a */
    private void m59759a(TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a, final int i) {
        if (textureViewSurfaceTextureListenerC15175a != null) {
            String strM68775M = C15132a.m68775M(this.mAdInfo);
            this.f55573il.setAutoRelease(false);
            AdVideoPlayerViewCache.getInstance().m69299a(strM68775M, this.f55549cB);
            R r = this.mAdTemplate;
            FeedType.fromInt(r.type, r.defaultType);
            m59815cM();
            C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(2).m63225aw(C15132a.m68879bi(this.mAdInfo)).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.q.10
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13132q.this.m65474bY(i);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59807c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f55553cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f55553cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a((AdTemplate) this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        IAdLivePlayModule iAdLivePlayModule;
        ViewGroup viewGroup;
        try {
            if (this.mAdInfo == null) {
                return;
            }
            super.onWindowFocusChanged(z);
            if (z) {
                if (m59819cz()) {
                    return;
                }
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = this.f55549cB;
                if (textureViewSurfaceTextureListenerC15175a != null && (viewGroup = (ViewGroup) textureViewSurfaceTextureListenerC15175a.getParent()) != this.f55571ij) {
                    viewGroup.removeView(this.f55549cB);
                    if (this.f55571ij.getTag() != null) {
                        KSRelativeLayout kSRelativeLayout = this.f55571ij;
                        kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                        this.f55571ij.setTag(null);
                    }
                    this.f55571ij.addView(this.f55549cB);
                    this.f55571ij.setTag(this.f55549cB);
                    this.f55549cB.setVideoSoundEnable(this.mIsAudioEnable);
                    this.f55573il.setVideoPlayCallback(getVideoPlayCallback());
                    this.f55573il.setAdClickListener(this.f55575iq);
                    this.f55573il.getAdTemplate().mAdWebVideoPageShowing = false;
                    this.f55573il.m64886xH();
                    this.f55573il.setAutoRelease(true);
                }
                AdInfo adInfo = this.mAdInfo;
                if (adInfo != null) {
                    AdVideoPlayerViewCache.getInstance().remove(C15132a.m68775M(adInfo));
                    return;
                }
                return;
            }
            IAdLiveOfflineView iAdLiveOfflineView = this.f55555fH;
            if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || (iAdLivePlayModule = this.f55576ir) == null) {
                return;
            }
            iAdLivePlayModule.onPause();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: cz */
    private boolean m59819cz() {
        IAdLiveOfflineView iAdLiveOfflineView = this.f55555fH;
        if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || this.f55576ir == null) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) this.f55555fH.getView().getParent();
        if (viewGroup != this.f55571ij) {
            viewGroup.removeView(this.f55555fH.getView());
            if (this.f55571ij.getTag() != null) {
                KSRelativeLayout kSRelativeLayout = this.f55571ij;
                kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                this.f55571ij.setTag(null);
            }
            this.f55571ij.addView(this.f55555fH.getView());
            this.f55571ij.setTag(this.f55555fH.getView());
            this.f55576ir.setAudioEnabled(m59827h(this.mIsAudioEnable), false);
            IAdLivePlayModule adLivePlayModule = this.f55556fI.getAdLivePlayModule(this.f55555fH, ServiceProvider.getAppId(), String.valueOf(C15132a.m68949cw(this.mAdInfo)), C15132a.m68950cx(this.mAdInfo), C15132a.m68951cy(this.mAdInfo), C15136e.m69162eI(this.mAdTemplate));
            this.f55576ir = adLivePlayModule;
            adLivePlayModule.registerAdLivePlayStateListener(this.f55554ey);
        }
        this.f55576ir.onResume();
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m59804b(C15252a c15252a) {
        if (c15252a.f59664QK) {
            return c15252a.aqY;
        }
        return c15252a.ara == 1;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        if (this.f55560hD != null) {
            C13110d.m59562a(C15133b.m69012dI(this.mAdInfo), C15133b.m69071dy(this.mAdTemplate), this.mContext, this.f55560hD, C15133b.m69013dJ(this.mAdInfo));
        }
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        this.f55587jk.removeCallbacksAndMessages(null);
        C15627o.m71406fp(this.mAdTemplate);
        C13110d.d dVar = this.f55560hD;
        if (dVar != null) {
            C13110d.m59559a(dVar);
        }
        IAdLivePlayModule iAdLivePlayModule = this.f55576ir;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onDestroy();
            this.f55576ir = null;
        }
        IAdLiveOfflineView iAdLiveOfflineView = this.f55555fH;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.f55555fH = null;
        }
        C13767a.m63956tm().m63958c(this.f55557fU);
        this.f55581je = null;
        this.f55582jf = null;
    }
}
