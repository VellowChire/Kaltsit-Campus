package p007cj.mobile.utils;

/* JADX INFO: loaded from: classes.dex */
public class CommonSet {
    public void initSecret() {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.CommonSet.2
            @Override // java.lang.Runnable
            public void run() {
                Common.setRewardMd5Secret("3@6qz%6fQZhGA1XRa^CCwaDg");
            }
        });
    }

    public void initToken() {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.CommonSet.1
            @Override // java.lang.Runnable
            public void run() {
                Common.setToken("245DC3B3-A2D8-0993-9ECD-269B5F19B5BA");
            }
        });
    }
}
