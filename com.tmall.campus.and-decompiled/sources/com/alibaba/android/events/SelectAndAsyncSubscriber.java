package com.alibaba.android.events;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.rollback.DefaultRollbackHandler;
import com.alibaba.android.utils.TrackerUtils;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SelectAndAsyncSubscriber extends BaseSubscriber {
    public String key;
    public JSONObject tmp;

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        tradeEvent.setRollbackListener(new DefaultRollbackHandler(this.mComponent, this.mPresenter));
        getSelectByKeyPath();
        boolean zBooleanValue = this.tmp.getBoolean("allowUnselect") == null ? false : this.tmp.getBoolean("allowUnselect").booleanValue();
        boolean zBooleanValue2 = this.tmp.getBoolean(this.key) != null ? this.tmp.getBoolean(this.key).booleanValue() : false;
        if (this.tmp.getBoolean("available") == null || this.tmp.getBoolean("available").booleanValue()) {
            if (zBooleanValue || !zBooleanValue2) {
                JSONObject jSONObject = this.tmp;
                String str = this.key;
                StringBuilder sb = new StringBuilder();
                sb.append(!zBooleanValue2);
                sb.append("");
                jSONObject.put(str, (Object) sb.toString());
                this.mPresenter.getDataManager().respondToLinkage(this.mComponent, tradeEvent);
                TrackerUtils.sendTracker(this.mPresenter, this.mComponent);
            }
        }
    }

    public final void getSelectByKeyPath() {
        String str = (String) getExtraParams(1);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.tmp = this.mComponent.getFields();
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length - 1; i++) {
            String str2 = strArrSplit[i];
            if (str2.contains("[")) {
                this.tmp = this.tmp.getJSONArray(str2.split("\\[")[0]).getJSONObject(Integer.parseInt(str2.split("\\[")[1].replace("]", "")));
            } else {
                this.tmp = this.tmp.getJSONObject(str2);
            }
        }
        this.key = strArrSplit[strArrSplit.length - 1];
    }
}
