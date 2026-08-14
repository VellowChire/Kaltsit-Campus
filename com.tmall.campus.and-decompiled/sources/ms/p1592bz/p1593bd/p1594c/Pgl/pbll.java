package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.annotation.SuppressLint;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public final class pbll implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: vf */
    private DisplayManager f78369vf;

    public pbll(DisplayManager displayManager) {
        this.f78369vf = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        try {
            Display[] displays = this.f78369vf.getDisplays();
            int length = displays.length;
            if (length > 0) {
                C25424q1 c25424q1M86578vf = C25424q1.m86578vf();
                c25424q1M86578vf.getClass();
                String strM86577vf = C25424q1.m86577vf(displays);
                String strM86575a = C25424q1.m86575a(displays);
                c25424q1M86578vf.m86584vf(length);
                if (!TextUtils.isEmpty(strM86577vf)) {
                    c25424q1M86578vf.m86586vf(strM86577vf);
                }
                if (!TextUtils.isEmpty(strM86575a)) {
                    c25424q1M86578vf.m86581a(strM86575a);
                }
                c25424q1M86578vf.m86585vf(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        try {
            Display[] displays = this.f78369vf.getDisplays();
            int length = displays.length;
            if (length > 0) {
                C25424q1 c25424q1M86578vf = C25424q1.m86578vf();
                c25424q1M86578vf.getClass();
                String strM86577vf = C25424q1.m86577vf(displays);
                String strM86575a = C25424q1.m86575a(displays);
                c25424q1M86578vf.m86584vf(length);
                if (!TextUtils.isEmpty(strM86577vf)) {
                    c25424q1M86578vf.m86586vf(strM86577vf);
                }
                if (!TextUtils.isEmpty(strM86575a)) {
                    c25424q1M86578vf.m86581a(strM86575a);
                }
                c25424q1M86578vf.m86580a(System.currentTimeMillis() / 1000);
            }
        } catch (Exception unused) {
        }
    }
}
