package com.tmall.campus.p1481ad.ubixad.insertad;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.ubixad.insertad.util.InsertPreloadAd;
import com.ubixnow.adtype.interstital.api.UMNInterstitalAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InsertAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/insertad/InsertAdManager;", "", "", "source", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "preloadNativeInsertAd", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRewardVerify", "Z", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/ubixnow/adtype/interstital/api/UMNInterstitalAd;", "insertAdCache", "Ljava/util/concurrent/ConcurrentHashMap;", "getInsertAdCache", "()Ljava/util/concurrent/ConcurrentHashMap;", "setInsertAdCache", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "", "insertAdInstances", "Ljava/util/List;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class InsertAdManager {

    @NotNull
    public static final InsertAdManager INSTANCE = new InsertAdManager();

    @NotNull
    public static volatile ConcurrentHashMap<String, UMNInterstitalAd> insertAdCache = new ConcurrentHashMap<>();

    @NotNull
    public static final List<Object> insertAdInstances = new ArrayList();
    public static volatile boolean isRewardVerify;

    /* JADX INFO: renamed from: com.tmall.campus.ad.ubixad.insertad.InsertAdManager$preloadNativeInsertAd$1 */
    /* JADX INFO: compiled from: InsertAdManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.ubixad.insertad.InsertAdManager", m86453f = "InsertAdManager.kt", m86454i = {0}, m86455l = {65}, m86456m = "preloadNativeInsertAd", m86457n = {"source"}, m86458s = {"L$0"})
    public static final class C211311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C211311(Continuation<? super C211311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InsertAdManager.this.preloadNativeInsertAd(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object preloadNativeInsertAd(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super Boolean> continuation) {
        C211311 c211311;
        if (continuation instanceof C211311) {
            c211311 = (C211311) continuation;
            int i = c211311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c211311.label = i - Integer.MIN_VALUE;
            } else {
                c211311 = new C211311(continuation);
            }
        }
        Object objLoadAd = c211311.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c211311.label;
        boolean z = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLoadAd);
                InsertPreloadAd insertPreloadAd = InsertPreloadAd.INSTANCE;
                c211311.L$0 = str;
                c211311.label = 1;
                objLoadAd = insertPreloadAd.loadAd(str, context, c211311);
                if (objLoadAd == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c211311.L$0;
                ResultKt.throwOnFailure(objLoadAd);
            }
            UMNInterstitalAd uMNInterstitalAd = (UMNInterstitalAd) objLoadAd;
            insertAdCache.put(str, uMNInterstitalAd);
            if (uMNInterstitalAd != null) {
                z = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Boxing.boxBoolean(z);
    }
}
