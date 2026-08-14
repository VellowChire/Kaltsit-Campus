package com.byazt.p738we;

import com.byazt.p434ig.C8321vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.we.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 71})
public class C10420dt implements InterfaceC10428vf {
    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        c10127aMo50934vf.m49355cz().m49428vf(0);
        int iMo49217t = c10127aMo50934vf.m49378p().mo49217t();
        List<C9711fo> list = c10127aMo50934vf.m49381qa().m46664yz().get(0);
        JSONObject jSONObject = new JSONObject();
        String strM38189vf = C8321vf.m38172vf().m38189vf(c10127aMo50934vf.m49360e(), c10127aMo50934vf.getContext(), c10127aMo50934vf.m49378p(), list, c10127aMo50934vf.m49381qa(), iMo49217t, !c10127aMo50934vf.m49408ww(), jSONObject);
        C10923w.m53314vf(c10127aMo50934vf.m49378p(), jSONObject);
        c10127aMo50934vf.m49403vf(strM38189vf);
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
