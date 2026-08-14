package com.smartdigimkt.p1384p2;

import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1391q2.AbstractC18493a;
import com.smartdigimkt.p1391q2.C18495c;
import com.smartdigimkt.p1397r2.C18769a;
import com.smartdigimkt.p1397r2.C18772b0;
import com.smartdigimkt.p1397r2.C18778e0;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.p2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18459f {

    /* JADX INFO: renamed from: b */
    public final InterfaceC18458e f68239b;

    /* JADX INFO: renamed from: c */
    public C18495c f68240c;

    /* JADX INFO: renamed from: d */
    public C18495c f68241d;

    /* JADX INFO: renamed from: e */
    public int f68242e;

    /* JADX INFO: renamed from: h */
    public final boolean f68245h;

    /* JADX INFO: renamed from: i */
    public final C18457d f68246i = new C18457d(this);

    /* JADX INFO: renamed from: a */
    public final C18455b f68238a = new C18455b();

    /* JADX INFO: renamed from: f */
    public final ArrayList f68243f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final JSONArray f68244g = new JSONArray();

    public C18459f(C18016a c18016a, boolean z, InterfaceC18458e interfaceC18458e) {
        this.f68245h = z;
        this.f68239b = interfaceC18458e;
    }

    /* JADX INFO: renamed from: a */
    public final void m77431a(String str) {
        String str2;
        C18772b0 c18772b0;
        if (TextUtils.isEmpty(str) || !Pattern.compile("<VAST\\s.*version\\s*=\\s*\".*\"(\\s.*|)?>").matcher(str).find()) {
            this.f68239b.mo77429a(-3, "VAST schema validation error.");
            return;
        }
        try {
            this.f68244g.put(str);
        } catch (Throwable unused) {
        }
        this.f68242e++;
        try {
            C18495c c18495c = new C18495c(str);
            if (this.f68240c == null) {
                this.f68240c = c18495c;
            } else {
                this.f68241d.f68342a = c18495c;
            }
            this.f68241d = c18495c;
            ArrayList arrayList = c18495c.f68346e.f68805a;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C18778e0 c18778e0 = ((C18769a) it.next()).f68767b;
                    if (c18778e0 != null && (c18772b0 = c18778e0.f68773a) != null) {
                        str2 = c18772b0.f68769a;
                        break;
                    }
                }
                str2 = null;
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                this.f68239b.mo77430a(new AbstractC18493a[]{this.f68240c, this.f68241d}, this.f68244g);
                return;
            }
            if (this.f68242e >= 5) {
                this.f68239b.mo77429a(-2, "Wrapper limit reached, as defined by the video player. Too many Wrapper responses have been received with no InLine response.");
                this.f68242e = 0;
                return;
            }
            this.f68243f.add(str2);
            if (this.f68245h) {
                return;
            }
            C18455b c18455b = this.f68238a;
            c18455b.f68234b = this.f68246i;
            C19202e.m78157a().m78161a(new C18454a(c18455b, str2), 10);
        } catch (C18456c e) {
            Log.getStackTraceString(e);
            this.f68239b.mo77429a(-3, "AdResponseParserVast creation failed: " + e.f68236a);
        }
    }
}
