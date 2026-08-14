package com.smartdigimkt.p1410t2;

import com.smartdigimkt.p1403s2.AbstractC18839a;
import com.smartdigimkt.p1439y1.C19221d;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.t2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18960d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f70033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18962f f70034b;

    public RunnableC18960d(AbstractC18962f abstractC18962f, Object obj) {
        this.f70034b = abstractC18962f;
        this.f70033a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19221d c19221d = this.f70034b.f70046b;
        if (c19221d == null || c19221d.f70819h == null) {
            AbstractC18839a.m77586a(this.f70033a, "videoComponent empty");
            return;
        }
        long jM78198a = c19221d.m78198a();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", jM78198a);
            AbstractC18839a.m77587a(this.f70033a, jSONObject);
        } catch (Throwable th) {
            AbstractC18962f abstractC18962f = this.f70034b;
            Object obj = this.f70033a;
            abstractC18962f.getClass();
            AbstractC18962f.m77880a(obj, "playerViewGetProgress", th);
        }
    }
}
