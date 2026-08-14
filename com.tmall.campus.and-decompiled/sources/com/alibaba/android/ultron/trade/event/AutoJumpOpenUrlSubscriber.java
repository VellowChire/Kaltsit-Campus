package com.alibaba.android.ultron.trade.event;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.model.AutoJumpOpenUrlEventModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class AutoJumpOpenUrlSubscriber extends OpenUrlSubscriber {
    public AutoJumpOpenUrlSubscriber() {
        this.intervalTime = 100;
        enableControlFrequency();
    }

    @Override // com.alibaba.android.ultron.trade.event.OpenUrlSubscriber, com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        AutoJumpOpenUrlEventModel autoJumpOpenUrlEventModel;
        IDMEvent iDMEvent = getIDMEvent();
        if (iDMEvent == null || iDMEvent.getFields() == null) {
            return;
        }
        try {
            autoJumpOpenUrlEventModel = (AutoJumpOpenUrlEventModel) JSON.parseObject(iDMEvent.getFields().toJSONString(), AutoJumpOpenUrlEventModel.class);
        } catch (Exception unused) {
            UnifyLog.m78505e("AutoJumpOpenUrlSubscriber", "onHandleEvent JSON.parseObject failed");
            autoJumpOpenUrlEventModel = null;
        }
        if (autoJumpOpenUrlEventModel == null) {
            return;
        }
        String pageType = autoJumpOpenUrlEventModel.getPageType();
        String url = autoJumpOpenUrlEventModel.getUrl();
        JSONObject params = autoJumpOpenUrlEventModel.getParams();
        if (pageType == null || url == null) {
            UnifyLog.m78505e("type is null or url is null", new String[0]);
            return;
        }
        if (Boolean.TRUE.toString().equals((String) tradeEvent.getExtraData("autoJump"))) {
            int i = this.currRequestCode + 1;
            this.currRequestCode = i;
            tradeEvent.setExtraData("activityRequestCode", Integer.valueOf(i));
            switch (pageType) {
                case "Native":
                    UnifyLog.m78505e("AutoJumpOpenUrlSubscriber", "跳转到native页面", url);
                    jumpToNative(url, params);
                    break;
                case "H5":
                    UnifyLog.m78505e("AutoJumpOpenUrlSubscriber", "跳转到h5页面", url);
                    jumpToH5(url, params, autoJumpOpenUrlEventModel.getMethod());
                    break;
                case "Weex":
                    UnifyLog.m78505e("AutoJumpOpenUrlSubscriber", "跳转到weex页面", url);
                    jumpToWeex(url, params);
                    break;
            }
            this.mPresenter.getTradeEventHandler().setCurrentEvent(tradeEvent);
            return;
        }
        autoJumpOpenUrlEventModel.setStatus("AutoJumpRequest");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", (Object) "AutoJumpRequest");
        writeDataBackToEvent(getIDMEvent(), jSONObject);
        this.mPresenter.getTradeEventHandler().setCurrentAutoJump(this.mComponent, this.mEvent.getTriggerArea());
        this.mPresenter.getDataManager().respondToLinkage(this.mComponent);
    }
}
