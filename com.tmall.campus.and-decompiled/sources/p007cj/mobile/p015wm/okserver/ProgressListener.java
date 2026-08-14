package p007cj.mobile.p015wm.okserver;

import p007cj.mobile.p015wm.okhttp.model.Progress;

/* JADX INFO: loaded from: classes.dex */
public interface ProgressListener<T> {
    void onError(Progress progress);

    void onFinish(T t, Progress progress);

    void onProgress(Progress progress);

    void onRemove(Progress progress);

    void onStart(Progress progress);
}
