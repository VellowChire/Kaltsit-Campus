package com.meishu.sdk.core.download;

import android.os.Environment;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.LogUtil;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import p007cj.mobile.p015wm.okserver.download.DownloadTask;

/* JADX INFO: renamed from: com.meishu.sdk.core.download.a */
/* JADX INFO: compiled from: DownloadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15962a {

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, C15965d> f59830a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public C15968g f59831b = new C15968g();

    /* JADX INFO: renamed from: c */
    public String f59832c = AdSdk.getContext().getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/msdownload";

    /* JADX INFO: renamed from: com.meishu.sdk.core.download.a$a */
    /* JADX INFO: compiled from: DownloadManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C15962a f59833a = new C15962a();
    }

    /* JADX INFO: renamed from: b */
    public static C15962a m71692b() {
        return a.f59833a;
    }

    /* JADX INFO: renamed from: a */
    public String m71693a() {
        return this.f59832c;
    }

    /* JADX INFO: renamed from: c */
    public C15968g m71696c() {
        return this.f59831b;
    }

    /* JADX INFO: renamed from: a */
    public void m71694a(String str) {
        C15965d c15965d = this.f59830a.get(str);
        if (c15965d != null) {
            ThreadPoolExecutor threadPoolExecutor = c15965d.f59847c;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.remove(c15965d);
            }
            Map<Object, InterfaceC15969h> map = c15965d.f59849e;
            if (map != null) {
                map.remove(c15965d.f59846b);
            }
            try {
                File file = new File(c15965d.f59845a.f59836c);
                if (file.exists() && file.isFile()) {
                    LogUtil.m71802e(DownloadTask.TAG, "file.delete");
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.f59830a.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public C15965d m71695b(String str) {
        return this.f59830a.get(str);
    }
}
