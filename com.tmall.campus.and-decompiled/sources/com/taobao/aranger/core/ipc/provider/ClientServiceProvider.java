package com.taobao.aranger.core.ipc.provider;

import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.aranger.annotation.method.UIThread;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Callback;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IClientService;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.CallbackManager;
import com.taobao.aranger.utils.IPCThreadCaller;
import com.taobao.aranger.utils.ParameterTransformer;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ClientServiceProvider extends Binder implements IClientService {
    public static final String TAG = "ClientServiceProvider";
    public static volatile ClientServiceProvider sInstance;

    @Override // android.os.IInterface
    @Keep
    public IBinder asBinder() {
        return this;
    }

    public static ClientServiceProvider getClientService() {
        if (sInstance == null) {
            synchronized (ClientServiceProvider.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ClientServiceProvider();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private ClientServiceProvider() {
        attachInterface(this, Constants.CLIENT_SERVICE_DESCRIPTOR);
    }

    @Override // android.os.Binder
    @Keep
    public boolean onTransact(int i, @NonNull Parcel parcel, Parcel parcel2, int i2) {
        if (i != 3) {
            if (i == 4) {
                final ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ClientServiceProvider.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ClientServiceProvider.this.recycle(arrayListCreateStringArrayList);
                        } catch (Exception e) {
                            IPCLog.m78545e(ClientServiceProvider.TAG, "[onTransact][recycle]", e, new Object[0]);
                        }
                    }
                });
            }
            return true;
        }
        final Callback callbackCreateFromParcel = Callback.CREATOR.createFromParcel(parcel);
        if (i2 == 1) {
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ClientServiceProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    ClientServiceProvider.this.sendCallback(callbackCreateFromParcel);
                }
            });
        } else {
            try {
                Reply replySendCallback = sendCallback(callbackCreateFromParcel);
                if (!TextUtils.isEmpty(callbackCreateFromParcel.getMethodWrapper().getReturnType()) || replySendCallback.isError() || replySendCallback.getFlowParameterWrappers() != null) {
                    replySendCallback.writeToParcel(parcel2, 0);
                }
            } catch (Exception e) {
                Reply.obtain().setErrorCode(8).setErrorMessage(e.getMessage()).writeToParcel(parcel2, i2);
            }
        }
        return true;
    }

    @Override // com.taobao.aranger.intf.IClientService
    public Reply sendCallback(Callback callback) {
        Object objInvoke;
        Object callback2 = CallbackManager.getInstance().getCallback(callback.getKey());
        if (callback2 == null) {
            return Reply.obtain().setErrorCode(6).setErrorMessage("can't find callback in current process");
        }
        try {
            ArrayList arrayList = new ArrayList();
            Method method = TypeCenter.getInstance().getMethod(callback2.getClass(), callback.getMethodWrapper(), callback.getParameterWrappers());
            Object[] objArrUnWrapperParameters = ParameterTransformer.unWrapperParameters(callback.getParameterWrappers(), arrayList);
            boolean zArrayContainsAnnotation = false;
            for (Class<?> cls : callback2.getClass().getInterfaces()) {
                if (TypeUtils.arrayContainsAnnotation(cls.getAnnotations(), com.taobao.aranger.annotation.type.Callback.class)) {
                    zArrayContainsAnnotation = TypeUtils.arrayContainsAnnotation(TypeCenter.getInstance().getMethod(cls, callback.getMethodWrapper(), callback.getParameterWrappers()).getAnnotations(), UIThread.class);
                }
            }
            boolean z = Looper.getMainLooper() == Looper.myLooper();
            Reply replyObtain = Reply.obtain();
            boolean z2 = z ^ zArrayContainsAnnotation;
            ParameterWrapper[] parameterWrapperArr = null;
            if (z2) {
                try {
                    CallbackRunnable callbackRunnable = new CallbackRunnable(method, callback2, objArrUnWrapperParameters);
                    if ("void".equals(method.getReturnType().getName()) && arrayList.isEmpty()) {
                        IPCThreadCaller.post(!z, false, callbackRunnable);
                        return replyObtain.setResult(null);
                    }
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    callbackRunnable.setCountDownLatch(countDownLatch);
                    IPCThreadCaller.post(!z, false, callbackRunnable);
                    countDownLatch.await(z ? 1000L : 10000L, TimeUnit.MILLISECONDS);
                    e = callbackRunnable.getException();
                    objInvoke = callbackRunnable.getResult();
                } catch (Exception e) {
                    return replyObtain.setErrorCode(7).setErrorMessage("callback invoke error: " + e.getMessage());
                }
            } else {
                try {
                    objInvoke = method.invoke(callback2, objArrUnWrapperParameters);
                    e = null;
                } catch (Exception e2) {
                    e = e2;
                    objInvoke = null;
                }
            }
            if (e != null) {
                throw new IPCException(4, e);
            }
            if (!arrayList.isEmpty()) {
                parameterWrapperArr = new ParameterWrapper[arrayList.size()];
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    parameterWrapperArr[iIntValue] = ParameterWrapper.obtain().setData(objArrUnWrapperParameters[((Integer) arrayList.get(iIntValue)).intValue()]);
                }
            }
            return replyObtain.setFlowParameterWrappers(parameterWrapperArr).setResult(objInvoke);
        } catch (IPCException e3) {
            IPCLog.m78545e(TAG, "[sendCallback]", e3, new Object[0]);
            return Reply.obtain().setErrorCode(e3.getErrorCode()).setErrorMessage(e3.getMessage());
        }
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            CallbackManager.getInstance().removeCallback(it.next());
        }
    }

    public static class CallbackRunnable implements Runnable {
        public final Object mCallback;
        public CountDownLatch mCountDownLatch;
        public Exception mException;
        public final Method mMethod;
        public final Object[] mParameters;
        public Object mResult;

        public CallbackRunnable(Method method, Object obj, Object[] objArr) {
            this.mMethod = method;
            this.mCallback = obj;
            this.mParameters = objArr;
        }

        public void setCountDownLatch(CountDownLatch countDownLatch) {
            this.mCountDownLatch = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            CountDownLatch countDownLatch;
            try {
                try {
                    this.mResult = this.mMethod.invoke(this.mCallback, this.mParameters);
                    countDownLatch = this.mCountDownLatch;
                } catch (Exception e) {
                    IPCLog.m78545e(ClientServiceProvider.TAG, "[CallbackRunnable][run]", e, new Object[0]);
                    this.mException = e;
                    countDownLatch = this.mCountDownLatch;
                    if (countDownLatch != null) {
                    }
                }
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            } catch (Throwable th) {
                CountDownLatch countDownLatch2 = this.mCountDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                throw th;
            }
        }

        public Object getResult() {
            return this.mResult;
        }

        public Exception getException() {
            return this.mException;
        }
    }
}
