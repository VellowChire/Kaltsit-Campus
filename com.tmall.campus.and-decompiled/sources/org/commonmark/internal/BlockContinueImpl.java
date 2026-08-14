package org.commonmark.internal;

import org.commonmark.parser.block.BlockContinue;

/* JADX INFO: loaded from: classes8.dex */
public class BlockContinueImpl extends BlockContinue {
    public final boolean finalize;
    public final int newColumn;
    public final int newIndex;

    public BlockContinueImpl(int i, int i2, boolean z) {
        this.newIndex = i;
        this.newColumn = i2;
        this.finalize = z;
    }

    public int getNewIndex() {
        return this.newIndex;
    }

    public int getNewColumn() {
        return this.newColumn;
    }

    public boolean isFinalize() {
        return this.finalize;
    }
}
