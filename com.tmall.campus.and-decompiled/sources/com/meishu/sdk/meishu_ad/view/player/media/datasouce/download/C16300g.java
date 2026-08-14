package com.meishu.sdk.meishu_ad.view.player.media.datasouce.download;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.g */
/* JADX INFO: compiled from: ReadPositionNotes.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16300g {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, a> f61098a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.g$a */
    /* JADX INFO: compiled from: ReadPositionNotes.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f61099a = -2147483648L;

        /* JADX INFO: renamed from: b */
        public long f61100b = -2147483648L;

        /* JADX INFO: renamed from: c */
        public boolean f61101c = true;

        /* JADX INFO: renamed from: d */
        public int f61102d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72213a(String str, long j, long j2, int i) {
        a aVar;
        if (str == null) {
            str = "";
        }
        if (this.f61098a.containsKey(str)) {
            aVar = this.f61098a.get(str);
        } else {
            a aVar2 = new a();
            this.f61098a.put(str, aVar2);
            aVar = aVar2;
        }
        aVar.getClass();
        try {
            if (aVar.f61102d == 0) {
                aVar.f61102d = i;
            }
            if (j2 > 0) {
                long j3 = aVar.f61100b;
                int i2 = aVar.f61102d;
                if (i2 == 0) {
                    i2 = 2028;
                }
                if (j > ((long) i2) + j3 && j > (j2 / 4) * 3) {
                    aVar.f61099a = j;
                    aVar.f61100b = Math.max(j3, j);
                    return true;
                }
            }
            long j4 = aVar.f61099a;
            if (j4 == 0 && aVar.f61101c) {
                aVar.f61101c = false;
                aVar.f61099a = j;
                aVar.f61100b = Math.max(aVar.f61100b, j);
                return false;
            }
            boolean z = j4 == 0 && j > aVar.f61100b;
            aVar.f61099a = j;
            aVar.f61100b = Math.max(aVar.f61100b, j);
            return z;
        } catch (Throwable th) {
            aVar.f61099a = j;
            aVar.f61100b = Math.max(aVar.f61100b, j);
            throw th;
        }
    }
}
