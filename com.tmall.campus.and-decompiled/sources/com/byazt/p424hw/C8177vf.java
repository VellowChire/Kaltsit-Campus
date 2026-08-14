package com.byazt.p424hw;

import com.byazt.p295cb.C7321l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8276vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9038z;
import com.byazt.p535n.InterfaceC9046cz;
import com.byazt.p535n.InterfaceC9055jq;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.hw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 709, 16})
public class C8177vf implements InterfaceC9055jq {

    /* JADX INFO: renamed from: vf */
    public int f35641vf;

    /* JADX INFO: renamed from: vf */
    public void m37045vf(int i) {
        this.f35641vf = i;
    }

    @Override // com.byazt.p535n.InterfaceC9055jq
    /* JADX INFO: renamed from: vf */
    public boolean mo33432vf(long j, long j2, InterfaceC9046cz interfaceC9046cz) throws Throwable {
        long j3;
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(this.f35641vf);
        if (!m37044vf(c8187vfM37102vf)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8174dt.m37028vf().m37033t();
        long jM42389a = C9031ju.m42389a(0L);
        m37042vf();
        long jM42389a2 = C9031ju.m42389a(0L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jM42389a2 < j2) {
            long jM37041a = m37041a(c8187vfM37102vf);
            if (jM37041a > 0) {
                jM42389a2 = C9031ju.m42389a(0L);
            }
            j3 = jM37041a;
        } else {
            j3 = 0;
        }
        C9038z.m42498a("AppDownloadDiskSpaceHandler", "cleanUpDisk, byteRequired = " + j2 + ", byteAvailableAfter = " + jM42389a2 + ", cleaned = " + (jM42389a2 - jM42389a), null);
        long j4 = jM42389a2;
        m37043vf(jM42389a, jM42389a2, j2, jCurrentTimeMillis2, j3);
        if (j4 < j2) {
            return false;
        }
        if (interfaceC9046cz == null) {
            return true;
        }
        interfaceC9046cz.mo33433vf();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m37044vf(C8187vf c8187vf) {
        if (c8187vf.m37116vf("clear_space_use_disk_handler", 0) != 1) {
            return false;
        }
        return System.currentTimeMillis() - C8174dt.m37028vf().m37032a() >= c8187vf.m37117vf("clear_space_min_time_interval", 600000L);
    }

    /* JADX INFO: renamed from: vf */
    private void m37042vf() throws Throwable {
        C7321l.m30811qa();
        C8176t.m37037vf();
        C8176t.m37036a();
    }

    /* JADX INFO: renamed from: a */
    private long m37041a(C8187vf c8187vf) {
        long jM37117vf = c8187vf.m37117vf("clear_space_sleep_time", 0L);
        if (jM37117vf <= 0) {
            return 0L;
        }
        if (jM37117vf > 5000) {
            jM37117vf = 5000;
        }
        C9038z.m42498a("AppDownloadDiskSpaceHandler", "waiting for space clear, sleepTime = ".concat(String.valueOf(jM37117vf)), null);
        try {
            Thread.sleep(jM37117vf);
        } catch (InterruptedException e) {
            C8826qa.m41139vf(e);
        }
        C9038z.m42498a("AppDownloadDiskSpaceHandler", "waiting end!", null);
        return jM37117vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m37043vf(long j, long j2, long j3, long j4, long j5) {
        DownloadInfo downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(this.f35641vf);
        if (downloadInfo == null) {
            return;
        }
        try {
            C8276vf.m37786vf().m37799vf(downloadInfo, j, j2, j3, j4, j5, j2 > j3);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
