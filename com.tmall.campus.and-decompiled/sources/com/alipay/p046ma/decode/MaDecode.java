package com.alipay.p046ma.decode;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.text.TextUtils;
import com.alipay.p046ma.MaBuryRecord;
import com.alipay.p046ma.MaLogger;
import com.alipay.p046ma.analyze.api.MaEngineAPI;
import com.alipay.p046ma.util.ImageTool;
import com.alipay.p046ma.util.StringEncodeUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes2.dex */
public class MaDecode {
    public static final String DIAGNOSE_SCAN_FOCUS = "diagnose_scan_focus";
    public static final String FRAME_READ_INFO_BINARIZE_ID = "BINARIZE_ID";
    public static final String FRAME_READ_INFO_FRAME_ID = "FRAME_ID";
    public static final String FRAME_READ_INFO_READ_STEPS = "READ_STEPS";
    public static final String IMAGE_INFO_BLOCK_MAX_STDDEV = "imageInfoBlockMaxStdDev";
    public static final String IMAGE_INFO_ENTROPY = "imageInfoEntropy";
    public static final String IMAGE_INFO_GLOBAL_STDDEV = "imageInfoGlobalStdDev";
    public static final String KEY_SCANNOTHINGDURATION = "scanNothingDuration";
    public static final int QR_PARTITION_SOURCE_TRADITION = 0;
    public static final int QR_PARTITION_SOURCE_XNN = 1;
    public static final String SCAN_STATISTICS_PERF = "scan_statistics_perf";
    public static final String SCAN_UPLOAD_IMAGE = "scan_upload_image";
    public static final String SO_NAME = "decode1001654931d0";
    public static final String TAG = "MaDecode";
    public static final String USE_OLD_ENCODE = "USE_OLD_ENCODE";
    public static int decodeThreadTID = 0;
    public static long firstFrameIn = -1;
    public static long frameEngineIn = -1;
    private static boolean isInDecoding = false;
    public static long sEngineSoLoadedTimestamp = 0;
    public static String sInitedReaderParams = null;
    public static boolean useOldEncodeGuess = false;

    public static native int AISetup(String str, String str2, String str3, String str4);

    public static native int AIUninstall();

    public static native int cameraDecodeInit();

    public static native int cameraDecodeUnInit();

    private static native DecodeResult[] codeDecodeWithBinary(byte[] bArr, int i, int i2, int i3, Rect rect, int i4, int i5, String str, String[] strArr);

    private static native DecodeResult codeDecodeWithQr(byte[] bArr, int i, int i2, int i3, int i4);

    private static native Object enableFastBitmapDecode();

    public static native Map getDecodeInfo();

    public static native Map getFrameReadInfo();

    public static native Map getImageInfo(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public static native int getLastFrameAvgGray();

    public static native float getMaProportion();

    public static native int getMaProportionSource();

    public static native int getQrSizeAndCenter(float[] fArr);

    public static native String getReaderParams();

    public static native String needA();

    public static native void needDownGradeSdkMemoryAllocate();

    public static native int setBinarizerOrder(int[] iArr);

    public static native int setReaderParams(String str, String str2);

    private static native DecodeResult[] yuvcodeDecode(byte[] bArr, int i, int i2, int i3, Rect rect, int i4, String str, String[] strArr, float f);

    static {
        init();
        isInDecoding = false;
    }

    public static void init() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MaLogger.m2324d(TAG, "start LibraryLoadUtils:loadLibrary, decode1001654931d0");
        try {
            Class.forName("com.alipay.mobile.common.utils.load.LibraryLoadUtils").getDeclaredMethod("loadLibrary", String.class, Boolean.TYPE).invoke(null, SO_NAME, Boolean.FALSE);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            sEngineSoLoadedTimestamp = jCurrentTimeMillis2;
            MaBuryRecord.reportSoLoadResult(0, jCurrentTimeMillis2 - jCurrentTimeMillis);
            MaEngineAPI.sEngineSoLoaded = true;
        } catch (Throwable unused) {
            MaLogger.m2330w(TAG, "so load with frame work failed, fall back to simple loader decode1001654931d0");
            try {
                System.loadLibrary(SO_NAME);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                sEngineSoLoadedTimestamp = jCurrentTimeMillis3;
                MaBuryRecord.reportSoLoadResult(1, jCurrentTimeMillis3 - jCurrentTimeMillis);
                MaEngineAPI.sEngineSoLoaded = true;
            } catch (UnsatisfiedLinkError e) {
                MaLogger.m2325e(TAG, "Failed to load decode1001654931d0, " + e.getMessage());
                MaBuryRecord.reportSoLoadResult(-1, -1L);
            }
        }
        MaLogger.m2324d(TAG, "end LibraryLoadUtils:loadLibrary, decode1001654931d0");
    }

