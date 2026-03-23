package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.metaquotes.metatrader4.network.BrokerInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zg {
    private final JSONArray a(String str) {
        if (yi2.O(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optJSONArray("result");
        } catch (JSONException unused) {
            return null;
        }
    }

    private final BrokerInfo b(JSONObject jSONObject) {
        BrokerInfo brokerInfo;
        String optString = jSONObject.optString("company");
        String optString2 = jSONObject.optString("website");
        String optString3 = jSONObject.optString("genericEmail");
        String optString4 = jSONObject.optString("registrationAddress");
        String optString5 = jSONObject.optString("officesLocation");
        String optString6 = jSONObject.optString("abuseEmail");
        String optString7 = jSONObject.optString("abuseUrl");
        String optString8 = jSONObject.optString("phone");
        String optString9 = jSONObject.optString("registrationNumber");
        boolean optBoolean = jSONObject.optBoolean("regulation");
        String optString10 = jSONObject.optString("legalCountry");
        boolean optBoolean2 = jSONObject.optBoolean("limitedAccess");
        String optString11 = jSONObject.optString("logoHash");
        List g = g(jSONObject.optJSONArray("servers"));
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("redirect");
            v11.b(jSONObject2);
            brokerInfo = b(jSONObject2);
        } catch (Exception unused) {
            brokerInfo = null;
        }
        return new BrokerInfo(optString9, optString, optString4, optString5, optString2, optString3, optString6, optString8, optString7, optBoolean, optString10, optBoolean2, optString11, g, brokerInfo);
    }

    private final List d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String optString = jSONArray.optString(i);
                v11.b(optString);
                if (optString.length() > 0) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    private final ct0 e(Map map) {
        try {
            List list = (List) map.get("X-Geo");
            if (list != null && !list.isEmpty()) {
                List a0 = yi2.a0((String) list.get(0), new String[]{";"}, false, 0, 6, null);
                if (a0.size() < 4) {
                    return null;
                }
                String str = (String) a0.get(0);
                String str2 = (String) a0.get(1);
                String str3 = (String) a0.get(2);
                List a02 = yi2.a0((CharSequence) a0.get(3), new String[]{":"}, false, 0, 6, null);
                if (a02.size() < 2) {
                    return null;
                }
                return new ct0(str, str2, str3, (String) a02.get(1), (String) a02.get(0));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final List g(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                gh f = f(jSONArray.optJSONObject(i));
                if (f != null) {
                    arrayList.add(f);
                }
            }
        }
        return arrayList;
    }

    public final ih c(Map map, String str) {
        JSONArray a;
        v11.e(map, "headers");
        if (str == null || (a = a(str)) == null || a.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            int length = a.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = a.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(b(optJSONObject));
                }
            }
            ih ihVar = new ih();
            ihVar.a = arrayList;
            ihVar.b = e(map);
            return ihVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final gh f(JSONObject jSONObject) {
        int i;
        gh ghVar = null;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("name");
        List d = d(jSONObject.optJSONArray("access"));
        int optInt = jSONObject.optInt("isDemo");
        String optString2 = jSONObject.optString("leverage");
        String optString3 = jSONObject.optString("group");
        boolean optBoolean = jSONObject.optBoolean("limitedAccess");
        try {
            String optString4 = jSONObject.optString("deposit");
            v11.d(optString4, "optString(...)");
            i = Integer.parseInt(optString4);
        } catch (Exception unused) {
            i = 0;
        }
        try {
            ghVar = f(jSONObject.getJSONObject("redirect"));
        } catch (Exception unused2) {
        }
        return new gh(optString, d, optInt, optString2, optString3, i, optBoolean, ghVar);
    }
}
