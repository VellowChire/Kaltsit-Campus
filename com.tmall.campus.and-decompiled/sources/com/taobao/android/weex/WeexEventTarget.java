package com.taobao.android.weex;

/* JADX INFO: loaded from: classes6.dex */
public enum WeexEventTarget {
    WINDOW_TARGET(0),
    DOCUMENT_TARGET(1),
    BODY_TARGET(2),
    WEEX_TARGET(3);

    private int mTarget;

    WeexEventTarget(int i) {
        this.mTarget = i;
    }

    public int getEventTarget() {
        return this.mTarget;
    }

    public static WeexEventTarget convertWeexEvent(int i) {
        if (i == 0) {
            return WINDOW_TARGET;
        }
        if (i == 1) {
            return DOCUMENT_TARGET;
        }
        if (i == 2) {
            return BODY_TARGET;
        }
        if (i == 3) {
            return WEEX_TARGET;
        }
        return WINDOW_TARGET;
    }
}
