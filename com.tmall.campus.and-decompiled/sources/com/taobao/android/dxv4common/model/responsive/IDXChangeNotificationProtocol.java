package com.taobao.android.dxv4common.model.responsive;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXChangeNotificationProtocol {
    void addListenerForKey(String str, IDXChangeNotificationListener iDXChangeNotificationListener);

    void notifyAllListeners();

    void notifyListeners(String str);

    void removeAllListeners();

    void removeAllListenersForKey(String str);

    void removeListener(String str, IDXChangeNotificationListener iDXChangeNotificationListener);
}
