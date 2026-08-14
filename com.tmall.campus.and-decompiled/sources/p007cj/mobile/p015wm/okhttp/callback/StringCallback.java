package p007cj.mobile.p015wm.okhttp.callback;

import okhttp3.Response;
import p007cj.mobile.p015wm.okhttp.convert.StringConvert;

/* JADX INFO: loaded from: classes.dex */
public abstract class StringCallback extends AbsCallback<String> {
    public StringConvert convert = new StringConvert();

    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public String convertResponse(Response response) {
        String strConvertResponse = this.convert.convertResponse(response);
        response.close();
        return strConvertResponse;
    }
}
