package com.alibaba.android.ultron.trade.presenter;

import android.content.Context;
import com.alibaba.android.ultron.trade.data.TradeDataSource;
import com.alibaba.android.ultron.trade.data.request.AbsRequester;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseDataManager {
    public AbsRequester mAdjustRequester;
    public AbsRequester mBuildRequester;
    public Context mContext;
    public AbsRequester mCreateRequester;
    public IDMContext mDataContext;
    public TradeDataSource mDataSource;
    public IPresenter mPresenter;
    public List<Object> mPageListeners = new ArrayList();
    public List<Object> mAdjustPageListeners = new ArrayList();

    public abstract void initRequester();

    public abstract void sendRespondRequest(IDMComponent iDMComponent, TradeEvent tradeEvent, boolean z, AbsRequestCallback absRequestCallback, Object obj);

    public BaseDataManager(IPresenter iPresenter) {
        if (iPresenter == null) {
            throw new IllegalArgumentException("param presenter can not be null");
        }
        this.mPresenter = iPresenter;
        this.mContext = iPresenter.getContext();
        initRequester();
    }

    public void setDataContext(IDMContext iDMContext) {
        this.mDataContext = iDMContext;
    }

    public IDMContext getDataContext() {
        return this.mDataContext;
    }

    public TradeDataSource getDataSource() {
        return this.mDataSource;
    }

    public void setDataSource(TradeDataSource tradeDataSource) {
        this.mDataSource = tradeDataSource;
    }

    public AbsRequester getAdjustRequester() {
        return this.mAdjustRequester;
    }

    public void respondToLinkage(IDMComponent iDMComponent) {
        respondToLinkage(iDMComponent, null);
    }

    public void respondToLinkage(IDMComponent iDMComponent, TradeEvent tradeEvent) {
        respondToLinkage(iDMComponent, tradeEvent, true, null, null);
    }

    public void respondToLinkage(IDMComponent iDMComponent, TradeEvent tradeEvent, boolean z, AbsRequestCallback absRequestCallback, Object obj) {
        if (iDMComponent == null) {
            return;
        }
        if (iDMComponent.getLinkageType() == LinkageType.REFRESH) {
            this.mPresenter.getViewManager().refreshCurrentContainer();
        } else {
            UnifyLog.m78505e("BaseDataManager", "respondToLinkage", "开始请求");
            sendRespondRequest(iDMComponent, tradeEvent, z, absRequestCallback, obj);
        }
    }
}
