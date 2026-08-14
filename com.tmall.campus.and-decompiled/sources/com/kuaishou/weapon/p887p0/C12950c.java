package com.kuaishou.weapon.p887p0;

import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12950c {

    /* JADX INFO: renamed from: a */
    public static final int f54324a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f54325b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f54326c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f54327d = 4;

    /* JADX INFO: renamed from: e */
    public static final int f54328e = 8;

    /* JADX INFO: renamed from: f */
    public static final int f54329f = 16;

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ boolean f54330g = true;

    /* JADX INFO: renamed from: h */
    private static final Pattern f54331h = Pattern.compile("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$");

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.c$a */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f54332a;

        /* JADX INFO: renamed from: b */
        public int f54333b;

        /* JADX INFO: renamed from: a */
        public abstract int mo58379a(int i);

        /* JADX INFO: renamed from: a */
        public abstract boolean mo58380a(byte[] bArr, int i, int i2, boolean z);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m58370a(String str, int i) {
        return m58372a(str.getBytes(), i);
    }

    /* JADX INFO: renamed from: b */
    public static String m58374b(String str, int i) {
        try {
            return new String(m58372a(str.getBytes(), i));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m58371a(byte[] bArr) {
        return m58373a(bArr, 0, bArr.length, 0);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m58372a(byte[] bArr, int i) {
        return m58373a(bArr, 0, bArr.length, i);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m58373a(byte[] bArr, int i, int i2, int i3) {
        b bVar = new b(i3, new byte[(i2 * 3) / 4]);
        if (!bVar.mo58380a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i4 = bVar.f54333b;
        byte[] bArr2 = bVar.f54332a;
        if (i4 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i4];
        System.arraycopy(bArr2, 0, bArr3, 0, i4);
        return bArr3;
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.c$b */
    public static class b extends a {

        /* JADX INFO: renamed from: c */
        private static final int[] f54334c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: d */
        private static final int[] f54335d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: e */
        private static final int f54336e = -1;

        /* JADX INFO: renamed from: f */
        private static final int f54337f = -2;

        /* JADX INFO: renamed from: g */
        private int f54338g;

        /* JADX INFO: renamed from: h */
        private int f54339h;

        /* JADX INFO: renamed from: i */
        private final int[] f54340i;

        public b(int i, byte[] bArr) {
            this.f54332a = bArr;
            this.f54340i = (i & 8) == 0 ? f54334c : f54335d;
            this.f54338g = 0;
            this.f54339h = 0;
        }

        @Override // com.kuaishou.weapon.p887p0.C12950c.a
        /* JADX INFO: renamed from: a */
        public int mo58379a(int i) {
            return ((i * 3) / 4) + 10;
        }

        @Override // com.kuaishou.weapon.p887p0.C12950c.a
        /* JADX INFO: renamed from: a */
        public boolean mo58380a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = this.f54338g;
            if (i3 == 6) {
                return false;
            }
            int i4 = i2 + i;
            int i5 = this.f54339h;
            byte[] bArr2 = this.f54332a;
            int[] iArr = this.f54340i;
            int i6 = 0;
            int i7 = i5;
            int i8 = i3;
            int i9 = i;
            while (i9 < i4) {
                if (i8 == 0) {
                    while (true) {
                        int i10 = i9 + 4;
                        if (i10 > i4 || (i7 = (iArr[bArr[i9] & 255] << 18) | (iArr[bArr[i9 + 1] & 255] << 12) | (iArr[bArr[i9 + 2] & 255] << 6) | iArr[bArr[i9 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i6 + 2] = (byte) i7;
                        bArr2[i6 + 1] = (byte) (i7 >> 8);
                        bArr2[i6] = (byte) (i7 >> 16);
                        i6 += 3;
                        i9 = i10;
                    }
                    if (i9 >= i4) {
                        break;
                    }
                }
                int i11 = i9 + 1;
                int i12 = iArr[bArr[i9] & 255];
                if (i8 != 0) {
                    if (i8 == 1) {
                        if (i12 < 0) {
                            if (i12 != -1) {
                                this.f54338g = 6;
                                return false;
                            }
                        }
                        i7 = (i7 << 6) | i12;
                    } else if (i8 == 2) {
                        if (i12 < 0) {
                            if (i12 == -2) {
                                bArr2[i6] = (byte) (i7 >> 4);
                                i6++;
                                i8 = 4;
                            } else if (i12 != -1) {
                                this.f54338g = 6;
                                return false;
                            }
                        }
                        i7 = (i7 << 6) | i12;
                    } else if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5 && i12 != -1) {
                                this.f54338g = 6;
                                return false;
                            }
                        } else if (i12 != -2) {
                            if (i12 != -1) {
                                this.f54338g = 6;
                                return false;
                            }
                        }
                    } else if (i12 >= 0) {
                        i7 = (i7 << 6) | i12;
                        bArr2[i6 + 2] = (byte) i7;
                        bArr2[i6 + 1] = (byte) (i7 >> 8);
                        bArr2[i6] = (byte) (i7 >> 16);
                        i6 += 3;
                        i8 = 0;
                    } else if (i12 == -2) {
                        bArr2[i6 + 1] = (byte) (i7 >> 2);
                        bArr2[i6] = (byte) (i7 >> 10);
                        i6 += 2;
                        i8 = 5;
                    } else if (i12 != -1) {
                        this.f54338g = 6;
                        return false;
                    }
                    i8++;
                } else if (i12 >= 0) {
                    i8++;
                    i7 = i12;
                } else if (i12 != -1) {
                    this.f54338g = 6;
                    return false;
                }
                i9 = i11;
            }
            if (!z) {
                this.f54338g = i8;
                this.f54339h = i7;
                this.f54333b = i6;
                return true;
            }
            if (i8 == 1) {
                this.f54338g = 6;
                return false;
            }
            if (i8 == 2) {
                bArr2[i6] = (byte) (i7 >> 4);
                i6++;
            } else if (i8 == 3) {
                int i13 = i6 + 1;
                bArr2[i6] = (byte) (i7 >> 10);
                i6 += 2;
                bArr2[i13] = (byte) (i7 >> 2);
            } else if (i8 == 4) {
                this.f54338g = 6;
                return false;
            }
            this.f54338g = i8;
            this.f54333b = i6;
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58368a(byte[] bArr, String str) {
        try {
            return new String(m58377c(bArr, 0), str);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58375b(byte[] bArr, int i) {
        try {
            return new String(m58377c(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m58376b(byte[] bArr, int i, int i2, int i3) {
        try {
            return new String(m58378c(bArr, i, i2, i3), "US-ASCII");
        } catch (Throwable th) {
            throw new AssertionError(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m58377c(byte[] bArr, int i) {
        try {
            return m58378c(bArr, 0, bArr.length, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m58378c(byte[] bArr, int i, int i2, int i3) {
        c cVar = new c(i3, null);
        int i4 = (i2 / 3) * 4;
        if (cVar.f54346e) {
            if (i2 % 3 > 0) {
                i4 += 4;
            }
        } else {
            int i5 = i2 % 3;
            if (i5 == 1) {
                i4 += 2;
            } else if (i5 == 2) {
                i4 += 3;
            }
        }
        if (cVar.f54347f && i2 > 0) {
            i4 += (((i2 - 1) / 57) + 1) * (cVar.f54348g ? 2 : 1);
        }
        cVar.f54332a = new byte[i4];
        cVar.mo58380a(bArr, i, i2, true);
        if (f54330g || cVar.f54333b == i4) {
            return cVar.f54332a;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: com.kuaishou.weapon.p0.c$c */
    public static class c extends a {

        /* JADX INFO: renamed from: c */
        public static final int f54341c = 19;

        /* JADX INFO: renamed from: h */
        static final /* synthetic */ boolean f54342h = true;

        /* JADX INFO: renamed from: i */
        private static final byte[] f54343i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: j */
        private static final byte[] f54344j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: d */
        int f54345d;

        /* JADX INFO: renamed from: e */
        public final boolean f54346e;

        /* JADX INFO: renamed from: f */
        public final boolean f54347f;

        /* JADX INFO: renamed from: g */
        public final boolean f54348g;

        /* JADX INFO: renamed from: k */
        private final byte[] f54349k;

        /* JADX INFO: renamed from: l */
        private int f54350l;

        /* JADX INFO: renamed from: m */
        private final byte[] f54351m;

        public c(int i, byte[] bArr) {
            this.f54332a = bArr;
            this.f54346e = (i & 1) == 0;
            boolean z = (i & 2) == 0;
            this.f54347f = z;
            this.f54348g = (i & 4) != 0;
            this.f54351m = (i & 8) == 0 ? f54343i : f54344j;
            this.f54349k = new byte[2];
            this.f54345d = 0;
            this.f54350l = z ? 19 : -1;
        }

        @Override // com.kuaishou.weapon.p887p0.C12950c.a
        /* JADX INFO: renamed from: a */
        public int mo58379a(int i) {
            return ((i * 8) / 5) + 10;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01cf A[ADDED_TO_REGION] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.kuaishou.weapon.p887p0.C12950c.a
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo58380a(byte[] r19, int r20, int r21, boolean r22) {
            /*
                Method dump skipped, instruction units count: 515
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p887p0.C12950c.c.mo58380a(byte[], int, int, boolean):boolean");
        }
    }

    private C12950c() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58369a(String str) {
        if (str != null) {
            try {
                if (!str.equals("")) {
                    return f54331h.matcher(str).matches();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
