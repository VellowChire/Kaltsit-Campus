package android.taobao.windvane.extra.p001uc;

/* JADX INFO: loaded from: classes.dex */
public class WVGlobalState {
    public static boolean sUrlHasBeenLoaded = false;

    public static boolean urlHasBeenLoaded() {
        return sUrlHasBeenLoaded;
    }

    public static void markLoadUrl() {
        sUrlHasBeenLoaded = true;
    }
}
