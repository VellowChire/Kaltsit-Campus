package p007cj.mobile.adsdk.lib.interf;

import java.util.List;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.model.PtgImageInfo;

/* JADX INFO: loaded from: classes.dex */
public interface NativeAdvertData {
    void destroy();

    int getAction();

    int getAid();

    AppInfo getApp();

    String getBrand();

    String getButtonText();

    String getDesc();

    long getDuration();

    int getHeight();

    List<PtgImageInfo> getImageList();

    String getLandUrl();

    String getLogo();

    String getMaterialId();

    String getMime();

    String getStyle();

    String getTitle();

    int getType();

    String getVideoCover();

    String getVideoUrl();

    int getWidth();

    boolean isSupportShake();
}
