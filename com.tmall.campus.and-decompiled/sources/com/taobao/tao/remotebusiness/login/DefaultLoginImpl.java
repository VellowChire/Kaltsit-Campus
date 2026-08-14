package com.taobao.tao.remotebusiness.login;

import android.content.Context;
import androidx.annotation.NonNull;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultLoginImpl extends AbsRemoteLogin {
    public static volatile DefaultLoginImpl instance;

    public static DefaultLoginImpl getDefaultLoginImpl(@NonNull Context context) {
        if (instance == null) {
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (instance == null) {
                        if (context == null) {
                            context = MtopUtils.getContext();
                            if (context == null) {
                                TBSdkLog.m86610e("mtopsdk.DefaultLoginImpl", "[getDefaultLoginImpl]context can't be null.reflect context is still null.");
                                Mtop mtopInstance = Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null);
                                if (mtopInstance.getMtopConfig().context == null) {
                                    TBSdkLog.m86610e("mtopsdk.DefaultLoginImpl", "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init.");
                                    mtopInstance.checkMtopSDKInit();
                                }
                                context = mtopInstance.getMtopConfig().context;
                                if (context == null) {
                                    TBSdkLog.m86610e("mtopsdk.DefaultLoginImpl", "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish,context is still null");
                                    return instance;
                                }
                                TBSdkLog.m86610e("mtopsdk.DefaultLoginImpl", "[getDefaultLoginImpl]context can't be null.wait INNER mtopInstance init finish.context=" + context);
                            }
                            instance = new DefaultLoginImpl(context, null);
                        } else {
                            instance = new DefaultLoginImpl(context, null);
                        }
                    }
                } catch (Exception e) {
                    TBSdkLog.m86613e("mtopsdk.DefaultLoginImpl", "[getDefaultLoginImpl]get DefaultLoginImpl instance error", e);
                } finally {
                }
            }
        }
        return instance;
    }

    public DefaultLoginImpl(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        super(context, mtop);
    }
}
