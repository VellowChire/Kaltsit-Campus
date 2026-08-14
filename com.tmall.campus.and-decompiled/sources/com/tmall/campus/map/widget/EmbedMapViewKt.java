package com.tmall.campus.map.widget;

import com.tmall.campus.map.bean.MarkerInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmbedMapView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"currZoomLevel", "", "getCurrZoomLevel", "()Ljava/lang/Float;", "setCurrZoomLevel", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "originMarkers", "", "Lcom/tmall/campus/map/bean/MarkerInfo;", "getOriginMarkers", "()Ljava/util/List;", "originMarkers$delegate", "Lkotlin/Lazy;", "campus_map_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class EmbedMapViewKt {

    @NotNull
    public static final Lazy originMarkers$delegate = LazyKt__LazyJVMKt.lazy(new Function0<List<MarkerInfo>>() { // from class: com.tmall.campus.map.widget.EmbedMapViewKt$originMarkers$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<MarkerInfo> invoke() {
            return new ArrayList();
        }
    });

    @Nullable
    public static Float currZoomLevel = Float.valueOf(16.0f);

    @NotNull
    public static final List<MarkerInfo> getOriginMarkers() {
        return (List) originMarkers$delegate.getValue();
    }

    @Nullable
    public static final Float getCurrZoomLevel() {
        return currZoomLevel;
    }

    public static final void setCurrZoomLevel(@Nullable Float f) {
        currZoomLevel = f;
    }
}
