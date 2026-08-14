package com.amap.api.maps.model;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes2.dex */
public class AMapCameraInfo {
    private float aspectRatio;
    private float fov;
    private float positionX;
    private float positionY;
    private float positionZ;
    private float rotate;

    public AMapCameraInfo(float f, float f2, float f3, float f4, float f5, float f6) {
        this.fov = f;
        this.aspectRatio = f2;
        this.rotate = f3;
        this.positionX = f4;
        this.positionY = f5;
        this.positionZ = f6;
    }

    public float getFov() {
        return this.fov;
    }

    public float getAspectRatio() {
        return this.aspectRatio;
    }

    public float getRotate() {
        return this.rotate;
    }

    public float getX() {
        return this.positionX;
    }

    public float getY() {
        return this.positionY;
    }

    public float getZ() {
        return this.positionZ;
    }

    public String toString() {
        return "[fov:" + this.fov + TextNode.PADDING_TEXT + "aspectRatio:" + this.aspectRatio + TextNode.PADDING_TEXT + "rotate:" + this.rotate + TextNode.PADDING_TEXT + "pos_x:" + this.positionX + TextNode.PADDING_TEXT + "pos_y:" + this.positionY + TextNode.PADDING_TEXT + "pos_z:" + this.positionZ + "]";
    }
}
