package android.taobao.windvane.export.network;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Request {
    public static final AtomicInteger FETCH_ID_GENERATOR = new AtomicInteger(0);
    public Map<String, String> headers;
    public final boolean mJustFirstChunk;
    public final IPrefetchMatcher mPrefetchMatcher;
    public int mRequestId;
    public final IResponseValidator mResponseValidator;

    @Nullable
    public volatile IStageRecorder mStageRecorder;
    public final Map<String, String> mUnCommittedProperties;
    public final List<Pair<String, Long>> mUnCommittedStages;
    public final String method;
    public final String url;

    public Request(Builder builder) {
        this.mUnCommittedStages = new ArrayList();
        this.mUnCommittedProperties = new HashMap();
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.mJustFirstChunk = builder.justFirstChunk;
        if (builder.mPrefetchMatcher == null) {
            this.mPrefetchMatcher = new DefaultPrefetchMatcher();
        } else {
            this.mPrefetchMatcher = builder.mPrefetchMatcher;
        }
        this.mResponseValidator = builder.mResponseValidator;
    }

    public Request(Request request) {
        this.mUnCommittedStages = new ArrayList();
        this.mUnCommittedProperties = new HashMap();
        this.url = request.url;
        this.method = request.method;
        this.headers = request.headers;
        this.mStageRecorder = request.mStageRecorder;
        this.mJustFirstChunk = request.getJustFirstChunk();
        this.mPrefetchMatcher = request.mPrefetchMatcher;
        this.mResponseValidator = request.mResponseValidator;
        this.mRequestId = getNextFetchId();
    }

    public static int getNextFetchId() {
        return FETCH_ID_GENERATOR.getAndAdd(1);
    }

    public String getUrl() {
        return this.url;
    }

    public String getMethod() {
        return this.method;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public int getRequestId() {
        return this.mRequestId;
    }

    public boolean getJustFirstChunk() {
        return this.mJustFirstChunk;
    }

    @NonNull
    public IPrefetchMatcher getPrefetchMatcher() {
        return this.mPrefetchMatcher;
    }

    @Nullable
    public IResponseValidator getResponseValidator() {
        return this.mResponseValidator;
    }

    public boolean bindStageRecorder(@NonNull IStageRecorder iStageRecorder) {
        if (this.mStageRecorder != null) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.mStageRecorder != null) {
                    return false;
                }
                this.mStageRecorder = iStageRecorder;
                try {
                    for (Pair<String, Long> pair : this.mUnCommittedStages) {
                        if (pair != null) {
                            iStageRecorder.recordStage((String) pair.first, ((Long) pair.second).longValue());
                        }
                    }
                    this.mUnCommittedStages.clear();
                    for (Map.Entry<String, String> entry : this.mUnCommittedProperties.entrySet()) {
                        if (entry != null) {
                            iStageRecorder.recordProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    this.mUnCommittedProperties.clear();
                } catch (Exception unused) {
                }
                return true;
            } finally {
            }
        }
    }

    public void addHeaderIfAbsent(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        makeSureHeadersNonNull();
        if (this.headers.containsKey(str)) {
            return;
        }
        this.headers.put(str, str2);
    }

    public void mark(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                try {
                    IStageRecorder iStageRecorder = this.mStageRecorder;
                    if (iStageRecorder == null) {
                        this.mUnCommittedStages.add(new Pair<>(str, Long.valueOf(jUptimeMillis)));
                    } else {
                        iStageRecorder.recordStage(str, jUptimeMillis);
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void makeSureHeadersNonNull() {
        if (this.headers == null) {
            this.headers = new HashMap();
        }
    }

    public static class Builder {
        public Map<String, String> headers;
        public IPrefetchMatcher mPrefetchMatcher;
        public IResponseValidator mResponseValidator;
        public String method;
        public String url;
        public boolean justFirstChunk = false;
        public int mResourceType = 0;

        public Builder setUrl(@NonNull String str) {
            this.url = str;
            return this;
        }

        public Builder setMethod(@NonNull String str) {
            this.method = str;
            return this;
        }

        public Builder setHeaders(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        public Builder setResponseValidator(IResponseValidator iResponseValidator) {
            this.mResponseValidator = iResponseValidator;
            return this;
        }

        public Builder setPrefetchMatcher(IPrefetchMatcher iPrefetchMatcher) {
            this.mPrefetchMatcher = iPrefetchMatcher;
            return this;
        }

        public Request build() {
            if (this.url == null) {
                throw new IllegalStateException("url = null");
            }
            if (TextUtils.isEmpty(this.method)) {
                this.method = "GET";
            }
            if (this.headers == null) {
                this.headers = new HashMap();
            }
            return new Request(this);
        }
    }
}
