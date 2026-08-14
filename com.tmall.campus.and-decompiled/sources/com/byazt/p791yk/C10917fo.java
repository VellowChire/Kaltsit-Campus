package com.byazt.p791yk;

import android.content.Context;
import android.os.Looper;
import com.byazt.p312cu.InterfaceC7428a;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7882y;
import com.byazt.p483kk.C8653i;
import com.byazt.p530mv.InterfaceC8997t;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9246vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 88})
public class C10917fo implements InterfaceC7874dt {
    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: dt */
    public boolean mo34762dt() {
        return true;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: fo */
    public int mo34763fo() {
        return 2;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: h */
    public boolean mo34765h() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: ju */
    public boolean mo34767ju() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: l */
    public InterfaceC7882y mo34768l() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: mj */
    public InterfaceC7428a mo34770mj() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: t */
    public boolean mo34771t() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public InterfaceC7873a mo34772vf(JSONObject jSONObject) {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public void mo34774vf(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public boolean mo34775vf() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: w */
    public boolean mo34777w() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: z */
    public InterfaceC8997t mo34779z() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: a */
    public String mo34760a() {
        return "mediation_log";
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public boolean mo34776vf(Context context) {
        return C9223cp.m43491vf(context);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public String mo34773vf(String str) {
        return m53262t(str);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: a */
    public String mo34761a(String str) {
        return C9246vf.m43609vf(str, C9221a.m43480vf());
    }

    /* JADX INFO: renamed from: t */
    public static String m53262t(String str) {
        return C9246vf.m43606a(str, C9221a.m43480vf());
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: i */
    public String mo34766i() {
        return "gromore-no-webview";
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: y */
    public Executor mo34778y() {
        return C8653i.m40033w();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: g */
    public Executor mo34764g() {
        return C8653i.m40033w();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: lg */
    public Looper mo34769lg() {
        return ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIOHandler().getLooper();
    }
}
