package defpackage;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n93 {
    private final f11 a;

    public n93(f11 f11Var) {
        this.a = f11Var;
    }

    public String a(String str) {
        try {
            return new JSONObject(str).getJSONObject("geo").getString("country");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public s93 b(String str) {
        try {
            return new s93(new JSONObject(str).getJSONObject("user"));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String c(String str, String str2) {
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray(str2);
            if (optJSONArray != null) {
                String optString = optJSONArray.optString(0);
                if (!TextUtils.isEmpty(optString)) {
                    return optString;
                }
            }
            return null;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
