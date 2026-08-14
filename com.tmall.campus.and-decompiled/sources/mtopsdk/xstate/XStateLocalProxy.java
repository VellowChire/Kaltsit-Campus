package mtopsdk.xstate;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
class XStateLocalProxy {
    private final Context mContext;

    public XStateLocalProxy(Context context) {
        this.mContext = context;
    }

    public String removeKey(String str) {
        return XStateDelegate.removeKey(str);
    }

    public void setValue(String str, String str2) {
        XStateDelegate.setValue(str, str2);
    }

    public void init() {
        XStateDelegate.init(this.mContext);
    }

    public void unInit() {
        XStateDelegate.unInit();
    }

    public String getValue(String str) {
        return XStateDelegate.getValue(str);
    }
}
