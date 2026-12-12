package com.agentmonitor;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"parseSummary", "Lcom/agentmonitor/AgentSummary;", "hub", "Lcom/agentmonitor/Hub;", "o", "Lorg/json/JSONObject;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DataKt {
    public static final AgentSummary parseSummary(Hub hub, JSONObject o) throws JSONException {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(o, "o");
        String string = o.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = o.optString("profile");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = o.optString("cwd");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = o.optString(NotificationCompat.CATEGORY_STATUS);
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String strOptString5 = o.isNull("exit_info") ? null : o.optString("exit_info");
        double dOptDouble = o.optDouble("last_output", 0.0d);
        String strOptString6 = o.optString("preview");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        return new AgentSummary(hub, string, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, dOptDouble, strOptString6);
    }
}
