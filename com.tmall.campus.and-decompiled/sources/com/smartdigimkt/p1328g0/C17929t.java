package com.smartdigimkt.p1328g0;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.util.Log;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.smartdigimkt.g0.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C17929t {

    /* JADX INFO: renamed from: a */
    public final C17935z f66376a;

    /* JADX INFO: renamed from: b */
    public final long[] f66377b;

    /* JADX INFO: renamed from: c */
    public AudioTrack f66378c;

    /* JADX INFO: renamed from: d */
    public int f66379d;

    /* JADX INFO: renamed from: e */
    public int f66380e;

    /* JADX INFO: renamed from: f */
    public C17928s f66381f;

    /* JADX INFO: renamed from: g */
    public int f66382g;

    /* JADX INFO: renamed from: h */
    public boolean f66383h;

    /* JADX INFO: renamed from: i */
    public long f66384i;

    /* JADX INFO: renamed from: j */
    public long f66385j;

    /* JADX INFO: renamed from: k */
    public long f66386k;

    /* JADX INFO: renamed from: l */
    public Method f66387l;

    /* JADX INFO: renamed from: m */
    public long f66388m;

    /* JADX INFO: renamed from: n */
    public boolean f66389n;

    /* JADX INFO: renamed from: o */
    public boolean f66390o;

    /* JADX INFO: renamed from: p */
    public long f66391p;

    /* JADX INFO: renamed from: q */
    public long f66392q;

    /* JADX INFO: renamed from: r */
    public long f66393r;

    /* JADX INFO: renamed from: s */
    public long f66394s;

    /* JADX INFO: renamed from: t */
    public int f66395t;

    /* JADX INFO: renamed from: u */
    public int f66396u;

    /* JADX INFO: renamed from: v */
    public long f66397v;

    /* JADX INFO: renamed from: w */
    public long f66398w;

    /* JADX INFO: renamed from: x */
    public long f66399x;

    /* JADX INFO: renamed from: y */
    public long f66400y;

    public C17929t(C17935z c17935z) {
        this.f66376a = c17935z;
        if (AbstractC19100t.f70365a >= 18) {
            try {
                this.f66387l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f66377b = new long[10];
    }

    /* JADX INFO: renamed from: a */
    public final long m76917a(boolean z) {
        Method method;
        if (this.f66378c.getPlayState() == 3) {
            long jM76916a = m76916a(m76915a());
            if (jM76916a != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - this.f66386k >= 30000) {
                    long[] jArr = this.f66377b;
                    int i = this.f66395t;
                    jArr[i] = jM76916a - jNanoTime;
                    this.f66395t = (i + 1) % 10;
                    int i2 = this.f66396u;
                    if (i2 < 10) {
                        this.f66396u = i2 + 1;
                    }
                    this.f66386k = jNanoTime;
                    this.f66385j = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.f66396u;
                        if (i3 >= i4) {
                            break;
                        }
                        this.f66385j = (this.f66377b[i3] / ((long) i4)) + this.f66385j;
                        i3++;
                    }
                }
                if (!this.f66383h) {
                    C17928s c17928s = this.f66381f;
                    C17927r c17927r = c17928s.f66370a;
                    if (c17927r != null && jNanoTime - c17928s.f66374e >= c17928s.f66373d) {
                        c17928s.f66374e = jNanoTime;
                        boolean zM76912b = c17927r.m76912b();
                        int i5 = c17928s.f66371b;
                        if (i5 != 0) {
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    if (i5 != 3) {
                                        if (i5 != 4) {
                                            throw new IllegalStateException();
                                        }
                                    } else if (zM76912b) {
                                        c17928s.m76913a();
                                    }
                                } else if (!zM76912b) {
                                    c17928s.m76913a();
                                }
                            } else if (!zM76912b) {
                                c17928s.m76913a();
                            } else if (c17928s.f66370a.f66369e > c17928s.f66375f) {
                                c17928s.m76914a(2);
                            }
                        } else if (zM76912b) {
                            if (c17928s.f66370a.m76911a() >= c17928s.f66372c) {
                                c17928s.f66375f = c17928s.f66370a.f66369e;
                                c17928s.m76914a(1);
                            }
                        } else if (jNanoTime - c17928s.f66372c > 500000) {
                            c17928s.m76914a(3);
                        }
                        if (zM76912b) {
                            C17927r c17927r2 = this.f66381f.f66370a;
                            long jM76911a = c17927r2 != null ? c17927r2.m76911a() : -9223372036854775807L;
                            C17927r c17927r3 = this.f66381f.f66370a;
                            long j = c17927r3 != null ? c17927r3.f66369e : -1L;
                            if (Math.abs(jM76911a - jNanoTime) > 5000000) {
                                C17935z c17935z = this.f66376a;
                                c17935z.getClass();
                                StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                                sb.append(j);
                                sb.append(", ");
                                sb.append(jM76911a);
                                sb.append(", ");
                                sb.append(jNanoTime);
                                sb.append(", ");
                                sb.append(jM76916a);
                                sb.append(", ");
                                C17902a0 c17902a0 = c17935z.f66417a;
                                sb.append(c17902a0.f66238l ? c17902a0.f66206C / ((long) c17902a0.f66205B) : c17902a0.f66207D);
                                sb.append(", ");
                                sb.append(c17935z.f66417a.m76878b());
                                Log.w("AudioTrack", sb.toString());
                                this.f66381f.m76914a(4);
                            } else if (Math.abs(m76916a(j) - jM76916a) > 5000000) {
                                C17935z c17935z2 = this.f66376a;
                                c17935z2.getClass();
                                StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                                sb2.append(j);
                                sb2.append(", ");
                                sb2.append(jM76911a);
                                sb2.append(", ");
                                sb2.append(jNanoTime);
                                sb2.append(", ");
                                sb2.append(jM76916a);
                                sb2.append(", ");
                                C17902a0 c17902a02 = c17935z2.f66417a;
                                sb2.append(c17902a02.f66238l ? c17902a02.f66206C / ((long) c17902a02.f66205B) : c17902a02.f66207D);
                                sb2.append(", ");
                                sb2.append(c17935z2.f66417a.m76878b());
                                Log.w("AudioTrack", sb2.toString());
                                this.f66381f.m76914a(4);
                            } else {
                                C17928s c17928s2 = this.f66381f;
                                if (c17928s2.f66371b == 4) {
                                    c17928s2.m76913a();
                                }
                            }
                        }
                    }
                    if (this.f66390o && (method = this.f66387l) != null && jNanoTime - this.f66391p >= 500000) {
                        try {
                            long jIntValue = (((long) ((Integer) method.invoke(this.f66378c, null)).intValue()) * 1000) - this.f66384i;
                            this.f66388m = jIntValue;
                            long jMax = Math.max(jIntValue, 0L);
                            this.f66388m = jMax;
                            if (jMax > 5000000) {
                                this.f66376a.getClass();
                                Log.w("AudioTrack", "Ignoring impossibly large audio latency: " + jMax);
                                this.f66388m = 0L;
                            }
                        } catch (Exception unused) {
                            this.f66387l = null;
                        }
                        this.f66391p = jNanoTime;
                    }
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        C17928s c17928s3 = this.f66381f;
        int i6 = c17928s3.f66371b;
        if (i6 != 1 && i6 != 2) {
            long jM76916a2 = this.f66396u == 0 ? m76916a(m76915a()) : jNanoTime2 + this.f66385j;
            return !z ? jM76916a2 - this.f66388m : jM76916a2;
        }
        C17927r c17927r4 = c17928s3.f66370a;
        long jM76916a3 = m76916a(c17927r4 != null ? c17927r4.f66369e : -1L);
        C17928s c17928s4 = this.f66381f;
        if (c17928s4.f66371b != 2) {
            return jM76916a3;
        }
        C17927r c17927r5 = c17928s4.f66370a;
        return (jNanoTime2 - (c17927r5 != null ? c17927r5.m76911a() : -9223372036854775807L)) + jM76916a3;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76918b(long j) {
        return j > m76915a() || (this.f66383h && this.f66378c.getPlayState() == 2 && m76915a() == 0);
    }

    /* JADX INFO: renamed from: a */
    public final long m76916a(long j) {
        return (j * C11367C.MICROS_PER_SECOND) / ((long) this.f66382g);
    }

    /* JADX INFO: renamed from: a */
    public final long m76915a() {
        if (this.f66397v != -9223372036854775807L) {
            return Math.min(this.f66400y, this.f66399x + ((((SystemClock.elapsedRealtime() * 1000) - this.f66397v) * ((long) this.f66382g)) / C11367C.MICROS_PER_SECOND));
        }
        int playState = this.f66378c.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.f66378c.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f66383h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f66394s = this.f66392q;
            }
            playbackHeadPosition += this.f66394s;
        }
        if (AbstractC19100t.f70365a <= 28) {
            if (playbackHeadPosition == 0 && this.f66392q > 0 && playState == 3) {
                if (this.f66398w == -9223372036854775807L) {
                    this.f66398w = SystemClock.elapsedRealtime();
                }
                return this.f66392q;
            }
            this.f66398w = -9223372036854775807L;
        }
        if (this.f66392q > playbackHeadPosition) {
            this.f66393r++;
        }
        this.f66392q = playbackHeadPosition;
        return playbackHeadPosition + (this.f66393r << 32);
    }
}
