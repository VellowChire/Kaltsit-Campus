package com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z;

import android.text.TextUtils;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.z.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23353a extends AdError {

    /* JADX INFO: renamed from: a */
    private int f73081a;

    /* JADX INFO: renamed from: b */
    private String f73082b;

    /* JADX INFO: renamed from: c */
    private int f73083c;

    /* JADX INFO: renamed from: d */
    private int f73084d;

    /* JADX INFO: renamed from: e */
    private int f73085e;

    /* JADX INFO: renamed from: f */
    private String f73086f;

    /* JADX INFO: renamed from: g */
    private boolean f73087g;

    private C23353a() {
        this.f73081a = -1;
        this.f73082b = "";
        this.f73086f = "unknown";
        this.f73087g = false;
    }

    private C23353a(int i, int i2, int i3, String str) {
        this.f73081a = -1;
        this.f73082b = "";
        this.f73087g = false;
        this.f73086f = str;
        this.f73083c = i;
        this.f73084d = i2;
        this.f73085e = i3;
    }

    /* JADX INFO: renamed from: a */
    public static AdError m80312a(int i, String str) {
        return new C23353a(3, 1, i, str);
    }

    /* JADX INFO: renamed from: b */
    public static AdError m80313b(int i, String str) {
        return new C23353a(4, 4, i, str);
    }

    /* JADX INFO: renamed from: b */
    private void m80314b() {
        if (this.f73087g) {
            return;
        }
        this.f73087g = true;
        C23329t.m80217b("", "[ErrorCode=" + m80322a() + ",ErrorMessage=" + this.f73086f + "]");
    }

    /* JADX INFO: renamed from: c */
    public static AdError m80315c(int i, String str) {
        return new C23353a(1, 1, i, str);
    }

    /* JADX INFO: renamed from: d */
    public static AdError m80316d(int i, String str) {
        return new C23353a(1, 3, i, str);
    }

    /* JADX INFO: renamed from: e */
    public static AdError m80317e(int i, String str) {
        return new C23353a(3, 1, i, str);
    }

    /* JADX INFO: renamed from: f */
    public static AdError m80318f(int i, String str) {
        return new C23353a(3, 4, i, str);
    }

    /* JADX INFO: renamed from: g */
    public static AdError m80319g(int i, String str) {
        return new C23353a(3, 3, i, str);
    }

    /* JADX INFO: renamed from: h */
    public static AdError m80320h(int i, String str) {
        return new C23353a(2, 1, i, str);
    }

    /* JADX INFO: renamed from: i */
    public static AdError m80321i(int i, String str) {
        return new C23353a(2, 3, i, str);
    }

    /* JADX INFO: renamed from: a */
    public String m80322a() {
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f73083c);
        sb.append("");
        sb.append(this.f73084d);
        sb.append("0");
        int i = this.f73085e;
        if (i / 10 != 0) {
            objValueOf = Integer.valueOf(i);
        } else {
            objValueOf = "0" + this.f73085e;
        }
        sb.append(objValueOf);
        return sb.toString();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0044. Please report as an issue. */
    @Override // com.ubix.ssp.open.AdError
    public int getErrorCode() {
        String str;
        String str2;
        int i;
        m80314b();
        int i2 = this.f73084d;
        if (i2 == 1) {
            str = "传入参数有误，请查看logcat检查 [code:%s]";
            switch (this.f73085e) {
                case 1:
                    this.f73081a = 10001;
                    str2 = "APP_ID为空，请检查对应的值是否传入正确 [code:%s]";
                    break;
                case 2:
                    this.f73081a = 10002;
                    str2 = "POS_ID为空，请检查对应的值是否传入正确 [code:%s]";
                    break;
                case 3:
                    this.f73081a = 10003;
                    str2 = "AdSize参数异常，请检查对应的值是否传入正确 [code:%s]";
                    break;
                case 4:
                    i = 10006;
                    this.f73081a = i;
                    str2 = str;
                    break;
                case 5:
                    this.f73081a = DXError.DXError_EngineInitEnvException;
                    str2 = "Activity为空，或广告不可见 [code:%s]";
                    break;
                case 6:
                default:
                    this.f73081a = 10007;
                    str2 = "请求发生错误 [code:%s]";
                    break;
                case 7:
                    this.f73081a = 10008;
                    str2 = "请勿频繁请求 [code:%s]";
                    break;
                case 8:
                    this.f73081a = 10004;
                    str2 = "SDK未初始化，请先初始化SDK [code:%s]";
                    break;
                case 9:
                    this.f73081a = 10005;
                    str2 = "SDK已关闭，请勿重复请求 [code:%s]";
                    break;
                case 10:
                    i = AKAbilityErrorCode.ABILITY_ERROR_CODE_ENGINE_STORAGE_SET_ERROR;
                    this.f73081a = i;
                    str2 = str;
                    break;
            }
            this.f73082b = str2;
        } else if (i2 == 3) {
            str = "无填充，请勿频繁重试 [code:%s]";
            switch (this.f73085e) {
                case 1:
                case 2:
                    this.f73081a = 20002;
                    str2 = "网络连接异常 [code:%s]";
                    this.f73082b = str2;
                    break;
                case 3:
                    this.f73081a = 20003;
                    str2 = "请求超时 [code:%s]";
                    this.f73082b = str2;
                    break;
                case 4:
                case 5:
                    this.f73081a = 20001;
                    str2 = String.format("无填充，请勿频繁重试 [code:%s]", this.f73086f, m80322a());
                    this.f73082b = str2;
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    this.f73081a = 20001;
                    str2 = str;
                    this.f73082b = str2;
                    break;
            }
        } else if (i2 == 4) {
            switch (this.f73085e) {
                case 1:
                case 2:
                    this.f73081a = DXError.DXError_EngineDownloadException;
                    str2 = "视频加载出错 [code:%s]";
                    break;
                case 3:
                    this.f73081a = DXError.DXError_EngineFetchException;
                    str2 = "视频播放中出错 [code:%s]";
                    break;
                case 4:
                    this.f73081a = 30002;
                    str2 = "广告已过期，请重新请求新广告 [code:%s]";
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    this.f73081a = DXError.DXError_EngineRenderException;
                    str2 = "模板渲染失败 [code:%s]";
                    break;
                default:
                    this.f73081a = DXError.DXERROR_ENGINE_DESTROY_EXCEPTION;
                    str2 = "渲染异常 [code:%s]";
                    break;
            }
            this.f73082b = str2;
        }
        return this.f73081a;
    }

    @Override // com.ubix.ssp.open.AdError
    public String getErrorMessage() {
        if (TextUtils.isEmpty(this.f73082b)) {
            getErrorCode();
        }
        if (this.f73082b.contains("[code:%s]")) {
            this.f73082b = String.format(this.f73082b, m80322a());
        }
        return this.f73082b;
    }
}
