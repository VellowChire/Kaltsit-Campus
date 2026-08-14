package com.tmall.campus.map.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.Marker;
import com.anythink.core.common.p157m.C4913q;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.R$id;
import com.tmall.campus.map.R$layout;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CInfoWindowAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/map/widget/CInfoWindowAdapter;", "Lcom/amap/api/maps/AMap$InfoWindowAdapter;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "getInfoContents", "Landroid/view/View;", "marker", "Lcom/amap/api/maps/model/Marker;", "getInfoWindow", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCInfoWindowAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CInfoWindowAdapter.kt\ncom/tmall/campus/map/widget/CInfoWindowAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,49:1\n1#2:50\n169#3,2:51\n*S KotlinDebug\n*F\n+ 1 CInfoWindowAdapter.kt\ncom/tmall/campus/map/widget/CInfoWindowAdapter\n*L\n37#1:51,2\n*E\n"})
public final class CInfoWindowAdapter implements AMap.InfoWindowAdapter {

    @NotNull
    public final Context context;

    @Override // com.amap.api.maps.AMap.InfoWindowAdapter
    @Nullable
    public View getInfoContents(@Nullable Marker marker) {
        return null;
    }

    public CInfoWindowAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amap.api.maps.AMap.InfoWindowAdapter
    @Nullable
    public View getInfoWindow(@Nullable Marker marker) {
        String strRgbaToArgb;
        String strRgbaToArgb2;
        String color;
        String bgColor;
        Integer padding;
        Integer borderRadius;
        StringBuilder sb = new StringBuilder();
        sb.append("getInfoWindow: ");
        sb.append(marker);
        sb.append(' ');
        sb.append(marker != null ? Integer.valueOf(marker.getPeriod()) : null);
        Log.d("CInfoWindowAdapter", sb.toString());
        MarkerInfo markerInfo = EmbedMapViewKt.getOriginMarkers().get((marker != null ? marker.getPeriod() : 0) + C4913q.f15306l);
        MarkerInfo.CallOut callout = markerInfo.getCallout();
        float dp = UnitExtensionsKt.getDp((callout == null || (borderRadius = callout.getBorderRadius()) == null) ? 5 : borderRadius.intValue());
        MarkerInfo.CallOut callout2 = markerInfo.getCallout();
        float dp2 = UnitExtensionsKt.getDp((callout2 == null || (padding = callout2.getPadding()) == null) ? 7 : padding.intValue());
        Resource resource = Resource.INSTANCE;
        MarkerInfo.CallOut callout3 = markerInfo.getCallout();
        if (callout3 == null || (bgColor = callout3.getBgColor()) == null || (strRgbaToArgb = ResourceUtils.INSTANCE.rgbaToArgb(bgColor)) == null) {
            strRgbaToArgb = "#000000CC";
        }
        int iSafeParseColor$default = Resource.safeParseColor$default(resource, strRgbaToArgb, 0, 2, null);
        MarkerInfo.CallOut callout4 = markerInfo.getCallout();
        if (callout4 == null || (color = callout4.getColor()) == null || (strRgbaToArgb2 = ResourceUtils.INSTANCE.rgbaToArgb(color)) == null) {
            strRgbaToArgb2 = "#FFFFFF";
        }
        int iSafeParseColor$default2 = Resource.safeParseColor$default(resource, strRgbaToArgb2, 0, 2, null);
        MarkerInfo.CallOut callout5 = markerInfo.getCallout();
        String content = callout5 != null ? callout5.getContent() : null;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iSafeParseColor$default);
        gradientDrawable.setCornerRadii(new float[]{dp, dp, dp, dp, dp, dp, dp, dp});
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.view_info_window, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        int i = (int) dp2;
        viewInflate.setPadding(i, i, i, i);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_content);
        textView.setText(content);
        textView.setTextColor(iSafeParseColor$default2);
        viewInflate.setBackground(gradientDrawable);
        return viewInflate;
    }
}
