package com.agentmonitor;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.agentmonitor.MainActivityKt$HubsScreen$1$1$1$1", f = "MainActivity.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$HubsScreen$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Hub $h;
    final /* synthetic */ SnapshotStateMap<String, String> $reach;
    final /* synthetic */ SnapshotStateMap<String, RemoteInfo> $remotes;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$HubsScreen$1$1$1$1(Hub hub, SnapshotStateMap<String, RemoteInfo> snapshotStateMap, SnapshotStateMap<String, String> snapshotStateMap2, Continuation<? super MainActivityKt$HubsScreen$1$1$1$1> continuation) {
        super(2, continuation);
        this.$h = hub;
        this.$remotes = snapshotStateMap;
        this.$reach = snapshotStateMap2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$HubsScreen$1$1$1$1 mainActivityKt$HubsScreen$1$1$1$1 = new MainActivityKt$HubsScreen$1$1$1$1(this.$h, this.$remotes, this.$reach, continuation);
        mainActivityKt$HubsScreen$1$1$1$1.L$0 = obj;
        return mainActivityKt$HubsScreen$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$HubsScreen$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Hub hub = this.$h;
                    Result.Companion companion = Result.INSTANCE;
                    Api api = Api.INSTANCE;
                    this.label = 1;
                    Object objInfo = api.info(hub, this);
                    if (objInfo == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objInfo;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m6687constructorimpl((JSONObject) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m6687constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        SnapshotStateMap<String, RemoteInfo> snapshotStateMap = this.$remotes;
        Hub hub2 = this.$h;
        SnapshotStateMap<String, String> snapshotStateMap2 = this.$reach;
        if (Result.m6694isSuccessimpl($result)) {
            snapshotStateMap.put(hub2.getId(), RemoteKt.parseRemote((JSONObject) $result));
            snapshotStateMap2.put(hub2.getId(), "online");
        }
        SnapshotStateMap<String, String> snapshotStateMap3 = this.$reach;
        Hub hub3 = this.$h;
        Throwable it = Result.m6690exceptionOrNullimpl($result);
        if (it != null) {
            snapshotStateMap3.put(hub3.getId(), "can't reach: " + it.getMessage());
        }
        return Unit.INSTANCE;
    }
}
