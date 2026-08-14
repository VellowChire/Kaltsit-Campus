package mtopsdk.ssrcore;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrFilter;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import mtopsdk.ssrcore.util.SsrFilterUtils;

/* JADX INFO: loaded from: classes8.dex */
public class MtopSsrService implements IssrService {
    private static final String TAG = "ssr.MtopSsrService";
    private ConcurrentHashMap<String, SsrBusiness> requestMap = new ConcurrentHashMap<>();

    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(SsrRequest ssrRequest, IssrRequestCallback issrRequestCallback, Handler handler) {
        if (issrRequestCallback == null || ssrRequest == null || TextUtils.isEmpty(ssrRequest.url)) {
            TBSdkLog.m86610e(TAG, "illegal param.");
            return false;
        }
        if (!SsrFilter.validate(ssrRequest.url)) {
            TBSdkLog.m86610e(TAG, "url invalidate.");
            SsrFilterUtils.commitTask(ssrRequest, issrRequestCallback, handler, new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_URL_NOT_SUPPORT).message(SsrErrorConstant.MSG_SSRE_URL_NOT_SUPPORT).build());
            return false;
        }
        SsrBusiness ssrBusinessBuildSsrBusiness = buildSsrBusiness(ssrRequest, issrRequestCallback, handler);
        this.requestMap.put(ssrRequest.url, ssrBusinessBuildSsrBusiness);
        ssrBusinessBuildSsrBusiness.setRequestMap(this.requestMap);
        ssrBusinessBuildSsrBusiness.startRequest();
        ssrBusinessBuildSsrBusiness.commitTimeoutTask();
        return true;
    }

    public boolean cancel(SsrRequest ssrRequest) {
        SsrBusiness ssrBusinessRemove;
        if (ssrRequest != null && !TextUtils.isEmpty(ssrRequest.url) && (ssrBusinessRemove = this.requestMap.remove(ssrRequest.url)) != null && !ssrBusinessRemove.isTaskCanceled()) {
            ssrBusinessRemove.cancelRequest();
        }
        return false;
    }

    private SsrBusiness buildSsrBusiness(SsrRequest ssrRequest, IssrRequestCallback issrRequestCallback, Handler handler) {
        SsrBusiness ssrBusinessBuild = SsrBusiness.build(Mtop.instance(Mtop.InterfaceC25476Id.SSR, (Context) null), ssrRequest);
        String str = ssrRequest.url;
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            String query = uri.getQuery();
            if (!TextUtils.isEmpty(query)) {
                if (query.contains("x-sec=wua")) {
                    ssrBusinessBuild.useWua();
                }
                String queryParameter = uri.getQueryParameter("x-login");
                if (!TextUtils.isEmpty(queryParameter)) {
                    ssrBusinessBuild.loginOption(queryParameter);
                }
            }
        }
        if (handler != null) {
            ssrBusinessBuild.handler(handler);
        }
        ssrBusinessBuild.headers(ssrRequest.headers);
        ssrBusinessBuild.addListener(issrRequestCallback);
        return ssrBusinessBuild;
    }
}
