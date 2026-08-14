package com.alibaba.android.ultron.trade.event;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.model.OpenUrlEventModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class OpenUrlResultSubscriber extends BaseSubscriber {
    public Intent mIntentData;
    public IDMEvent mLastIDMEvent;

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        if (paramPreCheck()) {
            int iIntValue = ((Integer) getExtraData("activityResultCode")).intValue();
            String pageType = ((OpenUrlEventModel) JSON.parseObject(this.mLastIDMEvent.getFields().toJSONString(), OpenUrlEventModel.class)).getPageType();
            if (TextUtils.isEmpty(pageType)) {
                return;
            }
            pageType.hashCode();
            switch (pageType) {
                case "Native":
                    UnifyLog.m78505e("OpenUrlResultSubscriber", "从native页面跳回");
                    handleNativeResult(this.mIntentData, iIntValue);
                    break;
                case "H5":
                    UnifyLog.m78505e("OpenUrlResultSubscriber", "从H5页面跳回");
                    handleH5Result(this.mIntentData, iIntValue);
                    break;
                case "Weex":
                    UnifyLog.m78505e("OpenUrlResultSubscriber", "从weex页面跳回");
                    break;
            }
        }
    }

    public final boolean paramPreCheck() {
        int iIntValue = ((Integer) getExtraData("activityRequestCode")).intValue();
        this.mIntentData = (Intent) getExtraData("activityResultData");
        TradeEvent tradeEvent = (TradeEvent) getExtraData("openUrlEvent");
        if (this.mComponent == null || tradeEvent == null) {
            return false;
        }
        int iIntValue2 = ((Integer) tradeEvent.getExtraData("activityRequestCode")).intValue();
        IDMEvent iDMEvent = (IDMEvent) tradeEvent.getEventParams();
        this.mLastIDMEvent = iDMEvent;
        if (iDMEvent == null) {
            return false;
        }
        return iIntValue == iIntValue2 && iDMEvent.getFields() != null;
    }

    public void handleNativeResult(Intent intent, int i) {
        OpenUrlEventModel openUrlEventModel;
        if (i == -1 && intent != null) {
            JSONObject jSONObjectTransferBundleData = transferBundleData(intent);
            try {
                openUrlEventModel = (OpenUrlEventModel) JSON.parseObject(this.mLastIDMEvent.getFields().toJSONString(), OpenUrlEventModel.class);
            } catch (Exception unused) {
                openUrlEventModel = null;
            }
            if (openUrlEventModel == null) {
                return;
            }
            JSONObject params = openUrlEventModel.getParams();
            params.putAll(jSONObjectTransferBundleData);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params", (Object) params);
            writeDataBackToEvent(this.mLastIDMEvent, jSONObject);
            this.mPresenter.respondToLinkage(this.mComponent);
        }
    }

    public void handleH5Result(Intent intent, int i) {
        OpenUrlEventModel openUrlEventModel;
        if (i != -1 || intent == null || (openUrlEventModel = (OpenUrlEventModel) JSON.parseObject(this.mLastIDMEvent.getFields().toJSONString(), OpenUrlEventModel.class)) == null) {
            return;
        }
        JSONObject params = openUrlEventModel.getParams();
        if (params == null) {
            params = new JSONObject();
        }
        String stringExtra = intent.getStringExtra("data");
        if (stringExtra == null) {
            this.mPresenter.respondToLinkage(this.mComponent);
            return;
        }
        try {
            JSONObject object = JSON.parseObject(stringExtra);
            if (object != null) {
                writeDataBackToComponent(object);
                params.putAll(object);
            }
        } catch (Exception unused) {
            UnifyLog.m78505e("OpenUrlResultSubscriber", "handleH5Result", "h5转化json失败", stringExtra);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params", (Object) params);
        writeDataBackToEvent(this.mLastIDMEvent, jSONObject);
        this.mPresenter.respondToLinkage(this.mComponent);
    }

    public final JSONObject transferBundleData(Intent intent) {
        Object obj;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        Set<String> setKeySet = extras.keySet();
        JSONObject jSONObject = new JSONObject();
        if (setKeySet != null) {
            for (String str : setKeySet) {
                if (!TextUtils.isEmpty(str) && (obj = extras.get(str)) != null) {
                    jSONObject.put(str, (Object) String.valueOf(obj));
                }
            }
        }
        return jSONObject;
    }
}
