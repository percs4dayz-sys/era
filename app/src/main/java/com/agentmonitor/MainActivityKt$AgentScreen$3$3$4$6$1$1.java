package com.agentmonitor;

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
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$AgentScreen$3$3$4$6$1$1", f = "MainActivity.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$AgentScreen$3$3$4$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ Route.Agent $r;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$AgentScreen$3$3$4$6$1$1(Function0<Unit> function0, Route.Agent agent, Continuation<? super MainActivityKt$AgentScreen$3$3$4$6$1$1> continuation) {
        super(2, continuation);
        this.$onBack = function0;
        this.$r = agent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$AgentScreen$3$3$4$6$1$1 mainActivityKt$AgentScreen$3$3$4$6$1$1 = new MainActivityKt$AgentScreen$3$3$4$6$1$1(this.$onBack, this.$r, continuation);
        mainActivityKt$AgentScreen$3$3$4$6$1$1.L$0 = obj;
        return mainActivityKt$AgentScreen$3$3$4$6$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$AgentScreen$3$3$4$6$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Route.Agent agent = this.$r;
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    Hub hub = agent.getHub();
                    String agentId = agent.getAgentId();
                    this.label = 1;
                    if (api.stop(hub, agentId, true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Result.m6687constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6687constructorimpl(ResultKt.createFailure(th));
        }
        this.$onBack.invoke();
        return Unit.INSTANCE;
    }
}
