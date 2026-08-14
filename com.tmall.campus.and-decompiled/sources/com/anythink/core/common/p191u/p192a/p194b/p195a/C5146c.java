package com.anythink.core.common.p191u.p192a.p194b.p195a;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4593r;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4650bv;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p192a.p193a.C5135b;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5141c;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p197b.C5145c;
import com.anythink.core.p215e.C5265d;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5146c extends AbstractC5142b<C4673o> {

    /* JADX INFO: renamed from: a */
    private final String f17335a = C5146c.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private boolean f17336c = false;

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean mo13970a(C4673o c4673o) {
        return d2(c4673o);
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean mo13972b(C4673o c4673o) {
        return c2(c4673o);
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b */
    public final boolean mo13971b() {
        return C5133a.m13904a().m13913b();
    }

    /* JADX INFO: renamed from: c, reason: avoid collision after fix types in other method */
    private static boolean c2(C4673o c4673o) {
        AbstractC4651bw abstractC4651bw = c4673o.f13477b;
        if (abstractC4651bw == null || !(abstractC4651bw instanceof C4672n)) {
            return false;
        }
        int i = c4673o.f13476a;
        C4672n c4672n = (C4672n) abstractC4651bw;
        int iM10173Y = c4672n.m10173Y();
        if (iM10173Y == 67) {
            return true;
        }
        String strM9534aQ = abstractC4651bw.m9534aQ();
        if (!TextUtils.isEmpty(c4672n.m10238ay()) || !TextUtils.isEmpty(c4672n.m10239az())) {
            return true;
        }
        C4650bv c4650bvM15201a = C5265d.m15349a().m15201a(i);
        if (c4650bvM15201a == null) {
            return false;
        }
        List<String> listM9498a = c4650bvM15201a.m9498a();
        List<String> listM9499b = c4650bvM15201a.m9499b();
        boolean z = iM10173Y > 0;
        boolean z2 = !TextUtils.isEmpty(strM9534aQ);
        if (z && z2) {
            if (listM9499b == null) {
                return false;
            }
            if ((!listM9499b.contains(String.valueOf(iM10173Y)) && !listM9499b.contains("0")) || listM9498a == null || !listM9498a.contains(strM9534aQ)) {
                return false;
            }
        } else if (z || z2) {
            if (z) {
                if (listM9499b == null) {
                    return false;
                }
                if (!listM9499b.contains(String.valueOf(iM10173Y)) && !listM9499b.contains("0")) {
                    return false;
                }
            } else if (listM9498a == null || !listM9498a.contains(strM9534aQ)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX INFO: renamed from: d, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean d2(C4673o c4673o) {
        Integer num;
        Map<String, Integer> map;
        if (C4569s.m8182b().m8225B()) {
            return true;
        }
        AbstractC4651bw abstractC4651bw = c4673o.f13477b;
        if (abstractC4651bw == null) {
            return false;
        }
        Map<String, Map<String, Integer>> mapM15240al = C5265d.m15349a().m15240al();
        if (mapM15240al == null || (map = mapM15240al.get(String.valueOf(c4673o.f13476a))) == null) {
            num = null;
        } else {
            String strM9534aQ = abstractC4651bw.m9534aQ();
            if (TextUtils.isEmpty(strM9534aQ)) {
                num = 0;
            } else {
                num = map.get(strM9534aQ);
                if (num == null) {
                }
            }
        }
        if (num != null) {
            if (num.intValue() <= 0) {
                return true;
            }
            abstractC4651bw.m9542b(c4673o.f13476a, num.intValue());
        }
        return false;
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: c */
    public final void mo13973c() {
        this.f17336c = false;
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final void mo13975d(C4673o c4673o) {
        if (C5133a.m13904a().m13913b() || d2(c4673o)) {
            return;
        }
        mo13974c(c4673o);
        if (c2(c4673o)) {
            this.f17336c = true;
            mo13969a();
        }
    }

    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: a */
    public final void mo13969a() {
        if (C5133a.m13904a().m13913b()) {
            return;
        }
        new C5145c().m13988a(this.f17336c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.anythink.core.common.p191u.p192a.p194b.p195a.AbstractC5142b
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13974c(C4673o c4673o) {
        if (C5133a.m13904a().m13913b()) {
            return;
        }
        try {
            C5141c c5141c = new C5141c();
            String string = c4673o.mo9112a().toString();
            c5141c.f17303e = string;
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C5135b.m13935a(C4593r.m8605a(this.f17307b)).m13941a(c5141c);
        } catch (Throwable unused) {
        }
    }
}
