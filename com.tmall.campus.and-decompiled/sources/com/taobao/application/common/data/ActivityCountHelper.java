package com.taobao.application.common.data;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityCountHelper extends AbstractHelper {
    public void setActivityCount(int i) {
        this.preferences.putInt("aliveActivityCount", i);
    }
}
