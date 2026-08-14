package io.noties.markwon.image.file;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import io.noties.markwon.image.ImageItem;
import io.noties.markwon.image.SchemeHandler;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class FileSchemeHandler extends SchemeHandler {
    private static final String FILE_ANDROID_ASSETS = "android_asset";
    public static final String SCHEME = "file";

    @Nullable
    private final AssetManager assetManager;

    @NonNull
    public static FileSchemeHandler createWithAssets(@NonNull AssetManager assetManager) {
        return new FileSchemeHandler(assetManager);
    }

    @NonNull
    public static FileSchemeHandler createWithAssets(@NonNull Context context) {
        return new FileSchemeHandler(context.getAssets());
    }

    @NonNull
    public static FileSchemeHandler create() {
        return new FileSchemeHandler(null);
    }

    public FileSchemeHandler(@Nullable AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public ImageItem handle(@NonNull String str, @NonNull Uri uri, int i, int i2) {
        InputStream bufferedInputStream;
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() == 0) {
            throw new IllegalStateException("Invalid file path: " + str);
        }
        boolean zEquals = FILE_ANDROID_ASSETS.equals(pathSegments.get(0));
        String lastPathSegment = uri.getLastPathSegment();
        if (zEquals) {
            if (this.assetManager != null) {
                StringBuilder sb = new StringBuilder();
                int size = pathSegments.size();
                for (int i3 = 1; i3 < size; i3++) {
                    if (i3 != 1) {
                        sb.append(DXTemplateNamePathUtil.DIR);
                    }
                    sb.append(pathSegments.get(i3));
                }
                try {
                    bufferedInputStream = this.assetManager.open(sb.toString());
                } catch (IOException e) {
                    throw new IllegalStateException("Exception obtaining asset file: " + str + ", path: " + sb.toString(), e);
                }
            } else {
                throw new IllegalStateException("Supplied file path points to assets, but FileSchemeHandler was not supplied with AssetsManager. Use `#createWithAssets` factory method to create FileSchemeHandler that can handle android assets");
            }
        } else {
            String path = uri.getPath();
            if (TextUtils.isEmpty(path)) {
                throw new IllegalStateException("Invalid file path: " + str + ", " + path);
            }
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(path)));
            } catch (FileNotFoundException e2) {
                throw new IllegalStateException("Exception reading file: " + str, e2);
            }
        }
        return ImageItem.withDecodingNeeded(MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(lastPathSegment)), bufferedInputStream);
    }

    @Override // io.noties.markwon.image.SchemeHandler
    @NonNull
    public Collection<String> supportedSchemes() {
        return Collections.singleton(SCHEME);
    }
}
