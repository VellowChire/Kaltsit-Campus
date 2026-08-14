package com.byazt.p662ss;

import com.byazt.p326dk.C7521vf;
import com.byazt.p587pl.C9491mj;
import com.byazt.p595pw.C9528a;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ss.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 229, 73})
public class C10002i {

    /* JADX INFO: renamed from: com.byazt.ss.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo48229vf(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m48295vf(C7521vf c7521vf, vf vfVar) {
        if (c7521vf == null) {
            if (vfVar != null) {
                vfVar.mo48229vf(null);
            }
        } else {
            m48296vf(c7521vf.m32186t(), c7521vf.m32188vf(), c7521vf.m32183a(), vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m48296vf(String str, String str2, String str3, final vf vfVar) {
        JSONObject jSONObjectM45396vf = C9491mj.m45394vf().m45396vf(str2, str3);
        if (jSONObjectM45396vf == null) {
            C9528a.m45668vf(str, str2, str3, new C9528a.a() { // from class: com.byazt.ss.i.1
                @Override // com.byazt.p595pw.C9528a.a
                /* JADX INFO: renamed from: vf */
                public void mo45670vf(JSONObject jSONObject) {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo48229vf(jSONObject);
                    }
                }

                @Override // com.byazt.p595pw.C9528a.a
                /* JADX INFO: renamed from: vf */
                public void mo45669vf() {
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo48229vf(null);
                    }
                }
            });
        } else if (vfVar != null) {
            vfVar.mo48229vf(jSONObjectM45396vf);
        }
    }
}
