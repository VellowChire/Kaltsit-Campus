package com.luck.picture.lib.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.luck.picture.lib.basic.PictureContentResolver;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1574uc.crashsdk.export.LogType;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class BitmapUtils {
    private static final int ARGB_8888_MEMORY_BYTE = 4;
    private static final int MAX_BITMAP_SIZE = 104857600;

    /* JADX WARN: Removed duplicated region for block: B:61:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void rotateImage(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Bitmap bitmapRotatingImage;
        FileOutputStream fileOutputStream2;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeFile;
        FileOutputStream fileOutputStream3;
        InputStream inputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream4 = null;
        InputStream inputStream2 = null;
        inputStream = null;
        try {
            int pictureDegree = readPictureDegree(context, str);
            if (pictureDegree > 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = null;
                        bitmapRotatingImage = null;
                        inputStream = inputStreamOpenInputStream;
                        try {
                            e.printStackTrace();
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null || bitmapRotatingImage.isRecycled()) {
                                return;
                            }
                            bitmapRotatingImage.recycle();
                        } catch (Throwable th) {
                            th = th;
                            PictureFileUtils.close(inputStream);
                            PictureFileUtils.close(fileOutputStream);
                            if (bitmapRotatingImage != null && !bitmapRotatingImage.isRecycled()) {
                                bitmapRotatingImage.recycle();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                        bitmapRotatingImage = null;
                        inputStream = inputStreamOpenInputStream;
                        PictureFileUtils.close(inputStream);
                        PictureFileUtils.close(fileOutputStream);
                        if (bitmapRotatingImage != null) {
                            bitmapRotatingImage.recycle();
                        }
                        throw th;
                    }
                } else {
                    BitmapFactory.decodeFile(str, options);
                    inputStreamOpenInputStream = null;
                }
                options.inSampleSize = computeSize(options.outWidth, options.outHeight);
                options.inJustDecodeBounds = false;
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    bitmapDecodeFile = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                } else {
                    bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                }
                if (bitmapDecodeFile != null) {
                    try {
                        bitmapRotatingImage = rotatingImage(bitmapDecodeFile, pictureDegree);
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = null;
                        bitmapRotatingImage = bitmapDecodeFile;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        bitmapRotatingImage = bitmapDecodeFile;
                    }
                    try {
                        if (PictureMimeType.isContent(str)) {
                            fileOutputStream3 = (FileOutputStream) PictureContentResolver.openOutputStream(context, Uri.parse(str));
                        } else {
                            fileOutputStream3 = new FileOutputStream(str);
                        }
                        fileOutputStream4 = fileOutputStream3;
                        saveBitmapFile(bitmapRotatingImage, fileOutputStream4);
                        fileOutputStream2 = fileOutputStream4;
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream4;
                        inputStream = inputStreamOpenInputStream;
                        e.printStackTrace();
                        PictureFileUtils.close(inputStream);
                        PictureFileUtils.close(fileOutputStream);
                        if (bitmapRotatingImage != null) {
                            return;
                        } else {
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream4;
                        inputStream = inputStreamOpenInputStream;
                        PictureFileUtils.close(inputStream);
                        PictureFileUtils.close(fileOutputStream);
                        if (bitmapRotatingImage != null) {
                        }
                        throw th;
                    }
                } else {
                    fileOutputStream2 = null;
                    bitmapRotatingImage = bitmapDecodeFile;
                }
                inputStream2 = inputStreamOpenInputStream;
            } else {
                fileOutputStream2 = null;
                bitmapRotatingImage = null;
            }
            PictureFileUtils.close(inputStream2);
            PictureFileUtils.close(fileOutputStream2);
            if (bitmapRotatingImage == null || bitmapRotatingImage.isRecycled()) {
                return;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
            bitmapRotatingImage = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            bitmapRotatingImage = null;
        }
        bitmapRotatingImage.recycle();
    }

    public static Bitmap rotatingImage(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static void saveBitmapFile(Bitmap bitmap, FileOutputStream fileOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
            PictureFileUtils.close(fileOutputStream);
            PictureFileUtils.close(byteArrayOutputStream);
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            e.printStackTrace();
            PictureFileUtils.close(fileOutputStream);
            PictureFileUtils.close(byteArrayOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            PictureFileUtils.close(fileOutputStream);
            PictureFileUtils.close(byteArrayOutputStream2);
            throw th;
        }
    }

    public static int readPictureDegree(Context context, String str) {
        ExifInterface exifInterface;
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                if (PictureMimeType.isContent(str)) {
                    inputStreamOpenInputStream = PictureContentResolver.openInputStream(context, Uri.parse(str));
                    exifInterface = new ExifInterface(inputStreamOpenInputStream);
                } else {
                    exifInterface = new ExifInterface(str);
                }
                int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return 180;
                }
                if (attributeInt == 6) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return 90;
                }
                if (attributeInt != 8) {
                    PictureFileUtils.close(inputStreamOpenInputStream);
                    return 0;
                }
                PictureFileUtils.close(inputStreamOpenInputStream);
                return 270;
            } catch (Exception e) {
                e.printStackTrace();
                PictureFileUtils.close(inputStreamOpenInputStream);
                return 0;
            }
        } catch (Throwable th) {
            PictureFileUtils.close(inputStreamOpenInputStream);
            throw th;
        }
    }

    public static int[] getMaxImageSize(int i, int i2) {
        int i3 = -1;
        if (i == 0 && i2 == 0) {
            return new int[]{-1, -1};
        }
        int iComputeSize = computeSize(i, i2);
        long totalMemory = getTotalMemory();
        boolean z = false;
        int i4 = iComputeSize;
        int i5 = -1;
        while (!z) {
            i3 = i / i4;
            i5 = i2 / i4;
            if (i3 * i5 * 4 > totalMemory) {
                i4 *= 2;
            } else {
                z = true;
            }
        }
        return new int[]{i3, i5};
    }

    public static long getTotalMemory() {
        long j = Runtime.getRuntime().totalMemory();
        if (j > 104857600) {
            return 104857600L;
        }
        return j;
    }

    public static int computeSize(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d <= 0.5625d && d > 0.5d) {
                int i3 = iMax / LogType.UNEXP_ANR;
                if (i3 == 0) {
                    return 1;
                }
                return i3;
            }
            return (int) Math.ceil(((double) iMax) / (1280.0d / d));
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / LogType.UNEXP_ANR;
        }
        return 4;
    }
}
