package com.mxchip.sdk.nordicmesh.control;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TransportControlMessage {
    public abstract TransportControlMessageState getState();

    public enum TransportControlMessageState {
        LOWER_TRANSPORT_BLOCK_ACKNOWLEDGEMENT(0);

        private int state;

        TransportControlMessageState(int i) {
            this.state = i;
        }

        public int getState() {
            return this.state;
        }
    }
}
