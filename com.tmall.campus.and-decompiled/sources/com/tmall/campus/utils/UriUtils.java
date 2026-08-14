package com.tmall.campus.utils;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class UriUtils {
    public static String getFilePathByUri(Context context, Uri uri) {
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            return getRealPathFromUriAboveApi19(context, uri);
        }
        if (FileSchemeHandler.SCHEME.equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public static String getRealPathFromUriAboveApi19(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (isMediaDocument(uri)) {
                String str = documentId.split(SymbolExpUtil.SYMBOL_COLON)[0];
                String[] strArr = {documentId.split(SymbolExpUtil.SYMBOL_COLON)[1]};
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataColumn(context, uri2, "_id=?", strArr);
            }
            if (isDownloadsDocument(uri)) {
                return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
            }
            if (!isExternalStorageDocument(uri)) {
                return null;
            }
            String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(SymbolExpUtil.SYMBOL_COLON);
            if (!"primary".equalsIgnoreCase(strArrSplit[0])) {
                return null;
            }
            return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            return getDataColumn(context, uri, null, null);
        }
        if (FileSchemeHandler.SCHEME.equals(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery;
        String[] strArr2 = {"_data"};
        try {
            cursorQuery = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(strArr2[0]));
                }
                return null;
            } catch (Exception unused) {
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            }
        } catch (Exception unused2) {
            cursorQuery = null;
        }
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static long getFileSize(Uri uri) {
        int columnIndex;
        long j = -1;
        if (uri == null) {
            return -1L;
        }
        try {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                Cursor cursorQuery = AppInfo.getAppContext().getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_size")) != -1) {
                    j = cursorQuery.getLong(columnIndex);
                }
                if (cursorQuery == null) {
                    return j;
                }
                cursorQuery.close();
                return j;
            }
            if (!FileSchemeHandler.SCHEME.equalsIgnoreCase(uri.getScheme())) {
                return -1L;
            }
            File file = new File(uri.getPath());
            if (file.exists()) {
                return file.length();
            }
            return -1L;
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static String getFileName(Uri uri) {
        int columnIndex;
        String name = "";
        if (uri == null) {
            return "";
        }
        try {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                Cursor cursorQuery = AppInfo.getAppContext().getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) != -1) {
                    name = cursorQuery.getString(columnIndex);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } else if (FileSchemeHandler.SCHEME.equalsIgnoreCase(uri.getScheme())) {
                name = new File(uri.getPath()).getName();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return name.toLowerCase();
    }

    public static InputStream getUriInputStream(Uri uri) {
        InputStream inputStreamNewInputStream = null;
        if (uri == null) {
            return null;
        }
        try {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                inputStreamNewInputStream = AppInfo.getAppContext().getContentResolver().openInputStream(uri);
            } else if (FileSchemeHandler.SCHEME.equalsIgnoreCase(uri.getScheme())) {
                inputStreamNewInputStream = Files.newInputStream(new File(uri.getPath()).toPath(), new OpenOption[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return inputStreamNewInputStream;
    }
}
