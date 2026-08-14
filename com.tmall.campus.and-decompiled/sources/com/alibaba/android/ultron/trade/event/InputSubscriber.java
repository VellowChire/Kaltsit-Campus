package com.alibaba.android.ultron.trade.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.rollback.DefaultRollbackHandler;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class InputSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        CharSequence charSequence = (CharSequence) getViewParams(0);
        CharSequence charSequence2 = (CharSequence) getViewParams(1);
        if (TextUtils.isEmpty(charSequence) || charSequence2 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("value", charSequence2.toString());
        tradeEvent.setRollbackListener(new DefaultRollbackHandler(this.mComponent, this.mPresenter));
        writeDataBackToComponent(map);
        writeDataBackToEvent(map);
        if (MUSConstants.ARIA_ROLE_DIALOG.equalsIgnoreCase(charSequence.toString()) && isRequestEvent()) {
            this.mPresenter.getDataManager().respondToLinkage(this.mComponent, tradeEvent);
        }
    }
}
