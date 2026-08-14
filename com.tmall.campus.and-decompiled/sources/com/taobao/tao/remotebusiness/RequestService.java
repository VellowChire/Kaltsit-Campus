package com.taobao.tao.remotebusiness;

/* JADX INFO: loaded from: classes6.dex */
public class RequestService {
    public static IRequestManager sRequestManager;

    public static void registerRequestManager(IRequestManager iRequestManager) {
        sRequestManager = iRequestManager;
    }

    public static IRequestManager getRequestManager() {
        return sRequestManager;
    }
}
