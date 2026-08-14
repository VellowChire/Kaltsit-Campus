package com.tmall.campus.p1481ad.takuad.incentivead;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.util.Log;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.takuad.incentivead.enums.TakuIncentiveAdStatus;
import com.tmall.campus.p1481ad.takuad.incentivead.util.TakuIncentivePreloadAd;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TakuIncentiveAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010\u0015J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0013R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0004¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/incentivead/TakuIncentiveAdManager;", "", "", "enablePreload", "()Z", "", "programNode", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "setWVCallback", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "isValidAdExist", "(Ljava/lang/String;)Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "preloadIncentiveAd", "(Ljava/lang/String;Landroid/content/Context;)V", "showAd", "(Landroid/content/Context;)V", "destroy", "()V", "preloadNextAd", "", "Lcom/anythink/rewardvideo/api/ATRewardVideoAd;", "rewardAdCache", "Ljava/util/Map;", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "Ljava/lang/String;", "isPreload$delegate", "Lkotlin/Lazy;", "isPreload", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTakuIncentiveAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakuIncentiveAdManager.kt\ncom/tmall/campus/ad/takuad/incentivead/TakuIncentiveAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class TakuIncentiveAdManager {

    @NotNull
    public static final TakuIncentiveAdManager INSTANCE = new TakuIncentiveAdManager();

    @Nullable
    public static WVCallBackContext callback;

    /* JADX INFO: renamed from: isPreload$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy isPreload;

    @Nullable
    public static String programNode;

    @NotNull
    public static final Map<String, ATRewardVideoAd> rewardAdCache;

    static {
        Map<String, ATRewardVideoAd> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, ATRewardVideoAd>() { // from class: com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager$rewardAdCache$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(ATRewardVideoAd aTRewardVideoAd) {
                return super.containsValue((Object) aTRewardVideoAd);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof ATRewardVideoAd) {
                    return containsValue((ATRewardVideoAd) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, ATRewardVideoAd>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ ATRewardVideoAd get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            public /* bridge */ ATRewardVideoAd get(String str) {
                return (ATRewardVideoAd) super.get((Object) str);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            public /* bridge */ Set<Map.Entry<String, ATRewardVideoAd>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public final /* bridge */ ATRewardVideoAd getOrDefault(Object obj, ATRewardVideoAd aTRewardVideoAd) {
                return !(obj instanceof String) ? aTRewardVideoAd : getOrDefault((String) obj, aTRewardVideoAd);
            }

            public /* bridge */ ATRewardVideoAd getOrDefault(String str, ATRewardVideoAd aTRewardVideoAd) {
                return (ATRewardVideoAd) super.getOrDefault((Object) str, aTRewardVideoAd);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (ATRewardVideoAd) obj2);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<ATRewardVideoAd> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ ATRewardVideoAd remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ ATRewardVideoAd remove(String str) {
                return (ATRewardVideoAd) super.remove((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof ATRewardVideoAd)) {
                    return remove((String) obj, (ATRewardVideoAd) obj2);
                }
                return false;
            }

            public /* bridge */ boolean remove(String str, ATRewardVideoAd aTRewardVideoAd) {
                return super.remove((Object) str, (Object) aTRewardVideoAd);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<ATRewardVideoAd> values() {
                return getValues();
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(@Nullable Map.Entry<String, ATRewardVideoAd> eldest) {
                return size() > 1;
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        rewardAdCache = mapSynchronizedMap;
        isPreload = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager.isPreload.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConfigUtils.readBoolConfig("taku_incentive_enable_prepareLoad", true));
            }
        });
    }

    public final boolean isPreload() {
        return ((Boolean) isPreload.getValue()).booleanValue();
    }

    public final boolean enablePreload() {
        return isPreload();
    }

    public final void setWVCallback(@NotNull String programNode2, @NotNull WVCallBackContext callback2) {
        Intrinsics.checkNotNullParameter(programNode2, "programNode");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        programNode = programNode2;
        callback = callback2;
    }

    public final boolean isValidAdExist(@NotNull String programNode2) {
        Intrinsics.checkNotNullParameter(programNode2, "programNode");
        Map<String, ATRewardVideoAd> map = rewardAdCache;
        synchronized (map) {
            try {
                boolean z = true;
                if (!(!map.isEmpty())) {
                    return false;
                }
                ATRewardVideoAd aTRewardVideoAd = map.get(programNode2);
                if (aTRewardVideoAd == null || !aTRewardVideoAd.isAdReady()) {
                    map.remove(programNode2);
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }

    public final void preloadIncentiveAd(@NotNull String programNode2, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(programNode2, "programNode");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Map<String, ATRewardVideoAd> map = rewardAdCache;
            synchronized (map) {
                if (map.containsKey(programNode2)) {
                    ATRewardVideoAd aTRewardVideoAd = map.get(programNode2);
                    if (aTRewardVideoAd != null && aTRewardVideoAd.isAdReady()) {
                        return;
                    } else {
                        map.remove(programNode2);
                    }
                }
                Unit unit = Unit.INSTANCE;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C211182(programNode2, context, null), 3, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager$preloadIncentiveAd$2 */
    /* JADX INFO: compiled from: TakuIncentiveAdManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager$preloadIncentiveAd$2", m86453f = "TakuIncentiveAdManager.kt", m86454i = {}, m86455l = {99}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $programNode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211182(String str, Context context, Continuation<? super C211182> continuation) {
            super(2, continuation);
            this.$programNode = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211182(this.$programNode, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TakuIncentivePreloadAd takuIncentivePreloadAd = TakuIncentivePreloadAd.INSTANCE;
                takuIncentivePreloadAd.setOnIncentiveAdListener(new Function1<TakuIncentiveAdStatus, Unit>() { // from class: com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager.preloadIncentiveAd.2.1

                    /* JADX INFO: renamed from: com.tmall.campus.ad.takuad.incentivead.TakuIncentiveAdManager$preloadIncentiveAd$2$1$WhenMappings */
                    /* JADX INFO: compiled from: TakuIncentiveAdManager.kt */
                    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[TakuIncentiveAdStatus.values().length];
                            try {
                                iArr[TakuIncentiveAdStatus.CLOSE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[TakuIncentiveAdStatus.REWARD.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[TakuIncentiveAdStatus.VIDEOPLAYFAILED.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            try {
                                iArr[TakuIncentiveAdStatus.LOADFAILED.ordinal()] = 4;
                            } catch (NoSuchFieldError unused4) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TakuIncentiveAdStatus takuIncentiveAdStatus) {
                        invoke2(takuIncentiveAdStatus);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull TakuIncentiveAdStatus incentiveAdStatus) {
                        WVCallBackContext wVCallBackContext;
                        Intrinsics.checkNotNullParameter(incentiveAdStatus, "incentiveAdStatus");
                        int i2 = WhenMappings.$EnumSwitchMapping$0[incentiveAdStatus.ordinal()];
                        if (i2 == 1) {
                            WVCallBackContext wVCallBackContext2 = TakuIncentiveAdManager.callback;
                            if (wVCallBackContext2 != null) {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext2, (JSONObject) null);
                                return;
                            }
                            return;
                        }
                        if (i2 == 2) {
                            WVCallBackContext wVCallBackContext3 = TakuIncentiveAdManager.callback;
                            if (wVCallBackContext3 != null) {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext3, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
                                return;
                            }
                            return;
                        }
                        if (i2 != 3) {
                            if (i2 == 4 && (wVCallBackContext = TakuIncentiveAdManager.callback) != null) {
                                WindVaneExtensionsKt.safeError(wVCallBackContext, (String) null);
                                return;
                            }
                            return;
                        }
                        WVCallBackContext wVCallBackContext4 = TakuIncentiveAdManager.callback;
                        if (wVCallBackContext4 != null) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext4, (String) null);
                        }
                    }
                });
                String str = this.$programNode;
                Context context = this.$context;
                this.label = 1;
                obj = takuIncentivePreloadAd.preloadAd(str, context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ATRewardVideoAd aTRewardVideoAd = (ATRewardVideoAd) obj;
            if (aTRewardVideoAd != null) {
                String str2 = this.$programNode;
                synchronized (TakuIncentiveAdManager.rewardAdCache) {
                    TakuIncentiveAdManager.rewardAdCache.put(str2, aTRewardVideoAd);
                    Log.e("TakuIncentiveAdManager", "TakuIncentiveAdManager缓存广告成功，当前缓存数量: " + TakuIncentiveAdManager.rewardAdCache.size() + "，programNode: " + str2);
                    Unit unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void showAd(@NotNull Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, ATRewardVideoAd> map = rewardAdCache;
        synchronized (map) {
            try {
                if ((!map.isEmpty()) && (str = programNode) != null) {
                    ATRewardVideoAd aTRewardVideoAd = map.get(str);
                    if (aTRewardVideoAd != null && aTRewardVideoAd.isAdReady()) {
                        Activity activity = context instanceof Activity ? (Activity) context : null;
                        if (activity != null) {
                            ATRewardVideoAd aTRewardVideoAd2 = map.get(programNode);
                            if (aTRewardVideoAd2 != null) {
                                aTRewardVideoAd2.show(activity);
                            }
                            TypeIntrinsics.asMutableMap(map).remove(programNode);
                            INSTANCE.preloadNextAd(context);
                            Log.e("TakuIncentiveAdManager", "【展示成功】后预加载下一次广告");
                        }
                    } else {
                        TypeIntrinsics.asMutableMap(map).remove(programNode);
                        INSTANCE.preloadNextAd(context);
                        Log.e("TakuIncentiveAdManager", "【广告失效】后预加载下一次广告");
                    }
                } else {
                    INSTANCE.preloadNextAd(context);
                    Log.e("TakuIncentiveAdManager", "【没有预加载的广告可以展示】后预加载下一次广告");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void preloadNextAd(Context context) {
        String str = programNode;
        if (str != null) {
            INSTANCE.preloadIncentiveAd(str, context);
        }
    }

    public final void destroy() {
        Map<String, ATRewardVideoAd> map = rewardAdCache;
        synchronized (map) {
            map.clear();
            Unit unit = Unit.INSTANCE;
        }
        callback = null;
        TakuIncentivePreloadAd.INSTANCE.unRegisterListener();
    }
}
