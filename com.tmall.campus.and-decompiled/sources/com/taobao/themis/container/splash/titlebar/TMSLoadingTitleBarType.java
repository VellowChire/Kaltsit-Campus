package com.taobao.themis.container.splash.titlebar;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.solution.TMSSolutionType;

/* JADX INFO: loaded from: classes6.dex */
public enum TMSLoadingTitleBarType {
    PUB,
    GAME,
    NON;

    public static TMSLoadingTitleBarType getType(TMSInstance tMSInstance) {
        TMSSolutionType solutionType = tMSInstance.getSolutionType();
        if (solutionType == TMSSolutionType.MIX) {
            return PUB;
        }
        if (solutionType == TMSSolutionType.MINIGAME) {
            return GAME;
        }
        return NON;
    }
}
