package p007cj.mobile.p015wm.okhttp.request;

import okhttp3.Request;
import okhttp3.RequestBody;
import p007cj.mobile.p015wm.okhttp.model.HttpMethod;
import p007cj.mobile.p015wm.okhttp.request.base.BodyRequest;

/* JADX INFO: loaded from: classes.dex */
public class PostRequest<T> extends BodyRequest<T, PostRequest<T>> {
    public PostRequest(String str) {
        super(str);
    }

    @Override // p007cj.mobile.p015wm.okhttp.request.base.Request
    public Request generateRequest(RequestBody requestBody) {
        return generateRequestBuilder(requestBody).post(requestBody).url(this.url).tag(this.tag).build();
    }

    @Override // p007cj.mobile.p015wm.okhttp.request.base.Request
    public HttpMethod getMethod() {
        return HttpMethod.POST;
    }
}
