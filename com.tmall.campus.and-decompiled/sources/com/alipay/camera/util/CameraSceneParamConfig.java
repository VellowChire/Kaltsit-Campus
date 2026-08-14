package com.alipay.camera.util;

import com.alipay.mobile.bqcscanservice.BQCCameraParam;

/* JADX INFO: loaded from: classes2.dex */
public class CameraSceneParamConfig {
    private String scene;

    public void updateScene(String str) {
        if ("auto".equalsIgnoreCase(str)) {
            this.scene = "auto";
            return;
        }
        if ("action".equalsIgnoreCase(str)) {
            this.scene = "action";
            return;
        }
        if ("portrait".equalsIgnoreCase(str)) {
            this.scene = "portrait";
            return;
        }
        if ("landscape".equalsIgnoreCase(str)) {
            this.scene = "landscape";
            return;
        }
        if (BQCCameraParam.SCENE_NIGHT.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_NIGHT;
            return;
        }
        if (BQCCameraParam.SCENE_NIGHT_P.equalsIgnoreCase(str)) {
            this.scene = "night-portrait";
            return;
        }
        if (BQCCameraParam.SCENE_THEATRE.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_THEATRE;
            return;
        }
        if (BQCCameraParam.SCENE_BEACH.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_BEACH;
            return;
        }
        if (BQCCameraParam.SCENE_SNOW.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_SNOW;
            return;
        }
        if (BQCCameraParam.SCENE_SUNSET.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_SUNSET;
            return;
        }
        if (BQCCameraParam.SCENE_ST_PHOTO.equalsIgnoreCase(str)) {
            this.scene = "steadyphoto";
            return;
        }
        if (BQCCameraParam.SCENE_FIREWORKS.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_FIREWORKS;
            return;
        }
        if (BQCCameraParam.SCENE_SPORTS.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_SPORTS;
            return;
        }
        if (BQCCameraParam.SCENE_PARTY.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_PARTY;
            return;
        }
        if (BQCCameraParam.SCENE_CANDLE.equalsIgnoreCase(str)) {
            this.scene = "candlelight";
        } else if (BQCCameraParam.SCENE_BARCODE.equalsIgnoreCase(str)) {
            this.scene = BQCCameraParam.SCENE_BARCODE;
        } else {
            this.scene = null;
        }
    }

    public String getCurCameraScene() {
        return this.scene;
    }
}
