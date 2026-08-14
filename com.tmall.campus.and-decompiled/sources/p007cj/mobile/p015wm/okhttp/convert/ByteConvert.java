package p007cj.mobile.p015wm.okhttp.convert;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public class ByteConvert implements Converter<byte[]> {
    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public byte[] convertResponse(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            return null;
        }
        return responseBodyBody.bytes();
    }
}
