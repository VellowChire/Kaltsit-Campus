package com.taobao.falco.mega;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.android.abilityidl.ability.AbsFalcoAbility;
import com.taobao.android.abilityidl.ability.FalcoBizCustomParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.falco.FalcoScreenshotMonitor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoAbility extends AbsFalcoAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsFalcoAbility
    public void updateScreenshotMonitorParams(IAbilityContext iAbilityContext, FalcoBizCustomParams falcoBizCustomParams, IAbilityCallback iAbilityCallback) {
        FalcoScreenshotMonitor screenshotMonitor = Tracer.getInstance().getScreenshotMonitor();
        if (screenshotMonitor == null) {
            iAbilityCallback.onError(new ErrorResult(100, "截屏埋点注册失败：功能关闭", (Map<String, ? extends Object>) null));
            return;
        }
        Map<String, ? extends Object> map = falcoBizCustomParams.extInfo;
        if (map != null && map.size() > 0) {
            final Map<String, String> map2 = format(falcoBizCustomParams.extInfo);
            if (screenshotMonitor.registerListener(falcoBizCustomParams.bizid, new FalcoScreenshotMonitor.IScreenshotListener() { // from class: com.taobao.falco.mega.FalcoAbility.1
            })) {
                return;
            }
            iAbilityCallback.onError(new ErrorResult(100, "截屏埋点注册失败：bizid不能为空且长度不能超过100", (Map<String, ? extends Object>) null));
            return;
        }
        if (screenshotMonitor.unregisterListener(falcoBizCustomParams.bizid)) {
            return;
        }
        iAbilityCallback.onError(new ErrorResult(100, "截屏埋点解注册失败：bizid不能为空且长度不能超过100", (Map<String, ? extends Object>) null));
    }

    public final Map<String, String> format(Map<String, ? extends Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                map2.put(key, value.toString());
            } else {
                map2.put(key, null);
            }
        }
        return map2;
    }
}
