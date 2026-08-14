package com.taobao.slide.api;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.taobao.slide.model.ResultDO;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SlideSubscriber {
    public Handler handler;
    public Map<String, ResultDO> results;
    public Type type;

    public enum Type {
        EXACT,
        PREFIX,
        REGULAR
    }

    public abstract void onNotify(Map<String, ResultDO> map);

    public SlideSubscriber() {
        this(null);
    }

    public SlideSubscriber(@Nullable Handler handler) {
        this.handler = handler;
    }

    public Type getType() {
        Type type = this.type;
        return type == null ? Type.EXACT : type;
    }

    public void addResult(String str, ResultDO resultDO) {
        if (this.results == null) {
            this.results = new HashMap();
        }
        this.results.put(str, resultDO);
    }

    public Map<String, ResultDO> getResults() {
        return this.results;
    }

    public void clearResults() {
        this.results.clear();
        this.results = null;
    }

    public Handler getHandler() {
        return this.handler;
    }
}
