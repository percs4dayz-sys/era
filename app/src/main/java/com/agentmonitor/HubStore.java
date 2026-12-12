package com.agentmonitor;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0002R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/agentmonitor/HubStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "load", "", "Lcom/agentmonitor/Hub;", "save", "", "hubs", "add", HintConstants.AUTOFILL_HINT_NAME, "", "url", "token", "remove", "id", "normalizeUrl", "raw", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HubStore {
    public static final int $stable = 8;
    private final SharedPreferences prefs;

    public HubStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("hubs", 0);
    }

    public final List<Hub> load() throws JSONException {
        JSONArray arr = new JSONArray(this.prefs.getString("hubs", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
        Iterable $this$map$iv = RangesKt.until(0, arr.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr.getJSONObject(item$iv$iv);
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = o.getString(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            JSONArray arr2 = arr;
            String string3 = o.getString("url");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = o.getString("token");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            destination$iv$iv.add(new Hub(string, string2, string3, string4));
            arr = arr2;
        }
        return (List) destination$iv$iv;
    }

    public final void save(List<Hub> hubs) {
        Intrinsics.checkNotNullParameter(hubs, "hubs");
        JSONArray arr = new JSONArray();
        List<Hub> $this$forEach$iv = hubs;
        for (Object element$iv : $this$forEach$iv) {
            Hub it = (Hub) element$iv;
            arr.put(new JSONObject().put("id", it.getId()).put(HintConstants.AUTOFILL_HINT_NAME, it.getName()).put("url", it.getUrl()).put("token", it.getToken()));
        }
        this.prefs.edit().putString("hubs", arr.toString()).apply();
    }

    public final void add(String name, String url, String token) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(token, "token");
        List<Hub> listLoad = load();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        save(CollectionsKt.plus((Collection<? extends Hub>) listLoad, new Hub(string, name, normalizeUrl(url), StringsKt.trim((CharSequence) token).toString())));
    }

    public final void remove(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filterNot$iv = load();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Hub it = (Hub) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        save((List) destination$iv$iv);
    }

    private final String normalizeUrl(String raw) {
        String u = StringsKt.trimEnd(StringsKt.trim((CharSequence) raw).toString(), '/');
        if (!StringsKt.startsWith$default(u, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(u, "https://", false, 2, (Object) null)) {
            u = "http://" + u;
        }
        return !new Regex(":\\d+$").containsMatchIn(StringsKt.substringAfter$default(u, "://", (String) null, 2, (Object) null)) ? u + ":8765" : u;
    }
}