    public static void recordScanDecodeTrack(String str, String str2, HashMap map) {
        MaBuryRecord.recordScanDecodeTrack(str, str2, map);
    }

    public static void recordScanDecodeLog(String str, String str2) {
        MaLogger.m2324d(str, str2);
    }

    public static DecodeResult[] yuvcodeDecode(YuvImage yuvImage, Rect rect, int i, String str, String[] strArr) {
        return codeDecode(yuvImage.getYuvData(), yuvImage.getWidth(), yuvImage.getHeight(), yuvImage.getStrides()[0], rect, i, str, strArr, 1.0f);
    }

    public static synchronized DecodeResult[] codeDecode(byte[] bArr, int i, int i2, int i3, Rect rect, int i4, String str, String[] strArr, float f) {
        DecodeResult[] decodeResultArrYuvcodeDecode;
        if (isInDecoding) {
            return null;
        }
        isInDecoding = true;
        if (bArr == null) {
            MaLogger.m2330w(TAG, "codeDecode data is null");
            return null;
        }
        try {
            decodeResultArrYuvcodeDecode = yuvcodeDecode(bArr, i, i2, i3, rect, i4, str, strArr, f);
        } catch (Exception e) {
            MaLogger.m2325e(TAG, e.getMessage());
            decodeResultArrYuvcodeDecode = null;
        } catch (UnsatisfiedLinkError e2) {
            MaLogger.m2325e(TAG, "Failed to load decode1001654931d0, " + e2.getMessage());
            init();
            decodeResultArrYuvcodeDecode = null;
        }
        isInDecoding = false;
        if (decodeResultArrYuvcodeDecode != null && decodeResultArrYuvcodeDecode.length != 0) {
            for (int i5 = 0; i5 < decodeResultArrYuvcodeDecode.length; i5++) {
                decodeResultArrYuvcodeDecode[i5] = handleDecodeResult(decodeResultArrYuvcodeDecode[i5]);
            }
            return decodeResultArrYuvcodeDecode;
        }
        return null;
    }

    private static DecodeResult handleDecodeResult(DecodeResult decodeResult) {
        byte[] bArr;
        if (decodeResult == null || (bArr = decodeResult.bytes) == null || bArr.length <= 0) {
            return null;
        }
        try {
            String stringEncode = StringEncodeUtils.getStringEncode(bArr, useOldEncodeGuess);
            if (TextUtils.isEmpty(stringEncode)) {
                decodeResult.strCode = new String(decodeResult.bytes, SymbolExpUtil.CHARSET_UTF8);
                decodeResult.encodeCharset = SymbolExpUtil.CHARSET_UTF8;
            } else {
                decodeResult.strCode = new String(decodeResult.bytes, stringEncode);
                decodeResult.encodeCharset = stringEncode;
                if (TextUtils.equals(stringEncode, "UTF8") && decodeResult.strCode.charAt(0) == 65279) {
                    decodeResult.strCode = decodeResult.strCode.substring(1);
                }
            }
            if (TextUtils.isEmpty(decodeResult.strCode)) {
                decodeResult = null;
            }
            return decodeResult;
        } catch (UnsupportedEncodingException | Exception unused) {
            return null;
        }
    }

