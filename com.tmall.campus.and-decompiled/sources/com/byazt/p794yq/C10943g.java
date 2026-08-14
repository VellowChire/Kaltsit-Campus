package com.byazt.p794yq;

import android.content.Context;
import android.os.Looper;
import com.byazt.p312cu.InterfaceC7428a;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7882y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p530mv.InterfaceC8997t;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p616qu.C9669vf;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10182i;
import com.byazt.p763xd.C10666g;
import com.byazt.yly.C10935a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yq.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10943g implements InterfaceC7874dt {
    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: fo */
    public int mo34763fo() {
        return 0;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: ju */
    public boolean mo34767ju() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public boolean mo34775vf() {
        return false;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: w */
    public boolean mo34777w() {
        return true;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: z */
    public InterfaceC8997t mo34779z() {
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: h */
    public boolean mo34765h() {
        return C9390c.m44357a().m52364r();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: lg */
    public Looper mo34769lg() {
        return ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIOHandler().getLooper();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: a */
    public String mo34760a() {
        return "csj_";
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public InterfaceC7873a mo34772vf(JSONObject jSONObject) {
        try {
            jSONObject.put("is_new", true);
            jSONObject.put("sdk_session_id", C10940a.f49818vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C9669vf c9669vf = new C9669vf(UUID.randomUUID().toString(), C10935a.m53374a().m53397vf("new_adlog_monitor").m53378a(jSONObject.toString()).mo53398vf());
        c9669vf.m46214t((byte) 0);
        c9669vf.mo34741a((byte) 2);
        c9669vf.mo34753vf((byte) 1);
        return c9669vf;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: dt */
    public boolean mo34762dt() {
        return C10666g.m52113vf();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public boolean mo34776vf(Context context) {
        return C8816jq.m41021vf(context);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: i */
    public String mo34766i() {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: mj */
    public InterfaceC7428a mo34770mj() {
        return new C10942fo(C9530i.m45672vf().m45673a().m53994t());
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: qa, reason: merged with bridge method [inline-methods] */
    public ExecutorService mo34778y() {
        return C10182i.m49718a();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: g */
    public Executor mo34764g() {
        return C10182i.m49726vf();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public String mo34773vf(String str) {
        return C8831vf.m41161t(str);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: a */
    public String mo34761a(String str) {
        return C8831vf.m41160a(str);
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: t */
    public boolean mo34771t() {
        return C9390c.m44357a().m52374s();
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: l */
    public InterfaceC7882y mo34768l() {
        return C10950vf.f50040vf;
    }

    @Override // com.byazt.p376ft.InterfaceC7874dt
    /* JADX INFO: renamed from: vf */
    public void mo34774vf(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean zM52251ef = C9390c.m44357a().m52251ef();
        if (jSONObject2 != null && jSONObject2.optInt("success") == 1 && zM52251ef) {
            return;
        }
        C8567dt.m39514vf(jSONObject, jSONObject2);
    }
}
