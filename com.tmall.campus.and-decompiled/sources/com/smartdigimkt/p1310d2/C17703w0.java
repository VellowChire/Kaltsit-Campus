package com.smartdigimkt.p1310d2;

import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PuzzleV2G2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.w0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17703w0 implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PuzzleV2G2CV2View f65556a;

    public C17703w0(PuzzleV2G2CV2View puzzleV2G2CV2View) {
        this.f65556a = puzzleV2G2CV2View;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        PuzzleV2G2CV2View puzzleV2G2CV2View = this.f65556a;
        int i2 = PuzzleV2G2CV2View.f69734t;
        puzzleV2G2CV2View.getClass();
        int i3 = i < 15 ? 0 : i > 85 ? 100 : i - 15;
        if (!z) {
            PuzzleV2G2CV2View.m77830b(this.f65556a, i3);
            if (i3 == 100 && i == 100) {
                PuzzleV2G2CV2View puzzleV2G2CV2View2 = this.f65556a;
                puzzleV2G2CV2View2.removeAllViews();
                puzzleV2G2CV2View2.m77822b();
                return;
            }
            return;
        }
        PuzzleV2G2CV2View puzzleV2G2CV2View3 = this.f65556a;
        if (puzzleV2G2CV2View3.f69743q) {
            puzzleV2G2CV2View3.f69743q = false;
            if (i3 > 30) {
                puzzleV2G2CV2View3.f69742p = false;
            } else {
                puzzleV2G2CV2View3.f69742p = true;
            }
        }
        if (!puzzleV2G2CV2View3.f69742p) {
            seekBar.setProgress(0);
        } else if (i3 > 30) {
            PuzzleV2G2CV2View.m77829a(puzzleV2G2CV2View3, i);
        } else {
            PuzzleV2G2CV2View.m77830b(puzzleV2G2CV2View3, i3);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        PuzzleV2G2CV2View puzzleV2G2CV2View = this.f65556a;
        puzzleV2G2CV2View.f69743q = true;
        ImageView imageView = puzzleV2G2CV2View.f69737k;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TranslateAnimation translateAnimation = this.f65556a.f69739m;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        PuzzleV2G2CV2View puzzleV2G2CV2View = this.f65556a;
        if (puzzleV2G2CV2View.f69742p) {
            PuzzleV2G2CV2View.m77830b(puzzleV2G2CV2View, 0);
            ImageView imageView = this.f65556a.f69737k;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TranslateAnimation translateAnimation = this.f65556a.f69739m;
            if (translateAnimation != null) {
                translateAnimation.start();
            }
        }
    }
}
