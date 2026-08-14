package p007cj.mobile;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class _ay {

    /* JADX INFO: renamed from: _a */
    public static int f324_a;

    /* JADX INFO: renamed from: _b */
    public static final byte[][] f325_b = new byte[10][];

    /* JADX INFO: renamed from: _c */
    public static final SparseArray<ArrayList<WeakReference<byte[]>>> f326_c = new SparseArray<>();

    /* JADX INFO: renamed from: _a */
    public static byte[] m428_a() {
        byte[][] bArr = f325_b;
        synchronized (bArr) {
            try {
                int i = f324_a;
                if (i <= 0) {
                    return new byte[8192];
                }
                int i2 = i - 1;
                f324_a = i2;
                byte[] bArr2 = bArr[i2];
                bArr[i2] = null;
                return bArr2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static byte[] m429_a(int i) {
        byte[] bArr;
        if (i <= 8192) {
            return m428_a();
        }
        int i2 = 16384;
        if (i > 16384) {
            if (i > 4194304) {
                return new byte[i];
            }
            int i3 = i - 1;
            int i4 = i3 | (i3 >>> 1);
            int i5 = i4 | (i4 >>> 2);
            int i6 = i5 | (i5 >>> 4);
            int i7 = i6 | (i6 >>> 8);
            int i8 = i7 | (i7 >>> 16);
            i2 = i8 < 0 ? 1 : i8 + 1;
        }
        SparseArray<ArrayList<WeakReference<byte[]>>> sparseArray = f326_c;
        synchronized (sparseArray) {
            try {
                int size = sparseArray.size();
                int iIndexOfKey = sparseArray.indexOfKey(i2);
                if (iIndexOfKey < 0) {
                    iIndexOfKey = ~iIndexOfKey;
                }
                while (iIndexOfKey < size) {
                    ArrayList<WeakReference<byte[]>> arrayListValueAt = f326_c.valueAt(iIndexOfKey);
                    if (!arrayListValueAt.isEmpty()) {
                        int size2 = arrayListValueAt.size() - 1;
                        while (true) {
                            if (size2 < 0) {
                                bArr = null;
                                break;
                            }
                            WeakReference<byte[]> weakReference = arrayListValueAt.get(size2);
                            arrayListValueAt.remove(size2);
                            bArr = weakReference.get();
                            if (bArr != null) {
                                break;
                            }
                            size2--;
                        }
                        if (bArr != null && bArr.length >= i2) {
                            return bArr;
                        }
                    }
                    iIndexOfKey++;
                }
                return new byte[i2];
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m427_a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int length = bArr.length;
        if (length == 8192) {
            byte[][] bArr2 = f325_b;
            synchronized (bArr2) {
                try {
                    int i = f324_a;
                    if (i < 10) {
                        f324_a = i + 1;
                        bArr2[i] = bArr;
                    }
                } finally {
                }
            }
            return;
        }
        if (length < 16384 || length > 4194304 || (length & 16383) != 0) {
            return;
        }
        SparseArray<ArrayList<WeakReference<byte[]>>> sparseArray = f326_c;
        synchronized (sparseArray) {
            try {
                ArrayList<WeakReference<byte[]>> arrayList = sparseArray.get(length);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    sparseArray.put(length, arrayList);
                }
                arrayList.add(new WeakReference<>(bArr));
            } finally {
            }
        }
    }
}
