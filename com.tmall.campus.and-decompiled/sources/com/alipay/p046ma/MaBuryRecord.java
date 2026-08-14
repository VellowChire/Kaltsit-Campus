package com.alipay.p046ma;

import android.os.AsyncTask;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MaBuryRecord {
    private static final String TAG = "MaBuryRecord";
    protected static volatile EngineBuryRecord sEngineBuryRecord;

    public interface EngineBuryRecord {
        void recordLazyRecorgnized(boolean z, String str);

        void recordRecognizedPerformance(Object obj);

        void recordRsBinarizeException(String str);

        void recordRsExceptionLimitation();

        void recordScanDecodeTrack(String str, String str2, Map map);

        void recordScanSuccess(Object obj);

        void recordTwoCodeHasBlackList(String str);

        void reportEightSecondsNotRecognize(long j, String str);

        void reportSoLoadResult(int i, long j);

        void reportUnusualScanCase(int i, String str);
    }

    public static void registerEngineBuryRecord(EngineBuryRecord engineBuryRecord) {
        sEngineBuryRecord = engineBuryRecord;
    }

    public static void unRegisterEngineBuryRecord() {
        sEngineBuryRecord = null;
    }

    public static void recordScanDecodeTrack(String str, String str2, Map map) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordScanDecodeTrack(str, str2, map);
        } else {
            asyncRecordImageDecodeTrack(str, str2, map);
        }
    }

    private static void asyncRecordImageDecodeTrack(final String str, final String str2, final Map map) {
        new AsyncTask<Object, Object, Object>() { // from class: com.alipay.ma.MaBuryRecord.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object... objArr) {
                try {
                    Class<?> cls = Class.forName("com.alipay.mobile.mascanengine.BuryRecord");
                    cls.getDeclaredMethod("recordScanDecodeTrack", String.class, String.class, Map.class).invoke(cls.newInstance(), str, str2, map);
                    return null;
                } catch (ClassNotFoundException e) {
                    Log.e(MaBuryRecord.TAG, "asyncRecordImageDecodeTrack()", e);
                    return null;
                } catch (IllegalAccessException e2) {
                    Log.e(MaBuryRecord.TAG, "asyncRecordImageDecodeTrack()", e2);
                    return null;
                } catch (InstantiationException e3) {
                    Log.e(MaBuryRecord.TAG, "asyncRecordImageDecodeTrack()", e3);
                    return null;
                } catch (NoSuchMethodException e4) {
                    Log.e(MaBuryRecord.TAG, "asyncRecordImageDecodeTrack()", e4);
                    return null;
                } catch (InvocationTargetException e5) {
                    Log.e(MaBuryRecord.TAG, "asyncRecordImageDecodeTrack()", e5);
                    return null;
                }
            }
        }.execute(new Object[0]);
    }

    public static void recordRsBinarizeException(String str) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordRsBinarizeException(str);
        }
    }

    public static void recordRsExceptionLimitation() {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordRsExceptionLimitation();
        }
    }

    public static void recordScanSuccess(Object obj) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordScanSuccess(obj);
        }
    }

    public static void recordLazyRecorgnized(boolean z, String str) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordLazyRecorgnized(z, str);
        }
    }

    public static void recordTwoCodeHasBlackList(String str) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordTwoCodeHasBlackList(str);
        }
    }

    public static void recordRecognizedPerformance(Object obj) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.recordRecognizedPerformance(obj);
        }
    }

    public static void reportUnusualScanCase(int i, String str) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.reportUnusualScanCase(i, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void reportEightSecondsNotRecognize(Map map) {
        int i;
        String str;
        boolean z;
        if (map == null) {
            MaLogger.m2324d(TAG, "MaScanEngine decodeInfo == null");
            return;
        }
        Object obj = map.get("DecodeStep_find_selectedBestPatterns");
        if (obj == null || !(obj instanceof byte[])) {
            i = -2;
            str = "sdk error";
        } else {
            byte[] bArr = (byte[]) obj;
            if (bArr.length == 0) {
                i = -1;
                str = "selectedPattern is null";
            } else {
                if (bArr.length == 1 && bArr[0] == 48) {
                    str = "no selectedPatterns";
                    i = 0;
                    z = false;
                } else {
                    str = null;
                    i = -3;
                    z = true;
                }
                if (z) {
                    Object obj2 = map.get("DecodeStep_find_DetectorResult");
                    if (obj2 == null || !(obj2 instanceof byte[])) {
                        str = "findDetectorResult error";
                        i = 1;
                    } else {
                        byte[] bArr2 = (byte[]) obj2;
                        if (bArr2.length == 0) {
                            i = 2;
                            str = "findDetectorResult is null";
                        } else if (bArr2.length == 1 && bArr2[0] == 48) {
                            i = 3;
                            str = "not to findDetectorResult";
                        } else {
                            z = true;
                        }
                    }
                    z = false;
                }
                if (z) {
                    Object obj3 = map.get("DecodeStep_decode_solomonReadFailed");
                    if (obj3 == null || !(obj3 instanceof byte[])) {
                        i = 4;
                        str = "solomonRead error";
                    } else {
                        byte[] bArr3 = (byte[]) obj3;
                        if (bArr3.length == 0) {
                            i = 5;
                            str = "solomonRead is null";
                        } else if (bArr3.length == 1 && bArr3[0] == 48) {
                            i = 6;
                            str = "not to solomonRead";
                        }
                    }
                }
                if (sEngineBuryRecord != null && i > -3) {
                    sEngineBuryRecord.reportEightSecondsNotRecognize(i, str);
                }
                MaLogger.m2324d(TAG, "MaScanEngine resultCode: " + i + " resultMsg: " + str);
            }
        }
        z = false;
        if (z) {
        }
        if (z) {
        }
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.reportEightSecondsNotRecognize(i, str);
        }
        MaLogger.m2324d(TAG, "MaScanEngine resultCode: " + i + " resultMsg: " + str);
    }

    public static void reportSoLoadResult(int i, long j) {
        if (sEngineBuryRecord != null) {
            sEngineBuryRecord.reportSoLoadResult(i, j);
        } else {
            asyncBurySoLoad(i, j);
        }
    }

    private static void asyncBurySoLoad(final int i, final long j) {
        new AsyncTask<Object, Object, Object>() { // from class: com.alipay.ma.MaBuryRecord.2
            @Override // android.os.AsyncTask
            public Object doInBackground(Object... objArr) {
                try {
                    Class<?> cls = Class.forName("com.alipay.mobile.mascanengine.BuryRecord");
                    cls.getDeclaredMethod("reportSoLoadResult", Integer.TYPE, Long.TYPE).invoke(cls.newInstance(), Integer.valueOf(i), Long.valueOf(j));
                    return null;
                } catch (ClassNotFoundException e) {
                    Log.e(MaBuryRecord.TAG, "asyncBurySoLoad()", e);
                    return null;
                } catch (IllegalAccessException e2) {
                    Log.e(MaBuryRecord.TAG, "asyncBurySoLoad()", e2);
                    return null;
                } catch (InstantiationException e3) {
                    Log.e(MaBuryRecord.TAG, "asyncBurySoLoad()", e3);
                    return null;
                } catch (NoSuchMethodException e4) {
                    Log.e(MaBuryRecord.TAG, "asyncBurySoLoad()", e4);
                    return null;
                } catch (InvocationTargetException e5) {
                    Log.e(MaBuryRecord.TAG, "asyncBurySoLoad()", e5);
                    return null;
                }
            }
        }.execute(new Object[0]);
    }
}
