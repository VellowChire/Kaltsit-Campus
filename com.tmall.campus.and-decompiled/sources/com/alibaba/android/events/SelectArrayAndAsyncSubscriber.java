package com.alibaba.android.events;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.rollback.DefaultRollbackHandler;
import com.alibaba.android.utils.TrackerUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class SelectArrayAndAsyncSubscriber extends BaseSubscriber {
    public String index;
    public String key;
    public String lastPath;
    public JSONArray tmpArray;

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        tradeEvent.setRollbackListener(new DefaultRollbackHandler(this.mComponent, this.mPresenter));
        getSelectByKeyPath();
        JSONObject jSONObject = this.tmpArray.getJSONObject(Integer.parseInt(this.index));
        boolean zBooleanValue = jSONObject.getBoolean("allowUnselect") == null ? false : jSONObject.getBoolean("allowUnselect").booleanValue();
        boolean zBooleanValue2 = jSONObject.getBoolean(this.key) != null ? jSONObject.getBoolean(this.key).booleanValue() : false;
        if (jSONObject.getBoolean("available") == null || jSONObject.getBoolean("available").booleanValue()) {
            if (zBooleanValue || !zBooleanValue2) {
                Iterator<Object> it = this.tmpArray.iterator();
                while (it.hasNext()) {
                    ((JSONObject) it.next()).put(this.key, (Object) "false");
                }
                String str = this.key;
                StringBuilder sb = new StringBuilder();
                sb.append(!zBooleanValue2);
                sb.append("");
                jSONObject.put(str, (Object) sb.toString());
                this.mComponent.getFields().put("selectIndex", (Object) this.index);
                this.mPresenter.getDataManager().respondToLinkage(this.mComponent, tradeEvent);
                TrackerUtils.sendTracker(this.mPresenter, this.mComponent);
            }
        }
    }

    private void getSelectByKeyPath() {
        String str = (String) getExtraParams(1);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject fields = this.mComponent.getFields();
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length - 1; i++) {
            fields = fields.getJSONObject(strArrSplit[i]);
        }
        this.lastPath = strArrSplit[strArrSplit.length - 1];
        this.index = (String) getExtraParams(2);
        this.key = (String) getExtraParams(3);
        this.tmpArray = fields.getJSONArray(this.lastPath);
    }
}
