package com.taobao.android.tbabilitykit.p1464dx.pop;

import com.alibaba.ability.map.IMapBuilder;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.megadesign.p1456dx.view.DXMALottieViewWidgetNode;
import com.taobao.android.megadesign.p1456dx.view.DXMarqueeTextViewWidgetNode;
import com.taobao.android.megadesign.p1456dx.view.DXMegaVideoWidgetNode;
import com.taobao.android.megadesign.p1456dx.view.DXTBScrollerLayoutPlus;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaDesignDxNsBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaDesignDxNsBuilder implements IMapBuilder<IDXBuilderWidgetNode> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String NAME_SPACE_MEGA_DESIGN = "NAME_SPACE_MEGA_DESIGN";

    /* JADX INFO: compiled from: MegaDesignDxNsBuilder.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.alibaba.ability.map.IMapBuilder
    @NotNull
    public Map<String, IDXBuilderWidgetNode> buildMap() {
        try {
            return MapsKt__MapsKt.mapOf(TuplesKt.m86450to(String.valueOf(DXMegaVideoWidgetNode.INSTANCE.getDXMEGAVIDEOVIEW_MEGAVIDEOVIEW()), new DXMegaVideoWidgetNode.Builder()), TuplesKt.m86450to(String.valueOf(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_MALOTTIEVIEW), new DXMALottieViewWidgetNode.Builder()), TuplesKt.m86450to(String.valueOf(DXMarqueeTextViewWidgetNode.DXORDERMARQUEETEXTVIEW_ORDERMARQUEETEXTVIEW), new DXMarqueeTextViewWidgetNode.Builder()), TuplesKt.m86450to(String.valueOf(DXTBScrollerLayoutPlus.DXTBORDERSCROLLERLAYOUT_TBORDERSCROLLERLAYOUT), new DXTBScrollerLayoutPlus.Builder()));
        } catch (NoClassDefFoundError unused) {
            return MapsKt__MapsKt.emptyMap();
        }
    }
}
