package com.taobao.themis.web.external;

import com.taobao.themis.kernel.extension.controller.IControllerExtension;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWebControllerExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/themis/web/external/IWebControllerExtension;", "Lcom/taobao/themis/kernel/extension/controller/IControllerExtension;", "Lcom/taobao/themis/web/external/WebGestureListener;", "listener", "", "registerTouchEventListener", "(Lcom/taobao/themis/web/external/WebGestureListener;)V", "themis_web_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface IWebControllerExtension extends IControllerExtension {
    @Deprecated(message = "deprecated, use IWebCoreView#registerWebGestureListener instead")
    void registerTouchEventListener(@NotNull WebGestureListener listener);
}
