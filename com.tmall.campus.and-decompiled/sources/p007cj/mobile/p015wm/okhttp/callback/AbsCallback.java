package p007cj.mobile.p015wm.okhttp.callback;

import p007cj.mobile.p015wm.okhttp.model.Progress;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.request.base.Request;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbsCallback<T> implements Callback<T> {
    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void downloadProgress(Progress progress) {
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void onCacheSuccess(Response<T> response) {
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void onError(Response<T> response) {
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void onFinish() {
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void onStart(Request<T, ? extends Request> request) {
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void uploadProgress(Progress progress) {
    }
}
