package com.beizi.fusion;

import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.model.UnifiedAdDownloadAppInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface NativeUnifiedAdResponse {
    String getActionText();

    String getAdLogoUrl();

    String getDescription();

    UnifiedAdDownloadAppInfo getDownloadAppInfo();

    int getECPM();

    String getIconUrl();

    String getImageUrl();

    List<String> getImgList();

    int getMaterialType();

    String getTitle();

    View getVideoView();

    ViewGroup getViewContainer();

    boolean isVideo();

    void registerDownloadAppInfoClickEvent(View view);

    void registerViewForInteraction(List<View> list);
}
