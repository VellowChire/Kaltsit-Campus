package com.byazt.p610qo;

import android.util.SparseArray;
import com.byazt.p634rp.InterfaceC9820pw;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.y */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9629y implements InterfaceC9820pw, Function {
    public static final int STATE_KEY_BOOST = 0;

    /* JADX INFO: renamed from: vf */
    public volatile int[] f43252vf = new int[1];

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            return Integer.valueOf(getState(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue()));
        }
        if (iIntValue == 2) {
            setState(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue(), ((Boolean) sparseArray.get(3)).booleanValue());
            return null;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return null;
            }
            resetSize(((Integer) sparseArray.get(1)).intValue());
            return null;
        }
        return Boolean.valueOf(assertAndSetState(((Integer) sparseArray.get(1)).intValue(), ((Integer) sparseArray.get(2)).intValue(), ((Boolean) sparseArray.get(3)).booleanValue()));
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public synchronized int getState(int i, int i2) {
        if (i < this.f43252vf.length) {
            return this.f43252vf[i] & i2;
        }
        resetSize(i + 1);
        return 0;
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public synchronized void setState(int i, int i2, boolean z) {
        try {
            if (i >= this.f43252vf.length) {
                resetSize(i + 1);
            }
            if (z) {
                int[] iArr = this.f43252vf;
                iArr[i] = i2 | iArr[i];
            } else {
                int[] iArr2 = this.f43252vf;
                iArr2[i] = (~i2) & iArr2[i];
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public synchronized boolean assertAndSetState(int i, int i2, boolean z) {
        try {
            if (i >= this.f43252vf.length) {
                resetSize(i + 1);
            }
            if (((this.f43252vf[i] & i2) == i2) == z) {
                return true;
            }
            if (z) {
                int[] iArr = this.f43252vf;
                iArr[i] = i2 | iArr[i];
            } else {
                int[] iArr2 = this.f43252vf;
                iArr2[i] = (~i2) & iArr2[i];
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9820pw
    public void resetSize(int i) {
        if (i < this.f43252vf.length) {
            return;
        }
        int[] iArr = new int[i];
        System.arraycopy(this.f43252vf, 0, iArr, 0, this.f43252vf.length);
        this.f43252vf = iArr;
    }
}
