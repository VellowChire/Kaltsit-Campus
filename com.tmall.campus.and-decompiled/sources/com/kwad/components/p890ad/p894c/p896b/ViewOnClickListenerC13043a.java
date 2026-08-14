package com.kwad.components.p890ad.p894c.p896b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p1005n.AbstractC13776d;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14006g;
import com.kwad.components.core.video.ViewOnClickListenerC13995a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.components.p890ad.p894c.C13044c;
import com.kwad.components.p890ad.p894c.C13052e;
import com.kwad.components.p890ad.p894c.C13056f;
import com.kwad.components.p890ad.p894c.p898d.C13050b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.C15139h;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.c.b.a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class ViewOnClickListenerC13043a extends AbstractC13776d<C13044c> implements View.OnClickListener, InterfaceC15645d {

    /* JADX INFO: renamed from: cA */
    private boolean f54984cA;

    /* JADX INFO: renamed from: cB */
    private TextureViewSurfaceTextureListenerC15175a f54985cB;

    /* JADX INFO: renamed from: cC */
    private C13052e f54986cC;

    /* JADX INFO: renamed from: cD */
    private LinearLayout f54987cD;

    /* JADX INFO: renamed from: cE */
    private TextView f54988cE;

    /* JADX INFO: renamed from: cF */
    private TextView f54989cF;

    /* JADX INFO: renamed from: cG */
    private TextView f54990cG;

    /* JADX INFO: renamed from: cH */
    private ImageView f54991cH;

    /* JADX INFO: renamed from: cI */
    private KsLogoView f54992cI;

    /* JADX INFO: renamed from: cJ */
    public a f54993cJ;

    /* JADX INFO: renamed from: cK */
    private TextureViewSurfaceTextureListenerC15175a.a f54994cK;

    /* JADX INFO: renamed from: cL */
    private ViewOnClickListenerC13995a.b f54995cL;

    /* JADX INFO: renamed from: cM */
    private OfflineOnAudioConflictListener f54996cM;

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f54997ce;

    /* JADX INFO: renamed from: cp */
    private C13056f f54998cp;

    /* JADX INFO: renamed from: cv */
    private List<Integer> f54999cv;

    /* JADX INFO: renamed from: cw */
    private FrameLayout f55000cw;

    /* JADX INFO: renamed from: cx */
    private ImageView f55001cx;

    /* JADX INFO: renamed from: cy */
    private LinearLayout f55002cy;

    /* JADX INFO: renamed from: cz */
    private ImageView f55003cz;
    private AdInfo mAdInfo;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private Context mContext;
    private boolean mIsAudioEnable;

    /* JADX INFO: renamed from: com.kwad.components.ad.c.b.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo59088a(int i, int i2, AdTemplate adTemplate);

        /* JADX INFO: renamed from: d */
        void mo59089d(AdTemplate adTemplate);

        /* JADX INFO: renamed from: e */
        void mo59090e(AdTemplate adTemplate);

        /* JADX INFO: renamed from: o */
        void mo59091o(String str);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: al */
    public final boolean mo59081al() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59071b(ViewOnClickListenerC13043a viewOnClickListenerC13043a, boolean z) {
        viewOnClickListenerC13043a.f54984cA = false;
        return false;
    }

    public ViewOnClickListenerC13043a(Context context, AdTemplate adTemplate, a aVar) {
        super(context);
        this.mIsAudioEnable = true;
        this.f54995cL = new ViewOnClickListenerC13995a.b() { // from class: com.kwad.components.ad.c.b.a.1
            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: d */
            public final void mo59086d(long j) {
                ViewOnClickListenerC13043a.this.m59073c(j);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            public final void onVideoPlayStart() {
                C14552c.m67160ct(ViewOnClickListenerC13043a.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: as */
            public final void mo59084as() {
                TextureViewSurfaceTextureListenerC15175a textureViewSurfaceTextureListenerC15175a = ViewOnClickListenerC13043a.this.f54985cB;
                ViewOnClickListenerC13043a viewOnClickListenerC13043a = ViewOnClickListenerC13043a.this;
                textureViewSurfaceTextureListenerC15175a.setVideoSoundEnable(viewOnClickListenerC13043a.m59075f(viewOnClickListenerC13043a.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.c
            /* JADX INFO: renamed from: at */
            public final void mo59085at() {
                C14552c.m67161cu(((C13044c) ViewOnClickListenerC13043a.this.abm).mAdTemplate);
            }

            @Override // com.kwad.components.core.video.ViewOnClickListenerC13995a.b
            public final void onVideoPlayError(int i, int i2) {
                a aVar2 = ViewOnClickListenerC13043a.this.f54993cJ;
                if (aVar2 != null) {
                    aVar2.mo59091o(i + SymbolExpUtil.SYMBOL_COMMA + i2);
                }
            }
        };
        this.f54996cM = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.c.b.a.2
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                ViewOnClickListenerC13043a.m59071b(ViewOnClickListenerC13043a.this, false);
                if (ViewOnClickListenerC13043a.this.f54985cB != null) {
                    ViewOnClickListenerC13043a.this.f54985cB.setVideoSoundEnable(false);
                }
            }
        };
        this.mAdTemplate = adTemplate;
        this.mAdScene = adTemplate.mAdScene;
        this.f54993cJ = aVar;
        this.mContext = getContext();
        m63965tp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: ao, reason: merged with bridge method [inline-methods] */
    public C13044c mo59082an() {
        C13056f c13056f = new C13056f(this.f59332oC, (int) (C14969e.m68178Kd() * 100.0f));
        this.f54998cp = c13056f;
        c13056f.m65462Aa();
        C13044c c13044c = new C13044c();
        c13044c.setAdTemplate(this.mAdTemplate);
        c13044c.mAdScene = this.mAdScene;
        c13044c.mApkDownloadHelper = this.mApkDownloadHelper;
        return c13044c;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public final Presenter onCreatePresenter() {
        getContext();
        return m59068ap();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final void initData() {
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
        this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public final void mo59078a(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout = (FrameLayout) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_content);
        this.f55000cw = frameLayout;
        frameLayout.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_info);
        this.f54987cD = linearLayout;
        linearLayout.setOnClickListener(this);
        TextView textView = (TextView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_des);
        this.f54988cE = textView;
        textView.setText(C15132a.m68791aA(this.mAdInfo));
        this.f54988cE.setOnClickListener(this);
        TextView textView2 = (TextView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_title);
        this.f54989cF = textView2;
        textView2.setText(C15132a.m68945cs(this.mAdInfo));
        this.f54989cF.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) this.f59332oC.findViewById(C14385R.id.ksad_banner_button_base);
        this.f55002cy = linearLayout2;
        linearLayout2.setOnClickListener(this);
        TextView textView3 = (TextView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_button);
        this.f54990cG = textView3;
        textView3.setText(C15132a.m68801aK(this.mAdInfo));
        this.f54990cG.setOnClickListener(this);
        ImageView imageView = (ImageView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_close);
        this.f54991cH = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_image);
        this.f55001cx = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) this.f59332oC.findViewById(C14385R.id.ksad_banner_item_image_bg);
        this.f55003cz = imageView3;
        imageView3.setOnClickListener(this);
        this.f54992cI = (KsLogoView) this.f59332oC.findViewById(C14385R.id.ksad_banner_logo);
        if (TextUtils.isEmpty(C15132a.m68775M(this.mAdInfo)) && TextUtils.isEmpty(C15132a.m68871ba(this.mAdInfo).materialUrl)) {
            int i = (int) ((this.mContext.getResources().getDisplayMetrics().density * 40.0f) + 0.5f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
            layoutParams.gravity = 17;
            this.f55001cx.setLayoutParams(layoutParams);
            KSImageLoader.loadImage(this.f55001cx, C15132a.m68948cv(this.mAdInfo), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setCornerRound(8).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.3
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BitmapFactory.decodeStream(inputStream);
                    return true;
                }
            });
        } else if (!C15132a.m68880bj(this.mAdInfo)) {
            this.f55001cx.setScaleType(ImageView.ScaleType.CENTER_CROP);
            KSImageLoader.loadImage(this.f55001cx, C15132a.m68845bA(this.mAdInfo).getUrl(), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.4
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
            this.f55001cx.setOnClickListener(this);
        } else {
            DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
            AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68871ba = C15132a.m68871ba(this.mAdInfo);
            if (!TextUtils.isEmpty(materialFeatureM68871ba.materialUrl)) {
                int i2 = materialFeatureM68871ba.width;
                int i3 = materialFeatureM68871ba.height;
                if (i2 > 0 && i2 < i3) {
                    this.f55003cz.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    KSImageLoader.loadImage(this.f55003cz, C15132a.m68780Q(this.mAdInfo), this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.c.b.a.5
                        @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                            decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                            return true;
                        }
                    });
                    int i4 = (int) ((displayMetrics.density * 54.0f) + 0.5f);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((i4 / 16) * 9, i4);
                    layoutParams2.gravity = 5;
                    layoutParams2.rightMargin = (int) ((displayMetrics.density * 14.0f) + 0.5f);
                    this.f55001cx.setLayoutParams(layoutParams2);
                }
            }
            KSImageLoader.loadImage(this.f55001cx, C15132a.m68871ba(this.mAdInfo).materialUrl, this.mAdTemplate);
        }
        this.f54992cI.m65454bl(this.mAdTemplate);
        this.f55000cw.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m59073c(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.f54999cv;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f54999cv.iterator();
        while (it.hasNext()) {
            if (iCeil >= it.next().intValue()) {
                C14552c.m67124a(this.mAdTemplate, iCeil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m59079a(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        String strM69384fx;
        if (ksAdVideoPlayConfig == null) {
            ksAdVideoPlayConfig = new KSAdVideoPlayConfigImpl();
        }
        this.f54997ce = ksAdVideoPlayConfig;
        this.mIsAudioEnable = !m59069ar();
        this.f54999cv = C15132a.m68892bv(this.mAdInfo);
        this.f54985cB = new TextureViewSurfaceTextureListenerC15175a(getContext());
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = C15132a.m68872bb(this.mAdInfo);
        if (!TextUtils.isEmpty(C15132a.m68780Q(this.mAdInfo))) {
            int i = materialFeatureM68872bb.width;
            int i2 = materialFeatureM68872bb.height;
            if (i > 0 && i < i2) {
                int i3 = (int) ((displayMetrics.density * 54.0f) + 0.5f);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((i3 / 16) * 9, i3);
                layoutParams.gravity = 5;
                layoutParams.rightMargin = 14;
                this.f54985cB.setLayoutParams(layoutParams);
            }
        }
        this.f54985cB.setOnClickListener(this);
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
        this.f54985cB.m69324a(new C14531b.a(this.mAdTemplate).m67017dQ(strM68775M).m67018dR(C15139h.m69207b(C15136e.m69169eP(this.mAdTemplate))).m67014a(this.mAdTemplate.mVideoPlayerStatus).m67015b(C14530a.m67005cm(this.mAdTemplate)).m67013IG(), null);
        TextureViewSurfaceTextureListenerC15175a.a aVar = new TextureViewSurfaceTextureListenerC15175a.a() { // from class: com.kwad.components.ad.c.b.a.6
            @Override // com.kwad.sdk.core.video.videoview.TextureViewSurfaceTextureListenerC15175a.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC15171c mo59087a(C14531b c14531b) {
                if (!((Boolean) C14969e.m68212b(C14967c.aQq)).booleanValue() || !((Boolean) C14969e.m68212b(C14967c.aQr)).booleanValue()) {
                    return null;
                }
                C14006g c14006g = new C14006g(c14531b, ViewOnClickListenerC13043a.this.mAdTemplate);
                if (C14006g.isWaynePlayerReady()) {
                    return c14006g;
                }
                return null;
            }
        };
        this.f54994cK = aVar;
        this.f54985cB.setExternalPlayerListener(aVar);
        this.f54985cB.setVideoSoundEnable(this.mIsAudioEnable);
        this.f54997ce.setVideoAutoPlayType(C15132a.m68953dA(this.mAdInfo));
        C13052e c13052e = new C13052e(this.mContext, this.mAdTemplate, this.f54985cB, this.f54997ce);
        this.f54986cC = c13052e;
        c13052e.setHideEnd(true);
        this.f54986cC.setVideoPlayCallback(this.f54995cL);
        this.f54985cB.setController(this.f54986cC);
        this.f55000cw.addView(this.f54985cB);
        this.f59332oC.findViewById(C14385R.id.ksad_banner_logo).bringToFront();
        this.f55000cw.setClickable(true);
        this.f54986cC.startPlay();
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55000cw, this);
        if (this.mIsAudioEnable) {
            C13958a.m64675aO(this.mContext).m64676a(this.f54996cM);
        }
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final int getLayoutId() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            return C14385R.layout.ksad_banner_item_land;
        }
        return C14385R.layout.ksad_banner_item;
    }

    /* JADX INFO: renamed from: ap */
    private static Presenter m59068ap() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13050b());
        return presenter;
    }

    /* JADX INFO: renamed from: aq */
    public final void m59083aq() {
        this.f55000cw.setVisibility(0);
        this.f54993cJ.mo59089d(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: ar */
    private boolean m59069ar() {
        boolean z;
        boolean z2 = true;
        if (C14969e.m68182Kh() || !C13958a.m64675aO(this.mContext).m64679wD()) {
            KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f54997ce;
            if ((ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig).getVideoSoundValue() != 0) {
                z = !this.f54997ce.isVideoSoundEnable();
            } else {
                if (C15132a.m68931ce(this.mAdInfo)) {
                    z2 = false;
                }
                z = z2;
            }
        } else {
            z = z2;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            adTemplate.mIsAudioEnable = !z;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m59075f(boolean z) {
        if (!z) {
            return false;
        }
        if (!C14969e.m68182Kh()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f54984cA) {
            this.f54984cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f54984cA;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f55000cw || view == this.f55001cx || view == this.f54985cB || view == this.f55003cz) {
            this.f54993cJ.mo59088a(100, 3, this.mAdTemplate);
            return;
        }
        if (view == this.f54987cD || view == this.f55002cy) {
            this.f54993cJ.mo59088a(53, 2, this.mAdTemplate);
            return;
        }
        if (view == this.f54988cE) {
            this.f54993cJ.mo59088a(32, 2, this.mAdTemplate);
            return;
        }
        if (view == this.f54989cF) {
            this.f54993cJ.mo59088a(31, 2, this.mAdTemplate);
        } else if (view == this.f54990cG) {
            this.f54993cJ.mo59088a(29, 1, this.mAdTemplate);
        } else if (view == this.f54991cH) {
            this.f54993cJ.mo59090e(this.mAdTemplate);
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        onClick(view);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            onClick(view);
        }
    }
}
