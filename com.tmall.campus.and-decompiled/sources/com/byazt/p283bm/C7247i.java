package com.byazt.p283bm;

import android.content.Context;
import com.byazt.p269ax.InterfaceC7056vf;
import com.byazt.p357ew.InterfaceC7717vf;
import com.byazt.p373fp.InterfaceC7865dt;
import com.byazt.p537nb.C9086a;
import com.byazt.p537nb.C9090dt;
import com.byazt.p537nb.InterfaceC9102t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11085dt;
import com.byazt.p815zl.C11086fo;
import com.byazt.p815zl.C11089i;
import com.byazt.p815zl.C11094vf;
import com.byazt.p815zl.InterfaceC11093t;
import com.byazt.p815zl.InterfaceC11096y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.bm.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPT_SUB_FIRST_LOAD_TIME, 73})
public class C7247i {

    /* JADX INFO: renamed from: vf */
    public static volatile C7247i f30413vf;

    /* JADX INFO: renamed from: a */
    public List<C9086a> f30414a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7249vf f30415dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC7717vf f30416i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC7056vf f30417mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC9102t f30418t;

    /* JADX INFO: renamed from: w */
    public InterfaceC7865dt f30419w;

    /* JADX INFO: renamed from: vf */
    public static C7247i m29957vf() {
        if (f30413vf == null) {
            synchronized (C7247i.class) {
                try {
                    if (f30413vf == null) {
                        f30413vf = new C7247i();
                    }
                } finally {
                }
            }
        }
        return f30413vf;
    }

    private C7247i() {
    }

    /* JADX INFO: renamed from: vf */
    public void m29963vf(Context context, InterfaceC9102t interfaceC9102t, InterfaceC7249vf interfaceC7249vf) {
        this.f30418t = interfaceC9102t;
        this.f30415dt = interfaceC7249vf;
        m29958w();
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7249vf m29959a() {
        return this.f30415dt;
    }

    /* JADX INFO: renamed from: w */
    private void m29958w() {
        ArrayList arrayList = new ArrayList();
        this.f30414a = arrayList;
        InterfaceC9102t interfaceC9102t = this.f30418t;
        if (interfaceC9102t != null) {
            arrayList.addAll(interfaceC9102t.mo42693vf());
        }
        C9090dt.m42606vf(this.f30414a);
    }

    /* JADX INFO: renamed from: vf */
    public void m29965vf(InterfaceC7717vf interfaceC7717vf) {
        this.f30416i = interfaceC7717vf;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC7717vf m29962t() {
        return this.f30416i;
    }

    /* JADX INFO: renamed from: vf */
    public void m29968vf(InterfaceC11096y interfaceC11096y) {
        ArrayList arrayList = new ArrayList(new C11094vf().mo45390vf());
        if (interfaceC11096y != null) {
            arrayList.addAll(interfaceC11096y.mo45390vf());
        }
        C11086fo.m54098vf(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public void m29967vf(InterfaceC11093t interfaceC11093t) {
        ArrayList arrayList = new ArrayList(new C11089i().mo45392vf());
        if (interfaceC11093t != null) {
            arrayList.addAll(interfaceC11093t.mo45392vf());
        }
        C11085dt.m54096vf(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public void m29966vf(InterfaceC7865dt interfaceC7865dt) {
        this.f30419w = interfaceC7865dt;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC7865dt m29960dt() {
        return this.f30419w;
    }

    /* JADX INFO: renamed from: vf */
    public void m29964vf(InterfaceC7056vf interfaceC7056vf) {
        this.f30417mj = interfaceC7056vf;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC7056vf m29961i() {
        return this.f30417mj;
    }
}
