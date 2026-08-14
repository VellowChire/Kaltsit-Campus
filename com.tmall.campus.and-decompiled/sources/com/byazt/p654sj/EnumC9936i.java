package com.byazt.p654sj;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.common.MUSConstants;

/* JADX INFO: renamed from: com.byazt.sj.i */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC9936i {
    TRANSLATE(MUSConstants.TRANSLATE, "translation", "point"),
    TRANSLATE_X(MUSConstants.TRANSLATE_X, "translationX", TypedValues.Custom.S_FLOAT),
    TRANSLATE_Y(MUSConstants.TRANSLATE_Y, "translationY", TypedValues.Custom.S_FLOAT),
    ROTATE_X("rotateX", "rotationX", TypedValues.Custom.S_FLOAT),
    ROTATE_Y("rotateY", "rotationY", TypedValues.Custom.S_FLOAT),
    ROTATE_Z(MUSConstants.ROTATE_Z, Key.ROTATION, TypedValues.Custom.S_FLOAT),
    SCALE("scale", "scale", "point"),
    SCALE_X("scaleX", "scaleX", TypedValues.Custom.S_FLOAT),
    SCALE_Y("scaleY", "scaleY", TypedValues.Custom.S_FLOAT),
    ALPHA("opacity", "alpha", TypedValues.Custom.S_FLOAT),
    BACKGROUND_COLOR("backgroundColor", "backgroundColor", IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL),
    BORDER_RADIUS("borderRadius", "borderRadius", TypedValues.Custom.S_FLOAT),
    RIPPLE("ripple", "ripple", TypedValues.Custom.S_FLOAT),
    SHINE("shine", "shine", TypedValues.Custom.S_FLOAT);


    /* JADX INFO: renamed from: cz */
    public final String f44736cz;

    /* JADX INFO: renamed from: lg */
    public final String f44737lg;

    /* JADX INFO: renamed from: qa */
    public final String f44738qa;

    EnumC9936i(String str, String str2, String str3) {
        this.f44737lg = str;
        this.f44738qa = str2;
        this.f44736cz = str3;
    }

    /* JADX INFO: renamed from: vf */
    public String m47938vf() {
        return this.f44737lg;
    }

    /* JADX INFO: renamed from: a */
    public String m47936a() {
        return this.f44738qa;
    }

    /* JADX INFO: renamed from: t */
    public String m47937t() {
        return this.f44736cz;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9936i m47935vf(String str) {
        str.hashCode();
        switch (str) {
            case "translateX":
                return TRANSLATE_X;
            case "translateY":
                return TRANSLATE_Y;
            case "opacity":
                return ALPHA;
            case "ripple":
                return RIPPLE;
            case "scaleX":
                return SCALE_X;
            case "scaleY":
                return SCALE_Y;
            case "scale":
                return SCALE;
            case "translate":
                return TRANSLATE;
            case "backgroundColor":
                return BACKGROUND_COLOR;
            case "borderRadius":
                return BORDER_RADIUS;
            case "rotateX":
                return ROTATE_X;
            case "rotateY":
                return ROTATE_Y;
            case "rotateZ":
                return ROTATE_Z;
            default:
                return TRANSLATE_X;
        }
    }
}
