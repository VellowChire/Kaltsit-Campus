package com.tmall.campus.map.wrapper.impl;

import android.content.Context;
import com.amap.api.maps.AMap;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.wrapper.MapWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: POISearch.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/POISearch;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "keyword", DistrictSearchQuery.KEYWORDS_CITY, "", "Lcom/amap/api/services/help/Tip;", "getInputTips", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/amap/api/maps/AMap;", AtomString.ATOM_EXT_map, "<init>", "(Lcom/amap/api/maps/AMap;)V", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class POISearch extends MapWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POISearch(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Nullable
    public final Object getInputTips(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<? extends Tip>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        InputtipsQuery inputtipsQuery = new InputtipsQuery(str, str2);
        inputtipsQuery.setCityLimit(true);
        Inputtips inputtips = new Inputtips(context, inputtipsQuery);
        inputtips.setInputtipsListener(new Inputtips.InputtipsListener() { // from class: com.tmall.campus.map.wrapper.impl.POISearch$getInputTips$2$1
            @Override // com.amap.api.services.help.Inputtips.InputtipsListener
            public final void onGetInputtips(List<Tip> list, int i) {
                if (i == 1000) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(list));
                } else {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(null));
                }
            }
        });
        inputtips.requestInputtipsAsyn();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
