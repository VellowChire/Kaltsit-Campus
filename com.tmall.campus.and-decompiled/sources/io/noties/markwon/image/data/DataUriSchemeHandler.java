package io.noties.markwon.image.data;

import android.net.Uri;
import androidx.annotation.NonNull;
import io.noties.markwon.image.ImageItem;
import io.noties.markwon.image.SchemeHandler;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
public class DataUriSchemeHandler extends SchemeHandler {
    public static final String SCHEME = "data";
    private static final String START = "data:";
    private final DataUriDecoder uriDecoder;
    private final DataUriParser uriParser;

    @NonNull
    public static DataUriSchemeHandler create() {
        return new DataUriSchemeHandler(DataUriParser.create(), DataUriDecoder.create());
    }

    public DataUriSchemeHandler(@NonNull DataUriParser dataUriParser, @NonNull DataUriDecoder dataUriDecoder) {
        this.uriParser = dataUriParser;
        this.uriDecoder = dataUriDecoder;
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public ImageItem handle(@NonNull String str, @NonNull Uri uri, int i, int i2) {
        if (!str.startsWith(START)) {
            throw new IllegalStateException("Invalid data-uri: " + str);
        }
        DataUri dataUri = this.uriParser.parse(str.substring(5));
        if (dataUri == null) {
            throw new IllegalStateException("Invalid data-uri: " + str);
        }
        try {
            byte[] bArrDecode = this.uriDecoder.decode(dataUri);
            if (bArrDecode == null) {
                throw new IllegalStateException("Decoding data-uri failed: " + str);
            }
            return ImageItem.withDecodingNeeded(dataUri.contentType(), new ByteArrayInputStream(bArrDecode));
        } catch (Throwable th) {
            throw new IllegalStateException("Cannot decode data-uri: " + str, th);
        }
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public Collection<String> supportedSchemes() {
        return Collections.singleton("data");
    }
}
