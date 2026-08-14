package com.taobao.android.ultron.datamodel.imp.diff;

import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes6.dex */
public class DeleteDiffInfo implements ComponentDiffInfo {
    IDMComponent component;
    int position;

    public IDMComponent getComponent() {
        return this.component;
    }

    public void setComponent(IDMComponent iDMComponent) {
        this.component = iDMComponent;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }
}
