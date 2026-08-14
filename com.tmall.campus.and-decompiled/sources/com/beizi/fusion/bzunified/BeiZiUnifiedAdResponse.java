package com.beizi.fusion.bzunified;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.widget.BeiZiAdContainer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface BeiZiUnifiedAdResponse {
    void bindAdToView(Context context, BeiZiAdContainer beiZiAdContainer, List<View> list);

    String getAdLogoUrl();

    String getAppName();

    int getAppStatus();

    String getDesc();

    BeiZiUnifiedAdDownloadAppInfo getDownloadAppInfo();

    int getECPM();

    Map<String, Object> getExtraInfo();

    String getIconUrl();

    String getRewardTaskAction();

    String getTitle();

    boolean isValid();

    void setNativeADEventListener(BeiZiUnifiedAdEventListener beiZiUnifiedAdEventListener);
}
