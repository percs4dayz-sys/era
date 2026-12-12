package com.agentmonitor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/agentmonitor/HubStats;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.WorldModel$refresh$2$stats$1$1", f = "World.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
final class WorldModel$refresh$2$stats$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HubStats>, Object> {
    final /* synthetic */ Hub $hub;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorldModel$refresh$2$stats$1$1(Hub hub, Continuation<? super WorldModel$refresh$2$stats$1$1> continuation) {
        super(2, continuation);
        this.$hub = hub;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorldModel$refresh$2$stats$1$1(this.$hub, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HubStats> continuation) {
        return ((WorldModel$refresh$2$stats$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objStats = Api.INSTANCE.stats(this.$hub, this);
                return objStats == coroutine_suspended ? coroutine_suspended : objStats;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
