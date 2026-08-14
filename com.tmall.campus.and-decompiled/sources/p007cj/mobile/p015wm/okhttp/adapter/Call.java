package p007cj.mobile.p015wm.okhttp.adapter;

import p007cj.mobile.p015wm.okhttp.callback.Callback;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.request.base.Request;

/* JADX INFO: loaded from: classes.dex */
public interface Call<T> {
    void cancel();

    Call<T> clone();

    Response<T> execute();

    void execute(Callback<T> callback);

    Request getRequest();

    boolean isCanceled();

    boolean isExecuted();
}
