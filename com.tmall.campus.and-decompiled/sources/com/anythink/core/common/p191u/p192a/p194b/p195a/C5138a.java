package com.anythink.core.common.p191u.p192a.p194b.p195a;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4593r;
import com.anythink.core.common.p121h.C4650bv;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p192a.p193a.C5134a;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5139a;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p197b.C5144b;
import com.anythink.core.common.p191u.p200c.C5156a;
import com.anythink.core.p215e.C5265d;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5138a extends AbstractC5142b<C4679u> {

    /* JADX INFO: renamed from: a */
    public static final String f17294a = "a";

    /* JADX INFO: renamed from: c */
    private boolean f17295c = false;

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo13970a(C4679u c4679u) {
        return C5156a.m14025a(C5265d.m15349a(), c4679u);
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean mo13972b(C4679u c4679u) {
        return c2(c4679u);
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b */
    public final boolean mo13971b() {
        return C5133a.m13904a().m13914c();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean c2(C4679u c4679u) {
        int i;
        C4650bv c4650bvM15265f;
        boolean z = true;
        if ("1004742".equals(c4679u.f13533c)) {
            return true;
        }
        if (TextUtils.isEmpty(c4679u.f13533c)) {
            return false;
        }
        if (!TextUtils.isEmpty(c4679u.f13519T)) {
            i = Integer.parseInt(c4679u.f13519T);
            String str = c4679u.f13518S;
            c4650bvM15265f = C5265d.m15349a().m15265f(c4679u.f13533c);
            if (c4650bvM15265f != null) {
                return false;
            }
            List<String> listM9498a = c4650bvM15265f.m9498a();
            List<String> listM9499b = c4650bvM15265f.m9499b();
            boolean z2 = i > 0;
            boolean z3 = !TextUtils.isEmpty(str);
            if (z2 && z3) {
                if (listM9499b == null) {
                    return false;
                }
                if (!listM9499b.contains(String.valueOf(i)) && !listM9499b.contains("0")) {
                    return false;
                }
                if (listM9498a == null || !listM9498a.contains(str)) {
                }
            } else if ((z2 || z3) && (!z2 ? listM9498a == null || !listM9498a.contains(str) : listM9499b == null || (!listM9499b.contains(String.valueOf(i)) && !listM9499b.contains("0")))) {
                z = false;
            }
            return z;
        }
        i = 0;
        String str2 = c4679u.f13518S;
        c4650bvM15265f = C5265d.m15349a().m15265f(c4679u.f13533c);
        if (c4650bvM15265f != null) {
        }
    }

    /* JADX INFO: renamed from: d, reason: avoid collision after fix types in other method */
    private static boolean d2(C4679u c4679u) {
        return C5156a.m14025a(C5265d.m15349a(), c4679u);
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: c */
    public final void mo13973c() {
        this.f17295c = false;
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final void mo13975d(C4679u c4679u) {
        if (C5133a.m13904a().m13914c()) {
            return;
        }
        c4679u.f13540j = String.valueOf(System.currentTimeMillis());
        if (C5156a.m14025a(C5265d.m15349a(), c4679u)) {
            return;
        }
        mo13974c(c4679u);
        if (c2(c4679u)) {
            this.f17295c = true;
            mo13969a();
        }
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a */
    public final void mo13969a() {
        if (C5133a.m13904a().m13914c()) {
            return;
        }
        new C5144b().m13986a(this.f17295c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13974c(C4679u c4679u) {
        if (C5133a.m13904a().m13914c()) {
            return;
        }
        try {
            C5139a c5139a = new C5139a();
            String string = c4679u.mo9112a().toString();
            c5139a.f17303e = string;
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C5134a.m13925a(C4593r.m8605a(this.f17307b)).m13932a(c5139a);
        } catch (Throwable unused) {
        }
    }
}
