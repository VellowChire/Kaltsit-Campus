package com.tmall.campus.course.base.utils;

import com.tmall.campus.course.CourseConstants;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterDateUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/course/base/utils/SemesterDateUtils;", "", "()V", "convertDateFormat", "", "dateString", "getStartDate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStartDateSync", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SemesterDateUtils {

    @NotNull
    public static final SemesterDateUtils INSTANCE = new SemesterDateUtils();

    /* JADX INFO: renamed from: com.tmall.campus.course.base.utils.SemesterDateUtils$getStartDate$1 */
    /* JADX INFO: compiled from: SemesterDateUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.base.utils.SemesterDateUtils", m86453f = "SemesterDateUtils.kt", m86454i = {0}, m86455l = {22}, m86456m = "getStartDate", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C220261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C220261(Continuation<? super C220261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemesterDateUtils.this.getStartDate(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getStartDate(@NotNull Continuation<? super String> continuation) {
        C220261 c220261;
        SemesterDateUtils semesterDateUtils;
        if (continuation instanceof C220261) {
            c220261 = (C220261) continuation;
            int i = c220261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220261.label = i - Integer.MIN_VALUE;
            } else {
                c220261 = new C220261(continuation);
            }
        }
        Object objLoadSemesterInfo$default = c220261.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220261.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLoadSemesterInfo$default);
                SemesterInfoManager semesterInfoManager = SemesterInfoManager.INSTANCE;
                c220261.L$0 = this;
                c220261.label = 1;
                objLoadSemesterInfo$default = SemesterInfoManager.loadSemesterInfo$default(semesterInfoManager, false, c220261, 1, null);
                if (objLoadSemesterInfo$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                semesterDateUtils = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                semesterDateUtils = (SemesterDateUtils) c220261.L$0;
                ResultKt.throwOnFailure(objLoadSemesterInfo$default);
            }
            SemesterInfo semesterInfo = (SemesterInfo) objLoadSemesterInfo$default;
            String startDate = semesterInfo != null ? semesterInfo.getStartDate() : null;
            if (startDate != null && startDate.length() != 0) {
                return semesterDateUtils.convertDateFormat(startDate);
            }
            return CourseConstants.INSTANCE.getSTART_DATE();
        } catch (Exception unused) {
            return CourseConstants.INSTANCE.getSTART_DATE();
        }
    }

    @NotNull
    public final String getStartDateSync() {
        try {
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            String startDate = currentSemesterInfo != null ? currentSemesterInfo.getStartDate() : null;
            if (startDate != null && startDate.length() != 0) {
                return convertDateFormat(startDate);
            }
            return CourseConstants.INSTANCE.getSTART_DATE();
        } catch (Exception unused) {
            return CourseConstants.INSTANCE.getSTART_DATE();
        }
    }

    public final String convertDateFormat(String dateString) {
        try {
            SimpleDateFormat[] simpleDateFormatArr = {new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()), new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault())};
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.M.d", Locale.getDefault());
            for (int i = 0; i < 2; i++) {
                try {
                    Date date = simpleDateFormatArr[i].parse(dateString);
                    if (date != null) {
                        String str = simpleDateFormat.format(date);
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        return str;
                    }
                    continue;
                } catch (Exception unused) {
                }
            }
            return CourseConstants.INSTANCE.getSTART_DATE();
        } catch (Exception unused2) {
            return CourseConstants.INSTANCE.getSTART_DATE();
        }
    }
}
