package p007cj.mobile.p015wm.okhttp.callback;

import p007cj.mobile.p015wm.okhttp.convert.Converter;
import p007cj.mobile.p015wm.okhttp.model.Progress;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.request.base.Request;

/* JADX INFO: loaded from: classes.dex */
public interface Callback<T> extends Converter<T> {
    void downloadProgress(Progress progress);

    void onCacheSuccess(Response<T> response);

    void onError(Response<T> response);

    void onFinish();

    void onStart(Request<T, ? extends Request> request);

    void onSuccess(Response<T> response);

    void uploadProgress(Progress progress);
}
