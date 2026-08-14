package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ListBlock extends Block {
    public boolean tight;

    public boolean isTight() {
        return this.tight;
    }

    public void setTight(boolean z) {
        this.tight = z;
    }
}
