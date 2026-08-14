package p007cj.mobile.p015wm.okserver.upload;

import p007cj.mobile.p015wm.okserver.ProgressListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class UploadListener<T> implements ProgressListener<T> {
    public final Object tag;

    public UploadListener(Object obj) {
        this.tag = obj;
    }
}
