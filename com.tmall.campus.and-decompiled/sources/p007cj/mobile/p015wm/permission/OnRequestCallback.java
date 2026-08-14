package p007cj.mobile.p015wm.permission;

/* JADX INFO: loaded from: classes.dex */
public interface OnRequestCallback {
    void onAllowed();

    void onRefused(DeniedResult deniedResult);
}
