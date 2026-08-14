package org.spongy.pqc.crypto.xmss;

import org.spongy.pqc.crypto.xmss.XMSSAddress;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes9.dex */
public final class LTreeAddress extends XMSSAddress {
    public final int lTreeAddress;
    public final int treeHeight;
    public final int treeIndex;

    public LTreeAddress(Builder builder) {
        super(builder);
        this.lTreeAddress = builder.lTreeAddress;
        this.treeHeight = builder.treeHeight;
        this.treeIndex = builder.treeIndex;
    }

    public static class Builder extends XMSSAddress.Builder<Builder> {
        public int lTreeAddress;
        public int treeHeight;
        public int treeIndex;

        @Override // org.spongy.pqc.crypto.xmss.XMSSAddress.Builder
        public Builder getThis() {
            return this;
        }

        public Builder() {
            super(1);
            this.lTreeAddress = 0;
            this.treeHeight = 0;
            this.treeIndex = 0;
        }

        public Builder withLTreeAddress(int i) {
            this.lTreeAddress = i;
            return this;
        }

        public Builder withTreeHeight(int i) {
            this.treeHeight = i;
            return this;
        }

        public Builder withTreeIndex(int i) {
            this.treeIndex = i;
            return this;
        }

        public XMSSAddress build() {
            return new LTreeAddress(this);
        }
    }

    @Override // org.spongy.pqc.crypto.xmss.XMSSAddress
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        Pack.intToBigEndian(this.lTreeAddress, byteArray, 16);
        Pack.intToBigEndian(this.treeHeight, byteArray, 20);
        Pack.intToBigEndian(this.treeIndex, byteArray, 24);
        return byteArray;
    }

    public int getLTreeAddress() {
        return this.lTreeAddress;
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public int getTreeIndex() {
        return this.treeIndex;
    }
}
