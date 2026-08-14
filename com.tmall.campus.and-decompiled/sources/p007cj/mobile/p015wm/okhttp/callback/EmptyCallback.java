package p007cj.mobile.p015wm.okhttp.callback;

import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class EmptyCallback extends AbsCallback<Object> {
    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public Object convertResponse(Response response) {
        return null;
    }

    @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
    public void onSuccess(p007cj.mobile.p015wm.okhttp.model.Response<Object> response) {
    }
}
