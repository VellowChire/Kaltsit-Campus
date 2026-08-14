package com.alibaba.android.ultron.trade.event.rollback;

import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MultiComponentRollbackHandler implements RollbackHandler {
    public List<IDMComponent> mComponents;

    public MultiComponentRollbackHandler(List<IDMComponent> list) {
        this.mComponents = list;
    }

    @Override // com.alibaba.android.ultron.trade.event.rollback.RollbackHandler
    public void rollback() {
        rollbackData(this.mComponents);
    }

    public void recordData() {
        List<IDMComponent> list = this.mComponents;
        if (list == null) {
            return;
        }
        for (IDMComponent iDMComponent : list) {
            if (iDMComponent != null) {
                iDMComponent.record();
            }
        }
    }

    public final void rollbackData(List<IDMComponent> list) {
        if (list == null) {
            return;
        }
        for (IDMComponent iDMComponent : list) {
            if (iDMComponent != null) {
                iDMComponent.rollBack();
            }
        }
    }
}
