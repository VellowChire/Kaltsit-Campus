package com.byazt.p424hw;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.byazt.p295cb.C7321l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.hw.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 709, 71})
public class C8174dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C8174dt f35636vf;

    /* JADX INFO: renamed from: a */
    public long f35637a = 0;

    /* JADX INFO: renamed from: t */
    public ConcurrentHashMap<String, InterfaceC8175i> f35640t = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: dt */
    public HashMap<String, Integer> f35638dt = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public List<String> f35639i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public static C8174dt m37028vf() {
        if (f35636vf == null) {
            synchronized (C8174dt.class) {
                try {
                    if (f35636vf == null) {
                        f35636vf = new C8174dt();
                    }
                } finally {
                }
            }
        }
        return f35636vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m37035vf(String str, InterfaceC8175i interfaceC8175i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35640t.put(str, interfaceC8175i);
    }

    /* JADX INFO: renamed from: vf */
    public void m37034vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f35640t.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public long m37032a() {
        return this.f35637a;
    }

    /* JADX INFO: renamed from: t */
    public void m37033t() {
        this.f35637a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public int m37031a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (this.f35638dt == null) {
            this.f35638dt = new HashMap<>();
        }
        if (this.f35638dt.containsKey(str)) {
            return this.f35638dt.get(str).intValue();
        }
        return 0;
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static void m37029vf(C8782a c8782a) {
        DownloadInfo downloadInfo;
        if (c8782a == null || c8782a.mo40673a() <= 0 || (downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn())) == null) {
            return;
        }
        m37030vf(downloadInfo);
    }

    @WorkerThread
    /* JADX INFO: renamed from: vf */
    public static void m37030vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null || C8187vf.m37102vf(downloadInfo.getId()).m37116vf("delete_file_after_install", 0) == 0) {
            return;
        }
        try {
            String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
