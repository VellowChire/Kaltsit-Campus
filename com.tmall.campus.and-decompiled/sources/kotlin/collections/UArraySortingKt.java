package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, m86443d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o", "kotlin-stdlib"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m87967partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM87587getw2LRezQ = UByteArray.m87587getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM87587getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m87587getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m87587getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM87587getw2LRezQ2 = UByteArray.m87587getw2LRezQ(bArr, i);
                UByteArray.m87592setVurrAj0(bArr, i, UByteArray.m87587getw2LRezQ(bArr, i2));
                UByteArray.m87592setVurrAj0(bArr, i2, bM87587getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m87971quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM87967partition4UcCI2c = m87967partition4UcCI2c(bArr, i, i2);
        int i3 = iM87967partition4UcCI2c - 1;
        if (i < i3) {
            m87971quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM87967partition4UcCI2c < i2) {
            m87971quickSort4UcCI2c(bArr, iM87967partition4UcCI2c, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m87968partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM87850getMh2AYeg = UShortArray.m87850getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = sM87850getMh2AYeg & 65535;
                if (Intrinsics.compare(UShortArray.m87850getMh2AYeg(sArr, i) & 65535, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m87850getMh2AYeg(sArr, i2) & 65535, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM87850getMh2AYeg2 = UShortArray.m87850getMh2AYeg(sArr, i);
                UShortArray.m87855set01HTLdE(sArr, i, UShortArray.m87850getMh2AYeg(sArr, i2));
                UShortArray.m87855set01HTLdE(sArr, i2, sM87850getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m87972quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM87968partitionAa5vz7o = m87968partitionAa5vz7o(sArr, i, i2);
        int i3 = iM87968partitionAa5vz7o - 1;
        if (i < i3) {
            m87972quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM87968partitionAa5vz7o < i2) {
            m87972quickSortAa5vz7o(sArr, iM87968partitionAa5vz7o, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m87969partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM87666getpVg5ArA = UIntArray.m87666getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m87666getpVg5ArA(iArr, i), iM87666getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m87666getpVg5ArA(iArr, i2), iM87666getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM87666getpVg5ArA2 = UIntArray.m87666getpVg5ArA(iArr, i);
                UIntArray.m87671setVXSXFK8(iArr, i, UIntArray.m87666getpVg5ArA(iArr, i2));
                UIntArray.m87671setVXSXFK8(iArr, i2, iM87666getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m87973quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM87969partitionoBK06Vg = m87969partitionoBK06Vg(iArr, i, i2);
        int i3 = iM87969partitionoBK06Vg - 1;
        if (i < i3) {
            m87973quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM87969partitionoBK06Vg < i2) {
            m87973quickSortoBK06Vg(iArr, iM87969partitionoBK06Vg, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m87966partitionnroSd4(long[] jArr, int i, int i2) {
        long jM87745getsVKNKU = ULongArray.m87745getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m87745getsVKNKU(jArr, i), jM87745getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m87745getsVKNKU(jArr, i2), jM87745getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM87745getsVKNKU2 = ULongArray.m87745getsVKNKU(jArr, i);
                ULongArray.m87750setk8EXiF4(jArr, i, ULongArray.m87745getsVKNKU(jArr, i2));
                ULongArray.m87750setk8EXiF4(jArr, i2, jM87745getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m87970quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM87966partitionnroSd4 = m87966partitionnroSd4(jArr, i, i2);
        int i3 = iM87966partitionnroSd4 - 1;
        if (i < i3) {
            m87970quickSortnroSd4(jArr, i, i3);
        }
        if (iM87966partitionnroSd4 < i2) {
            m87970quickSortnroSd4(jArr, iM87966partitionnroSd4, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m87975sortArray4UcCI2c(@NotNull byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m87971quickSort4UcCI2c(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m87976sortArrayAa5vz7o(@NotNull short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m87972quickSortAa5vz7o(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m87977sortArrayoBK06Vg(@NotNull int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m87973quickSortoBK06Vg(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m87974sortArraynroSd4(@NotNull long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m87970quickSortnroSd4(array, i, i2 - 1);
    }
}
