package com.anythink.core.api;

import android.graphics.Bitmap;
import android.view.View;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IATThirdPartyMaterial {
    ATAdAppInfo getAdAppInfo();

    String getAdChoiceIconUrl();

    String getAdFrom();

    View getAdIconView();

    Bitmap getAdLogo();

    View getAdLogoView();

    View getAdMediaView(Object... objArr);

    String getAdType();

    IATAdvertiserInfoOperate getAdvertiserInfoOperate();

    String getAdvertiserName();

    int getAppCommentNum();

    double getAppPrice();

    View getCallToActionButton();

    String getCallToActionText();

    String getDescriptionText();

    String getDomain();

    int getDownloadProgress();

    int getDownloadStatus();

    String getIconImageUrl();

    List<String> getImageUrlList();

    int getMainImageHeight();

    String getMainImageUrl();

    int getMainImageWidth();

    int getNativeAdInteractionType();

    ATCustomVideo getNativeCustomVideo();

    int getNativeExpressHeight();

    int getNativeExpressWidth();

    int getNativeType();

    Map<String, Object> getNetworkInfoMap();

    View getRoateView(Map<String, Object> map, ATCompViewListener aTCompViewListener);

    View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener);

    View getSlideView(int i, int i2, int i3, ATShakeViewListener aTShakeViewListener);

    Double getStarRating();

    String getTitle();

    double getVideoDuration();

    int getVideoHeight();

    double getVideoProgress();

    String getVideoUrl();

    int getVideoWidth();

    String getWarning();

    boolean supportSetPermissionClickViewList();

    boolean supportSetPrivacyClickViewList();
}
