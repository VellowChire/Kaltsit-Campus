package com.tmall.campus.p1481ad.takuad.insertad;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.anythink.interstitial.api.ATInterstitial;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.takuad.insertad.util.TakuInsertAd;
import com.tmall.campus.p1481ad.takuad.insertad.util.TakuInsertPreloadAd;
import com.tmall.campus.p1481ad.ubixad.insertad.enums.InsertAdStatus;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TakuInsertAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/insertad/TakuInsertAdManager;", "", "()V", "insertAdCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/anythink/interstitial/api/ATInterstitial;", "getInsertAdCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "insertAdInstances", "", "Lcom/tmall/campus/ad/takuad/insertad/util/TakuInsertAd;", "isRewardVerify", "", "destroy", "", "loadNativeInsertAd", "source", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "loadWebViewInsertAd", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "loadWeexInsertAd", "preloadNativeInsertAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInsertAdCache", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TakuInsertAdManager {
    public static volatile boolean isRewardVerify;

    @NotNull
    public static final TakuInsertAdManager INSTANCE = new TakuInsertAdManager();

    @NotNull
    public static final List<TakuInsertAd> insertAdInstances = new ArrayList();

    @NotNull
    public static final ConcurrentHashMap<String, ATInterstitial> insertAdCache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager$preloadNativeInsertAd$1 */
    /* JADX INFO: compiled from: TakuInsertAdManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager", m86453f = "TakuInsertAdManager.kt", m86454i = {0}, m86455l = {82}, m86456m = "preloadNativeInsertAd", m86457n = {"source"}, m86458s = {"L$0"})
    public static final class C211221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C211221(Continuation<? super C211221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TakuInsertAdManager.this.preloadNativeInsertAd(null, null, this);
        }
    }

    @NotNull
    public final ConcurrentHashMap<String, ATInterstitial> getInsertAdCache() {
        return insertAdCache;
    }

    public final void loadWebViewInsertAd(@NotNull String source, @NotNull final WVCallBackContext callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TakuInsertAd takuInsertAd = new TakuInsertAd();
        Context context = callback.getWebview().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        takuInsertAd.loadAd(source, context);
        insertAdInstances.add(takuInsertAd);
        takuInsertAd.setOnInsertAdListener(new Function1<InsertAdStatus, Unit>() { // from class: com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager.loadWebViewInsertAd.1

            /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager$loadWebViewInsertAd$1$WhenMappings */
            /* JADX INFO: compiled from: TakuInsertAdManager.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[InsertAdStatus.values().length];
                    try {
                        iArr[InsertAdStatus.DISMISS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[InsertAdStatus.EXPOSURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[InsertAdStatus.SHOWERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[InsertAdStatus.ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InsertAdStatus insertAdStatus) {
                invoke2(insertAdStatus);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InsertAdStatus insertAdStatus) {
                Intrinsics.checkNotNullParameter(insertAdStatus, "insertAdStatus");
                int i = WhenMappings.$EnumSwitchMapping$0[insertAdStatus.ordinal()];
                if (i == 1) {
                    if (TakuInsertAdManager.isRewardVerify) {
                        WindVaneExtensionsKt.safeSuccess(callback, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
                    } else {
                        WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
                    }
                    TakuInsertAdManager.isRewardVerify = false;
                    return;
                }
                if (i == 2) {
                    TakuInsertAdManager.isRewardVerify = true;
                } else if (i == 3) {
                    WindVaneExtensionsKt.safeError(callback, (String) null);
                } else {
                    if (i != 4) {
                        return;
                    }
                    WindVaneExtensionsKt.safeError(callback, (String) null);
                }
            }
        });
    }

    public final void loadWeexInsertAd(@NotNull String source, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        TakuInsertAd takuInsertAd = new TakuInsertAd();
        takuInsertAd.loadAd(source, context);
        insertAdInstances.add(takuInsertAd);
        takuInsertAd.setOnInsertAdListener(new Function1<InsertAdStatus, Unit>() { // from class: com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager.loadWeexInsertAd.1

            /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.insertad.TakuInsertAdManager$loadWeexInsertAd$1$WhenMappings */
            /* JADX INFO: compiled from: TakuInsertAdManager.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[InsertAdStatus.values().length];
                    try {
                        iArr[InsertAdStatus.DISMISS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[InsertAdStatus.EXPOSURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InsertAdStatus insertAdStatus) {
                invoke2(insertAdStatus);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InsertAdStatus insertAdStatus) {
                Intrinsics.checkNotNullParameter(insertAdStatus, "insertAdStatus");
                int i = WhenMappings.$EnumSwitchMapping$0[insertAdStatus.ordinal()];
                if (i == 1) {
                    TakuInsertAdManager.isRewardVerify = false;
                } else {
                    if (i != 2) {
                        return;
                    }
                    TakuInsertAdManager.isRewardVerify = true;
                }
            }
        });
    }

    public final void loadNativeInsertAd(@NotNull String source, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        TakuInsertAd takuInsertAd = new TakuInsertAd();
        takuInsertAd.loadAd(source, context);
        insertAdInstances.add(takuInsertAd);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object preloadNativeInsertAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super Boolean> continuation) {
        C211221 c211221;
        if (continuation instanceof C211221) {
            c211221 = (C211221) continuation;
            int i = c211221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c211221.label = i - Integer.MIN_VALUE;
            } else {
                c211221 = new C211221(continuation);
            }
        }
        Object objLoadAd = c211221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c211221.label;
        boolean z = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLoadAd);
                TakuInsertPreloadAd takuInsertPreloadAd = TakuInsertPreloadAd.INSTANCE;
                c211221.L$0 = str;
                c211221.label = 1;
                objLoadAd = takuInsertPreloadAd.loadAd(str, context, c211221);
                if (objLoadAd == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c211221.L$0;
                ResultKt.throwOnFailure(objLoadAd);
            }
            ATInterstitial aTInterstitial = (ATInterstitial) objLoadAd;
            insertAdCache.put(str, aTInterstitial);
            if (aTInterstitial != null) {
                z = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Boxing.boxBoolean(z);
    }

    public final void showInsertAdCache(@NotNull String source, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ConcurrentHashMap<String, ATInterstitial> concurrentHashMap = insertAdCache;
            ATInterstitial aTInterstitial = concurrentHashMap.get(source);
            if (aTInterstitial != null) {
                aTInterstitial.show(activity);
            }
            if (concurrentHashMap.remove(source) != null) {
                return;
            }
        }
        insertAdCache.remove(source);
    }

    public final void destroy() {
        isRewardVerify = false;
        for (TakuInsertAd takuInsertAd : insertAdInstances) {
            takuInsertAd.unRegisterListener();
            takuInsertAd.destroy();
        }
        insertAdInstances.clear();
    }
}
