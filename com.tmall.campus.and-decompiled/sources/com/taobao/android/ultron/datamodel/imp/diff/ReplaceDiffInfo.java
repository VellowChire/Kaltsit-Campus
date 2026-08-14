package com.taobao.android.ultron.datamodel.imp.diff;

import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes6.dex */
public class ReplaceDiffInfo implements ComponentDiffInfo {
    IDMComponent component;
    int position;
    IDMComponent replaced;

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

    public IDMComponent getReplaced() {
        return this.replaced;
    }

    public void setReplaced(IDMComponent iDMComponent) {
        this.replaced = iDMComponent;
    }
}
