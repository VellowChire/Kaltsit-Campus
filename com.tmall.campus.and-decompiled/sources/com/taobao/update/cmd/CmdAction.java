package com.taobao.update.cmd;

import android.os.Process;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.UpdateListener;
import com.taobao.update.framework.UpdateLifeCycle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class CmdAction extends UpdateLifeCycle implements UpdateListener {
    public boolean needRestart = false;

    @Override // com.taobao.update.datasource.UpdateListener
    public void patchProcessListener(UpdateListener.PatchListener patchListener) {
    }

    public CmdAction() {
        UpdateDataSource.getInstance().registerListener("cmd", this);
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void onUpdate(boolean z, JSONObject jSONObject, String str) {
        UpdateDataSource.getInstance().invalidUpdateInfo("cmd");
        try {
            Iterator<Object> it = jSONObject.getJSONArray("cmds").iterator();
            while (it.hasNext()) {
                if (((JSONObject) it.next()).containsValue(DXBindingXConstant.RESET)) {
                    this.needRestart = true;
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.update.framework.UpdateLifeCycle
    public void onBackground() {
        killAppIfNeedReset();
    }

    public final void killAppIfNeedReset() {
        if (this.needRestart) {
            this.needRestart = false;
            Process.killProcess(Process.myPid());
        }
    }
}
