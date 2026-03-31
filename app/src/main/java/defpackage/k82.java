package defpackage;

import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class k82 {
    public j82 a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("PageUrl");
            String optString2 = jSONObject.optString("SiteName");
            String optString3 = jSONObject.optString("Description");
            return new j82(optString, jSONObject.optString("HostName"), optString2, jSONObject.optString("Title"), optString3, jSONObject.optString("Author"), jSONObject.optString("ImageUrl"), jSONObject.optInt("ImageWidth"), jSONObject.optInt("ImageHeight"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
