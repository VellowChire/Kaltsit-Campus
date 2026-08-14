package com.taobao.pexode.decoder;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteSoFetchHelper {
    public static boolean sRemoteSoLoadSucceess;

    public static class Singleton {
        public static final RemoteSoFetchHelper INSTANCE = new RemoteSoFetchHelper();
    }

    public static RemoteSoFetchHelper getInstance() {
        return Singleton.INSTANCE;
    }

    public RemoteSoFetchHelper() {
    }

    public void setRemoteSoLoadSuccess(boolean z) {
        sRemoteSoLoadSucceess = z;
    }

    public boolean remoteSoLoadSuccess() {
        return sRemoteSoLoadSucceess;
    }
}
