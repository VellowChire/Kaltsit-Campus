package org.commonmark.ext.gfm.tables;

import org.commonmark.node.CustomNode;

/* JADX INFO: loaded from: classes8.dex */
public class TableCell extends CustomNode {
    public Alignment alignment;
    public boolean header;

    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public boolean isHeader() {
        return this.header;
    }

    public void setHeader(boolean z) {
        this.header = z;
    }

    public Alignment getAlignment() {
        return this.alignment;
    }

    public void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }
}
