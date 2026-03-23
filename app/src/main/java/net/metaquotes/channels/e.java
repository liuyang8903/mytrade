package net.metaquotes.channels;

import net.metaquotes.channels.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e {
    public final h a(String str) {
        if (str == null || str.length() == 0) {
            return d.C0127d.a;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("Email")) {
                return d.C0127d.a;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("Email");
            if (jSONArray.length() == 0) {
                return d.C0127d.a;
            }
            String string = jSONArray.getString(0);
            if (string != null && string.length() != 0) {
                return new d.b("Email", string);
            }
            return d.C0127d.a;
        } catch (JSONException unused) {
            return d.C0127d.a;
        }
    }
}
