package com.tmall.campus.map.service;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.bean.LatLon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ILocationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/map/service/ILocationService;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "timeout", "Lcom/tmall/campus/map/bean/LatLon;", "getMyLocation", "(Landroid/content/Context;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "listener", "getMyLocationByThirdParty", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "latLon1", "latLon2", "", "calculateDistance", "(Lcom/tmall/campus/map/bean/LatLon;Lcom/tmall/campus/map/bean/LatLon;)F", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface ILocationService {
    float calculateDistance(@NotNull LatLon latLon1, @NotNull LatLon latLon2);

    @Nullable
    Object getMyLocation(@NotNull Context context, long j, @NotNull Continuation<? super LatLon> continuation);

    @Nullable
    Object getMyLocationByThirdParty(@NotNull Context context, @Nullable Function1<? super LatLon, Unit> function1, @NotNull Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: ILocationService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getMyLocation$default(ILocationService iLocationService, Context context, long j, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyLocation");
            }
            if ((i & 2) != 0) {
                j = 2000;
            }
            return iLocationService.getMyLocation(context, j, continuation);
        }
    }
}
