package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CommonPostMessageSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            return;
        }
        ultronEvent.getUltronInstance().getMessageManager().postMessage(fields.getString("target"), fields);
    }
}
