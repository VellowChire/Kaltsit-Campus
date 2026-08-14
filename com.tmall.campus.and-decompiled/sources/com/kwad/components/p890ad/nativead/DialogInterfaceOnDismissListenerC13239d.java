package com.kwad.components.p890ad.nativead;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ali.user.mobile.login.model.LoginConstant;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.C13759d;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.C14202a;
import com.kwad.components.core.widget.C14207c;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.p890ad.nativead.C13225b;
import com.kwad.components.p890ad.nativead.monitor.NativeAdMonitor;
import com.kwad.components.p890ad.nativead.p935c.C13238a;
import com.kwad.components.p890ad.nativead.p936d.C13240a;
import com.kwad.components.p890ad.nativead.p937e.C13242a;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.core.AbstractKsNativeAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.KsLiveInfo;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.NativeAdExtraDataImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15572b;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.wrapper.C15668m;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.d */
/* JADX INFO: loaded from: classes5.dex */
public final class DialogInterfaceOnDismissListenerC13239d extends AbstractKsNativeAd implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, InterfaceC13756a {

    /* JADX INFO: renamed from: hw */
    private Vibrator f56337hw;
    private AdInfo mAdInfo;
    private final AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;

    @Nullable
    private C13609d mApkDownloadHelper;
    private volatile C15598bx mTimerHelper;

    /* JADX INFO: renamed from: pA */
    private C13238a f56338pA;

    /* JADX INFO: renamed from: pB */
    private boolean f56339pB;

    /* JADX INFO: renamed from: pl */
    private C13225b.c f56342pl;

    /* JADX INFO: renamed from: pm */
    private C13225b.e f56343pm;

    /* JADX INFO: renamed from: pr */
    private boolean f56344pr;

    /* JADX INFO: renamed from: ps */
    @Nullable
    private KsNativeAd.AdInteractionListener f56345ps;

    /* JADX INFO: renamed from: pt */
    private C13243f f56346pt;

    /* JADX INFO: renamed from: pu */
    private C13241e f56347pu;

    /* JADX INFO: renamed from: pv */
    @Nullable
    private KsNativeAd.VideoPlayListener f56348pv;

    /* JADX INFO: renamed from: pz */
    private C13242a f56352pz;

    /* JADX INFO: renamed from: pw */
    private boolean f56349pw = false;

    /* JADX INFO: renamed from: bz */
    private C13758c f56336bz = new C13758c();

    /* JADX INFO: renamed from: px */
    private int f56350px = 0;

    /* JADX INFO: renamed from: py */
    private int f56351py = 0;

