package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class CommonShowLoadingSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        try {
            JSONObject fields = getIDMEvent().getFields();
            if (fields == null) {
                return;
            }
            ultronEvent.getUltronInstance().showLoading(fields.getString("message"));
        } catch (Throwable th) {
            UnifyLog.m78505e("CommonLoadingSubscriber", th.toString());
        }
    }
}
