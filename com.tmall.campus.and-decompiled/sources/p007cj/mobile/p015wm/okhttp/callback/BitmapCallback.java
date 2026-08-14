package p007cj.mobile.p015wm.okhttp.callback;

import android.graphics.Bitmap;
import android.util.Log;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p007cj.mobile.p015wm.dexc;
import p007cj.mobile.p015wm.okhttp.convert.BitmapConvertV2;

/* JADX INFO: loaded from: classes.dex */
public abstract class BitmapCallback extends AbsCallback<Bitmap> {
    public static final int BITMAP_TYPE_LARGE = 0;
    public static final int BITMAP_TYPE_SMALL = 1;
    public int bitmapType;

    public BitmapCallback(int i) {
        this.bitmapType = i;
    }

    @Override // p007cj.mobile.p015wm.okhttp.convert.Converter
    public Bitmap convertResponse(Response response) {
        ResponseBody responseBodyBody = response.body();
        try {
            Bitmap bitmapConvertResponse = (this.bitmapType == 1 ? BitmapConvertV2.getDefaultSmall() : BitmapConvertV2.getDefaultLarge()).convertResponse(response);
            if (bitmapConvertResponse == null) {
                Log.w(dexc.dexa("CjunbqDbmmcbdl"), dexc.dexa("efdpef!sfuvso!ovmm-!vsm>") + response.request().url());
            }
            if (responseBodyBody != null) {
                responseBodyBody.close();
            }
            return bitmapConvertResponse;
        } catch (Throwable th) {
            if (responseBodyBody != null) {
                try {
                    responseBodyBody.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
