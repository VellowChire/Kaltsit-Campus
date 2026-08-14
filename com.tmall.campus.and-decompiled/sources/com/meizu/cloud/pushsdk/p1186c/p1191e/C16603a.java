package com.meizu.cloud.pushsdk.p1186c.p1191e;

import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16584b;
import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16591c;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16593e;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16597i;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1194h.C16624b;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16603a {

    /* JADX INFO: renamed from: a */
    public static String f61818a;

    /* JADX INFO: renamed from: a */
    public static C16599k m72692a(C16584b c16584b) throws C16588a {
        try {
            C16597i.a aVarM72654a = new C16597i.a().m72654a(c16584b.m72468e());
            m72693a(aVarM72654a, c16584b);
            int iM72467d = c16584b.m72467d();
            if (iM72467d == 0) {
                aVarM72654a = aVarM72654a.m72650a();
            } else if (iM72467d == 1) {
                aVarM72654a = aVarM72654a.m72653a(c16584b.m72476m());
            } else if (iM72467d == 2) {
                aVarM72654a = aVarM72654a.m72659c(c16584b.m72476m());
            } else if (iM72467d == 3) {
                aVarM72654a = aVarM72654a.m72658b(c16584b.m72476m());
            } else if (iM72467d == 4) {
                aVarM72654a = aVarM72654a.m72657b();
            } else if (iM72467d == 5) {
                aVarM72654a = aVarM72654a.m72661d(c16584b.m72476m());
            }
            C16597i c16597iM72660c = aVarM72654a.m72660c();
            c16584b.m72463a(new C16593e());
            return c16584b.m72475l().mo72553a(c16597iM72660c);
        } catch (IOException e) {
            throw new C16588a(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m72693a(C16597i.a aVar, C16584b c16584b) {
        String strM72471h;
        C16591c c16591cM72478o;
        if (c16584b.m72471h() == null) {
            String str = f61818a;
            if (str != null) {
                c16584b.m72464a(str);
                strM72471h = f61818a;
            }
            c16591cM72478o = c16584b.m72478o();
            if (c16591cM72478o == null) {
                aVar.m72651a(c16591cM72478o);
                if (c16584b.m72471h() == null || c16591cM72478o.m72567b().contains(RequestParamsUtils.USER_AGENT_KEY)) {
                    return;
                }
                aVar.m72656a(RequestParamsUtils.USER_AGENT_KEY, c16584b.m72471h());
                return;
            }
            return;
        }
        strM72471h = c16584b.m72471h();
        aVar.m72656a(RequestParamsUtils.USER_AGENT_KEY, strM72471h);
        c16591cM72478o = c16584b.m72478o();
        if (c16591cM72478o == null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static C16599k m72694b(C16584b c16584b) throws C16588a {
        try {
            C16597i.a aVarM72654a = new C16597i.a().m72654a(c16584b.m72468e());
            m72693a(aVarM72654a, c16584b);
            C16597i c16597iM72660c = aVarM72654a.m72650a().m72660c();
            c16584b.m72463a(new C16593e());
            C16599k c16599kMo72553a = c16584b.m72475l().mo72553a(c16597iM72660c);
            C16624b.m72780a(c16599kMo72553a, c16584b.m72473j(), c16584b.m72474k());
            return c16599kMo72553a;
        } catch (IOException e) {
            try {
                File file = new File(c16584b.m72473j() + File.separator + c16584b.m72474k());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            throw new C16588a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C16599k m72695c(C16584b c16584b) throws C16588a {
        try {
            C16597i.a aVarM72654a = new C16597i.a().m72654a(c16584b.m72468e());
            m72693a(aVarM72654a, c16584b);
            C16597i c16597iM72660c = aVarM72654a.m72653a(new C16604b(c16584b.m72477n(), c16584b.m72472i())).m72660c();
            c16584b.m72463a(new C16593e());
            return c16584b.m72475l().mo72553a(c16597iM72660c);
        } catch (IOException e) {
            throw new C16588a(e);
        }
    }
}
