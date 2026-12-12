package com.agentmonitor;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$NewAgentDialog$2$1$1$1", f = "MainActivity.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$NewAgentDialog$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $cwd$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<Hub> $hub$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ Function0<Unit> $onStarted;
    final /* synthetic */ MutableState<String> $profile$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$NewAgentDialog$2$1$1$1(MutableState<Hub> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Function0<Unit> function0, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, Continuation<? super MainActivityKt$NewAgentDialog$2$1$1$1> continuation) {
        super(2, continuation);
        this.$hub$delegate = mutableState;
        this.$name$delegate = mutableState2;
        this.$profile$delegate = mutableState3;
        this.$cwd$delegate = mutableState4;
        this.$onStarted = function0;
        this.$error$delegate = mutableState5;
        this.$busy$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$NewAgentDialog$2$1$1$1 mainActivityKt$NewAgentDialog$2$1$1$1 = new MainActivityKt$NewAgentDialog$2$1$1$1(this.$hub$delegate, this.$name$delegate, this.$profile$delegate, this.$cwd$delegate, this.$onStarted, this.$error$delegate, this.$busy$delegate, continuation);
        mainActivityKt$NewAgentDialog$2$1$1$1.L$0 = obj;
        return mainActivityKt$NewAgentDialog$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$NewAgentDialog$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM6687constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableState<Hub> mutableState = this.$hub$delegate;
                    MutableState<String> mutableState2 = this.$name$delegate;
                    MutableState<String> mutableState3 = this.$profile$delegate;
                    MutableState<String> mutableState4 = this.$cwd$delegate;
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    Hub hubNewAgentDialog$lambda$42 = MainActivityKt.NewAgentDialog$lambda$42(mutableState);
                    String strNewAgentDialog$lambda$51 = MainActivityKt.NewAgentDialog$lambda$51(mutableState2);
                    String strNewAgentDialog$lambda$48 = MainActivityKt.NewAgentDialog$lambda$48(mutableState3);
                    String strNewAgentDialog$lambda$54 = MainActivityKt.NewAgentDialog$lambda$54(mutableState4);
                    this.label = 1;
                    if (api.start(hubNewAgentDialog$lambda$42, strNewAgentDialog$lambda$51, strNewAgentDialog$lambda$48, strNewAgentDialog$lambda$54, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM6687constructorimpl = Result.m6687constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6687constructorimpl = Result.m6687constructorimpl(ResultKt.createFailure(th));
        }
        Function0<Unit> function0 = this.$onStarted;
        if (Result.m6694isSuccessimpl(objM6687constructorimpl)) {
            function0.invoke();
        }
        MutableState<String> mutableState5 = this.$error$delegate;
        MutableState<Boolean> mutableState6 = this.$busy$delegate;
        Throwable it = Result.m6690exceptionOrNullimpl(objM6687constructorimpl);
        if (it != null) {
            mutableState5.setValue(it.getMessage());
            MainActivityKt.NewAgentDialog$lambda$61(mutableState6, false);
        }
        return Unit.INSTANCE;
    }
}
