package p007cj.mobile;

/* JADX INFO: loaded from: classes.dex */
public final class _b0 {

    /* JADX INFO: renamed from: _c */
    public static final char[] f328_c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: _a */
    public final long f329_a;

    /* JADX INFO: renamed from: _b */
    public final long f330_b;

    public _b0(long j, long j2) {
        this.f329_a = j;
        this.f330_b = j2;
    }

    public _b0(String str) {
        long j;
        if (str == null) {
            j = 0;
            this.f329_a = 0L;
        } else {
            long[] jArrM691_a = _ft.m691_a(str.getBytes());
            this.f329_a = jArrM691_a[0];
            j = jArrM691_a[1];
        }
        this.f330_b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        _b0 _b0Var = (_b0) obj;
        return this.f329_a == _b0Var.f329_a && this.f330_b == _b0Var.f330_b;
    }

    public final int hashCode() {
        return (int) (this.f329_a ^ this.f330_b);
    }
}
