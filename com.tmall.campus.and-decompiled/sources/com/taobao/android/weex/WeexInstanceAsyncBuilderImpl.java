package com.taobao.android.weex;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceAsyncBuilder;
import com.taobao.android.weex.WeexInstanceCreateCallback;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexInstanceAsyncBuilderImpl implements WeexInstanceAsyncBuilder {
    private InstanceCreatedCallback mCallback;
    private final WeexInstanceConfig mConfig;
    private final Context mContext;
    private WeexInstance mInstance;
    private final WeexInstanceMode mMode;
    private final JSONObject mOption;
    private final WeexRenderType mType;
    private final String mUrl;
    public final LinkedList<Runnable> mList = new LinkedList<>();
    private boolean mPreLayout = false;
    private List<WeexInstanceListener> mListener = new ArrayList();

    public interface InstanceCreatedCallback {
        @WorkerThread
        void OnInstanceCreatedInWorkerThread(WeexInstance weexInstance);
    }

    public WeexInstanceAsyncBuilderImpl(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        this.mContext = context;
        this.mUrl = str;
        this.mMode = weexInstanceMode;
        this.mType = weexRenderType;
        this.mOption = jSONObject;
        this.mConfig = weexInstanceConfig;
        checkUrl(str);
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder setBeginFrameContainerSize(final int i, final int i2) {
        this.mPreLayout = true;
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.1
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.updateContainerSize(i, i2);
                WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) WeexInstanceAsyncBuilderImpl.this.mInstance.getExtend(WeexInstanceUnicornExt.class);
                if (weexInstanceUnicornExt != null) {
                    weexInstanceUnicornExt.onPreRendering(i, i2);
                }
            }
        });
        return this;
    }

    public WeexInstanceAsyncBuilderImpl setInstanceCreatedCallback(InstanceCreatedCallback instanceCreatedCallback) {
        this.mCallback = instanceCreatedCallback;
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder initWithURL(final String str) {
        checkUrl(str);
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.initWithURL(str);
            }
        });
        return this;
    }

    private static void checkUrl(String str) {
        try {
            Uri.parse(str);
        } catch (Exception e) {
            MUSLog.m78526e("InvalidUrl", "WeexInstanceAsyncBuilder: " + str, e);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder initWithData(@Nullable final byte[] bArr, final String str) {
        checkUrl(str);
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.3
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.initWithData(bArr, str);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder render(@Nullable final WeexValue weexValue) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.4
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.render(weexValue);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder execute(final byte[] bArr, final String str) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.5
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.execute(bArr, str);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder dispatchEvent(final WeexEventTarget weexEventTarget, final String str, @Nullable final WeexValue weexValue) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.6
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.dispatchEvent(weexEventTarget, str, weexValue);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder updateInstanceEnv(final String str, final String str2) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.7
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.updateInstanceEnv(str, WeexValueImpl.ofString(str2));
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder setTag(final String str, final Object obj) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.8
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.setTag(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder updateInstanceEnv(final String str, final WeexValue weexValue) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.9
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.updateInstanceEnv(str, weexValue);
            }
        });
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder addInstanceListener(WeexInstanceListener weexInstanceListener) {
        this.mListener.add(weexInstanceListener);
        return this;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder.Ticket done(@NonNull WeexInstanceCreateCallback weexInstanceCreateCallback) {
        final Result result = new Result(weexInstanceCreateCallback);
        MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.10
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.finishResultInAsync(result);
            }
        });
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishResultInAsync(Result result) {
        WeexInstanceConfig weexInstanceConfig = this.mConfig;
        if (this.mPreLayout) {
            if (weexInstanceConfig == null) {
                weexInstanceConfig = new WeexInstanceConfig();
            }
            WeexUnicornConfig unicornConfig = weexInstanceConfig.getUnicornConfig();
            if (unicornConfig == null) {
                unicornConfig = new WeexUnicornConfig();
                weexInstanceConfig.setUnicornConfig(unicornConfig);
            }
            unicornConfig.setPreLayout(true);
        }
        this.mInstance = ((WeexFactoryImpl) WeexAbstractFactory.getInstance()).createInstanceInternal(this.mContext, this.mUrl, this.mMode, this.mType, this.mOption, weexInstanceConfig, null, true);
        Iterator<WeexInstanceListener> it = this.mListener.iterator();
        while (it.hasNext()) {
            this.mInstance.addInstanceListener(it.next());
        }
        InstanceCreatedCallback instanceCreatedCallback = this.mCallback;
        if (instanceCreatedCallback != null) {
            instanceCreatedCallback.OnInstanceCreatedInWorkerThread(this.mInstance);
        }
        Iterator<Runnable> it2 = this.mList.iterator();
        while (it2.hasNext()) {
            it2.next().run();
        }
        result.onFinish(this.mInstance);
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceCreateCallback.Result doneSync() {
        WeexUtils.ASSERT(!MUSThreadUtil.isMainThread());
        Result result = new Result(new WeexInstanceCreateCallback() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.11
            @Override // com.taobao.android.weex.WeexInstanceCreateCallback
            public void onInstanceCreatedInMain(WeexInstanceCreateCallback.Result result2) {
            }
        });
        finishResultInAsync(result);
        return result;
    }

    @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder
    public WeexInstanceAsyncBuilder setInstanceData(@NonNull final WeexValue weexValue) {
        this.mList.add(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.12
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceAsyncBuilderImpl.this.mInstance.setInstanceData(weexValue);
            }
        });
        return this;
    }

    public static class Result implements WeexInstanceCreateCallback.Result, WeexInstanceAsyncBuilder.Ticket {

        @NonNull
        private final WeexInstanceCreateCallback mCallback;
        private volatile WeexInstance mInstance = null;
        private boolean mAccepted = false;
        private boolean mCallbackDone = false;

        public Result(@NonNull WeexInstanceCreateCallback weexInstanceCreateCallback) {
            this.mCallback = weexInstanceCreateCallback;
        }

        @WorkerThread
        public synchronized void onFinish(WeexInstance weexInstance) {
            this.mInstance = weexInstance;
            MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.Result.1
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                @MainThread
                public void safeRun() throws Exception {
                    if (Result.this.mCallbackDone) {
                        return;
                    }
                    Result.this.triggerOnCreate();
                }
            });
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        @SuppressLint({"WrongThread"})
        public void setBeginFrameContainerSize(int i, int i2) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.updateContainerSize(i, i2);
            WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) this.mInstance.getExtend(WeexInstanceUnicornExt.class);
            if (weexInstanceUnicornExt != null) {
                weexInstanceUnicornExt.onPreRendering(i, i2);
            }
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void initWithURL(String str) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.initWithURL(str);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void initWithData(@Nullable byte[] bArr, String str) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.initWithData(bArr, str);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void render(@Nullable WeexValue weexValue) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.render(weexValue);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void execute(byte[] bArr, String str) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.execute(bArr, str);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void dispatchEvent(WeexEventTarget weexEventTarget, String str, @Nullable WeexValue weexValue) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.dispatchEvent(weexEventTarget, str, weexValue);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void setTag(String str, Object obj) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.setTag(str, obj);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void unsafeDispatchEvent(WeexEventTarget weexEventTarget, String str, @Nullable WeexValue weexValue) {
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.dispatchEvent(weexEventTarget, str, weexValue);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void unsafeSetTag(String str, Object obj) {
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.setTag(str, obj);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void updateInstanceEnv(String str, WeexValue weexValue) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.updateInstanceEnv(str, weexValue);
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public synchronized WeexInstance accept(Context context) {
            try {
                WeexUtils.ASSERT(MUSThreadUtil.isMainThread());
                if (this.mAccepted) {
                    return null;
                }
                this.mAccepted = true;
                this.mInstance.resetContext(context);
                WeexUnicornExtendImpl weexUnicornExtendImpl = (WeexUnicornExtendImpl) this.mInstance.getExtend(WeexInstanceUnicornExt.class);
                if (weexUnicornExtendImpl != null) {
                    weexUnicornExtendImpl.ensureDelayedRenderComponent();
                }
                return this.mInstance;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public synchronized void destroy() {
            if (this.mAccepted) {
                return;
            }
            this.mAccepted = true;
            MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceAsyncBuilderImpl.Result.2
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    Result.this.mInstance.destroy();
                    Result.this.mInstance = null;
                }
            });
        }

        @Override // com.taobao.android.weex.WeexInstanceCreateCallback.Result
        public void setInstanceData(@NonNull WeexValue weexValue) {
            WeexUtils.ASSERT(!this.mAccepted);
            if (this.mInstance == null) {
                return;
            }
            this.mInstance.setInstanceData(weexValue);
        }

        @Override // com.taobao.android.weex.WeexInstanceAsyncBuilder.Ticket
        @MainThread
        public synchronized boolean steal() {
            WeexInstance weexInstance = this.mInstance;
            if (this.mCallbackDone) {
                return false;
            }
            if (weexInstance == null) {
                return false;
            }
            triggerOnCreate();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void triggerOnCreate() {
            this.mCallbackDone = true;
            this.mCallback.onInstanceCreatedInMain(this);
        }
    }
}
