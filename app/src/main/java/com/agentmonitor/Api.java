package com.agentmonitor;

import androidx.autofill.HintConstants;
import androidx.compose.material3.MenuKt;
import androidx.compose.runtime.ComposerKt;
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016J.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010!J&\u0010\"\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J&\u0010'\u001a\u00020(2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J>\u0010*\u001a\u00020+2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0-J\u001e\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020%J\u0016\u00103\u001a\u00020%2\u0006\u00100\u001a\u00020+2\u0006\u00104\u001a\u00020\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/agentmonitor/Api;", "", "<init>", "()V", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "JSON", "Lokhttp3/MediaType;", "req", "Lokhttp3/Request$Builder;", "hub", "Lcom/agentmonitor/Hub;", "path", "", NotificationCompat.CATEGORY_CALL, "request", "Lokhttp3/Request;", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "info", "Lorg/json/JSONObject;", "(Lcom/agentmonitor/Hub;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agents", "", "Lcom/agentmonitor/AgentSummary;", "stats", "Lcom/agentmonitor/HubStats;", "start", "", HintConstants.AUTOFILL_HINT_NAME, "profile", "cwd", "(Lcom/agentmonitor/Hub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "agentId", "remove", "", "(Lcom/agentmonitor/Hub;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screen", "Lcom/agentmonitor/Screen;", "history", "connect", "Lokhttp3/WebSocket;", "onMessage", "Lkotlin/Function1;", "onClosed", "sendText", "ws", "text", "submit", "sendKey", "key", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Api {
    public static final Api INSTANCE = new Api();
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(5, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).pingInterval(20, TimeUnit.SECONDS).build();
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json");
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.agentmonitor.Api$agents$1, reason: invalid class name */
    /* JADX INFO: compiled from: Data.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.Api", f = "Data.kt", i = {0}, l = {114}, m = "agents", n = {"hub"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Api.this.agents(null, this);
        }
    }

    /* JADX INFO: renamed from: com.agentmonitor.Api$info$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Data.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.Api", f = "Data.kt", i = {}, l = {111}, m = "info", n = {}, s = {})
    static final class C05751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05751(Continuation<? super C05751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Api.this.info(null, this);
        }
    }

    /* JADX INFO: renamed from: com.agentmonitor.Api$screen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Data.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.Api", f = "Data.kt", i = {0}, l = {147}, m = "screen", n = {"hub"}, s = {"L$0"})
    static final class C05761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05761(Continuation<? super C05761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Api.this.screen(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.agentmonitor.Api$stats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Data.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.Api", f = "Data.kt", i = {}, l = {MenuKt.InTransitionDuration}, m = "stats", n = {}, s = {})
    static final class C05771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05771(Continuation<? super C05771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Api.this.stats(null, this);
        }
    }

    private Api() {
    }

    public final OkHttpClient getHttp() {
        return http;
    }

    private final Request.Builder req(Hub hub, String path) {
        return new Request.Builder().url(hub.getBase() + path).header("Authorization", "Bearer " + hub.getToken());
    }

    /* JADX INFO: renamed from: com.agentmonitor.Api$call$2, reason: invalid class name */
    /* JADX INFO: compiled from: Data.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.Api$call$2", f = "Data.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Request $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Response responseExecute = Api.INSTANCE.getHttp().newCall(this.$request).execute();
                    try {
                        Response r = responseExecute;
                        ResponseBody responseBodyBody = r.body();
                        String body = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (body == null) {
                            body = "";
                        }
                        if (r.isSuccessful()) {
                            CloseableKt.closeFinally(responseExecute, null);
                            return body;
                        }
                        throw new HubException("HTTP " + r.code() + ": " + StringsKt.take(body, ComposerKt.invocationKey));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(responseExecute, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object call(Request request, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(request, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object info(Hub hub, Continuation<? super JSONObject> continuation) {
        C05751 c05751;
        Object objCall;
        if (continuation instanceof C05751) {
            c05751 = (C05751) continuation;
            if ((c05751.label & Integer.MIN_VALUE) != 0) {
                c05751.label -= Integer.MIN_VALUE;
            } else {
                c05751 = new C05751(continuation);
            }
        } else {
            c05751 = new C05751(continuation);
        }
        Object $result = c05751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Request requestBuild = req(hub, "/api/info").build();
                c05751.label = 1;
                objCall = call(requestBuild, c05751);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return new JSONObject((String) objCall);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object agents(Hub hub, Continuation<? super List<AgentSummary>> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        Object objCall;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Request requestBuild = req(hub, "/api/agents").build();
                anonymousClass1.L$0 = hub;
                anonymousClass1.label = 1;
                objCall = call(requestBuild, anonymousClass1);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                hub = (Hub) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONArray arr = new JSONArray((String) objCall);
        Iterable $this$map$iv = RangesKt.until(0, arr.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            JSONObject jSONObject = arr.getJSONObject(item$iv$iv);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            destination$iv$iv.add(DataKt.parseSummary(hub, jSONObject));
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[Catch: all -> 0x003d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003d, blocks: (B:13:0x0038, B:24:0x0075, B:31:0x00a7), top: B:70:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[Catch: all -> 0x003d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x003d, blocks: (B:13:0x0038, B:24:0x0075, B:31:0x00a7), top: B:70:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc A[Catch: all -> 0x01c8, TryCatch #1 {all -> 0x01c8, blocks: (B:22:0x0062, B:28:0x0089, B:29:0x00a1, B:33:0x00bf, B:35:0x00cc, B:36:0x00e4, B:38:0x00ea, B:18:0x0049), top: B:68:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea A[Catch: all -> 0x01c8, TRY_LEAVE, TryCatch #1 {all -> 0x01c8, blocks: (B:22:0x0062, B:28:0x0089, B:29:0x00a1, B:33:0x00bf, B:35:0x00cc, B:36:0x00e4, B:38:0x00ea, B:18:0x0049), top: B:68:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x012a A[Catch: all -> 0x01c6, LOOP:2: B:41:0x0124->B:43:0x012a, LOOP_END, TryCatch #0 {all -> 0x01c6, blocks: (B:40:0x010a, B:41:0x0124, B:43:0x012a, B:44:0x0166, B:45:0x017d, B:47:0x0191, B:49:0x019e, B:51:0x01a5, B:53:0x01b2, B:55:0x01b9, B:46:0x0189), top: B:66:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0189 A[Catch: all -> 0x01c6, TryCatch #0 {all -> 0x01c6, blocks: (B:40:0x010a, B:41:0x0124, B:43:0x012a, B:44:0x0166, B:45:0x017d, B:47:0x0191, B:49:0x019e, B:51:0x01a5, B:53:0x01b2, B:55:0x01b9, B:46:0x0189), top: B:66:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:49:0x019e A[Catch: all -> 0x01c6, TryCatch #0 {all -> 0x01c6, blocks: (B:40:0x010a, B:41:0x0124, B:43:0x012a, B:44:0x0166, B:45:0x017d, B:47:0x0191, B:49:0x019e, B:51:0x01a5, B:53:0x01b2, B:55:0x01b9, B:46:0x0189), top: B:66:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b2 A[Catch: all -> 0x01c6, TryCatch #0 {all -> 0x01c6, blocks: (B:40:0x010a, B:41:0x0124, B:43:0x012a, B:44:0x0166, B:45:0x017d, B:47:0x0191, B:49:0x019e, B:51:0x01a5, B:53:0x01b2, B:55:0x01b9, B:46:0x0189), top: B:66:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object stats(Hub hub, Continuation<? super HubStats> continuation) {
        C05771 c05771;
        Object objCall;
        Object objM6687constructorimpl;
        HubStats hubStats;
        JSONObject root;
        JSONObject o;
        double skew;
        LinkedHashMap result$iv;
        JSONObject act;
        Map mapEmptyMap;
        double it;
        double d;
        double it2;
        double d2;
        LinkedHashMap result$iv2;
        JSONArray runs;
        Collection destination$iv$iv;
        int $i$f$mapTo;
        Iterator<Integer> it3;
        if (continuation instanceof C05771) {
            c05771 = (C05771) continuation;
            if ((c05771.label & Integer.MIN_VALUE) != 0) {
                c05771.label -= Integer.MIN_VALUE;
            } else {
                c05771 = new C05771(continuation);
            }
        } else {
            c05771 = new C05771(continuation);
        }
        Object $result = c05771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05771.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Api $this$stats_u24lambda_u248 = this;
                    Request requestBuild = $this$stats_u24lambda_u248.req(hub, "/api/stats").build();
                    c05771.label = 1;
                    objCall = $this$stats_u24lambda_u248.call(requestBuild, c05771);
                    if (objCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    root = new JSONObject((String) objCall);
                    o = root.getJSONObject("work_seconds");
                    if (root.has("now")) {
                        skew = (System.currentTimeMillis() / 1000.0d) - root.getDouble("now");
                    } else {
                        skew = 0.0d;
                    }
                    Iterator<String> itKeys = o.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    Sequence $this$associateWithTo$iv$iv = SequencesKt.asSequence(itKeys);
                    result$iv = new LinkedHashMap();
                    for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
                        result$iv.put(element$iv$iv, Boxing.boxDouble(o.getDouble((String) element$iv$iv)));
                    }
                    LinkedHashMap linkedHashMap = result$iv;
                    act = root.optJSONObject("activity");
                    try {
                        if (act != null) {
                            Iterator<String> itKeys2 = act.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                            Sequence $this$associateWithTo$iv$iv2 = SequencesKt.asSequence(itKeys2);
                            result$iv2 = new LinkedHashMap();
                            for (Object element$iv$iv2 : $this$associateWithTo$iv$iv2) {
                                LinkedHashMap linkedHashMap2 = result$iv2;
                                String key = (String) element$iv$iv2;
                                runs = act.getJSONArray(key);
                                JSONObject act2 = act;
                                C05771 c05772 = c05771;
                                Iterable $this$map$iv = RangesKt.until(0, runs.length());
                                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                $i$f$mapTo = 0;
                                it3 = $this$map$iv.iterator();
                                while (it3.hasNext()) {
                                    JSONArray r = runs.getJSONArray(((IntIterator) it3).nextInt());
                                    destination$iv$iv.add(TuplesKt.to(Boxing.boxInt(r.getInt(0)), Boxing.boxInt(r.getInt(1))));
                                    $i$f$mapTo = $i$f$mapTo;
                                    runs = runs;
                                }
                                linkedHashMap2.put(element$iv$iv2, (List) destination$iv$iv);
                                act = act2;
                                c05771 = c05772;
                                break;
                            }
                            mapEmptyMap = result$iv2;
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        it = root.optDouble("last_work", 0.0d);
                        if (it > 0.0d) {
                            d = it + skew;
                        } else {
                            d = 0.0d;
                        }
                        it2 = root.optDouble("resumed_after_gap", 0.0d);
                        if (it2 > 0.0d) {
                            d2 = it2 + skew;
                        } else {
                            d2 = 0.0d;
                        }
                        objM6687constructorimpl = Result.m6687constructorimpl(new HubStats(linkedHashMap, mapEmptyMap, d, d2));
                        break;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM6687constructorimpl = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    }
                    hubStats = new HubStats(null, null, 0.0d, 0.0d, 15, null);
                    if (Result.m6693isFailureimpl(objM6687constructorimpl)) {
                        return hubStats;
                    }
                    return objM6687constructorimpl;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM6687constructorimpl = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    hubStats = new HubStats(null, null, 0.0d, 0.0d, 15, null);
                    if (Result.m6693isFailureimpl(objM6687constructorimpl)) {
                        return hubStats;
                    }
                    return objM6687constructorimpl;
                }
            case 1:
                try {
                    ResultKt.throwOnFailure($result);
                    objCall = $result;
                    root = new JSONObject((String) objCall);
                    o = root.getJSONObject("work_seconds");
                    if (root.has("now")) {
                        skew = (System.currentTimeMillis() / 1000.0d) - root.getDouble("now");
                    } else {
                        skew = 0.0d;
                    }
                    Iterator<String> itKeys3 = o.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    Sequence $this$associateWithTo$iv$iv3 = SequencesKt.asSequence(itKeys3);
                    result$iv = new LinkedHashMap();
                    while (r17.hasNext()) {
                        result$iv.put(element$iv$iv, Boxing.boxDouble(o.getDouble((String) element$iv$iv)));
                    }
                    LinkedHashMap linkedHashMap3 = result$iv;
                    act = root.optJSONObject("activity");
                    if (act != null) {
                        Iterator<String> itKeys4 = act.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys4, "keys(...)");
                        Sequence $this$associateWithTo$iv$iv4 = SequencesKt.asSequence(itKeys4);
                        result$iv2 = new LinkedHashMap();
                        while (r15.hasNext()) {
                            LinkedHashMap linkedHashMap4 = result$iv2;
                            String key2 = (String) element$iv$iv2;
                            runs = act.getJSONArray(key2);
                            JSONObject act3 = act;
                            C05771 c05773 = c05771;
                            Iterable $this$map$iv2 = RangesKt.until(0, runs.length());
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            $i$f$mapTo = 0;
                            it3 = $this$map$iv2.iterator();
                            while (it3.hasNext()) {
                                JSONArray r2 = runs.getJSONArray(((IntIterator) it3).nextInt());
                                destination$iv$iv.add(TuplesKt.to(Boxing.boxInt(r2.getInt(0)), Boxing.boxInt(r2.getInt(1))));
                                $i$f$mapTo = $i$f$mapTo;
                                runs = runs;
                            }
                            linkedHashMap4.put(element$iv$iv2, (List) destination$iv$iv);
                            act = act3;
                            c05771 = c05773;
                            break;
                        }
                        mapEmptyMap = result$iv2;
                    } else {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    it = root.optDouble("last_work", 0.0d);
                    if (it > 0.0d) {
                        d = it + skew;
                    } else {
                        d = 0.0d;
                    }
                    it2 = root.optDouble("resumed_after_gap", 0.0d);
                    if (it2 > 0.0d) {
                        d2 = it2 + skew;
                    } else {
                        d2 = 0.0d;
                    }
                    objM6687constructorimpl = Result.m6687constructorimpl(new HubStats(linkedHashMap3, mapEmptyMap, d, d2));
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM6687constructorimpl = Result.m6687constructorimpl(ResultKt.createFailure(th));
                    hubStats = new HubStats(null, null, 0.0d, 0.0d, 15, null);
                    if (Result.m6693isFailureimpl(objM6687constructorimpl)) {
                        return hubStats;
                    }
                    return objM6687constructorimpl;
                }
                hubStats = new HubStats(null, null, 0.0d, 0.0d, 15, null);
                if (Result.m6693isFailureimpl(objM6687constructorimpl)) {
                    return hubStats;
                }
                return objM6687constructorimpl;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object start(Hub hub, String name, String profile, String cwd, Continuation<? super Unit> continuation) throws JSONException {
        JSONObject body = new JSONObject().put(HintConstants.AUTOFILL_HINT_NAME, name).put("profile", profile).put("cwd", cwd);
        Request.Builder builderReq = req(hub, "/api/agents");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objCall = call(builderReq.post(companion.create(string, JSON)).build(), continuation);
        return objCall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCall : Unit.INSTANCE;
    }

    public final Object stop(Hub hub, String str, boolean z, Continuation<? super Unit> continuation) {
        Object objCall = call(Request.Builder.delete$default(req(hub, "/api/agents/" + str + "?remove=" + (z ? 1 : 0)), null, 1, null).build(), continuation);
        return objCall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCall : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object screen(Hub hub, String str, boolean history, Continuation<? super Screen> continuation) throws JSONException {
        C05761 c05761;
        Object objCall;
        if (continuation instanceof C05761) {
            c05761 = (C05761) continuation;
            if ((c05761.label & Integer.MIN_VALUE) != 0) {
                c05761.label -= Integer.MIN_VALUE;
            } else {
                c05761 = new C05761(continuation);
            }
        } else {
            c05761 = new C05761(continuation);
        }
        Object $result = c05761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c05761.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Request requestBuild = req(hub, "/api/agents/" + str + "?history=" + (history ? 1 : 0)).build();
                c05761.L$0 = hub;
                c05761.label = 1;
                objCall = call(requestBuild, c05761);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                hub = (Hub) c05761.L$0;
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject o = new JSONObject((String) objCall);
        AgentSummary summary = DataKt.parseSummary(hub, o);
        String strOptString = o.optString("text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return new Screen(summary, strOptString, o.optInt("version"));
    }

    public final WebSocket connect(Hub hub, String agentId, final Function1<? super JSONObject, Unit> onMessage, final Function1<? super String, Unit> onClosed) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(agentId, "agentId");
        Intrinsics.checkNotNullParameter(onMessage, "onMessage");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        String wsUrl = StringsKt.replaceFirst$default(hub.getBase(), "http", "ws", false, 4, (Object) null) + "/api/agents/" + agentId + "/ws";
        Request request = new Request.Builder().url(wsUrl).header("Authorization", "Bearer " + hub.getToken()).build();
        return http.newWebSocket(request, new WebSocketListener() { // from class: com.agentmonitor.Api.connect.1
            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                onMessage.invoke(new JSONObject(text));
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                Function1<String, Unit> function1 = onClosed;
                String message = t.getMessage();
                if (message == null) {
                    message = "connection failed";
                }
                function1.invoke(message);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                onClosed.invoke("closed");
            }
        });
    }

    public final boolean sendText(WebSocket ws, String text, boolean submit) {
        Intrinsics.checkNotNullParameter(ws, "ws");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = new JSONObject().put("text", text).put("submit", submit).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ws.send(string);
    }

    public final boolean sendKey(WebSocket ws, String key) {
        Intrinsics.checkNotNullParameter(ws, "ws");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = new JSONObject().put("key", key).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ws.send(string);
    }
}
