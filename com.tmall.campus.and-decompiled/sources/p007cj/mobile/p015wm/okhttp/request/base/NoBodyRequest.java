package p007cj.mobile.p015wm.okhttp.request.base;

import okhttp3.Request;
import okhttp3.RequestBody;
import p007cj.mobile.p015wm.okhttp.request.base.NoBodyRequest;
import p007cj.mobile.p015wm.okhttp.utils.HttpUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class NoBodyRequest<T, R extends NoBodyRequest> extends Request<T, R> {
    public static final long serialVersionUID = 1200621102761691196L;

    public NoBodyRequest(String str) {
        super(str);
    }

    @Override // p007cj.mobile.p015wm.okhttp.request.base.Request
    public RequestBody generateRequestBody() {
        return null;
    }

    public Request.Builder generateRequestBuilder(RequestBody requestBody) {
        this.url = HttpUtils.createUrlFromParams(this.baseUrl, this.params.urlParamsMap);
        return HttpUtils.appendHeaders(new Request.Builder(), this.headers);
    }
}
