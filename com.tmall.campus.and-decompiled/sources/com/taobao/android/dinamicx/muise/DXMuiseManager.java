package com.taobao.android.dinamicx.muise;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.script.IDXJSEngine;
import com.taobao.android.preview.IBundleContainer;
import com.taobao.android.weex_framework.MUSEngine;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.MUSInstanceFactory;
import com.taobao.android.weex_framework.MUSValue;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXMuiseManager implements IDXJSEngine {
    private final Map<Integer, MUSInstance> mInstanceMap = new HashMap();

    static {
        MUSEngine.registerModule("DXCoreRef", DXCoreRefModule.class);
        MUSEngine.registerModule("DXCoreRender", DXCoreRenderModule.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.taobao.android.dinamicx.script.IDXJSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int decode(DXRuntimeContext dXRuntimeContext, byte[] bArr) {
        String bundleUrl;
        Object context = dXRuntimeContext.getContext();
        if (context instanceof IBundleContainer) {
            IBundleContainer iBundleContainer = (IBundleContainer) context;
            if (!TextUtils.isEmpty(iBundleContainer.getBundleUrl())) {
                bundleUrl = iBundleContainer.getBundleUrl();
            } else if (TextUtils.isEmpty(dXRuntimeContext.getDxTemplateItem().templateUrl)) {
                bundleUrl = "dx://" + dXRuntimeContext.getDxTemplateItem().name;
            } else {
                bundleUrl = dXRuntimeContext.getDxTemplateItem().templateUrl;
            }
        }
        Uri uri = Uri.parse(bundleUrl);
        MUSInstanceConfig mUSInstanceConfig = new MUSInstanceConfig();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("inspect_breakpt_key", dXRuntimeContext.getDxTemplateItem().name).build();
        mUSInstanceConfig.setBundleUrl(uriBuild.toString());
        mUSInstanceConfig.setDebugIdentity(dXRuntimeContext.getDxTemplateItem().name);
        mUSInstanceConfig.setUseScriptOnly(true);
        MUSInstance mUSInstanceCreateInstance = MUSInstanceFactory.getInstance().createInstance(dXRuntimeContext.getContext(), mUSInstanceConfig);
        mUSInstanceCreateInstance.initWithData(bArr, uriBuild);
        this.mInstanceMap.put(Integer.valueOf(mUSInstanceCreateInstance.getInstanceId()), mUSInstanceCreateInstance);
        return mUSInstanceCreateInstance.getInstanceId();
    }

    @Override // com.taobao.android.dinamicx.script.IDXJSEngine
    public void run(int i, DXRuntimeContext dXRuntimeContext, String str, String str2, int i2, DXExprVar[] dXExprVarArr) {
        MUSInstance mUSInstance = this.mInstanceMap.get(Integer.valueOf(i));
        if (mUSInstance == null) {
            return;
        }
        JSONArray methods = DXWidgetUtil.getMethods(dXRuntimeContext);
        if (methods != null && !methods.isEmpty()) {
            mUSInstance.register(methods, "__refs");
        }
        MUSValue[] mUSValueArrConvert = convert(2, i2, dXExprVarArr);
        mUSValueArrConvert[0] = MUSValue.ofString(str);
        mUSValueArrConvert[1] = MUSValue.ofString(str2);
        mUSInstance.setExecuteContext(dXRuntimeContext);
        mUSInstance.execute(mUSValueArrConvert);
    }

    @Override // com.taobao.android.dinamicx.script.IDXJSEngine
    public void dispatchEvent(int i, String str, JSONObject jSONObject) {
        MUSInstance mUSInstance = this.mInstanceMap.get(Integer.valueOf(i));
        if (mUSInstance == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        mUSInstance.dispatchEvent(str, MUSValue.ofJSON(jSONObject));
    }

    @Override // com.taobao.android.dinamicx.script.IDXJSEngine
    public void destroy(int i) {
        MUSInstance mUSInstanceRemove = this.mInstanceMap.remove(Integer.valueOf(i));
        if (mUSInstanceRemove != null) {
            mUSInstanceRemove.destroy();
        }
    }

    @Override // com.taobao.android.dinamicx.script.IDXJSEngine
    public void destroy() {
        for (MUSInstance mUSInstance : this.mInstanceMap.values()) {
            if (mUSInstance != null) {
                mUSInstance.destroy();
            }
        }
        this.mInstanceMap.clear();
    }

    private static MUSValue[] convert(int i, int i2, DXExprVar[] dXExprVarArr) {
        MUSValue[] mUSValueArr = new MUSValue[i2 + i];
        for (int i3 = 0; i3 < i2; i3++) {
            DXExprVar dXExprVar = dXExprVarArr[i3];
            switch (dXExprVar.getType()) {
                case 1:
                case 8:
                case 9:
                    mUSValueArr[i + i3] = MUSValue.ofNill();
                    break;
                case 2:
                    mUSValueArr[i + i3] = MUSValue.ofInt((int) dXExprVar.getInt());
                    break;
                case 3:
                    mUSValueArr[i + i3] = MUSValue.ofFloat((float) dXExprVar.getFloat());
                    break;
                case 4:
                    mUSValueArr[i + i3] = MUSValue.ofBool(dXExprVar.getBool());
                    break;
                case 5:
                    mUSValueArr[i + i3] = MUSValue.ofString(dXExprVar.getString());
                    break;
                case 6:
                    mUSValueArr[i + i3] = MUSValue.ofJSON(dXExprVar.getArray());
                    break;
                case 7:
                    mUSValueArr[i + i3] = MUSValue.ofJSON(dXExprVar.getObject());
                    break;
            }
        }
        return mUSValueArr;
    }
}
