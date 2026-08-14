package android.taobao.windvane.jsbridge;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WVJsbridgeService {
    public static List<WVJSAPIAuthCheck> mPreprocessor = new CopyOnWriteArrayList();
    public static List<WVAsyncAuthCheck> mAyncPreprocessor = new CopyOnWriteArrayList();
    public static List<WVJSAPIPageAuth> mPagePreprocessors = new CopyOnWriteArrayList();

    public static List<WVAsyncAuthCheck> getJSBridgeayncPreprocessors() {
        return mAyncPreprocessor;
    }

    public static List<WVJSAPIAuthCheck> getJSBridgePreprocessors() {
        return mPreprocessor;
    }

    public static void registerJsbridgePreprocessor(WVJSAPIAuthCheck wVJSAPIAuthCheck) {
        mPreprocessor.add(wVJSAPIAuthCheck);
    }

    public static List<WVJSAPIPageAuth> getPagePreprocessors() {
        return mPagePreprocessors;
    }
}
