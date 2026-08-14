package com.kwad.components.core.p1001j;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.j.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13763c {
    private Object aaW;
    private AdTemplate aaX;

    /* JADX INFO: renamed from: q */
    public static List<AdTemplate> m63952q(List<C13763c> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<C13763c> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getAdTemplate());
        }
        return arrayList;
    }

    public C13763c(@NonNull AdTemplate adTemplate, int i) {
        this.aaW = null;
        try {
            this.aaW = new C13762b(adTemplate, i);
        } catch (Throwable unused) {
            this.aaX = adTemplate;
        }
    }

    public final Object getHost() {
        return this.aaW;
    }

    public final AdTemplate getAdTemplate() {
        AdTemplate adTemplate;
        Object obj = this.aaW;
        if (obj != null) {
            try {
                adTemplate = ((C13762b) obj).getAdTemplate();
            } catch (Exception unused) {
                adTemplate = null;
            }
        } else {
            adTemplate = null;
        }
        return adTemplate == null ? this.aaX : adTemplate;
    }
}
