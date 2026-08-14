package com.taobao.phenix.compat;

import com.alibaba.motu.crashreporter.IUTCrashCaughtListener;
import com.alibaba.motu.crashreporter.MotuCrashReporter;
import com.taobao.phenix.chain.ImageDecodingListener;
import java.util.LinkedHashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class StatMonitor4Phenix {
    public static final StatImageDecodingListener IMAGE_DECODING_LISTENER = new StatImageDecodingListener(null);
    public static boolean mReporterAsyncEnable = false;

    /* JADX INFO: renamed from: com.taobao.phenix.compat.StatMonitor4Phenix$1 */
    public final class C208351 implements IUTCrashCaughtListener {
    }

    public static class StatImageDecodingListener implements ImageDecodingListener {
        public final Map<Long, String> mLatestDecodingUrls;

        public StatImageDecodingListener() {
            this.mLatestDecodingUrls = new LinkedHashMap(2);
        }

        public /* synthetic */ StatImageDecodingListener(C208351 c208351) {
            this();
        }

        @Override // com.taobao.phenix.chain.ImageDecodingListener
        public void onDecodeStart(long j, String str) {
            synchronized (this) {
                try {
                    if (this.mLatestDecodingUrls.size() > 5) {
                        this.mLatestDecodingUrls.clear();
                    }
                    this.mLatestDecodingUrls.put(Long.valueOf(j), str);
                } catch (Throwable th) {
                    throw th;
                }
            }
            MotuCrashReporter.getInstance().addNativeHeaderInfo("PHENIX_LATEST_DECODING", getLatestDecodingUrlText());
        }

        @Override // com.taobao.phenix.chain.ImageDecodingListener
        public synchronized void onDecodeFinish(long j, String str) {
            this.mLatestDecodingUrls.remove(Long.valueOf(j));
        }

        public String getLatestDecodingUrlText() {
            String value;
            synchronized (this) {
                try {
                    value = null;
                    if (this.mLatestDecodingUrls.size() > 0) {
                        for (Map.Entry<Long, String> entry : this.mLatestDecodingUrls.entrySet()) {
                            value = value == null ? entry.getValue() : value + SymbolExpUtil.SYMBOL_COMMA + entry.getValue();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return value;
        }
    }

    public static boolean isReporterAsyncEnable() {
        return mReporterAsyncEnable;
    }
}
