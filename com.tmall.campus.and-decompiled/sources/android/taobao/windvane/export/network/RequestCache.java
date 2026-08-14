package android.taobao.windvane.export.network;

import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RequestCache extends RequestCallback {
    public RequestCallback mCallback;
    public final Request mRequest;
    public boolean mIsShared = false;
    public final List<NetworkEvent> mCachedEvent = new ArrayList();
    public boolean mHasConsumed = false;

    public RequestCache(@NonNull Request request) {
        this.mRequest = request;
    }

    public boolean isShared() {
        return this.mIsShared;
    }

    public void setIsShared(boolean z) {
        this.mIsShared = z;
    }

    public static class NetworkEvent {
        public final int eventType;
        public final Object[] params;

        public NetworkEvent(int i, Object... objArr) {
            this.eventType = i;
            this.params = objArr;
        }
    }

    @NonNull
    public Request getRequest() {
        return this.mRequest;
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onResponse(int i, Map<String, List<String>> map) {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onResponse(i, map);
                    }
                } else {
                    this.mCachedEvent.add(new NetworkEvent(0, Integer.valueOf(i), map));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onNetworkResponse(int i, Map<String, List<String>> map) {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onNetworkResponse(i, map);
                    }
                } else {
                    this.mCachedEvent.add(new NetworkEvent(4, Integer.valueOf(i), map));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onError(int i, String str) {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onError(i, str);
                    }
                    cleanUp();
                } else {
                    this.mCachedEvent.add(new NetworkEvent(2, Integer.valueOf(i), str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onFinish() {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onFinish();
                    }
                    cleanUp();
                } else {
                    this.mCachedEvent.add(new NetworkEvent(3, new Object[0]));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onCustomCallback(int i, Object... objArr) {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onCustomCallback(i, objArr);
                    }
                } else {
                    this.mCachedEvent.add(new NetworkEvent(5, Integer.valueOf(i), objArr));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cleanUp() {
        this.mCachedEvent.clear();
    }

    @Override // android.taobao.windvane.export.network.RequestCallback
    public void onReceiveData(byte[] bArr) {
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RequestCallback requestCallback = this.mCallback;
                    if (requestCallback != null) {
                        requestCallback.onReceiveData(bArr);
                    }
                } else {
                    this.mCachedEvent.add(new NetworkEvent(1, bArr));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean consume(@NonNull RequestCallback requestCallback) {
        Object[] objArr;
        Object obj;
        synchronized (this) {
            try {
                if (this.mHasConsumed) {
                    RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "RequestCache has been consumed.");
                    return false;
                }
                this.mHasConsumed = true;
                this.mCallback = requestCallback;
                for (NetworkEvent networkEvent : this.mCachedEvent) {
                    if (networkEvent != null) {
                        int i = networkEvent.eventType;
                        objArr = null;
                        Object[] objArr2 = null;
                        if (i == 0 || 4 == i) {
                            int iIntValue = ((Integer) networkEvent.params[0]).intValue();
                            Object obj2 = networkEvent.params[1];
                            Map<String, List<String>> map = obj2 != null ? (Map) obj2 : null;
                            if (networkEvent.eventType == 0) {
                                onResponse(iIntValue, map);
                            } else {
                                onNetworkResponse(iIntValue, map);
                            }
                        } else if (1 == i) {
                            onReceiveData((byte[]) networkEvent.params[0]);
                        } else if (2 == i) {
                            int iIntValue2 = ((Integer) networkEvent.params[0]).intValue();
                            Object obj3 = networkEvent.params[1];
                            onError(iIntValue2, obj3 != null ? (String) obj3 : null);
                        } else if (3 == i) {
                            onFinish();
                        } else if (5 == i && (objArr = networkEvent.params) != null && objArr.length >= 1) {
                            int iIntValue3 = ((Integer) objArr[0]).intValue();
                            Object[] objArr3 = networkEvent.params;
                            if (objArr3.length > 1 && (obj = objArr3[1]) != null) {
                                objArr2 = (Object[]) obj;
                            }
                            onCustomCallback(iIntValue3, objArr2);
                        }
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
