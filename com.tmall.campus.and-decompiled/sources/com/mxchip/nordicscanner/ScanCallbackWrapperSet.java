package com.mxchip.nordicscanner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.nordicscanner.BluetoothLeScannerCompat;
import com.mxchip.nordicscanner.BluetoothLeScannerCompat.ScanCallbackWrapper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ScanCallbackWrapperSet<W extends BluetoothLeScannerCompat.ScanCallbackWrapper> {

    @NonNull
    public final Set<W> wrappers = new HashSet();

    public void add(@NonNull W w) {
        this.wrappers.add(w);
    }

    public boolean contains(@NonNull ScanCallback scanCallback) {
        Iterator<W> it = this.wrappers.iterator();
        while (it.hasNext()) {
            ScanCallback scanCallback2 = it.next().scanCallback;
            if (scanCallback2 == scanCallback) {
                return true;
            }
            if ((scanCallback2 instanceof UserScanCallbackWrapper) && ((UserScanCallbackWrapper) scanCallback2).get() == scanCallback) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public W remove(@NonNull ScanCallback scanCallback) {
        for (W w : this.wrappers) {
            ScanCallback scanCallback2 = w.scanCallback;
            if (scanCallback2 == scanCallback) {
                return w;
            }
            if ((scanCallback2 instanceof UserScanCallbackWrapper) && ((UserScanCallbackWrapper) scanCallback2).get() == scanCallback) {
                this.wrappers.remove(w);
                return w;
            }
        }
        cleanUp();
        return null;
    }

    public final void cleanUp() {
        LinkedList linkedList = new LinkedList();
        for (W w : this.wrappers) {
            ScanCallback scanCallback = w.scanCallback;
            if ((scanCallback instanceof UserScanCallbackWrapper) && ((UserScanCallbackWrapper) scanCallback).isDead()) {
                linkedList.add(w);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.wrappers.remove((BluetoothLeScannerCompat.ScanCallbackWrapper) it.next());
        }
    }
}
