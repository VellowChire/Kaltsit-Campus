package com.alibaba.android.ultron.vfw.instance;

import android.content.Context;
import com.alibaba.android.ultron.event.base.UltronEventHandler;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.message.MessageManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IUltronInstance {
    String getBizName();

    Context getContext();

    IDMContext getDataContext();

    UltronEventHandler getEventHandler();

    Map<String, Object> getExtraMap();

    MessageManager getMessageManager();

    void hideLoading();

    void refreshComponents(List<IDMComponent> list);

    void refreshCurrentContainer();

    void respondToLinkage(IDMComponent iDMComponent);

    void showLoading(String str);
}
