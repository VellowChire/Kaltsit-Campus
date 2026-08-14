package com.byazt.p389gj;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7904w;
import com.byazt.p378fv.C7906z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gj.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 80})
public class C7983w extends AbstractC7901qa {

    /* JADX INFO: renamed from: a */
    public AbstractC7894h f34499a;

    /* JADX INFO: renamed from: dt */
    public long f34500dt;

    /* JADX INFO: renamed from: i */
    public C7906z f34501i = null;

    /* JADX INFO: renamed from: t */
    public long f34502t;

    /* JADX INFO: renamed from: vf */
    public HttpURLConnection f34503vf;

    public C7983w(HttpURLConnection httpURLConnection, AbstractC7894h abstractC7894h) {
        this.f34503vf = httpURLConnection;
        this.f34499a = abstractC7894h;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public long mo34994vf() {
        return this.f34502t;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: a */
    public long mo34989a() {
        return this.f34500dt;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: t */
    public int mo34993t() {
        try {
            return this.f34503vf.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: dt */
    public boolean mo34990dt() {
        return mo34993t() >= 200 && mo34993t() < 300;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: i */
    public String mo34991i() throws IOException {
        return this.f34503vf.getResponseMessage();
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: w */
    public AbstractC7890cz mo34997w() {
        try {
            return new C7980mj(this.f34503vf);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: mj */
    public C7904w mo34992mj() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.f34503vf.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || mo34993t() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new C7904w((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public String mo34995vf(String str) {
        return this.f34503vf.getHeaderField(str);
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: vf */
    public String mo34996vf(String str, String str2) {
        return !TextUtils.isEmpty(mo34995vf(str)) ? mo34995vf(str) : str2;
    }

    @Override // com.byazt.p378fv.AbstractC7901qa, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            mo34997w().close();
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "";
    }

    @Override // com.byazt.p378fv.AbstractC7901qa
    /* JADX INFO: renamed from: y */
    public C7906z mo34998y() {
        return this.f34501i;
    }
}
