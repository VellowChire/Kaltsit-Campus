package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.DMEvent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: classes2.dex */
public class CommonServerEventSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        JSONArray jSONArray;
        try {
            Object extraData = ultronEvent.getExtraData("extraData");
            if (!(extraData instanceof JSONObject) || (jSONArray = ((JSONObject) extraData).getJSONArray(Constants.KEY_EVENT_LIST)) == null) {
                return;
            }
            for (int i = 0; i < jSONArray.size(); i++) {
                this.mInstance.getEventHandler().dispatchEvent(newEvent(jSONArray.getJSONObject(i)));
            }
        } catch (Throwable th) {
            UnifyLog.m78505e("CommonServerEventSubscriber", th.toString());
        }
    }

    public final UltronEvent newEvent(JSONObject jSONObject) {
        UltronEvent ultronEventBuildUltronEvent = this.mInstance.getEventHandler().buildUltronEvent();
        String string = jSONObject.getString("type");
        ultronEventBuildUltronEvent.setEventType(string);
        ultronEventBuildUltronEvent.setEventParams(new DMEvent(string, jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS), null));
        return ultronEventBuildUltronEvent;
    }
}
