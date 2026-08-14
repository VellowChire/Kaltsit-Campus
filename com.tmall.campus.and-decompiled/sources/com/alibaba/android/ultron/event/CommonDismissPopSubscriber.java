package com.alibaba.android.ultron.event;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.vfw.commonpopupwindow.CommonPopupWindow;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class CommonDismissPopSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(UltronEvent ultronEvent) {
        try {
            CommonPopupWindow commonPopupWindow = (CommonPopupWindow) ultronEvent.getUltronInstance().getExtraMap().get("CommonPopupWindow");
            commonPopupWindow.setOnCancelListener(new CommonPopupWindow.OnCancelListener() { // from class: com.alibaba.android.ultron.event.CommonDismissPopSubscriber.1
            });
            commonPopupWindow.dismiss(true);
        } catch (Throwable th) {
            UnifyLog.m78505e("CommonDismissPopSubscriber", th.toString());
        }
    }
}
