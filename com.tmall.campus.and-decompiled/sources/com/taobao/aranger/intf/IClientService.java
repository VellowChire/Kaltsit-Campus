package com.taobao.aranger.intf;

import com.taobao.aranger.core.entity.Callback;
import com.taobao.aranger.core.entity.Reply;

/* JADX INFO: loaded from: classes6.dex */
public interface IClientService extends IService {
    Reply sendCallback(Callback callback) throws Exception;
}
