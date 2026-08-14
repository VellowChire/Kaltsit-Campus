package com.tmall.campus.map.widget;

import android.content.Context;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DistanceItem;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.bean.DirectionType;
import com.tmall.campus.map.bean.MarkerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DistanceHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u0018\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R8\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/map/widget/DistanceHelper;", "Lcom/amap/api/services/route/DistanceSearch$OnDistanceSearchListener;", "", "startQueryDistance", "()V", "Lcom/amap/api/services/route/DistanceResult;", "distanceResult", "", "errorCode", "onDistanceSearched", "(Lcom/amap/api/services/route/DistanceResult;I)V", "Lcom/tmall/campus/map/bean/DirectionType;", Constants.KEY_MODE, "Lcom/tmall/campus/map/bean/DirectionType;", "Lcom/amap/api/services/route/DistanceSearch;", "distanceSearch", "Lcom/amap/api/services/route/DistanceSearch;", "Lcom/amap/api/services/core/LatLonPoint;", "fromPoint", "Lcom/amap/api/services/core/LatLonPoint;", "", "targetPointList", "Ljava/util/List;", "Lkotlin/Function1;", "", "onDistanceResultReturn", "Lkotlin/jvm/functions/Function1;", "getOnDistanceResultReturn", "()Lkotlin/jvm/functions/Function1;", "setOnDistanceResultReturn", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/map/bean/MarkerInfo;", "from", "targetList", "<init>", "(Landroid/content/Context;Lcom/tmall/campus/map/bean/MarkerInfo;Ljava/util/List;Lcom/tmall/campus/map/bean/DirectionType;)V", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDistanceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DistanceHelper.kt\ncom/tmall/campus/map/widget/DistanceHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1855#2,2:53\n1549#2:55\n1620#2,3:56\n*S KotlinDebug\n*F\n+ 1 DistanceHelper.kt\ncom/tmall/campus/map/widget/DistanceHelper\n*L\n23#1:53,2\n43#1:55\n43#1:56,3\n*E\n"})
public final class DistanceHelper implements DistanceSearch.OnDistanceSearchListener {

    @NotNull
    public final DistanceSearch distanceSearch;

    @NotNull
    public LatLonPoint fromPoint;

    @Nullable
    public final DirectionType mode;

    @Nullable
    public Function1<? super List<Integer>, Unit> onDistanceResultReturn;

    @NotNull
    public final List<LatLonPoint> targetPointList;

    /* JADX INFO: compiled from: DistanceHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DirectionType.values().length];
            try {
                iArr[DirectionType.WALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DistanceHelper(@NotNull Context context, @NotNull MarkerInfo from, @NotNull List<MarkerInfo> targetList, @Nullable DirectionType directionType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(targetList, "targetList");
        this.mode = directionType;
        DistanceSearch distanceSearch = new DistanceSearch(context);
        this.distanceSearch = distanceSearch;
        this.targetPointList = new ArrayList();
        distanceSearch.setDistanceSearchListener(this);
        this.fromPoint = new LatLonPoint(from.getLatitude(), from.getLongitude());
        for (MarkerInfo markerInfo : targetList) {
            this.targetPointList.add(new LatLonPoint(markerInfo.getLatitude(), markerInfo.getLongitude()));
        }
    }

    public final void setOnDistanceResultReturn(@Nullable Function1<? super List<Integer>, Unit> function1) {
        this.onDistanceResultReturn = function1;
    }

    public final void startQueryDistance() {
        DistanceSearch.DistanceQuery distanceQuery = new DistanceSearch.DistanceQuery();
        distanceQuery.setDestination(this.fromPoint);
        distanceQuery.setOrigins(this.targetPointList);
        DirectionType directionType = this.mode;
        int i = 1;
        if (directionType != null && WhenMappings.$EnumSwitchMapping$0[directionType.ordinal()] == 1) {
            i = 3;
        }
        distanceQuery.setType(i);
        this.distanceSearch.calculateRouteDistanceAsyn(distanceQuery);
    }

    @Override // com.amap.api.services.route.DistanceSearch.OnDistanceSearchListener
    public void onDistanceSearched(@Nullable DistanceResult distanceResult, int errorCode) {
        if (errorCode == 1000) {
            if (distanceResult != null) {
                Intrinsics.checkNotNullExpressionValue(distanceResult.getDistanceResults(), "getDistanceResults(...)");
                if (!r4.isEmpty()) {
                    List<DistanceItem> distanceResults = distanceResult.getDistanceResults();
                    Intrinsics.checkNotNull(distanceResults);
                    List<DistanceItem> list = distanceResults;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf((int) ((DistanceItem) it.next()).getDistance()));
                    }
                    Function1<? super List<Integer>, Unit> function1 = this.onDistanceResultReturn;
                    if (function1 != null) {
                        function1.invoke(arrayList);
                        return;
                    }
                    return;
                }
            }
            Function1<? super List<Integer>, Unit> function12 = this.onDistanceResultReturn;
            if (function12 != null) {
                function12.invoke(null);
                return;
            }
            return;
        }
        Function1<? super List<Integer>, Unit> function13 = this.onDistanceResultReturn;
        if (function13 != null) {
            function13.invoke(null);
        }
    }
}
