package com.smartdigimkt.p1310d2;

import android.widget.SeekBar;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.r0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17693r0 implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PicVerifyG2CV2View f65548a;

    public C17693r0(PicVerifyG2CV2View picVerifyG2CV2View) {
        this.f65548a = picVerifyG2CV2View;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (!z) {
            this.f65548a.f69726h.move(i);
            if (i == 100) {
                this.f65548a.f69726h.loose();
                return;
            }
            return;
        }
        PicVerifyG2CV2View picVerifyG2CV2View = this.f65548a;
        if (picVerifyG2CV2View.f69730l) {
            picVerifyG2CV2View.f69730l = false;
            if (i > 30) {
                picVerifyG2CV2View.f69729k = false;
            } else {
                picVerifyG2CV2View.f69729k = true;
            }
        }
        if (!picVerifyG2CV2View.f69729k) {
            seekBar.setProgress(0);
        } else if (i > 30) {
            PicVerifyG2CV2View.m77827a(picVerifyG2CV2View, i);
        } else {
            picVerifyG2CV2View.f69726h.move(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        PicVerifyG2CV2View picVerifyG2CV2View = this.f65548a;
        picVerifyG2CV2View.f69730l = true;
        PicVerifyG2CV2View.m77828b(picVerifyG2CV2View);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        PicVerifyG2CV2View picVerifyG2CV2View = this.f65548a;
        if (picVerifyG2CV2View.f69729k) {
            picVerifyG2CV2View.f69726h.loose();
        }
        PicVerifyG2CV2View.m77826a(this.f65548a);
    }
}
