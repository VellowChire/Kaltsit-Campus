package com.alibaba.fastjson2.internal.trove.map.hash;

import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.amap.api.services.core.AMapException;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class TLongIntHashMap {
    public static final int largestPrime;
    public static final int[] primeCapacities;
    public boolean consumeFreeSlot;
    public int free;
    public int maxSize;
    public long[] set;
    public int size;
    public int[] values;

    static {
        int[] iArr = {5, 11, 23, 47, 97, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, 797, 1597, 3203, 6421, 12853, 25717, 51437, 102877, 205759, 411527, 823117, 1646237, 3292489, 6584983, 13169977, 26339969, 52679969, 105359939, 210719881, 421439783, 842879579, 1685759167, 433, 877, 1759, 3527, 7057, 14143, 28289, 56591, 113189, 226379, 452759, 905551, 1811107, 3622219, 7244441, 14488931, 28977863, 57955739, 115911563, 231823147, 463646329, 927292699, 1854585413, 953, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_AVMPINIT_FAILED, 3821, 7643, 15287, 30577, 61169, 122347, 244703, 489407, 978821, 1957651, 3915341, 7830701, 15661423, 31322867, 62645741, 125291483, 250582987, 501165979, 1002331963, 2004663929, 1039, 2081, 4177, 8363, 16729, 33461, 66923, 133853, 267713, 535481, 1070981, 2141977, 4283963, 8567929, 17135863, 34271747, 68543509, 137087021, 274174111, 548348231, 1096696463, 31, 67, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 1117, 2237, 4481, 8963, 17929, 35863, 71741, 143483, 286973, 573953, 1147921, 2295859, 4591721, 9183457, 18366923, 36733847, 73467739, 146935499, 293871013, 587742049, 1175484103, SecExceptionCode.SEC_ERROR_DYN_STORE_UNKNOWN_ERROR, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 2411, 4831, 9677, 19373, 38747, 77509, 155027, 310081, 620171, 1240361, 2480729, 4961459, 9922933, 19845871, 39691759, 79383533, 158767069, 317534141, 635068283, 1270136683, 311, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, 1277, 2557, 5119, 10243, 20507, 41017, 82037, 164089, 328213, 656429, 1312867, 2625761, 5251529, 10503061, 21006137, 42012281, 84024581, 168049163, 336098327, 672196673, 1344393353, 3, 7, 17, 37, 79, 163, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF, 673, 1361, 2729, 5471, 10949, 21911, 43853, 87719, 175447, 350899, 701819, 1403641, 2807303, 5614657, 11229331, 22458671, 44917381, 89834777, 179669557, 359339171, 718678369, 1437356741, 43, 89, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP_FPS_LIMIT, 719, 1439, 2879, 5779, 11579, 23159, 46327, 92657, 185323, 370661, 741337, 1482707, 2965421, 5930887, 11861791, 23723597, 47447201, 94894427, 189788857, 379577741, 759155483, 1518310967, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, 761, 1523, 3049, 6101, 12203, 24407, 48817, 97649, 195311, 390647, 781301, 1562611, 3125257, 6250537, 12501169, 25002389, 50004791, 100009607, 200019221, 400038451, 800076929, 1600153859};
        primeCapacities = iArr;
        Arrays.sort(iArr);
        largestPrime = iArr[iArr.length - 1];
    }

    public static int nextPrime(int i) {
        int i2 = largestPrime;
        if (i >= i2) {
            return i2;
        }
        int[] iArr = primeCapacities;
        int iBinarySearch = Arrays.binarySearch(iArr, i);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        return iArr[iBinarySearch];
    }

    public TLongIntHashMap() {
        this.maxSize = 18;
        this.free = 37;
        this.set = new long[37];
        this.values = new int[37];
    }

    public TLongIntHashMap(long j, int i) {
        this.maxSize = 18;
        long[] jArr = new long[37];
        this.set = jArr;
        int[] iArr = new int[37];
        this.values = iArr;
        this.consumeFreeSlot = true;
        int length = (((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE) % jArr.length;
        jArr[length] = j;
        iArr[length] = i;
        this.free = 36;
        this.size = 1;
    }

    public void put(long j, int i) {
        int i2;
        int i3 = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr = this.set;
        int length = i3 % jArr.length;
        long j2 = jArr[length];
        boolean z = false;
        this.consumeFreeSlot = false;
        if (j2 == 0) {
            this.consumeFreeSlot = true;
            jArr[length] = j;
        } else {
            if (j2 == j) {
                i2 = -length;
            } else {
                int length2 = jArr.length;
                int i4 = (i3 % (length2 - 2)) + 1;
                int i5 = length;
                while (true) {
                    i5 -= i4;
                    if (i5 < 0) {
                        i5 += length2;
                    }
                    long[] jArr2 = this.set;
                    long j3 = jArr2[i5];
                    if (j3 == 0) {
                        this.consumeFreeSlot = true;
                        jArr2[i5] = j;
                        break;
                    } else if (j3 == j) {
                        i2 = -i5;
                        break;
                    } else if (i5 == length) {
                        break;
                    }
                }
                length = i5;
            }
            length = i2 - 1;
        }
        if (length < 0) {
            length = (-length) - 1;
        } else {
            z = true;
        }
        this.values[length] = i;
        if (!z) {
            return;
        }
        if (this.consumeFreeSlot) {
            this.free--;
        }
        int i6 = this.size + 1;
        this.size = i6;
        int i7 = this.maxSize;
        if (i6 <= i7 && this.free != 0) {
            return;
        }
        int length3 = this.set.length;
        if (i6 > i7) {
            length3 = nextPrime(length3 << 1);
        }
        long[] jArr3 = this.set;
        int length4 = jArr3.length;
        int[] iArr = this.values;
        this.set = new long[length3];
        this.values = new int[length3];
        while (true) {
            int i8 = length4 - 1;
            if (length4 > 0) {
                long j4 = jArr3[i8];
                if (j4 != 0) {
                    this.values[insertKey(j4)] = iArr[i8];
                }
                length4 = i8;
            } else {
                int length5 = this.set.length;
                this.maxSize = Math.min(length5 - 1, (int) (length5 * 0.5f));
                this.free = length5 - this.size;
                return;
            }
        }
    }

    public int putIfAbsent(long j, int i) {
        int i2;
        int i3 = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr = this.set;
        int length = i3 % jArr.length;
        long j2 = jArr[length];
        this.consumeFreeSlot = false;
        if (j2 == 0) {
            this.consumeFreeSlot = true;
            jArr[length] = j;
        } else {
            if (j2 == j) {
                i2 = -length;
            } else {
                int length2 = length;
                while (true) {
                    long[] jArr2 = this.set;
                    length2 -= (i3 % (jArr2.length - 2)) + 1;
                    if (length2 < 0) {
                        length2 += jArr2.length;
                    }
                    long j3 = jArr2[length2];
                    if (j3 == 0) {
                        this.consumeFreeSlot = true;
                        jArr2[length2] = j;
                        break;
                    }
                    if (j3 == j) {
                        i2 = -length2;
                        break;
                    }
                    if (length2 == length) {
                        break;
                    }
                }
                length = length2;
            }
            length = i2 - 1;
        }
        if (length < 0) {
            return this.values[(-length) - 1];
        }
        this.values[length] = i;
        if (this.consumeFreeSlot) {
            this.free--;
        }
        int i4 = this.size + 1;
        this.size = i4;
        if (i4 > this.maxSize || this.free == 0) {
            rehash(this.set.length);
            int length3 = this.set.length;
            this.maxSize = Math.min(length3 - 1, (int) (length3 * 0.5f));
            this.free = length3 - this.size;
        }
        return i;
    }

    public final void rehash(int i) {
        if (this.size > this.maxSize) {
            i = nextPrime(i << 1);
        }
        long[] jArr = this.set;
        int length = jArr.length;
        int[] iArr = this.values;
        this.set = new long[i];
        this.values = new int[i];
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return;
            }
            long j = jArr[i2];
            if (j != 0) {
                this.values[insertKey(j)] = iArr[i2];
            }
            length = i2;
        }
    }

    public int get(long j) {
        long[] jArr = this.set;
        int i = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        int length = i % jArr.length;
        long j2 = jArr[length];
        if (j2 == 0) {
            return -1;
        }
        if (j2 == j) {
            return this.values[length];
        }
        int length2 = jArr.length;
        int i2 = (i % (length2 - 2)) + 1;
        int i3 = length;
        do {
            i3 -= i2;
            if (i3 < 0) {
                i3 += length2;
            }
            long j3 = this.set[i3];
            if (j3 == 0) {
                return -1;
            }
            if (j == j3) {
                return this.values[i3];
            }
        } while (i3 != length);
        return -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.set;
        int[] iArr = this.values;
        int length = jArr.length;
        boolean z = true;
        while (true) {
            int i = length - 1;
            if (length > 0) {
                long j = jArr[i];
                if (j != 0) {
                    int i2 = iArr[i];
                    if (z) {
                        z = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(j);
                    sb.append(C3734a.f5362h);
                    sb.append(i2);
                }
                length = i;
            } else {
                sb.append(DinamicTokenizer.TokenRBR);
                return sb.toString();
            }
        }
    }

    public int insertKey(long j) {
        int i;
        int i2 = ((int) ((j >>> 32) ^ j)) & Integer.MAX_VALUE;
        long[] jArr = this.set;
        int length = i2 % jArr.length;
        long j2 = jArr[length];
        boolean z = j2 != 0;
        this.consumeFreeSlot = false;
        if (!z) {
            this.consumeFreeSlot = true;
            jArr[length] = j;
            return length;
        }
        if (j2 != j) {
            int length2 = jArr.length;
            int i3 = (i2 % (length2 - 2)) + 1;
            int i4 = length;
            do {
                i4 -= i3;
                if (i4 < 0) {
                    i4 += length2;
                }
                long[] jArr2 = this.set;
                long j3 = jArr2[i4];
                if (j3 == 0) {
                    this.consumeFreeSlot = true;
                    jArr2[i4] = j;
                    return i4;
                }
                if (j3 == j) {
                    i = -i4;
                }
            } while (i4 != length);
            throw new IllegalStateException("No free or removed slots available. Key set full?!!");
        }
        i = -length;
        return i - 1;
    }
}
