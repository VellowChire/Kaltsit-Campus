package com.kwad.sdk.core.network;

import com.taobao.android.dinamicx.DXError;
import com.ubixnow.ooooo.oO00o00;
import mtopsdk.ssrcore.util.SsrErrorConstant;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15085e {
    public static C15085e aSZ = new C15085e(-1, "请求超时事件");
    public static C15085e aTa = new C15085e(-2, "请求异常");
    public static C15085e aTb = new C15085e(-1000, "该业务组件未加载");
    public static C15085e aTc = new C15085e(DXError.DXERROR_PIPELINE_EXCEPTION_RUNTIMECONTEXT_NULL, "网络错误");
    public static C15085e aTd = new C15085e(DXError.DXERROR_GET_ORIGIN_TREE_FAIL, "数据解析错误");
    public static C15085e aTe = new C15085e(DXError.DXERROR_PIPELINE_CATCH, "数据为空");
    public static C15085e aTf = new C15085e(DXError.DXERROR_PIPELINE_PARSE_WT_ERROR, "视频资源缓存失败");
    public static C15085e aTg = new C15085e(DXError.DXERROR_PIPELINE_GET_CACHE_ERROR, SsrErrorConstant.MSG_SSRE_NETWORK_TIMEOUT);
    public static C15085e aTh = new C15085e(DXError.GET_EXPAND_TREE_CRASH, oO00o00.ubix_img_download_error_msg);
    public static C15085e aTi = new C15085e(DXError.RESET_ANIMATION_CRASH, "广告场景不匹配");
    public static C15085e aTj = new C15085e(DXError.ONEVENT_CRASH, "广告加载异常");
    public static C15085e aTk = new C15085e(40010, "activity场景不匹配");
    public static C15085e aTl = new C15085e(40011, "sdk初始化失败");
    public static C15085e aTm = new C15085e(40012, "权限未开启");
    public static C15085e aTn = new C15085e(40013, "SDK未调用start方法");
    public static C15085e aTo = new C15085e(100006, "更多视频请前往快手App查看");
    public static C15085e aTp = new C15085e(100007, "复制链接失败，请稍后重试");
    public static C15085e aTq = new C15085e(100008, "内容有点敏感，不可以发送哦");
    public static C15085e aTr = new C15085e(130001, "数据不存在");
    public static C15085e aTs = new C15085e(0, SsrErrorConstant.MSG_SSRE_NETWORK_TIMEOUT);
    public final int errorCode;
    public final String msg;

    private C15085e(int i, String str) {
        this.errorCode = i;
        this.msg = str;
    }
}
