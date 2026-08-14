package com.beizi.fusion.unified;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface BZUnifiedAdResponse {
    String getActionText();

    String getAdBrand();

    String getCreativeId();

    String getDeeplink();

    String getDesc();

    BZUnifiedAdDownloadAppInfo getDownloadAppInfo();

    String getDownloadUrl();

    int getEcpm();

    BZUnifiedAdImageInfo getIcon();

    BZUnifiedAdImageInfo getImage();

    List<BZUnifiedAdImageInfo> getImageList();

    int getImageMode();

    int getInteractionType();

    String getLandingPage();

    BZUnifiedAdImageInfo getLogo();

    String getTitle();

    BZUnifiedAdVideoInfo getVideo();
}
