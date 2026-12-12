package com.agentmonitor;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/agentmonitor/Hub;", "Lkotlin/Result;", "", "Lcom/agentmonitor/AgentSummary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.WorldModel$refresh$2$res$1$1", f = "World.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
final class WorldModel$refresh$2$res$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Hub, ? extends Result<? extends List<? extends AgentSummary>>>>, Object> {
    final /* synthetic */ Hub $hub;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorldModel$refresh$2$res$1$1(Hub hub, Continuation<? super WorldModel$refresh$2$res$1$1> continuation) {
        super(2, continuation);
        this.$hub = hub;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorldModel$refresh$2$res$1$1 worldModel$refresh$2$res$1$1 = new WorldModel$refresh$2$res$1$1(this.$hub, continuation);
        worldModel$refresh$2$res$1$1.L$0 = obj;
        return worldModel$refresh$2$res$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Hub, ? extends Result<? extends List<? extends AgentSummary>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Hub, ? extends Result<? extends List<AgentSummary>>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Hub, ? extends Result<? extends List<AgentSummary>>>> continuation) {
        return ((WorldModel$refresh$2$res$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Hub hub;
        Hub hub2;
        Object $result2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                hub = this.$hub;
                Hub hub3 = this.$hub;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    this.L$0 = hub;
                    this.label = 1;
                    Object objAgents = api.agents(hub3, this);
                    if (objAgents == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAgents;
                    try {
                        $result2 = Result.m6687constructorimpl((List) $result);
                        break;
                    } catch (Throwable th) {
                        hub2 = hub;
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        hub = hub2;
                        $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    }
                    return TuplesKt.to(hub, Result.m6686boximpl($result2));
                } catch (Throwable th2) {
                    th = th2;
                    hub2 = hub;
                    Result.Companion companion3 = Result.INSTANCE;
                    hub = hub2;
                    $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    return TuplesKt.to(hub, Result.m6686boximpl($result2));
                }
            case 1:
                hub2 = (Hub) this.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    hub = hub2;
                    $result2 = Result.m6687constructorimpl((List) $result);
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    hub = hub2;
                    $result2 = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    return TuplesKt.to(hub, Result.m6686boximpl($result2));
                }
                return TuplesKt.to(hub, Result.m6686boximpl($result2));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
