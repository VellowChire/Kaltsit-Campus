package com.tmall.campus.p1481ad.takuad.insertad.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.insertad.track.TakuInsertAdTracker;
import com.tmall.campus.p1481ad.ubixad.insertad.enums.InsertAdStatus;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.widget.LoadingPopup;
import com.tmall.campus.utils.AppInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuInsertAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b$\u0010\u000fJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\rR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/insertad/util/TakuInsertAd;", "", "", "source", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "loadAd", "(Ljava/lang/String;Landroid/content/Context;)V", "Lkotlin/Function1;", "Lcom/tmall/campus/ad/ubixad/insertad/enums/InsertAdStatus;", "listener", "setOnInsertAdListener", "(Lkotlin/jvm/functions/Function1;)V", "unRegisterListener", "()V", "destroy", "showAd", "(Landroid/content/Context;Ljava/lang/String;)V", "programNode", "findInsertId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/ui/widget/LoadingPopup;", "loading$delegate", "Lkotlin/Lazy;", "getLoading", "()Lcom/tmall/campus/ui/widget/LoadingPopup;", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "insertAdListener", "Lkotlin/jvm/functions/Function1;", "getInsertAdListener", "()Lkotlin/jvm/functions/Function1;", "setInsertAdListener", "Lcom/anythink/interstitial/api/ATInterstitial;", "mInterstitialAd", "Lcom/anythink/interstitial/api/ATInterstitial;", "<init>", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuInsertAd {

    @Nullable
    public Function1<? super InsertAdStatus, Unit> insertAdListener;

    /* JADX INFO: renamed from: loading$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy loading = LazyKt__LazyJVMKt.lazy(new Function0<LoadingPopup>() { // from class: com.tmall.campus.ad.takuad.insertad.util.TakuInsertAd$loading$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LoadingPopup invoke() {
            return new LoadingPopup();
        }
    });

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public ATInterstitial mInterstitialAd;

    public final LoadingPopup getLoading() {
        return (LoadingPopup) this.loading.getValue();
    }

    @Nullable
    public final Function1<InsertAdStatus, Unit> getInsertAdListener() {
        return this.insertAdListener;
    }

    public final void loadAd(@NotNull final String source, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        getLoading().showLoading(context, false);
        ATInterstitial aTInterstitial = new ATInterstitial(AppInfo.INSTANCE.getApplication(), findInsertId(source));
        aTInterstitial.setAdListener(new ATInterstitialListener() { // from class: com.tmall.campus.ad.takuad.insertad.util.TakuInsertAd$loadAd$1$1
            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdVideoEnd(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdVideoStart(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdLoaded() {
                Logger.e$default(Logger.INSTANCE, "TakuInsertAd", "onAdLoadSuccess", null, 4, null);
                TakuInsertAdTracker.INSTANCE.loadAdSuccess(source, "onAdLoadSuccess", "loadNow");
                this.showAd(context, source);
                Function1<InsertAdStatus, Unit> insertAdListener = this.getInsertAdListener();
                if (insertAdListener != null) {
                    insertAdListener.invoke(InsertAdStatus.LOADSUCCESS);
                }
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdLoadFail(@NotNull AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                this.getLoading().hideLoading();
                Logger.e$default(Logger.INSTANCE, "TakuInsertAd", "onInterstitialAdLoadFail: " + adError.getFullErrorInfo(), null, 4, null);
                TakuInsertAdTracker.INSTANCE.loadAdFailed(source, "onInterstitialAdLoadFail: " + adError.getFullErrorInfo(), "loadNow");
                Function1<InsertAdStatus, Unit> insertAdListener = this.getInsertAdListener();
                if (insertAdListener != null) {
                    insertAdListener.invoke(InsertAdStatus.ERROR);
                }
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdClicked(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuInsertAd", "onInterstitialAdClicked", null, 4, null);
                TakuInsertAdTracker.INSTANCE.clickAd(source, "onInterstitialAdClicked", "loadNow");
                Function1<InsertAdStatus, Unit> insertAdListener = this.getInsertAdListener();
                if (insertAdListener != null) {
                    insertAdListener.invoke(InsertAdStatus.CLICK);
                }
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdShow(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuInsertAd", "onInterstitialAdShow：" + atAdInfo, null, 4, null);
                TakuInsertAdTracker.INSTANCE.showAdSuccess(source, "onInterstitialAdShow：" + atAdInfo, "loadNow");
                Function1<InsertAdStatus, Unit> insertAdListener = this.getInsertAdListener();
                if (insertAdListener != null) {
                    insertAdListener.invoke(InsertAdStatus.EXPOSURE);
                }
                ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, source, null, 2, null);
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdClose(@NotNull ATAdInfo atAdInfo) {
                Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                Logger.e$default(Logger.INSTANCE, "TakuInsertAd", "onInterstitialAdClose", null, 4, null);
                TakuInsertAdTracker.INSTANCE.closeAd(source, "onInterstitialAdClose", "loadNow");
                Function1<InsertAdStatus, Unit> insertAdListener = this.getInsertAdListener();
                if (insertAdListener != null) {
                    insertAdListener.invoke(InsertAdStatus.DISMISS);
                }
            }

            @Override // com.anythink.interstitial.api.ATInterstitialListener
            public void onInterstitialAdVideoError(@NotNull AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                Logger.INSTANCE.m78659e("TakuInsertAd", "onInterstitialAdVideoError: " + adError.getFullErrorInfo(), "loadNow");
            }
        });
        this.mInterstitialAd = aTInterstitial;
        aTInterstitial.load();
    }

    public final void showAd(Context context, String source) {
        ATInterstitial aTInterstitial;
        Unit unit = null;
        ATInterstitial.entryAdScenario(source, null);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            getLoading().hideLoading();
            ATInterstitial aTInterstitial2 = this.mInterstitialAd;
            if (aTInterstitial2 != null && aTInterstitial2.isAdReady() && (aTInterstitial = this.mInterstitialAd) != null) {
                aTInterstitial.show(activity);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            getLoading().hideLoading();
        }
    }

    public final String findInsertId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }

    public final void setOnInsertAdListener(@Nullable Function1<? super InsertAdStatus, Unit> listener) {
        this.insertAdListener = listener;
    }

    public final void unRegisterListener() {
        this.insertAdListener = null;
    }

    public final void destroy() {
        this.mInterstitialAd = null;
        getLoading().clear();
    }
}
