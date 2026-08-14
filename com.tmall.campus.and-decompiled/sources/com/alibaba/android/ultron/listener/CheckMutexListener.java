package com.alibaba.android.ultron.listener;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class CheckMutexListener implements IDMComponentChangedListener {
    @Override // com.alibaba.android.ultron.listener.IDMComponentChangedListener
    public void onIDMComponentChanged(IDMComponent iDMComponent, IDMComponent iDMComponent2, JSONObject jSONObject) {
        if (iDMComponent2 == null || iDMComponent == null) {
            return;
        }
        try {
            if (iDMComponent2.getFields().containsKey("isChecked") && Boolean.TRUE.toString().equals(iDMComponent2.getFields().getString("isChecked"))) {
                notCheck(iDMComponent);
            }
        } catch (Throwable th) {
            UnifyLog.m78505e("MutexListenerParser", th.toString());
        }
    }

    public final void notCheck(IDMComponent iDMComponent) {
        JSONObject fields = iDMComponent.getFields();
        if (fields == null) {
            fields = new JSONObject();
        }
        fields.put("isChecked", (Object) Boolean.FALSE.toString());
        iDMComponent.writeBackFields(fields, true);
    }
}
