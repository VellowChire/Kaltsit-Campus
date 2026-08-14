package com.smartdigimkt.p1320e5;

import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.e5.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C17810l extends AbstractC17622c {
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        if (c17620a.f65320a == null || TextUtils.isEmpty(c17620a.f65324e)) {
            c17620a.m76588a(AbstractC17996b.m77003a("10001", "The context or placementId can not be empty."));
            return false;
        }
        if (!C19229g.m78213f().f70869d) {
            c17620a.m76588a(AbstractC17996b.m77003a("10002", ""));
            return false;
        }
        if (!TextUtils.isEmpty(C19229g.m78213f().m78214a()) && !TextUtils.isEmpty(C19229g.m78213f().m78222b())) {
            return true;
        }
        c17620a.m76588a(AbstractC17996b.m77003a(ErrorCode.appIdError, ""));
        return false;
    }
}
