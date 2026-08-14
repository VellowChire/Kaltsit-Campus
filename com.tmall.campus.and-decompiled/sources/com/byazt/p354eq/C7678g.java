package com.byazt.p354eq;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.fim.C7774dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p321de.C7499vf;
import com.byazt.p639ru.AbstractC9845dt;
import com.byazt.p639ru.AbstractC9846t;
import com.byazt.p639ru.AbstractC9847vf;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.InterfaceC10159a;
import com.byazt.p688tw.InterfaceC10168mj;
import com.byazt.p701ul.C10230a;
import com.byazt.p701ul.C10232t;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.eq.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 27, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7678g extends AbstractC9847vf {

    /* JADX INFO: renamed from: vf */
    public final AbstractC10288t f32725vf;

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void registerView(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7774dt c7774dt) {
    }

    public C7678g(AbstractC10288t abstractC10288t) {
        this.f32725vf = abstractC10288t;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getTitle() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdTitle();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getDescription() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdDescription();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getIconUrl() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getIconUrl();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getImageUrl() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageUrl();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getActionText() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getActionText();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public double getStarRating() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getStarRating();
        }
        return 0.0d;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public List<String> getImageList() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getImages();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public String getSource() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getSource();
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public int getAdImageMode() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageMode();
        }
        return -1;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public int getInteractionType() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getInteractionType();
        }
        return -1;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9845dt getNativeAdAppInfo() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t == null || !abstractC10288t.hasAppInfo()) {
            return null;
        }
        C7499vf c7499vf = new C7499vf();
        c7499vf.m32069dt(this.f32725vf.getAppName());
        c7499vf.m32073i(this.f32725vf.getAuthorName());
        c7499vf.m32079vf(this.f32725vf.getPackageSizeBytes());
        c7499vf.m32083w(this.f32725vf.getPermissionsUrl());
        c7499vf.m32075mj(this.f32725vf.getPrivacyAgreement());
        c7499vf.m32085y(this.f32725vf.getVersionName());
        c7499vf.m32081vf(this.f32725vf.getPermissionsMap());
        c7499vf.m32067a(this.f32725vf.getAppInfoExtra());
        c7499vf.m32077t(this.f32725vf.getFunctionDescUrl());
        c7499vf.m32080vf(this.f32725vf.getRegUrl());
        c7499vf.m32066a(this.f32725vf.getRegNumber());
        return new C10232t(c7499vf);
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public boolean hasDislike() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.hasDislike();
        }
        return false;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9846t getDislikeDialog(Activity activity) {
        AbstractC10288t abstractC10288t;
        if (activity == null || (abstractC10288t = this.f32725vf) == null) {
            return null;
        }
        return new C10230a(m33306vf(activity, abstractC10288t));
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9846t getDislikeDialog(Activity activity, Map<String, Object> map) {
        AbstractC10288t abstractC10288t;
        if (activity == null || map == null || (abstractC10288t = this.f32725vf) == null) {
            return null;
        }
        return new C10230a(m33306vf(activity, abstractC10288t));
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC10159a m33306vf(Activity activity, AbstractC10288t abstractC10288t) {
        final AbstractC9904mj dislikeDialog = abstractC10288t.getDislikeDialog(activity);
        return new InterfaceC10159a() { // from class: com.byazt.eq.g.1
            @Override // com.byazt.p688tw.InterfaceC10159a
            /* JADX INFO: renamed from: vf */
            public void mo31605vf() {
                AbstractC9904mj abstractC9904mj = dislikeDialog;
                if (abstractC9904mj != null) {
                    abstractC9904mj.showDislikeDialog();
                }
            }

            @Override // com.byazt.p688tw.InterfaceC10159a
            /* JADX INFO: renamed from: vf */
            public void mo31606vf(final InterfaceC10168mj interfaceC10168mj) {
                AbstractC9904mj abstractC9904mj = dislikeDialog;
                if (abstractC9904mj != null) {
                    abstractC9904mj.setDislikeInteractionCallback(new C8151vf(null) { // from class: com.byazt.eq.g.1.1
                        @Override // com.byazt.hqs.C8151vf
                        /* JADX INFO: renamed from: vf */
                        public void mo31608vf() {
                            InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                            if (interfaceC10168mj2 != null) {
                                interfaceC10168mj2.mo49586a();
                            }
                        }

                        @Override // com.byazt.hqs.C8151vf
                        /* JADX INFO: renamed from: vf */
                        public void mo31585vf(int i, String str, boolean z) {
                            InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                            if (interfaceC10168mj2 != null) {
                                interfaceC10168mj2.mo49588vf(i, str);
                            }
                        }

                        @Override // com.byazt.hqs.C8151vf
                        /* JADX INFO: renamed from: a */
                        public void mo31607a() {
                            InterfaceC10168mj interfaceC10168mj2 = interfaceC10168mj;
                            if (interfaceC10168mj2 != null) {
                                interfaceC10168mj2.mo49587vf();
                            }
                        }
                    });
                }
            }
        };
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeCallback(activity, c8151vf);
        }
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeDialog(dialog, numArr);
        }
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9904mj getDislikeDialog2(Activity activity) {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(activity);
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(dialog, numArr);
        }
        return null;
    }

    @Override // com.byazt.p639ru.AbstractC9847vf
    public AbstractC9896dt getDislikeInfo() {
        AbstractC10288t abstractC10288t = this.f32725vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeInfo();
        }
        return null;
    }
}
