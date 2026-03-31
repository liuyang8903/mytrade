package net.metaquotes.channels;

import net.metaquotes.channels.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e {
    public final h a(String str) {
        if (str == null || str.length() == 0) {
            return d.C0117d.a;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("Email")) {
                return d.C0117d.a;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("Email");
            if (jSONArray.length() == 0) {
                return d.C0117d.a;
            }
            String string = jSONArray.getString(0);
            if (string != null && string.length() != 0) {
                return new d.b("Email", string);
            }
            return d.C0117d.a;
        } catch (JSONException unused) {
            return d.C0117d.a;
        }
    }
}
