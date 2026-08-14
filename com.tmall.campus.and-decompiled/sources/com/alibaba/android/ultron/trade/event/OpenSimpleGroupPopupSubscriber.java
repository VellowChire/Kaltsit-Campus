package com.alibaba.android.ultron.trade.event;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OpenSimpleGroupPopupSubscriber extends OpenSimplePopupSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber
    public List<IDMComponent> getBodyComponent(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("componentGroups");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (int i = 0; i < jSONArray.size(); i++) {
                arrayList.addAll(super.getBodyComponent((JSONObject) jSONArray.get(i), str));
            }
        }
        return arrayList;
    }
}
