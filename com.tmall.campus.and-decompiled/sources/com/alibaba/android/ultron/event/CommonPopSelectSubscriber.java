package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public class CommonPopSelectSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        JSONObject fields;
        IDMComponent component = ultronEvent.getComponent();
        if (component == null || (fields = component.getFields()) == null) {
            return;
        }
        String string = fields.getString("isChecked");
        Boolean bool = Boolean.TRUE;
        if (!bool.toString().equals(string)) {
            fields.put("isChecked", (Object) bool.toString());
            component.writeBackFields(fields, true);
        }
        ultronEvent.getUltronInstance().refreshCurrentContainer();
    }
}
