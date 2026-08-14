package com.taobao.themis.container.splash.loading;

import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.solution.TMSSolutionType;

/* JADX INFO: loaded from: classes6.dex */
public enum TMSLoadingPageType {
    GAME,
    PUB,
    NON;

    public static TMSLoadingPageType getType(TMSInstance tMSInstance) {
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
