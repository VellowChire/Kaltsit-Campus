package com.byazt.p734w;

import androidx.annotation.NonNull;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.C9878i;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.w.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10390l implements InterfaceC10388i {

    /* JADX INFO: renamed from: a */
    public final C9878i f47199a;

    /* JADX INFO: renamed from: t */
    public final InterfaceC10388i f47200t;

    /* JADX INFO: renamed from: vf */
    public final C10386g f47201vf;

    public C10390l(DownloadInfo downloadInfo, C10382a c10382a, C10386g c10386g) throws BaseException {
        this.f47201vf = c10386g;
        this.f47199a = m50714vf(downloadInfo, c10386g);
        this.f47200t = new C10397y(c10382a, this);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC10388i m50719vf() {
        return this.f47200t;
    }

    @Override // com.byazt.p734w.InterfaceC10388i
    /* JADX INFO: renamed from: a */
    public void mo50635a(@NonNull C10395vf c10395vf) throws IOException {
        this.f47199a.m47634vf(c10395vf.f47224vf, 0, c10395vf.f47223t);
        this.f47201vf.m50651a(c10395vf.f47223t);
    }

    /* JADX INFO: renamed from: a */
    public void m50715a() throws IOException {
        this.f47199a.m47629a();
    }

    /* JADX INFO: renamed from: t */
    public void m50718t() throws IOException {
        this.f47199a.m47631t();
    }

    /* JADX INFO: renamed from: dt */
    public void m50716dt() {
        C7703w.m33547vf(this.f47199a);
    }

    /* JADX INFO: renamed from: i */
    public C10386g m50717i() {
        return this.f47201vf;
    }

    /* JADX INFO: renamed from: vf */
    private C9878i m50714vf(DownloadInfo downloadInfo, C10386g c10386g) throws BaseException {
        C9878i c9878iM33522vf = C7703w.m33522vf(downloadInfo, downloadInfo.getTempPath(), downloadInfo.getTempName(), C8187vf.m37102vf(downloadInfo.getId()).m37116vf("flush_buffer_size_byte", -1));
        try {
            c9878iM33522vf.m47633vf(c10386g.m50656i());
            return c9878iM33522vf;
        } catch (IOException e) {
            throw new BaseException(1054, e);
        }
    }
}
