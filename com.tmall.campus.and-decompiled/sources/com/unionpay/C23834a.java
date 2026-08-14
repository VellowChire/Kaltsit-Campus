package com.unionpay;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23899i;
import com.unionpay.utils.C23900j;
import com.unionpay.utils.UPUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.a */
/* JADX INFO: loaded from: classes8.dex */
final class C23834a implements Handler.Callback {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        String str = "0";
        switch (message.what) {
            case 1001:
                UPPayAssistEx.m83154j();
                UPPayAssistEx.m83135a(UPPayAssistEx.m83161q(), UPPayAssistEx.f75320ab, UPPayAssistEx.f75310S);
                return true;
            case 1002:
                try {
                    if (message.obj != null) {
                        JSONObject jSONObject = new JSONObject((String) message.obj);
                        String strM83300a = C23899i.m83300a(jSONObject, "sign");
                        try {
                            i = Integer.parseInt(UPPayAssistEx.f75306O);
                        } catch (Exception unused) {
                            i = 0;
                        }
                        String str2 = new String(Base64.decode(jSONObject.getString("configs"), 2));
                        String str3 = "";
                        String str4 = jSONObject.has("sePayConf") ? new String(Base64.decode(jSONObject.getString("sePayConf"), 2)) : "";
                        if (!TextUtils.isEmpty(str4)) {
                            str3 = str4;
                        }
                        String strM83278b = C23892b.m83278b(UPUtils.m83254a(str2 + str3 + UPPayAssistEx.f75303L));
                        String strM83252a = UPUtils.m83252a(i, strM83300a);
                        if (!TextUtils.isEmpty(strM83252a) && strM83252a.equals(strM83278b)) {
                            UPUtils.m83257a(UPPayAssistEx.m83161q(), (String) message.obj, "configs" + UPPayAssistEx.f75298G);
                            UPUtils.m83257a(UPPayAssistEx.m83161q(), UPPayAssistEx.f75306O, Constants.KEY_MODE + UPPayAssistEx.f75298G);
                            UPUtils.m83257a(UPPayAssistEx.m83161q(), UPPayAssistEx.f75303L, DinamicConstant.OR_PREFIX + UPPayAssistEx.f75298G);
                            if (!TextUtils.isEmpty(UPPayAssistEx.f75296E)) {
                                UPUtils.m83257a(UPPayAssistEx.m83161q(), str3, "se_configs" + UPPayAssistEx.f75296E);
                            }
                            if (!UPPayAssistEx.f75311T) {
                                JSONArray unused2 = UPPayAssistEx.f75320ab = UPPayAssistEx.m83142b(new JSONArray(str2), AtomString.ATOM_EXT_sort);
                                UPPayAssistEx.m83148d(str3);
                            }
                        }
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!UPPayAssistEx.f75311T) {
                    UPPayAssistEx.m83135a(UPPayAssistEx.m83161q(), UPPayAssistEx.f75320ab, UPPayAssistEx.f75310S);
                }
                return true;
            case 1003:
                UPPayAssistEx.f75314W.removeMessages(1004);
                try {
                    Object obj = message.obj;
                    if (obj instanceof Integer) {
                        if (((Integer) obj).intValue() == 1) {
                            str = "1";
                        }
                    }
                } catch (Exception unused3) {
                }
                if (!UPPayAssistEx.f75312U) {
                    UPPayAssistEx.m83146c(str);
                }
                return true;
            case 1004:
                C23900j.m83306c("uppay", "QUERY_CAPACITY_TIME_OUT");
                UPPayAssistEx.m83157m();
                UPPayAssistEx.m83146c(str);
                return true;
            default:
                return true;
        }
    }
}
