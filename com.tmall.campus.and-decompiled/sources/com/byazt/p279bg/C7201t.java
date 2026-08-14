package com.byazt.p279bg;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.bg.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_ENABLE, 15})
public class C7201t<E> implements Cloneable {

    /* JADX INFO: renamed from: vf */
    public static final Object f30026vf = new Object();

    /* JADX INFO: renamed from: a */
    public boolean f30027a;

    /* JADX INFO: renamed from: dt */
    public Object[] f30028dt;

    /* JADX INFO: renamed from: i */
    public int f30029i;

    /* JADX INFO: renamed from: t */
    public long[] f30030t;

    public C7201t() {
        this(10);
    }

    public C7201t(int i) {
        this.f30027a = false;
        if (i == 0) {
            this.f30030t = C7198a.f30014a;
            this.f30028dt = C7198a.f30015t;
        } else {
            int iM29492vf = C7198a.m29492vf(i);
            this.f30030t = new long[iM29492vf];
            this.f30028dt = new Object[iM29492vf];
        }
        this.f30029i = 0;
    }

    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7201t<E> clone() {
        try {
            C7201t<E> c7201t = (C7201t) super.clone();
            c7201t.f30030t = (long[]) this.f30030t.clone();
            c7201t.f30028dt = (Object[]) this.f30028dt.clone();
            return c7201t;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public E m29515vf(long j) {
        return m29516vf(j, null);
    }

    /* JADX INFO: renamed from: vf */
    public E m29516vf(long j, E e) {
        E e2;
        int iM29494vf = C7198a.m29494vf(this.f30030t, this.f30029i, j);
        return (iM29494vf < 0 || (e2 = (E) this.f30028dt[iM29494vf]) == f30026vf) ? e : e2;
    }

    public void delete(long j) {
        int iM29494vf = C7198a.m29494vf(this.f30030t, this.f30029i, j);
        if (iM29494vf >= 0) {
            Object[] objArr = this.f30028dt;
            Object obj = objArr[iM29494vf];
            Object obj2 = f30026vf;
            if (obj != obj2) {
                objArr[iM29494vf] = obj2;
                this.f30027a = true;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29517vf(int i) {
        Object[] objArr = this.f30028dt;
        Object obj = objArr[i];
        Object obj2 = f30026vf;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f30027a = true;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m29508dt() {
        int i = this.f30029i;
        long[] jArr = this.f30030t;
        Object[] objArr = this.f30028dt;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f30026vf) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f30027a = false;
        this.f30029i = i2;
    }

    /* JADX INFO: renamed from: a */
    public void m29511a(long j, E e) {
        int iM29494vf = C7198a.m29494vf(this.f30030t, this.f30029i, j);
        if (iM29494vf >= 0) {
            this.f30028dt[iM29494vf] = e;
            return;
        }
        int i = ~iM29494vf;
        int i2 = this.f30029i;
        if (i < i2) {
            Object[] objArr = this.f30028dt;
            if (objArr[i] == f30026vf) {
                this.f30030t[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f30027a && i2 >= this.f30030t.length) {
            m29508dt();
            i = ~C7198a.m29494vf(this.f30030t, this.f30029i, j);
        }
        int i3 = this.f30029i;
        if (i3 >= this.f30030t.length) {
            int iM29492vf = C7198a.m29492vf(i3 + 1);
            long[] jArr = new long[iM29492vf];
            Object[] objArr2 = new Object[iM29492vf];
            long[] jArr2 = this.f30030t;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f30028dt;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f30030t = jArr;
            this.f30028dt = objArr2;
        }
        int i4 = this.f30029i;
        if (i4 - i != 0) {
            long[] jArr3 = this.f30030t;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f30028dt;
            System.arraycopy(objArr4, i, objArr4, i5, this.f30029i - i);
        }
        this.f30030t[i] = j;
        this.f30028dt[i] = e;
        this.f30029i++;
    }

    /* JADX INFO: renamed from: a */
    public int m29509a() {
        if (this.f30027a) {
            m29508dt();
        }
        return this.f30029i;
    }

    /* JADX INFO: renamed from: a */
    public long m29510a(int i) {
        if (this.f30027a) {
            m29508dt();
        }
        return this.f30030t[i];
    }

    /* JADX INFO: renamed from: t */
    public E m29512t(int i) {
        if (this.f30027a) {
            m29508dt();
        }
        return (E) this.f30028dt[i];
    }

    /* JADX INFO: renamed from: t */
    public void m29513t() {
        int i = this.f30029i;
        Object[] objArr = this.f30028dt;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f30029i = 0;
        this.f30027a = false;
    }

    public String toString() {
        if (m29509a() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f30029i * 28);
        sb.append(DinamicTokenizer.TokenLBR);
        for (int i = 0; i < this.f30029i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m29510a(i));
            sb.append(C3734a.f5362h);
            E eM29512t = m29512t(i);
            if (eM29512t != this) {
                sb.append(eM29512t);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
