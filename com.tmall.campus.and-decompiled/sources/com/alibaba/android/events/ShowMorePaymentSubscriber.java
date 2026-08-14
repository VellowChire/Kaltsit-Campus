package com.alibaba.android.events;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ShowMorePaymentSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        ArrayList arrayList = new ArrayList();
        String cashierContainerRootName = getCashierContainerRootName();
        if (TextUtils.isEmpty(cashierContainerRootName)) {
            return;
        }
        List<IDMComponent> componentsByRoot = this.mPresenter.getDataManager().getDataContext().getComponentsByRoot(cashierContainerRootName);
        for (IDMComponent iDMComponent : this.mPresenter.getDataManager().getDataContext().getComponents()) {
            Iterator<IDMComponent> it = componentsByRoot.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(iDMComponent.getKey(), it.next().getKey()) && !TextUtils.equals(iDMComponent.getKey(), this.mComponent.getKey())) {
                    iDMComponent.getData().put("status", (Object) "normal");
                    arrayList.add(iDMComponent);
                }
            }
        }
        if (arrayList.size() > 0) {
            ((IDMComponent) arrayList.get(arrayList.size() - 1)).getFields().put(ProtocolConst.KEY_CORNER_TYPE, (Object) "bottom");
        }
        this.mComponent.getData().put("status", (Object) "hidden");
        this.mComponent.getFields().put("showStatus", (Object) "hidden");
        arrayList.add(this.mComponent);
        this.mPresenter.getViewManager().getViewEngine().refreshComponents(arrayList);
    }

    public String getCashierContainerRootName() {
        return getLikeByMap(((DMContext) this.mPresenter.getDataManager().getDataContext()).getComponentMap(), "precashierBlock", "paymentMethodListContainer");
    }

    public static String getLikeByMap(Map<String, DMComponent> map, String... strArr) {
        for (Map.Entry<String, DMComponent> entry : map.entrySet()) {
            for (String str : strArr) {
                if (entry.getKey().contains(str)) {
                    return entry.getValue().getKey();
                }
            }
        }
        return null;
    }
}
