package com.taobao.android.dxv4common.logic.dex.bridge;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import dalvik.system.DexClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXNativeLogicEngine {
    public static final String TAG_DXRUNTINECONTEXT = "dx_runtimeContext";
    private static final String TAG_STATE_ID = "state_id";
    private AtomicLong atomicLong = new AtomicLong();
    private String bridgeClassName;
    private Class classDXEvent;
    private Class classDXRuntimeContext;
    private List<DXNativeLogicLoader> loaderList;
    private Class mainClass;
    private DXNativeLogicLoader mainClassLoader;

    public DXNativeLogicEngine(String str, String str2, String str3, String str4, String str5, List<DXNativeLogicLoader> list) throws Exception {
        this.loaderList = list;
        if (list == null || list.size() == 0) {
            this.mainClassLoader = new DXNativeLogicLoader(str, false);
        } else {
            DXNativeLogicLoader dXNativeLogicLoader = list.get(list.size() - 1);
            this.mainClassLoader = new DXNativeLogicLoader(str, false, null, null, dXNativeLogicLoader, dXNativeLogicLoader.getName(), dXNativeLogicLoader.getVersion(), "null", "null", "default", "default");
        }
        this.mainClassLoader.setNeedFind(true);
        this.mainClass = this.mainClassLoader.loadClass(str2);
        this.classDXEvent = this.mainClassLoader.loadClass(str3);
        this.classDXRuntimeContext = this.mainClassLoader.loadClass(str4);
        this.bridgeClassName = str5;
        init();
    }

    public void callNativeLogicFunc(DexClassLoader dexClassLoader, DXRuntimeContext dXRuntimeContext, String str, String str2, List<Object> list) {
        try {
            Class<?> clsLoadClass = dexClassLoader.loadClass(str);
            Method method = clsLoadClass.getMethod(str2, String.class);
            new HashMap().put("dx_runtimeContext", dXRuntimeContext);
            method.invoke(clsLoadClass.newInstance(), list.toArray());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void callNativeLogicFunc(DXRuntimeContext dXRuntimeContext, DXEvent dXEvent, String str, Map<String, Object> map) {
        JSONObject jSONObject;
        try {
            Class classDXEvent = getClassDXEvent();
            Class classDXRuntimeContext = getClassDXRuntimeContext();
            Method method = this.mainClass.getMethod(str, classDXEvent, Map.class, classDXRuntimeContext);
            Object objNewInstance = classDXRuntimeContext.newInstance();
            Object obj = "" + this.atomicLong.incrementAndGet();
            setField(objNewInstance, "identifier", obj);
            setField(objNewInstance, "data", dXRuntimeContext.getData());
            setField(objNewInstance, "subData", dXRuntimeContext.getSubData());
            Object objNewInstance2 = classDXEvent.newInstance();
            setField(objNewInstance2, "identifier", obj);
            try {
                if (dXEvent.getArgs() == null || dXEvent.getArgs().isEmpty()) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    for (Map.Entry<String, DXExprVar> entry : dXEvent.getArgs().entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            jSONObject.put(entry.getKey(), entry.getValue().getValue());
                        }
                    }
                }
                setField(objNewInstance2, "data", jSONObject);
            } catch (Throwable unused) {
            }
            map.put("state_id", obj);
            method.invoke(this.mainClass.newInstance(), objNewInstance2, map, objNewInstance);
        } catch (Throwable th) {
            DXError dXError = new DXError(dXRuntimeContext.getBizType());
            dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_V4_LOGIC, DXMonitorConstant.DX_MONITOR_V4_LOGIC_ERROR, DXError.DX_V4_LOGIC_4100002);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            DXExceptionUtil.printStackDebug(th);
            DXRemoteLog.remoteLoge(DXExceptionUtil.getStackTrace(th));
        }
    }

    public void setField(Object obj, String str, Object obj2) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void init() throws Exception {
        Field declaredField = this.mainClassLoader.loadClass(this.bridgeClassName).getDeclaredField("Companion");
        declaredField.setAccessible(true);
        this.mainClassLoader.loadClass(this.bridgeClassName + "$Companion").getMethod("setupMegaBridge", new Class[0]).invoke(declaredField.get(null), new Object[0]);
        DXLog.m78473e(" 已经完成 setupMegaBridgeMethod ");
    }

    public Class getClassDXEvent() {
        return this.classDXEvent;
    }

    public Class getClassDXRuntimeContext() {
        return this.classDXRuntimeContext;
    }
}
