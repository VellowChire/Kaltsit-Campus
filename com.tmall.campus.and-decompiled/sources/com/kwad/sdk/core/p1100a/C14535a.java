package com.kwad.sdk.core.p1100a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15588bn;
import com.kwad.sdk.utils.C15636x;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14535a implements InterfaceC14542h {
    private static String sPkgId;

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14542h
    /* JADX INFO: renamed from: h */
    public final void mo67036h(@NonNull Map<String, String> map) {
        map.put("Ks-PkgId", m67033LM());
        map.put("Ks-Encoding", "2");
    }

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14542h
    /* JADX INFO: renamed from: ax */
    public final String mo67035ax(String str) throws Throwable {
        try {
            String strM71441fU = C15636x.m71441fU(0);
            return new String(C14537c.m67038LN().encode(C14536b.encrypt(strM71441fU.getBytes("UTF-8"), C14536b.compress(str.getBytes()))), "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14542h
    public final String getResponseData(String str) {
        try {
            return new String(C14536b.decompress(C14536b.decrypt(C15636x.m71441fU(0), C14537c.m67040LP().decode(str.getBytes()))), "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // com.kwad.sdk.core.p1100a.InterfaceC14542h
    /* JADX INFO: renamed from: a */
    public final void mo67034a(String str, Map<String, String> map, String str2) {
        C14540f.m67047a(str, map, str2);
    }

    /* JADX INFO: renamed from: LM */
    private static String m67033LM() {
        if (!TextUtils.isEmpty(sPkgId)) {
            return sPkgId;
        }
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return "";
        }
        String str = context.getPackageName() + C15588bn.getSignMd5Str(context);
        sPkgId = str;
        return str;
    }
}
