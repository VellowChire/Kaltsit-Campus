package com.taobao.android.dxcommon.expression.mega;

import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.log.DXLog;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXMegaCallback implements IOnCallbackListener {
    private final int MEGA_ERROR_MIN_CODE = 99;
    private final int MEGA_STATUS_CODE_2 = 2;
    private final String ON_ERROR = MessageID.onError;
    Map<String, Integer> callbackMap;
    IDXCallMegaRuntimeContext idxktChainRuntimeContext;
    String megaApi;
    String megaName;

    public DXMegaCallback(IDXCallMegaRuntimeContext iDXCallMegaRuntimeContext, Map<String, Integer> map, String str, String str2) {
        this.idxktChainRuntimeContext = iDXCallMegaRuntimeContext;
        this.callbackMap = map;
        this.megaName = str;
        this.megaApi = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    @Override // com.alibaba.ability.callback.IOnCallbackListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCallback(@NotNull ExecuteResult executeResult) {
        int iIntValue;
        if (DXABGlobalManager.isOpenEventChainLog()) {
            DXLog.logNanoEventChain(this.megaName, this.megaApi, " onCallback result ", JSON.toJSONString(executeResult));
        }
        if (this.callbackMap == null || executeResult.getMStatusCode() == 2) {
            return;
        }
        if (executeResult.getMStatusCode() > 99) {
            iIntValue = this.callbackMap.containsKey(MessageID.onError) ? this.callbackMap.get(MessageID.onError).intValue() : -1;
        } else {
            Integer num = this.callbackMap.get(executeResult.getType());
            if (num == null) {
                num = this.callbackMap.get(executeResult.getModType());
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        if (iIntValue < 0) {
            DXLog.logNanoEventChain("找不到对应的callback ", executeResult.getType());
        } else {
            this.idxktChainRuntimeContext.getIDXExprContext().getExprEngine().executeExpr(iIntValue, this.idxktChainRuntimeContext.getIDXExprContext(), executeResult.getData(), null);
        }
    }
}
