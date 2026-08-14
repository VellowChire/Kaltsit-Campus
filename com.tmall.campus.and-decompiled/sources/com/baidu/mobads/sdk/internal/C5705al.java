package com.baidu.mobads.sdk.internal;

import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import com.baidu.mobads.sdk.api.ShakeViewContainer;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.al */
/* JADX INFO: loaded from: classes2.dex */
public class C5705al implements ShakeViewContainer {

    /* JADX INFO: renamed from: a */
    private RelativeLayout f21045a;

    /* JADX INFO: renamed from: b */
    private IOAdEventListener f21046b;

    public C5705al(RelativeLayout relativeLayout, IOAdEventListener iOAdEventListener) {
        this.f21045a = relativeLayout;
        this.f21046b = iOAdEventListener;
    }

    @Override // com.baidu.mobads.sdk.api.ShakeViewContainer
    public RelativeLayout getContainer() {
        return this.f21045a;
    }

    @Override // com.baidu.mobads.sdk.api.ShakeViewContainer
    public void resume() {
        IOAdEventListener iOAdEventListener = this.f21046b;
        if (iOAdEventListener != null) {
            iOAdEventListener.run(new a("resume"));
        }
    }

    @Override // com.baidu.mobads.sdk.api.ShakeViewContainer
    public void pause() {
        IOAdEventListener iOAdEventListener = this.f21046b;
        if (iOAdEventListener != null) {
            iOAdEventListener.run(new a("pause"));
        }
    }

    @Override // com.baidu.mobads.sdk.api.ShakeViewContainer
    public void destroy() {
        IOAdEventListener iOAdEventListener = this.f21046b;
        if (iOAdEventListener != null) {
            iOAdEventListener.run(new a("destroy"));
        }
        this.f21046b = null;
        this.f21045a = null;
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.al$a */
    public static class a implements IOAdEvent {

        /* JADX INFO: renamed from: a */
        private final String f21047a;

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public int getCode() {
            return 0;
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public Map<String, Object> getData() {
            return null;
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public Object getTarget() {
            return null;
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public void setTarget(Object obj) {
        }

        public a(String str) {
            this.f21047a = str;
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public String getType() {
            return "native_shake";
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEvent
        public String getMessage() {
            return this.f21047a;
        }
    }
}
