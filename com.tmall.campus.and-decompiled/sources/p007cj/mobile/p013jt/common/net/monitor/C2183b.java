package p007cj.mobile.p013jt.common.net.monitor;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.monitor.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2183b extends Exception {
    private static final long serialVersionUID = -8220866851670529177L;

    public C2183b(C2184c c2184c) {
        super("moniter has not created, you should creat Monitor use MonitorFactory.createInterface(Context) first!");
    }

    public C2183b(C2184c c2184c, String str) {
        super(str);
    }
}
