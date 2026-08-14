package com.byazt.kmn;

import com.byazt.p388gh.C7973t;
import com.byazt.p388gh.C7974vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10791l;
import com.byazt.p772xn.InterfaceC10802s;
import com.mobile.auth.gatewayauth.ResultCode;

/* JADX INFO: renamed from: com.byazt.kmn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1046, 15})
public class C8662t implements InterfaceC10802s {

    /* JADX INFO: renamed from: vf */
    public static int f38325vf;

    /* JADX INFO: renamed from: a */
    public long f38326a = 0;

    /* JADX INFO: renamed from: dt */
    public boolean f38327dt;

    /* JADX INFO: renamed from: i */
    public String f38328i;

    /* JADX INFO: renamed from: t */
    public long f38329t;

    public C8662t() {
        f38325vf++;
        this.f38328i = "image_request_" + f38325vf;
    }

    @Override // com.byazt.p772xn.InterfaceC10802s
    public void onStepStart(String str, InterfaceC10791l interfaceC10791l) {
        if (!this.f38327dt) {
            interfaceC10791l.getUrl();
            interfaceC10791l.getWidth();
            interfaceC10791l.getHeight();
            this.f38327dt = true;
        }
        this.f38326a = System.currentTimeMillis();
        m40086vf(str, interfaceC10791l);
    }

    @Override // com.byazt.p772xn.InterfaceC10802s
    public void onStepEnd(String str, InterfaceC10791l interfaceC10791l) {
        this.f38329t += System.currentTimeMillis() - this.f38326a;
        m40086vf(str, interfaceC10791l);
    }

    /* JADX INFO: renamed from: vf */
    private String m40086vf(String str, InterfaceC10791l interfaceC10791l) {
        C7974vf c7974vfM35594l;
        if (str == null) {
            return str;
        }
        switch (str) {
            case "success":
                return ResultCode.MSG_SUCCESS;
            case "raw_cache":
                return "查询RAW内存缓存";
            case "image_type":
                return "判断图片类型：";
            case "disk_cache":
                return "查询文件缓存";
            case "decode":
                return "解码";
            case "failed":
                if ((interfaceC10791l instanceof C7973t) && (c7974vfM35594l = ((C7973t) interfaceC10791l).m35594l()) != null) {
                    Throwable thM35639t = c7974vfM35594l.m35639t();
                    StringBuilder sb = new StringBuilder("失败：code:");
                    sb.append(c7974vfM35594l.m35640vf());
                    sb.append(", msg:");
                    sb.append(c7974vfM35594l.m35638a());
                    sb.append(", exception:");
                    sb.append(thM35639t != null ? thM35639t.getMessage() : "null \r\n");
                    return sb.toString();
                }
                return ResultCode.MSG_FAILED;
            case "check_duplicate":
                return "检查重复请求";
            case "memory_cache":
                return "查询Bitmap内存缓存";
            case "net_request":
                return "请求网络";
            case "generate_key":
                return "生成KEY:" + interfaceC10791l.getMemoryCacheKey();
            case "cache_policy":
                return "查询缓存策略";
            default:
                return str;
        }
    }
}
