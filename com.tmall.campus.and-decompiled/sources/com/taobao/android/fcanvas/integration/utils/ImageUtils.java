package com.taobao.android.fcanvas.integration.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import com.taobao.android.fcanvas.integration.CanvasViewManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ImageUtils {
    private static final String TAG = "ImageUtils";

    private ImageUtils() {
    }

    public static String imagePixelsToBase64(byte[] bArr, int i, int i2, int i3, int i4, String str, float f) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.equals("image/png", str) && !TextUtils.equals("image/jpeg", str)) {
            Log.i(TAG, "invalid image type:" + str);
            return "";
        }
        byte[] bArrCompressImageData = compressImageData(bArr, i, i2, i3, i4, formatOutImageFileType(str), f);
        if (bArr != null && bArr.length > 0) {
            String str2 = "data:" + str + ";base64,";
            String strEncodeToString = Base64.encodeToString(bArrCompressImageData, 2);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return "";
            }
            sb.append(str2);
            sb.append(strEncodeToString);
            return sb.toString();
        }
        Log.i(TAG, "bytes is empty");
        return "";
    }

    public static String imageBitmapToBase64(String str, String str2, float f) {
        Bitmap.CompressFormat compressFormat;
        String str3 = "png".equalsIgnoreCase(str2) ? "png" : "jpg";
        TextureView orNull = CanvasViewManager.getInstance().getOrNull(str);
        Bitmap bitmap = orNull != null ? orNull.getBitmap() : null;
        if (bitmap == null) {
            return "data:,";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = (int) (f * 100.0f);
        if (TextUtils.equals(str3.toLowerCase(), "png")) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        bitmap.compress(compressFormat, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 0) {
            String str4 = "data:" + str3 + ";base64,";
            String strEncodeToString = Base64.encodeToString(byteArray, 2);
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(strEncodeToString)) {
                sb.append(str4);
                sb.append(strEncodeToString);
                return sb.toString();
            }
        }
        return "data:,";
    }

    public static String saveImageData(String str, boolean z, int i, int i2, int i3, int i4, int i5, int i6, String str2, float f, boolean z2) {
        Context context;
        Bitmap bitmap;
        Bitmap.CompressFormat compressFormat;
        OutputStream fileOutputStream;
        File file;
        TextureView orNull = CanvasViewManager.getInstance().getOrNull(str);
        if (orNull == null || (context = orNull.getContext()) == null || (bitmap = orNull.getBitmap()) == null) {
            return null;
        }
        int i7 = (int) (100.0f * f);
        if (TextUtils.equals(str2.toLowerCase(), "png")) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        try {
            if (!(context instanceof Activity)) {
                return null;
            }
            if (!z2) {
                File file2 = new File(context.getFilesDir(), "canvas-dat-" + System.currentTimeMillis() + "." + str2);
                fileOutputStream = new FileOutputStream(file2);
                file = file2;
            } else {
                ContentResolver contentResolver = context.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", "canvas-dat-" + System.currentTimeMillis() + "." + str2);
                contentValues.put("mime_type", compressFormat == Bitmap.CompressFormat.JPEG ? "image/jpeg" : "image/png");
                Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert == null) {
                    return null;
                }
                fileOutputStream = contentResolver.openOutputStream(uriInsert);
                try {
                    Cursor cursorQuery = contentResolver.query(uriInsert, new String[]{"_data"}, null, null, null);
                    if (cursorQuery == null) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        return null;
                    }
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    cursorQuery.close();
                    file = new File(string);
                } catch (Throwable th) {
                    th = th;
                    try {
                        Log.e(TAG, "unable to save image data", th);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th2;
                    }
                }
            }
            Matrix matrix = new Matrix();
            int iMin = Math.min(i3, bitmap.getWidth());
            int iMin2 = Math.min(i4, bitmap.getHeight());
            matrix.postScale(Math.min(i5, bitmap.getWidth()) / iMin, Math.min(i6, bitmap.getHeight()) / iMin2);
            Bitmap.createBitmap(bitmap, Math.max(0, i), Math.max(0, i2), Math.max(0, iMin), Math.max(0, iMin2), matrix, false).compress(compressFormat, i7, fileOutputStream);
            if (fileOutputStream != null) {
                fileOutputStream.flush();
            }
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(file));
            context.sendBroadcast(intent);
            String absolutePath = file.getAbsolutePath();
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception unused4) {
                }
            }
            return absolutePath;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static byte[] compressImageData(byte[] bArr, int i, int i2, int i3, int i4, String str, float f) {
        Bitmap.CompressFormat compressFormat;
        if (bArr == null || bArr.length <= 0) {
            Log.i(TAG, "compressImageData: bytes is empty");
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = (int) (f * 100.0f);
        if (TextUtils.equals(str.toLowerCase(), "png")) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        Bitmap.createScaledBitmap(bitmapCreateBitmap, i3, i4, true).compress(compressFormat, i5, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static String formatOutImageFileType(String str) {
        if (TextUtils.equals("image/png", str)) {
            return "png";
        }
        if (!TextUtils.equals("image/jpeg", str)) {
            return "";
        }
        return "jpg";
    }
}
