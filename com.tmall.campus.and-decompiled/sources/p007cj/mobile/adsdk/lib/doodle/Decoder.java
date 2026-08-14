package p007cj.mobile.adsdk.lib.doodle;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import p007cj.mobile._b5;
import p007cj.mobile._by;
import p007cj.mobile._bz;
import p007cj.mobile._df;
import p007cj.mobile._fq;
import p007cj.mobile._fy;
import p007cj.mobile._ib;
import p007cj.mobile._lv;

/* JADX INFO: loaded from: classes.dex */
final class Decoder {
    private static final String DOODLE_LOG_TAG = "PtgImageDecoder";
    private static final String TAG = "Decoder";

    private static Bitmap centerCrop(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = width * i2;
        int i4 = i * height;
        int i5 = i3 - i4;
        if (i5 > 0) {
            float f = width;
            float f2 = (f - (i4 / i2)) * 0.5f;
            if (f2 <= 0.0f) {
                return bitmap;
            }
            float f3 = 2.0f * f2;
            return f3 < f ? Bitmap.createBitmap(bitmap, Math.round(f2), 0, Math.round(f - f3), height) : bitmap;
        }
        if (i5 >= 0) {
            return bitmap;
        }
        float f4 = height;
        float f5 = (f4 - (i3 / i)) * 0.5f;
        if (f5 <= 0.0f) {
            return bitmap;
        }
        float f6 = 2.0f * f5;
        return f6 < f4 ? Bitmap.createBitmap(bitmap, 0, Math.round(f5), width, Math.round(f4 - f6)) : bitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r0 != 5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0.equals("mov") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap decode(_bz _bzVar, _lv _lvVar) {
        int iM476_c = _bzVar.m476_c();
        if (iM476_c != 1) {
            if (iM476_c != 2) {
                if (iM476_c != 3) {
                    if (iM476_c != 4) {
                    }
                }
            }
            return decodeVideo(_bzVar, _lvVar);
        }
        if (!_bzVar.f420_a.startsWith("content://media/external/video/")) {
            int length = _bzVar.f420_a.length();
            if (length > 3) {
                String lowerCase = _bzVar.f420_a.substring(length - 3, length).toLowerCase();
                if (!lowerCase.equals("mp4")) {
                }
            }
            return decodeImage(_bzVar, _lvVar);
        }
        return decodeVideo(_bzVar, _lvVar);
    }

    public static Bitmap decodeFile(String str, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:94:0x015a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap decodeImage(_bz _bzVar, _lv _lvVar) {
        int iM562_a;
        boolean z;
        Bitmap bitmapM475_b;
        int iRound;
        int iMin;
        int iRound2;
        int iMin2;
        int iM476_c;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        options.inMutable = true;
        int i = _lvVar.f1823_g;
        if (i != 0) {
            boolean z2 = i == 2 || (i == 3 && ((iM476_c = _bzVar.m476_c()) == 7 || iM476_c == 9 || iM476_c == 11 || iM476_c == 13));
            options.inPreferredConfig = z2 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
            if (z2) {
                _lvVar.f1823_g = 2;
                options.inDither = true;
            }
        }
        if (_bzVar.m477_d()) {
            iM562_a = _bzVar.f425_f != null ? _df.m562_a(new ByteArrayInputStream(_bzVar.f425_f)) : _bzVar.f421_b.mo478_a();
            z = iM562_a >= 5;
        } else {
            iM562_a = 0;
            z = false;
        }
        _b5 _b5Var = _lvVar.f1822_f;
        if (_b5Var == _b5.NOT_SET) {
            _b5Var = _b5.NO_CLIP;
        }
        _b5 _b5Var2 = _b5.NO_CLIP;
        if (_b5Var != _b5Var2) {
            options.inJustDecodeBounds = true;
            _bzVar.m475_b(options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                _b5Var = _b5Var2;
            }
            options.inJustDecodeBounds = false;
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int i4 = z ? _lvVar.f1821_e : _lvVar.f1820_d;
        int i5 = z ? _lvVar.f1820_d : _lvVar.f1821_e;
        int iOrdinal = _b5Var.ordinal();
        if (iOrdinal == 1) {
            bitmapM475_b = _bzVar.m475_b(options);
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                int i6 = i2 * i5;
                int i7 = i4 * i3;
                if (iOrdinal != 5) {
                    if (i6 > i7) {
                        if (i2 > i4) {
                            options.inScaled = true;
                            options.inTargetDensity = i4;
                            options.inDensity = i2;
                        }
                    } else if (i3 > i5) {
                        options.inScaled = true;
                        options.inTargetDensity = i5;
                        options.inDensity = i3;
                    }
                    bitmapM475_b = _bzVar.m475_b(options);
                } else {
                    if (i6 > i7) {
                        if (i3 > i5) {
                            options.inScaled = true;
                            options.inTargetDensity = i5;
                            options.inDensity = i3;
                        }
                    } else if (i2 > i4) {
                        options.inScaled = true;
                        options.inTargetDensity = i4;
                        options.inDensity = i2;
                    }
                    bitmapM475_b = _bzVar.m475_b(options);
                    if (bitmapM475_b != null) {
                        bitmapM475_b = centerCrop(bitmapM475_b, i4, i5);
                    }
                }
            } else if (i2 > i4 || i3 > i5) {
                if (i2 > i4) {
                    iRound = Math.round((i2 - i4) * 0.5f);
                    iMin = Math.min(i4 + iRound, i2);
                } else {
                    iRound = 0;
                    iMin = i2;
                }
                if (i3 > i5) {
                    iRound2 = Math.round((i3 - i5) * 0.5f);
                    iMin2 = Math.min(i5 + iRound2, i3);
                } else {
                    iRound2 = 0;
                    iMin2 = i3;
                }
                Rect rect = new Rect(iRound, iRound2, iMin, iMin2);
                byte[] bArr = _bzVar.f425_f;
                bitmapM475_b = bArr != null ? BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, options) : _bzVar.f421_b.mo480_a(rect, options);
            }
        } else if (i2 > i4 || i3 > i5) {
            Rect rect2 = new Rect(0, 0, Math.min(i2, i4), Math.min(i3, i5));
            byte[] bArr2 = _bzVar.f425_f;
            bitmapM475_b = bArr2 != null ? BitmapRegionDecoder.newInstance(bArr2, 0, bArr2.length, false).decodeRegion(rect2, options) : _bzVar.f421_b.mo480_a(rect2, options);
        }
        Bitmap bitmapCreateBitmap = bitmapM475_b;
        if (bitmapCreateBitmap == null) {
            StringBuilder sbM779_a = _ib.m779_a("Not support to decode the file: ");
            sbM779_a.append(_fy.m694_a(_bzVar.m476_c()));
            throw new IllegalArgumentException(sbM779_a.toString());
        }
        if (iM562_a > 1) {
            Matrix matrix = new Matrix();
            switch (iM562_a) {
                case 2:
                    matrix.setScale(-1.0f, 1.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 3:
                    matrix.setRotate(180.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 4:
                    matrix.setRotate(180.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 5:
                    matrix.setRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 6:
                    matrix.setRotate(90.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 7:
                    matrix.setRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
                case 8:
                    matrix.setRotate(-90.0f);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                    break;
            }
        }
        if (_fq.m688_a()) {
            logResult(bitmapCreateBitmap, _lvVar, i2, i3);
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap decodeVideo(_bz _bzVar, _lv _lvVar) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (_bzVar.f425_f != null) {
                mediaMetadataRetriever.setDataSource(new _by(_bzVar));
            } else {
                _bzVar.f421_b.mo481_a(mediaMetadataRetriever);
            }
            int i6 = _lvVar.f1820_d;
            int i7 = _lvVar.f1821_e;
            _b5 _b5Var = _lvVar.f1822_f;
            int i8 = 0;
            Bitmap frameAtTime = null;
            if (Build.VERSION.SDK_INT < 27 || i6 <= 0 || i7 <= 0 || _b5Var == _b5.NO_CLIP || _b5Var == _b5.MATRIX || _b5Var == _b5.CENTER) {
                i = 0;
            } else {
                try {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } catch (Throwable th) {
                    th = th;
                    i2 = 0;
                    i3 = 0;
                }
                if (TextUtils.isEmpty(strExtractMetadata) || TextUtils.isEmpty(strExtractMetadata2) || TextUtils.isEmpty(strExtractMetadata3)) {
                    i4 = 0;
                    i3 = 0;
                    if (i8 <= 0 || i3 <= 0) {
                        i = i3;
                    } else {
                        if (i4 == 90 || i4 == 270) {
                            i5 = i3;
                            i = i8;
                        } else {
                            i = i3;
                            i5 = i8;
                        }
                        float fMin = Math.min(getScale(i5, i, i6, i7, _b5Var, false), 1.0f);
                        try {
                            frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(-1L, 2, Math.round(i5 * fMin), Math.round(fMin * i));
                        } catch (Throwable th2) {
                            _fq.m687_a(TAG, th2);
                        }
                        i8 = i5;
                    }
                } else {
                    i2 = Integer.parseInt(strExtractMetadata);
                    try {
                        i3 = Integer.parseInt(strExtractMetadata2);
                        try {
                            i8 = Integer.parseInt(strExtractMetadata3);
                        } catch (Throwable th3) {
                            th = th3;
                            _fq.m687_a(TAG, th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i3 = 0;
                    }
                    int i9 = i8;
                    i8 = i2;
                    i4 = i9;
                    if (i8 <= 0) {
                        i = i3;
                    }
                }
                _fq.m687_a(TAG, th);
                int i92 = i8;
                i8 = i2;
                i4 = i92;
                if (i8 <= 0) {
                }
            }
            if (frameAtTime == null) {
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(-1L, 2);
            }
            Bitmap bitmapHandleScaleAndCrop = handleScaleAndCrop(frameAtTime, _lvVar);
            if (_fq.m688_a()) {
                logResult(bitmapHandleScaleAndCrop, _lvVar, i8, i);
            }
            int i10 = Build.VERSION.SDK_INT;
            mediaMetadataRetriever.release();
            if (bitmapHandleScaleAndCrop != null) {
                return bitmapHandleScaleAndCrop;
            }
            throw new IllegalArgumentException("Not support to decode the file");
        } catch (Throwable th5) {
            int i11 = Build.VERSION.SDK_INT;
            mediaMetadataRetriever.release();
            throw th5;
        }
    }

    public static int findResourceId(Context context, String str) {
        Resources resources;
        if (context == null || TextUtils.isEmpty(str) || (resources = context.getResources()) == null) {
            return -1;
        }
        return resources.getIdentifier(str, "drawable", context.getPackageName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x001f, code lost:
    
        return r6 / r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        return r5 / r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float getScale(int i, int i2, int i3, int i4, _b5 _b5Var, boolean z) {
        if (i > 0 && i2 > 0 && i3 > 0 && i4 > 0) {
            if (_b5Var != _b5.CENTER_CROP) {
                boolean z2 = _b5Var == _b5.CENTER_INSIDE;
                if (i * i4 > i3 * i2) {
                    if (!z2) {
                    }
                } else if (!z2) {
                }
            } else if (i * i4 > i3 * i2) {
                if (!z) {
                }
            } else if (!z) {
            }
        }
        return 1.0f;
    }

    public static Bitmap handleScaleAndCrop(Bitmap bitmap, _lv _lvVar) {
        Bitmap bitmapCreateBitmap;
        if (bitmap == null) {
            return null;
        }
        int i = _lvVar.f1820_d;
        int i2 = _lvVar.f1821_e;
        _b5 _b5Var = _lvVar.f1822_f;
        if (i <= 0 || i2 <= 0 || _b5Var == _b5.NO_CLIP || _b5Var == _b5.MATRIX || _b5Var == _b5.CENTER) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float scale = getScale(width, height, i, i2, _b5Var, false);
        if (scale != 1.0f) {
            Matrix matrix = new Matrix();
            matrix.postScale(scale, scale);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } else {
            bitmapCreateBitmap = bitmap;
        }
        return (bitmapCreateBitmap == null || _b5Var != _b5.CENTER_CROP) ? bitmapCreateBitmap : centerCrop(bitmapCreateBitmap, i, i2);
    }

    private static void logResult(Bitmap bitmap, _lv _lvVar, int i, int i2) {
        if (bitmap != null) {
            Log.i(TAG, "source:" + i + "x" + i2 + " target:" + _lvVar.f1820_d + "x" + _lvVar.f1821_e + " result:" + bitmap.getWidth() + "x" + bitmap.getHeight());
        }
    }

    private static void printELog(String str) {
    }

    public static void ptgOnDecodeFailure(int i) {
        printELog("ptgOnDecodeFailure failed: code=" + i);
    }
}
