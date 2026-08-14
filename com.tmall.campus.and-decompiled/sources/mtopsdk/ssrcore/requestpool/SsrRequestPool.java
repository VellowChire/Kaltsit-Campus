package mtopsdk.ssrcore.requestpool;

import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import com.taobao.tao.remotebusiness.RequestService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.ssrcore.SsrBusiness;
import mtopsdk.ssrcore.handler.SsrHandlerMgr;
import mtopsdk.ssrcore.handler.SsrHandlerParam;

/* JADX INFO: loaded from: classes8.dex */
public class SsrRequestPool {
    private static final String DEFAULT_BIZINFO = "DEFAULT";
    private static final String TAG = "ssr.SsrRequestPool";
    private Map<String, List<SsrBusiness>> requestPool = new HashMap();
    private Lock lock = new ReentrantLock();

    public SsrRequestPool() {
        RequestService.registerRequestManager(new SsrRequestPoolManager());
    }

    public void addRequestPool(Mtop mtop, SsrBusiness ssrBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop);
            List<SsrBusiness> arrayList = this.requestPool.get(requestPoolKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(ssrBusiness);
            this.requestPool.put(requestPoolKey, arrayList);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb = new StringBuilder(64);
                sb.append(requestPoolKey);
                sb.append(" [addToRequestPool] add ssrBusiness to RequestPool.");
                TBSdkLog.m86611e(TAG, ssrBusiness.getSeqNo(), sb.toString());
            }
            this.lock.unlock();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void retryAllRequest(Mtop mtop) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop);
            List<SsrBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(requestPoolKey);
                    sb.append(" [retryAllRequest] retry all request,current size=");
                    sb.append(listRemove.size());
                    TBSdkLog.m86610e(TAG, sb.toString());
                }
                for (SsrBusiness ssrBusiness : listRemove) {
                    if (!ssrBusiness.isTaskCanceled()) {
                        ssrBusiness.retryRequest();
                    }
                }
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void failAllRequest(Mtop mtop, String str, String str2) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop);
            List<SsrBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(requestPoolKey);
                    sb.append(" [failAllRequest]fail all request,current size=");
                    sb.append(listRemove.size());
                    TBSdkLog.m86610e(TAG, sb.toString());
                }
                for (SsrBusiness ssrBusiness : listRemove) {
                    SsrResponse ssrResponseBuild = new SsrResponse.Builder().code(200).retCode(str).message(str2).build();
                    SsrHandlerParam handlerMsg = SsrHandlerMgr.getHandlerMsg(null, ssrBusiness);
                    handlerMsg.ssrResponse = ssrResponseBuild;
                    SsrHandlerMgr.instance().obtainMessage(2, handlerMsg).sendToTarget();
                }
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    private String getRequestPoolKey(@NonNull Mtop mtop) {
        return StringUtils.concatStr(mtop.getInstanceId(), "DEFAULT");
    }
}
