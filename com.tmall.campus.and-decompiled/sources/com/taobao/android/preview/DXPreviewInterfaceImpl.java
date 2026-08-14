package com.taobao.android.preview;

import android.util.Log;
import android.widget.Toast;
import androidx.annotation.Keep;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngineRouter;
import com.taobao.android.dinamicx.expression.event.DXCheckBoxEvent;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.preview.DXTemplatePreviewActivity;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXPreviewInterfaceImpl implements DXTemplatePreviewActivity.DXPreviewInterface {
    @Override // com.taobao.android.preview.DXTemplatePreviewActivity.DXPreviewInterface
    public void previewEngineDidInitialized(final DinamicXEngineRouter dinamicXEngineRouter) {
        Log.e("shandian", "反射调用previewEngineDidInitialized");
        dinamicXEngineRouter.registerEventHandler(DXHashUtil.hash(AtomString.ATOM_EXT_test), new DXAbsEventHandler() { // from class: com.taobao.android.preview.DXPreviewInterfaceImpl.1
            @Override // com.taobao.android.dinamicx.DXAbsEventHandler, com.taobao.android.dinamicx.IDXEventHandler
            public void handleEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
                if (dXEvent instanceof DXCheckBoxEvent) {
                    Log.i("lx", "checked=" + ((DXCheckBoxEvent) dXEvent).isChecked());
                }
                String string = objArr != null ? objArr.toString() : null;
                Toast.makeText(DinamicXEngineRouter.getApplicationContext(), "收到点击 参数为: " + string, 0).show();
            }
        });
    }
}
