package com.meishu.sdk.meishu_ad.view.player.media.datasouce;

import com.kuaishou.weapon.p887p0.C13009t;
import com.meishu.sdk.core.bquery.C15948g;
import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.b */
/* JADX INFO: compiled from: LocalFileMediaDataSource.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16292b {

    /* JADX INFO: renamed from: a */
    public RandomAccessFile f61056a;

    /* JADX INFO: renamed from: b */
    public RandomAccessFile f61057b;

    /* JADX INFO: renamed from: c */
    public File f61058c;

    /* JADX INFO: renamed from: d */
    public File f61059d;

    /* JADX INFO: renamed from: e */
    public File f61060e;

    /* JADX INFO: renamed from: f */
    public volatile long f61061f;

    public C16292b(String str) {
        this.f61061f = -2147483648L;
        try {
            this.f61058c = C15948g.m71674a(str, (String) null);
            this.f61059d = C15948g.m71674a(str, "temp");
            this.f61060e = C15948g.m71674a(str, "last_meta_temp");
            if (m72199a()) {
                this.f61056a = new RandomAccessFile(this.f61058c, C13009t.f54750k);
                this.f61061f = this.f61058c.length();
            } else {
                this.f61056a = new RandomAccessFile(this.f61059d, C13009t.f54750k);
                this.f61057b = new RandomAccessFile(this.f61060e, C13009t.f54750k);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72199a() {
        File file = this.f61058c;
        return file != null && file.exists();
    }
}
