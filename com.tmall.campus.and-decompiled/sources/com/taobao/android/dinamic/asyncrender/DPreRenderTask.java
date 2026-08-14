package com.taobao.android.dinamic.asyncrender;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.android.dinamic.DViewGenerator;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.DinamicError;
import com.taobao.android.dinamic.view.ViewResult;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.asyncrender.DXViewPoolManager;
import com.taobao.android.dinamicx.asyncrender.ViewContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DPreRenderTask implements Runnable {
    private static final String TAG = "DPreRenderTask";
    Context context;
    String module;
    List<DinamicTemplate> templateList;

    public DPreRenderTask(Context context, String str, List<DinamicTemplate> list) {
        this.templateList = list;
        this.module = str;
        this.context = context.getApplicationContext();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(Looper.getMainLooper());
            if (obj instanceof ThreadLocal) {
                ((ThreadLocal) obj).set(Looper.getMainLooper());
            }
            preRenderTemplate(new ViewContext(this.context));
        } catch (Throwable th) {
            DXAppMonitor.trackerError("dinamicx", null, DXMonitorConstant.DX_MONITOR_ASYNC_RENDER, DXMonitorConstant.PRE_RENDER_2_0_CRASH, DXError.V2_PRE_RENDER_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    private void preRenderTemplate(ViewContext viewContext) {
        List<DinamicTemplate> list = this.templateList;
        if (list == null) {
            return;
        }
        Iterator<DinamicTemplate> it = list.iterator();
        while (it.hasNext()) {
            DinamicTemplate next = it.next();
            ViewResult viewResultCreateView = DViewGenerator.viewGeneratorWithModule(this.module).createView(viewContext, null, next);
            if (viewResultCreateView.isRenderSuccess()) {
                DXRemoteLog.remoteLogi("DinamicX", "DinamicX", "asyncCreateTemplateView success:" + next.name);
                DXViewPoolManager.getInstance().cacheV2ViewResult(viewResultCreateView, next, this.module);
            } else {
                String allErrorDescription = viewResultCreateView.getDinamicError().getAllErrorDescription();
                DXRemoteLog.remoteLogi("DinamicX", "DinamicX", "asyncCreateTemplateView fail:\n" + allErrorDescription);
                if (TextUtils.isEmpty(allErrorDescription) || (!allErrorDescription.contains(DinamicError.ERROR_CODE_TEMPLATE_FILE_LOST) && !allErrorDescription.contains(DinamicError.ERROR_CODE_TEMPLATE_NOT_FOUND))) {
                    DXTemplateItem dXTemplateItemTransformTemplateToV3 = next != null ? transformTemplateToV3(next) : null;
                    DXAppMonitor.trackerError(this.module, dXTemplateItemTransformTemplateToV3, DXMonitorConstant.DX_MONITOR_ASYNC_RENDER, DXMonitorConstant.PRE_RENDER_2_0_FAIL, DXError.V2_PRE_RENDER_FAIL, "asyncCreateTemplateView fail" + viewResultCreateView.getDinamicError().getAllErrorDescription());
                }
            }
        }
    }

    private DXTemplateItem transformTemplateToV3(DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return null;
        }
        try {
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            dXTemplateItem.name = dinamicTemplate.name;
            if (!TextUtils.isEmpty(dinamicTemplate.version)) {
                dXTemplateItem.version = Long.parseLong(dinamicTemplate.version);
            } else {
                dXTemplateItem.version = -1L;
            }
            dXTemplateItem.templateUrl = dinamicTemplate.templateUrl;
            return dXTemplateItem;
        } catch (Throwable unused) {
            return null;
        }
    }
}
