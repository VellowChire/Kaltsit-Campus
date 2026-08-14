package com.byazt.p295cb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.byazt.p432ie.C8278y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.cb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 63})
public class C7314a {

    /* JADX INFO: renamed from: vf */
    public static volatile C7314a f30803vf;

    /* JADX INFO: renamed from: a */
    public Handler f30804a = null;

    /* JADX INFO: renamed from: vf */
    public static C7314a m30676vf() {
        if (f30803vf == null) {
            synchronized (C7314a.class) {
                try {
                    if (f30803vf == null) {
                        f30803vf = new C7314a();
                    }
                } finally {
                }
            }
        }
        return f30803vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m30678vf(Context context, DownloadInfo downloadInfo) {
        if (m30677a() && downloadInfo != null) {
            try {
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.isFile() && file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (this.f30804a == null) {
                this.f30804a = new Handler(Looper.getMainLooper());
            }
            final String url = downloadInfo.getUrl();
            Downloader.getInstance(context).clearDownloadData(downloadInfo.getId());
            this.f30804a.post(new Runnable() { // from class: com.byazt.cb.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C7321l.m30812t().mo39044vf(3, C7321l.getContext(), null, "下载失败，请重试！", null, 0);
                    C7319i c7319iM37837vf = C8278y.m37832vf().m37837vf(url);
                    if (c7319iM37837vf != null) {
                        c7319iM37837vf.m30759mj();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m30677a() {
        return C7321l.m30801g().optInt("forbid_invalidte_download_file_install", 0) == 1;
    }
}
