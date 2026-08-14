package io.noties.markwon.image.data;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DataUriDecoder {
    @Nullable
    public abstract byte[] decode(@NonNull DataUri dataUri) throws Throwable;

    @NonNull
    public static DataUriDecoder create() {
        return new Impl();
    }

    public static class Impl extends DataUriDecoder {
        private static final String CHARSET = "UTF-8";

        @Override // io.noties.markwon.image.data.DataUriDecoder
        @Nullable
        public byte[] decode(@NonNull DataUri dataUri) throws Throwable {
            String strData = dataUri.data();
            if (TextUtils.isEmpty(strData)) {
                return null;
            }
            if (dataUri.base64()) {
                return Base64.decode(strData.getBytes("UTF-8"), 0);
            }
            return strData.getBytes("UTF-8");
        }
    }
}
