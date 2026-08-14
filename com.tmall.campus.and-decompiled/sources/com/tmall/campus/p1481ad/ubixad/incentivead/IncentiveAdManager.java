package com.tmall.campus.p1481ad.ubixad.incentivead;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.tmall.campus.configcenter.ConfigUtils;
import com.ubixnow.adtype.reward.api.UMNRewardAd;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IncentiveAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/incentivead/IncentiveAdManager;", "", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/ubixnow/adtype/reward/api/UMNRewardAd;", "rewardAdCache", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "", "isLoadError", "Z", "isPreload$delegate", "Lkotlin/Lazy;", "isPreload", "()Z", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIncentiveAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IncentiveAdManager.kt\ncom/tmall/campus/ad/ubixad/incentivead/IncentiveAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public final class IncentiveAdManager {

    @Nullable
    public static WVCallBackContext callback;
    public static boolean isLoadError;

    @NotNull
    public static final IncentiveAdManager INSTANCE = new IncentiveAdManager();

    @NotNull
    public static final CopyOnWriteArrayList<UMNRewardAd> rewardAdCache = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: isPreload$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy isPreload = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tmall.campus.ad.ubixad.incentivead.IncentiveAdManager$isPreload$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(ConfigUtils.readBoolConfig("advertisement_ubix_enable_prepareLoad", true));
        }
    });
}
