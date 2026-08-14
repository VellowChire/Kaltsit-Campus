package com.taobao.android;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public interface AliUrlImageViewInterface {
    void failListener(AliImageListener<AliImageFailEvent> listener);

    AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName);

    AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName, int bizId);

    AliImageStrategyConfigBuilderInterface newImageStrategyConfigBuilder(String bizName, String bizIdStr);

    void setAutoRelease(boolean enabled);

    void setCornerRadius(float leftTop, float rightTop, float leftBottom, float rightBottom);

    void setDarkModeOverlay(boolean needOverlay, int alpha);

    void setEnableSizeInLayoutParams(boolean enabled);

    void setErrorImageResId(int id);

    void setImageUrl(String url);

    void setImageUrl(String url, AliImageOptions options);

    void setOrientation(int orientation);

    void setPlaceHoldForeground(Drawable d);

    void setPlaceHoldImageResId(int id);

    void setPriorityModuleName(String name);

    void setRatio(float ratio);

    void setReusableImageShape(boolean enabled);

    void setShape(int shapeType);

    void setSkipAutoSize(boolean b);

    void setStrategyConfig(Object config);

    void setStrokeColor(int strokeColor);

    void setStrokeWidth(float strokeWidth);

    void succListener(AliImageListener<AliImageSuccEvent> listener);
}
