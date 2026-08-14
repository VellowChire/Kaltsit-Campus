package com.p1574uc.webview.export.extension;

import android.content.Context;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.export.media.MediaPlayerFactory;
import com.p1574uc.webview.internal.setup.C23806j;
import java.io.File;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public final class UCPlayer {
    private static final String TAG = "UCPlayer";

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface Updater {
        Updater setClient(UpdaterClient updaterClient);

        Updater setContext(Context context);

        Updater setDownloader(IUrlDownloader iUrlDownloader);

        Updater setUrl(String str);

        void start() throws UCKnownException;
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class UpdaterClient {
        public void onDownloadFinish(String str, File file) {
        }

        public void onDownloadProgress(int i) {
        }

        public boolean onDownloadStart(String str, U4Engine.IDownloadHandle iDownloadHandle) {
            return true;
        }

        public void onFailed(UCKnownException uCKnownException) {
        }

        public void onSuccess(String str) {
        }
    }

    public static Updater createUpdater() {
        return C23806j.m82143a();
    }

    public static void setMediaPlayerFactory(MediaPlayerFactory mediaPlayerFactory) {
        try {
            Sdk2CoreHost.impl().setMediaPlayerFactory(mediaPlayerFactory);
        } catch (Throwable th) {
            Log.m81522w(TAG, "setMediaPlayerFactory failed", th);
        }
    }

    public static void setLibPath(String str) {
        C23806j.m82146a(str);
    }
}
