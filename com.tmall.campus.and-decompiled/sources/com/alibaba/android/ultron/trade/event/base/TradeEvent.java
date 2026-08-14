package com.alibaba.android.ultron.trade.event.base;

import android.content.Context;
import com.alibaba.android.ultron.trade.event.rollback.RollbackHandler;
import com.alibaba.android.ultron.trade.presenter.IPresenter;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TradeEvent {
    public IDMComponent mComponent;
    public Context mContext;
    public Object mEventParams;
    public String mEventType;
    public Map<String, Object> mExtraDatas = new HashMap();
    public IPresenter mPresenter;
    public RollbackHandler mRollbackHandler;
    public String mTriggerArea;

    public Context getContext() {
        return this.mContext;
    }

    public TradeEvent setContext(Context context) {
        this.mContext = context;
        return this;
    }

    public String getEventType() {
        return this.mEventType;
    }

    public TradeEvent setEventType(String str) {
        this.mEventType = str;
        return this;
    }

    public IDMComponent getComponent() {
        return this.mComponent;
    }

    public TradeEvent setComponent(IDMComponent iDMComponent) {
        this.mComponent = iDMComponent;
        return this;
    }

    public IPresenter getPresenter() {
        return this.mPresenter;
    }

    public TradeEvent setPresenter(IPresenter iPresenter) {
        this.mPresenter = iPresenter;
        return this;
    }

    public TradeEvent setExtraData(String str, Object obj) {
        if (str != null) {
            this.mExtraDatas.put(str, obj);
        }
        return this;
    }

    public <T> T getExtraData(String str) {
        if (str == null) {
            return null;
        }
        return (T) this.mExtraDatas.get(str);
    }

    public <T> T getEventParams() {
        try {
            return (T) this.mEventParams;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public TradeEvent setEventParams(Object obj) {
        this.mEventParams = obj;
        return this;
    }

    public String getTriggerArea() {
        return this.mTriggerArea;
    }

    public TradeEvent setTriggerArea(String str) {
        this.mTriggerArea = str;
        return this;
    }

    public void setRollbackListener(RollbackHandler rollbackHandler) {
        this.mRollbackHandler = rollbackHandler;
    }

    public void rollback() {
        RollbackHandler rollbackHandler = this.mRollbackHandler;
        if (rollbackHandler != null) {
            rollbackHandler.rollback();
        }
    }
}
