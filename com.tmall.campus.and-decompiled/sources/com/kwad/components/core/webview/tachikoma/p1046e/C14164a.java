package com.kwad.components.core.webview.tachikoma.p1046e;

import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14164a {
    private List<Integer> auT;
    private final List<Integer> auU;

    public /* synthetic */ C14164a(byte b) {
        this();
    }

    private C14164a() {
        this.auT = new ArrayList();
        this.auU = Arrays.asList(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE), 184, 185, Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME), 199, 200);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.a$a */
    public static class a {
        private static final C14164a auY = new C14164a(0);
    }

    /* JADX INFO: renamed from: zA */
    public static C14164a m65237zA() {
        return a.auY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ck */
    public void m65236ck(int i) {
        if (this.auU.contains(Integer.valueOf(i))) {
            this.auT.add(Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bQ */
    public void m65235bQ(String str) {
        int iOptInt;
        try {
            iOptInt = new JSONObject(str).optInt("elementType");
        } catch (Exception unused) {
            iOptInt = Integer.MAX_VALUE;
        }
        if (this.auU.contains(Integer.valueOf(iOptInt))) {
            this.auT.add(Integer.valueOf(iOptInt));
        }
    }

    /* JADX INFO: renamed from: cl */
    public final void m65239cl(final int i) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.e.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14164a.this.m65236ck(i);
            }
        });
    }

    /* JADX INFO: renamed from: bR */
    public final void m65238bR(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.e.a.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14164a.this.m65235bQ(str);
            }
        });
    }

    /* JADX INFO: renamed from: zB */
    public final List<Integer> m65240zB() {
        return this.auT;
    }

    /* JADX INFO: renamed from: zC */
    public final void m65241zC() {
        this.auT.clear();
    }
}
