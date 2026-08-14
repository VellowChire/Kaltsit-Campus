package com.byazt.p734w;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.w.cz */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C10383cz {

    /* JADX INFO: renamed from: a */
    public final String f47140a;

    /* JADX INFO: renamed from: dt */
    public final boolean f47141dt;

    /* JADX INFO: renamed from: fo */
    public final AtomicLong f47142fo;

    /* JADX INFO: renamed from: g */
    public String f47143g;

    /* JADX INFO: renamed from: i */
    public final List<RunnableC10389ju> f47144i;

    /* JADX INFO: renamed from: mj */
    public boolean f47145mj;

    /* JADX INFO: renamed from: t */
    public final String f47146t;

    /* JADX INFO: renamed from: vf */
    public final String f47147vf;

    /* JADX INFO: renamed from: w */
    public int f47148w;

    /* JADX INFO: renamed from: y */
    public int f47149y;

    public C10383cz(String str, boolean z) {
        this.f47144i = new ArrayList();
        this.f47142fo = new AtomicLong();
        this.f47147vf = str;
        this.f47141dt = z;
        this.f47140a = null;
        this.f47146t = null;
    }

    public C10383cz(String str, String str2) {
        this.f47144i = new ArrayList();
        this.f47142fo = new AtomicLong();
        this.f47147vf = str;
        this.f47141dt = false;
        this.f47140a = str2;
        this.f47146t = m50640vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    private String m50640vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf <= 0 || iLastIndexOf >= str.length()) {
                return null;
            }
            return str.substring(0, iLastIndexOf);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m50647vf(RunnableC10389ju runnableC10389ju) {
        this.f47144i.add(runnableC10389ju);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m50642a(RunnableC10389ju runnableC10389ju) {
        try {
            this.f47144i.remove(runnableC10389ju);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized int m50645vf() {
        return this.f47144i.size();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m50641a() {
        this.f47148w++;
        this.f47145mj = true;
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m50644t() {
        this.f47145mj = false;
    }

    /* JADX INFO: renamed from: dt */
    public synchronized boolean m50643dt() {
        return this.f47145mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m50646vf(long j) {
        this.f47142fo.addAndGet(j);
    }

    public int hashCode() {
        if (this.f47149y == 0) {
            this.f47149y = m50639i().hashCode();
        }
        return this.f47149y;
    }

    /* JADX INFO: renamed from: i */
    private String m50639i() {
        if (this.f47143g == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f47147vf);
            sb.append("_");
            String str = this.f47140a;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("_");
            sb.append(this.f47141dt);
            this.f47143g = sb.toString();
        }
        return this.f47143g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10383cz) {
            return m50639i().equals(((C10383cz) obj).m50639i());
        }
        return false;
    }

    public String toString() {
        return "UrlRecord{url='" + this.f47147vf + DinamicTokenizer.TokenSQ + ", ip='" + this.f47140a + DinamicTokenizer.TokenSQ + ", ipFamily='" + this.f47146t + DinamicTokenizer.TokenSQ + ", isMainUrl=" + this.f47141dt + ", failedTimes=" + this.f47148w + ", isCurrentFailed=" + this.f47145mj + DinamicTokenizer.TokenRBR;
    }
}
