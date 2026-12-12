package com.agentmonitor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Remote.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"parseRemote", "Lcom/agentmonitor/RemoteInfo;", "info", "Lorg/json/JSONObject;", "host", "", "Lcom/agentmonitor/Hub;", "getHost", "(Lcom/agentmonitor/Hub;)Ljava/lang/String;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RemoteKt {
    public static final RemoteInfo parseRemote(JSONObject info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject it = info.optJSONObject("remote");
        if (it == null) {
            return null;
        }
        boolean zOptBoolean = it.optBoolean("rdp");
        boolean zOptBoolean2 = it.optBoolean("moonlight");
        String strOptString = it.isNull("tailscale_ip") ? null : it.optString("tailscale_ip");
        String strOptString2 = it.optString("os");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        return new RemoteInfo(zOptBoolean, zOptBoolean2, strOptString, strOptString2);
    }

    public static final String getHost(Hub $this$host) {
        Intrinsics.checkNotNullParameter($this$host, "<this>");
        return StringsKt.substringBeforeLast$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default($this$host.getBase(), "://", (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null), ':', (String) null, 2, (Object) null);
    }
}
