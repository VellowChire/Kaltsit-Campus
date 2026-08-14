package com.nlf.calendar;

import androidx.core.view.PointerIconCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.amap.api.services.core.AMapException;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.nlf.calendar.util.ShouXingUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LunarYear {
    public final int ganIndex;
    public final int year;
    public final int zhiIndex;
    public static final String[] YUAN = {"下", "上", "中"};
    public static final String[] YUN = {"七", "八", "九", "一", "二", "三", "四", "五", "六"};
    public static final int[] LEAP_11 = {75, 94, 170, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME, 322, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, 469, MediaPlayer.MEDIA_PLAYER_OPTION_CHANNELS, 583, 610, 678, 735, 754, 773, 849, 887, 936, 1050, 1069, TTAdConstant.VALUE_CLICK_AREA_SAAS_NORMAL, 1145, 1164, 1183, 1259, 1278, 1308, 1373, 1403, 1441, 1460, SecExceptionCode.SEC_ERROR_SECURITYBODY_UNSUPPORTED, 1555, 1593, SecExceptionCode.SEC_ERROR_SAFETOKEN_CALL_VM_FAILED, 1631, 1642, 2033, 2128, 2147, 2242, 2614, 2728, 2910, 3062, 3244, 3339, 3616, 3711, 3730, 3825, 4007, 4159, 4197, 4322, 4341, 4379, 4417, 4531, 4599, 4694, 4713, 4789, 4808, 4971, 5085, 5104, 5161, 5180, 5199, 5294, 5305, 5476, 5677, 5696, 5772, 5791, 5848, 5886, 6049, 6068, 6144, 6163, 6258, 6402, 6440, 6497, 6516, 6630, 6641, 6660, 6679, 6736, 6774, 6850, 6869, 6899, 6918, 6994, 7013, 7032, 7051, 7070, 7089, 7108, 7127, 7146, AVMDLDataLoader.KeyIsEnableFileCacheV2, 7271, 7290, 7309, 7366, 7385, 7404, 7442, 7461, 7480, 7491, 7499, 7594, 7624, 7643, 7662, 7681, 7719, 7738, 7814, 7863, 7882, 7901, 7939, 7958, 7977, 7996, 8034, 8053, 8072, 8091, 8121, 8159, 8186, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 8235, 8254, 8273, 8311, 8330, 8341, 8349, 8368, 8444, 8463, 8474, 8493, 8531, 8569, 8588, 8626, 8664, 8683, 8694, 8702, 8713, 8721, 8751, 8789, 8808, 8816, 8827, 8846, 8884, 8903, 8922, 8941, 8971, 9036, 9066, 9085, 9104, 9123, 9142, 9161, 9180, 9199, 9218, 9256, 9294, 9313, 9324, 9343, 9362, 9381, 9419, 9438, 9476, 9514, 9533, 9544, 9552, 9563, 9571, 9582, 9601, 9639, 9658, 9666, 9677, 9696, 9734, 9753, 9772, 9791, 9802, 9821, 9886, 9897, 9916, 9935, 9954, 9973, 9992};
    public static final int[] LEAP_12 = {37, 56, 113, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, 151, 189, 208, 227, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER, 303, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, 360, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, 417, 436, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME, 477, 496, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_INTERVAL, 572, 591, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 667, 697, 716, 792, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID, AVMDLDataLoader.KeyIsGetVersionInfo, 868, 906, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 944, 963, 982, 1001, PointerIconCompat.TYPE_GRAB, 1039, 1058, 1088, 1153, AMapException.CODE_AMAP_SERVICE_ILLEGAL_REQUEST, 1221, 1240, 1297, 1335, 1392, SecExceptionCode.SEC_ERROR_SECURITYBODY_DATA_FILE_MISMATCH, 1422, 1430, 1517, 1525, 1536, 1574, 3358, 3472, 3806, 3988, 4751, 4941, 5066, 5123, 5275, 5343, 5438, 5457, 5495, 5533, 5552, 5715, 5810, 5829, 5905, 5924, 6421, 6535, 6793, 6812, 6888, 6907, 7002, 7184, 7260, 7279, 7374, 7556, 7746, 7757, 7776, 7833, 7852, 7871, 7966, 8015, 8110, 8129, 8148, 8224, 8243, 8338, 8406, 8425, 8482, 8501, 8520, 8558, 8596, 8607, 8615, 8645, 8740, 8778, 8835, 8865, 8930, 8960, 8979, 8998, 9017, 9055, 9074, 9093, 9112, 9150, 9188, 9237, 9275, 9332, 9351, 9370, 9408, 9427, 9446, 9457, 9465, 9495, 9560, 9590, 9628, 9647, 9685, 9715, 9742, 9780, 9810, 9818, 9829, 9848, 9867, 9905, 9924, 9943, 9962, 10000};
    public static final int[] YMC = {11, 12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    public static LunarYear CACHE_YEAR = null;
    public final List<LunarMonth> months = new ArrayList();
    public final List<Double> jieQiJulianDays = new ArrayList();

    public LunarYear(int i) {
        this.year = i;
        int i2 = i - 4;
        int i3 = i2 % 10;
        int i4 = i2 % 12;
        i3 = i3 < 0 ? i3 + 10 : i3;
        i4 = i4 < 0 ? i4 + 12 : i4;
        this.ganIndex = i3;
        this.zhiIndex = i4;
        compute();
    }

    public static boolean contains(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static synchronized LunarYear fromYear(int i) {
        LunarYear lunarYear;
        try {
            LunarYear lunarYear2 = CACHE_YEAR;
            if (lunarYear2 == null || lunarYear2.getYear() != i) {
                LunarYear lunarYear3 = new LunarYear(i);
                CACHE_YEAR = lunarYear3;
                lunarYear = lunarYear3;
            } else {
                lunarYear = CACHE_YEAR;
            }
        } catch (Throwable th) {
            throw th;
        }
        return lunarYear;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void compute() {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        double dQiAccurate2;
        double[] dArr = new double[27];
        int i5 = 16;
        double[] dArr2 = new double[16];
        int[] iArr2 = new int[15];
        int[] iArr3 = new int[15];
        int i6 = this.year;
        double dFloor = Math.floor((((double) (i6 + AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth)) * 365.2422d) + 180.0d);
        double dFloor2 = (Math.floor(((dFloor - 355.0d) + 183.0d) / 365.2422d) * 365.2422d) + 355.0d;
        if (ShouXingUtil.calcQi(dFloor2) > dFloor) {
            dFloor2 -= 365.2422d;
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i = 26;
            if (i8 >= 26) {
                break;
            }
            dArr[i8] = ShouXingUtil.calcQi((((double) i8) * 15.2184d) + dFloor2);
            i8++;
        }
        int length = Lunar.JIE_QI_IN_USE.length;
        int i9 = 0;
        while (i9 < length) {
            if (i9 == 0) {
                dQiAccurate2 = ShouXingUtil.qiAccurate2(dArr[0] - 15.2184d);
            } else if (i9 <= i) {
                dQiAccurate2 = ShouXingUtil.qiAccurate2(dArr[i9 - 1]);
            } else {
                iArr = iArr2;
                dQiAccurate2 = ShouXingUtil.qiAccurate2(dArr[25] + (((double) (i9 - 26)) * 15.2184d));
                this.jieQiJulianDays.add(Double.valueOf(dQiAccurate2 + 2451545.0d));
                i9++;
                iArr2 = iArr;
                i = 26;
            }
            iArr = iArr2;
            this.jieQiJulianDays.add(Double.valueOf(dQiAccurate2 + 2451545.0d));
            i9++;
            iArr2 = iArr;
            i = 26;
        }
        int[] iArr4 = iArr2;
        double dCalcShuo = ShouXingUtil.calcShuo(dArr[0]);
        if (dCalcShuo > dArr[0]) {
            dCalcShuo -= 29.53d;
        }
        for (int i10 = 0; i10 < 16; i10++) {
            dArr2[i10] = ShouXingUtil.calcShuo((((double) i10) * 29.5306d) + dCalcShuo);
        }
        int i11 = 0;
        while (i11 < 15) {
            int i12 = i11 + 1;
            iArr4[i11] = (int) (dArr2[i12] - dArr2[i11]);
            iArr3[i11] = i11;
            i11 = i12;
        }
        int i13 = i6 - 1;
        if (contains(LEAP_11, i6)) {
            i5 = 13;
        } else if (contains(LEAP_12, i6)) {
            i5 = 14;
        } else if (dArr2[13] <= dArr[24]) {
            i5 = 1;
            while (true) {
                int i14 = i5 + 1;
                if (dArr2[i14] <= dArr[i5 * 2] || i5 >= 13) {
                    break;
                } else {
                    i5 = i14;
                }
            }
        }
        for (int i15 = i5; i15 < 15; i15++) {
            iArr3[i15] = iArr3[i15] - 1;
        }
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 15; i7 < i18; i18 = 15) {
            double d = dArr2[i7];
            double d2 = d + 2451545.0d;
            int i19 = iArr3[i7];
            int[] iArr5 = YMC;
            int i20 = iArr5[i19 % 12];
            if (1724360.0d <= d2 && d2 < 1729794.0d) {
                i20 = iArr5[(i19 + 1) % 12];
            } else if (1807724.0d <= d2 && d2 < 1808699.0d) {
                i20 = iArr5[(i19 + 1) % 12];
            } else {
                if (d2 == 1729794.0d || d2 == 1808699.0d) {
                    i2 = 12;
                }
                if (i16 == -1) {
                    i16 = i2;
                    i17 = i16;
                }
                if (i2 < i16) {
                    i13++;
                    i17 = 1;
                }
                if (i7 != i5) {
                    i3 = -i2;
                } else if (d2 == 1729794.0d || d2 == 1808699.0d) {
                    i3 = -11;
                } else {
                    i4 = i2;
                    this.months.add(new LunarMonth(i13, i4, iArr4[i7], d + 2451545.0d, i17));
                    i17++;
                    i7++;
                    i16 = i2;
                }
                i4 = i3;
                this.months.add(new LunarMonth(i13, i4, iArr4[i7], d + 2451545.0d, i17));
                i17++;
                i7++;
                i16 = i2;
            }
            i2 = i20;
            if (i16 == -1) {
            }
            if (i2 < i16) {
            }
            if (i7 != i5) {
            }
            i4 = i3;
            this.months.add(new LunarMonth(i13, i4, iArr4[i7], d + 2451545.0d, i17));
            i17++;
            i7++;
            i16 = i2;
        }
    }

    public int getYear() {
        return this.year;
    }

    public List<LunarMonth> getMonths() {
        return this.months;
    }

    public List<Double> getJieQiJulianDays() {
        return this.jieQiJulianDays;
    }

    public String toString() {
        return this.year + "";
    }
}
