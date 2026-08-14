package com.smartdigimkt.p1381p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.p.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18422c implements InterfaceC18194a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68127a;

    public C18422c(Context context) {
        this.f68127a = context;
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77269a(String str) {
        if (AbstractC18425f.f68134d.get() == 10) {
            AbstractC18425f.m77407a(6, str);
        }
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77270a(String str, boolean z) {
        String str2 = AbstractC18425f.f68131a;
        if (!TextUtils.isEmpty(str) && !Pattern.matches("^[0-]+$", str)) {
            AbstractC18425f.m77408a(this.f68127a, str, true);
        }
        try {
            C19229g c19229gM78213f = C19229g.m78213f();
            if (TextUtils.isEmpty(c19229gM78213f.f70855A)) {
                return;
            }
            if (TextUtils.equals(str, c19229gM78213f.f70855A)) {
                c19229gM78213f.f70857C = true;
            }
            if (c19229gM78213f.f70857C && c19229gM78213f.m78231k()) {
                Log.i("sdm_context", "Update Setting Debugger's device success.");
            }
        } catch (Throwable unused) {
        }
    }
}
