package com.agentmonitor;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$HubsScreen$1$1", f = "MainActivity.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$HubsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<Hub>> $hubs$delegate;
    final /* synthetic */ SnapshotStateMap<String, String> $reach;
    final /* synthetic */ SnapshotStateMap<String, RemoteInfo> $remotes;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Boolean> $tsUp$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$HubsScreen$1$1(MutableState<Boolean> mutableState, MutableState<List<Hub>> mutableState2, CoroutineScope coroutineScope, SnapshotStateMap<String, RemoteInfo> snapshotStateMap, SnapshotStateMap<String, String> snapshotStateMap2, Continuation<? super MainActivityKt$HubsScreen$1$1> continuation) {
        super(2, continuation);
        this.$tsUp$delegate = mutableState;
        this.$hubs$delegate = mutableState2;
        this.$scope = coroutineScope;
        this.$remotes = snapshotStateMap;
        this.$reach = snapshotStateMap2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$HubsScreen$1$1(this.$tsUp$delegate, this.$hubs$delegate, this.$scope, this.$remotes, this.$reach, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$HubsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            MainActivityKt.HubsScreen$lambda$86(this.$tsUp$delegate, Remote.INSTANCE.tailscaleUp());
            Iterable $this$forEach$iv = MainActivityKt.HubsScreen$lambda$70(this.$hubs$delegate);
            CoroutineScope coroutineScope = this.$scope;
            SnapshotStateMap<String, RemoteInfo> snapshotStateMap = this.$remotes;
            SnapshotStateMap<String, String> snapshotStateMap2 = this.$reach;
            for (Object element$iv : $this$forEach$iv) {
                Hub h = (Hub) element$iv;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$HubsScreen$1$1$1$1(h, snapshotStateMap, snapshotStateMap2, null), 3, null);
            }
            this.label = 1;
        } while (DelayKt.delay(5000L, (Continuation) this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
