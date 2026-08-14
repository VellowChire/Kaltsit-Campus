package p007cj.mobile.p015wm.okhttp.convert;

import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public interface Converter<T> {
    T convertResponse(Response response);
}