    /* JADX INFO: renamed from: pC */
    private KsNativeAd.VideoPlayListener f56340pC = new KsNativeAd.VideoPlayListener() { // from class: com.kwad.components.ad.nativead.d.10
        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayStart() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayStart();
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayComplete() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayComplete();
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayError(int i, int i2) {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayError(i, i2);
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayPause() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                try {
                    DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayPause();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayReady() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                try {
                    DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayReady();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayResume() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56348pv != null) {
                try {
                    DialogInterfaceOnDismissListenerC13239d.this.f56348pv.onVideoPlayResume();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }
    };

    /* JADX INFO: renamed from: pD */
    private a f56341pD = new a() { // from class: com.kwad.components.ad.nativead.d.2
        @Override // com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d.a
        /* JADX INFO: renamed from: l */
        public final void mo60776l(View view) {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56345ps != null) {
                DialogInterfaceOnDismissListenerC13239d.this.f56345ps.onAdClicked(new FrameLayout(C15668m.m71596eP(view.getContext())), DialogInterfaceOnDismissListenerC13239d.this);
            }
        }

        @Override // com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d.a
        /* JADX INFO: renamed from: fy */
        public final void mo60775fy() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56345ps != null) {
                DialogInterfaceOnDismissListenerC13239d.this.f56345ps.onAdShow(DialogInterfaceOnDismissListenerC13239d.this);
            }
        }

        @Override // com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d.a
        public final boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56345ps == null) {
                return false;
            }
            try {
                return DialogInterfaceOnDismissListenerC13239d.this.f56345ps.handleDownloadDialog(onClickListener);
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                return false;
            }
        }

        @Override // com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d.a
        public final void onDownloadTipsDialogShow() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56345ps != null) {
                try {
                    DialogInterfaceOnDismissListenerC13239d.this.f56345ps.onDownloadTipsDialogShow();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d.a
        public final void onDownloadTipsDialogDismiss() {
            if (DialogInterfaceOnDismissListenerC13239d.this.f56345ps != null) {
                try {
                    DialogInterfaceOnDismissListenerC13239d.this.f56345ps.onDownloadTipsDialogDismiss();
                } catch (Throwable unused) {
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.ad.nativead.d$a */
    public interface a {
        /* JADX INFO: renamed from: fy */
        void mo60775fy();

        boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener);

        /* JADX INFO: renamed from: l */
        void mo60776l(View view);

        void onDownloadTipsDialogDismiss();

        void onDownloadTipsDialogShow();
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m60751b(DialogInterfaceOnDismissListenerC13239d dialogInterfaceOnDismissListenerC13239d, C15557al.a aVar) {
        return m60755c(aVar);
    }

    public DialogInterfaceOnDismissListenerC13239d(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplateM69145r);
        this.mAdInfo = adInfoM69168eO;
        if (C15132a.m68802aL(adInfoM69168eO)) {
            C13609d c13609d = new C13609d(this.mAdTemplate);
            this.mApkDownloadHelper = c13609d;
            c13609d.setOnShowListener(this);
            this.mApkDownloadHelper.setOnDismissListener(this);
            this.mApkDownloadHelper.m63291a(new C13609d.a() { // from class: com.kwad.components.ad.nativead.d.1
                @Override // com.kwad.components.core.p976e.p980d.C13609d.a
                public final boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                    return DialogInterfaceOnDismissListenerC13239d.this.f56341pD.handleDownloadDialog(onClickListener);
                }
            });
        }
        KSImageLoader.preloadImage(C15132a.m68780Q(this.mAdInfo), this.mAdTemplate);
    }

    public final synchronized C15598bx getTimerHelper() {
        try {
            if (this.mTimerHelper == null) {
                this.mTimerHelper = new C15598bx();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mTimerHelper;
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final Bitmap getSdkLogo() {
        return BitmapFactory.decodeResource(ServiceProvider.getContext().getResources(), C14385R.drawable.ksad_sdk_logo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdDescription() {
        return C15132a.m68791aA(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdSource() {
        return C15132a.m68800aJ(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdSourceLogoUrl(int i) {
        AdInfo adInfo = this.mAdInfo;
        if (adInfo == null) {
            return null;
        }
        if (i == 1) {
            return adInfo.adBaseInfo.adGrayMarkIcon;
        }
        return adInfo.adBaseInfo.adMarkIcon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    /* JADX INFO: renamed from: fv, reason: merged with bridge method [inline-methods] */
    public C13759d getVideoCoverImage() {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = C15132a.m68872bb(this.mAdInfo);
        if (TextUtils.isEmpty(materialFeatureM68872bb.coverUrl)) {
            return null;
        }
        return new C13759d(materialFeatureM68872bb.width, materialFeatureM68872bb.height, materialFeatureM68872bb.coverUrl);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoWidth() {
        return C15132a.m68925cY(this.mAdInfo) ? LoginConstant.RESULT_WINDWANE_CLOSEW : C15132a.m68872bb(this.mAdInfo).videoWidth;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoHeight() {
        return C15132a.m68925cY(this.mAdInfo) ? LogType.UNEXP_ANR : C15132a.m68872bb(this.mAdInfo).videoHeight;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoDuration() {
        return C15132a.m68776N(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final List<KsImage> getImageList() {
        ArrayList arrayList = new ArrayList();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        int iM68881bk = C15132a.m68881bk(this.mAdInfo);
        if (iM68881bk == 2 || iM68881bk == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfoM69168eO.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                    arrayList.add(new C13759d(materialFeature.width, materialFeature.height, materialFeature.materialUrl));
                }
            }
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppIconUrl() {
        return C15132a.m68948cv(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppName() {
        return C15132a.m68792aB(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppDownloadCountDes() {
        return C15132a.m68796aF(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final float getAppScore() {
        return C15132a.m68797aG(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getCorporationName() {
        return C15132a.m68853bI(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getPermissionInfo() {
        return C15132a.m68854bJ(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getPermissionInfoUrl() {
        return C15132a.m68855bK(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getIntroductionInfo() {
        return C15132a.m68856bL(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getIntroductionInfoUrl() {
        return C15132a.m68857bM(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppPrivacyUrl() {
        return C15132a.m68858bN(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppVersion() {
        return C15132a.m68859bO(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppPackageName() {
        return C15132a.m68795aE(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final long getAppPackageSize() {
        return C15132a.m68860bP(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getActionDescription() {
        return C15132a.m68801aK(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getProductName() {
        return C15132a.m68794aD(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getVideoUrl() {
        return C15132a.m68775M(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getMaterialType() {
        return C15132a.m68881bk(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getInteractionType() {
        return C15132a.m68813aW(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getECPM() {
        return C15132a.m68814aX(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final KsLiveInfo getLiveInfo() {
        if (C14969e.m68210a(C14967c.aPV)) {
            return C15136e.m69185ff(this.mAdTemplate);
        }
        return null;
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setDownloadListener(KsAppDownloadListener ksAppDownloadListener) {
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || ksAppDownloadListener == null) {
            return;
        }
        c13609d.m63299b(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayStart() {
        C14552c.m67160ct(getAdTemplate());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayEnd() {
        C14552c.m67161cu(getAdTemplate());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        registerViewForInteraction((Activity) null, viewGroup, list, adInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        NativeAdMonitor.m60866a(viewGroup, 1);
        this.f56345ps = adInteractionListener;
        m60749b(viewGroup);
        m60740a(activity, viewGroup, list);
        m60754c(viewGroup);
    }

    /* JADX INFO: renamed from: c */
    private void m60754c(ViewGroup viewGroup) {
        AdTemplate adTemplate;
        try {
            Context contextWrapContextIfNeed = C15668m.wrapContextIfNeed(viewGroup.getContext());
            if (!(viewGroup instanceof FrameLayout) || (adTemplate = this.mAdTemplate) == null || !C15133b.m69007dE(adTemplate) || this.f56339pB) {
                return;
            }
            C13238a c13238a = new C13238a(contextWrapContextIfNeed);
            this.f56338pA = c13238a;
            c13238a.setAdInteractionListener(this.f56341pD);
            this.f56338pA.m60726a(this.mAdResultData, this.mApkDownloadHelper);
            viewGroup.addView(this.f56338pA);
            this.f56339pB = true;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, @NonNull Map<View, Integer> map, KsNativeAd.AdInteractionListener adInteractionListener) {
        NativeAdMonitor.m60866a(viewGroup, 1);
        this.f56345ps = adInteractionListener;
        m60749b(viewGroup);
        m60741a(activity, viewGroup, map);
        m60754c(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    private void m60740a(@Nullable Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list) {
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            m60739a(activity, viewGroup, 0, it.next(), false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m60741a(@Nullable Activity activity, @NonNull ViewGroup viewGroup, @NonNull Map<View, Integer> map) {
        for (View view : map.keySet()) {
            if (map.get(view) != null) {
                m60739a(activity, viewGroup, map.get(view).intValue(), view, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m60739a(final Activity activity, @NonNull final ViewGroup viewGroup, int i, final View view, final boolean z) {
        final C15557al.a aVar = new C15557al.a();
        if (view == null) {
            return;
        }
        final int[] iArrM60746ad = m60746ad(i);
        if (view instanceof C13243f) {
            ((C13243f) view).m60864g(iArrM60746ad[1], iArrM60746ad[2]);
        } else {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.nativead.d.3

                /* JADX INFO: renamed from: pF */
                private int[] f56358pF = new int[2];

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        aVar.m70965H(viewGroup.getWidth(), viewGroup.getHeight());
                        viewGroup.getLocationOnScreen(this.f56358pF);
                        aVar.m70970j(Math.abs(motionEvent.getRawX() - this.f56358pF[0]), Math.abs(motionEvent.getRawY() - this.f56358pF[1]));
                    } else if (action == 1) {
                        aVar.m70971k(Math.abs(motionEvent.getRawX() - this.f56358pF[0]), Math.abs(motionEvent.getRawY() - this.f56358pF[1]));
                        if (C15572b.m71068g(aVar)) {
                            if (iArrM60746ad[2] != 1 && DialogInterfaceOnDismissListenerC13239d.this.m60752b(aVar)) {
                                view.setPressed(false);
                                DialogInterfaceOnDismissListenerC13239d.this.m60738a(activity, view2, aVar, iArrM60746ad[0], z, 153);
                            }
                            return true;
                        }
                        if (iArrM60746ad[1] != 1 && C14969e.m68135Jm()) {
                            if (DialogInterfaceOnDismissListenerC13239d.m60751b(DialogInterfaceOnDismissListenerC13239d.this, aVar)) {
                                DialogInterfaceOnDismissListenerC13239d.this.m60738a(activity, view2, aVar, iArrM60746ad[0], z, 0);
                            }
                            return true;
                        }
                    }
                    return false;
                }
            });
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.nativead.d.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int[] iArr = iArrM60746ad;
                    if (iArr[1] != 0) {
                        return;
                    }
                    DialogInterfaceOnDismissListenerC13239d.this.m60738a(activity, view2, aVar, iArr[0], z, 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ad */
    private static int[] m60746ad(int i) {
        int i2;
        int i3 = 0;
        if (i == 3 || i == 4) {
            i2 = 1;
        } else if (i == 5 || i == 6) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = 0;
        }
        return new int[]{i % 2 == 0 ? 2 : 1, i3, i2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m60752b(C15557al.a aVar) {
        return C15572b.m71067a(aVar, C15132a.m68787X(this.mAdInfo));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m60755c(C15557al.a aVar) {
        return (Math.abs(aVar.m70966VE() - aVar.m70968VG()) < 20) && (Math.abs(aVar.m70967VF() - aVar.m70969VH()) < 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m60738a(@Nullable Activity activity, final View view, final C15557al.a aVar, int i, boolean z, final int i2) {
        long playDuration;
        C13240a c13240a;
        IAdLivePlayModule iAdLivePlayModule;
        Context context = activity;
        if (activity == null) {
            context = view.getContext();
        }
        Context contextWrapContextIfNeed = C15668m.wrapContextIfNeed(context);
        C13241e c13241e = this.f56347pu;
        if (c13241e != null && (iAdLivePlayModule = c13241e.f56419ir) != null) {
            playDuration = iAdLivePlayModule.getPlayDuration();
        } else {
            C13243f c13243f = this.f56346pt;
            playDuration = (c13243f == null || (c13240a = c13243f.f56465pX) == null) ? 0L : c13240a.getPlayDuration();
        }
        C13606a.m63178a(new C13606a.a(contextWrapContextIfNeed).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63213aQ(i).m63221as(true).m63198D(playDuration).m63228az(z).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.d.5
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C14552c.m67132a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, new C14554b().m67245f(aVar).m67225ec(i2), (JSONObject) null);
                DialogInterfaceOnDismissListenerC13239d.this.f56341pD.mo60776l(view);
            }
        }));
    }

    /* JADX INFO: renamed from: b */
    private void m60749b(final ViewGroup viewGroup) {
        if (!this.f56344pr) {
            this.f56344pr = true;
            C14477c.m66871cg(this.mAdTemplate);
        }
        if (!C14969e.m68181Kg() && C14969e.m68180Kf() >= 0.0f) {
            m60759e(viewGroup);
            C14202a c14202a = new C14202a(viewGroup.getContext(), viewGroup);
            NativeAdMonitor.m60866a(viewGroup, 2);
            c14202a.setViewCallback(new C14202a.a() { // from class: com.kwad.components.ad.nativead.d.6
                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: ae */
                public final void mo59157ae() {
                    C13166b.m60111gd().m60115a(DialogInterfaceOnDismissListenerC13239d.this);
                    if (DialogInterfaceOnDismissListenerC13239d.this.f56338pA != null) {
                        DialogInterfaceOnDismissListenerC13239d.this.f56338pA.setVisibility(0);
                    }
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: af */
                public final void mo59158af() {
                    try {
                        long jM71274Xg = DialogInterfaceOnDismissListenerC13239d.this.getTimerHelper().m71274Xg();
                        if (DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate.mPvReported && DialogInterfaceOnDismissListenerC13239d.this.f56349pw) {
                            C14552c.m67126a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, jM71274Xg, (JSONObject) null);
                            DialogInterfaceOnDismissListenerC13239d.this.f56349pw = false;
                        }
                        if (C15132a.m68926cZ(DialogInterfaceOnDismissListenerC13239d.this.mAdInfo)) {
                            C14552c.m67196q(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, ((int) jM71274Xg) / 1000);
                        }
                        DialogInterfaceOnDismissListenerC13239d.this.f56336bz.m63939i(DialogInterfaceOnDismissListenerC13239d.this);
                        C13225b.m60624ft().m60628a(DialogInterfaceOnDismissListenerC13239d.this.f56343pm);
                        C13225b.m60624ft().m60627a(DialogInterfaceOnDismissListenerC13239d.this.f56342pl);
                        C13166b.m60111gd().m60116b(DialogInterfaceOnDismissListenerC13239d.this);
                        if (DialogInterfaceOnDismissListenerC13239d.this.f56338pA != null) {
                            DialogInterfaceOnDismissListenerC13239d.this.f56338pA.setVisibility(8);
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                public final void onWindowFocusChanged(boolean z) {
                    ViewGroup viewGroup2;
                    if (!z || (viewGroup2 = viewGroup) == null) {
                        return;
                    }
                    viewGroup2.getWidth();
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: b */
                public final void mo59159b(View view) {
                    if (!DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate.mPvReported) {
                        DialogInterfaceOnDismissListenerC13239d.this.f56341pD.mo60775fy();
                        DialogInterfaceOnDismissListenerC13239d.this.m60762fw();
                        C14554b c14554b = new C14554b();
                        c14554b.m67247z(viewGroup.getHeight(), viewGroup.getWidth());
                        if (C15132a.m68925cY(DialogInterfaceOnDismissListenerC13239d.this.mAdInfo)) {
                            C14543a.a aVar = new C14543a.a();
                            aVar.showLiveStyle = DialogInterfaceOnDismissListenerC13239d.this.f56351py;
                            aVar.showLiveStatus = DialogInterfaceOnDismissListenerC13239d.this.f56350px;
                            c14554b.m67223b(aVar);
                        }
                        C13959b.m64682wF().m64683a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, null, c14554b);
                        if (DialogInterfaceOnDismissListenerC13239d.this.enableRotate()) {
                            C14552c.m67139b(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, 184, (JSONObject) null);
                        }
                        NativeAdMonitor.m60866a(viewGroup, 4);
                    }
                    if (!DialogInterfaceOnDismissListenerC13239d.this.f56349pw) {
                        DialogInterfaceOnDismissListenerC13239d.this.m60768j(view);
                        DialogInterfaceOnDismissListenerC13239d.this.m60770k(view);
                        DialogInterfaceOnDismissListenerC13239d.this.getTimerHelper().startTiming();
                        DialogInterfaceOnDismissListenerC13239d.this.f56336bz.m63938h(DialogInterfaceOnDismissListenerC13239d.this);
                    }
                    C13225b.m60624ft().m60626N(viewGroup.getContext());
                    DialogInterfaceOnDismissListenerC13239d.this.f56349pw = true;
                }

                @Override // com.kwad.components.core.widget.C14202a.a
                /* JADX INFO: renamed from: aD */
                public final void mo59156aD() {
                    try {
                        if (DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate.mPvReported && DialogInterfaceOnDismissListenerC13239d.this.f56349pw) {
                            C14552c.m67126a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, DialogInterfaceOnDismissListenerC13239d.this.getTimerHelper().m71274Xg(), (JSONObject) null);
                            DialogInterfaceOnDismissListenerC13239d.this.f56349pw = false;
                            C13225b.m60624ft().m60628a(DialogInterfaceOnDismissListenerC13239d.this.f56343pm);
                            C13225b.m60624ft().m60627a(DialogInterfaceOnDismissListenerC13239d.this.f56342pl);
                            C13225b.m60624ft().m60625D(viewGroup.getContext());
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }
            });
            viewGroup.addView(c14202a);
            c14202a.m65458zM();
            return;
        }
        C14207c c14207cM60756d = m60756d(viewGroup);
        if (c14207cM60756d == null) {
            c14207cM60756d = new C14207c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(c14207cM60756d);
        }
        c14207cM60756d.setViewCallback(new C14207c.a() { // from class: com.kwad.components.ad.nativead.d.7
            @Override // com.kwad.components.core.widget.C14207c.a
            /* JADX INFO: renamed from: fz */
            public final void mo60777fz() {
                if (!DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate.mPvReported) {
                    DialogInterfaceOnDismissListenerC13239d.this.f56341pD.mo60775fy();
                }
                DialogInterfaceOnDismissListenerC13239d.this.m60762fw();
                C14554b c14554b = new C14554b();
                c14554b.m67247z(viewGroup.getHeight(), viewGroup.getWidth());
                if (C15132a.m68925cY(DialogInterfaceOnDismissListenerC13239d.this.mAdInfo)) {
                    C14543a.a aVar = new C14543a.a();
                    aVar.showLiveStyle = DialogInterfaceOnDismissListenerC13239d.this.f56351py;
                    aVar.showLiveStatus = DialogInterfaceOnDismissListenerC13239d.this.f56350px;
                    c14554b.m67223b(aVar);
                }
                C13959b.m64682wF().m64683a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, null, c14554b);
                C14477c.m66872ch(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate);
            }
        });
        c14207cM60756d.setNeedCheckingShow(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fw */
    public void m60762fw() {
        try {
            NativeAdExtraDataImpl nativeAdExtraDataImpl = this.mAdTemplate.mAdScene.nativeAdExtraData;
            this.f56350px = nativeAdExtraDataImpl.showLiveStatus;
            this.f56351py = nativeAdExtraDataImpl.showLiveStyle;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m60768j(final View view) {
        if (C15132a.m68829am(this.mAdInfo) || C15133b.m69072dz(this.mAdTemplate)) {
            float fM69003dA = C15133b.m69003dA(this.mAdTemplate);
            if (fM69003dA <= 0.0f) {
                fM69003dA = C15132a.m68830an(this.mAdInfo);
            }
            float f = fM69003dA;
            this.f56343pm = new C13225b.e() { // from class: com.kwad.components.ad.nativead.d.8
                @Override // com.kwad.components.p890ad.nativead.C13225b.e
                /* JADX INFO: renamed from: b */
                public final boolean mo60635b(final double d) {
                    if ((DialogInterfaceOnDismissListenerC13239d.this.f56338pA != null && DialogInterfaceOnDismissListenerC13239d.this.f56338pA.m60728fS() && !DialogInterfaceOnDismissListenerC13239d.this.f56338pA.m60727fR()) || !DialogInterfaceOnDismissListenerC13239d.this.m60763fx() || !C13225b.m60623ce()) {
                        return false;
                    }
                    C13606a.m63178a(new C13606a.a(C15668m.wrapContextIfNeed(view.getContext())).m63206aJ(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate).m63229b(DialogInterfaceOnDismissListenerC13239d.this.mApkDownloadHelper).m63228az(false).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.d.8.1
                        @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                        public final void onAdClicked() {
                            C14552c.m67132a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, new C14554b().m67225ec(157).m67246j(d), (JSONObject) null);
                            DialogInterfaceOnDismissListenerC13239d.this.f56341pD.mo60776l(view);
                        }
                    }));
                    C15599by.m71275a(view.getContext(), DialogInterfaceOnDismissListenerC13239d.this.m60734F(view.getContext()));
                    return true;
                }
            };
            C13225b.m60624ft().m60630a(C15133b.m69072dz(this.mAdTemplate) || C15132a.m68829am(this.mAdInfo), f, view, this.f56343pm, C15133b.m69016dK(this.mAdInfo));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m60770k(final View view) {
        AdMatrixInfo.RotateInfo rotateInfoM69021dN = C15133b.m69021dN(this.mAdTemplate);
        if (rotateInfoM69021dN == null || !rotateInfoM69021dN.enable) {
            return;
        }
        this.f56342pl = new C13225b.c() { // from class: com.kwad.components.ad.nativead.d.9
            @Override // com.kwad.components.p890ad.nativead.C13225b.c
            /* JADX INFO: renamed from: u */
            public final boolean mo60633u(final String str) {
                if (DialogInterfaceOnDismissListenerC13239d.this.f56338pA != null && DialogInterfaceOnDismissListenerC13239d.this.f56338pA.m60729fT() && !DialogInterfaceOnDismissListenerC13239d.this.f56338pA.m60727fR()) {
                    return false;
                }
                if (!C15609cb.m71322r(view, (int) (C14969e.m68178Kd() * 100.0f)) || !DialogInterfaceOnDismissListenerC13239d.this.m60763fx() || !C13225b.m60623ce()) {
                    return false;
                }
                C13606a.m63178a(new C13606a.a(C15668m.wrapContextIfNeed(view.getContext())).m63206aJ(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate).m63229b(DialogInterfaceOnDismissListenerC13239d.this.mApkDownloadHelper).m63228az(false).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.nativead.d.9.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        C14552c.m67132a(DialogInterfaceOnDismissListenerC13239d.this.mAdTemplate, new C14554b().m67225ec(161).m67232ef(str), (JSONObject) null);
                        DialogInterfaceOnDismissListenerC13239d.this.f56341pD.mo60776l(view);
                    }
                }));
                C15599by.m71275a(view.getContext(), DialogInterfaceOnDismissListenerC13239d.this.m60734F(view.getContext()));
                return true;
            }
        };
        C13225b.m60624ft().m60629a(rotateInfoM69021dN, view.getContext(), this.f56342pl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public Vibrator m60734F(Context context) {
        if (this.f56337hw == null) {
            this.f56337hw = (Vibrator) context.getSystemService("vibrator");
        }
        return this.f56337hw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fx */
    public boolean m60763fx() {
        int i = this.mAdInfo.status;
        return (i == 2 || i == 3) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private static C14207c m60756d(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C14207c) {
                return (C14207c) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static void m60759e(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C14202a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    @NonNull
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f56336bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f56336bz.m63937b(interfaceC13757b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.f56348pv = videoPlayListener;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void startVideo() {
        C13243f c13243f = this.f56346pt;
        if (c13243f != null) {
            c13243f.setPlayState(1);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void pauseVideo() {
        C13243f c13243f = this.f56346pt;
        if (c13243f != null) {
            c13243f.setPlayState(2);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void stopVideo() {
        C13243f c13243f = this.f56346pt;
        if (c13243f != null) {
            c13243f.setPlayState(3);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final boolean enableRotate() {
        AdMatrixInfo.RotateInfo rotateInfoM69021dN = C15133b.m69021dN(this.mAdTemplate);
        return rotateInfoM69021dN != null && rotateInfoM69021dN.enable;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final View getRotateView(Context context) {
        if (this.f56352pz == null) {
            C13242a c13242a = new C13242a(context);
            this.f56352pz = c13242a;
            c13242a.m60855fY();
            NativeAdMonitor.m60870fF();
            NativeAdMonitor.m60869fE();
        }
        return this.f56352pz;
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final View getVideoView2(Context context, boolean z) {
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        return getVideoView2(context, new KsAdVideoPlayConfig.Builder().videoSoundEnable(z).build());
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    @Nullable
    public final View getVideoView2(Context context, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl;
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        try {
            Context contextWrapContextIfNeed = C15668m.wrapContextIfNeed(context);
            if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
                kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            } else {
                kSAdVideoPlayConfigImpl = new KSAdVideoPlayConfigImpl();
            }
            if (C15132a.m68925cY(this.mAdInfo)) {
                return m60736a(contextWrapContextIfNeed, kSAdVideoPlayConfigImpl);
            }
            return m60747b(contextWrapContextIfNeed, kSAdVideoPlayConfigImpl);
        } catch (Throwable th) {
            RuntimeException runtimeException = new RuntimeException("getVideoView fail--context:" + context.getClass().getName() + "--classloader:" + context.getClassLoader().getClass().getName());
            if (C15472o.m70427Gs().m70445Fu()) {
                runtimeException.addSuppressed(th);
                C13589a.reportSdkCaughtException(runtimeException);
                return null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private View m60736a(Context context, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        InterfaceC13780a interfaceC13780a = (InterfaceC13780a) C14513d.m67002f(InterfaceC13780a.class);
        if (interfaceC13780a == null || !interfaceC13780a.mo63972tu()) {
            return null;
        }
        if (this.f56347pu == null) {
            C13241e c13241e = new C13241e(context);
            this.f56347pu = c13241e;
            c13241e.setInnerAdInteractionListener(this.f56341pD);
            this.f56347pu.setVideoPlayListener(this.f56340pC);
            this.f56347pu.m60841a(context, this.mAdTemplate, this.mApkDownloadHelper, kSAdVideoPlayConfigImpl);
        }
        return this.f56347pu;
    }

    /* JADX INFO: renamed from: b */
    private View m60747b(Context context, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        if (TextUtils.isEmpty(getVideoUrl())) {
            C14994c.m68256w("KsNativeAdControl", "videoUrl is empty");
            return null;
        }
        if (this.f56346pt == null) {
            C13243f c13243f = new C13243f(context);
            this.f56346pt = c13243f;
            c13243f.setInnerAdInteractionListener(this.f56341pD);
            this.f56346pt.setVideoPlayListener(this.f56340pC);
            this.f56346pt.m60863a(this.mAdTemplate, this.mApkDownloadHelper, kSAdVideoPlayConfigImpl);
        }
        return this.f56346pt;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f56341pD.onDownloadTipsDialogDismiss();
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        a aVar = this.f56341pD;
        if (aVar != null) {
            aVar.onDownloadTipsDialogShow();
        }
    }
}
