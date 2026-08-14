package com.byazt.p685tt;

import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p299cf.InterfaceC7336a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p315cx.C7453l;
import com.byazt.p354eq.C7680i;
import com.byazt.p354eq.C7686vf;
import com.byazt.p354eq.C7687w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xzp.InterfaceC10869t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.tt.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO, 63})
public class C10152a implements InterfaceC10869t {

    /* JADX INFO: renamed from: vf */
    public C7453l f45889vf;

    public C10152a(C7453l c7453l) {
        this.f45889vf = c7453l;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: vf */
    public boolean mo27497vf() {
        C7453l c7453l = this.f45889vf;
        if (c7453l != null) {
            return c7453l.m31451td();
        }
        return false;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7337dt> mo27492a() {
        List<C7299a> listM31395fo;
        ArrayList arrayList = new ArrayList();
        C7453l c7453l = this.f45889vf;
        if (c7453l != null && (listM31395fo = c7453l.m31395fo()) != null) {
            for (C7299a c7299a : listM31395fo) {
                if (c7299a != null) {
                    arrayList.add(new C7686vf(c7299a));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: t */
    public List<InterfaceC7336a> mo27496t() {
        List<C7302t> listM31415z;
        ArrayList arrayList = new ArrayList();
        C7453l c7453l = this.f45889vf;
        if (c7453l != null && (listM31415z = c7453l.m31415z()) != null) {
            for (C7302t c7302t : listM31415z) {
                if (c7302t != null) {
                    arrayList.add(new C7687w(c7302t));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: dt */
    public InterfaceC7336a mo27493dt() {
        C7453l c7453l = this.f45889vf;
        if (c7453l != null) {
            return new C7687w(c7453l.m31401lg());
        }
        return new C7680i();
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: i */
    public List<InterfaceC7336a> mo27494i() {
        List<C7302t> listM31400l;
        ArrayList arrayList = new ArrayList();
        C7453l c7453l = this.f45889vf;
        if (c7453l != null && (listM31400l = c7453l.m31400l()) != null) {
            for (C7302t c7302t : listM31400l) {
                if (c7302t != null) {
                    arrayList.add(new C7687w(c7302t));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: w */
    public InterfaceC7336a mo27498w() {
        C7453l c7453l = this.f45889vf;
        if (c7453l != null) {
            return new C7687w(c7453l.mo31394f_());
        }
        return new C7680i();
    }

    @Override // com.byazt.xzp.InterfaceC10869t
    /* JADX INFO: renamed from: mj */
    public void mo27495mj() {
        C7453l c7453l = this.f45889vf;
        if (c7453l != null) {
            c7453l.mo31404t();
        }
    }
}
