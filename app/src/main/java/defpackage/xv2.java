package defpackage;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xv2 {
    private final sw0 a;

    public xv2(sw0 sw0Var) {
        this.a = sw0Var;
    }

    public String a(String str) {
        try {
            return new JSONObject(str).getJSONObject("geo").getString("country");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public cw2 b(String str) {
        try {
            return new cw2(new JSONObject(str).getJSONObject("user"));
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
