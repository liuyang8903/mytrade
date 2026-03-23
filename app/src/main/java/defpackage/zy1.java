package defpackage;

import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class zy1 {
    public yy1 a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("PageUrl");
            String optString2 = jSONObject.optString("SiteName");
            String optString3 = jSONObject.optString("Description");
            return new yy1(optString, jSONObject.optString("HostName"), optString2, jSONObject.optString("Title"), optString3, jSONObject.optString("Author"), jSONObject.optString("ImageUrl"), jSONObject.optInt("ImageWidth"), jSONObject.optInt("ImageHeight"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
