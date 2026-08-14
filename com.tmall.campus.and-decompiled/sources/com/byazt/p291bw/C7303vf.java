package com.byazt.p291bw;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4913q;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.bw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1401, 16})
public class C7303vf {

    /* JADX INFO: renamed from: a */
    public String f30742a;

    /* JADX INFO: renamed from: dt */
    public String f30743dt;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f30744i;

    /* JADX INFO: renamed from: t */
    public int f30745t;

    /* JADX INFO: renamed from: vf */
    public int f30746vf;

    public C7303vf() {
        this(C4913q.f15309o, "no error message");
    }

    public C7303vf(String str) {
        this(C4913q.f15309o, str);
    }

    public C7303vf(int i, String str) {
        this(i, str, i, str);
    }

    public C7303vf(int i, String str, int i2, String str2) {
        this.f30744i = new ConcurrentHashMap(1);
        this.f30746vf = i;
        this.f30742a = str;
        this.f30745t = i2;
        this.f30743dt = str2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30599vf(int i) {
        switch (i) {
            case -2:
                break;
            case -1:
                break;
            case 1:
                break;
            case 10003:
                break;
            case 10012:
                break;
            case 10013:
                break;
            case 10014:
                break;
            case AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR /* 10015 */:
                break;
            case DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION /* 20005 */:
                break;
            case 40044:
                break;
            case 40045:
            case 840040:
                break;
            case 40047:
                break;
            case 40048:
                break;
            case 40052:
                break;
            case 40061:
                break;
            case 40062:
                break;
            case 40063:
                break;
            case 40064:
                break;
            case 41005:
                break;
            case 41007:
                break;
            case 41008:
                break;
            case 41041:
                break;
            case 41042:
                break;
            case 41043:
                break;
            case 41044:
                break;
            case 44404:
                break;
            case 44405:
                break;
            case 49000:
                break;
            case 49001:
                break;
            case 49002:
                break;
            case 49003:
                break;
            case 49004:
                break;
            case 49005:
                break;
            case 49006:
                break;
            case 49007:
                break;
            case 49008:
                break;
            case 49009:
                break;
            case 49010:
                break;
            case 49012:
                break;
            case 49015:
                break;
            case 49016:
                break;
            case 50100:
                break;
            case 81001:
                break;
            case 81002:
                break;
            case 81003:
                break;
            case 81004:
                break;
            case 81008:
                break;
            case 81009:
                break;
            case 81010:
                break;
            case 81011:
                break;
            case 81012:
                break;
            case 810085:
                break;
            case 840026:
                break;
            case 840027:
                break;
            case 840028:
                break;
            case 840029:
                break;
            case 840030:
                break;
            case 840031:
                break;
            case 840032:
                break;
            case 840033:
                break;
            case 840034:
                break;
            case 840035:
                break;
            case 840036:
                break;
            case 840037:
                break;
            case 840038:
                break;
            case 840039:
                break;
            case 840041:
                break;
            case 840042:
                break;
            case 840043:
                break;
        }
        return "信息流广告暂无广告返回，请稍后重试";
    }

    public String toString() {
        return "AdError{code=" + this.f30746vf + ", message='" + this.f30742a + DinamicTokenizer.TokenSQ + ", thirdSdkErrorCode=" + this.f30745t + ", thirdSdkErrorMessage='" + this.f30743dt + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: vf */
    public void m30601vf(String str, Object obj) {
        if (this.f30744i == null || TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.f30744i.put(str, obj);
    }

    /* JADX INFO: renamed from: vf */
    public Object m30600vf(String str) {
        if (this.f30744i == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f30744i.get(str);
    }
}
