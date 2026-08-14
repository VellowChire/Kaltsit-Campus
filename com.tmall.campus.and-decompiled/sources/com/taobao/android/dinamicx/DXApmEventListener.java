package com.taobao.android.dinamicx;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.IDXApmManager;
import com.taobao.android.dinamicx.log.DXLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXApmEventListener implements IDXApmManager.IDXApmEventListener {
    private final List<WeakReference<IDXApmManager.IDXApmEventListener>> mListenerRefs = new ArrayList();

    @Override // com.taobao.android.dinamicx.IDXApmManager.IDXApmEventListener
    public void onEvent(int i) {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXApmEventListener", "onEvent: " + i);
        }
        Iterator<WeakReference<IDXApmManager.IDXApmEventListener>> it = this.mListenerRefs.iterator();
        while (it.hasNext()) {
            WeakReference<IDXApmManager.IDXApmEventListener> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                IDXApmManager.IDXApmEventListener iDXApmEventListener = next.get();
                if (iDXApmEventListener == null) {
                    it.remove();
                } else {
                    iDXApmEventListener.onEvent(i);
                }
            }
        }
    }

    public void addExtraApmEventListener(@NonNull IDXApmManager.IDXApmEventListener iDXApmEventListener) {
        Iterator<WeakReference<IDXApmManager.IDXApmEventListener>> it = this.mListenerRefs.iterator();
        while (it.hasNext()) {
            WeakReference<IDXApmManager.IDXApmEventListener> next = it.next();
            if (next == null) {
                it.remove();
            } else {
                IDXApmManager.IDXApmEventListener iDXApmEventListener2 = next.get();
                if (iDXApmEventListener2 == null) {
                    it.remove();
                } else if (iDXApmEventListener2 == iDXApmEventListener) {
                    return;
                }
            }
        }
        this.mListenerRefs.add(new WeakReference<>(iDXApmEventListener));
    }
}
