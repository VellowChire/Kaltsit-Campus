package android.taobao.windvane.export.init;

import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.util.Pair;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class WindVaneSDKInitializer {
    public static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    public static void setUp(SetupParams setupParams) {
        if (setupParams == null) {
            return;
        }
        try {
            TLog.loge("WindVane", "Initializer", "setup");
        } catch (Exception unused) {
        }
        if (sInitialized.compareAndSet(false, true)) {
            for (Pair pair : setupParams.mAdapterList) {
                WVAdapterManager.getInstance().registerAdapter((Class) pair.first, pair.second);
            }
        }
    }

    public static class SetupParams {
        public final List<Pair<Class<?>, Object>> mAdapterList = new ArrayList();
    }

    public static class SetupParamsBuilder {
        public SetupParams mSetupParams = new SetupParams();

        public SetupParamsBuilder registerAdapter(Class<?> cls, Object obj) {
            if (cls == null || obj == null || !cls.isInstance(obj)) {
                return this;
            }
            this.mSetupParams.mAdapterList.add(new Pair(cls, obj));
            return this;
        }

        public SetupParams build() {
            return this.mSetupParams;
        }
    }
}
