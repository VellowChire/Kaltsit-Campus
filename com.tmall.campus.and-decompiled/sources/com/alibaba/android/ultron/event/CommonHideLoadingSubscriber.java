package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class CommonHideLoadingSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        try {
            ultronEvent.getUltronInstance().hideLoading();
        } catch (Throwable th) {
            UnifyLog.m78505e("CommonLoadingSubscriber", th.toString());
        }
    }
}
