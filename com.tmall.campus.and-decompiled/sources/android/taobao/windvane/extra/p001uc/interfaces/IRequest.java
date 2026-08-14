package android.taobao.windvane.extra.p001uc.interfaces;

import com.p1574uc.webview.base.annotations.Reflection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Reflection
public interface IRequest {
    void cancel();

    EventHandler getEventHandler();

    Map<String, String> getHeaders();

    String getMethod();

    Map<String, byte[]> getUploadDataMap();

    Map<String, String> getUploadFileMap();

    long getUploadFileTotalLen();

    String getUrl();

    void setEventHandler(EventHandler eventHandler);
}
