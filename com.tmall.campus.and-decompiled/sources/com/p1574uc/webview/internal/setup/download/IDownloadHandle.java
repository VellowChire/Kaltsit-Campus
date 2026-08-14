package com.p1574uc.webview.internal.setup.download;

import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.extension.IUrlDownloader;
import com.p1574uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IDownloadHandle extends U4Engine.IDownloadHandle {

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static class Client {
        public void onFailed(UCKnownException uCKnownException) {
        }

        public boolean onGetSizeInfo(String str, long j, long j2) {
            return true;
        }

        public void onProgress(int i) {
        }

        public boolean onStart(String str) {
            return true;
        }

        public void onSuccess(File file, long j, long j2) {
        }
    }

    void delete();

    long getRemoteLastModified();

    long getRemoteSize();

    File getSavedFile();

    String getUrl();

    IDownloadHandle setClient(Client client);

    IDownloadHandle setDownloader(IUrlDownloader iUrlDownloader);

    IDownloadHandle setSpecifiedDir(File file);

    IDownloadHandle setUrl(String str);

    void start();

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static final class Instance {
        private static final String IMPL_CLASS = "com.uc.webview.internal.setup.download.impl.DownloadHandle";
        private static final String IMPL_METHOD = "create";

        public static final IDownloadHandle create() {
            try {
                return (IDownloadHandle) C23693f.m81569b(IMPL_CLASS, "create");
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
