package com.anythink.core.common.p191u.p200c;

import android.text.TextUtils;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C4572e;
import com.anythink.core.common.C5066p;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p191u.C5158d;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p212d.C5245a;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.u.c.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5157b {
    /* JADX INFO: renamed from: a */
    private static C4673o m14026a(int i, AbstractC4651bw abstractC4651bw, C4652bx c4652bx, long j) {
        C4672n c4672n;
        String strM9532aO;
        C5273l c5273lM15749a;
        List<String> listM15617S;
        List<C4655c> listM7796a;
        C4605ad c4605adM9612Y;
        m14030a(i, c4652bx, false);
        if (i == 4) {
            C4605ad c4605adM9612Y2 = c4652bx != null ? c4652bx.m9612Y() : null;
            if (c4605adM9612Y2 != null) {
                C4515c.m7692a(c4605adM9612Y2, true, c4605adM9612Y2.getSortPrice(), true, false, c4652bx);
            }
            if ((abstractC4651bw instanceof C4672n) && (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a((strM9532aO = (c4672n = (C4672n) abstractC4651bw).m9532aO()))) != null && (listM15617S = c5273lM15749a.m15617S()) != null && listM15617S.size() != 0 && (listM7796a = C4520a.m7776a().m7796a(strM9532aO)) != null) {
                for (C4655c c4655c : listM7796a) {
                    if (c4655c != null && c4655c.m9856c() == 0) {
                        C4672n c4672nM9863i = c4655c.m9863i();
                        C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                        boolean zM8877r = (!C5178ai.m14351b(unitGroupInfo) || unitGroupInfo.m9612Y() == null) ? false : unitGroupInfo.m9612Y().m8877r();
                        if (listM15617S.contains(String.valueOf(unitGroupInfo.m9795n())) && !TextUtils.equals(c4672n.m10349x(), c4672nM9863i.m10349x()) && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null) {
                            C4515c.m7692a(c4605adM9612Y, false, C5201o.m14603a(c4652bx), c4672n.m10144J() == 1, zM8877r, unitGroupInfo);
                        }
                    }
                }
            }
        }
        if (i == 4) {
            if (abstractC4651bw instanceof C4672n) {
                if (c4652bx != null) {
                    C4672n c4672n2 = (C4672n) abstractC4651bw;
                    C5245a.m14956a().m14962a(c4672n2, c4652bx);
                    if (c4652bx.m9611X() && c4652bx.m9645aK() > 0.0d) {
                        c4672n2.m10262e(c4652bx.m9645aK());
                    }
                }
                C4672n c4672n3 = (C4672n) abstractC4651bw;
                if (c4672n3.m10282i() == 2) {
                    C5162v.m14189a().m14238a(abstractC4651bw.m9532aO(), c4672n3.m10177a());
                }
                C4550d.m8063a().m8068a(abstractC4651bw.m9532aO(), abstractC4651bw.m9533aP(), ((C4672n) abstractC4651bw).m10150M());
            }
            C5250b.m15010a().m15014a(abstractC4651bw, c4652bx);
        }
        if (i == 6 && (abstractC4651bw instanceof C4672n)) {
            C4550d.m8063a().m8070b(abstractC4651bw.m9532aO(), abstractC4651bw.m9533aP(), ((C4672n) abstractC4651bw).m10150M());
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        C4673o c4673o = new C4673o();
        c4673o.f13476a = i;
        c4673o.f13477b = abstractC4651bw;
        c4673o.f13478c = j > 0 ? j : System.currentTimeMillis();
        C5071q.m13335a(C4569s.m8182b().m8317g()).m13337a(i, c4673o, c5263bM15374b);
        if (4 == i && (abstractC4651bw instanceof C4672n)) {
            C5066p.m13317a();
            C5066p.m13318a((C4672n) abstractC4651bw);
        }
        return c4673o;
    }

    /* JADX INFO: renamed from: a */
    public static void m14030a(int i, C4652bx c4652bx, boolean z) {
        if (c4652bx != null) {
            int iM9795n = c4652bx.m9795n();
            if (z) {
                if (iM9795n == 79 || (iM9795n == 50 && c4652bx.m9727bo() == 1)) {
                    m14029a(i, c4652bx);
                    return;
                }
                return;
            }
            if (iM9795n == 79) {
                return;
            }
            if (iM9795n == 50 && c4652bx.m9727bo() == 1) {
                return;
            }
            m14029a(i, c4652bx);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14029a(int i, C4652bx c4652bx) {
        if (i == 13) {
            C4605ad c4605adM9612Y = c4652bx != null ? c4652bx.m9612Y() : null;
            if (c4605adM9612Y != null) {
                C4515c.m7691a(c4605adM9612Y, c4652bx, 1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14028a(int i, AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        C4672n c4672n;
        String strM9532aO;
        C5273l c5273lM15749a;
        List<String> listM15617S;
        List<C4655c> listM7796a;
        C4605ad c4605adM9612Y;
        if (i == 4) {
            C4605ad c4605adM9612Y2 = c4652bx != null ? c4652bx.m9612Y() : null;
            if (c4605adM9612Y2 != null) {
                C4515c.m7692a(c4605adM9612Y2, true, c4605adM9612Y2.getSortPrice(), true, false, c4652bx);
            }
            if (!(abstractC4651bw instanceof C4672n) || (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a((strM9532aO = (c4672n = (C4672n) abstractC4651bw).m9532aO()))) == null || (listM15617S = c5273lM15749a.m15617S()) == null || listM15617S.size() == 0 || (listM7796a = C4520a.m7776a().m7796a(strM9532aO)) == null) {
                return;
            }
            for (C4655c c4655c : listM7796a) {
                if (c4655c != null && c4655c.m9856c() == 0) {
                    C4672n c4672nM9863i = c4655c.m9863i();
                    C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                    boolean zM8877r = (!C5178ai.m14351b(unitGroupInfo) || unitGroupInfo.m9612Y() == null) ? false : unitGroupInfo.m9612Y().m8877r();
                    if (listM15617S.contains(String.valueOf(unitGroupInfo.m9795n())) && !TextUtils.equals(c4672n.m10349x(), c4672nM9863i.m10349x()) && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null) {
                        C4515c.m7692a(c4605adM9612Y, false, C5201o.m14603a(c4652bx), c4672n.m10144J() == 1, zM8877r, unitGroupInfo);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14033b(int i, AbstractC4651bw abstractC4651bw) {
        if (4 == i && (abstractC4651bw instanceof C4672n)) {
            C5066p.m13317a();
            C5066p.m13318a((C4672n) abstractC4651bw);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14027a(int i, AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            if (i == 4) {
                ((C4672n) abstractC4651bw).m10302m();
                C5125t.m13864a().m13881b(abstractC4651bw.m9532aO(), abstractC4651bw.m9533aP(), ((C4672n) abstractC4651bw).m10150M());
            } else if (i == 6) {
                ((C4672n) abstractC4651bw).m10307n();
            } else if (i == 10) {
                C4672n c4672n = (C4672n) abstractC4651bw;
                C4572e.m8371a(abstractC4651bw.m9522aE(), C4572e.f11895c, c4672n);
                if (abstractC4651bw instanceof C4672n) {
                    C5160f.m14169b(c4672n);
                }
                C5160f.m14170b(c4672n, 1);
            } else if (i == 21) {
                C4569s.m8182b().m8243U();
            }
            C5158d.m14036a().m14051a(i, (C4672n) abstractC4651bw);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14032a(C4672n c4672n, C4652bx c4652bx) {
        List<String> listM15617S;
        List<C4655c> listM7796a;
        C4605ad c4605adM9612Y;
        String strM9532aO = c4672n.m9532aO();
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(strM9532aO);
        if (c5273lM15749a == null || (listM15617S = c5273lM15749a.m15617S()) == null || listM15617S.size() == 0 || (listM7796a = C4520a.m7776a().m7796a(strM9532aO)) == null) {
            return;
        }
        for (C4655c c4655c : listM7796a) {
            if (c4655c != null && c4655c.m9856c() == 0) {
                C4672n c4672nM9863i = c4655c.m9863i();
                C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                boolean zM8877r = (!C5178ai.m14351b(unitGroupInfo) || unitGroupInfo.m9612Y() == null) ? false : unitGroupInfo.m9612Y().m8877r();
                if (listM15617S.contains(String.valueOf(unitGroupInfo.m9795n())) && !TextUtils.equals(c4672n.m10349x(), c4672nM9863i.m10349x()) && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null) {
                    C4515c.m7692a(c4605adM9612Y, false, C5201o.m14603a(c4652bx), c4672n.m10144J() == 1, zM8877r, unitGroupInfo);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14034b(int i, AbstractC4651bw abstractC4651bw, C4652bx c4652bx) {
        if (i == 4) {
            if (abstractC4651bw instanceof C4672n) {
                if (c4652bx != null) {
                    C4672n c4672n = (C4672n) abstractC4651bw;
                    C5245a.m14956a().m14962a(c4672n, c4652bx);
                    if (c4652bx.m9611X() && c4652bx.m9645aK() > 0.0d) {
                        c4672n.m10262e(c4652bx.m9645aK());
                    }
                }
                C4672n c4672n2 = (C4672n) abstractC4651bw;
                if (c4672n2.m10282i() == 2) {
                    C5162v.m14189a().m14238a(abstractC4651bw.m9532aO(), c4672n2.m10177a());
                }
                C4550d.m8063a().m8068a(abstractC4651bw.m9532aO(), abstractC4651bw.m9533aP(), ((C4672n) abstractC4651bw).m10150M());
            }
            C5250b.m15010a().m15014a(abstractC4651bw, c4652bx);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14031a(AbstractC4651bw abstractC4651bw) {
        if (abstractC4651bw instanceof C4672n) {
            C5160f.m14169b((C4672n) abstractC4651bw);
        }
    }
}
