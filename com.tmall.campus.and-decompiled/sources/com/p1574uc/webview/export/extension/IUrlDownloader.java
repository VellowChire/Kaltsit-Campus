package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public interface IUrlDownloader {

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class Client {
        public void onFailed(String str, Throwable th) {
        }

        public void onProgressChanged(int i) {
        }

        public boolean onStart() {
            return true;
        }

        public void onSuccess(String str, long j, long j2) {
        }
    }

    void delete();

    boolean start(String str, String str2, Client client);

    void stop();
}
