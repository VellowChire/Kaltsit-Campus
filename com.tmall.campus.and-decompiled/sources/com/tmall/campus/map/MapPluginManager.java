package com.tmall.campus.map;

import com.amap.api.location.AMapLocationClient;
import com.tmall.campus.map.widget.EmbedMapView;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MapPluginManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/map/MapPluginManager;", "", "()V", "init", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MapPluginManager {

    @NotNull
    public static final MapPluginManager INSTANCE = new MapPluginManager();

    public final void init() {
        AMapLocationClient.updatePrivacyAgree(AppInfo.getAppContext(), true);
        AMapLocationClient.updatePrivacyShow(AppInfo.getAppContext(), true, true);
        EmbedMapView.INSTANCE.register();
    }
}
