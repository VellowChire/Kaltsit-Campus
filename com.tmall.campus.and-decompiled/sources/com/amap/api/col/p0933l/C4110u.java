package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C4014hv;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.u */
/* JADX INFO: compiled from: AuthTaskDownload.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4110u implements C4014hv.a {

    /* JADX INFO: renamed from: a */
    public a f7945a;

    /* JADX INFO: renamed from: b */
    public final Context f7946b;

    /* JADX INFO: renamed from: c */
    public RandomAccessFile f7947c;

    /* JADX INFO: renamed from: d */
    public C4022ic f7948d;

    /* JADX INFO: renamed from: e */
    public String f7949e;

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onStop() {
    }

    public C4110u(Context context, a aVar) {
        this.f7946b = context.getApplicationContext();
        this.f7945a = aVar;
        this.f7948d = new C4022ic(new b(aVar));
        this.f7949e = aVar.m5592c();
    }

    /* JADX INFO: renamed from: a */
    public final void m5587a() {
        C4022ic c4022ic;
        if (C3807ab.f5798a == null || C3953fo.m4472a(C3807ab.f5798a, C3908dx.m3941a()).f6884a == C3953fo.c.SuccessCode) {
            try {
                if (!m5588b() || (c4022ic = this.f7948d) == null) {
                    return;
                }
                c4022ic.m4983a(this);
            } catch (Throwable th) {
                C3987gv.m4789b(th, "AuthTaskDownload", "startDownload()");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5588b() {
        c cVarM5594e = this.f7945a.m5594e();
        return (cVarM5594e != null && cVarM5594e.m5597c() && C3898dn.m3864a(this.f7946b, cVarM5594e.m5595a(), cVarM5594e.m5596b(), "").equalsIgnoreCase(this.f7945a.m5591b())) ? false : true;
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onDownload(byte[] bArr, long j) {
        try {
            if (this.f7947c == null) {
                File file = new File(this.f7949e);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f7947c = new RandomAccessFile(file, "rw");
            }
            this.f7947c.seek(j);
            this.f7947c.write(bArr);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AuthTaskDownload", "onDownload()");
        }
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onFinish() {
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = this.f7947c;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "AuthTaskDownload", "onFinish()");
        }
        if (randomAccessFile == null) {
            return;
        }
        try {
            randomAccessFile.close();
        } catch (Throwable th2) {
            C3987gv.m4789b(th2, "AuthTaskDownload", "onFinish3");
        }
        String strM5591b = this.f7945a.m5591b();
        String strM4464a = C3952fn.m4464a(this.f7949e);
        if (strM4464a != null && strM5591b.equalsIgnoreCase(strM4464a)) {
            String strM5593d = this.f7945a.m5593d();
            try {
                C3848bp c3848bp = new C3848bp();
                File file = new File(this.f7949e);
                c3848bp.m3578a(file, new File(strM5593d), -1L, C3854bv.m3613a(file), null);
                c cVarM5594e = this.f7945a.m5594e();
                if (cVarM5594e != null && cVarM5594e.m5597c()) {
                    C3898dn.m3865a(this.f7946b, cVarM5594e.m5595a(), cVarM5594e.m5596b(), (Object) strM4464a);
                }
                new File(this.f7949e).delete();
                return;
            } catch (Throwable th3) {
                C3987gv.m4789b(th3, "AuthTaskDownload", "onFinish1");
                return;
            }
        }
        try {
            new File(this.f7949e).delete();
            return;
        } catch (Throwable th4) {
            C3987gv.m4789b(th4, "AuthTaskDownload", DAttrConstant.VIEW_EVENT_FINISH);
            return;
        }
        C3987gv.m4789b(th, "AuthTaskDownload", "onFinish()");
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onException(Throwable th) {
        try {
            RandomAccessFile randomAccessFile = this.f7947c;
            if (randomAccessFile == null) {
                return;
            }
            randomAccessFile.close();
        } catch (Throwable th2) {
            C3987gv.m4789b(th2, "AuthTaskDownload", "onException()");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.u$c */
    /* JADX INFO: compiled from: AuthTaskDownload.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f7957a;

        /* JADX INFO: renamed from: b */
        public String f7958b;

        public c(String str, String str2) {
            this.f7957a = str;
            this.f7958b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m5595a() {
            return this.f7957a;
        }

        /* JADX INFO: renamed from: b */
        public final String m5596b() {
            return this.f7958b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m5597c() {
            return (TextUtils.isEmpty(this.f7957a) || TextUtils.isEmpty(this.f7958b)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.u$a */
    /* JADX INFO: compiled from: AuthTaskDownload.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f7950a;

        /* JADX INFO: renamed from: b */
        public String f7951b;

        /* JADX INFO: renamed from: c */
        public String f7952c;

        /* JADX INFO: renamed from: d */
        public String f7953d;

        /* JADX INFO: renamed from: e */
        public String f7954e;

        /* JADX INFO: renamed from: f */
        public c f7955f;

        public a(String str, String str2, String str3, String str4) {
            this.f7950a = str;
            this.f7951b = str2;
            this.f7952c = str3;
            this.f7953d = str4 + ".tmp";
            this.f7954e = str4;
        }

        /* JADX INFO: renamed from: a */
        public final String m5589a() {
            return this.f7950a;
        }

        /* JADX INFO: renamed from: b */
        public final String m5591b() {
            return this.f7951b;
        }

        /* JADX INFO: renamed from: c */
        public final String m5592c() {
            return this.f7953d;
        }

        /* JADX INFO: renamed from: d */
        public final String m5593d() {
            return this.f7954e;
        }

        /* JADX INFO: renamed from: a */
        public final void m5590a(c cVar) {
            this.f7955f = cVar;
        }

        /* JADX INFO: renamed from: e */
        public final c m5594e() {
            return this.f7955f;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.u$d */
    /* JADX INFO: compiled from: AuthTaskDownload.java */
    public static class d extends a {
        public d(String str, String str2, String str3, String str4) {
            super(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: a */
        public final void m5598a(String str, String str2) {
            m5590a(new c(str, str2));
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.u$b */
    /* JADX INFO: compiled from: AuthTaskDownload.java */
    public static class b extends AbstractC3887db {

        /* JADX INFO: renamed from: a */
        public final a f7956a;

        @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getParams() {
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getRequestHead() {
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final boolean isSupportIPV6() {
            return false;
        }

        public b(a aVar) {
            this.f7956a = aVar;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            a aVar = this.f7956a;
            if (aVar != null) {
                return aVar.m5589a();
            }
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getIPV6URL() {
            return getURL();
        }
    }
}
