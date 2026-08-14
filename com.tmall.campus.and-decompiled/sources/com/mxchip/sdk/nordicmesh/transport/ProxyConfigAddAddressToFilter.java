package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.utils.AddressArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ProxyConfigAddAddressToFilter extends ProxyConfigMessage {
    public final List<AddressArray> addresses;

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public int getOpCode() {
        return 1;
    }

    public ProxyConfigAddAddressToFilter(@NonNull List<AddressArray> list) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        this.addresses = arrayList;
        arrayList.addAll(list);
        assembleMessageParameters();
    }

    public void assembleMessageParameters() throws IllegalArgumentException {
        if (this.addresses.isEmpty()) {
            throw new IllegalArgumentException("Address list cannot be empty!");
        }
        this.mParameters = new byte[(int) Math.pow(2.0d, this.addresses.size())];
        int i = 0;
        for (AddressArray addressArray : this.addresses) {
            this.mParameters[i] = addressArray.getAddress()[0];
            this.mParameters[i + 1] = addressArray.getAddress()[1];
            i += 2;
        }
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProxyConfigMessage, com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public byte[] getParameters() {
        return this.mParameters;
    }

    public List<AddressArray> getAddresses() {
        return this.addresses;
    }
}
