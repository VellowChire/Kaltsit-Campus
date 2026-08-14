package org.spongy.pqc.crypto.xmss;

import org.spongy.pqc.crypto.xmss.XMSSAddress;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes9.dex */
public final class OTSHashAddress extends XMSSAddress {
    public final int chainAddress;
    public final int hashAddress;
    public final int otsAddress;

    public OTSHashAddress(Builder builder) {
        super(builder);
        this.otsAddress = builder.otsAddress;
        this.chainAddress = builder.chainAddress;
        this.hashAddress = builder.hashAddress;
    }

    public static class Builder extends XMSSAddress.Builder<Builder> {
        public int chainAddress;
        public int hashAddress;
        public int otsAddress;

        @Override // org.spongy.pqc.crypto.xmss.XMSSAddress.Builder
        public Builder getThis() {
            return this;
        }

        public Builder() {
            super(0);
            this.otsAddress = 0;
            this.chainAddress = 0;
            this.hashAddress = 0;
        }

        public Builder withOTSAddress(int i) {
            this.otsAddress = i;
            return this;
        }

        public Builder withChainAddress(int i) {
            this.chainAddress = i;
            return this;
        }

        public Builder withHashAddress(int i) {
            this.hashAddress = i;
            return this;
        }

        public XMSSAddress build() {
            return new OTSHashAddress(this);
        }
    }

    @Override // org.spongy.pqc.crypto.xmss.XMSSAddress
    public byte[] toByteArray() {
        byte[] byteArray = super.toByteArray();
        Pack.intToBigEndian(this.otsAddress, byteArray, 16);
        Pack.intToBigEndian(this.chainAddress, byteArray, 20);
        Pack.intToBigEndian(this.hashAddress, byteArray, 24);
        return byteArray;
    }

    public int getOTSAddress() {
        return this.otsAddress;
    }

    public int getChainAddress() {
        return this.chainAddress;
    }

    public int getHashAddress() {
        return this.hashAddress;
    }
}
