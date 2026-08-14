package p007cj.mobile.p015wm.okhttp.callback;

import okhttp3.Response;
import p007cj.mobile.p015wm.okhttp.convert.ByteConvert;

/* JADX INFO: loaded from: classes.dex */
public abstract class ByteCallback extends AbsCallback<byte[]> {
    public ByteConvert convert = new ByteConvert();

    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public byte[] convertResponse(Response response) {
        byte[] bArrConvertResponse = this.convert.convertResponse(response);
        response.close();
        return bArrConvertResponse;
    }
}
