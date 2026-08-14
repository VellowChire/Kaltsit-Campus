package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.Network;
import anetwork.channel.NetworkListener;
import anetwork.channel.Request;
import anetwork.channel.Response;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.RemoteNetwork;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.degrade.DegradableNetworkDelegate;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.http.HttpNetworkDelegate;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class NetworkProxy implements Network {
    public static String TAG = "anet.NetworkProxy";
    public Context mContext;
    public volatile RemoteNetwork mDelegate = null;
    public int mType;

    public NetworkProxy(Context context, int i) {
        this.mContext = context;
        this.mType = i;
    }

    @Override // anetwork.channel.Network
    public Connection getConnection(Request request, Object obj) {
        ALog.m357i(TAG, "networkProxy getConnection", request.getSeqNo(), new Object[0]);
        recordRequestStat(request);
        initDelegateInstance(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(request);
        if (parcelableRequest.url == null) {
            RequestConfig.illegalParamCommit(parcelableRequest, "url_null", -102);
            return new ConnectionDelegate(-102);
        }
        try {
            return this.mDelegate.getConnection(parcelableRequest);
        } catch (Throwable th) {
            reportRemoteError(th, "[getConnection]call getConnection method failed.");
            return new ConnectionDelegate(-103);
        }
    }

    @Override // anetwork.channel.Network
    public Response syncSend(Request request, Object obj) {
        ALog.m357i(TAG, "networkProxy syncSend", request.getSeqNo(), new Object[0]);
        recordRequestStat(request);
        initDelegateInstance(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(request);
        if (parcelableRequest.url == null) {
            RequestConfig.illegalParamCommit(parcelableRequest, "url_null", -102);
            return new NetworkResponse(-102);
        }
        try {
            return this.mDelegate.syncSend(parcelableRequest);
        } catch (Throwable th) {
            reportRemoteError(th, "[syncSend]call syncSend method failed.");
            return new NetworkResponse(-103);
        }
    }

    public final void initDelegateInstance(boolean z) {
        NetworkSdkSetting.init(null, null);
        NetworkSdkSetting.initAsync(GlobalAppRuntimeInfo.getContext());
        if (this.mDelegate != null) {
            return;
        }
        if (NetworkConfigCenter.isRemoteNetworkServiceEnable()) {
            boolean zIsTargetProcess = GlobalAppRuntimeInfo.isTargetProcess();
            if (NetworkConfigCenter.isBindServiceOptimize() && zIsTargetProcess) {
                RemoteGetterHelper.initRemoteGetterAndWait(this.mContext, false);
                if (RemoteGetterHelper.bBinding && this.mDelegate == null) {
                    this.mDelegate = this.mType == 1 ? new DegradableNetworkDelegate(this.mContext) : new HttpNetworkDelegate(this.mContext);
                    ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initDelegateInstance 1 end!!!", null, new Object[0]);
                    return;
                } else {
                    tryGetRemoteNetworkInstance(this.mType);
                    if (this.mDelegate != null) {
                        ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initDelegateInstance 2 end!!!", null, new Object[0]);
                        return;
                    }
                }
            } else {
                RemoteGetterHelper.initRemoteGetterAndWait(this.mContext, z);
                tryGetRemoteNetworkInstance(this.mType);
                if (this.mDelegate != null) {
                    ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initDelegateInstance 3 end!!!", null, new Object[0]);
                    return;
                }
            }
            if (NetworkConfigCenter.isAllowSpdyWhenBindServiceFailed() && zIsTargetProcess && RemoteGetterHelper.bBindFailed) {
                synchronized (this) {
                    try {
                        if (this.mDelegate == null) {
                            this.mDelegate = this.mType == 1 ? new DegradableNetworkDelegate(this.mContext) : new HttpNetworkDelegate(this.mContext);
                            ALog.m356e(TAG, "[initDelegateInstance] getNetworkInstance when bindService failed.", null, new Object[0]);
                            return;
                        }
                    } finally {
                    }
                }
            }
        }
        synchronized (this) {
            try {
                if (this.mDelegate == null) {
                    if (ALog.isPrintLog(2)) {
                        ALog.m357i(TAG, "[getLocalNetworkInstance]", null, new Object[0]);
                    }
                    this.mDelegate = new HttpNetworkDelegate(this.mContext);
                }
            } finally {
            }
        }
        ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initDelegateInstance 4 end!!!", null, new Object[0]);
    }

    @Override // anetwork.channel.Network
    public Future<Response> asyncSend(Request request, Object obj, Handler handler, NetworkListener networkListener) {
        recordRequestStat(request);
        initDelegateInstance(Thread.currentThread() != Looper.getMainLooper().getThread());
        ParcelableRequest parcelableRequest = new ParcelableRequest(request);
        ParcelableNetworkListenerWrapper parcelableNetworkListenerWrapper = (networkListener == null && handler == null) ? null : new ParcelableNetworkListenerWrapper(networkListener, handler, obj);
        if (parcelableRequest.url == null) {
            if (parcelableNetworkListenerWrapper != null) {
                try {
                    parcelableNetworkListenerWrapper.onFinished(new DefaultFinishEvent(-102));
                } catch (RemoteException unused) {
                }
            }
            RequestConfig.illegalParamCommit(parcelableRequest, "url_null", -102);
            return new FutureResponse(new NetworkResponse(-102));
        }
        try {
            return new FutureResponse(this.mDelegate.asyncSend(parcelableRequest, parcelableNetworkListenerWrapper));
        } catch (Throwable th) {
            if (parcelableNetworkListenerWrapper != null) {
                try {
                    parcelableNetworkListenerWrapper.onFinished(new DefaultFinishEvent(-102));
                } catch (RemoteException unused2) {
                }
            }
            reportRemoteError(th, "[asyncSend]call asyncSend exception");
            return new FutureResponse(new NetworkResponse(-103));
        }
    }

    public final synchronized void tryGetRemoteNetworkInstance(int i) {
        try {
            if (this.mDelegate != null) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m357i(TAG, "[tryGetRemoteNetworkInstance] type=" + i, null, new Object[0]);
            }
            IRemoteNetworkGetter remoteGetter = RemoteGetterHelper.getRemoteGetter();
            if (remoteGetter != null) {
                try {
                    this.mDelegate = remoteGetter.get(i);
                } catch (Throwable th) {
                    reportRemoteError(th, "[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void reportRemoteError(Throwable th, String str) {
        ALog.m355e(TAG, null, str, th, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th.toString();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public final void recordRequestStat(Request request) {
        if (request == null) {
            return;
        }
        request.setExtProperty("f-netReqStart", String.valueOf(System.currentTimeMillis()));
        String extProperty = request.getExtProperty("f-traceId");
        if (TextUtils.isEmpty(extProperty)) {
            extProperty = AnalysisFactory.getInstance().createRequest();
        }
        request.setExtProperty("f-traceId", extProperty);
        request.setExtProperty("f-reqProcess", GlobalAppRuntimeInfo.getCurrentProcess());
    }
}
