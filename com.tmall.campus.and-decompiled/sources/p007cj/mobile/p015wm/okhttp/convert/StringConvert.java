package p007cj.mobile.p015wm.okhttp.convert;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public class StringConvert implements Converter<String> {
    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public String convertResponse(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            return null;
        }
        return responseBodyBody.string();
    }
}
