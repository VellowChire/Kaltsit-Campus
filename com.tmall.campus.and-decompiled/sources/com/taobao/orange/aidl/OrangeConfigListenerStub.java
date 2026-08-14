package com.taobao.orange.aidl;

import android.os.RemoteException;
import com.taobao.android.AliConfigListener;
import com.taobao.orange.OBaseListener;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfigListener;
import com.taobao.orange.OrangeConfigListenerV1;
import com.taobao.orange.aidl.ParcelableConfigListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeConfigListenerStub extends ParcelableConfigListener.Stub {
    private boolean append;
    private OBaseListener mListener;

    public OrangeConfigListenerStub(OBaseListener oBaseListener) {
        this.append = true;
        this.mListener = oBaseListener;
    }

    public OrangeConfigListenerStub(OBaseListener oBaseListener, boolean z) {
        this.append = z;
        this.mListener = oBaseListener;
    }

    public boolean isAppend() {
        return this.append;
    }

    @Override // com.taobao.orange.aidl.ParcelableConfigListener
    public void onConfigUpdate(String str, Map map) throws RemoteException {
        OBaseListener oBaseListener = this.mListener;
        if (oBaseListener instanceof OrangeConfigListener) {
            ((OrangeConfigListener) oBaseListener).onConfigUpdate(str);
            return;
        }
        if (oBaseListener instanceof OrangeConfigListenerV1) {
            ((OrangeConfigListenerV1) this.mListener).onConfigUpdate(str, Boolean.parseBoolean((String) ((HashMap) map).get(AliConfigListener.FROM_CACHE)));
        } else if (oBaseListener instanceof OConfigListener) {
            ((OConfigListener) oBaseListener).onConfigUpdate(str, (HashMap) map);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.mListener.equals(((OrangeConfigListenerStub) obj).mListener);
    }

    public int hashCode() {
        return this.mListener.hashCode();
    }
}
