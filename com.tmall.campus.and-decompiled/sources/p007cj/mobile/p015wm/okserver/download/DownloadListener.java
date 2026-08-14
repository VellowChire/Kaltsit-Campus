package p007cj.mobile.p015wm.okserver.download;

import java.io.File;
import p007cj.mobile.p015wm.okserver.ProgressListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class DownloadListener implements ProgressListener<File> {
    public final Object tag;

    public DownloadListener(Object obj) {
        this.tag = obj;
    }
}
