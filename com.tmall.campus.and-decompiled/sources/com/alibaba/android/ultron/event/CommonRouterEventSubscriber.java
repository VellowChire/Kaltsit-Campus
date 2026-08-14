package com.alibaba.android.ultron.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.event.base.UltronEventHandler;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CommonRouterEventSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        IDMContext dataContext;
        IDMComponent componentByName;
        List<IDMEvent> list;
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            return;
        }
        String string = fields.getString("type");
        String string2 = fields.getString("target");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || (dataContext = ultronEvent.getUltronInstance().getDataContext()) == null || (componentByName = dataContext.getComponentByName(string2)) == null || componentByName.getEventMap() == null || (list = componentByName.getEventMap().get(string)) == null) {
            return;
        }
        UltronEventHandler eventHandler = ultronEvent.getUltronInstance().getEventHandler();
        for (IDMEvent iDMEvent : list) {
            UltronEvent ultronEventBuildUltronEvent = eventHandler.buildUltronEvent();
            ultronEventBuildUltronEvent.setEventType(iDMEvent.getType());
            ultronEventBuildUltronEvent.setComponent(componentByName);
            ultronEventBuildUltronEvent.setEventParams(iDMEvent);
            ultronEventBuildUltronEvent.setExtraData("isFromRouterEvent", Boolean.TRUE);
            eventHandler.dispatchEvent(ultronEventBuildUltronEvent);
        }
    }
}
