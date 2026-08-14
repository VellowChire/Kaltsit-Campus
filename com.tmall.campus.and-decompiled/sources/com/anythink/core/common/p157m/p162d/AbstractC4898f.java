package com.anythink.core.common.p157m.p162d;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.p160b.C4876h;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4898f {

    /* JADX INFO: renamed from: d */
    public static final int f15071d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f15072e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f15073f = 6;

    /* JADX INFO: renamed from: g */
    public static final int f15074g = 10;

    /* JADX INFO: renamed from: h */
    public static final int f15075h = 9;

    /* JADX INFO: renamed from: i */
    public static final int f15076i = 2;

    /* JADX INFO: renamed from: j */
    public static final int f15077j = 3;

    /* JADX INFO: renamed from: k */
    public static final int f15078k = 4;

    /* JADX INFO: renamed from: l */
    protected int f15079l;

    /* JADX INFO: renamed from: m */
    protected String f15080m;

    /* JADX INFO: renamed from: com.anythink.core.common.m.d.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo11755a(Object obj);

        /* JADX INFO: renamed from: a */
        void mo11756a(Throwable th);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo11732a();

    /* JADX INFO: renamed from: b */
    public abstract int mo11733b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo11734c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo11735d();

    /* JADX INFO: renamed from: e */
    public void mo11736e() {
    }

    /* JADX INFO: renamed from: f */
    public int mo11737f() {
        return 0;
    }

    /* JADX INFO: renamed from: a_ */
    public C4876h mo11754a_() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            return new C4876h(c5263bM15374b.m15286y(), c5263bM15374b.m15287z());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m11760a(int i, String str) {
        this.f15079l = i;
        this.f15080m = str;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m11759a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(SymbolExpUtil.CHARSET_UTF8));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: h */
    public final JSONObject m11762h() {
        return C4902f.m11770a(mo11737f());
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m11763i() {
        return C4902f.m11776b(mo11737f());
    }

    /* JADX INFO: renamed from: a */
    public final void m11761a(a aVar) {
        C4899g.m11764a().m11765a(this, aVar);
    }
}
