package com.byazt.p664sv;

import com.byazt.p664sv.C10056vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sv.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 120})
public class C10054mj {

    /* JADX INFO: renamed from: vf */
    public final vf f45401vf;

    /* JADX INFO: renamed from: com.byazt.sv.mj$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        C10056vf.a mo48948vf(int i, int i2, int i3, Object obj);

        /* JADX INFO: renamed from: vf */
        void mo48949vf(C10056vf.a aVar);
    }

    public C10054mj(vf vfVar) {
        this.f45401vf = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m48946vf(List<C10056vf.a> list) {
        while (true) {
            int iM48942a = m48942a(list);
            if (iM48942a == -1) {
                return;
            } else {
                m48944vf(list, iM48942a, iM48942a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48944vf(List<C10056vf.a> list, int i, int i2) {
        C10056vf.a aVar = list.get(i);
        C10056vf.a aVar2 = list.get(i2);
        int i3 = aVar2.f45464vf;
        if (i3 == 1) {
            m48943t(list, i, aVar, i2, aVar2);
        } else if (i3 == 2) {
            m48947vf(list, i, aVar, i2, aVar2);
        } else {
            if (i3 != 4) {
                return;
            }
            m48945a(list, i, aVar, i2, aVar2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48947vf(List<C10056vf.a> list, int i, C10056vf.a aVar, int i2, C10056vf.a aVar2) {
        boolean z;
        int i3 = aVar.f45461a;
        int i4 = aVar.f45462dt;
        boolean z2 = false;
        if (i3 < i4) {
            if (aVar2.f45461a == i3 && aVar2.f45462dt == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (aVar2.f45461a == i4 + 1 && aVar2.f45462dt == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = aVar2.f45461a;
        if (i4 < i5) {
            aVar2.f45461a = i5 - 1;
        } else {
            int i6 = aVar2.f45462dt;
            if (i4 < i5 + i6) {
                aVar2.f45462dt = i6 - 1;
                aVar.f45464vf = 2;
                aVar.f45462dt = 1;
                if (aVar2.f45462dt == 0) {
                    list.remove(i2);
                    this.f45401vf.mo48949vf(aVar2);
                    return;
                }
                return;
            }
        }
        int i7 = aVar.f45461a;
        int i8 = aVar2.f45461a;
        C10056vf.a aVarMo48948vf = null;
        if (i7 <= i8) {
            aVar2.f45461a = i8 + 1;
        } else {
            int i9 = aVar2.f45462dt;
            if (i7 < i8 + i9) {
                aVarMo48948vf = this.f45401vf.mo48948vf(2, i7 + 1, (i8 + i9) - i7, null);
                aVar2.f45462dt = aVar.f45461a - aVar2.f45461a;
            }
        }
        if (z2) {
            list.set(i, aVar2);
            list.remove(i2);
            this.f45401vf.mo48949vf(aVar);
            return;
        }
        if (z) {
            if (aVarMo48948vf != null) {
                int i10 = aVar.f45461a;
                if (i10 > aVarMo48948vf.f45461a) {
                    aVar.f45461a = i10 - aVarMo48948vf.f45462dt;
                }
                int i11 = aVar.f45462dt;
                if (i11 > aVarMo48948vf.f45461a) {
                    aVar.f45462dt = i11 - aVarMo48948vf.f45462dt;
                }
            }
            int i12 = aVar.f45461a;
            if (i12 > aVar2.f45461a) {
                aVar.f45461a = i12 - aVar2.f45462dt;
            }
            int i13 = aVar.f45462dt;
            if (i13 > aVar2.f45461a) {
                aVar.f45462dt = i13 - aVar2.f45462dt;
            }
        } else {
            if (aVarMo48948vf != null) {
                int i14 = aVar.f45461a;
                if (i14 >= aVarMo48948vf.f45461a) {
                    aVar.f45461a = i14 - aVarMo48948vf.f45462dt;
                }
                int i15 = aVar.f45462dt;
                if (i15 >= aVarMo48948vf.f45461a) {
                    aVar.f45462dt = i15 - aVarMo48948vf.f45462dt;
                }
            }
            int i16 = aVar.f45461a;
            if (i16 >= aVar2.f45461a) {
                aVar.f45461a = i16 - aVar2.f45462dt;
            }
            int i17 = aVar.f45462dt;
            if (i17 >= aVar2.f45461a) {
                aVar.f45462dt = i17 - aVar2.f45462dt;
            }
        }
        list.set(i, aVar2);
        if (aVar.f45461a != aVar.f45462dt) {
            list.set(i2, aVar);
        } else {
            list.remove(i2);
        }
        if (aVarMo48948vf != null) {
            list.add(i, aVarMo48948vf);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m48943t(List<C10056vf.a> list, int i, C10056vf.a aVar, int i2, C10056vf.a aVar2) {
        int i3 = aVar.f45462dt;
        int i4 = aVar2.f45461a;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = aVar.f45461a;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            aVar.f45461a = i6 + aVar2.f45462dt;
        }
        int i7 = aVar2.f45461a;
        if (i7 <= i3) {
            aVar.f45462dt = i3 + aVar2.f45462dt;
        }
        aVar2.f45461a = i7 + i5;
        list.set(i, aVar2);
        list.set(i2, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m48945a(List<C10056vf.a> list, int i, C10056vf.a aVar, int i2, C10056vf.a aVar2) {
        C10056vf.a aVarMo48948vf;
        int i3;
        int i4;
        int i5 = aVar.f45462dt;
        int i6 = aVar2.f45461a;
        C10056vf.a aVarMo48948vf2 = null;
        if (i5 < i6) {
            aVar2.f45461a = i6 - 1;
        } else {
            int i7 = aVar2.f45462dt;
            if (i5 < i6 + i7) {
                aVar2.f45462dt = i7 - 1;
                aVarMo48948vf = this.f45401vf.mo48948vf(4, aVar.f45461a, 1, aVar2.f45463t);
            }
            i3 = aVar.f45461a;
            i4 = aVar2.f45461a;
            if (i3 > i4) {
                aVar2.f45461a = i4 + 1;
            } else {
                int i8 = aVar2.f45462dt;
                if (i3 < i4 + i8) {
                    int i9 = (i4 + i8) - i3;
                    aVarMo48948vf2 = this.f45401vf.mo48948vf(4, i3 + 1, i9, aVar2.f45463t);
                    aVar2.f45462dt -= i9;
                }
            }
            list.set(i2, aVar);
            if (aVar2.f45462dt <= 0) {
                list.set(i, aVar2);
            } else {
                list.remove(i);
                this.f45401vf.mo48949vf(aVar2);
            }
            if (aVarMo48948vf != null) {
                list.add(i, aVarMo48948vf);
            }
            if (aVarMo48948vf2 == null) {
                list.add(i, aVarMo48948vf2);
                return;
            }
            return;
        }
        aVarMo48948vf = null;
        i3 = aVar.f45461a;
        i4 = aVar2.f45461a;
        if (i3 > i4) {
        }
        list.set(i2, aVar);
        if (aVar2.f45462dt <= 0) {
        }
        if (aVarMo48948vf != null) {
        }
        if (aVarMo48948vf2 == null) {
        }
    }

    /* JADX INFO: renamed from: a */
    private int m48942a(List<C10056vf.a> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f45464vf != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
