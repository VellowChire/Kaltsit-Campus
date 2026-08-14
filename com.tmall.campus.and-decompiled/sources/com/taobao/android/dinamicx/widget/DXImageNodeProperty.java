package com.taobao.android.dinamicx.widget;

import android.graphics.drawable.Drawable;
import com.taobao.android.dinamicx.config.DXConfigCenter;

/* JADX INFO: loaded from: classes6.dex */
public class DXImageNodeProperty {
    String darkImageUrl;
    int enableSizeInLayoutParams;
    int expectedImageHeight;
    int expectedImageWidth;
    int imageBizId;
    String imageBiztype;
    String imageName;
    boolean needDarkModeOverlay;
    Drawable placeHolder;
    String placeHolderName;
    double darkModeOverlayOpacity = 0.5d;
    int blurRadius = 0;
    int blurScale_android = 2;
    boolean asyncImageLoad = true;
    boolean autoRelease = true;
    boolean loadImgWhenNullClearImg_Android = true;
    boolean fuzzyMatchCache = false;
    boolean strictMatchCache = false;

    public DXImageNodeProperty() {
        this.enableSizeInLayoutParams = -1;
        if (DXConfigCenter.isImageEnableSizeInLayoutParams()) {
            this.enableSizeInLayoutParams = 1;
        }
    }

    public DXImageNodeProperty deepClone() {
        DXImageNodeProperty dXImageNodeProperty = new DXImageNodeProperty();
        dXImageNodeProperty.imageBiztype = this.imageBiztype;
        dXImageNodeProperty.imageBizId = this.imageBizId;
        dXImageNodeProperty.enableSizeInLayoutParams = this.enableSizeInLayoutParams;
        dXImageNodeProperty.expectedImageHeight = this.expectedImageHeight;
        dXImageNodeProperty.expectedImageWidth = this.expectedImageWidth;
        dXImageNodeProperty.needDarkModeOverlay = this.needDarkModeOverlay;
        dXImageNodeProperty.darkModeOverlayOpacity = this.darkModeOverlayOpacity;
        dXImageNodeProperty.darkImageUrl = this.darkImageUrl;
        dXImageNodeProperty.blurRadius = this.blurRadius;
        dXImageNodeProperty.blurScale_android = this.blurScale_android;
        dXImageNodeProperty.imageName = this.imageName;
        dXImageNodeProperty.placeHolderName = this.placeHolderName;
        dXImageNodeProperty.placeHolder = this.placeHolder;
        dXImageNodeProperty.asyncImageLoad = this.asyncImageLoad;
        dXImageNodeProperty.autoRelease = this.autoRelease;
        dXImageNodeProperty.loadImgWhenNullClearImg_Android = this.loadImgWhenNullClearImg_Android;
        dXImageNodeProperty.fuzzyMatchCache = this.fuzzyMatchCache;
        dXImageNodeProperty.strictMatchCache = this.strictMatchCache;
        return dXImageNodeProperty;
    }
}
