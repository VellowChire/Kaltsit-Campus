package com.byazt.p340e;

import android.app.Notification;
import android.os.RemoteException;
import com.byazt.p356et.C7700mj;
import com.byazt.p356et.C7703w;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.InterfaceC9008g;
import com.byazt.p532mx.InterfaceC9012ju;
import com.byazt.p535n.InterfaceC9049fj;
import com.byazt.p535n.InterfaceC9051g;
import com.byazt.p535n.InterfaceC9052gn;
import com.byazt.p535n.InterfaceC9060mj;
import com.byazt.p535n.InterfaceC9065pw;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.InterfaceC9880vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.e.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 3})
public class BinderC7602ju extends InterfaceC9008g.vf {

    /* JADX INFO: renamed from: vf */
    public static final String f32393vf = "ju";

    /* JADX INFO: renamed from: a */
    public final InterfaceC9012ju f32394a = new C7606qa(true);

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32831vf(InterfaceC9880vf interfaceC9880vf) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32846a(C7700mj.m33388vf(interfaceC9880vf));
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32817vf(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32876vf(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32828vf(int i, boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32887vf(i, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public boolean mo32790a(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32849a(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: t */
    public void mo32810t(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32868t(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: dt */
    public void mo32794dt(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32853dt(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32816vf() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32875vf();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: i */
    public long mo32800i(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return 0L;
        }
        return interfaceC9012ju.mo32857i(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: w */
    public int mo32835w(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return 0;
        }
        return interfaceC9012ju.mo32895w(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: mj */
    public boolean mo32807mj(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32865mj(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32837y(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32897y(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32815vf(String str) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32874vf(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: g */
    public List<C9876a> mo32798g(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32855g(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public int mo32814vf(String str, String str2) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return 0;
        }
        return interfaceC9012ju.mo32873vf(str, str2);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32783a(String str, String str2) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32840a(str, str2);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32785a(String str) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32841a(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32809t(String str) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32867t(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32793dt(String str) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32858i(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32784a() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32851dt();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32832vf(List<String> list) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32892vf(list);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public void mo32789a(List<String> list) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju != null) {
            interfaceC9012ju.mo32847a(list);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public void mo32788a(int i, boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32844a(i, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: t */
    public void mo32811t(int i, boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32844a(i, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: fo */
    public void mo32797fo(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32854fo(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32822vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32842a(i, i2, C7700mj.m33362vf(interfaceC9051g), C7703w.m33495i(i3), z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public void mo32786a(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32881vf(i, i2, C7700mj.m33362vf(interfaceC9051g), C7703w.m33495i(i3), z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32823vf(int i, int i2, InterfaceC9051g interfaceC9051g, int i3, boolean z, boolean z2) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32882vf(i, i2, C7700mj.m33362vf(interfaceC9051g), C7703w.m33495i(i3), z, z2);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public boolean mo32834vf(DownloadInfo downloadInfo) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32894vf(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32825vf(int i, Notification notification) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32884vf(i, notification);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32833vf(boolean z) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32893vf(true, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: w */
    public boolean mo32836w() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32848a();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32824vf(int i, long j) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32883vf(i, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: t */
    public boolean mo32812t() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32870t();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: i */
    public List<DownloadInfo> mo32801i(String str) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return interfaceC9012ju.mo32852dt(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: z */
    public boolean mo32838z(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32862l(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: l */
    public void mo32805l(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32899z(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: dt */
    public boolean mo32796dt() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32859i();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: dt */
    public void mo32795dt(int i, boolean z) throws RemoteException {
        C9006dt.m42128vf().m42135a(i, z);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: ju */
    public int mo32804ju(int i) throws RemoteException {
        return C9006dt.m42128vf().m42130a(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32830vf(C9876a c9876a) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32891vf(c9876a);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public boolean mo32791a(DownloadInfo downloadInfo) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32871t(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: h */
    public boolean mo32799h(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32856h(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: lg */
    public void mo32806lg(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32863lg(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32821vf(int i, int i2, long j) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32880vf(i, i2, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32820vf(int i, int i2, int i3, long j) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32879vf(i, i2, i3, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32819vf(int i, int i2, int i3, int i4) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32878vf(i, i2, i3, i4);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: qa */
    public boolean mo32808qa(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return false;
        }
        return interfaceC9012ju.mo32866qa(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: i */
    public void mo32802i() throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32896w();
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32827vf(int i, List<C9876a> list) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32843a(i, list);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: a */
    public void mo32787a(int i, List<C9876a> list) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32886vf(i, list);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32829vf(InterfaceC9049fj interfaceC9049fj) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32889vf(C7700mj.m33381vf(interfaceC9049fj));
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32818vf(int i, int i2) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32877vf(i, i2);
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: cz */
    public InterfaceC9065pw mo32792cz(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return C7700mj.m33382vf(interfaceC9012ju.mo32850cz(i));
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: jq */
    public InterfaceC9052gn mo32803jq(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return C7700mj.m33370vf(interfaceC9012ju.mo32860jq(i));
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: vf */
    public void mo32826vf(int i, InterfaceC9065pw interfaceC9065pw) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return;
        }
        interfaceC9012ju.mo32885vf(i, C7700mj.m33386vf(interfaceC9065pw));
    }

    @Override // com.byazt.p532mx.InterfaceC9008g
    /* JADX INFO: renamed from: tn */
    public InterfaceC9060mj mo32813tn(int i) throws RemoteException {
        InterfaceC9012ju interfaceC9012ju = this.f32394a;
        if (interfaceC9012ju == null) {
            return null;
        }
        return C7700mj.m33377vf(interfaceC9012ju.mo32872tn(i));
    }
}
