package com.taobao.phenix.loader.file;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.SchemeInfo;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultFileLoader implements FileLoader {
    public static boolean mUseNewThumbNail;

    @Override // com.taobao.phenix.loader.file.FileLoader
    public ResponseData load(SchemeInfo schemeInfo, String str, Map<String, String> map) throws Resources.NotFoundException, IOException, UnSupportedSchemeException {
        int i;
        int i2 = schemeInfo.type;
        if (i2 != 33) {
            if (i2 == 34) {
                Context contextApplicationContext = Phenix.instance().applicationContext();
                if (contextApplicationContext == null) {
                    throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(asset) loading");
                }
                InputStream inputStreamOpen = contextApplicationContext.getResources().getAssets().open(schemeInfo.path);
                return new ResponseData(inputStreamOpen, inputStreamOpen.available());
            }
            if (i2 == 36) {
                Context contextApplicationContext2 = Phenix.instance().applicationContext();
                if (contextApplicationContext2 == null) {
                    throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(resource) loading");
                }
                TypedValue typedValue = new TypedValue();
                InputStream inputStreamOpenRawResource = contextApplicationContext2.getResources().openRawResource(schemeInfo.resId, typedValue);
                return new ResponseData(inputStreamOpenRawResource, inputStreamOpenRawResource.available(), typedValue);
            }
            if (i2 == 40) {
                byte[] bArrDecode = Base64.decode(schemeInfo.base64, 0);
                return new ResponseData(bArrDecode, 0, bArrDecode.length);
            }
            if (i2 == 48) {
                try {
                    return Phenix.instance().getExtendedSchemeHandlers().get(schemeInfo.handleIndex).handleScheme(str);
                } catch (IndexOutOfBoundsException unused) {
                    throw new UnSupportedSchemeException(i2);
                }
            }
            throw new UnSupportedSchemeException(i2);
        }
        if (str.startsWith("content://")) {
            Context contextApplicationContext3 = Phenix.instance().applicationContext();
            if (contextApplicationContext3 == null) {
                throw new IOException("Phenix.with(Context) hasn't been called before FileLoader UriContent loading");
            }
            InputStream inputStreamOpenInputStream = contextApplicationContext3.getContentResolver().openInputStream(Uri.parse(str));
            if (mUseNewThumbNail && Build.VERSION.SDK_INT >= 29 && ((i = schemeInfo.thumbnailType) == 1 || i == 3)) {
                byte[] thumbnail = new ExifInterface(inputStreamOpenInputStream).getThumbnail();
                inputStreamOpenInputStream.close();
                inputStreamOpenInputStream = (thumbnail == null || thumbnail.length <= 0) ? contextApplicationContext3.getContentResolver().openInputStream(Uri.parse(str)) : new ByteArrayInputStream(thumbnail);
            }
            return new ResponseData(inputStreamOpenInputStream, inputStreamOpenInputStream.available());
        }
        String thumbnailPath = schemeInfo.path;
        int i3 = schemeInfo.thumbnailType;
        if (i3 == 1 || i3 == 3) {
            Context contextApplicationContext4 = Phenix.instance().applicationContext();
            if (contextApplicationContext4 == null) {
                throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(thumbnail) loading");
            }
            String thumbnailPath2 = getThumbnailPath(contextApplicationContext4, thumbnailPath, schemeInfo.thumbnailType, false);
            thumbnailPath = TextUtils.isEmpty(thumbnailPath2) ? getThumbnailPath(contextApplicationContext4, thumbnailPath, schemeInfo.thumbnailType, true) : thumbnailPath2;
            if (TextUtils.isEmpty(thumbnailPath) || !new File(thumbnailPath).exists()) {
                if (schemeInfo.useOriginIfThumbNotExist) {
                    thumbnailPath = schemeInfo.path;
                } else {
                    throw new IOException("Retrieved thumbnail(type:" + schemeInfo.thumbnailType + ") failed from local path");
                }
            }
        }
        File file = new File(thumbnailPath);
        return new ResponseData(new FileInputStream(file), (int) file.length());
    }

    public String getThumbnailPath(Context context, String str, int i, boolean z) {
        Uri uri;
        Cursor cursorQueryMiniThumbnail;
        if (z) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        Uri uri2 = uri;
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = contentResolver.query(uri2, new String[]{"_id"}, "_data=?", new String[]{str}, null);
        if (cursorQuery != null) {
            j = cursorQuery.moveToFirst() ? cursorQuery.getInt(cursorQuery.getColumnIndex("_id")) : -1L;
            cursorQuery.close();
        }
        if (j > 0) {
            if (z) {
                cursorQueryMiniThumbnail = contentResolver.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{"_data"}, "video_id=" + j + " AND kind=" + i, null, null);
            } else {
                cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(contentResolver, j, i, null);
            }
            if (cursorQueryMiniThumbnail != null) {
                string = cursorQueryMiniThumbnail.moveToFirst() ? cursorQueryMiniThumbnail.getString(cursorQueryMiniThumbnail.getColumnIndexOrThrow("_data")) : null;
                cursorQueryMiniThumbnail.close();
            }
        }
        return string;
    }
}
