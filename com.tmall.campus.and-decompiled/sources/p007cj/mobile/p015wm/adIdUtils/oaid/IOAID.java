package p007cj.mobile.p015wm.adIdUtils.oaid;

/* JADX INFO: loaded from: classes.dex */
public abstract class IOAID {
    public static volatile boolean checkDone = false;
    public static volatile boolean isSupported = false;

    public abstract void doGet(IGetter iGetter);

    public abstract boolean supported();
}
