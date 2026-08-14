package com.kwad.framework.filedownloader.p1066d;

import com.kwad.framework.filedownloader.InterfaceC14253a;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.d.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14273d {
    /* JADX INFO: renamed from: cX */
    public static boolean m65736cX(int i) {
        return i < 0;
    }

    /* JADX INFO: renamed from: cY */
    public static boolean m65737cY(int i) {
        return i > 0;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m65739x(int i, int i2) {
        if ((i != 3 && i != 5 && i == i2) || m65736cX(i)) {
            return false;
        }
        if (i > 0 && i <= 6 && i2 >= 10 && i2 <= 11) {
            return false;
        }
        if (i == 1) {
            return i2 != 0;
        }
        if (i == 2) {
            return (i2 == 0 || i2 == 1 || i2 == 6) ? false : true;
        }
        if (i == 3) {
            return (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 6) ? false : true;
        }
        if (i == 5) {
            return (i2 == 1 || i2 == 6) ? false : true;
        }
        if (i != 6) {
            return true;
        }
        return (i2 == 0 || i2 == 1) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m65740y(int i, int i2) {
        if ((i != 3 && i != 5 && i == i2) || m65736cX(i)) {
            return false;
        }
        if (i2 == -2 || i2 == -1) {
            return true;
        }
        if (i == 0) {
            return i2 == 10;
        }
        if (i == 1) {
            return i2 == 6;
        }
        if (i == 2 || i == 3) {
            return i2 == -3 || i2 == 3 || i2 == 5;
        }
        if (i == 5 || i == 6) {
            return i2 == 2 || i2 == 5;
        }
        if (i == 10) {
            return i2 == 11;
        }
        if (i != 11) {
            return false;
        }
        return i2 == -4 || i2 == -3 || i2 == 1;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m65738f(InterfaceC14253a interfaceC14253a) {
        return interfaceC14253a.mo65569AH() == 0 || interfaceC14253a.mo65569AH() == 3;
    }
}
