package p007cj.mobile.p013jt.common.track.event;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.event.e */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2291e {
    /* JADX INFO: renamed from: a */
    public static final String m1460a(int i) {
        return m1461b(i);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m1461b(int i) {
        switch (i) {
            case 1:
                return "loaded";
            case 2:
                return "load_fail";
            case 3:
                return "bid_fail";
            case 4:
                return "bid_win";
            case 5:
                return "impression";
            case 6:
                return "click";
            case 7:
                return "deeplink_fail";
            case 8:
                return "deeplink_success";
            case 9:
                return "app_start_download";
            case 10:
                return "app_end_download";
            case 11:
                return "app_start_install";
            case 12:
                return "app_end_install";
            default:
                throw null;
        }
    }
}
