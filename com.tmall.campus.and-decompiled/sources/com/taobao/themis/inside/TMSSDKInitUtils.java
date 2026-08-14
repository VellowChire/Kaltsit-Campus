package com.taobao.themis.inside;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class TMSSDKInitUtils {
    public static volatile List<InitListener> initListeners = new ArrayList();
    public static volatile AtomicInteger initStatus = new AtomicInteger(0);

    public interface InitListener {
        void onCompleteInitSuccess();

        void onNecessaryInitSuccess();
    }

    public static synchronized void notifyNecessaryInitSuccess() {
        if (initStatus.get() == 0) {
            initStatus.set(1);
            Iterator<InitListener> it = initListeners.iterator();
            while (it.hasNext()) {
                it.next().onNecessaryInitSuccess();
            }
        }
    }

    public static synchronized void notifyCompleteInitSuccess() {
        if (initStatus.get() == 1) {
            initStatus.set(2);
            Iterator<InitListener> it = initListeners.iterator();
            while (it.hasNext()) {
                it.next().onCompleteInitSuccess();
            }
        }
    }
}
