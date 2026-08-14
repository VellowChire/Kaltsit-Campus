package com.alibaba.android.ultron.listener;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class CheckHiddenListener implements IDMComponentChangedListener {
    @Override // com.alibaba.android.ultron.listener.IDMComponentChangedListener
    public void onIDMComponentChanged(IDMComponent iDMComponent, IDMComponent iDMComponent2, JSONObject jSONObject) {
        if (iDMComponent2 == null || iDMComponent == null) {
            return;
        }
        try {
            if (iDMComponent2.getFields().containsKey("isChecked")) {
                boolean zEquals = Boolean.TRUE.toString().equals(iDMComponent2.getFields().getString("isChecked"));
                JSONObject data = iDMComponent.getData();
                if (data == null) {
                    data = new JSONObject();
                }
                if (!zEquals) {
                    data.put("status", "hidden");
                } else {
                    data.remove("status");
                }
                iDMComponent.writeBackData(data, true);
            }
        } catch (Throwable th) {
            UnifyLog.m78505e("CheckHiddenListener", th.toString());
        }
    }
}
