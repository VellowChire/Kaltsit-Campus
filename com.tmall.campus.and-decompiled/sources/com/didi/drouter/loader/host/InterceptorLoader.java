package com.didi.drouter.loader.host;

import com.didi.drouter.proxy.C11521x881a7246;
import com.didi.drouter.proxy.com_tmall_campus_ainote_audio_AudioRecordPermissionInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_community_message_MessageDetailsInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_community_post_LocalStudentAuthInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_messager_ChatDetailsInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_ElemeLoginInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_LocalLoginInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_LocalTBBindInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_LoginInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_StudentAuthInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_TBBindInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_TBTrustLoginInterceptor;
import com.didi.drouter.proxy.com_tmall_campus_user_intercepter_ThirdServiceInterceptor;
import com.didi.drouter.store.MetaLoader;
import com.didi.drouter.store.RouterMeta;
import com.tmall.campus.ainote.audio.AudioRecordPermissionInterceptor;
import com.tmall.campus.assistant.session.interceptor.AISessionInterceptor;
import com.tmall.campus.community.message.MessageDetailsInterceptor;
import com.tmall.campus.community.post.LocalStudentAuthInterceptor;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.user.intercepter.ElemeLoginInterceptor;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.user.intercepter.LocalTBBindInterceptor;
import com.tmall.campus.user.intercepter.LoginInterceptor;
import com.tmall.campus.user.intercepter.StudentAuthInterceptor;
import com.tmall.campus.user.intercepter.TBBindInterceptor;
import com.tmall.campus.user.intercepter.TBTrustLoginInterceptor;
import com.tmall.campus.user.intercepter.ThirdServiceInterceptor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class InterceptorLoader extends MetaLoader {
    @Override // com.didi.drouter.store.MetaLoader
    public void load(Map map) {
        map.put(AudioRecordPermissionInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(AudioRecordPermissionInterceptor.class, new com_tmall_campus_ainote_audio_AudioRecordPermissionInterceptor(), 1, false, 0));
        map.put(AISessionInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(AISessionInterceptor.class, new C11521x881a7246(), 1, false, 0));
        map.put(MessageDetailsInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(MessageDetailsInterceptor.class, new com_tmall_campus_community_message_MessageDetailsInterceptor(), 1, false, 0));
        map.put(LocalStudentAuthInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(LocalStudentAuthInterceptor.class, new com_tmall_campus_community_post_LocalStudentAuthInterceptor(), 2, false, 0));
        map.put(ChatDetailsInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(ChatDetailsInterceptor.class, new com_tmall_campus_messager_ChatDetailsInterceptor(), 1, false, 0));
        map.put(ElemeLoginInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(ElemeLoginInterceptor.class, new com_tmall_campus_user_intercepter_ElemeLoginInterceptor(), 1, true, 0));
        map.put(LocalLoginInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(LocalLoginInterceptor.class, new com_tmall_campus_user_intercepter_LocalLoginInterceptor(), 4, false, 0));
        map.put(LocalTBBindInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(LocalTBBindInterceptor.class, new com_tmall_campus_user_intercepter_LocalTBBindInterceptor(), 3, false, 0));
        map.put(LoginInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(LoginInterceptor.class, new com_tmall_campus_user_intercepter_LoginInterceptor(), 4, true, 0));
        map.put(StudentAuthInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(StudentAuthInterceptor.class, new com_tmall_campus_user_intercepter_StudentAuthInterceptor(), 2, true, 0));
        map.put(TBBindInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(TBBindInterceptor.class, new com_tmall_campus_user_intercepter_TBBindInterceptor(), 3, true, 0));
        map.put(TBTrustLoginInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(TBTrustLoginInterceptor.class, new com_tmall_campus_user_intercepter_TBTrustLoginInterceptor(), 2, false, 0));
        map.put(ThirdServiceInterceptor.class, RouterMeta.build(RouterMeta.INTERCEPTOR).assembleInterceptor(ThirdServiceInterceptor.class, new com_tmall_campus_user_intercepter_ThirdServiceInterceptor(), 1, true, 0));
    }
}
