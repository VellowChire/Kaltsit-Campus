package com.byazt.p537nb;

import com.taobao.android.abilitykit.ability.pop.render.util.GestureAnimation;
import com.taobao.android.dinamic.property.DAttrConstant;

/* JADX INFO: renamed from: com.byazt.nb.cz */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9089cz {
    UNKNOWN_EVENT("UNKNOWN_EVENT", 0),
    TAP_EVENT(DAttrConstant.VIEW_EVENT_TAP, 1),
    LONG_TAP_EVENT(DAttrConstant.VIEW_EVENT_LONGTAP, 2),
    SHAKE_EVENT("onShake", 3),
    TWIST_EVENT("onTwist", 18),
    SLIDE_EVENT("onSlide", 4),
    EXPOSURE_EVENT("onExposure", 5),
    SCROLL_EVENT("onScroll", 6),
    PULL_TO_REFRESH_EVENT("onPullToRefresh", 7),
    LOAD_MORE_EVENT("onLoadMore", 8),
    TIMER("onTimer", 9),
    DELAY("onDelay", 10),
    ANIMATION(GestureAnimation.ON_ANIMATION, 11),
    VIDEO_PROGRESS("onVideoProgress", 12),
    VIDEO_PAUSE("onVideoPause", 13),
    VIDEO_RESUME("onVideoResume", 14),
    VIDEO_FINISH("onVideoFinish", 15),
    VIDEO_PLAY("onVideoPlay", 16),
    DOWN_EVENT("onDown", 17),
    RENDER_SUCCESS("onRenderSuccess", 22);


    /* JADX INFO: renamed from: cp */
    public int f40289cp;

    /* JADX INFO: renamed from: ot */
    public String f40290ot;

    EnumC9089cz(String str, int i) {
        this.f40290ot = str;
        this.f40289cp = i;
    }

    public int getType() {
        return this.f40289cp;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9089cz m42603vf(String str) {
        for (EnumC9089cz enumC9089cz : values()) {
            if (enumC9089cz.f40290ot.equals(str)) {
                return enumC9089cz;
            }
        }
        return UNKNOWN_EVENT;
    }
}
