package p007cj.mobile;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.net.Socket;
import java.util.Locale;
import p007cj.mobile._hz;

/* JADX INFO: loaded from: classes.dex */
public final class _ea extends _hz {

    /* JADX INFO: renamed from: _i */
    public final _ed f815_i;

    /* JADX INFO: renamed from: _j */
    public final _dr f816_j;

    /* JADX INFO: renamed from: _k */
    public _b1 f817_k;

    public _ea(_ed _edVar, _dr _drVar) {
        super(_edVar, _drVar);
        this.f816_j = _drVar;
        this.f815_i = _edVar;
    }

    /* JADX INFO: renamed from: _a */
    public final void m601_a(_dx _dxVar, Socket socket) throws _i0, IOException {
        String str;
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        _ed _edVar = this.f815_i;
        synchronized (_edVar) {
            try {
                if (TextUtils.isEmpty(_edVar.f836_c.f2103_c)) {
                    _edVar.m607_a();
                }
                str = _edVar.f836_c.f2103_c;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z = !TextUtils.isEmpty(str);
        long jAvailable = this.f816_j.mo433_b() ? this.f816_j.available() : this.f815_i.length();
        boolean z2 = jAvailable >= 0;
        boolean z3 = _dxVar.f779_c;
        long j = z3 ? jAvailable - _dxVar.f778_b : jAvailable;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(_dxVar.f779_c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? String.format(Locale.US, "Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? String.format(Locale.US, "Content-Range: bytes %d-%d/%d\n", Long.valueOf(_dxVar.f778_b), Long.valueOf(jAvailable - 1), Long.valueOf(jAvailable)) : "");
        sb.append(z ? String.format(Locale.US, "Content-Type: %s\n", str) : "");
        sb.append("\n");
        bufferedOutputStream.write(sb.toString().getBytes("UTF-8"));
        long j2 = _dxVar.f778_b;
        long length = this.f815_i.length();
        boolean z5 = length > 0;
        long jAvailable2 = this.f816_j.available();
        if (z5 && _dxVar.f779_c) {
            if (_dxVar.f778_b > (length * 0.2f) + jAvailable2) {
                _ed _edVar2 = new _ed(this.f815_i);
                try {
                    _edVar2.mo608_a((int) j2);
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = _edVar2.read(bArr);
                        if (i == -1) {
                            bufferedOutputStream.flush();
                            _edVar2.close();
                            return;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th2) {
                    _edVar2.close();
                    throw th2;
                }
            }
        }
        byte[] bArr2 = new byte[8192];
        while (true) {
            if (!(j2 >= 0)) {
                throw new IllegalArgumentException("Data offset must be positive!");
            }
            while (!this.f1330_b.mo433_b() && this.f1330_b.available() < ((long) 8192) + j2 && !this.f1335_g) {
                synchronized (this) {
                    try {
                        boolean z6 = (this.f1334_f == null || this.f1334_f.getState() == Thread.State.TERMINATED) ? false : true;
                        if (!this.f1335_g && !this.f1330_b.mo433_b() && !z6) {
                            this.f1334_f = new Thread(new _hz.RunnableC1586_a(this), "Source reader for " + this.f1329_a);
                            this.f1334_f.start();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                synchronized (this.f1331_c) {
                    try {
                        this.f1331_c.wait(1000L);
                    } catch (InterruptedException e) {
                        throw new _i0("Waiting source data is interrupted!", e);
                    }
                }
                int i2 = this.f1333_e.get();
                if (i2 >= 1) {
                    this.f1333_e.set(0);
                    throw new _i0("Error reading source " + i2 + " times");
                }
            }
            int iMo430_a = this.f1330_b.mo430_a(bArr2, j2);
            if (this.f1330_b.mo433_b() && this.f1336_h != 100) {
                this.f1336_h = 100;
                _b1 _b1Var = this.f817_k;
                if (_b1Var != null) {
                    File file = this.f816_j.f752_b;
                    String str2 = this.f815_i.f836_c.f2101_a;
                    _b1Var.mo443_a(file, 100);
                }
            }
            if (iMo430_a == -1) {
                bufferedOutputStream.flush();
                return;
            } else {
                bufferedOutputStream.write(bArr2, 0, iMo430_a);
                j2 += (long) iMo430_a;
            }
        }
    }
}
