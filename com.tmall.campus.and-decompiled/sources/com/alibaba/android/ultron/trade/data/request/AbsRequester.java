package com.alibaba.android.ultron.trade.data.request;

import android.content.Context;
import com.alibaba.android.ultron.trade.data.TradeDataSource;
import com.alibaba.android.ultron.trade.presenter.BaseDataManager;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsRequester {
    public Context mContext;
    public BaseDataManager mDataManager;
    public Request mRequest;

    public abstract void sendRequest(AbsRequestCallback absRequestCallback, IDMContext iDMContext, Object obj);

    public AbsRequester(BaseDataManager baseDataManager, Context context, Request request) {
        if (baseDataManager == null) {
            throw new NullPointerException("param dataManager can not be null");
        }
        if (context == null) {
            throw new NullPointerException("param context can not be null");
        }
        if (request == null) {
            throw new NullPointerException("param request can not be null");
        }
        this.mDataManager = baseDataManager;
        this.mContext = context;
        this.mRequest = request;
    }

    public void composeComponents(BaseDataManager baseDataManager, IDMContext iDMContext) {
        if (baseDataManager == null) {
            return;
        }
        baseDataManager.setDataContext(iDMContext);
        if (iDMContext == null || iDMContext.getComponents() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (IDMComponent iDMComponent : iDMContext.getComponents()) {
            if (iDMComponent != null) {
                String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                if (ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                    arrayList2.add(iDMComponent);
                } else if (ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition)) {
                    arrayList.add(iDMComponent);
                } else if (ProtocolConst.VAL_POSITION_STICKY_TOP.equals(componentPosition)) {
                    arrayList4.add(iDMComponent);
                } else if (ProtocolConst.VAL_POSITION_STICKY_BOTTOM.equals(componentPosition)) {
                    arrayList5.add(iDMComponent);
                }
            }
            arrayList3.add(iDMComponent);
        }
        TradeDataSource tradeDataSource = new TradeDataSource(arrayList, arrayList3, arrayList2);
        tradeDataSource.setStickyTop(arrayList4);
        tradeDataSource.setStickyBottom(arrayList5);
        baseDataManager.setDataSource(tradeDataSource);
    }

    public Request getRequest() {
        return this.mRequest;
    }
}
