package com.taobao.android.ultron.datamodel.imp.diff;

import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class InsertDiffInfo implements ComponentDiffInfo {
    List<IDMComponent> components;
    IDMComponent parent;
    IDMComponent position;

    public List<IDMComponent> getComponents() {
        return this.components;
    }

    public void setComponents(List<IDMComponent> list) {
        this.components = list;
    }

    public IDMComponent getPosition() {
        return this.position;
    }

    public void setPosition(IDMComponent iDMComponent) {
        this.position = iDMComponent;
    }

    public IDMComponent getParent() {
        return this.parent;
    }

    public void setParent(IDMComponent iDMComponent) {
        this.parent = iDMComponent;
    }
}