    public static synchronized DecodeResult codeDecodePictureWithQr(String str, int i) {
        try {
            if (TextUtils.isEmpty(str)) {
                uploadImageRecognizeDecodeInfo(-1, str, i, 0, 0);
                return null;
            }
            File file = new File(str);
            if (!file.exists()) {
                uploadImageRecognizeDecodeInfo(-2, str, i, 0, 0);
                return null;
            }
            return codeDecodePictureWithQr(ImageTool.createThumbnail(file, 1024, 1024), i, str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void uploadImageRecognizeDecodeInfo(int i, String str, int i2, int i3, int i4) {
        Map map;
        if (i == -1 || i == -2 || i == -3) {
            map = new HashMap();
        } else {
            map = getDecodeInfoJ();
        }
        if (map == null) {
            return;
        }
        map.put("scanMode", Integer.valueOf(i2));
        map.put(Constant.KEY_RESULT_CODE, Integer.valueOf(i));
        if (str != null) {
            map.put(FileProvider.ATTR_PATH, str);
        }
        if (i3 > 0 && i4 > 0) {
            map.put("originWidth", Integer.valueOf(i3));
            map.put("originHeight", Integer.valueOf(i4));
        }
        if (i == 0) {
            MaBuryRecord.recordScanDecodeTrack("SCAN_IMAGE_CODE", "SCAN_IMAGE_SUCCEED", map);
        } else {
            MaBuryRecord.recordScanDecodeTrack("SCAN_IMAGE_CODE", "SCAN_IMAGE_FAILED", map);
        }
    }

    public static synchronized DecodeResult codeDecodePictureWithQr(Bitmap bitmap, int i) {
        return codeDecodePictureWithQr(bitmap, i, null);
    }

    public static synchronized DecodeResult codeDecodePictureWithQr(Bitmap bitmap, int i, String str) {
        Bitmap bitmapCopy;
        DecodeResult decodeResultHandleDecodeResult = null;
        if (bitmap == null) {
            uploadImageRecognizeDecodeInfo(-3, str, i, 0, 0);
            return null;
        }
        try {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            if (config != config2) {
                bitmapCopy = bitmap.copy(config2, true);
                bitmap.recycle();
            } else {
                bitmapCopy = bitmap;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCopy.getHeight() * bitmapCopy.getRowBytes());
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            bitmapCopy.copyPixelsToBuffer(byteBufferAllocate);
            try {
                decodeResultHandleDecodeResult = codeDecodeWithQr(byteBufferAllocate.array(), bitmapCopy.getWidth(), bitmapCopy.getHeight(), bitmapCopy.getRowBytes(), i);
            } catch (Exception e) {
                MaLogger.m2325e(TAG, e.getMessage());
            } catch (UnsatisfiedLinkError e2) {
                MaLogger.m2325e(TAG, "Failed to load decode1001654931d0," + e2.getMessage());
                init();
            }
            if (decodeResultHandleDecodeResult == null) {
                uploadImageRecognizeDecodeInfo(-5, str, i, bitmap.getWidth(), bitmap.getHeight());
            }
            decodeResultHandleDecodeResult = handleDecodeResult(decodeResultHandleDecodeResult);
            if (decodeResultHandleDecodeResult == null) {
                uploadImageRecognizeDecodeInfo(-6, str, i, bitmap.getWidth(), bitmap.getHeight());
            } else {
                uploadImageRecognizeDecodeInfo(0, str, i, bitmap.getWidth(), bitmap.getHeight());
            }
        } catch (OutOfMemoryError e3) {
            MaLogger.m2325e(TAG, "codeDecodePictureWithQr error : " + e3.getMessage());
            uploadImageRecognizeDecodeInfo(-4, str, i, bitmap.getWidth(), bitmap.getHeight());
        }
        return decodeResultHandleDecodeResult;
    }

    public static synchronized DecodeResult[] codeDecodeBinarizedData(byte[] bArr, int i, int i2, int i3, Rect rect, int i4, int i5, String str, String[] strArr) {
        DecodeResult[] decodeResultArrCodeDecodeWithBinary;
        if (isInDecoding) {
            return null;
        }
        boolean z = true;
        isInDecoding = true;
        if (bArr == null) {
            MaLogger.m2330w(TAG, "codeDecode data is null");
            return null;
        }
        try {
            decodeResultArrCodeDecodeWithBinary = codeDecodeWithBinary(bArr, i, i2, i3, rect, i4, i5, str, strArr);
        } catch (Exception e) {
            MaLogger.m2325e(TAG, e.getMessage());
            decodeResultArrCodeDecodeWithBinary = null;
        } catch (UnsatisfiedLinkError e2) {
            MaLogger.m2325e(TAG, "Failed to load decode1001654931d0, " + e2.getMessage());
            init();
            decodeResultArrCodeDecodeWithBinary = null;
        }
        isInDecoding = false;
        StringBuilder sb = new StringBuilder();
        sb.append("result is null:");
        if (decodeResultArrCodeDecodeWithBinary != null) {
            z = false;
        }
        sb.append(z);
        MaLogger.m2324d(TAG, sb.toString());
        if (decodeResultArrCodeDecodeWithBinary != null && decodeResultArrCodeDecodeWithBinary.length != 0) {
            for (int i6 = 0; i6 < decodeResultArrCodeDecodeWithBinary.length; i6++) {
                decodeResultArrCodeDecodeWithBinary[i6] = handleDecodeResult(decodeResultArrCodeDecodeWithBinary[i6]);
            }
            return decodeResultArrCodeDecodeWithBinary;
        }
        return null;
    }

    public static int getLastFrameAverageGray() {
        try {
            return getLastFrameAvgGray();
        } catch (Exception e) {
            MaLogger.m2325e(TAG, e.getMessage());
            return 0;
        } catch (UnsatisfiedLinkError e2) {
            MaLogger.m2325e(TAG, "Failed to load decode1001654931d0, " + e2.getMessage());
            init();
            return 0;
        }
    }

    public static void markFirstFrameIn(long j) {
        firstFrameIn = j;
    }

    public static void markEngineFrameIn(long j) {
        frameEngineIn = j;
    }

    public static void decodeInit() {
        MaLogger.m2324d(TAG, "decodeInit()");
        firstFrameIn = -1L;
        frameEngineIn = -1L;
        cameraDecodeInitJ();
    }

    public static void decodeUnInit() {
        MaLogger.m2324d(TAG, "decodeUnInit()");
        firstFrameIn = -1L;
        frameEngineIn = -1L;
        cameraDecodeUnInitJ();
    }

    public static void refreshInitedReaderParams() {
        sInitedReaderParams = getReaderParamsJ();
    }

    public static Object enableFastBitmapDecodeJ() {
        MaLogger.m2324d(TAG, "enableFastBitmapDecodeJ()");
        try {
            enableFastBitmapDecode();
            return null;
        } catch (Throwable th) {
            MaLogger.m2326e(TAG, "enableFastBitmapDecodeJ call native exception", th);
            return null;
        }
    }

    public static void needDownGradeSdkMemoryAllocateJ() {
        MaLogger.m2324d(TAG, "needDownGradeSdkMemoryAllocate()");
        try {
            needDownGradeSdkMemoryAllocate();
        } catch (Throwable th) {
            MaLogger.m2326e(TAG, "needDownGradeSdkMemoryAllocate call native exception", th);
        }
    }

    public static int setReaderParamsJ(String str, String str2) {
        try {
            return setReaderParams(str, str2);
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "setReaderParams: " + e.getMessage());
            return 0;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "setReaderParams: " + e2.getMessage());
            return 0;
        }
    }

    public static String getReaderParamsJ() {
        try {
            return getReaderParams();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "getReaderParmasJ: " + e.getMessage());
            return null;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "getReaderParmasJ: " + e2.getMessage());
            return null;
        }
    }

    public static int cameraDecodeInitJ() {
        try {
            return cameraDecodeInit();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "cameraDecodeInitJ: " + e.getMessage());
            return 0;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "cameraDecodeInitJ: " + e2.getMessage());
            return 0;
        }
    }

    public static int cameraDecodeUnInitJ() {
        try {
            return cameraDecodeUnInit();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "cameraDecodeUnInitJ: " + e);
            return 0;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "cameraDecodeUnInitJ: " + e2);
            return 0;
        }
    }

    public static String needAJ() {
        try {
            return needA();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "needAJ: " + e.getMessage());
            return null;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "needAJ: " + e2.getMessage());
            return null;
        }
    }

    public static Map getDecodeInfoJ() {
        try {
            return getDecodeInfo();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "getDecodeInfoJ: " + e.getMessage());
            return null;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "getDecodeInfoJ: " + e2.getMessage());
            return null;
        }
    }

    public static int getQrSizeAndCenterJ(float[] fArr) {
        try {
            return getQrSizeAndCenter(fArr);
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "getQrSizeAndCenterJ: " + e.getMessage());
            return 0;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "getQrSizeAndCenterJ: " + e2.getMessage());
            return 0;
        }
    }

    public static Map getFrameReadInfoJ() {
        try {
            return getFrameReadInfo();
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "getFrameReadInfoJ: " + e);
            return null;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "getFrameReadInfoJ: " + e2);
            return null;
        }
    }

    public static Map getImageInfoJ(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        try {
            return getImageInfo(bArr, i, i2, i3, i4, i5, i6, i7);
        } catch (UnsatisfiedLinkError e) {
            MaLogger.m2325e(TAG, "getImageInfoJ: " + e.getMessage());
            return null;
        } catch (Error e2) {
            MaLogger.m2325e(TAG, "getImageInfoJ: " + e2.getMessage());
            return null;
        }
    }

    public static int AISetupJ(String str, String str2, String str3, String str4) {
        try {
            return AISetup(str, str2, str3, str4);
        } catch (Throwable th) {
            MaLogger.m2326e(TAG, "AISetupJ: ", th);
            return 0;
        }
    }

    public static int AIUninstallJ() {
        try {
            return AIUninstall();
        } catch (Throwable th) {
            MaLogger.m2326e(TAG, "AIUninstallJ: ", th);
            return 0;
        }
    }
}
