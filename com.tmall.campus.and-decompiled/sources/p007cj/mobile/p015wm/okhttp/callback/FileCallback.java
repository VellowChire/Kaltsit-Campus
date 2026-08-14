package p007cj.mobile.p015wm.okhttp.callback;

import java.io.File;
import okhttp3.Response;
import p007cj.mobile.p015wm.okhttp.convert.FileConvert;

/* JADX INFO: loaded from: classes.dex */
public abstract class FileCallback extends AbsCallback<File> {
    public FileConvert convert;

    public FileCallback() {
        this(null);
    }

    public FileCallback(String str) {
        this(null, str);
    }

    public FileCallback(String str, String str2) {
        FileConvert fileConvert = new FileConvert(str, str2);
        this.convert = fileConvert;
        fileConvert.setCallback(this);
    }

    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public File convertResponse(Response response) throws Throwable {
        File fileConvertResponse = this.convert.convertResponse(response);
        response.close();
        return fileConvertResponse;
    }
}
